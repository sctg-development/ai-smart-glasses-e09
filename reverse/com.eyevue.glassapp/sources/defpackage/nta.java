package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nta extends j6f {
    public static final int j = 8;

    @k1b
    public final gm6<Object, u1h> h;

    @dza
    public final j6f i;

    public nta(int i, @dza t6f t6fVar, @k1b gm6<Object, u1h> gm6Var, @dza j6f j6fVar) {
        super(i, t6fVar, null);
        this.h = gm6Var;
        this.i = j6fVar;
        j6fVar.mo1907nestedActivated$runtime_release(this);
    }

    @Override // defpackage.j6f
    public void dispose() {
        if (getDisposed$runtime_release()) {
            return;
        }
        if (getId() != this.i.getId()) {
            closeAndReleasePinning$runtime_release();
        }
        this.i.mo1908nestedDeactivated$runtime_release(this);
        super.dispose();
    }

    @Override // defpackage.j6f
    @k1b
    public eqa<qff> getModified$runtime_release() {
        return null;
    }

    @dza
    public final j6f getParent() {
        return this.i;
    }

    @Override // defpackage.j6f
    @k1b
    /* JADX INFO: renamed from: getReadObserver$runtime_release, reason: merged with bridge method [inline-methods] */
    public gm6<Object, u1h> getReadObserver() {
        return this.h;
    }

    @Override // defpackage.j6f
    public boolean getReadOnly() {
        return true;
    }

    @Override // defpackage.j6f
    @dza
    public j6f getRoot() {
        return this.i.getRoot();
    }

    @Override // defpackage.j6f
    @k1b
    public gm6<Object, u1h> getWriteObserver$runtime_release() {
        return null;
    }

    @Override // defpackage.j6f
    public boolean hasPendingChanges() {
        return false;
    }

    @Override // defpackage.j6f
    public void notifyObjectsInitialized$runtime_release() {
    }

    @Override // defpackage.j6f
    public /* bridge */ /* synthetic */ j6f takeNestedSnapshot(gm6 gm6Var) {
        return takeNestedSnapshot((gm6<Object, u1h>) gm6Var);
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

    @Override // defpackage.j6f
    @dza
    /* JADX INFO: renamed from: recordModified$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo3479recordModified$runtime_release(@dza qff qffVar) {
        x6f.reportReadonlySnapshotWrite();
        throw new bg8();
    }

    @Override // defpackage.j6f
    @dza
    public nta takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var) {
        return new nta(getId(), getInvalid$runtime_release(), x6f.b(gm6Var, getReadObserver(), false, 4, null), this.i);
    }
}
