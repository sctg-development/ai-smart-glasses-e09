package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY})
public final class br4 implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public c.g c;
    public int d = Integer.MAX_VALUE;
    public int e = 0;
    public boolean f = true;

    @smd(19)
    public static class a extends c.g {
        public final Reference<EditText> a;

        public a(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.c.g
        public void onInitialized() {
            super.onInitialized();
            br4.c(this.a.get(), 1);
        }
    }

    public br4(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    public static void c(@l1b EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            c.get().process(editableText);
            wq4.a(editableText, selectionStart, selectionEnd);
        }
    }

    private c.g getInitCallback() {
        if (this.c == null) {
            this.c = new a(this.a);
        }
        return this.c;
    }

    private boolean shouldSkipForDisabledOrNotConfigured() {
        return (this.f && (this.b || c.isConfigured())) ? false : true;
    }

    public int a() {
        return this.e;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    public int b() {
        return this.d;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void d(int i) {
        this.e = i;
    }

    public void e(int i) {
        this.d = i;
    }

    public boolean isEnabled() {
        return this.f;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.a.isInEditMode() || shouldSkipForDisabledOrNotConfigured() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int loadState = c.get().getLoadState();
        if (loadState != 0) {
            if (loadState == 1) {
                c.get().process((Spannable) charSequence, i, i + i3, this.d, this.e);
                return;
            } else if (loadState != 3) {
                return;
            }
        }
        c.get().registerInitCallback(getInitCallback());
    }

    public void setEnabled(boolean z) {
        if (this.f != z) {
            if (this.c != null) {
                c.get().unregisterInitCallback(this.c);
            }
            this.f = z;
            if (z) {
                c(this.a, c.get().getLoadState());
            }
        }
    }
}
