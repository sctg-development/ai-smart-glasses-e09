package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class g14 extends WeakReference<d14> {

    public interface a {
        g14 provide(d14 d14Var);
    }

    public g14(d14 d14Var) {
        super(d14Var);
    }

    public boolean a(Object obj) {
        d14 d14Var = get();
        return (obj instanceof d14) && d14Var != null && d14Var.provideDevice() == ((d14) obj).provideDevice();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        d14 d14Var = get();
        Object obj2 = ((WeakReference) obj).get();
        return d14Var != null && (obj2 instanceof d14) && d14Var.provideDevice().equals(((d14) obj2).provideDevice());
    }

    public int hashCode() {
        if (get() != null) {
            return get().hashCode();
        }
        return 0;
    }

    public boolean isEmpty() {
        return get() == null;
    }

    public g14(d14 d14Var, ReferenceQueue<? super d14> referenceQueue) {
        super(d14Var, referenceQueue);
    }
}
