package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w3g {
    @dza
    public static final iz getSelectedText(@dza v3g v3gVar) {
        return v3gVar.getAnnotatedString().m2400subSequence5zctL8(v3gVar.m4833getSelectiond9O1mEE());
    }

    @dza
    public static final iz getTextAfterSelection(@dza v3g v3gVar, int i) {
        return v3gVar.getAnnotatedString().subSequence(e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()), Math.min(e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()) + i, v3gVar.getText().length()));
    }

    @dza
    public static final iz getTextBeforeSelection(@dza v3g v3gVar, int i) {
        return v3gVar.getAnnotatedString().subSequence(Math.max(0, e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE()) - i), e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE()));
    }
}
