package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,484:1\n4551#2,7:485\n4551#2,7:492\n4551#2,7:499\n4551#2,7:506\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n*L\n167#1:485,7\n248#1:492,7\n318#1:499,7\n466#1:506,7\n*E\n"})
public final class lm2 {

    @dza
    public static final a m = new a(null);
    public static final int n = 8;
    public static final int o = -2;

    @dza
    public final om2 a;

    @dza
    public vr1 b;
    public boolean c;
    public int f;
    public int g;
    public int l;

    @dza
    public final bv7 d = new bv7();
    public boolean e = true;

    @dza
    public hdf<Object> h = new hdf<>();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public lm2(@dza om2 om2Var, @dza vr1 vr1Var) {
        this.a = om2Var;
        this.b = vr1Var;
    }

    public static /* synthetic */ void a(lm2 lm2Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        lm2Var.pushSlotTableOperationPreamble(z);
    }

    public static /* synthetic */ void b(lm2 lm2Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        lm2Var.realizeOperationLocation(z);
    }

    private final void ensureGroupStarted(ao aoVar) {
        a(this, false, 1, null);
        this.b.pushEnsureGroupStarted(aoVar);
        this.c = true;
    }

    private final void ensureRootStarted() {
        if (this.c || !this.e) {
            return;
        }
        a(this, false, 1, null);
        this.b.pushEnsureRootStarted();
        this.c = true;
    }

    private final c5f getReader() {
        return this.a.getReader$runtime_release();
    }

    public static /* synthetic */ void includeOperationsIn$default(lm2 lm2Var, vr1 vr1Var, tu7 tu7Var, int i, Object obj) {
        if ((i & 2) != 0) {
            tu7Var = null;
        }
        lm2Var.includeOperationsIn(vr1Var, tu7Var);
    }

    private final void pushApplierOperationPreamble() {
        pushPendingUpsAndDowns();
    }

    private final void pushPendingUpsAndDowns() {
        int i = this.g;
        if (i > 0) {
            this.b.pushUps(i);
            this.g = 0;
        }
        if (this.h.isNotEmpty()) {
            this.b.pushDowns(this.h.toArray());
            this.h.clear();
        }
    }

    private final void pushSlotEditingOperationPreamble() {
        b(this, false, 1, null);
        recordSlotEditing();
    }

    private final void pushSlotTableOperationPreamble(boolean z) {
        realizeOperationLocation(z);
    }

    private final void realizeMoveNode(int i, int i2, int i3) {
        pushApplierOperationPreamble();
        this.b.pushMoveNode(i, i2, i3);
    }

