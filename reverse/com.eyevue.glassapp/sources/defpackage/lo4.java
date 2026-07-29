package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nEditingBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingBuffer.kt\nandroidx/compose/foundation/text/input/internal/EditingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
public final class lo4 {

    @dza
    public static final a h = new a(null);
    public static final int i = 8;
    public static final int j = -1;

    @dza
    public final k1c a;

    @dza
    public final xr1 b;
    public int c;
    public int d;

    @k1b
    public zvb<e4g, e6g> e;
    public int f;
    public int g;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ lo4(iz izVar, long j2, oo3 oo3Var) {
        this(izVar, j2);
    }

    private final void checkRange(int i2, int i3) {
        if (i2 < 0 || i2 > this.a.length()) {
            throw new IndexOutOfBoundsException("start (" + i2 + ") offset is outside of text region " + this.a.length());
        }
        if (i3 < 0 || i3 > this.a.length()) {
            throw new IndexOutOfBoundsException("end (" + i3 + ") offset is outside of text region " + this.a.length());
        }
    }

    private final void setSelectionEnd(int i2) {
        if (i2 >= 0) {
            this.d = i2;
            this.e = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i2).toString());
        }
    }

    private final void setSelectionStart(int i2) {
        if (i2 >= 0) {
            this.c = i2;
            this.e = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i2).toString());
        }
    }

    public final void clearHighlight() {
        this.e = null;
    }

    public final void commitComposition() {
        this.f = -1;
        this.g = -1;
    }

    public final void delete(int i2, int i3) {
        checkRange(i2, i3);
        long jTextRange = f6g.TextRange(i2, i3);
        this.b.trackChange(i2, i3, 0);
        k1c.replace$default(this.a, e6g.m1551getMinimpl(jTextRange), e6g.m1550getMaximpl(jTextRange), "", 0, 0, 24, null);
        long jM3784updateRangeAfterDeletepWDy79M = oo4.m3784updateRangeAfterDeletepWDy79M(f6g.TextRange(this.c, this.d), jTextRange);
        setSelectionStart(e6g.m1553getStartimpl(jM3784updateRangeAfterDeletepWDy79M));
        setSelectionEnd(e6g.m1548getEndimpl(jM3784updateRangeAfterDeletepWDy79M));
        if (hasComposition()) {
            long jM3784updateRangeAfterDeletepWDy79M2 = oo4.m3784updateRangeAfterDeletepWDy79M(f6g.TextRange(this.f, this.g), jTextRange);
            if (e6g.m1547getCollapsedimpl(jM3784updateRangeAfterDeletepWDy79M2)) {
                commitComposition();
            } else {
                this.f = e6g.m1551getMinimpl(jM3784updateRangeAfterDeletepWDy79M2);
                this.g = e6g.m1550getMaximpl(jM3784updateRangeAfterDeletepWDy79M2);
            }
        }
        this.e = null;
    }

    public final char get(int i2) {
        return this.a.charAt(i2);
    }

    @dza
    public final xr1 getChangeTracker() {
        return this.b;
    }

    @k1b
    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final e6g m3107getCompositionMzsxiRA() {
        if (hasComposition()) {
            return e6g.m1541boximpl(f6g.TextRange(this.f, this.g));
        }
        return null;
    }

    public final int getCompositionEnd() {
        return this.g;
    }

    public final int getCompositionStart() {
        return this.f;
    }

    public final int getCursor() {
        int i2 = this.c;
        int i3 = this.d;
        if (i2 == i3) {
            return i3;
        }
        return -1;
    }

    @k1b
    public final zvb<e4g, e6g> getHighlight() {
        return this.e;
    }

    public final int getLength() {
        return this.a.length();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m3108getSelectiond9O1mEE() {
        return f6g.TextRange(this.c, this.d);
    }

    public final int getSelectionEnd() {
        return this.d;
    }

    public final int getSelectionStart() {
        return this.c;
    }

    public final boolean hasComposition() {
        return this.f != -1;
    }

    public final void replace(int i2, int i3, @dza CharSequence charSequence) {
        checkRange(i2, i3);
        int iMin = Math.min(i2, i3);
        int iMax = Math.max(i2, i3);
        int i4 = 0;
        int i5 = iMin;
        while (i5 < iMax && i4 < charSequence.length() && charSequence.charAt(i4) == this.a.charAt(i5)) {
            i4++;
            i5++;
        }
        int length = charSequence.length();
        int i6 = iMax;
        while (i6 > iMin && length > i4 && charSequence.charAt(length - 1) == this.a.charAt(i6 - 1)) {
            length--;
            i6--;
        }
        this.b.trackChange(i5, i6, length - i4);
        k1c.replace$default(this.a, iMin, iMax, charSequence, 0, 0, 24, null);
        setSelectionStart(charSequence.length() + iMin);
        setSelectionEnd(iMin + charSequence.length());
        this.f = -1;
        this.g = -1;
        this.e = null;
    }

    public final void setComposition(int i2, int i3) {
        if (i2 < 0 || i2 > this.a.length()) {
            throw new IndexOutOfBoundsException("start (" + i2 + ") offset is outside of text region " + this.a.length());
        }
        if (i3 < 0 || i3 > this.a.length()) {
            throw new IndexOutOfBoundsException("end (" + i3 + ") offset is outside of text region " + this.a.length());
        }
        if (i2 < i3) {
            this.f = i2;
            this.g = i3;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i2 + " > " + i3);
    }

    public final void setCursor(int i2) {
        setSelection(i2, i2);
    }

    public final void setHighlight(@k1b zvb<e4g, e6g> zvbVar) {
        this.e = zvbVar;
    }

    /* JADX INFO: renamed from: setHighlight-K7f2yys, reason: not valid java name */
    public final void m3109setHighlightK7f2yys(int i2, int i3, int i4) {
        if (i3 < i4) {
            this.e = new zvb<>(e4g.m1522boximpl(i2), e6g.m1541boximpl(f6g.TextRange(y6d.coerceIn(i3, 0, getLength()), y6d.coerceIn(i4, 0, getLength()))));
        } else {
            throw new IllegalArgumentException("Do not set reversed or empty range: " + i3 + " > " + i4);
        }
    }

    public final void setSelection(int i2, int i3) {
        int iCoerceIn = y6d.coerceIn(i2, 0, getLength());
        int iCoerceIn2 = y6d.coerceIn(i3, 0, getLength());
        setSelectionStart(iCoerceIn);
        setSelectionEnd(iCoerceIn2);
    }

    @dza
    public final iz toAnnotatedString() {
        return new iz(toString(), null, null, 6, null);
    }

    @dza
    public String toString() {
        return this.a.toString();
    }

    public /* synthetic */ lo4(String str, long j2, oo3 oo3Var) {
        this(str, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private lo4(iz izVar, long j2) {
        this.a = new k1c(izVar.getText());
        this.b = new xr1(null, 1, 0 == true ? 1 : 0);
        this.c = e6g.m1553getStartimpl(j2);
        this.d = e6g.m1548getEndimpl(j2);
        this.f = -1;
        this.g = -1;
        checkRange(e6g.m1553getStartimpl(j2), e6g.m1548getEndimpl(j2));
    }

    private lo4(String str, long j2) {
        this(new iz(str, null, null, 6, null), j2, (oo3) null);
    }
}
