package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ar4 {
    public final b a;

    @smd(19)
    public static class a extends b {
        public final TextView a;
        public final wq4 b;
        public boolean c = true;

        public a(TextView textView) {
            this.a = textView;
            this.b = new wq4(textView);
        }

        @kya
        private InputFilter[] addEmojiInputFilterIfMissing(@kya InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> getEmojiInputFilterPositionArray(@kya InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof wq4) {
                    sparseArray.put(i, inputFilter);
                }
            }
            return sparseArray;
        }

        @kya
        private InputFilter[] removeEmojiInputFilterIfPresent(@kya InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> emojiInputFilterPositionArray = getEmojiInputFilterPositionArray(inputFilterArr);
            if (emojiInputFilterPositionArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - emojiInputFilterPositionArray.size()];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (emojiInputFilterPositionArray.indexOfKey(i2) < 0) {
                    inputFilterArr2[i] = inputFilterArr[i2];
                    i++;
                }
            }
            return inputFilterArr2;
        }

        @l1b
        private TransformationMethod unwrapForDisabled(@l1b TransformationMethod transformationMethod) {
            return transformationMethod instanceof cr4 ? ((cr4) transformationMethod).getOriginalTransformationMethod() : transformationMethod;
        }

        private void updateFilters() {
            this.a.setFilters(a(this.a.getFilters()));
        }

        @kya
        private TransformationMethod wrapForEnabled(@l1b TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof cr4) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new cr4(transformationMethod);
        }

        @Override // ar4.b
        @kya
        public InputFilter[] a(@kya InputFilter[] inputFilterArr) {
            return !this.c ? removeEmojiInputFilterIfPresent(inputFilterArr) : addEmojiInputFilterIfMissing(inputFilterArr);
        }

        @Override // ar4.b
        public void b(boolean z) {
            if (z) {
                d();
            }
        }

        @Override // ar4.b
        public void c(boolean z) {
            this.c = z;
            d();
            updateFilters();
        }

        @Override // ar4.b
        public void d() {
            this.a.setTransformationMethod(e(this.a.getTransformationMethod()));
        }

        @Override // ar4.b
        @l1b
        public TransformationMethod e(@l1b TransformationMethod transformationMethod) {
            return this.c ? wrapForEnabled(transformationMethod) : unwrapForDisabled(transformationMethod);
        }

        @fpd({fpd.a.LIBRARY})
        public void f(boolean z) {
            this.c = z;
        }

        @Override // ar4.b
        public boolean isEnabled() {
            return this.c;
        }
    }

    public static class b {
        @kya
        public InputFilter[] a(@kya InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public void b(boolean z) {
        }

        public void c(boolean z) {
        }

        public void d() {
        }

        @l1b
        public TransformationMethod e(@l1b TransformationMethod transformationMethod) {
            return transformationMethod;
        }

        public boolean isEnabled() {
            return false;
        }
    }

    @smd(19)
    public static class c extends b {
        public final a a;

        public c(TextView textView) {
            this.a = new a(textView);
        }

        private boolean skipBecauseEmojiCompatNotInitialized() {
            return !androidx.emoji2.text.c.isConfigured();
        }

        @Override // ar4.b
        @kya
        public InputFilter[] a(@kya InputFilter[] inputFilterArr) {
            return skipBecauseEmojiCompatNotInitialized() ? inputFilterArr : this.a.a(inputFilterArr);
        }

        @Override // ar4.b
        public void b(boolean z) {
            if (skipBecauseEmojiCompatNotInitialized()) {
                return;
            }
            this.a.b(z);
        }

        @Override // ar4.b
        public void c(boolean z) {
            if (skipBecauseEmojiCompatNotInitialized()) {
                this.a.f(z);
            } else {
                this.a.c(z);
            }
        }

        @Override // ar4.b
        public void d() {
            if (skipBecauseEmojiCompatNotInitialized()) {
                return;
            }
            this.a.d();
        }

        @Override // ar4.b
        @l1b
        public TransformationMethod e(@l1b TransformationMethod transformationMethod) {
            return skipBecauseEmojiCompatNotInitialized() ? transformationMethod : this.a.e(transformationMethod);
        }

        @Override // ar4.b
        public boolean isEnabled() {
            return this.a.isEnabled();
        }
    }

    public ar4(@kya TextView textView) {
        this(textView, true);
    }

    @kya
    public InputFilter[] getFilters(@kya InputFilter[] inputFilterArr) {
        return this.a.a(inputFilterArr);
    }

    public boolean isEnabled() {
        return this.a.isEnabled();
    }

    public void setAllCaps(boolean z) {
        this.a.b(z);
    }

    public void setEnabled(boolean z) {
        this.a.c(z);
    }

    public void updateTransformationMethod() {
        this.a.d();
    }

    @l1b
    public TransformationMethod wrapTransformationMethod(@l1b TransformationMethod transformationMethod) {
        return this.a.e(transformationMethod);
    }

    public ar4(@kya TextView textView, boolean z) {
        fqc.checkNotNull(textView, "textView cannot be null");
        if (z) {
            this.a = new a(textView);
        } else {
            this.a = new c(textView);
        }
    }
}
