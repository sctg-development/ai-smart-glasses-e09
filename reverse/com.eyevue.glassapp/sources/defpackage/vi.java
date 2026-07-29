package defpackage;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
@wdd(wdd.a.FULL)
public abstract class vi<OutputT> extends q1.j<OutputT> {
    public static final b L;
    public static final uo8 M = new uo8(vi.class);

    @tv1
    public volatile Set<Throwable> F = null;
    public volatile int H;

    public static abstract class b {
        private b() {
        }

        public abstract void a(vi<?> state, @tv1 Set<Throwable> expect, Set<Throwable> update);

        public abstract int b(vi<?> state);
    }

    public static final class c extends b {
        public final AtomicReferenceFieldUpdater<? super vi<?>, ? super Set<Throwable>> a;
        public final AtomicIntegerFieldUpdater<? super vi<?>> b;

        public c(AtomicReferenceFieldUpdater<? super vi<?>, ? super Set<Throwable>> seenExceptionsUpdater, AtomicIntegerFieldUpdater<? super vi<?>> remainingCountUpdater) {
            super();
            this.a = seenExceptionsUpdater;
            this.b = remainingCountUpdater;
        }

        @Override // vi.b
        public void a(vi<?> state, @tv1 Set<Throwable> expect, Set<Throwable> update) {
            j4.a(this.a, state, expect, update);
        }

        @Override // vi.b
        public int b(vi<?> state) {
            return this.b.decrementAndGet(state);
        }
    }

    public static final class d extends b {
        private d() {
            super();
        }

        @Override // vi.b
        public void a(vi<?> state, @tv1 Set<Throwable> expect, Set<Throwable> update) {
            synchronized (state) {
                try {
                    if (state.F == expect) {
                        state.F = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // vi.b
        public int b(vi<?> state) {
            int iR;
            synchronized (state) {
                iR = vi.r(state);
            }
            return iR;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(vi.class, Set.class, "F"), AtomicIntegerFieldUpdater.newUpdater(vi.class, "H"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        L = dVar;
        if (th != null) {
            M.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public vi(int remainingFutures) {
        this.H = remainingFutures;
    }

    public static /* synthetic */ int r(vi viVar) {
        int i = viVar.H - 1;
        viVar.H = i;
        return i;
    }

    public abstract void s(Set<Throwable> seen);

    public final void t() {
        this.F = null;
    }

    public final int u() {
        return L.b(this);
    }

    public final Set<Throwable> v() {
        Set<Throwable> set = this.F;
        if (set != null) {
            return set;
        }
        Set<Throwable> setNewConcurrentHashSet = sne.newConcurrentHashSet();
        s(setNewConcurrentHashSet);
        L.a(this, null, setNewConcurrentHashSet);
        Set<Throwable> set2 = this.F;
        Objects.requireNonNull(set2);
        return set2;
    }
}
