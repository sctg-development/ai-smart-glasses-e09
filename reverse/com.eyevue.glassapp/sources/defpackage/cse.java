package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class cse<T> extends yp0<T> {
    public final Iterable<oi9<? super T>> a;

    public cse(Iterable<oi9<? super T>> iterable) {
        this.a = iterable;
    }

    public boolean a(Object obj, boolean z) {
        Iterator<oi9<? super T>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().matches(obj) == z) {
                return z;
            }
        }
        return !z;
    }

    @Override // defpackage.hee
    public abstract void describeTo(i04 i04Var);

    public void describeTo(i04 i04Var, String str) {
        i04Var.appendList(wja.c, f.z + str + f.z, wja.d, this.a);
    }

    @Override // defpackage.oi9
    public abstract boolean matches(Object obj);
}
