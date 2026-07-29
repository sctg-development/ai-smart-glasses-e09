package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class e90 extends PasswordTransformationMethod {

    public class a implements CharSequence {
        public CharSequence a;

        public a(CharSequence source) {
            this.a = source;
        }

        @Override // java.lang.CharSequence
        public char charAt(int index) {
            return (char) 8226;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.a.length();
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int start, int end) {
            return this.a.subSequence(start, end);
        }
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence source, View view) {
        return new a(source);
    }
}
