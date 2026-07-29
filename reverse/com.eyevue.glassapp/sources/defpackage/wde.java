package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wde {
    public static final int a = -1;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s64.values().length];
            try {
                iArr[s64.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s64.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s64.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<dde, u1h> {
        public final /* synthetic */ gdd.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.a aVar) {
            super(1);
            this.a = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dde ddeVar) {
            invoke2(ddeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dde ddeVar) {
            if (ddeVar.getInputText().length() > 0) {
                this.a.a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hnd getTextDirectionForOffset(d5g d5gVar, int i) {
        return isOffsetAnEmptyLine(d5gVar, i) ? d5gVar.getParagraphDirection(i) : d5gVar.getBidiRunDirection(i);
    }

    @dza
    /* JADX INFO: renamed from: getTextFieldSelectionLayout-RcvT-LA, reason: not valid java name */
    public static final ude m5031getTextFieldSelectionLayoutRcvTLA(@dza d5g d5gVar, int i, int i2, int i3, long j, boolean z, boolean z2) {
        return new m2f(z2, 1, 1, z ? null : new fde(new fde.a(getTextDirectionForOffset(d5gVar, e6g.m1553getStartimpl(j)), e6g.m1553getStartimpl(j), 1L), new fde.a(getTextDirectionForOffset(d5gVar, e6g.m1548getEndimpl(j)), e6g.m1548getEndimpl(j), 1L), e6g.m1552getReversedimpl(j)), new dde(1L, 1, i, i2, i3, d5gVar));
    }

    public static final boolean isCollapsed(@k1b fde fdeVar, @k1b ude udeVar) {
        if (fdeVar == null || udeVar == null) {
            return true;
        }
        if (fdeVar.getStart().getSelectableId() == fdeVar.getEnd().getSelectableId()) {
            return fdeVar.getStart().getOffset() == fdeVar.getEnd().getOffset();
        }
        if ((fdeVar.getHandlesCrossed() ? fdeVar.getStart() : fdeVar.getEnd()).getOffset() != 0) {
            return false;
        }
        if (udeVar.getFirstInfo().getTextLength() != (fdeVar.getHandlesCrossed() ? fdeVar.getEnd() : fdeVar.getStart()).getOffset()) {
            return false;
        }
        gdd.a aVar = new gdd.a();
        aVar.a = true;
        udeVar.forEachMiddleInfo(new b(aVar));
        return aVar.a;
    }

    private static final boolean isOffsetAnEmptyLine(d5g d5gVar, int i) {
        if (d5gVar.getLayoutInput().getText().length() == 0) {
            return true;
        }
        int lineForOffset = d5gVar.getLineForOffset(i);
        return (i == 0 || lineForOffset != d5gVar.getLineForOffset(i + (-1))) && (i == d5gVar.getLayoutInput().getText().length() || lineForOffset != d5gVar.getLineForOffset(i + 1));
    }

    @dza
    public static final s64 resolve2dDirection(@dza s64 s64Var, @dza s64 s64Var2) {
        int[] iArr = a.a;
        int i = iArr[s64Var2.ordinal()];
        if (i == 1) {
            return s64.BEFORE;
        }
        if (i != 2) {
            if (i == 3) {
                return s64.AFTER;
            }
            throw new ixa();
        }
        int i2 = iArr[s64Var.ordinal()];
        if (i2 == 1) {
            return s64.BEFORE;
        }
        if (i2 == 2) {
            return s64.ON;
        }
        if (i2 == 3) {
            return s64.AFTER;
        }
        throw new ixa();
    }
}
