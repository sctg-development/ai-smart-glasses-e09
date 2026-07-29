package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface qee extends ww3 {
    void applySemantics(@dza dfe dfeVar);

    default boolean getShouldClearDescendantSemantics() {
        return false;
    }

    default boolean getShouldMergeDescendantSemantics() {
        return false;
    }
}
