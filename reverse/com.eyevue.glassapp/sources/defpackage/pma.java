package defpackage;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,733:1\n1#2:734\n69#3,6:735\n*S KotlinDebug\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n*L\n270#1:735,6\n*E\n"})
public final class pma implements ude {

    @dza
    public final v79 a;

    @dza
    public final List<dde> b;
    public final int c;
    public final int d;
    public final boolean e;

    @k1b
    public final fde f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[t83.values().length];
            try {
                iArr[t83.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t83.NOT_CROSSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t83.CROSSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<dde, u1h> {
        public final /* synthetic */ epa<fde> b;
        public final /* synthetic */ fde c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(epa<fde> epaVar, fde fdeVar) {
            super(1);
            this.b = epaVar;
            this.c = fdeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dde ddeVar) {
            invoke2(ddeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dde ddeVar) {
            pma.this.createAndPutSubSelection(this.b, this.c, ddeVar, 0, ddeVar.getTextLength());
        }
    }

    public pma(@dza v79 v79Var, @dza List<dde> list, int i, int i2, boolean z, @k1b fde fdeVar) {
        this.a = v79Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = fdeVar;
        if (list.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + jo7.c).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndPutSubSelection(epa<fde> epaVar, fde fdeVar, dde ddeVar, int i, int i2) {
        fde fdeVarMakeSingleLayoutSelection = fdeVar.getHandlesCrossed() ? ddeVar.makeSingleLayoutSelection(i2, i) : ddeVar.makeSingleLayoutSelection(i, i2);
        if (i <= i2) {
            epaVar.put(ddeVar.getSelectableId(), fdeVarMakeSingleLayoutSelection);
            return;
        }
        throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + fdeVarMakeSingleLayoutSelection).toString());
    }

    private final int getInfoListIndexBySelectableId(long j) {
        try {
            return this.a.get(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException("Invalid selectableId: " + j, e);
        }
    }

    private final boolean shouldAnyInfoRecomputeSelection(pma pmaVar) {
        if (getSize() != pmaVar.getSize()) {
            return true;
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (this.b.get(i).shouldRecomputeSelection(pmaVar.b.get(i))) {
                return true;
            }
        }
        return false;
    }

    private final int slotToIndex(int i, boolean z) {
        return (i - (!z ? 1 : 0)) / 2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    private final int startOrEndSlotToIndex(int i, boolean z) {
        int i2 = a.a[getCrossStatus().ordinal()];
        if (i2 == 1) {
            z = true;
        } else if (i2 != 2) {
            if (i2 != 3) {
                throw new ixa();
            }
            if (z) {
                z = false;
            } else {
                z = true;
            }
        }
        return slotToIndex(i, z);
    }

    @Override // defpackage.ude
    @dza
    public f89<fde> createSubSelections(@dza fde fdeVar) {
        if (fdeVar.getStart().getSelectableId() != fdeVar.getEnd().getSelectableId()) {
            epa<fde> epaVarMutableLongObjectMapOf = g89.mutableLongObjectMapOf();
            createAndPutSubSelection(epaVarMutableLongObjectMapOf, fdeVar, getFirstInfo(), (fdeVar.getHandlesCrossed() ? fdeVar.getEnd() : fdeVar.getStart()).getOffset(), getFirstInfo().getTextLength());
            forEachMiddleInfo(new b(epaVarMutableLongObjectMapOf, fdeVar));
            createAndPutSubSelection(epaVarMutableLongObjectMapOf, fdeVar, getLastInfo(), 0, (fdeVar.getHandlesCrossed() ? fdeVar.getStart() : fdeVar.getEnd()).getOffset());
            return epaVarMutableLongObjectMapOf;
        }
        if ((fdeVar.getHandlesCrossed() && fdeVar.getStart().getOffset() >= fdeVar.getEnd().getOffset()) || (!fdeVar.getHandlesCrossed() && fdeVar.getStart().getOffset() <= fdeVar.getEnd().getOffset())) {
            return g89.longObjectMapOf(fdeVar.getStart().getSelectableId(), fdeVar);
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + fdeVar).toString());
    }

    @Override // defpackage.ude
    public void forEachMiddleInfo(@dza gm6<? super dde, u1h> gm6Var) {
        int infoListIndexBySelectableId = getInfoListIndexBySelectableId(getFirstInfo().getSelectableId());
        int infoListIndexBySelectableId2 = getInfoListIndexBySelectableId(getLastInfo().getSelectableId());
        int i = infoListIndexBySelectableId + 1;
        if (i >= infoListIndexBySelectableId2) {
            return;
        }
        while (i < infoListIndexBySelectableId2) {
            gm6Var.invoke(this.b.get(i));
            i++;
        }
    }

    @Override // defpackage.ude
    @dza
    public t83 getCrossStatus() {
        if (getStartSlot() < getEndSlot()) {
            return t83.NOT_CROSSED;
        }
        return getStartSlot() > getEndSlot() ? t83.CROSSED : this.b.get(getStartSlot() / 2).getRawCrossStatus();
    }

    @Override // defpackage.ude
    @dza
    public dde getCurrentInfo() {
        return isStartHandle() ? getStartInfo() : getEndInfo();
    }

    @Override // defpackage.ude
    @dza
    public dde getEndInfo() {
        return this.b.get(startOrEndSlotToIndex(getEndSlot(), false));
    }

    @Override // defpackage.ude
    public int getEndSlot() {
        return this.d;
    }

    @Override // defpackage.ude
    @dza
    public dde getFirstInfo() {
        return getCrossStatus() == t83.CROSSED ? getEndInfo() : getStartInfo();
    }

    @dza
    public final List<dde> getInfoList() {
        return this.b;
    }

    @Override // defpackage.ude
    @dza
    public dde getLastInfo() {
        return getCrossStatus() == t83.CROSSED ? getStartInfo() : getEndInfo();
    }

    @Override // defpackage.ude
    @k1b
    public fde getPreviousSelection() {
        return this.f;
    }

    @dza
    public final v79 getSelectableIdToInfoListIndex() {
        return this.a;
    }

    @Override // defpackage.ude
    public int getSize() {
        return this.b.size();
    }

    @Override // defpackage.ude
    @dza
    public dde getStartInfo() {
        return this.b.get(startOrEndSlotToIndex(getStartSlot(), true));
    }

    @Override // defpackage.ude
    public int getStartSlot() {
        return this.c;
    }

    @Override // defpackage.ude
    public boolean isStartHandle() {
        return this.e;
    }

    @Override // defpackage.ude
    public boolean shouldRecomputeSelection(@k1b ude udeVar) {
        if (getPreviousSelection() != null && udeVar != null && (udeVar instanceof pma)) {
            pma pmaVar = (pma) udeVar;
            if (isStartHandle() == pmaVar.isStartHandle() && getStartSlot() == pmaVar.getStartSlot() && getEndSlot() == pmaVar.getEndSlot() && !shouldAnyInfoRecomputeSelection(pmaVar)) {
                return false;
            }
        }
        return true;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MultiSelectionLayout(isStartHandle=");
        sb.append(isStartHandle());
        sb.append(", startPosition=");
        boolean z = true;
        float f = 2;
        sb.append((getStartSlot() + 1) / f);
        sb.append(", endPosition=");
        sb.append((getEndSlot() + 1) / f);
        sb.append(", crossed=");
        sb.append(getCrossStatus());
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[\n\t");
        List<dde> list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            dde ddeVar = list.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(ddeVar);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        String string = sb2.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }
}
