package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wma implements bde {
    public static final int f = 8;
    public final long a;

    @dza
    public final dm6<ri8> b;

    @dza
    public final dm6<d5g> c;

    @k1b
    public d5g d;
    public int e = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public wma(long j, @dza dm6<? extends ri8> dm6Var, @dza dm6<d5g> dm6Var2) {
        this.a = j;
        this.b = dm6Var;
        this.c = dm6Var2;
    }

    private final synchronized int getLastVisibleOffset(d5g d5gVar) {
        int lineCount;
        try {
            if (this.d != d5gVar) {
                if (!d5gVar.getDidOverflowHeight() || d5gVar.getMultiParagraph().getDidExceedMaxLines()) {
                    lineCount = d5gVar.getLineCount() - 1;
                } else {
                    int iCoerceAtMost = y6d.coerceAtMost(d5gVar.getLineForVerticalPosition(xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g())), d5gVar.getLineCount() - 1);
                    while (iCoerceAtMost >= 0 && d5gVar.getLineTop(iCoerceAtMost) >= xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g())) {
                        iCoerceAtMost--;
                    }
                    lineCount = y6d.coerceAtLeast(iCoerceAtMost, 0);
                }
                this.e = d5gVar.getLineEnd(lineCount, true);
                this.d = d5gVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    @Override // defpackage.bde
    public void appendSelectableInfoToBuilder(@dza vde vdeVar) {
        d5g d5gVarInvoke;
        ri8 layoutCoordinates = getLayoutCoordinates();
        if (layoutCoordinates == null || (d5gVarInvoke = this.c.invoke()) == null) {
            return;
        }
        ri8 containerCoordinates = vdeVar.getContainerCoordinates();
        kib.a aVar = kib.b;
        long jMo1627localPositionOfR5De75A = containerCoordinates.mo1627localPositionOfR5De75A(layoutCoordinates, aVar.m2915getZeroF1C5BW0());
        xma.m5226appendSelectableInfoParwq6A(vdeVar, d5gVarInvoke, kib.m2903minusMKHz9U(vdeVar.m4845getCurrentPositionF1C5BW0(), jMo1627localPositionOfR5De75A), oib.m3588isUnspecifiedk4lQ0M(vdeVar.m4846getPreviousHandlePositionF1C5BW0()) ? aVar.m2914getUnspecifiedF1C5BW0() : kib.m2903minusMKHz9U(vdeVar.m4846getPreviousHandlePositionF1C5BW0(), jMo1627localPositionOfR5De75A), getSelectableId());
    }

    @Override // defpackage.bde
    @dza
    public ocd getBoundingBox(int i) {
        int length;
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke != null && (length = d5gVarInvoke.getLayoutInput().getText().length()) >= 1) {
            return d5gVarInvoke.getBoundingBox(y6d.coerceIn(i, 0, length - 1));
        }
        return ocd.e.getZero();
    }

    @Override // defpackage.bde
    public float getCenterYForOffset(int i) {
        int lineForOffset;
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke == null || (lineForOffset = d5gVarInvoke.getLineForOffset(i)) >= d5gVarInvoke.getLineCount()) {
            return -1.0f;
        }
        float lineTop = d5gVarInvoke.getLineTop(lineForOffset);
        return ((d5gVarInvoke.getLineBottom(lineForOffset) - lineTop) / 2) + lineTop;
    }

    @Override // defpackage.bde
    /* JADX INFO: renamed from: getHandlePosition-dBAh8RU */
    public long mo880getHandlePositiondBAh8RU(@dza fde fdeVar, boolean z) {
        d5g d5gVarInvoke;
        if ((z && fdeVar.getStart().getSelectableId() != getSelectableId()) || (!z && fdeVar.getEnd().getSelectableId() != getSelectableId())) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        if (getLayoutCoordinates() != null && (d5gVarInvoke = this.c.invoke()) != null) {
            return o6g.getSelectionHandleCoordinates(d5gVarInvoke, y6d.coerceIn((z ? fdeVar.getStart() : fdeVar.getEnd()).getOffset(), 0, getLastVisibleOffset(d5gVarInvoke)), z, fdeVar.getHandlesCrossed());
        }
        return kib.b.m2914getUnspecifiedF1C5BW0();
    }

    @Override // defpackage.bde
    @k1b
    public ri8 getLayoutCoordinates() {
        ri8 ri8VarInvoke = this.b.invoke();
        if (ri8VarInvoke == null || !ri8VarInvoke.isAttached()) {
            return null;
        }
        return ri8VarInvoke;
    }

    @Override // defpackage.bde
    public float getLineLeft(int i) {
        int lineForOffset;
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke != null && (lineForOffset = d5gVarInvoke.getLineForOffset(i)) < d5gVarInvoke.getLineCount()) {
            return d5gVarInvoke.getLineLeft(lineForOffset);
        }
        return -1.0f;
    }

    @Override // defpackage.bde
    public float getLineRight(int i) {
        int lineForOffset;
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke != null && (lineForOffset = d5gVarInvoke.getLineForOffset(i)) < d5gVarInvoke.getLineCount()) {
            return d5gVarInvoke.getLineRight(lineForOffset);
        }
        return -1.0f;
    }

    @Override // defpackage.bde
    /* JADX INFO: renamed from: getRangeOfLineContaining--jx7JFs */
    public long mo881getRangeOfLineContainingjx7JFs(int i) {
        int lastVisibleOffset;
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke != null && (lastVisibleOffset = getLastVisibleOffset(d5gVarInvoke)) >= 1) {
            int lineForOffset = d5gVarInvoke.getLineForOffset(y6d.coerceIn(i, 0, lastVisibleOffset - 1));
            return f6g.TextRange(d5gVarInvoke.getLineStart(lineForOffset), d5gVarInvoke.getLineEnd(lineForOffset, true));
        }
        return e6g.b.m1558getZerod9O1mEE();
    }

    @Override // defpackage.bde
    @k1b
    public fde getSelectAllSelection() {
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke == null) {
            return null;
        }
        int length = d5gVarInvoke.getLayoutInput().getText().length();
        return new fde(new fde.a(d5gVarInvoke.getBidiRunDirection(0), 0, getSelectableId()), new fde.a(d5gVarInvoke.getBidiRunDirection(Math.max(length - 1, 0)), length, getSelectableId()), false);
    }

    @Override // defpackage.bde
    public long getSelectableId() {
        return this.a;
    }

    @Override // defpackage.bde
    @dza
    public iz getText() {
        d5g d5gVarInvoke = this.c.invoke();
        return d5gVarInvoke == null ? new iz("", null, null, 6, null) : d5gVarInvoke.getLayoutInput().getText();
    }

    @Override // defpackage.bde
    public int getLastVisibleOffset() {
        d5g d5gVarInvoke = this.c.invoke();
        if (d5gVarInvoke == null) {
            return 0;
        }
        return getLastVisibleOffset(d5gVarInvoke);
    }
}
