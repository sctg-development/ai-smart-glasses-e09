package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class j9d extends j6f {
    public static final int j = 8;

    @k1b
    public final gm6<Object, u1h> h;
    public int i;

    public j9d(int i, @dza t6f t6fVar, @k1b gm6<Object, u1h> gm6Var) {
        super(i, t6fVar, null);
        this.h = gm6Var;
        this.i = 1;
    }

    @Override // defpackage.j6f
    public void dispose() {
        if (getDisposed$runtime_release()) {
            return;
        }
        mo1908nestedDeactivated$runtime_release(this);
        super.dispose();
    }

    @Override // defpackage.j6f
    @k1b
    public eqa<qff> getModified$runtime_release() {
        return null;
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
        return this;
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
    /* JADX INFO: renamed from: nestedActivated$runtime_release */
    public void mo1907nestedActivated$runtime_release(@dza j6f j6fVar) {
        this.i++;
    }

    @Override // defpackage.j6f
    /* JADX INFO: renamed from: nestedDeactivated$runtime_release */
    public void mo1908nestedDeactivated$runtime_release(@dza j6f j6fVar) {
        int i = this.i - 1;
        this.i = i;
        if (i == 0) {
            closeAndReleasePinning$runtime_release();
        }
    }

    @Override // defpackage.j6f
    public void notifyObjectsInitialized$runtime_release() {
    }

    @Override // defpackage.j6f
    /* JADX INFO: renamed from: recordModified$runtime_release */
    public void mo3479recordModified$runtime_release(@dza qff qffVar) {
        x6f.reportReadonlySnapshotWrite();
        throw new bg8();
    }

    public void setModified(@k1b eqa<qff> eqaVar) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // defpackage.j6f
    @dza
    public j6f takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var) {
        x6f.validateOpen(this);
        return new nta(getId(), getInvalid$runtime_release(), x6f.b(gm6Var, getReadObserver(), false, 4, null), this);
    }
}
