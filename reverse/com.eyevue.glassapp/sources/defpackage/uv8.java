package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class uv8 implements o84, v84 {
    public List<o84> a;
    public volatile boolean b;

    public uv8() {
    }

    public void a(List<o84> set) {
        if (set == null) {
            return;
        }
        Iterator<o84> it = set.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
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
    public boolean add(o84 d) {
        Objects.requireNonNull(d, "d is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        List linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        linkedList.add(d);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d.dispose();
        return false;
    }

    public boolean addAll(o84... ds) {
        Objects.requireNonNull(ds, "ds is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        List linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        for (o84 o84Var : ds) {
                            Objects.requireNonNull(o84Var, "d is null");
                            linkedList.add(o84Var);
                        }
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        for (o84 o84Var2 : ds) {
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
                List<o84> list = this.a;
                this.a = null;
                a(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v84
    public boolean delete(o84 d) {
        Objects.requireNonNull(d, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                List<o84> list = this.a;
                if (list != null && list.remove(d)) {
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
                List<o84> list = this.a;
                this.a = null;
                a(list);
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
    public boolean remove(o84 d) {
        if (!delete(d)) {
            return false;
        }
        d.dispose();
        return true;
    }

    public uv8(o84... resources) {
        Objects.requireNonNull(resources, "resources is null");
        this.a = new LinkedList();
        for (o84 o84Var : resources) {
            Objects.requireNonNull(o84Var, "Disposable item is null");
            this.a.add(o84Var);
        }
    }

    public uv8(Iterable<? extends o84> resources) {
        Objects.requireNonNull(resources, "resources is null");
        this.a = new LinkedList();
        for (o84 o84Var : resources) {
            Objects.requireNonNull(o84Var, "Disposable item is null");
            this.a.add(o84Var);
        }
    }
}
