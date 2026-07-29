package defpackage;

import android.view.inputmethod.EditorInfo;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public final class yo4 {

    @dza
    public static final yo4 a = new yo4();

    private yo4() {
    }

    @la4
    public final void setHandwritingGestures(@dza EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(t82.listOf((Object[]) new Class[]{po4.a(), to4.a(), qo4.a(), ro4.a(), uo4.a(), vo4.a(), wo4.a()}));
        editorInfo.setSupportedHandwritingGesturePreviews(vne.setOf((Object[]) new Class[]{po4.a(), to4.a(), qo4.a(), ro4.a()}));
    }
}
