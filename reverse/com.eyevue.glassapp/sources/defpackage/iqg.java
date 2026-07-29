package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class iqg extends j6f {
    public static final int o = 8;

    @k1b
    public final j6f h;
    public final boolean i;
    public final boolean j;

    @k1b
    public gm6<Object, u1h> k;

    @k1b
    public final gm6<Object, u1h> l;
    public final long m;

    @dza
    public final j6f n;

    public iqg(@k1b j6f j6fVar, @k1b gm6<Object, u1h> gm6Var, boolean z, boolean z2) {
        gm6<Object, u1h> readObserver;
        super(0, t6f.e.getEMPTY(), null);
        this.h = j6fVar;
        this.i = z;
        this.j = z2;
        this.k = x6f.mergedReadObserver(gm6Var, (j6fVar == null || (readObserver = j6fVar.getReadObserver()) == null) ? ((fv6) x6f.k.get()).getReadObserver() : readObserver, z);
        this.m = he.currentThreadId();
        this.n = this;
    }

    private final j6f getCurrentSnapshot() {
        j6f j6fVar = this.h;
        return j6fVar == null ? (j6f) x6f.k.get() : j6fVar;
    }

    @Override // defpackage.j6f
    public void dispose() {
        j6f j6fVar;
        setDisposed$runtime_release(true);
        if (!this.j || (j6fVar = this.h) == null) {
            return;
        }
        j6fVar.dispose();
    }

    @Override // defpackage.j6f
    public int getId() {
        return getCurrentSnapshot().getId();
    }

    @Override // defpackage.j6f
    @dza
    public t6f getInvalid$runtime_release() {
        return getCurrentSnapshot().getInvalid$runtime_release();
    }

    @Override // defpackage.j6f
    @k1b
    public eqa<qff> getModified$runtime_release() {
        return getCurrentSnapshot().getModified$runtime_release();
    }

    @Override // defpackage.j6f
    @k1b
    /* JADX INFO: renamed from: getReadObserver$runtime_release, reason: merged with bridge method [inline-methods] */
    public gm6<Object, u1h> getReadObserver() {
        return this.k;
    }

    @Override // defpackage.j6f
    public boolean getReadOnly() {
        return getCurrentSnapshot().getReadOnly();
    }

    @Override // defpackage.j6f
    @dza
    public j6f getRoot() {
        return this.n;
    }

    public final long getThreadId$runtime_release() {
        return this.m;
    }

    @Override // defpackage.j6f
    @k1b
    public gm6<Object, u1h> getWriteObserver$runtime_release() {
        return this.l;
    }

    @Override // defpackage.j6f
    public boolean hasPendingChanges() {
        return getCurrentSnapshot().hasPendingChanges();
    }

    @Override // defpackage.j6f
    public void notifyObjectsInitialized$runtime_release() {
        getCurrentSnapshot().notifyObjectsInitialized$runtime_release();
    }

    @Override // defpackage.j6f
    /* JADX INFO: renamed from: recordModified$runtime_release */
    public void mo3479recordModified$runtime_release(@dza qff qffVar) {
        getCurrentSnapshot().mo3479recordModified$runtime_release(qffVar);
    }

    @Override // defpackage.j6f
    public void setId$runtime_release(int i) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // defpackage.j6f
    public void setInvalid$runtime_release(@dza t6f t6fVar) {
        s7f.unsupported();
        throw new bg8();
    }

    public void setModified(@k1b eqa<qff> eqaVar) {
        s7f.unsupported();
        throw new bg8();
    }

    public void setReadObserver(@k1b gm6<Object, u1h> gm6Var) {
        this.k = gm6Var;
    }

    @Override // defpackage.j6f
    @dza
    public j6f takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var) {
        gm6<Object, u1h> gm6VarB = x6f.b(gm6Var, getReadObserver(), false, 4, null);
        return !this.i ? x6f.createTransparentSnapshotWithNoParentReadObserver(getCurrentSnapshot().takeNestedSnapshot(null), gm6VarB, true) : getCurrentSnapshot().takeNestedSnapshot(gm6VarB);
    }

    @Override // defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedActivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1907nestedActivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedDeactivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1908nestedDeactivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }
}
