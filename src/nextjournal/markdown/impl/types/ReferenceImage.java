package nextjournal.markdown.impl.types;

import org.commonmark.node.Image;

public class ReferenceImage extends Image {
    private final String referenceLabel;

    public ReferenceImage(String destination, String title, String referenceLabel) {
        super(destination, title);
        this.referenceLabel = referenceLabel;
    }

    public String getReferenceLabel() {
        return referenceLabel;
    }
}
