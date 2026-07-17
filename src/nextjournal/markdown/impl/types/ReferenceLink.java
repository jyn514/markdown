package nextjournal.markdown.impl.types;

import org.commonmark.node.Link;

public class ReferenceLink extends Link {
    private final String referenceLabel;

    public ReferenceLink(String destination, String title, String referenceLabel) {
        super(destination, title);
        this.referenceLabel = referenceLabel;
    }

    public String getReferenceLabel() {
        return referenceLabel;
    }
}
