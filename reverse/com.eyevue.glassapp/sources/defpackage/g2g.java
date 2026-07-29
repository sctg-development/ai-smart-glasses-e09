package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g2g {
    @dza
    public static final CharSequence getSelectedText(@dza f2g f2gVar) {
        return f2gVar.subSequence(e6g.m1551getMinimpl(f2gVar.m1756getSelectiond9O1mEE()), e6g.m1550getMaximpl(f2gVar.m1756getSelectiond9O1mEE()));
    }

    @dza
    public static final CharSequence getTextAfterSelection(@dza f2g f2gVar, int i) {
        return f2gVar.subSequence(e6g.m1550getMaximpl(f2gVar.m1756getSelectiond9O1mEE()), Math.min(e6g.m1550getMaximpl(f2gVar.m1756getSelectiond9O1mEE()) + i, f2gVar.length()));
    }

    @dza
    public static final CharSequence getTextBeforeSelection(@dza f2g f2gVar, int i) {
        return f2gVar.subSequence(Math.max(0, e6g.m1551getMinimpl(f2gVar.m1756getSelectiond9O1mEE()) - i), e6g.m1551getMinimpl(f2gVar.m1756getSelectiond9O1mEE()));
    }
}
