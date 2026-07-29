package defpackage;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY})
public final class wq4 implements InputFilter {
    public final TextView a;
    public c.g b;

    @smd(19)
    public static class a extends c.g {
        public final Reference<TextView> a;
        public final Reference<wq4> b;

        public a(TextView textView, wq4 wq4Var) {
            this.a = new WeakReference(textView);
            this.b = new WeakReference(wq4Var);
        }

        private boolean isInputFilterCurrentlyRegisteredOnTextView(@l1b TextView textView, @l1b InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.c.g
        public void onInitialized() {
            CharSequence text;
            CharSequence charSequenceProcess;
            super.onInitialized();
            TextView textView = this.a.get();
            if (isInputFilterCurrentlyRegisteredOnTextView(textView, this.b.get()) && textView.isAttachedToWindow() && text != (charSequenceProcess = c.get().process((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceProcess);
                int selectionEnd = Selection.getSelectionEnd(charSequenceProcess);
                textView.setText(charSequenceProcess);
                if (charSequenceProcess instanceof Spannable) {
                    wq4.a((Spannable) charSequenceProcess, selectionStart, selectionEnd);
                }
            }
        }
    }

    public wq4(@kya TextView textView) {
        this.a = textView;
    }

    public static void a(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }

    private c.g getInitCallback() {
        if (this.b == null) {
            this.b = new a(this.a, this);
        }
        return this.b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.a.isInEditMode()) {
            return charSequence;
        }
        int loadState = c.get().getLoadState();
        if (loadState != 0) {
            if (loadState == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return c.get().process(charSequence, 0, charSequence.length());
            }
            if (loadState != 3) {
                return charSequence;
            }
        }
        c.get().registerInitCallback(getInitCallback());
        return charSequence;
    }
}
