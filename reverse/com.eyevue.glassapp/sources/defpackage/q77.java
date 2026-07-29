package defpackage;

import androidx.compose.ui.e;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 LongObjectMap.kt\nandroidx/collection/MutableLongObjectMap\n+ 4 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,647:1\n366#2,12:648\n728#3:660\n728#3:663\n1580#4:661\n1580#4:664\n1#5:662\n1#5:665\n382#6,4:666\n354#6,6:670\n364#6,3:677\n367#6,2:681\n387#6,2:683\n370#6,6:685\n389#6:691\n1810#7:676\n1672#7:680\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n*L\n77#1:648,12\n86#1:660\n101#1:663\n86#1:661\n101#1:664\n86#1:662\n101#1:665\n110#1:666,4\n110#1:670,6\n110#1:677,3\n110#1:681,2\n110#1:683,2\n110#1:685,6\n110#1:691\n110#1:676\n110#1:680\n*E\n"})
public final class q77 {
    public static final int d = 8;

    @dza
    public final ri8 a;

    @dza
    public final uxa b = new uxa();

    @dza
    public final epa<ppa<kxa>> c = new epa<>(10);

    public q77(@dza ri8 ri8Var) {
        this.a = ri8Var;
    }

    /* JADX INFO: renamed from: addHitPath-QJqDSyo$default, reason: not valid java name */
    public static /* synthetic */ void m3917addHitPathQJqDSyo$default(q77 q77Var, long j, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        q77Var.m3918addHitPathQJqDSyo(j, list, z);
    }

    public static /* synthetic */ boolean dispatchChanges$default(q77 q77Var, ry7 ry7Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return q77Var.dispatchChanges(ry7Var, z);
    }

    private final void removeInvalidPointerIdsAndChanges(long j, ppa<kxa> ppaVar) {
        this.b.removeInvalidPointerIdsAndChanges(j, ppaVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX INFO: renamed from: addHitPath-QJqDSyo, reason: not valid java name */
    public final void m3918addHitPathQJqDSyo(long j, @dza List<? extends e.d> list, boolean z) {
        epa<ppa<kxa>> epaVar;
        ppa<kxa> ppaVar;
        kxa kxaVar;
        uxa uxaVar = this.b;
        this.c.clear();
        int size = list.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            e.d dVar = list.get(i);
            if (z2) {
                pqa<kxa> children = uxaVar.getChildren();
                int size2 = children.getSize();
                if (size2 <= 0) {
                    kxaVar = null;
                    break;
                }
                kxa[] content = children.getContent();
                int i2 = 0;
                while (true) {
                    kxaVar = content[i2];
                    if (t08.areEqual(kxaVar.getModifierNode(), dVar)) {
                        break;
                    }
                    i2++;
                    if (i2 >= size2) {
                        kxaVar = null;
                        break;
                    }
                }
                kxa kxaVar2 = kxaVar;
                if (kxaVar2 != null) {
                    kxaVar2.markIsIn();
                    kxaVar2.getPointerIds().m3424add0FcD4WY(j);
                    epa<ppa<kxa>> epaVar2 = this.c;
                    ppa<kxa> ppaVar2 = epaVar2.get(j);
                    if (ppaVar2 == null) {
                        ppaVar2 = new ppa<>(0, 1, null);
                        epaVar2.set(j, ppaVar2);
                    }
                    ppaVar2.add(kxaVar2);
                    uxaVar = kxaVar2;
                } else {
                    z2 = false;
                    kxa kxaVar3 = new kxa(dVar);
                    kxaVar3.getPointerIds().m3424add0FcD4WY(j);
                    epaVar = this.c;
                    ppaVar = epaVar.get(j);
                    if (ppaVar == null) {
                        ppaVar = new ppa<>(0, 1, null);
                        epaVar.set(j, ppaVar);
                    }
                    ppaVar.add(kxaVar3);
                    uxaVar.getChildren().add(kxaVar3);
                    uxaVar = kxaVar3;
                }
            } else {
                kxa kxaVar4 = new kxa(dVar);
                kxaVar4.getPointerIds().m3424add0FcD4WY(j);
                epaVar = this.c;
                ppaVar = epaVar.get(j);
                if (ppaVar == null) {
                    ppaVar = new ppa<>(0, 1, null);
                    epaVar.set(j, ppaVar);
                }
                ppaVar.add(kxaVar4);
                uxaVar.getChildren().add(kxaVar4);
                uxaVar = kxaVar4;
            }
        }
        if (!z) {
            return;
        }
        epa<ppa<kxa>> epaVar3 = this.c;
        long[] jArr = epaVar3.b;
        Object[] objArr = epaVar3.c;
        long[] jArr2 = epaVar3.a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j2 = jArr2[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j2) < 128) {
                        int i6 = (i3 << 3) + i5;
                        removeInvalidPointerIdsAndChanges(jArr[i6], (ppa) objArr[i6]);
                    }
                    j2 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void clearPreviouslyHitModifierNodeCache() {
        this.b.clear();
    }

    public final boolean dispatchChanges(@dza ry7 ry7Var, boolean z) {
        if (this.b.buildCache(ry7Var.getChanges(), this.a, ry7Var, z)) {
            return this.b.dispatchFinalEventPass(ry7Var) || this.b.dispatchMainEventPass(ry7Var.getChanges(), this.a, ry7Var, z);
        }
        return false;
    }

    @dza
    public final uxa getRoot$ui_release() {
        return this.b;
    }

    public final void processCancel() {
        this.b.dispatchCancel();
        clearPreviouslyHitModifierNodeCache();
    }

    public final void removeDetachedPointerInputNodes() {
        this.b.removeDetachedPointerInputModifierNodes();
    }
}
