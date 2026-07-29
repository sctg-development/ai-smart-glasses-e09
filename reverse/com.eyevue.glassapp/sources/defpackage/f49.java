package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public class f49<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(f49.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public f49(boolean z) {
        this._cur$volatile = new g49(8, z);
    }

    private final /* synthetic */ Object get_cur$volatile() {
        return this._cur$volatile;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final /* synthetic */ void set_cur$volatile(Object obj) {
        this._cur$volatile = obj;
    }

    public final boolean addLast(@dza E e) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            g49 g49Var = (g49) atomicReferenceFieldUpdater.get(this);
            int iAddLast = g49Var.addLast(e);
            if (iAddLast == 0) {
                return true;
            }
            if (iAddLast == 1) {
                j4.a(a, this, g49Var, g49Var.next());
            } else if (iAddLast == 2) {
                return false;
            }
        }
    }

    public final void close() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            g49 g49Var = (g49) atomicReferenceFieldUpdater.get(this);
            if (g49Var.close()) {
                return;
            } else {
                j4.a(a, this, g49Var, g49Var.next());
            }
        }
    }

    public final int getSize() {
        return ((g49) a.get(this)).getSize();
    }

    public final boolean isClosed() {
        return ((g49) a.get(this)).isClosed();
    }

    public final boolean isEmpty() {
        return ((g49) a.get(this)).isEmpty();
    }

    @dza
    public final <R> List<R> map(@dza gm6<? super E, ? extends R> gm6Var) {
        return ((g49) a.get(this)).map(gm6Var);
    }

    @k1b
    public final E removeFirstOrNull() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            g49 g49Var = (g49) atomicReferenceFieldUpdater.get(this);
            E e = (E) g49Var.removeFirstOrNull();
            if (e != g49.t) {
                return e;
            }
            j4.a(a, this, g49Var, g49Var.next());
        }
    }
}
