package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k26<T, K, V> extends n1<T, fz6<K, V>> {
    public final fm6<? super T, ? extends K> c;
    public final fm6<? super T, ? extends V> d;
    public final int e;
    public final boolean f;
    public final fm6<? super su2<Object>, ? extends Map<K, Object>> m;

    public static final class a<K, V> implements su2<c<K, V>> {
        public final Queue<c<K, V>> a;

        public a(Queue<c<K, V>> queue) {
            this.a = queue;
        }

        @Override // defpackage.su2
        public void accept(c<K, V> cVar) {
            this.a.offer(cVar);
        }
    }

    public static final class b<T, K, V> extends qt0<fz6<K, V>> implements v76<T> {
        public static final Object Z = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        public final Queue<c<K, V>> C;
        public vof F;
        public final AtomicBoolean H = new AtomicBoolean();
        public final AtomicLong L = new AtomicLong();
        public final AtomicInteger M = new AtomicInteger(1);
        public Throwable N;
        public volatile boolean Q;
        public boolean X;
        public boolean Y;
        public final oof<? super fz6<K, V>> a;
        public final fm6<? super T, ? extends K> b;
        public final fm6<? super T, ? extends V> c;
        public final int d;
        public final boolean e;
        public final Map<Object, c<K, V>> f;
        public final ucf<fz6<K, V>> m;

        public b(oof<? super fz6<K, V>> oofVar, fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, int i, boolean z, Map<Object, c<K, V>> map, Queue<c<K, V>> queue) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = fm6Var2;
            this.d = i;
            this.e = z;
            this.f = map;
            this.C = queue;
            this.m = new ucf<>(i);
        }

        private void completeEvictions() {
            if (this.C != null) {
                int i = 0;
                while (true) {
                    c<K, V> cVarPoll = this.C.poll();
                    if (cVarPoll == null) {
                        break;
                    }
                    cVarPoll.onComplete();
                    i++;
                }
                if (i != 0) {
                    this.M.addAndGet(-i);
                }
            }
        }

        public boolean a(boolean z, boolean z2, oof<?> oofVar, ucf<?> ucfVar) {
            if (this.H.get()) {
                ucfVar.clear();
                return true;
            }
            if (this.e) {
                if (!z || !z2) {
                    return false;
                }
                Throwable th = this.N;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th2 = this.N;
            if (th2 != null) {
                ucfVar.clear();
                oofVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        public void b() {
            Throwable th;
            ucf<fz6<K, V>> ucfVar = this.m;
            oof<? super fz6<K, V>> oofVar = this.a;
            int iAddAndGet = 1;
            while (!this.H.get()) {
                boolean z = this.Q;
                if (z && !this.e && (th = this.N) != null) {
                    ucfVar.clear();
                    oofVar.onError(th);
                    return;
                }
                oofVar.onNext(null);
                if (z) {
                    Throwable th2 = this.N;
                    if (th2 != null) {
                        oofVar.onError(th2);
                        return;
                    } else {
                        oofVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void c() {
            ucf<fz6<K, V>> ucfVar = this.m;
            oof<? super fz6<K, V>> oofVar = this.a;
            int iAddAndGet = 1;
            do {
                long j = this.L.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.Q;
                    fz6<K, V> fz6VarPoll = ucfVar.poll();
                    boolean z2 = fz6VarPoll == null;
                    if (a(z, z2, oofVar, ucfVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(fz6VarPoll);
                    j2++;
                }
                if (j2 == j && a(this.Q, ucfVar.isEmpty(), oofVar, ucfVar)) {
                    return;
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.L.addAndGet(-j2);
                    }
                    this.F.request(j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H.compareAndSet(false, true)) {
                completeEvictions();
                if (this.M.decrementAndGet() == 0) {
                    this.F.cancel();
                }
            }
        }

        @Override // defpackage.fxe
        public void clear() {
            this.m.clear();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.Y) {
                b();
            } else {
                c();
            }
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.X) {
                return;
            }
            Iterator<c<K, V>> it = this.f.values().iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.f.clear();
            Queue<c<K, V>> queue = this.C;
            if (queue != null) {
                queue.clear();
            }
            this.X = true;
            this.Q = true;
            drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.X) {
                exd.onError(th);
                return;
            }
            this.X = true;
            Iterator<c<K, V>> it = this.f.values().iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.f.clear();
            Queue<c<K, V>> queue = this.C;
            if (queue != null) {
                queue.clear();
            }
            this.N = th;
            this.Q = true;
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.oof
        public void onNext(T t) {
            boolean z;
            c cVar;
            if (this.X) {
                return;
            }
            ucf<fz6<K, V>> ucfVar = this.m;
            try {
                K kApply = this.b.apply(t);
                Object obj = kApply != null ? kApply : Z;
                c<K, V> cVar2 = this.f.get(obj);
                if (cVar2 != null) {
                    z = false;
                    cVar = cVar2;
                } else {
                    if (this.H.get()) {
                        return;
                    }
                    c cVarCreateWith = c.createWith(kApply, this.d, this, this.e);
                    this.f.put(obj, cVarCreateWith);
                    this.M.getAndIncrement();
                    z = true;
                    cVar = cVarCreateWith;
                }
                try {
                    cVar.onNext(d3b.requireNonNull(this.c.apply(t), "The valueSelector returned null"));
                    completeEvictions();
                    if (z) {
                        ucfVar.offer(cVar);
                        drain();
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.F.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.F.cancel();
                onError(th2);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.F, vofVar)) {
                this.F = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(this.d);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.L, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.Y = true;
            return 2;
        }

        @Override // defpackage.fxe
        @g1b
        public fz6<K, V> poll() {
            return this.m.poll();
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) Z;
            }
            this.f.remove(k);
            if (this.M.decrementAndGet() == 0) {
                this.F.cancel();
                if (this.Y || getAndIncrement() != 0) {
                    return;
                }
                this.m.clear();
            }
        }
    }

    public static final class c<K, T> extends fz6<K, T> {
        public final d<T, K> c;

        public c(K k, d<T, K> dVar) {
            super(k);
            this.c = dVar;
        }

        public static <T, K> c<K, T> createWith(K k, int i, b<?, K, T> bVar, boolean z) {
            return new c<>(k, new d(i, bVar, k, z));
        }

        public void onComplete() {
            this.c.onComplete();
        }

        public void onError(Throwable th) {
            this.c.onError(th);
        }

        public void onNext(T t) {
            this.c.onNext(t);
        }

        @Override // defpackage.ww5
        public void subscribeActual(oof<? super T> oofVar) {
            this.c.subscribe(oofVar);
        }
    }

    public static final class d<T, K> extends qt0<T> implements p1d<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        public boolean L;
        public int M;
        public final K a;
        public final ucf<T> b;
        public final b<?, K, T> c;
        public final boolean d;
        public volatile boolean f;
        public Throwable m;
        public final AtomicLong e = new AtomicLong();
        public final AtomicBoolean C = new AtomicBoolean();
        public final AtomicReference<oof<? super T>> F = new AtomicReference<>();
        public final AtomicBoolean H = new AtomicBoolean();

        public d(int i, b<?, K, T> bVar, K k, boolean z) {
            this.b = new ucf<>(i);
            this.c = bVar;
            this.a = k;
            this.d = z;
        }

        public boolean a(boolean z, boolean z2, oof<? super T> oofVar, boolean z3, long j) {
            if (this.C.get()) {
                while (this.b.poll() != null) {
                    j++;
                }
                if (j != 0) {
                    this.c.F.request(j);
                }
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.m;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.m;
            if (th2 != null) {
                this.b.clear();
                oofVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        public void b() {
            Throwable th;
            ucf<T> ucfVar = this.b;
            oof<? super T> oofVar = this.F.get();
            int iAddAndGet = 1;
            while (true) {
                if (oofVar != null) {
                    if (this.C.get()) {
                        return;
                    }
                    boolean z = this.f;
                    if (z && !this.d && (th = this.m) != null) {
                        ucfVar.clear();
                        oofVar.onError(th);
                        return;
                    }
                    oofVar.onNext(null);
                    if (z) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            oofVar.onError(th2);
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oofVar == null) {
                    oofVar = this.F.get();
                }
            }
        }

        public void c() {
            ucf<T> ucfVar = this.b;
            boolean z = this.d;
            oof<? super T> oofVar = this.F.get();
            int iAddAndGet = 1;
            while (true) {
                if (oofVar != null) {
                    long j = this.e.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z2 = this.f;
                        T tPoll = ucfVar.poll();
                        boolean z3 = tPoll == null;
                        long j3 = j2;
                        if (a(z2, z3, oofVar, z, j2)) {
                            return;
                        }
                        if (z3) {
                            j2 = j3;
                            break;
                        } else {
                            oofVar.onNext(tPoll);
                            j2 = j3 + 1;
                        }
                    }
                    if (j2 == j) {
                        long j4 = j2;
                        if (a(this.f, ucfVar.isEmpty(), oofVar, z, j2)) {
                            return;
                        } else {
                            j2 = j4;
                        }
                    }
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.e.addAndGet(-j2);
                        }
                        this.c.F.request(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oofVar == null) {
                    oofVar = this.F.get();
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.C.compareAndSet(false, true)) {
                this.c.cancel(this.a);
                drain();
            }
        }

        @Override // defpackage.fxe
        public void clear() {
            ucf<T> ucfVar = this.b;
            while (ucfVar.poll() != null) {
                this.M++;
            }
            d();
        }

        public void d() {
            int i = this.M;
            if (i != 0) {
                this.M = 0;
                this.c.F.request(i);
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.L) {
                b();
            } else {
                c();
            }
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            if (!this.b.isEmpty()) {
                return false;
            }
            d();
            return true;
        }

        public void onComplete() {
            this.f = true;
            drain();
        }

        public void onError(Throwable th) {
            this.m = th;
            this.f = true;
            drain();
        }

        public void onNext(T t) {
            this.b.offer(t);
            drain();
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() {
            T tPoll = this.b.poll();
            if (tPoll != null) {
                this.M++;
                return tPoll;
            }
            d();
            return null;
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.e, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.L = true;
            return 2;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> oofVar) {
            if (!this.H.compareAndSet(false, true)) {
                ps4.error(new IllegalStateException("Only one Subscriber allowed!"), oofVar);
                return;
            }
            oofVar.onSubscribe(this);
            this.F.lazySet(oofVar);
            drain();
        }
    }

    public k26(ww5<T> ww5Var, fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, int i, boolean z, fm6<? super su2<Object>, ? extends Map<K, Object>> fm6Var3) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = fm6Var2;
        this.e = i;
        this.f = z;
        this.m = fm6Var3;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super fz6<K, V>> oofVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.m == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.m.apply(new a(concurrentLinkedQueue));
            }
            this.b.subscribe((v76) new b(oofVar, this.c, this.d, this.e, this.f, mapApply, concurrentLinkedQueue));
        } catch (Exception e) {
            ez4.throwIfFatal(e);
            oofVar.onSubscribe(rr4.INSTANCE);
            oofVar.onError(e);
        }
    }
}
