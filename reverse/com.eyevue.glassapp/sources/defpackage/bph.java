package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class bph<T> extends WeakReference<fgh> {
    public final icb<T> a;
    public final int b;
    public T c;

    public bph(fgh fghVar, int i, icb<T> icbVar, ReferenceQueue<fgh> referenceQueue) {
        super(fghVar, referenceQueue);
        this.b = i;
        this.a = icbVar;
    }

    @l1b
    public fgh a() {
        fgh fghVar = (fgh) get();
        if (fghVar == null) {
            unregister();
        }
        return fghVar;
    }

    public T getTarget() {
        return this.c;
    }

    public void setLifecycleOwner(js8 js8Var) {
        this.a.setLifecycleOwner(js8Var);
    }

    public void setTarget(T t) {
        unregister();
        this.c = t;
        if (t != null) {
            this.a.addListener(t);
        }
    }

    public boolean unregister() {
        boolean z;
        T t = this.c;
        if (t != null) {
            this.a.removeListener(t);
            z = true;
        } else {
            z = false;
        }
        this.c = null;
        return z;
    }
}
