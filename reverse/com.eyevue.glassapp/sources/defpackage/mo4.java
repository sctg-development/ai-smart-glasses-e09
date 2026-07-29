package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nEditingBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingBuffer.kt\nandroidx/compose/ui/text/input/EditingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n1#2:403\n*E\n"})
public final class mo4 {

    @dza
    public static final a f = new a(null);
    public static final int g = 8;
    public static final int h = -1;

    @dza
    public final l1c a;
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

    public /* synthetic */ mo4(iz izVar, long j, oo3 oo3Var) {
        this(izVar, j);
    }

    private final void setSelectionEnd(int i) {
        if (i >= 0) {
            this.c = i;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i).toString());
    }

    private final void setSelectionStart(int i) {
        if (i >= 0) {
            this.b = i;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i).toString());
    }

    public final void cancelComposition$ui_text_release() {
        replace$ui_text_release(this.d, this.e, "");
        this.d = -1;
        this.e = -1;
    }

    public final void commitComposition$ui_text_release() {
        this.d = -1;
        this.e = -1;
    }

    public final void delete$ui_text_release(int i, int i2) {
        long jTextRange = f6g.TextRange(i, i2);
        this.a.replace(i, i2, "");
        long jM3435updateRangeAfterDeletepWDy79M = no4.m3435updateRangeAfterDeletepWDy79M(f6g.TextRange(this.b, this.c), jTextRange);
        setSelectionStart(e6g.m1551getMinimpl(jM3435updateRangeAfterDeletepWDy79M));
        setSelectionEnd(e6g.m1550getMaximpl(jM3435updateRangeAfterDeletepWDy79M));
        if (hasComposition$ui_text_release()) {
            long jM3435updateRangeAfterDeletepWDy79M2 = no4.m3435updateRangeAfterDeletepWDy79M(f6g.TextRange(this.d, this.e), jTextRange);
            if (e6g.m1547getCollapsedimpl(jM3435updateRangeAfterDeletepWDy79M2)) {
                commitComposition$ui_text_release();
            } else {
                this.d = e6g.m1551getMinimpl(jM3435updateRangeAfterDeletepWDy79M2);
                this.e = e6g.m1550getMaximpl(jM3435updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text_release(int i) {
        return this.a.get(i);
    }

    @k1b
    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text_release, reason: not valid java name */
    public final e6g m3295getCompositionMzsxiRA$ui_text_release() {
        if (hasComposition$ui_text_release()) {
            return e6g.m1541boximpl(f6g.TextRange(this.d, this.e));
        }
        return null;
    }

    public final int getCompositionEnd$ui_text_release() {
        return this.e;
    }

    public final int getCompositionStart$ui_text_release() {
        return this.d;
    }

    public final int getCursor$ui_text_release() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            return i2;
        }
        return -1;
    }

    public final int getLength$ui_text_release() {
        return this.a.getLength();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE$ui_text_release, reason: not valid java name */
    public final long m3296getSelectiond9O1mEE$ui_text_release() {
        return f6g.TextRange(this.b, this.c);
    }

    public final int getSelectionEnd$ui_text_release() {
        return this.c;
    }

    public final int getSelectionStart$ui_text_release() {
        return this.b;
    }

    public final boolean hasComposition$ui_text_release() {
        return this.d != -1;
    }

    public final void replace$ui_text_release(int i, int i2, @dza iz izVar) {
        replace$ui_text_release(i, i2, izVar.getText());
    }

    public final void setComposition$ui_text_release(int i, int i2) {
        if (i < 0 || i > this.a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i + ") offset is outside of text region " + this.a.getLength());
        }
        if (i2 < 0 || i2 > this.a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i2 + ") offset is outside of text region " + this.a.getLength());
        }
        if (i < i2) {
            this.d = i;
            this.e = i2;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i + " > " + i2);
    }

    public final void setCursor$ui_text_release(int i) {
        setSelection$ui_text_release(i, i);
    }

    public final void setSelection$ui_text_release(int i, int i2) {
        if (i < 0 || i > this.a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i + ") offset is outside of text region " + this.a.getLength());
        }
        if (i2 < 0 || i2 > this.a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i2 + ") offset is outside of text region " + this.a.getLength());
        }
        if (i <= i2) {
            setSelectionStart(i);
            setSelectionEnd(i2);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i + " > " + i2);
    }

    @dza
    public final iz toAnnotatedString$ui_text_release() {
        return new iz(toString(), null, null, 6, null);
    }

    @dza
    public String toString() {
        return this.a.toString();
    }

    public /* synthetic */ mo4(String str, long j, oo3 oo3Var) {
        this(str, j);
    }

    public final void replace$ui_text_release(int i, int i2, @dza String str) {
        if (i < 0 || i > this.a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i + ") offset is outside of text region " + this.a.getLength());
        }
        if (i2 < 0 || i2 > this.a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i2 + ") offset is outside of text region " + this.a.getLength());
        }
        if (i <= i2) {
            this.a.replace(i, i2, str);
            setSelectionStart(str.length() + i);
            setSelectionEnd(i + str.length());
            this.d = -1;
            this.e = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i + " > " + i2);
    }

    private mo4(iz izVar, long j) {
        this.a = new l1c(izVar.getText());
        this.b = e6g.m1551getMinimpl(j);
        this.c = e6g.m1550getMaximpl(j);
        this.d = -1;
        this.e = -1;
        int iM1551getMinimpl = e6g.m1551getMinimpl(j);
        int iM1550getMaximpl = e6g.m1550getMaximpl(j);
        if (iM1551getMinimpl >= 0 && iM1551getMinimpl <= izVar.length()) {
            if (iM1550getMaximpl < 0 || iM1550getMaximpl > izVar.length()) {
                throw new IndexOutOfBoundsException("end (" + iM1550getMaximpl + ") offset is outside of text region " + izVar.length());
            }
            if (iM1551getMinimpl <= iM1550getMaximpl) {
                return;
            }
            throw new IllegalArgumentException("Do not set reversed range: " + iM1551getMinimpl + " > " + iM1550getMaximpl);
        }
        throw new IndexOutOfBoundsException("start (" + iM1551getMinimpl + ") offset is outside of text region " + izVar.length());
    }

    private mo4(String str, long j) {
        this(new iz(str, null, null, 6, null), j, (oo3) null);
    }
}
