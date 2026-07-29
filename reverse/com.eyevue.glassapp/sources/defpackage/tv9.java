package defpackage;

import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class tv9<T> extends vw5<T> {
    public final nw9<? extends T>[] b;

    public static final class a<T> extends ConcurrentLinkedQueue<T> implements d<T> {
        private static final long serialVersionUID = -4025173261791142821L;
        public int a;
        public final AtomicInteger b = new AtomicInteger();

        @Override // tv9.d
        public int consumerIndex() {
            return this.a;
        }

        @Override // tv9.d
        public void drop() {
            poll();
        }

        @Override // defpackage.exe
        public boolean offer(T v1, T v2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, tv9.d, defpackage.exe
        @h1b
        public T poll() {
            T t = (T) super.poll();
            if (t != null) {
                this.a++;
            }
            return t;
        }

        @Override // tv9.d
        public int producerIndex() {
            return this.b.get();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, defpackage.exe
        public boolean offer(T e) {
            this.b.getAndIncrement();
            return super.offer(e);
        }
    }

    public static final class b<T> extends pt0<T> implements yv9<T> {
        private static final long serialVersionUID = -660395290758764731L;
        public boolean C;
        public long F;
        public final oof<? super T> a;
        public final d<Object> d;
        public final int f;
        public volatile boolean m;
        public final wm2 b = new wm2();
        public final AtomicLong c = new AtomicLong();
        public final mb0 e = new mb0();

        public b(oof<? super T> actual, int sourceCount, d<Object> queue) {
            this.a = actual;
            this.f = sourceCount;
            this.d = queue;
        }

        public void a() {
            oof<? super T> oofVar = this.a;
            d<Object> dVar = this.d;
            int iAddAndGet = 1;
            while (!this.m) {
                Throwable th = this.e.get();
                if (th != null) {
                    dVar.clear();
                    oofVar.onError(th);
                    return;
                }
                boolean z = dVar.producerIndex() == this.f;
                if (!dVar.isEmpty()) {
                    oofVar.onNext(null);
                }
                if (z) {
                    oofVar.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            dVar.clear();
        }

        public void b() {
            oof<? super T> oofVar = this.a;
            d<Object> dVar = this.d;
            long j = this.F;
            int iAddAndGet = 1;
            do {
                long j2 = this.c.get();
                while (j != j2) {
                    if (this.m) {
                        dVar.clear();
                        return;
                    }
                    if (this.e.get() != null) {
                        dVar.clear();
                        this.e.tryTerminateConsumer(this.a);
                        return;
                    } else {
                        if (dVar.consumerIndex() == this.f) {
                            oofVar.onComplete();
                            return;
                        }
                        Object objPoll = dVar.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != k0b.COMPLETE) {
                            oofVar.onNext(objPoll);
                            j++;
                        }
                    }
                }
                if (j == j2) {
                    if (this.e.get() != null) {
                        dVar.clear();
                        this.e.tryTerminateConsumer(this.a);
                        return;
                    } else {
                        while (dVar.peek() == k0b.COMPLETE) {
                            dVar.drop();
                        }
                        if (dVar.consumerIndex() == this.f) {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                this.F = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.b.dispose();
            if (getAndIncrement() == 0) {
                this.d.clear();
            }
        }

        @Override // defpackage.exe
        public void clear() {
            this.d.clear();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.C) {
                a();
            } else {
                b();
            }
        }

        public boolean isCancelled() {
            return this.m;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.d.offer(k0b.COMPLETE);
            drain();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            if (this.e.tryAddThrowableOrReport(e)) {
                this.b.dispose();
                this.d.offer(k0b.COMPLETE);
                drain();
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            this.b.add(d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.d.offer(value);
            drain();
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            T t;
            do {
                t = (T) this.d.poll();
            } while (t == k0b.COMPLETE);
            return t;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.c, n);
                drain();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            this.C = true;
            return 2;
        }
    }

    public interface d<T> extends exe<T> {
        int consumerIndex();

        void drop();

        T peek();

        @Override // java.util.Queue, tv9.d, defpackage.exe
        @h1b
        T poll();

        int producerIndex();
    }

    public tv9(nw9<? extends T>[] sources) {
        this.b = sources;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        nw9[] nw9VarArr = this.b;
        int length = nw9VarArr.length;
        b bVar = new b(s, length, length <= vw5.bufferSize() ? new c(length) : new a());
        s.onSubscribe(bVar);
        mb0 mb0Var = bVar.e;
        for (nw9 nw9Var : nw9VarArr) {
            if (bVar.isCancelled() || mb0Var.get() != null) {
                return;
            }
            nw9Var.subscribe(bVar);
        }
    }

    public static final class c<T> extends AtomicReferenceArray<T> implements d<T> {
        private static final long serialVersionUID = -7969063454040569579L;
        public final AtomicInteger a;
        public int b;

        public c(int length) {
            super(length);
            this.a = new AtomicInteger();
        }

        @Override // defpackage.exe
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // tv9.d
        public int consumerIndex() {
            return this.b;
        }

        @Override // tv9.d
        public void drop() {
            int i = this.b;
            lazySet(i, null);
            this.b = i + 1;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.b == producerIndex();
        }

        @Override // defpackage.exe
        public boolean offer(T value) {
            Objects.requireNonNull(value, "value is null");
            int andIncrement = this.a.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, value);
            return true;
        }

        @Override // tv9.d
        public T peek() {
            int i = this.b;
            if (i == length()) {
                return null;
            }
            return get(i);
        }

        @Override // tv9.d, java.util.Queue, defpackage.exe
        @h1b
        public T poll() {
            int i = this.b;
            if (i == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.a;
            do {
                T t = get(i);
                if (t != null) {
                    this.b = i + 1;
                    lazySet(i, null);
                    return t;
                }
            } while (atomicInteger.get() != i);
            return null;
        }

        @Override // tv9.d
        public int producerIndex() {
            return this.a.get();
        }

        @Override // defpackage.exe
        public boolean offer(T v1, T v2) {
            throw new UnsupportedOperationException();
        }
    }
}
