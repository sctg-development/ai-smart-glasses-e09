package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class xm2 implements p84, w84 {
    public wob<p84> a;
    public volatile boolean b;

    public xm2() {
    }

    public void a(wob<p84> wobVar) {
        if (wobVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : wobVar.keys()) {
            if (obj instanceof p84) {
                try {
                    ((p84) obj).dispose();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new zm2(arrayList);
            }
            throw az4.wrapOrThrow((Throwable) arrayList.get(0));
        }
    }

    @Override // defpackage.w84
    public boolean add(@hya p84 p84Var) {
        d3b.requireNonNull(p84Var, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        wob<p84> wobVar = this.a;
                        if (wobVar == null) {
                            wobVar = new wob<>();
                            this.a = wobVar;
                        }
                        wobVar.add(p84Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p84Var.dispose();
        return false;
    }

    public boolean addAll(@hya p84... p84VarArr) {
        d3b.requireNonNull(p84VarArr, "disposables is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        wob<p84> wobVar = this.a;
                        if (wobVar == null) {
                            wobVar = new wob<>(p84VarArr.length + 1);
                            this.a = wobVar;
                        }
                        for (p84 p84Var : p84VarArr) {
                            d3b.requireNonNull(p84Var, "A Disposable in the disposables array is null");
                            wobVar.add(p84Var);
                        }
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        for (p84 p84Var2 : p84VarArr) {
            p84Var2.dispose();
        }
        return false;
    }

    public void clear() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                wob<p84> wobVar = this.a;
                this.a = null;
                a(wobVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w84
    public boolean delete(@hya p84 p84Var) {
        d3b.requireNonNull(p84Var, "disposables is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                wob<p84> wobVar = this.a;
                if (wobVar != null && wobVar.remove(p84Var)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p84
    public void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                wob<p84> wobVar = this.a;
                this.a = null;
                a(wobVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b;
    }

    @Override // defpackage.w84
    public boolean remove(@hya p84 p84Var) {
        if (!delete(p84Var)) {
            return false;
        }
        p84Var.dispose();
        return true;
    }

    public int size() {
        if (this.b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return 0;
                }
                wob<p84> wobVar = this.a;
                return wobVar != null ? wobVar.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public xm2(@hya p84... p84VarArr) {
        d3b.requireNonNull(p84VarArr, "disposables is null");
        this.a = new wob<>(p84VarArr.length + 1);
        for (p84 p84Var : p84VarArr) {
            d3b.requireNonNull(p84Var, "A Disposable in the disposables array is null");
            this.a.add(p84Var);
        }
    }

    public xm2(@hya Iterable<? extends p84> iterable) {
        d3b.requireNonNull(iterable, "disposables is null");
        this.a = new wob<>();
        for (p84 p84Var : iterable) {
            d3b.requireNonNull(p84Var, "A Disposable item in the disposables sequence is null");
            this.a.add(p84Var);
        }
    }
}
