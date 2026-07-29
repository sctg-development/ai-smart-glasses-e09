package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotReader\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n*L\n1#1,4151:1\n33#2,7:4152\n33#2,7:4159\n33#2,7:4166\n33#2,7:4173\n4551#3,7:4180\n4551#3,7:4187\n4551#3,7:4194\n4551#3,7:4201\n4551#3,7:4208\n4018#4,6:4215\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotReader\n*L\n1078#1:4152,7\n1149#1:4159,7\n1169#1:4166,7\n1196#1:4173,7\n1205#1:4180,7\n1215#1:4187,7\n1225#1:4194,7\n1244#1:4201,7\n1258#1:4208,7\n1311#1:4215,6\n*E\n"})
public final class c5f {
    public static final int p = 8;

    @dza
    public final d5f a;

    @dza
    public final int[] b;
    public final int c;

    @dza
    public final Object[] d;
    public final int e;

    @k1b
    public HashMap<ao, dz6> f;
    public boolean g;
    public int h;
    public int i;
    public int j;

    @dza
    public final bv7 k;
    public int l;
    public int m;
    public int n;
    public boolean o;

    public c5f(@dza d5f d5fVar) {
        this.a = d5fVar;
        this.b = d5fVar.getGroups();
        int groupsSize = d5fVar.getGroupsSize();
        this.c = groupsSize;
        this.d = d5fVar.getSlots();
        this.e = d5fVar.getSlotsSize();
        this.i = groupsSize;
        this.j = -1;
        this.k = new bv7();
    }

