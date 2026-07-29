package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class au8 implements Iterator<String>, cc8 {

    @Deprecated
    public static final int C = 1;

    @Deprecated
    public static final int F = 2;

    @dza
    public static final a f = new a(null);

    @Deprecated
    public static final int m = 0;

    @dza
    public final CharSequence a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public au8(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, svg.b.e);
        this.a = charSequence;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        int i2;
        int i3 = this.b;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.e < 0) {
            this.b = 2;
            return false;
        }
        int length = this.a.length();
        int length2 = this.a.length();
        for (int i4 = this.c; i4 < length2; i4++) {
            char cCharAt = this.a.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < this.a.length() && this.a.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.b = 1;
                this.e = i;
                this.d = length;
                return true;
            }
        }
        i = -1;
        this.b = 1;
        this.e = i;
        this.d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @dza
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.b = 0;
        int i = this.d;
        int i2 = this.c;
        this.c = this.e + i;
        return this.a.subSequence(i2, i).toString();
    }
}
