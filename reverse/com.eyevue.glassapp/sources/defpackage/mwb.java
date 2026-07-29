package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface mwb {
    default boolean getHasStaleResolvedFonts() {
        return false;
    }

    float getMaxIntrinsicWidth();

    float getMinIntrinsicWidth();
}
