package org.tensorflow.lite.support.label;

import java.util.Objects;
import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes7.dex */
@UsedByReflection("TFLiteSupport/Task")
public final class Category {
    private static final int DEFAULT_INDEX = -1;
    private static final float TOLERANCE = 1.0E-6f;
    private final String displayName;
    private final int index;
    private final String label;
    private final float score;

    @UsedByReflection("TFLiteSupport/Task")
    public Category(String label, float score) {
        this(label, "", score, -1);
    }

    @UsedByReflection("TFLiteSupport/Task")
    public static Category create(String label, String displayName, float score, int index) {
        return new Category(label, displayName, score, index);
    }

    public boolean equals(Object o) {
        if (!(o instanceof Category)) {
            return false;
        }
        Category category = (Category) o;
        return category.getLabel().equals(this.label) && category.getDisplayName().equals(this.displayName) && Math.abs(category.getScore() - this.score) < TOLERANCE && category.getIndex() == this.index;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getIndex() {
        return this.index;
    }

    public String getLabel() {
        return this.label;
    }

    public float getScore() {
        return this.score;
    }

    public int hashCode() {
        return Objects.hash(this.label, this.displayName, Float.valueOf(this.score), Integer.valueOf(this.index));
    }

    public String toString() {
        return "<Category \"" + this.label + "\" (displayName=" + this.displayName + " score=" + this.score + " index=" + this.index + ")>";
    }

    private Category(String label, String displayName, float score, int index) {
        this.label = label;
        this.displayName = displayName;
        this.score = score;
        this.index = index;
    }

    @UsedByReflection("TFLiteSupport/Task")
    public static Category create(String label, String displayName, float score) {
        return new Category(label, displayName, score, -1);
    }
}
