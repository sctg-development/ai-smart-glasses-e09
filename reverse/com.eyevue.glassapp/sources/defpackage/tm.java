package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLayoutNodeAlignmentLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,247:1\n26#2:248\n*S KotlinDebug\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines\n*L\n138#1:248\n*E\n"})
public abstract class tm {
    public static final int j = 8;

    @dza
    public final um a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    @k1b
    public um h;

    @dza
    public final Map<pm, Integer> i;

    @p9f({"SMAP\nLayoutNodeAlignmentLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines$recalculate$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n215#2,2:248\n1855#3,2:250\n*S KotlinDebug\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/AlignmentLines$recalculate$1\n*L\n163#1:248,2\n170#1:250,2\n*E\n"})
    public static final class a extends ah8 implements gm6<um, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
            invoke2(umVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza um umVar) {
            if (umVar.isPlaced()) {
                if (umVar.getAlignmentLines().getDirty$ui_release()) {
                    umVar.layoutChildren();
                }
                Map map = umVar.getAlignmentLines().i;
                tm tmVar = tm.this;
                for (Map.Entry entry : map.entrySet()) {
                    tmVar.addAlignmentLine((pm) entry.getKey(), ((Number) entry.getValue()).intValue(), umVar.getInnerCoordinator());
                }
                nxa wrappedBy$ui_release = umVar.getInnerCoordinator().getWrappedBy$ui_release();
                t08.checkNotNull(wrappedBy$ui_release);
                while (!t08.areEqual(wrappedBy$ui_release, tm.this.getAlignmentLinesOwner().getInnerCoordinator())) {
                    Set<pm> setKeySet = tm.this.b(wrappedBy$ui_release).keySet();
                    tm tmVar2 = tm.this;
                    for (pm pmVar : setKeySet) {
                        tmVar2.addAlignmentLine(pmVar, tmVar2.c(wrappedBy$ui_release, pmVar), wrappedBy$ui_release);
                    }
                    wrappedBy$ui_release = wrappedBy$ui_release.getWrappedBy$ui_release();
                    t08.checkNotNull(wrappedBy$ui_release);
                }
            }
        }
    }

    public /* synthetic */ tm(um umVar, oo3 oo3Var) {
        this(umVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAlignmentLine(pm pmVar, int i, nxa nxaVar) {
        float f = i;
        long jOffset = oib.Offset(f, f);
        while (true) {
            jOffset = a(nxaVar, jOffset);
            nxaVar = nxaVar.getWrappedBy$ui_release();
            t08.checkNotNull(nxaVar);
            if (t08.areEqual(nxaVar, this.a.getInnerCoordinator())) {
                break;
            } else if (b(nxaVar).containsKey(pmVar)) {
                float fC = c(nxaVar, pmVar);
                jOffset = oib.Offset(fC, fC);
            }
        }
        int iRound = Math.round(pmVar instanceof u87 ? kib.m2900getYimpl(jOffset) : kib.m2899getXimpl(jOffset));
        Map<pm, Integer> map = this.i;
        if (map.containsKey(pmVar)) {
            iRound = qm.merge(pmVar, ((Number) pg9.getValue(this.i, pmVar)).intValue(), iRound);
        }
        map.put(pmVar, Integer.valueOf(iRound));
    }

    public abstract long a(@dza nxa nxaVar, long j2);

    @dza
    public abstract Map<pm, Integer> b(@dza nxa nxaVar);

    public abstract int c(@dza nxa nxaVar, @dza pm pmVar);

    @dza
    public final um getAlignmentLinesOwner() {
        return this.a;
    }

    public final boolean getDirty$ui_release() {
        return this.b;
    }

    @dza
    public final Map<pm, Integer> getLastCalculation() {
        return this.i;
    }

    public final boolean getPreviousUsedDuringParentLayout$ui_release() {
        return this.e;
    }

    public final boolean getQueried$ui_release() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean getRequired$ui_release() {
        recalculateQueryOwner();
        return this.h != null;
    }

    public final boolean getUsedByModifierLayout$ui_release() {
        return this.g;
    }

    public final boolean getUsedByModifierMeasurement$ui_release() {
        return this.f;
    }

    public final boolean getUsedDuringParentLayout$ui_release() {
        return this.d;
    }

    public final boolean getUsedDuringParentMeasurement$ui_release() {
        return this.c;
    }

    public final void onAlignmentsChanged() {
        this.b = true;
        um parentAlignmentLinesOwner = this.a.getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null) {
            return;
        }
        if (this.c) {
            parentAlignmentLinesOwner.requestMeasure();
        } else if (this.e || this.d) {
            parentAlignmentLinesOwner.requestLayout();
        }
        if (this.f) {
            this.a.requestMeasure();
        }
        if (this.g) {
            this.a.requestLayout();
        }
        parentAlignmentLinesOwner.getAlignmentLines().onAlignmentsChanged();
    }

    public final void recalculate() {
        this.i.clear();
        this.a.forEachChildAlignmentLinesOwner(new a());
        this.i.putAll(b(this.a.getInnerCoordinator()));
        this.b = false;
    }

    public final void recalculateQueryOwner() {
        um umVar;
        tm alignmentLines;
        tm alignmentLines2;
        if (getQueried$ui_release()) {
            umVar = this.a;
        } else {
            um parentAlignmentLinesOwner = this.a.getParentAlignmentLinesOwner();
            if (parentAlignmentLinesOwner == null) {
                return;
            }
            umVar = parentAlignmentLinesOwner.getAlignmentLines().h;
            if (umVar == null || !umVar.getAlignmentLines().getQueried$ui_release()) {
                um umVar2 = this.h;
                if (umVar2 == null || umVar2.getAlignmentLines().getQueried$ui_release()) {
                    return;
                }
                um parentAlignmentLinesOwner2 = umVar2.getParentAlignmentLinesOwner();
                if (parentAlignmentLinesOwner2 != null && (alignmentLines2 = parentAlignmentLinesOwner2.getAlignmentLines()) != null) {
                    alignmentLines2.recalculateQueryOwner();
                }
                um parentAlignmentLinesOwner3 = umVar2.getParentAlignmentLinesOwner();
                umVar = (parentAlignmentLinesOwner3 == null || (alignmentLines = parentAlignmentLinesOwner3.getAlignmentLines()) == null) ? null : alignmentLines.h;
            }
        }
        this.h = umVar;
    }

    public final void reset$ui_release() {
        this.b = true;
        this.c = false;
        this.e = false;
        this.d = false;
        this.f = false;
        this.g = false;
        this.h = null;
    }

    public final void setDirty$ui_release(boolean z) {
        this.b = z;
    }

    public final void setPreviousUsedDuringParentLayout$ui_release(boolean z) {
        this.e = z;
    }

    public final void setUsedByModifierLayout$ui_release(boolean z) {
        this.g = z;
    }

    public final void setUsedByModifierMeasurement$ui_release(boolean z) {
        this.f = z;
    }

    public final void setUsedDuringParentLayout$ui_release(boolean z) {
        this.d = z;
    }

    public final void setUsedDuringParentMeasurement$ui_release(boolean z) {
        this.c = z;
    }

    private tm(um umVar) {
        this.a = umVar;
        this.b = true;
        this.i = new HashMap();
    }
}
