package defpackage;

import android.content.Context;
import com.google.firebase.firestore.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hk2 {
    public final g a;
    public fgd b = new fgd();
    public k9c c;
    public j19 d;
    public wsf e;
    public ugd f;
    public cy4 g;

    @l1b
    public ln7 h;

    @l1b
    public c6e i;

    public static final class a {
        public final Context a;
        public final ba0 b;
        public final ih3 c;
        public final c7h d;
        public final int e;
        public final n83<c7h> f;
        public final n83<String> g;

        @l1b
        public final a07 h;

        public a(Context context, ba0 ba0Var, ih3 ih3Var, c7h c7hVar, int i, n83<c7h> n83Var, n83<String> n83Var2, @l1b a07 a07Var) {
            this.a = context;
            this.b = ba0Var;
            this.c = ih3Var;
            this.d = c7hVar;
            this.e = i;
            this.f = n83Var;
            this.g = n83Var2;
            this.h = a07Var;
        }
    }

    public hk2(g gVar) {
        this.a = gVar;
    }

    @kya
    public static hk2 defaultFactory(@kya g gVar) {
        return gVar.isPersistenceEnabled() ? new pxd(gVar) : new haa(gVar);
    }

    public abstract cy4 a(a aVar);

    public abstract c6e b(a aVar);

    public abstract ln7 c(a aVar);

    public abstract j19 d(a aVar);

    public abstract k9c e(a aVar);

    public abstract ugd f(a aVar);

    public abstract wsf g(a aVar);

    public ph3 getDatastore() {
        return this.b.getDatastore();
    }

    public cy4 getEventManager() {
        return (cy4) n80.hardAssertNonNull(this.g, "eventManager not initialized yet", new Object[0]);
    }

    @l1b
    public c6e getGarbageCollectionScheduler() {
        return this.i;
    }

    @l1b
    public ln7 getIndexBackfiller() {
        return this.h;
    }

    public j19 getLocalStore() {
        return (j19) n80.hardAssertNonNull(this.d, "localStore not initialized yet", new Object[0]);
    }

    public k9c getPersistence() {
        return (k9c) n80.hardAssertNonNull(this.c, "persistence not initialized yet", new Object[0]);
    }

    public lgd getRemoteSerializer() {
        return this.b.getRemoteSerializer();
    }

    public ugd getRemoteStore() {
        return (ugd) n80.hardAssertNonNull(this.f, "remoteStore not initialized yet", new Object[0]);
    }

    public wsf getSyncEngine() {
        return (wsf) n80.hardAssertNonNull(this.e, "syncEngine not initialized yet", new Object[0]);
    }

    public ws2 h() {
        return this.b.getConnectivityMonitor();
    }

    public void initialize(a aVar) {
        this.b.initialize(aVar);
        k9c k9cVarE = e(aVar);
        this.c = k9cVarE;
        k9cVarE.start();
        this.d = d(aVar);
        this.f = f(aVar);
        this.e = g(aVar);
        this.g = a(aVar);
        this.d.start();
        this.f.start();
        this.i = b(aVar);
        this.h = c(aVar);
    }

    @mkh
    public void setRemoteProvider(fgd fgdVar) {
        n80.hardAssert(this.f == null, "cannot set remoteProvider after initialize", new Object[0]);
        this.b = fgdVar;
    }
}
