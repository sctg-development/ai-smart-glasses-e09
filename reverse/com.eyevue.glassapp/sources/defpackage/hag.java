package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class hag implements qld, jld {

    @l1b
    public final qld a;
    public final Object b;
    public volatile jld c;
    public volatile jld d;

    @k07("requestLock")
    public qld.a e;

    @k07("requestLock")
    public qld.a f;

    @k07("requestLock")
    public boolean g;

    public hag(Object obj, @l1b qld qldVar) {
        qld.a aVar = qld.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.b = obj;
        this.a = qldVar;
    }

    @k07("requestLock")
    private boolean parentCanNotifyCleared() {
        qld qldVar = this.a;
        return qldVar == null || qldVar.canNotifyCleared(this);
    }

    @k07("requestLock")
    private boolean parentCanNotifyStatusChanged() {
        qld qldVar = this.a;
        return qldVar == null || qldVar.canNotifyStatusChanged(this);
    }

    @k07("requestLock")
    private boolean parentCanSetImage() {
        qld qldVar = this.a;
        return qldVar == null || qldVar.canSetImage(this);
    }

    @Override // defpackage.jld
    public void begin() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != qld.a.SUCCESS) {
                        qld.a aVar = this.f;
                        qld.a aVar2 = qld.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f = aVar2;
                            this.d.begin();
                        }
                    }
                    if (this.g) {
                        qld.a aVar3 = this.e;
                        qld.a aVar4 = qld.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.e = aVar4;
                            this.c.begin();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.qld
    public boolean canNotifyCleared(jld jldVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = parentCanNotifyCleared() && jldVar.equals(this.c) && this.e != qld.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.qld
    public boolean canNotifyStatusChanged(jld jldVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = parentCanNotifyStatusChanged() && jldVar.equals(this.c) && !isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.qld
    public boolean canSetImage(jld jldVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = parentCanSetImage() && (jldVar.equals(this.c) || this.e != qld.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            qld.a aVar = qld.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // defpackage.qld
    public qld getRoot() {
        qld root;
        synchronized (this.b) {
            try {
                qld qldVar = this.a;
                root = qldVar != null ? qldVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // defpackage.qld, defpackage.jld
    public boolean isAnyResourceSet() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.isAnyResourceSet() || this.c.isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isCleared() {
        boolean z;
        synchronized (this.b) {
            z = this.e == qld.a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isComplete() {
        boolean z;
        synchronized (this.b) {
            z = this.e == qld.a.SUCCESS;
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isEquivalentTo(jld jldVar) {
        if (!(jldVar instanceof hag)) {
            return false;
        }
        hag hagVar = (hag) jldVar;
        if (this.c == null) {
            if (hagVar.c != null) {
                return false;
            }
        } else if (!this.c.isEquivalentTo(hagVar.c)) {
            return false;
        }
        if (this.d == null) {
            if (hagVar.d != null) {
                return false;
            }
        } else if (!this.d.isEquivalentTo(hagVar.d)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.jld
    public boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == qld.a.RUNNING;
        }
        return z;
    }

    @Override // defpackage.qld
    public void onRequestFailed(jld jldVar) {
        synchronized (this.b) {
            try {
                if (!jldVar.equals(this.c)) {
                    this.f = qld.a.FAILED;
                    return;
                }
                this.e = qld.a.FAILED;
                qld qldVar = this.a;
                if (qldVar != null) {
                    qldVar.onRequestFailed(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qld
    public void onRequestSuccess(jld jldVar) {
        synchronized (this.b) {
            try {
                if (jldVar.equals(this.d)) {
                    this.f = qld.a.SUCCESS;
                    return;
                }
                this.e = qld.a.SUCCESS;
                qld qldVar = this.a;
                if (qldVar != null) {
                    qldVar.onRequestSuccess(this);
                }
                if (!this.f.a()) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jld
    public void pause() {
        synchronized (this.b) {
            try {
                if (!this.f.a()) {
                    this.f = qld.a.PAUSED;
                    this.d.pause();
                }
                if (!this.e.a()) {
                    this.e = qld.a.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(jld jldVar, jld jldVar2) {
        this.c = jldVar;
        this.d = jldVar2;
    }
}
