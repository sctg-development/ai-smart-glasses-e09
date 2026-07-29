package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/foundation/text/input/internal/GapBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class bq6 {
    public int a;

    @dza
    public char[] b;
    public int c;
    public int d;

    public bq6(@dza char[] cArr, int i, int i2) {
        this.a = cArr.length;
        this.b = cArr;
        this.c = i;
        this.d = i2;
    }

    private final void delete(int i, int i2) {
        int i3 = this.c;
        if (i < i3 && i2 <= i3) {
            int i4 = i3 - i2;
            char[] cArr = this.b;
            q70.copyInto(cArr, cArr, this.d - i4, i2, i3);
            this.c = i;
            this.d -= i4;
            return;
        }
        if (i < i3 && i2 >= i3) {
            this.d = i2 + gapLength();
            this.c = i;
            return;
        }
        int iGapLength = i + gapLength();
        int iGapLength2 = i2 + gapLength();
        int i5 = this.d;
        char[] cArr2 = this.b;
        q70.copyInto(cArr2, cArr2, this.c, i5, iGapLength);
        this.c += iGapLength - i5;
        this.d = iGapLength2;
    }

    private final int gapLength() {
        return this.d - this.c;
    }

    private final void makeSureAvailableSpace(int i) {
        if (i <= gapLength()) {
            return;
        }
        int iGapLength = i - gapLength();
        int i2 = this.a;
        do {
            i2 *= 2;
        } while (i2 - this.a < iGapLength);
        char[] cArr = new char[i2];
        q70.copyInto(this.b, cArr, 0, 0, this.c);
        int i3 = this.a;
        int i4 = this.d;
        int i5 = i3 - i4;
        int i6 = i2 - i5;
        q70.copyInto(this.b, cArr, i6, i4, i5 + i4);
        this.b = cArr;
        this.a = i2;
        this.d = i6;
    }

    public static /* synthetic */ void replace$default(bq6 bq6Var, int i, int i2, CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = charSequence.length();
        }
        bq6Var.replace(i, i2, charSequence, i6, i4);
    }

    public final void append(@dza StringBuilder sb) {
        sb.append(this.b, 0, this.c);
        char[] cArr = this.b;
        int i = this.d;
        sb.append(cArr, i, this.a - i);
    }

    public final char get(int i) {
        int i2 = this.c;
        return i < i2 ? this.b[i] : this.b[(i - i2) + this.d];
    }

    public final int length() {
        return this.a - gapLength();
    }

    public final void replace(int i, int i2, @dza CharSequence charSequence, int i3, int i4) {
        int i5 = i4 - i3;
        makeSureAvailableSpace(i5 - (i2 - i));
        delete(i, i2);
        qdg.toCharArray(charSequence, this.b, this.c, i3, i4);
        this.c += i5;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) sb);
        return sb.toString();
    }
}
