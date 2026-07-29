package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ox5<T, U extends Collection<? super T>, Open, Close> extends m1<T, U> {
    public final sqf<U> c;
    public final p1d<? extends Open> d;
    public final im6<? super Open, ? extends p1d<? extends Close>> e;

    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -8466418554264089604L;
        public volatile boolean F;
        public volatile boolean L;
        public long M;
        public long Q;
        public final oof<? super C> a;
        public final sqf<C> b;
        public final p1d<? extends Open> c;
        public final im6<? super Open, ? extends p1d<? extends Close>> d;
        public final tcf<C> H = new tcf<>(vw5.bufferSize());
        public final wm2 e = new wm2();
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<vof> m = new AtomicReference<>();
        public Map<Long, C> N = new LinkedHashMap();
        public final mb0 C = new mb0();

        /* JADX INFO: renamed from: ox5$a$a, reason: collision with other inner class name */
        public static final class C0587a<Open> extends AtomicReference<vof> implements u76<Open>, o84 {
            private static final long serialVersionUID = -8498650778633225126L;
            public final a<?, ?, Open, ?> a;

            public C0587a(a<?, ?, Open, ?> parent) {
                this.a = parent;
            }

            @Override // defpackage.o84
            public void dispose() {
                bpf.cancel(this);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return get() == bpf.CANCELLED;
            }

            @Override // defpackage.oof
            public void onComplete() {
                lazySet(bpf.CANCELLED);
                this.a.e(this);
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                lazySet(bpf.CANCELLED);
                this.a.a(this, t);
            }

            @Override // defpackage.oof
            public void onNext(Open t) {
                this.a.d(t);
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                bpf.setOnce(this, s, Long.MAX_VALUE);
            }
        }

        public a(oof<? super C> actual, p1d<? extends Open> bufferOpen, im6<? super Open, ? extends p1d<? extends Close>> bufferClose, sqf<C> bufferSupplier) {
            this.a = actual;
            this.b = bufferSupplier;
            this.c = bufferOpen;
            this.d = bufferClose;
        }

        public void a(o84 subscriber, Throwable ex) {
            bpf.cancel(this.m);
            this.e.delete(subscriber);
            onError(ex);
        }

        public void b(b<T, C> closer, long idx) {
            boolean z;
            this.e.delete(closer);
            if (this.e.size() == 0) {
                bpf.cancel(this.m);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    this.H.offer(map.remove(Long.valueOf(idx)));
                    if (z) {
                        this.F = true;
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            long j = this.Q;
            oof<? super C> oofVar = this.a;
            tcf<C> tcfVar = this.H;
            int iAddAndGet = 1;
            do {
                long j2 = this.f.get();
                while (j != j2) {
                    if (this.L) {
                        tcfVar.clear();
                        return;
                    }
                    boolean z = this.F;
                    if (z && this.C.get() != null) {
                        tcfVar.clear();
                        this.C.tryTerminateConsumer(oofVar);
                        return;
                    }
                    C cPoll = tcfVar.poll();
                    boolean z2 = cPoll == null;
                    if (z && z2) {
                        oofVar.onComplete();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(cPoll);
                        j++;
                    }
                }
                if (j == j2) {
                    if (this.L) {
                        tcfVar.clear();
                        return;
                    }
                    if (this.F) {
                        if (this.C.get() != null) {
                            tcfVar.clear();
                            this.C.tryTerminateConsumer(oofVar);
                            return;
                        } else if (tcfVar.isEmpty()) {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                this.Q = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (bpf.cancel(this.m)) {
                this.L = true;
                this.e.dispose();
                synchronized (this) {
                    this.N = null;
                }
                if (getAndIncrement() != 0) {
                    this.H.clear();
                }
            }
        }

        public void d(Open open) {
            try {
                C c = this.b.get();
                Objects.requireNonNull(c, "The bufferSupplier returned a null Collection");
                C c2 = c;
                p1d<? extends Close> p1dVarApply = this.d.apply(open);
                Objects.requireNonNull(p1dVarApply, "The bufferClose returned a null Publisher");
                p1d<? extends Close> p1dVar = p1dVarApply;
                long j = this.M;
                this.M = 1 + j;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.N;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), c2);
                        b bVar = new b(this, j);
                        this.e.add(bVar);
                        p1dVar.subscribe(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                bpf.cancel(this.m);
                onError(th2);
            }
        }

        public void e(C0587a<Open> os) {
            this.e.delete(os);
            if (this.e.size() == 0) {
                bpf.cancel(this.m);
                this.F = true;
                c();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.e.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.H.offer(it.next());
                    }
                    this.N = null;
                    this.F = true;
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C.tryAddThrowableOrReport(t)) {
                this.e.dispose();
                synchronized (this) {
                    this.N = null;
                }
                this.F = true;
                c();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.N;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        it.next().add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.m, s)) {
                C0587a c0587a = new C0587a(this);
                this.e.add(c0587a);
                this.c.subscribe(c0587a);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            wm0.add(this.f, n);
            c();
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<vof> implements u76<Object>, o84 {
        private static final long serialVersionUID = -8498650778633225126L;
        public final a<T, C, ?, ?> a;
        public final long b;

        public b(a<T, C, ?, ?> parent, long index) {
            this.a = parent;
            this.b = index;
        }

        @Override // defpackage.o84
        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                lazySet(bpfVar);
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            vof vofVar = get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar == bpfVar) {
                dxd.onError(t);
            } else {
                lazySet(bpfVar);
                this.a.a(this, t);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            vof vofVar = get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                lazySet(bpfVar);
                vofVar.cancel();
                this.a.b(this, this.b);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public ox5(vw5<T> source, p1d<? extends Open> bufferOpen, im6<? super Open, ? extends p1d<? extends Close>> bufferClose, sqf<U> bufferSupplier) {
        super(source);
        this.d = bufferOpen;
        this.e = bufferClose;
        this.c = bufferSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        a aVar = new a(s, this.d, this.e, this.c);
        s.onSubscribe(aVar);
        this.b.subscribe((u76) aVar);
    }
}
