package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class hqg extends gqa {
    public static final int z = 8;

    @k1b
    public final gqa t;
    public final boolean u;
    public final boolean v;

    @k1b
    public gm6<Object, u1h> w;

    @k1b
    public gm6<Object, u1h> x;
    public final long y;

    public hqg(@k1b gqa gqaVar, @k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2, boolean z2, boolean z3) {
        gm6<Object, u1h> writeObserver$runtime_release;
        gm6<Object, u1h> readObserver;
        super(0, t6f.e.getEMPTY(), x6f.mergedReadObserver(gm6Var, (gqaVar == null || (readObserver = gqaVar.getReadObserver()) == null) ? ((fv6) x6f.k.get()).getReadObserver() : readObserver, z2), x6f.mergedWriteObserver(gm6Var2, (gqaVar == null || (writeObserver$runtime_release = gqaVar.getWriteObserver$runtime_release()) == null) ? ((fv6) x6f.k.get()).getWriteObserver$runtime_release() : writeObserver$runtime_release));
        this.t = gqaVar;
        this.u = z2;
        this.v = z3;
        this.w = super.getReadObserver();
        this.x = super.getWriteObserver$runtime_release();
        this.y = he.currentThreadId();
    }

    private final gqa getCurrentSnapshot() {
        gqa gqaVar = this.t;
        return gqaVar == null ? (gqa) x6f.k.get() : gqaVar;
    }

    @Override // defpackage.gqa
    @dza
    public l6f apply() {
        return getCurrentSnapshot().apply();
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void dispose() {
        gqa gqaVar;
        setDisposed$runtime_release(true);
        if (!this.v || (gqaVar = this.t) == null) {
            return;
        }
        gqaVar.dispose();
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

    @Override // defpackage.gqa, defpackage.j6f
    @k1b
    public eqa<qff> getModified$runtime_release() {
        return getCurrentSnapshot().getModified$runtime_release();
    }

    @Override // defpackage.gqa, defpackage.j6f
    @k1b
    /* JADX INFO: renamed from: getReadObserver$runtime_release, reason: merged with bridge method [inline-methods] */
    public gm6<Object, u1h> getReadObserver() {
        return this.w;
    }

    @Override // defpackage.gqa, defpackage.j6f
    public boolean getReadOnly() {
        return getCurrentSnapshot().getReadOnly();
    }

    public final long getThreadId$runtime_release() {
        return this.y;
    }

    @Override // defpackage.gqa, defpackage.j6f
    public int getWriteCount$runtime_release() {
        return getCurrentSnapshot().getWriteCount$runtime_release();
    }

    @Override // defpackage.gqa, defpackage.j6f
    @k1b
    public gm6<Object, u1h> getWriteObserver$runtime_release() {
        return this.x;
    }

    @Override // defpackage.gqa, defpackage.j6f
    public boolean hasPendingChanges() {
        return getCurrentSnapshot().hasPendingChanges();
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void notifyObjectsInitialized$runtime_release() {
        getCurrentSnapshot().notifyObjectsInitialized$runtime_release();
    }

    @Override // defpackage.gqa, defpackage.j6f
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

    @Override // defpackage.gqa
    public void setModified(@k1b eqa<qff> eqaVar) {
        s7f.unsupported();
        throw new bg8();
    }

    public void setReadObserver(@k1b gm6<Object, u1h> gm6Var) {
        this.w = gm6Var;
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void setWriteCount$runtime_release(int i) {
        getCurrentSnapshot().setWriteCount$runtime_release(i);
    }

    public void setWriteObserver(@k1b gm6<Object, u1h> gm6Var) {
        this.x = gm6Var;
    }

    @Override // defpackage.gqa
    @dza
    public gqa takeNestedMutableSnapshot(@k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2) {
        gm6<Object, u1h> gm6VarB = x6f.b(gm6Var, getReadObserver(), false, 4, null);
        gm6<Object, u1h> gm6VarMergedWriteObserver = x6f.mergedWriteObserver(gm6Var2, getWriteObserver$runtime_release());
        return !this.u ? new hqg(getCurrentSnapshot().takeNestedMutableSnapshot(null, gm6VarMergedWriteObserver), gm6VarB, gm6VarMergedWriteObserver, false, true) : getCurrentSnapshot().takeNestedMutableSnapshot(gm6VarB, gm6VarMergedWriteObserver);
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    public j6f takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var) {
        gm6<Object, u1h> gm6VarB = x6f.b(gm6Var, getReadObserver(), false, 4, null);
        return !this.u ? x6f.createTransparentSnapshotWithNoParentReadObserver(getCurrentSnapshot().takeNestedSnapshot(null), gm6VarB, true) : getCurrentSnapshot().takeNestedSnapshot(gm6VarB);
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedActivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1907nestedActivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedDeactivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1908nestedDeactivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }
}
