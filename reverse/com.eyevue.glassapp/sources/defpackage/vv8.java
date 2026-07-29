package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class vv8 implements p84, w84 {
    public List<p84> a;
    public volatile boolean b;

    public vv8() {
    }

    public void a(List<p84> list) {
        if (list == null) {
            return;
        }
        Iterator<p84> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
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
    public boolean add(p84 p84Var) {
        d3b.requireNonNull(p84Var, "d is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        List linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        linkedList.add(p84Var);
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

    public boolean addAll(p84... p84VarArr) {
        d3b.requireNonNull(p84VarArr, "ds is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        List linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        for (p84 p84Var : p84VarArr) {
                            d3b.requireNonNull(p84Var, "d is null");
                            linkedList.add(p84Var);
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
                List<p84> list = this.a;
                this.a = null;
                a(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w84
    public boolean delete(p84 p84Var) {
        d3b.requireNonNull(p84Var, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                List<p84> list = this.a;
                if (list != null && list.remove(p84Var)) {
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
                List<p84> list = this.a;
                this.a = null;
                a(list);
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
    public boolean remove(p84 p84Var) {
        if (!delete(p84Var)) {
            return false;
        }
        p84Var.dispose();
        return true;
    }

    public vv8(p84... p84VarArr) {
        d3b.requireNonNull(p84VarArr, "resources is null");
        this.a = new LinkedList();
        for (p84 p84Var : p84VarArr) {
            d3b.requireNonNull(p84Var, "Disposable item is null");
            this.a.add(p84Var);
        }
    }

    public vv8(Iterable<? extends p84> iterable) {
        d3b.requireNonNull(iterable, "resources is null");
        this.a = new LinkedList();
        for (p84 p84Var : iterable) {
            d3b.requireNonNull(p84Var, "Disposable item is null");
            this.a.add(p84Var);
        }
    }
}
