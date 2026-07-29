package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2431:1\n1843#2:2432\n89#3:2433\n1#4:2434\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n*L\n1534#1:2432\n1534#1:2433\n*E\n"})
public final class lta extends gqa {
    public static final int v = 8;

    @dza
    public final gqa t;
    public boolean u;

    public lta(int i, @dza t6f t6fVar, @k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2, @dza gqa gqaVar) {
        super(i, t6fVar, gm6Var, gm6Var2);
        this.t = gqaVar;
        gqaVar.mo1907nestedActivated$runtime_release(this);
    }

    private final void deactivate() {
        if (this.u) {
            return;
        }
        this.u = true;
        this.t.mo1908nestedDeactivated$runtime_release(this);
    }

    @Override // defpackage.gqa
    @dza
    public l6f apply() {
        Map<sff, ? extends sff> mapOptimisticMerges;
        if (this.t.getApplied$runtime_release() || this.t.getDisposed$runtime_release()) {
            return new l6f.a(this);
        }
        eqa<qff> modified$runtime_release = getModified$runtime_release();
        int id = getId();
        if (modified$runtime_release != null) {
            gqa gqaVar = this.t;
            mapOptimisticMerges = x6f.optimisticMerges(gqaVar, this, gqaVar.getInvalid$runtime_release());
        } else {
            mapOptimisticMerges = null;
        }
        synchronized (x6f.getLock()) {
            try {
                x6f.validateOpen(this);
                if (modified$runtime_release == null || modified$runtime_release.getSize() == 0) {
                    closeAndReleasePinning$runtime_release();
                } else {
                    l6f l6fVarInnerApplyLocked$runtime_release = innerApplyLocked$runtime_release(this.t.getId(), mapOptimisticMerges, this.t.getInvalid$runtime_release());
                    if (!t08.areEqual(l6fVarInnerApplyLocked$runtime_release, l6f.b.b)) {
                        return l6fVarInnerApplyLocked$runtime_release;
                    }
                    eqa<qff> modified$runtime_release2 = this.t.getModified$runtime_release();
                    if (modified$runtime_release2 != null) {
                        modified$runtime_release2.addAll(modified$runtime_release);
                    } else {
                        this.t.setModified(modified$runtime_release);
                        setModified(null);
                    }
                }
                if (this.t.getId() < id) {
                    this.t.advance$runtime_release();
                }
                gqa gqaVar2 = this.t;
                gqaVar2.setInvalid$runtime_release(gqaVar2.getInvalid$runtime_release().clear(id).andNot(getPreviousIds$runtime_release()));
                this.t.recordPrevious$runtime_release(id);
                this.t.recordPreviousPinnedSnapshot$runtime_release(takeoverPinnedSnapshot$runtime_release());
                this.t.recordPreviousList$runtime_release(getPreviousIds$runtime_release());
                this.t.recordPreviousPinnedSnapshots$runtime_release(getPreviousPinnedSnapshots$runtime_release());
                u1h u1hVar = u1h.a;
                setApplied$runtime_release(true);
                deactivate();
                return l6f.b.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void dispose() {
        if (getDisposed$runtime_release()) {
            return;
        }
        super.dispose();
        deactivate();
    }

    @dza
    public final gqa getParent() {
        return this.t;
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    public j6f getRoot() {
        return this.t.getRoot();
    }
}
