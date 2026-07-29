package androidx.lifecycle;

import defpackage.be9;
import defpackage.g2e;
import defpackage.js8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.w40;
import defpackage.xgb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q<T> {
    public static final int k = -1;
    public static final Object l = new Object();
    public final Object a;
    public g2e<xgb<? super T>, q<T>.d> b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final Runnable j;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (q.this.a) {
                obj = q.this.f;
                q.this.f = q.l;
            }
            q.this.setValue(obj);
        }
    }

    public class b extends q<T>.d {
        public b(xgb<? super T> xgbVar) {
            super(xgbVar);
        }

        @Override // androidx.lifecycle.q.d
        public boolean d() {
            return true;
        }
    }

    public class c extends q<T>.d implements n {

        @kya
        public final js8 e;

        public c(js8 js8Var, xgb<? super T> xgbVar) {
            super(xgbVar);
            this.e = js8Var;
        }

        @Override // androidx.lifecycle.q.d
        public void b() {
            this.e.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.q.d
        public boolean c(js8 js8Var) {
            return this.e == js8Var;
        }

        @Override // androidx.lifecycle.q.d
        public boolean d() {
            return this.e.getLifecycle().getCurrentState().isAtLeast(j.b.STARTED);
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
            j.b currentState = this.e.getLifecycle().getCurrentState();
            if (currentState == j.b.DESTROYED) {
                q.this.removeObserver(this.a);
                return;
            }
            j.b bVar = null;
            while (bVar != currentState) {
                a(d());
                bVar = currentState;
                currentState = this.e.getLifecycle().getCurrentState();
            }
        }
    }

    public abstract class d {
        public final xgb<? super T> a;
        public boolean b;
        public int c = -1;

        public d(xgb<? super T> xgbVar) {
            this.a = xgbVar;
        }

        public void a(boolean z) {
            if (z == this.b) {
                return;
            }
            this.b = z;
            q.this.b(z ? 1 : -1);
            if (this.b) {
                q.this.c(this);
            }
        }

        public void b() {
        }

        public boolean c(js8 js8Var) {
            return false;
        }

        public abstract boolean d();
    }

    public q(T t) {
        this.a = new Object();
        this.b = new g2e<>();
        this.c = 0;
        this.f = l;
        this.j = new a();
        this.e = t;
        this.g = 0;
    }

    public static void a(String str) {
        if (w40.getInstance().isMainThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void considerNotify(q<T>.d dVar) {
        if (dVar.b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i = dVar.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            dVar.c = i2;
            dVar.a.onChanged((Object) this.e);
        }
    }

    @be9
    public void b(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    d();
                } else if (z2) {
                    e();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public void c(@l1b q<T>.d dVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (dVar != null) {
                considerNotify(dVar);
                dVar = null;
            } else {
                g2e<xgb<? super T>, q<T>.d>.d dVarIteratorWithAdditions = this.b.iteratorWithAdditions();
                while (dVarIteratorWithAdditions.hasNext()) {
                    considerNotify((d) dVarIteratorWithAdditions.next().getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public void d() {
    }

    public void e() {
    }

    @l1b
    public T getValue() {
        T t = (T) this.e;
        if (t != l) {
            return t;
        }
        return null;
    }

    public int getVersion() {
        return this.g;
    }

    public boolean hasActiveObservers() {
        return this.c > 0;
    }

    public boolean hasObservers() {
        return this.b.size() > 0;
    }

    public boolean isInitialized() {
        return this.e != l;
    }

    @be9
    public void observe(@kya js8 js8Var, @kya xgb<? super T> xgbVar) {
        a("observe");
        if (js8Var.getLifecycle().getCurrentState() == j.b.DESTROYED) {
            return;
        }
        c cVar = new c(js8Var, xgbVar);
        q<T>.d dVarPutIfAbsent = this.b.putIfAbsent(xgbVar, cVar);
        if (dVarPutIfAbsent != null && !dVarPutIfAbsent.c(js8Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarPutIfAbsent != null) {
            return;
        }
        js8Var.getLifecycle().addObserver(cVar);
    }

    @be9
    public void observeForever(@kya xgb<? super T> xgbVar) {
        a("observeForever");
        b bVar = new b(xgbVar);
        q<T>.d dVarPutIfAbsent = this.b.putIfAbsent(xgbVar, bVar);
        if (dVarPutIfAbsent instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarPutIfAbsent != null) {
            return;
        }
        bVar.a(true);
    }

    public void postValue(T t) {
        boolean z;
        synchronized (this.a) {
            z = this.f == l;
            this.f = t;
        }
        if (z) {
            w40.getInstance().postToMainThread(this.j);
        }
    }

    @be9
    public void removeObserver(@kya xgb<? super T> xgbVar) {
        a("removeObserver");
        q<T>.d dVarRemove = this.b.remove(xgbVar);
        if (dVarRemove == null) {
            return;
        }
        dVarRemove.b();
        dVarRemove.a(false);
    }

    @be9
    public void removeObservers(@kya js8 js8Var) {
        a("removeObservers");
        for (Map.Entry<xgb<? super T>, q<T>.d> entry : this.b) {
            if (entry.getValue().c(js8Var)) {
                removeObserver(entry.getKey());
            }
        }
    }

    @be9
    public void setValue(T t) {
        a("setValue");
        this.g++;
        this.e = t;
        c(null);
    }

    public q() {
        this.a = new Object();
        this.b = new g2e<>();
        this.c = 0;
        Object obj = l;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }
}
