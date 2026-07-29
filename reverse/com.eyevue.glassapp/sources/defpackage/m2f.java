package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m2f implements ude {

    @dza
    public static final a f = new a(null);
    public static final int g = 1;
    public static final long h = 1;
    public final boolean a;
    public final int b;
    public final int c;

    @k1b
    public final fde d;

    @dza
    public final dde e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public m2f(boolean z, int i, int i2, @k1b fde fdeVar, @dza dde ddeVar) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = fdeVar;
        this.e = ddeVar;
    }

    @Override // defpackage.ude
    @dza
    public f89<fde> createSubSelections(@dza fde fdeVar) {
        if ((!fdeVar.getHandlesCrossed() && fdeVar.getStart().getOffset() > fdeVar.getEnd().getOffset()) || (fdeVar.getHandlesCrossed() && fdeVar.getStart().getOffset() <= fdeVar.getEnd().getOffset())) {
            fdeVar = fde.copy$default(fdeVar, null, null, !fdeVar.getHandlesCrossed(), 3, null);
        }
        return g89.longObjectMapOf(this.e.getSelectableId(), fdeVar);
    }

    @Override // defpackage.ude
    public void forEachMiddleInfo(@dza gm6<? super dde, u1h> gm6Var) {
    }

    @Override // defpackage.ude
    @dza
    public t83 getCrossStatus() {
        if (getStartSlot() < getEndSlot()) {
            return t83.NOT_CROSSED;
        }
        return getStartSlot() > getEndSlot() ? t83.CROSSED : this.e.getRawCrossStatus();
    }

    @Override // defpackage.ude
    @dza
    public dde getCurrentInfo() {
        return this.e;
    }

    @Override // defpackage.ude
    @dza
    public dde getEndInfo() {
        return this.e;
    }

    @Override // defpackage.ude
    public int getEndSlot() {
        return this.c;
    }

    @Override // defpackage.ude
    @dza
    public dde getFirstInfo() {
        return this.e;
    }

    @Override // defpackage.ude
    @dza
    public dde getLastInfo() {
        return this.e;
    }

    @Override // defpackage.ude
    @k1b
    public fde getPreviousSelection() {
        return this.d;
    }

    @Override // defpackage.ude
    public int getSize() {
        return 1;
    }

    @Override // defpackage.ude
    @dza
    public dde getStartInfo() {
        return this.e;
    }

    @Override // defpackage.ude
    public int getStartSlot() {
        return this.b;
    }

    @Override // defpackage.ude
    public boolean isStartHandle() {
        return this.a;
    }

    @Override // defpackage.ude
    public boolean shouldRecomputeSelection(@k1b ude udeVar) {
        if (getPreviousSelection() != null && udeVar != null && (udeVar instanceof m2f)) {
            m2f m2fVar = (m2f) udeVar;
            if (getStartSlot() == m2fVar.getStartSlot() && getEndSlot() == m2fVar.getEndSlot() && isStartHandle() == m2fVar.isStartHandle() && !this.e.shouldRecomputeSelection(m2fVar.e)) {
                return false;
            }
        }
        return true;
    }

    @dza
    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + isStartHandle() + ", crossed=" + getCrossStatus() + ", info=\n\t" + this.e + ')';
    }
}
