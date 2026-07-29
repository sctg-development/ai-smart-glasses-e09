package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class sv9<T> extends ww5<T> {
    public final ow9<? extends T>[] b;

    public static final class a<T> extends ConcurrentLinkedQueue<T> implements d<T> {
        private static final long serialVersionUID = -4025173261791142821L;
        public int a;
        public final AtomicInteger b = new AtomicInteger();

        @Override // sv9.d
        public int consumerIndex() {
            return this.a;
        }

        @Override // sv9.d
        public void drop() {
            poll();
        }

        @Override // defpackage.fxe
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, sv9.d, defpackage.fxe
        @g1b
        public T poll() {
            T t = (T) super.poll();
            if (t != null) {
                this.a++;
            }
            return t;
        }

        @Override // sv9.d
        public int producerIndex() {
            return this.b.get();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, defpackage.fxe
        public boolean offer(T t) {
            this.b.getAndIncrement();
            return super.offer(t);
        }
    }

    public static final class b<T> extends qt0<T> implements zv9<T> {
        private static final long serialVersionUID = -660395290758764731L;
        public boolean C;
        public long F;
        public final oof<? super T> a;
        public final d<Object> d;
        public final int f;
        public volatile boolean m;
        public final xm2 b = new xm2();
        public final AtomicLong c = new AtomicLong();
        public final nb0 e = new nb0();

        public b(oof<? super T> oofVar, int i, d<Object> dVar) {
            this.a = oofVar;
            this.f = i;
            this.d = dVar;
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
                        oofVar.onError(this.e.terminate());
                        return;
                    } else {
                        if (dVar.consumerIndex() == this.f) {
                            oofVar.onComplete();
                            return;
                        }
                        Object objPoll = dVar.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != j0b.COMPLETE) {
                            oofVar.onNext(objPoll);
                            j++;
                        }
                    }
                }
                if (j == j2) {
                    if (this.e.get() != null) {
                        dVar.clear();
                        oofVar.onError(this.e.terminate());
                        return;
                    } else {
                        while (dVar.peek() == j0b.COMPLETE) {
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

        @Override // defpackage.fxe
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

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.d.offer(j0b.COMPLETE);
            drain();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.b.dispose();
            this.d.offer(j0b.COMPLETE);
            drain();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.b.add(p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.d.offer(t);
            drain();
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T t;
            do {
                t = (T) this.d.poll();
            } while (t == j0b.COMPLETE);
            return t;
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.c, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.C = true;
            return 2;
        }
    }

    public interface d<T> extends fxe<T> {
        int consumerIndex();

        void drop();

        T peek();

        @Override // java.util.Queue, sv9.d, defpackage.fxe
        @g1b
        T poll();

        int producerIndex();
    }

    public sv9(ow9<? extends T>[] ow9VarArr) {
        this.b = ow9VarArr;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        ow9[] ow9VarArr = this.b;
        int length = ow9VarArr.length;
        b bVar = new b(oofVar, length, length <= ww5.bufferSize() ? new c(length) : new a());
        oofVar.onSubscribe(bVar);
        nb0 nb0Var = bVar.e;
        for (ow9 ow9Var : ow9VarArr) {
            if (bVar.isCancelled() || nb0Var.get() != null) {
                return;
            }
            ow9Var.subscribe(bVar);
        }
    }

    public static final class c<T> extends AtomicReferenceArray<T> implements d<T> {
        private static final long serialVersionUID = -7969063454040569579L;
        public final AtomicInteger a;
        public int b;

        public c(int i) {
            super(i);
            this.a = new AtomicInteger();
        }

        @Override // defpackage.fxe
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // sv9.d
        public int consumerIndex() {
            return this.b;
        }

        @Override // sv9.d
        public void drop() {
            int i = this.b;
            lazySet(i, null);
            this.b = i + 1;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.b == producerIndex();
        }

        @Override // defpackage.fxe
        public boolean offer(T t) {
            d3b.requireNonNull(t, "value is null");
            int andIncrement = this.a.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t);
            return true;
        }

        @Override // sv9.d
        public T peek() {
            int i = this.b;
            if (i == length()) {
                return null;
            }
            return get(i);
        }

        @Override // sv9.d, java.util.Queue, defpackage.fxe
        @g1b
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

        @Override // sv9.d
        public int producerIndex() {
            return this.a.get();
        }

        @Override // defpackage.fxe
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException();
        }
    }
}
