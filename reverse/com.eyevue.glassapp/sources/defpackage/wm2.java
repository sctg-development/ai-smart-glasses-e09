package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class wm2 implements o84, v84 {
    public vob<o84> a;
    public volatile boolean b;

    public wm2() {
    }

    public void a(@h1b vob<o84> set) {
        if (set == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : set.keys()) {
            if (obj instanceof o84) {
                try {
                    ((o84) obj).dispose();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new an2(arrayList);
            }
            throw bz4.wrapOrThrow((Throwable) arrayList.get(0));
        }
    }

    @Override // defpackage.v84
    public boolean add(@iya o84 disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        vob<o84> vobVar = this.a;
                        if (vobVar == null) {
                            vobVar = new vob<>();
                            this.a = vobVar;
                        }
                        vobVar.add(disposable);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    public boolean addAll(@iya o84... disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        vob<o84> vobVar = this.a;
                        if (vobVar == null) {
                            vobVar = new vob<>(disposables.length + 1);
                            this.a = vobVar;
                        }
                        for (o84 o84Var : disposables) {
                            Objects.requireNonNull(o84Var, "A Disposable in the disposables array is null");
                            vobVar.add(o84Var);
                        }
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        for (o84 o84Var2 : disposables) {
            o84Var2.dispose();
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
                vob<o84> vobVar = this.a;
                this.a = null;
                a(vobVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v84
    public boolean delete(@iya o84 disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                vob<o84> vobVar = this.a;
                if (vobVar != null && vobVar.remove(disposable)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o84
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
                vob<o84> vobVar = this.a;
                this.a = null;
                a(vobVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b;
    }

    @Override // defpackage.v84
    public boolean remove(@iya o84 disposable) {
        if (!delete(disposable)) {
            return false;
        }
        disposable.dispose();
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
                vob<o84> vobVar = this.a;
                return vobVar != null ? vobVar.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wm2(@iya o84... disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        this.a = new vob<>(disposables.length + 1);
        for (o84 o84Var : disposables) {
            Objects.requireNonNull(o84Var, "A Disposable in the disposables array is null");
            this.a.add(o84Var);
        }
    }

    public wm2(@iya Iterable<? extends o84> disposables) {
        Objects.requireNonNull(disposables, "disposables is null");
        this.a = new vob<>();
        for (o84 o84Var : disposables) {
            Objects.requireNonNull(o84Var, "A Disposable item in the disposables sequence is null");
            this.a.add(o84Var);
        }
    }
}