    private final void realizeNodeMovementOperations() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                realizeRemoveNode(i2, i);
                this.i = -1;
            } else {
                realizeMoveNode(this.k, this.j, i);
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    private final void realizeOperationLocation(boolean z) {
        int parent = z ? getReader().getParent() : getReader().getCurrentGroup();
        int i = parent - this.f;
        if (!(i >= 0)) {
            qm2.composeImmediateRuntimeError("Tried to seek backward");
        }
        if (i > 0) {
            this.b.pushAdvanceSlotsBy(i);
            this.f = parent;
        }
    }

    private final void realizeRemoveNode(int i, int i2) {
        pushApplierOperationPreamble();
        this.b.pushRemoveNode(i, i2);
    }

    public final void appendValue(@dza ao aoVar, @k1b Object obj) {
        this.b.pushAppendValue(aoVar, obj);
    }

    public final void copyNodesToNewAnchorLocation(@dza List<? extends Object> list, @dza tu7 tu7Var) {
        this.b.pushCopyNodesToNewAnchorLocation(list, tu7Var);
    }

    public final void copySlotTableToAnchorLocation(@k1b bka bkaVar, @dza jn2 jn2Var, @dza cka ckaVar, @dza cka ckaVar2) {
        this.b.pushCopySlotTableToAnchorLocation(bkaVar, jn2Var, ckaVar, ckaVar2);
    }

    public final void deactivateCurrentGroup() {
        a(this, false, 1, null);
        this.b.pushDeactivateCurrentGroup();
    }

    public final void determineMovableContentNodeIndex(@dza tu7 tu7Var, @dza ao aoVar) {
        pushPendingUpsAndDowns();
        this.b.pushDetermineMovableContentNodeIndex(tu7Var, aoVar);
    }

    public final void endCompositionScope(@dza gm6<? super in2, u1h> gm6Var, @dza in2 in2Var) {
        this.b.pushEndCompositionScope(gm6Var, in2Var);
    }

    public final void endCurrentGroup() {
        int parent = getReader().getParent();
        if (!(this.d.peekOr(-1) <= parent)) {
            qm2.composeImmediateRuntimeError("Missed recording an endGroup");
        }
        if (this.d.peekOr(-1) == parent) {
            a(this, false, 1, null);
            this.d.pop();
            this.b.pushEndCurrentGroup();
        }
    }

    public final void endMovableContentPlacement() {
        this.b.pushEndMovableContentPlacement();
        this.f = 0;
    }

    public final void endNodeMovement() {
        realizeNodeMovementOperations();
    }

    public final void endNodeMovementAndDeleteNode(int i, int i2) {
        endNodeMovement();
        pushPendingUpsAndDowns();
        int iNodeCount = getReader().isNode(i2) ? 1 : getReader().nodeCount(i2);
        if (iNodeCount > 0) {
            removeNode(i, iNodeCount);
        }
    }

    public final void endRoot() {
        if (this.c) {
            a(this, false, 1, null);
            a(this, false, 1, null);
            this.b.pushEndCurrentGroup();
            this.c = false;
        }
    }

    public final void finalizeComposition() {
        pushPendingUpsAndDowns();
        if (this.d.isEmpty()) {
            return;
        }
        qm2.composeImmediateRuntimeError("Missed recording an endGroup()");
    }

    @dza
    public final vr1 getChangeList() {
        return this.b;
    }

    public final boolean getImplicitRootStart() {
        return this.e;
    }

    public final boolean getPastParent() {
        return getReader().getParent() - this.f < 0;
    }

    public final void includeOperationsIn(@dza vr1 vr1Var, @k1b tu7 tu7Var) {
        this.b.pushExecuteOperationsIn(vr1Var, tu7Var);
    }

    public final void insertSlots(@dza ao aoVar, @dza d5f d5fVar) {
        pushPendingUpsAndDowns();
        pushSlotEditingOperationPreamble();
        realizeNodeMovementOperations();
        this.b.pushInsertSlots(aoVar, d5fVar);
    }

    public final void moveCurrentGroup(int i) {
        pushSlotEditingOperationPreamble();
        this.b.pushMoveCurrentGroup(i);
    }

    public final void moveDown(@k1b Object obj) {
        realizeNodeMovementOperations();
        this.h.push(obj);
    }

    public final void moveNode(int i, int i2, int i3) {
        if (i3 > 0) {
            int i4 = this.l;
            if (i4 > 0 && this.j == i - i4 && this.k == i2 - i4) {
                this.l = i4 + i3;
                return;
            }
            realizeNodeMovementOperations();
            this.j = i;
            this.k = i2;
            this.l = i3;
        }
    }

    public final void moveReaderRelativeTo(int i) {
        this.f += i - getReader().getCurrentGroup();
    }

    public final void moveReaderToAbsolute(int i) {
        this.f = i;
    }

    public final void moveUp() {
        realizeNodeMovementOperations();
        if (this.h.isNotEmpty()) {
            this.h.pop();
        } else {
            this.g++;
        }
    }

    public final void recordSlotEditing() {
        c5f reader;
        int parent;
        if (getReader().getSize() <= 0 || this.d.peekOr(-2) == (parent = (reader = getReader()).getParent())) {
            return;
        }
        ensureRootStarted();
        if (parent > 0) {
            ao aoVarAnchor = reader.anchor(parent);
            this.d.push(parent);
            ensureGroupStarted(aoVarAnchor);
        }
    }

    public final void releaseMovableContent() {
        pushPendingUpsAndDowns();
        if (this.c) {
            skipToEndOfCurrentGroup();
            endRoot();
        }
    }

    public final void releaseMovableGroupAtCurrent(@dza nz2 nz2Var, @dza jn2 jn2Var, @dza cka ckaVar) {
        this.b.pushReleaseMovableGroupAtCurrent(nz2Var, jn2Var, ckaVar);
    }

    public final void remember(@dza cgd cgdVar) {
        this.b.pushRemember(cgdVar);
    }

    public final void removeCurrentGroup() {
        pushSlotEditingOperationPreamble();
        this.b.pushRemoveCurrentGroup();
        this.f += getReader().getGroupSize();
    }

    public final void removeNode(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                qm2.composeImmediateRuntimeError("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            realizeNodeMovementOperations();
            this.i = i;
            this.l = i2;
        }
    }

    public final void resetSlots() {
        this.b.pushResetSlots();
    }

    public final void resetTransientState() {
        this.c = false;
        this.d.clear();
        this.f = 0;
    }

    public final void setChangeList(@dza vr1 vr1Var) {
        this.b = vr1Var;
    }

    public final void setImplicitRootStart(boolean z) {
        this.e = z;
    }

    public final void sideEffect(@dza dm6<u1h> dm6Var) {
        this.b.pushSideEffect(dm6Var);
    }

    public final void skipToEndOfCurrentGroup() {
        this.b.pushSkipToEndOfCurrentGroup();
    }

    public final void trimValues(int i) {
        if (i > 0) {
            pushSlotEditingOperationPreamble();
            this.b.pushTrimValues(i);
        }
    }

    public final void updateAnchoredValue(@k1b Object obj, @dza ao aoVar, int i) {
        this.b.pushUpdateAnchoredValue(obj, aoVar, i);
    }

    public final void updateAuxData(@k1b Object obj) {
        a(this, false, 1, null);
        this.b.pushUpdateAuxData(obj);
    }

    public final <T, V> void updateNode(V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        pushApplierOperationPreamble();
        this.b.pushUpdateNode(v, wm6Var);
    }

    public final void updateValue(@k1b Object obj, int i) {
        pushSlotTableOperationPreamble(true);
        this.b.pushUpdateValue(obj, i);
    }

    public final void useNode(@k1b Object obj) {
        pushApplierOperationPreamble();
        this.b.pushUseNode(obj);
    }

    public final void withChangeList(@dza vr1 vr1Var, @dza dm6<u1h> dm6Var) {
        vr1 changeList = getChangeList();
        try {
            setChangeList(vr1Var);
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            setChangeList(changeList);
            wp7.finallyEnd(1);
        }
    }

    public final void withoutImplicitRootStart(@dza dm6<u1h> dm6Var) {
        boolean implicitRootStart = getImplicitRootStart();
        try {
            setImplicitRootStart(false);
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            setImplicitRootStart(implicitRootStart);
            wp7.finallyEnd(1);
        }
    }

    public final void insertSlots(@dza ao aoVar, @dza d5f d5fVar, @dza gr5 gr5Var) {
        pushPendingUpsAndDowns();
        pushSlotEditingOperationPreamble();
        realizeNodeMovementOperations();
        this.b.pushInsertSlots(aoVar, d5fVar, gr5Var);
    }
}
