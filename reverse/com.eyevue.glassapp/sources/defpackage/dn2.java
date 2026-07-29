package defpackage;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class dn2<T> extends dq0 {
    public final HashMap<T, b<T>> C = new HashMap<>();

    @l1b
    public Handler F;

    @l1b
    public zmg H;

    public final class a implements y8a, vj4 {

        @x2h
        public final T a;
        public y8a.a b;
        public vj4.a c;

        public a(T t) {
            this.b = dn2.this.e(null);
            this.c = dn2.this.b(null);
            this.a = t;
        }

        private boolean maybeUpdateEventDispatcher(int i, @l1b q8a.b bVar) {
            q8a.b bVarR;
            if (bVar != null) {
                bVarR = dn2.this.r(this.a, bVar);
                if (bVarR == null) {
                    return false;
                }
            } else {
                bVarR = null;
            }
            int iT = dn2.this.t(this.a, i);
            y8a.a aVar = this.b;
            if (aVar.a != iT || !Objects.equals(aVar.b, bVarR)) {
                this.b = dn2.this.c(iT, bVarR);
            }
            vj4.a aVar2 = this.c;
            if (aVar2.a == iT && Objects.equals(aVar2.b, bVarR)) {
                return true;
            }
            this.c = dn2.this.a(iT, bVarR);
            return true;
        }

        private p1a maybeUpdateMediaLoadData(p1a p1aVar, @l1b q8a.b bVar) {
            long jS = dn2.this.s(this.a, p1aVar.f, bVar);
            long jS2 = dn2.this.s(this.a, p1aVar.g, bVar);
            return (jS == p1aVar.f && jS2 == p1aVar.g) ? p1aVar : new p1a(p1aVar.a, p1aVar.b, p1aVar.c, p1aVar.d, p1aVar.e, jS, jS2);
        }

        @Override // defpackage.y8a
        public void onDownstreamFormatChanged(int i, @l1b q8a.b bVar, p1a p1aVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.downstreamFormatChanged(maybeUpdateMediaLoadData(p1aVar, bVar));
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmKeysLoaded();
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmKeysRemoved();
            }
        }

        @Override // defpackage.vj4
        public void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmKeysRestored();
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionAcquired(int i, @l1b q8a.b bVar, int i2) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmSessionAcquired(i2);
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionManagerError(int i, @l1b q8a.b bVar, Exception exc) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmSessionManagerError(exc);
            }
        }

        @Override // defpackage.vj4
        public void onDrmSessionReleased(int i, @l1b q8a.b bVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.c.drmSessionReleased();
            }
        }

        @Override // defpackage.y8a
        public void onLoadCanceled(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.loadCanceled(fz8Var, maybeUpdateMediaLoadData(p1aVar, bVar));
            }
        }

        @Override // defpackage.y8a
        public void onLoadCompleted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.loadCompleted(fz8Var, maybeUpdateMediaLoadData(p1aVar, bVar));
            }
        }

        @Override // defpackage.y8a
        public void onLoadError(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.loadError(fz8Var, maybeUpdateMediaLoadData(p1aVar, bVar), iOException, z);
            }
        }

        @Override // defpackage.y8a
        public void onLoadStarted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, int i2) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.loadStarted(fz8Var, maybeUpdateMediaLoadData(p1aVar, bVar), i2);
            }
        }

        @Override // defpackage.y8a
        public void onUpstreamDiscarded(int i, @l1b q8a.b bVar, p1a p1aVar) {
            if (maybeUpdateEventDispatcher(i, bVar)) {
                this.b.upstreamDiscarded(maybeUpdateMediaLoadData(p1aVar, bVar));
            }
        }
    }

    public static final class b<T> {
        public final q8a a;
        public final q8a.c b;
        public final dn2<T>.a c;

        public b(q8a q8aVar, q8a.c cVar, dn2<T>.a aVar) {
            this.a = q8aVar;
            this.b = cVar;
            this.c = aVar;
        }
    }

    @Override // defpackage.dq0
    @em1
    public void g() {
        for (b<T> bVar : this.C.values()) {
            bVar.a.disable(bVar.b);
        }
    }

    @Override // defpackage.dq0
    @em1
    public void h() {
        for (b<T> bVar : this.C.values()) {
            bVar.a.enable(bVar.b);
        }
    }

    @Override // defpackage.dq0
    @em1
    public void l(@l1b zmg zmgVar) {
        this.H = zmgVar;
        this.F = x8h.createHandlerForCurrentLooper();
    }

    @Override // defpackage.q8a
    @em1
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b<T>> it = this.C.values().iterator();
        while (it.hasNext()) {
            it.next().a.maybeThrowSourceInfoRefreshError();
        }
    }

    public final void p(@x2h T t) {
        b bVar = (b) r80.checkNotNull(this.C.get(t));
        bVar.a.disable(bVar.b);
    }

    public final void q(@x2h T t) {
        b bVar = (b) r80.checkNotNull(this.C.get(t));
        bVar.a.enable(bVar.b);
    }

    @l1b
    public q8a.b r(@x2h T t, q8a.b bVar) {
        return bVar;
    }

    @Override // defpackage.dq0
    @em1
    public void releaseSourceInternal() {
        for (b<T> bVar : this.C.values()) {
            bVar.a.releaseSource(bVar.b);
            bVar.a.removeEventListener(bVar.c);
            bVar.a.removeDrmEventListener(bVar.c);
        }
        this.C.clear();
    }

    public long s(@x2h T t, long j, @l1b q8a.b bVar) {
        return j;
    }

    public int t(@x2h T t, int i) {
        return i;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$prepareChildSource$0(@x2h T t, q8a q8aVar, gcg gcgVar);

    public final void v(@x2h final T t, q8a q8aVar) {
        r80.checkArgument(!this.C.containsKey(t));
        q8a.c cVar = new q8a.c() { // from class: cn2
            @Override // q8a.c
            public final void onSourceInfoRefreshed(q8a q8aVar2, gcg gcgVar) {
                this.a.lambda$prepareChildSource$0(t, q8aVar2, gcgVar);
            }
        };
        a aVar = new a(t);
        this.C.put(t, new b<>(q8aVar, cVar, aVar));
        q8aVar.addEventListener((Handler) r80.checkNotNull(this.F), aVar);
        q8aVar.addDrmEventListener((Handler) r80.checkNotNull(this.F), aVar);
        q8aVar.prepareSource(cVar, this.H, i());
        if (j()) {
            return;
        }
        q8aVar.disable(cVar);
    }

    public final void w(@x2h T t) {
        b bVar = (b) r80.checkNotNull(this.C.remove(t));
        bVar.a.releaseSource(bVar.b);
        bVar.a.removeEventListener(bVar.c);
        bVar.a.removeDrmEventListener(bVar.c);
    }
}
