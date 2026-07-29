package defpackage;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY})
public final class xq4 implements KeyListener {
    public final KeyListener a;
    public final a b;

    public static class a {
        public boolean handleKeyDown(@kya Editable editable, int i, @kya KeyEvent keyEvent) {
            return c.handleOnKeyDown(editable, i, keyEvent);
        }
    }

    public xq4(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i) {
        this.a.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.b.handleKeyDown(editable, i, keyEvent) || this.a.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.a.onKeyUp(view, editable, i, keyEvent);
    }

    public xq4(KeyListener keyListener, a aVar) {
        this.a = keyListener;
        this.b = aVar;
    }
}
