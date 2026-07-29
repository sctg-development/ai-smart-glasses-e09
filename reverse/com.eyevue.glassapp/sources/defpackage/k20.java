package defpackage;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class k20 {

    @kya
    public final EditText a;

    @kya
    public final rq4 b;

    public k20(@kya EditText editText) {
        this.a = editText;
        this.b = new rq4(editText, false);
    }

    @l1b
    public KeyListener a(@l1b KeyListener keyListener) {
        return b(keyListener) ? this.b.getKeyListener(keyListener) : keyListener;
    }

    public boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public boolean c() {
        return this.b.isEnabled();
    }

    public void d(@l1b AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R.styleable.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(R.styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @l1b
    public InputConnection e(@l1b InputConnection inputConnection, @kya EditorInfo editorInfo) {
        return this.b.onCreateInputConnection(inputConnection, editorInfo);
    }

    public void f(boolean z) {
        this.b.setEnabled(z);
    }
}
