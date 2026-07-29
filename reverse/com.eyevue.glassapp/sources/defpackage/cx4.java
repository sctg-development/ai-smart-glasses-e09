package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class cx4 implements qld, jld {
    public final Object a;

    @l1b
    public final qld b;
    public volatile jld c;
    public volatile jld d;

    @k07("requestLock")
    public qld.a e;

    @k07("requestLock")
    public qld.a f;

    public cx4(Object obj, @l1b qld qldVar) {
        qld.a aVar = qld.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.a = obj;
        this.b = qldVar;
    }

    @k07("requestLock")
    private boolean isValidRequest(jld jldVar) {
        return jldVar.equals(this.c) || (this.e == qld.a.FAILED && jldVar.equals(this.d));
    }

    @k07("requestLock")
    private boolean parentCanNotifyCleared() {
        qld qldVar = this.b;
        return qldVar == null || qldVar.canNotifyCleared(this);
    }

    @k07("requestLock")
    private boolean parentCanNotifyStatusChanged() {
        qld qldVar = this.b;
        return qldVar == null || qldVar.canNotifyStatusChanged(this);
    }

    @k07("requestLock")
    private boolean parentCanSetImage() {
        qld qldVar = this.b;
        return qldVar == null || qldVar.canSetImage(this);
    }

    @Override // defpackage.jld
    public void begin() {
        synchronized (this.a) {
            try {
                qld.a aVar = this.e;
                qld.a aVar2 = qld.a.RUNNING;
                if (aVar != aVar2) {
                    this.e = aVar2;
                    this.c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qld
    public boolean canNotifyCleared(jld jldVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = parentCanNotifyCleared() && isValidRequest(jldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.qld
    public boolean canNotifyStatusChanged(jld jldVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = parentCanNotifyStatusChanged() && isValidRequest(jldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.qld
    public boolean canSetImage(jld jldVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = parentCanSetImage() && isValidRequest(jldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public void clear() {
        synchronized (this.a) {
            try {
                qld.a aVar = qld.a.CLEARED;
                this.e = aVar;
                this.c.clear();
                if (this.f != aVar) {
                    this.f = aVar;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qld
    public qld getRoot() {
        qld root;
        synchronized (this.a) {
            try {
                qld qldVar = this.b;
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
        synchronized (this.a) {
            try {
                z = this.c.isAnyResourceSet() || this.d.isAnyResourceSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isCleared() {
        boolean z;
        synchronized (this.a) {
            try {
                qld.a aVar = this.e;
                qld.a aVar2 = qld.a.CLEARED;
                z = aVar == aVar2 && this.f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isComplete() {
        boolean z;
        synchronized (this.a) {
            try {
                qld.a aVar = this.e;
                qld.a aVar2 = qld.a.SUCCESS;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isEquivalentTo(jld jldVar) {
        if (!(jldVar instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) jldVar;
        return this.c.isEquivalentTo(cx4Var.c) && this.d.isEquivalentTo(cx4Var.d);
    }

    @Override // defpackage.jld
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                qld.a aVar = this.e;
                qld.a aVar2 = qld.a.RUNNING;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.qld
    public void onRequestFailed(jld jldVar) {
        synchronized (this.a) {
            try {
                if (jldVar.equals(this.d)) {
                    this.f = qld.a.FAILED;
                    qld qldVar = this.b;
                    if (qldVar != null) {
                        qldVar.onRequestFailed(this);
                    }
                    return;
                }
                this.e = qld.a.FAILED;
                qld.a aVar = this.f;
                qld.a aVar2 = qld.a.RUNNING;
                if (aVar != aVar2) {
                    this.f = aVar2;
                    this.d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qld
    public void onRequestSuccess(jld jldVar) {
        synchronized (this.a) {
            try {
                if (jldVar.equals(this.c)) {
                    this.e = qld.a.SUCCESS;
                } else if (jldVar.equals(this.d)) {
                    this.f = qld.a.SUCCESS;
                }
                qld qldVar = this.b;
                if (qldVar != null) {
                    qldVar.onRequestSuccess(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jld
    public void pause() {
        synchronized (this.a) {
            try {
                qld.a aVar = this.e;
                qld.a aVar2 = qld.a.RUNNING;
                if (aVar == aVar2) {
                    this.e = qld.a.PAUSED;
                    this.c.pause();
                }
                if (this.f == aVar2) {
                    this.f = qld.a.PAUSED;
                    this.d.pause();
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
