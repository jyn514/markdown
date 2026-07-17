# Table of contents
-  [`nextjournal.markdown`](#nextjournal.markdown)  - Markdown as data.
    -  [`->hiccup`](#nextjournal.markdown/->hiccup) - Turns a markdown string or document node into hiccup.
    -  [`default-hiccup-renderers`](#nextjournal.markdown/default-hiccup-renderers) - Default map of node type -> hiccup renderers, to be used with <code>-&gt;hiccup</code>.
    -  [`empty-doc`](#nextjournal.markdown/empty-doc) - Empty document to be used with <code>parse*</code>.
    -  [`into-hiccup`](#nextjournal.markdown/into-hiccup) - Helper function to be used with custom hiccup renderer.
    -  [`node->text`](#nextjournal.markdown/node->text) - Convert node into text.
    -  [`parse`](#nextjournal.markdown/parse) - Turns the given <code>markdown-string</code> into an AST of nested clojure data.
    -  [`parse*`](#nextjournal.markdown/parse*) - Turns a markdown string into an AST of nested clojure data.
    -  [`table-alignment`](#nextjournal.markdown/table-alignment) - Takes a table-ish node, returns a map suitable for hiccup style attributes with a :text-align property.
    -  [`toc->hiccup`](#nextjournal.markdown/toc->hiccup) - Transform a toc node into hiccup data, suitable for using as renderer function in hiccup transform, see [->hiccup](#markdown.transform/toc->hiccup).
-  [`nextjournal.markdown.utils`](#nextjournal.markdown.utils) 
    -  [`block-formula`](#nextjournal.markdown.utils/block-formula)
    -  [`emoji-regex`](#nextjournal.markdown.utils/emoji-regex)
    -  [`empty-doc`](#nextjournal.markdown.utils/empty-doc) - The empty doc.
    -  [`formula`](#nextjournal.markdown.utils/formula)
    -  [`hashtag-tokenizer`](#nextjournal.markdown.utils/hashtag-tokenizer)
    -  [`inherit-source-spans`](#nextjournal.markdown.utils/inherit-source-spans) - Associates parser-owned <code>source-spans</code> with a derived node, marking every segment <code>:inherited? true</code>.
    -  [`insert-sidenote-containers`](#nextjournal.markdown.utils/insert-sidenote-containers)
    -  [`internal-link-tokenizer`](#nextjournal.markdown.utils/internal-link-tokenizer)
    -  [`normalize-tokenizer`](#nextjournal.markdown.utils/normalize-tokenizer) - Normalizes a map of regex and handler into a Tokenizer.
    -  [`text-node`](#nextjournal.markdown.utils/text-node)
    -  [`tokenize-text-node`](#nextjournal.markdown.utils/tokenize-text-node)

-----
# <a name="nextjournal.markdown">nextjournal.markdown</a>


Markdown as data




## <a name="nextjournal.markdown/->hiccup">`->hiccup`</a>
``` clojure

(->hiccup markdown)
(->hiccup hiccup-renderers markdown)
```
Function.

Turns a markdown string or document node into hiccup. Optionally takes
  `hiccup-renderers` as first argument.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L58-L66">Source</a></sub></p>

## <a name="nextjournal.markdown/default-hiccup-renderers">`default-hiccup-renderers`</a>




Default map of node type -> hiccup renderers, to be used with [`->hiccup`](#nextjournal.markdown/->hiccup)
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L54-L56">Source</a></sub></p>

## <a name="nextjournal.markdown/empty-doc">`empty-doc`</a>




Empty document to be used with [`parse*`](#nextjournal.markdown/parse*)
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L8-L10">Source</a></sub></p>

## <a name="nextjournal.markdown/into-hiccup">`into-hiccup`</a>




Helper function to be used with custom hiccup renderer.
   Takes a hiccup vector, a context and a node, embeds node's `:content` into the hiccup vector markup mapping through [`->hiccup`](#nextjournal.markdown/->hiccup).
   The node itself is not embedded, only its children.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L72-L76">Source</a></sub></p>

## <a name="nextjournal.markdown/node->text">`node->text`</a>




Convert node into text.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L68-L70">Source</a></sub></p>

## <a name="nextjournal.markdown/parse">`parse`</a>
``` clojure

(parse markdown-string)
(parse opts markdown-string)
```
Function.

Turns the given `markdown-string` into an AST of nested clojure data.

  Accepted `opts`:
    - `:text-tokenizers`: customize parsing of text in leaf nodes (see https://nextjournal.github.io/markdown/notebooks/parsing_extensibility).
    - `:source-spans?`: on the JVM, attach CommonMark parser-owned `:source-spans` to nodes. Each ordered, line-local segment is
      `{:line line :column column :index utf-16-index :length utf-16-length}` with zero-based coordinates. Direct spans cover exact
      authored syntax; spans copied to synthetic or tokenizer-derived nodes add `:inherited? true` and conservatively cover their owner.
      Link and image spans cover their complete use-site syntax, not only their destination. ClojureScript rejects this option because
      its parser cannot provide equivalent inline positions.
    - `:disable-inline-formulas`: turn off parsing of $-delimited inline formulas.
    - `:disable-footnotes`: turn off parsing of footnotes.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L29-L50">Source</a></sub></p>

## <a name="nextjournal.markdown/parse*">`parse*`</a>
``` clojure

(parse* markdown-text)
(parse* ctx markdown-text)
```
Function.

Turns a markdown string into an AST of nested clojure data.
  Allows to parse multiple strings into the same document
  e.g. `(-> empty-doc (parse* text-1) (parse* text-2))`.
  Supports same options as [`parse`](#nextjournal.markdown/parse) via `:opts` map in `ctx`. At most one accumulated input may enable
  `:source-spans?`, because each input has its own zero-based coordinate space.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L14-L27">Source</a></sub></p>

## <a name="nextjournal.markdown/table-alignment">`table-alignment`</a>




Takes a table-ish node, returns a map suitable for hiccup style attributes with a :text-align property.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L78-L80">Source</a></sub></p>

## <a name="nextjournal.markdown/toc->hiccup">`toc->hiccup`</a>




Transform a toc node into hiccup data, suitable for using as renderer function in hiccup transform, see [->hiccup](#markdown.transform/toc->hiccup)
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown.cljc#L82-L84">Source</a></sub></p>

-----
# <a name="nextjournal.markdown.utils">nextjournal.markdown.utils</a>






## <a name="nextjournal.markdown.utils/block-formula">`block-formula`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L29-L29">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/emoji-regex">`emoji-regex`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L33-L33">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/empty-doc">`empty-doc`</a>




The empty doc
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L6-L8">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/formula">`formula`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L27-L27">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/hashtag-tokenizer">`hashtag-tokenizer`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L19-L19">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/inherit-source-spans">`inherit-source-spans`</a>




Associates parser-owned `source-spans` with a derived node, marking every segment `:inherited? true`.
  Advanced tokenizer `:doc-handler` implementations should apply this to every node they create. Nil or empty spans leave `node` unchanged.
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L14-L17">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/insert-sidenote-containers">`insert-sidenote-containers`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L23-L23">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/internal-link-tokenizer">`internal-link-tokenizer`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L21-L21">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/normalize-tokenizer">`normalize-tokenizer`</a>




Normalizes a map of regex and handler into a Tokenizer
<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L10-L12">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/text-node">`text-node`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L25-L25">Source</a></sub></p>

## <a name="nextjournal.markdown.utils/tokenize-text-node">`tokenize-text-node`</a>



<p><sub><a href="https://github.com/nextjournal/markdown/blob/main/src/nextjournal/markdown/utils.cljc#L31-L31">Source</a></sub></p>
