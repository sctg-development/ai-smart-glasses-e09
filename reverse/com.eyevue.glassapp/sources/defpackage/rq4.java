package defpackage;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: loaded from: classes3.dex */
public final class rq4 {
    public final b a;
    public int b;
    public int c;

    @smd(19)
    public static class a extends b {
        public final EditText a;
        public final br4 b;

        public a(@kya EditText editText, boolean z) {
            this.a = editText;
            br4 br4Var = new br4(editText, z);
            this.b = br4Var;
            editText.addTextChangedListener(br4Var);
            editText.setEditableFactory(sq4.getInstance());
        }

        @Override // rq4.b
        public KeyListener a(@l1b KeyListener keyListener) {
            if (keyListener instanceof xq4) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new xq4(keyListener);
        }

        @Override // rq4.b
        public boolean b() {
            return this.b.isEnabled();
        }

        @Override // rq4.b
        public InputConnection c(@kya InputConnection inputConnection, @kya EditorInfo editorInfo) {
            return inputConnection instanceof vq4 ? inputConnection : new vq4(this.a, inputConnection, editorInfo);
        }

        @Override // rq4.b
        public void d(int i) {
            this.b.d(i);
        }

        @Override // rq4.b
        public void e(boolean z) {
            this.b.setEnabled(z);
        }

        @Override // rq4.b
        public void f(int i) {
            this.b.e(i);
        }
    }

    public static class b {
        @l1b
        public KeyListener a(@l1b KeyListener keyListener) {
            return keyListener;
        }

        public boolean b() {
            return false;
        }

        public InputConnection c(@kya InputConnection inputConnection, @kya EditorInfo editorInfo) {
            return inputConnection;
        }

        public void d(int i) {
        }

        public void e(boolean z) {
        }

        public void f(int i) {
        }
    }

    public rq4(@kya EditText editText) {
        this(editText, true);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getEmojiReplaceStrategy() {
        return this.c;
    }

    @l1b
    public KeyListener getKeyListener(@l1b KeyListener keyListener) {
        return this.a.a(keyListener);
    }

    public int getMaxEmojiCount() {
        return this.b;
    }

    public boolean isEnabled() {
        return this.a.b();
    }

    @l1b
    public InputConnection onCreateInputConnection(@l1b InputConnection inputConnection, @kya EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.a.c(inputConnection, editorInfo);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setEmojiReplaceStrategy(int i) {
        this.c = i;
        this.a.d(i);
    }

    public void setEnabled(boolean z) {
        this.a.e(z);
    }

    public void setMaxEmojiCount(@nu7(from = 0) int i) {
        fqc.checkArgumentNonnegative(i, "maxEmojiCount should be greater than 0");
        this.b = i;
        this.a.f(i);
    }

    public rq4(@kya EditText editText, boolean z) {
        this.b = Integer.MAX_VALUE;
        this.c = 0;
        fqc.checkNotNull(editText, "editText cannot be null");
        this.a = new a(editText, z);
    }
}
