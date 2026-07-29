package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes3.dex */
public class o3h implements Spannable {
    public boolean a = false;

    @kya
    public Spannable b;

    @smd(24)
    public static class a {
        private a() {
        }

        public static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        public static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    public static class b {
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof gpc;
        }
    }

    @smd(28)
    public static class c extends b {
        @Override // o3h.b
        public boolean a(CharSequence charSequence) {
            return yoc.a(charSequence) || (charSequence instanceof gpc);
        }
    }

    public o3h(@kya Spannable spannable) {
        this.b = spannable;
    }

    public static b b() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    private void ensureSafeWrites() {
        Spannable spannable = this.b;
        if (!this.a && b().a(spannable)) {
            this.b = new SpannableString(spannable);
        }
        this.a = true;
    }

    public Spannable a() {
        return this.b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // java.lang.CharSequence
    @kya
    @smd(api = 24)
    public IntStream chars() {
        return a.a(this.b);
    }

    @Override // java.lang.CharSequence
    @kya
    @smd(api = 24)
    public IntStream codePoints() {
        return a.b(this.b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        ensureSafeWrites();
        this.b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        ensureSafeWrites();
        this.b.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    @kya
    public CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @kya
    public String toString() {
        return this.b.toString();
    }

    public o3h(@kya Spanned spanned) {
        this.b = new SpannableString(spanned);
    }

    public o3h(@kya CharSequence charSequence) {
        this.b = new SpannableString(charSequence);
    }
}
