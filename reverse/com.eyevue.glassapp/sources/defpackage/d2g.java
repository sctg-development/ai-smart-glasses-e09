package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,548:1\n1#2:549\n505#3,43:550\n*S KotlinDebug\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n*L\n181#1:550,43\n*E\n"})
public final class d2g implements Appendable {
    public static final int f = 8;

    @dza
    public final f2g a;

    @k1b
    public final qib b;

    @dza
    public final k1c c;

    @k1b
    public xr1 d;
    public long e;

    @u55
    public interface a {
        int getChangeCount();

        /* JADX INFO: renamed from: getOriginalRange--jx7JFs, reason: not valid java name */
        long mo1211getOriginalRangejx7JFs(int i);

        /* JADX INFO: renamed from: getRange--jx7JFs, reason: not valid java name */
        long mo1212getRangejx7JFs(int i);
    }

    public d2g(@dza f2g f2gVar, @k1b xr1 xr1Var, @dza f2g f2gVar2, @k1b qib qibVar) {
        this.a = f2gVar2;
        this.b = qibVar;
        this.c = new k1c(f2gVar);
        this.d = xr1Var != null ? new xr1(xr1Var) : null;
        this.e = f2gVar.m1756getSelectiond9O1mEE();
    }

    private final void clearChangeList() {
        getChangeTracker().clearChanges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final xr1 getChangeTracker() {
        xr1 xr1Var = this.d;
        if (xr1Var != null) {
            return xr1Var;
        }
        xr1 xr1Var2 = new xr1(null, 1, 0 == true ? 1 : 0);
        this.d = xr1Var2;
        return xr1Var2;
    }

    @u55
    public static /* synthetic */ void getChanges$annotations() {
    }

    private final void onTextWillChange(int i, int i2, int i3) {
        int i4;
        getChangeTracker().trackChange(i, i2, i3);
        qib qibVar = this.b;
        if (qibVar != null) {
            qibVar.recordEditOperation(i, i2, i3);
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iM1551getMinimpl = e6g.m1551getMinimpl(m1208getSelectiond9O1mEE());
        int iM1550getMaximpl = e6g.m1550getMaximpl(m1208getSelectiond9O1mEE());
        if (iM1550getMaximpl < iMin) {
            return;
        }
        if (iM1551getMinimpl <= iMin && iMax <= iM1550getMaximpl) {
            i4 = i3 - (iMax - iMin);
            if (iM1551getMinimpl == iM1550getMaximpl) {
                iM1551getMinimpl += i4;
            }
            iMin = iM1550getMaximpl + i4;
        } else if (iM1551getMinimpl > iMin && iM1550getMaximpl < iMax) {
            iMin += i3;
            iM1551getMinimpl = iMin;
        } else if (iM1551getMinimpl >= iMax) {
            i4 = i3 - (iMax - iMin);
            iM1551getMinimpl += i4;
            iMin = iM1550getMaximpl + i4;
        } else if (iMin < iM1551getMinimpl) {
            iM1551getMinimpl = iMin + i3;
            i4 = i3 - (iMax - iMin);
            iMin = iM1550getMaximpl + i4;
        }
        this.e = f6g.TextRange(iM1551getMinimpl, iMin);
    }

    public static /* synthetic */ void replace$foundation_release$default(d2g d2gVar, int i, int i2, CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = charSequence.length();
        }
        d2gVar.replace$foundation_release(i, i2, charSequence, i6, i4);
    }

    private final void requireValidIndex(int i, boolean z, boolean z2) {
        int i2 = z ? 0 : -1;
        int length = z2 ? getLength() : getLength() + 1;
        if (i2 > i || i >= length) {
            throw new IllegalArgumentException(("Expected " + i + " to be in [" + i2 + ", " + length + ')').toString());
        }
    }

    /* JADX INFO: renamed from: requireValidRange-5zc-tL8, reason: not valid java name */
    private final void m1205requireValidRange5zctL8(long j) {
        long jTextRange = f6g.TextRange(0, getLength());
        if (e6g.m1543contains5zctL8(jTextRange, j)) {
            return;
        }
        throw new IllegalArgumentException(("Expected " + ((Object) e6g.m1556toStringimpl(j)) + " to be in " + ((Object) e6g.m1556toStringimpl(jTextRange))).toString());
    }

    /* JADX INFO: renamed from: toTextFieldCharSequence-udt6zUU$foundation_release$default, reason: not valid java name */
    public static /* synthetic */ f2g m1206toTextFieldCharSequenceudt6zUU$foundation_release$default(d2g d2gVar, long j, e6g e6gVar, int i, Object obj) {
        if ((i & 1) != 0) {
            j = d2gVar.m1208getSelectiond9O1mEE();
        }
        if ((i & 2) != 0) {
            e6gVar = null;
        }
        return d2gVar.m1210toTextFieldCharSequenceudt6zUU$foundation_release(j, e6gVar);
    }

    @Override // java.lang.Appendable
    @dza
    public Appendable append(@k1b CharSequence charSequence) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), charSequence.length());
            k1c k1cVar = this.c;
            k1c.replace$default(k1cVar, k1cVar.length(), this.c.length(), charSequence, 0, 0, 24, null);
        }
        return this;
    }

    @dza
    public final CharSequence asCharSequence() {
        return this.c;
    }

    public final char charAt(int i) {
        return this.c.charAt(i);
    }

    @dza
    public final a getChanges() {
        return getChangeTracker();
    }

    public final int getLength() {
        return this.c.length();
    }

    /* JADX INFO: renamed from: getOriginalSelection-d9O1mEE, reason: not valid java name */
    public final long m1207getOriginalSelectiond9O1mEE() {
        return this.a.m1756getSelectiond9O1mEE();
    }

    @dza
    public final CharSequence getOriginalText() {
        return this.a.getText();
    }

    @dza
    public final f2g getOriginalValue$foundation_release() {
        return this.a;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1208getSelectiond9O1mEE() {
        return this.e;
    }

    @fb8(name = "hasSelection")
    public final boolean hasSelection() {
        return !e6g.m1547getCollapsedimpl(m1208getSelectiond9O1mEE());
    }

    public final void placeCursorAfterCharAt(int i) {
        requireValidIndex(i, false, true);
        this.e = f6g.TextRange(y6d.coerceAtMost(i + 1, getLength()));
    }

    public final void placeCursorBeforeCharAt(int i) {
        requireValidIndex(i, true, false);
        this.e = f6g.TextRange(i);
    }

    public final void replace(int i, int i2, @dza CharSequence charSequence) {
        replace$foundation_release(i, i2, charSequence, 0, charSequence.length());
    }

    public final void replace$foundation_release(int i, int i2, @dza CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            throw new IllegalArgumentException(("Expected start=" + i + " <= end=" + i2).toString());
        }
        if (i3 <= i4) {
            onTextWillChange(i, i2, i4 - i3);
            this.c.replace(i, i2, charSequence, i3, i4);
            return;
        }
        throw new IllegalArgumentException(("Expected textStart=" + i3 + " <= textEnd=" + i4).toString());
    }

    public final void revertAllChanges() {
        replace(0, getLength(), this.a.toString());
        m1209setSelection5zctL8(this.a.m1756getSelectiond9O1mEE());
        clearChangeList();
    }

    /* JADX INFO: renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m1209setSelection5zctL8(long j) {
        m1205requireValidRange5zctL8(j);
        this.e = j;
    }

    public final void setTextIfChanged$foundation_release(@dza CharSequence charSequence) {
        int i;
        int i2;
        int i3;
        int i4;
        k1c k1cVar = this.c;
        int length = k1cVar.length();
        int length2 = charSequence.length();
        boolean z = false;
        if (k1cVar.length() <= 0 || charSequence.length() <= 0) {
            i = length;
            i2 = length2;
            i3 = 0;
            i4 = 0;
        } else {
            int i5 = 0;
            int i6 = 0;
            boolean z2 = false;
            while (true) {
                if (!z) {
                    if (k1cVar.charAt(i5) == charSequence.charAt(i6)) {
                        i5++;
                        i6++;
                    } else {
                        z = true;
                    }
                }
                if (!z2) {
                    if (k1cVar.charAt(length - 1) == charSequence.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z2 = true;
                    }
                }
                if (i5 >= length || i6 >= length2 || (z && z2)) {
                    break;
                }
            }
            i = length;
            i2 = length2;
            i3 = i5;
            i4 = i6;
        }
        if (i3 < i || i4 < i2) {
            replace$foundation_release(i3, i, charSequence, i4, i2);
        }
    }

    @dza
    public String toString() {
        return this.c.toString();
    }

    @dza
    /* JADX INFO: renamed from: toTextFieldCharSequence-udt6zUU$foundation_release, reason: not valid java name */
    public final f2g m1210toTextFieldCharSequenceudt6zUU$foundation_release(long j, @k1b e6g e6gVar) {
        return new f2g(this.c.toString(), j, e6gVar, null, 8, null);
    }

    @Override // java.lang.Appendable
    @dza
    public Appendable append(@k1b CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), i2 - i);
            k1c k1cVar = this.c;
            k1c.replace$default(k1cVar, k1cVar.length(), this.c.length(), charSequence.subSequence(i, i2), 0, 0, 24, null);
        }
        return this;
    }

    @Override // java.lang.Appendable
    @dza
    public Appendable append(char c) {
        onTextWillChange(getLength(), getLength(), 1);
        k1c k1cVar = this.c;
        k1c.replace$default(k1cVar, k1cVar.length(), this.c.length(), String.valueOf(c), 0, 0, 24, null);
        return this;
    }

    public /* synthetic */ d2g(f2g f2gVar, xr1 xr1Var, f2g f2gVar2, qib qibVar, int i, oo3 oo3Var) {
        this(f2gVar, (i & 2) != 0 ? null : xr1Var, (i & 4) != 0 ? f2gVar : f2gVar2, (i & 8) != 0 ? null : qibVar);
    }
}
