(ns nextjournal.markdown
  "Markdown as data"
  (:require
   [nextjournal.markdown.impl :as impl]
   [nextjournal.markdown.transform :as markdown.transform]
   [nextjournal.markdown.utils :as u]))

(def empty-doc
  "Empty document to be used with `parse*`"
  u/empty-doc)

(def ^:private source-spans-input-key ::source-spans-input?)

(defn parse*
  "Turns a markdown string into an AST of nested clojure data.
  Allows to parse multiple strings into the same document
  e.g. `(-> empty-doc (parse* text-1) (parse* text-2))`.
  Supports same options as `parse` via `:opts` map in `ctx`, including JVM-only `:link-definitions?`.
  At most one accumulated input may enable `:source-spans?`, because each input has its own zero-based coordinate space."
  ([markdown-text] (parse* {} markdown-text))
  ([ctx markdown-text]
   (let [enabled? (get-in ctx [:opts :source-spans?])]
     (when (and enabled? (get ctx source-spans-input-key))
       (throw (ex-info "A document can accumulate only one span-enabled input."
                       {:option :source-spans? :operation :accumulate})))
     (cond-> (impl/parse ctx markdown-text)
       enabled? (assoc source-spans-input-key true)))))

(defn parse
  "Turns the given `markdown-string` into an AST of nested clojure data.

  Accepted `opts`:
    - `:text-tokenizers`: customize parsing of text in leaf nodes (see https://nextjournal.github.io/markdown/notebooks/parsing_extensibility).
    - `:source-spans?`: on the JVM, attach CommonMark parser-owned `:source-spans` to nodes. Each ordered, line-local segment is
      `{:line line :column column :index utf-16-index :length utf-16-length}` with zero-based coordinates. Direct spans cover exact
      authored syntax; spans copied to synthetic or tokenizer-derived nodes add `:inherited? true` and conservatively cover their owner.
      Link and image spans cover their complete use-site syntax, not only their destination. ClojureScript rejects this option because
      its parser cannot provide equivalent inline positions.
    - `:link-definitions?`: on the JVM, preserve reference definitions as `:link-definition` AST nodes. ClojureScript rejects true.
    - `:disable-inline-formulas`: turn off parsing of $-delimited inline formulas.
    - `:disable-footnotes`: turn off parsing of footnotes."
  ([markdown-string] (parse {} markdown-string))
  ([opts markdown-string]
   (-> (parse* {:opts opts} markdown-string)
       (dissoc :opts
               ::impl/footnote-offset
               ::impl/id->index
               ::impl/label->footnote-ref
               ::impl/path
               ::impl/root
               source-spans-input-key))))

;; Transform

(def default-hiccup-renderers
  "Default map of node type -> hiccup renderers, to be used with `->hiccup`"
  markdown.transform/default-hiccup-renderers)

(defn ->hiccup
  "Turns a markdown string or document node into hiccup. Optionally takes
  `hiccup-renderers` as first argument."
  ([markdown] (->hiccup default-hiccup-renderers markdown))
  ([hiccup-renderers markdown]
   (let [parsed (if (string? markdown)
                  (parse markdown)
                  markdown)]
     (markdown.transform/->hiccup hiccup-renderers parsed))))

(def node->text
  "Convert node into text."
  markdown.transform/->text)

(def into-hiccup
  "Helper function to be used with custom hiccup renderer.
   Takes a hiccup vector, a context and a node, embeds node's `:content` into the hiccup vector markup mapping through `->hiccup`.
   The node itself is not embedded, only its children."
  markdown.transform/into-markup)

(def table-alignment
  "Takes a table-ish node, returns a map suitable for hiccup style attributes with a :text-align property."
  markdown.transform/table-alignment)

(def toc->hiccup
  "Transform a toc node into hiccup data, suitable for using as renderer function in hiccup transform, see [->hiccup](#markdown.transform/toc->hiccup)"
  markdown.transform/toc->hiccup)

(comment
  (parse "# Hello Markdown
- [ ] what
- [ ] [nice](very/nice/thing)
- [x] ~~thing~~
")

  (->hiccup
   (assoc markdown.transform/default-hiccup-renderers
          :heading (fn [ctx node]
                     [:h1.some-extra.class
                      (markdown.transform/into-markup [:span.some-other-class] ctx node)]))
   "# Hello Markdown
* What's _going_ on?
")

  ;; launch shadow cljs repl
  #_:clj-kondo/ignore
  (shadow.cljs.devtools.api/repl :browser-test))
