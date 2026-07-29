package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class dq0 implements q8a {
    public final ArrayList<q8a.c> a = new ArrayList<>(1);
    public final HashSet<q8a.c> b = new HashSet<>(1);
    public final y8a.a c = new y8a.a();
    public final vj4.a d = new vj4.a();

    @l1b
    public Looper e;

    @l1b
    public gcg f;

    @l1b
    public uic m;

    public final vj4.a a(int i, @l1b q8a.b bVar) {
        return this.d.withParameters(i, bVar);
    }

    @Override // defpackage.q8a
    @f4h
    public final void addDrmEventListener(Handler handler, vj4 vj4Var) {
        r80.checkNotNull(handler);
        r80.checkNotNull(vj4Var);
        this.d.addEventListener(handler, vj4Var);
    }

    @Override // defpackage.q8a
    @f4h
    public final void addEventListener(Handler handler, y8a y8aVar) {
        r80.checkNotNull(handler);
        r80.checkNotNull(y8aVar);
        this.c.addEventListener(handler, y8aVar);
    }

    public final vj4.a b(@l1b q8a.b bVar) {
        return this.d.withParameters(0, bVar);
    }

    public final y8a.a c(int i, @l1b q8a.b bVar) {
        return this.c.withParameters(i, bVar);
    }

    @Deprecated
    public final y8a.a d(int i, @l1b q8a.b bVar, long j) {
        return this.c.withParameters(i, bVar);
    }

    @Override // defpackage.q8a
    @f4h
    public final void disable(q8a.c cVar) {
        boolean zIsEmpty = this.b.isEmpty();
        this.b.remove(cVar);
        if (zIsEmpty || !this.b.isEmpty()) {
            return;
        }
        g();
    }

    public final y8a.a e(@l1b q8a.b bVar) {
        return this.c.withParameters(0, bVar);
    }

    @Override // defpackage.q8a
    @f4h
    public final void enable(q8a.c cVar) {
        r80.checkNotNull(this.e);
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(cVar);
        if (zIsEmpty) {
            h();
        }
    }

    @Deprecated
    public final y8a.a f(q8a.b bVar, long j) {
        r80.checkNotNull(bVar);
        return this.c.withParameters(0, bVar);
    }

    public void g() {
    }

    public void h() {
    }

    public final uic i() {
        return (uic) r80.checkStateNotNull(this.m);
    }

    public final boolean j() {
        return !this.b.isEmpty();
    }

    public final boolean k() {
        return !this.a.isEmpty();
    }

    public abstract void l(@l1b zmg zmgVar);

    public final void m(gcg gcgVar) {
        this.f = gcgVar;
        Iterator<q8a.c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onSourceInfoRefreshed(this, gcgVar);
        }
    }

    public final void n(uic uicVar) {
        this.m = uicVar;
    }

    @Override // defpackage.q8a
    @f4h
    public final void prepareSource(q8a.c cVar, @l1b zmg zmgVar) {
        prepareSource(cVar, zmgVar, uic.d);
    }

    @Override // defpackage.q8a
    @f4h
    public final void releaseSource(q8a.c cVar) {
        this.a.remove(cVar);
        if (!this.a.isEmpty()) {
            disable(cVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.m = null;
        this.b.clear();
        releaseSourceInternal();
    }

    public abstract void releaseSourceInternal();

    @Override // defpackage.q8a
    @f4h
    public final void removeDrmEventListener(vj4 vj4Var) {
        this.d.removeEventListener(vj4Var);
    }

    @Override // defpackage.q8a
    @f4h
    public final void removeEventListener(y8a y8aVar) {
        this.c.removeEventListener(y8aVar);
    }

    @Override // defpackage.q8a
    @f4h
    public final void prepareSource(q8a.c cVar, @l1b zmg zmgVar, uic uicVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        r80.checkArgument(looper == null || looper == looperMyLooper);
        this.m = uicVar;
        gcg gcgVar = this.f;
        this.a.add(cVar);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(cVar);
            l(zmgVar);
        } else if (gcgVar != null) {
            enable(cVar);
            cVar.onSourceInfoRefreshed(this, gcgVar);
        }
    }
}