    public static /* synthetic */ ao anchor$default(c5f c5fVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = c5fVar.h;
        }
        return c5fVar.anchor(i);
    }

    private final Object aux(int[] iArr, int i) {
        return f5f.hasAux(iArr, i) ? this.d[f5f.auxIndex(iArr, i)] : jm2.a.getEmpty();
    }

    private final Object objectKey(int[] iArr, int i) {
        if (f5f.hasObjectKey(iArr, i)) {
            return this.d[f5f.objectKeyIndex(iArr, i)];
        }
        return null;
    }

    @dza
    public final ao anchor(int i) {
        ArrayList<ao> anchors$runtime_release = this.a.getAnchors$runtime_release();
        int iSearch = f5f.search(anchors$runtime_release, i, this.c);
        if (iSearch >= 0) {
            return anchors$runtime_release.get(iSearch);
        }
        ao aoVar = new ao(i);
        anchors$runtime_release.add(-(iSearch + 1), aoVar);
        return aoVar;
    }

    public final void beginEmpty() {
        this.l++;
    }

    public final void close() {
        this.g = true;
        this.a.close$runtime_release(this, this.f);
    }

    public final boolean containsMark(int i) {
        return f5f.containsMark(this.b, i);
    }

    public final void endEmpty() {
        if (!(this.l > 0)) {
            gqc.throwIllegalArgumentException("Unbalanced begin/end empty");
        }
        this.l--;
    }

    public final void endGroup() {
        if (this.l == 0) {
            if (!(this.h == this.i)) {
                qm2.composeImmediateRuntimeError("endGroup() not called at the end of a group");
            }
            int iParentAnchor = f5f.parentAnchor(this.b, this.j);
            this.j = iParentAnchor;
            this.i = iParentAnchor < 0 ? this.c : f5f.groupSize(this.b, iParentAnchor) + iParentAnchor;
            int iPop = this.k.pop();
            if (iPop < 0) {
                this.m = 0;
                this.n = 0;
            } else {
                this.m = iPop;
                this.n = iParentAnchor >= this.c - 1 ? this.e : f5f.dataAnchor(this.b, iParentAnchor + 1);
            }
        }
    }

    @dza
    public final List<ee8> extractKeys() {
        ArrayList arrayList = new ArrayList();
        if (this.l > 0) {
            return arrayList;
        }
        int iGroupSize = this.h;
        int i = 0;
        while (iGroupSize < this.i) {
            arrayList.add(new ee8(f5f.key(this.b, iGroupSize), objectKey(this.b, iGroupSize), iGroupSize, f5f.isNode(this.b, iGroupSize) ? 1 : f5f.nodeCount(this.b, iGroupSize), i));
            iGroupSize += f5f.groupSize(this.b, iGroupSize);
            i++;
        }
        return arrayList;
    }

    @k1b
    public final Object get(int i) {
        int i2 = this.m + i;
        return i2 < this.n ? this.d[i2] : jm2.a.getEmpty();
    }

    public final boolean getClosed() {
        return this.g;
    }

    public final int getCurrentEnd() {
        return this.i;
    }

    public final int getCurrentGroup() {
        return this.h;
    }

    @k1b
    public final Object getGroupAux() {
        int i = this.h;
        if (i < this.i) {
            return aux(this.b, i);
        }
        return 0;
    }

    public final int getGroupEnd() {
        return this.i;
    }

    public final int getGroupKey() {
        int i = this.h;
        if (i < this.i) {
            return f5f.key(this.b, i);
        }
        return 0;
    }

    @k1b
    public final Object getGroupNode() {
        int i = this.h;
        if (i < this.i) {
            return node(this.b, i);
        }
        return null;
    }

    @k1b
    public final Object getGroupObjectKey() {
        int i = this.h;
        if (i < this.i) {
            return objectKey(this.b, i);
        }
        return null;
    }

    public final int getGroupSize() {
        return f5f.groupSize(this.b, this.h);
    }

    public final int getGroupSlotCount() {
        int i = this.h;
        int iSlotAnchor = f5f.slotAnchor(this.b, i);
        int i2 = i + 1;
        return (i2 < this.c ? f5f.dataAnchor(this.b, i2) : this.e) - iSlotAnchor;
    }

    public final int getGroupSlotIndex() {
        return this.m - f5f.slotAnchor(this.b, this.j);
    }

    public final boolean getHadNext() {
        return this.o;
    }

    public final boolean getHasObjectKey() {
        int i = this.h;
        return i < this.i && f5f.hasObjectKey(this.b, i);
    }

    public final boolean getInEmpty() {
        return this.l > 0;
    }

    public final int getNodeCount() {
        return f5f.nodeCount(this.b, this.h);
    }

    public final int getParent() {
        return this.j;
    }

    public final int getParentNodes() {
        int i = this.j;
        if (i >= 0) {
            return f5f.nodeCount(this.b, i);
        }
        return 0;
    }

    public final int getRemainingSlots() {
        return this.n - this.m;
    }

    public final int getSize() {
        return this.c;
    }

    public final int getSlot() {
        return this.m - f5f.slotAnchor(this.b, this.j);
    }

    @dza
    public final d5f getTable$runtime_release() {
        return this.a;
    }

    @k1b
    public final Object groupAux(int i) {
        return aux(this.b, i);
    }

    public final int groupEnd(int i) {
        return i + f5f.groupSize(this.b, i);
    }

    @k1b
    public final Object groupGet(int i) {
        return groupGet(this.h, i);
    }

    public final int groupKey(int i) {
        return f5f.key(this.b, i);
    }

    @k1b
    public final Object groupObjectKey(int i) {
        return objectKey(this.b, i);
    }

    public final int groupSize(int i) {
        return f5f.groupSize(this.b, i);
    }

    public final boolean hasMark(int i) {
        return f5f.hasMark(this.b, i);
    }

    public final boolean hasObjectKey(int i) {
        return f5f.hasObjectKey(this.b, i);
    }

    public final boolean isGroupEnd() {
        return getInEmpty() || this.h == this.i;
    }

    public final boolean isNode() {
        return f5f.isNode(this.b, this.h);
    }

    @k1b
    public final Object next() {
        int i;
        if (this.l > 0 || (i = this.m) >= this.n) {
            this.o = false;
            return jm2.a.getEmpty();
        }
        this.o = true;
        Object[] objArr = this.d;
        this.m = i + 1;
        return objArr[i];
    }

    @k1b
    public final Object node(int i) {
        if (f5f.isNode(this.b, i)) {
            return node(this.b, i);
        }
        return null;
    }

    public final int nodeCount(int i) {
        return f5f.nodeCount(this.b, i);
    }

    public final int parent(int i) {
        return f5f.parentAnchor(this.b, i);
    }

    public final int parentOf(int i) {
        if (!(i >= 0 && i < this.c)) {
            gqc.throwIllegalArgumentException("Invalid group index " + i);
        }
        return f5f.parentAnchor(this.b, i);
    }

    public final void reposition(int i) {
        if (!(this.l == 0)) {
            qm2.composeImmediateRuntimeError("Cannot reposition while in an empty region");
        }
        this.h = i;
        int iParentAnchor = i < this.c ? f5f.parentAnchor(this.b, i) : -1;
        this.j = iParentAnchor;
        if (iParentAnchor < 0) {
            this.i = this.c;
        } else {
            this.i = iParentAnchor + f5f.groupSize(this.b, iParentAnchor);
        }
        this.m = 0;
        this.n = 0;
    }

    public final void restoreParent(int i) {
        int iGroupSize = f5f.groupSize(this.b, i) + i;
        int i2 = this.h;
        if (!(i2 >= i && i2 <= iGroupSize)) {
            qm2.composeImmediateRuntimeError("Index " + i + " is not a parent of " + i2);
        }
        this.j = i;
        this.i = iGroupSize;
        this.m = 0;
        this.n = 0;
    }

    public final int skipGroup() {
        if (!(this.l == 0)) {
            qm2.composeImmediateRuntimeError("Cannot skip while in an empty region");
        }
        int iNodeCount = f5f.isNode(this.b, this.h) ? 1 : f5f.nodeCount(this.b, this.h);
        int i = this.h;
        this.h = i + f5f.groupSize(this.b, i);
        return iNodeCount;
    }

    public final void skipToGroupEnd() {
        if (!(this.l == 0)) {
            qm2.composeImmediateRuntimeError("Cannot skip the enclosing group while in an empty region");
        }
        this.h = this.i;
        this.m = 0;
        this.n = 0;
    }

    public final void startGroup() {
        dz6 dz6Var;
        if (this.l <= 0) {
            int i = this.j;
            int i2 = this.h;
            if (!(f5f.parentAnchor(this.b, i2) == i)) {
                gqc.throwIllegalArgumentException("Invalid slot table detected");
            }
            HashMap<ao, dz6> map = this.f;
            if (map != null && (dz6Var = map.get(anchor(i))) != null) {
                dz6Var.reportGroup(this.a, i2);
            }
            bv7 bv7Var = this.k;
            int i3 = this.m;
            int i4 = this.n;
            if (i3 == 0 && i4 == 0) {
                bv7Var.push(-1);
            } else {
                bv7Var.push(i3);
            }
            this.j = i2;
            this.i = f5f.groupSize(this.b, i2) + i2;
            int i5 = i2 + 1;
            this.h = i5;
            this.m = f5f.slotAnchor(this.b, i2);
            this.n = i2 >= this.c - 1 ? this.e : f5f.dataAnchor(this.b, i5);
        }
    }

    public final void startNode() {
        if (this.l <= 0) {
            if (!f5f.isNode(this.b, this.h)) {
                gqc.throwIllegalArgumentException("Expected a node group");
            }
            startGroup();
        }
    }

    @dza
    public String toString() {
        return "SlotReader(current=" + this.h + ", key=" + getGroupKey() + ", parent=" + this.j + ", end=" + this.i + ')';
    }

    private final Object node(int[] iArr, int i) {
        return f5f.isNode(iArr, i) ? this.d[f5f.nodeIndex(iArr, i)] : jm2.a.getEmpty();
    }

    @k1b
    public final Object groupGet(int i, int i2) {
        int iSlotAnchor = f5f.slotAnchor(this.b, i);
        int i3 = i + 1;
        int i4 = iSlotAnchor + i2;
        return i4 < (i3 < this.c ? f5f.dataAnchor(this.b, i3) : this.e) ? this.d[i4] : jm2.a.getEmpty();
    }

    public final int groupKey(@dza ao aoVar) {
        if (aoVar.getValid()) {
            return f5f.key(this.b, this.a.anchorIndex(aoVar));
        }
        return 0;
    }

    public final boolean isNode(int i) {
        return f5f.isNode(this.b, i);
    }
}
