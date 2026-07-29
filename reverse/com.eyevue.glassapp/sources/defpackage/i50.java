package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class i50 implements CharSequence {

    @dza
    public final char[] a;
    public int b;

    public i50(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "buffer");
        this.a = cArr;
        this.b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public char get(int i) {
        return this.a[i];
    }

    @dza
    public final char[] getBuffer$kotlinx_serialization_json() {
        return this.a;
    }

    public int getLength() {
        return this.b;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public void setLength(int i) {
        this.b = i;
    }

    @Override // java.lang.CharSequence
    @dza
    public CharSequence subSequence(int i, int i2) {
        return ulf.concatToString(this.a, i, Math.min(i2, length()));
    }

    @dza
    public final String substring(int i, int i2) {
        return ulf.concatToString(this.a, i, Math.min(i2, length()));
    }

    @Override // java.lang.CharSequence
    @dza
    public String toString() {
        return substring(0, length());
    }

    public final void trim(int i) {
        setLength(Math.min(this.a.length, i));
    }
}
