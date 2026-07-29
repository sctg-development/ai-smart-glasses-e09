package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,990:1\n174#2,5:991\n180#2,3:997\n174#2,5:1000\n180#2,3:1006\n1#3:996\n1#3:1005\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n*L\n922#1:991,5\n922#1:997,3\n980#1:1000,5\n980#1:1006,3\n922#1:996\n980#1:1005\n*E\n"})
public final class ipb {

    public static final class a implements qad {
        public final /* synthetic */ nz2 a;
        public final /* synthetic */ cka b;

        public a(nz2 nz2Var, cka ckaVar) {
            this.a = nz2Var;
            this.b = ckaVar;
        }

        @Override // defpackage.qad
        @dza
        public q18 invalidate(@dza nad nadVar, @k1b Object obj) {
            q18 q18VarInvalidate;
            nz2 nz2Var = this.a;
            qad qadVar = nz2Var instanceof qad ? (qad) nz2Var : null;
            if (qadVar == null || (q18VarInvalidate = qadVar.invalidate(nadVar, obj)) == null) {
                q18VarInvalidate = q18.IGNORED;
            }
            if (q18VarInvalidate != q18.IGNORED) {
                return q18VarInvalidate;
            }
            cka ckaVar = this.b;
            ckaVar.setInvalidations$runtime_release(d92.plus((Collection<? extends zvb>) ckaVar.getInvalidations$runtime_release(), rtg.to(nadVar, obj)));
            return q18.SCHEDULED;
        }

        @Override // defpackage.qad
        public void recomposeScopeReleased(@dza nad nadVar) {
        }

        @Override // defpackage.qad
        public void recordReadOf(@dza Object obj) {
        }
    }

    private static final int currentNodeIndex(g5f g5fVar) {
        int currentGroup = g5fVar.getCurrentGroup();
        int parent = g5fVar.getParent();
        while (parent >= 0 && !g5fVar.isNode(parent)) {
            parent = g5fVar.parent(parent);
        }
        int iGroupSize = parent + 1;
        int iNodeCount = 0;
        while (iGroupSize < currentGroup) {
            if (g5fVar.indexInGroup(currentGroup, iGroupSize)) {
                if (g5fVar.isNode(iGroupSize)) {
                    iNodeCount = 0;
                }
                iGroupSize++;
            } else {
                iNodeCount += g5fVar.isNode(iGroupSize) ? 1 : g5fVar.nodeCount(iGroupSize);
                iGroupSize += g5fVar.groupSize(iGroupSize);
            }
        }
        return iNodeCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int positionToInsert(g5f g5fVar, ao aoVar, l40<Object> l40Var) {
        int iAnchorIndex = g5fVar.anchorIndex(aoVar);
        qm2.runtimeCheck(g5fVar.getCurrentGroup() < iAnchorIndex);
        positionToParentOf(g5fVar, l40Var, iAnchorIndex);
        int iCurrentNodeIndex = currentNodeIndex(g5fVar);
        while (g5fVar.getCurrentGroup() < iAnchorIndex) {
            if (g5fVar.indexInCurrentGroup(iAnchorIndex)) {
                if (g5fVar.isNode()) {
                    l40Var.down(g5fVar.node(g5fVar.getCurrentGroup()));
                    iCurrentNodeIndex = 0;
                }
                g5fVar.startGroup();
            } else {
                iCurrentNodeIndex += g5fVar.skipGroup();
            }
        }
        qm2.runtimeCheck(g5fVar.getCurrentGroup() == iAnchorIndex);
        return iCurrentNodeIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void positionToParentOf(g5f g5fVar, l40<Object> l40Var, int i) {
        while (!g5fVar.indexInParent(i)) {
            g5fVar.skipToGroupEnd();
            if (g5fVar.isNode(g5fVar.getParent())) {
                l40Var.up();
            }
            g5fVar.endGroup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseMovableGroupAtCurrent(nz2 nz2Var, jn2 jn2Var, cka ckaVar, g5f g5fVar) {
        d5f d5fVar = new d5f();
        if (g5fVar.getCollectingSourceInformation()) {
            d5fVar.collectSourceInformation();
        }
        if (g5fVar.getCollectingCalledInformation()) {
            d5fVar.collectCalledByInformation();
        }
        g5f g5fVarOpenWriter = d5fVar.openWriter();
        try {
            g5fVarOpenWriter.beginInsert();
            g5fVarOpenWriter.startGroup(aka.a, ckaVar.getContent$runtime_release());
            g5f.markGroup$default(g5fVarOpenWriter, 0, 1, null);
            g5fVarOpenWriter.update(ckaVar.getParameter$runtime_release());
            List<ao> listMoveTo = g5fVar.moveTo(ckaVar.getAnchor$runtime_release(), 1, g5fVarOpenWriter);
            g5fVarOpenWriter.skipGroup();
            g5fVarOpenWriter.endGroup();
            g5fVarOpenWriter.endInsert();
            g5fVarOpenWriter.close(true);
            bka bkaVar = new bka(d5fVar);
            nad.a aVar = nad.i;
            if (aVar.hasAnchoredRecomposeScopes$runtime_release(d5fVar, listMoveTo)) {
                a aVar2 = new a(nz2Var, ckaVar);
                g5f g5fVarOpenWriter2 = d5fVar.openWriter();
                try {
                    aVar.adoptAnchoredScopes$runtime_release(g5fVarOpenWriter2, listMoveTo, aVar2);
                    u1h u1hVar = u1h.a;
                    g5fVarOpenWriter2.close(true);
                } catch (Throwable th) {
                    g5fVarOpenWriter2.close(false);
                    throw th;
                }
            }
            jn2Var.movableContentStateReleased$runtime_release(ckaVar, bkaVar);
        } catch (Throwable th2) {
            g5fVarOpenWriter.close(false);
            throw th2;
        }
    }
}
