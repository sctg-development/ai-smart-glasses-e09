package defpackage;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes.dex */
public final class yq8 {

    @dza
    public static final String a = "AndroidLegacyPlatformTextInputServiceAdapter";

    @dza
    public static gm6<? super View, ? extends dr7> b = a.a;

    public /* synthetic */ class a extends eo6 implements gm6<View, fr7> {
        public static final a a = new a();

        public a() {
            super(1, fr7.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        @Override // defpackage.gm6
        @dza
        public final fr7 invoke(@dza View view) {
            return new fr7(view);
        }
    }

    @dza
    public static final xq8 createLegacyPlatformTextInputServiceAdapter() {
        return new jt();
    }

    @dza
    public static final gm6<View, dr7> getInputMethodManagerFactory() {
        return b;
    }

    @mkh
    public static /* synthetic */ void getInputMethodManagerFactory$annotations() {
    }

    public static final void setInputMethodManagerFactory(@dza gm6<? super View, ? extends dr7> gm6Var) {
        b = gm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWithEmojiCompat(EditorInfo editorInfo) {
        if (c.isConfigured()) {
            c.get().updateEditorInfo(editorInfo);
        }
    }
}
