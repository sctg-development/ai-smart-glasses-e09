package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/foundation/text/input/internal/PartialGapBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class k1c implements CharSequence {
    public static final int C = 64;
    public static final int F = -1;

    @dza
    public static final a e = new a(null);
    public static final int f = 8;
    public static final int m = 255;

    @dza
    public CharSequence a;

    @k1b
    public bq6 b;
    public int c = -1;
    public int d = -1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public k1c(@dza CharSequence charSequence) {
        this.a = charSequence;
    }

    public static /* synthetic */ void replace$default(k1c k1cVar, int i, int i2, CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = charSequence.length();
        }
        k1cVar.replace(i, i2, charSequence, i6, i4);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public final boolean contentEquals(@dza CharSequence charSequence) {
        return t08.areEqual(toString(), charSequence.toString());
    }

    public char get(int i) {
        bq6 bq6Var = this.b;
        if (bq6Var != null && i >= this.c) {
            int length = bq6Var.length();
            int i2 = this.c;
            return i < length + i2 ? bq6Var.get(i - i2) : this.a.charAt(i - ((length - this.d) + i2));
        }
        return this.a.charAt(i);
    }

    public int getLength() {
        bq6 bq6Var = this.b;
        return bq6Var == null ? this.a.length() : (this.a.length() - (this.d - this.c)) + bq6Var.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final void replace(int i, int i2, @dza CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            throw new IllegalArgumentException(("start=" + i + " > end=" + i2).toString());
        }
        if (i3 > i4) {
            throw new IllegalArgumentException(("textStart=" + i3 + " > textEnd=" + i4).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + i).toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(("textStart must be non-negative, but was " + i3).toString());
        }
        bq6 bq6Var = this.b;
        int i5 = i4 - i3;
        if (bq6Var != null) {
            int i6 = this.c;
            int i7 = i - i6;
            int i8 = i2 - i6;
            if (i7 >= 0 && i8 <= bq6Var.length()) {
                bq6Var.replace(i7, i8, charSequence, i3, i4);
                return;
            }
            this.a = toString();
            this.b = null;
            this.c = -1;
            this.d = -1;
            replace(i, i2, charSequence, i3, i4);
            return;
        }
        int iMax = Math.max(255, i5 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i, 64);
        int iMin2 = Math.min(this.a.length() - i2, 64);
        int i9 = i - iMin;
        qdg.toCharArray(this.a, cArr, 0, i9, i);
        int i10 = iMax - iMin2;
        int i11 = iMin2 + i2;
        qdg.toCharArray(this.a, cArr, i10, i2, i11);
        qdg.toCharArray(charSequence, cArr, iMin, i3, i4);
        this.b = new bq6(cArr, iMin + i5, i10);
        this.c = i9;
        this.d = i11;
    }

    @Override // java.lang.CharSequence
    @dza
    public CharSequence subSequence(int i, int i2) {
        return toString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @dza
    public String toString() {
        bq6 bq6Var = this.b;
        if (bq6Var == null) {
            return this.a.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a, 0, this.c);
        bq6Var.append(sb);
        CharSequence charSequence = this.a;
        sb.append(charSequence, this.d, charSequence.length());
        return sb.toString();
    }
}
