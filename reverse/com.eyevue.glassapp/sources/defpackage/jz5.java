package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jz5<T> extends vw5<T> {
    public final w46<T> b;
    public final cn0 c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[cn0.values().length];
            a = iArr;
            try {
                iArr[cn0.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[cn0.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[cn0.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[cn0.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static abstract class b<T> extends AtomicLong implements r06<T>, vof {
        private static final long serialVersionUID = 7326289992464377023L;
        public final oof<? super T> a;
        public final che b = new che();

        public b(oof<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            if (isCancelled()) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                this.b.dispose();
            }
        }

        public boolean b(Throwable e) {
            if (isCancelled()) {
                return false;
            }
            try {
                this.a.onError(e);
                return true;
            } finally {
                this.b.dispose();
            }
        }

        public void c() {
        }

        @Override // defpackage.vof
        public final void cancel() {
            this.b.dispose();
            d();
        }

        public void d() {
        }

        @Override // defpackage.r06
        public final boolean isCancelled() {
            return this.b.isDisposed();
        }

        @Override // defpackage.jq4
        public void onComplete() {
            a();
        }

        @Override // defpackage.jq4
        public final void onError(Throwable e) {
            if (e == null) {
                e = bz4.createNullPointerException("onError called with a null Throwable.");
            }
            if (signalError(e)) {
                return;
            }
            dxd.onError(e);
        }

        @Override // defpackage.vof
        public final void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
                c();
            }
        }

        @Override // defpackage.r06
        public final long requested() {
            return get();
        }

        @Override // defpackage.r06
        public final r06<T> serialize() {
            return new i(this);
        }

        @Override // defpackage.r06
        public final void setCancellable(io1 c) {
            setDisposable(new po1(c));
        }

        @Override // defpackage.r06
        public final void setDisposable(o84 d) {
            this.b.update(d);
        }

        public boolean signalError(Throwable e) {
            return b(e);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        @Override // defpackage.r06
        public final boolean tryOnError(Throwable e) {
            if (e == null) {
                e = bz4.createNullPointerException("tryOnError called with a null Throwable.");
            }
            return signalError(e);
        }
    }

    public static final class c<T> extends b<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        public final tcf<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public c(oof<? super T> actual, int capacityHint) {
            super(actual);
            this.c = new tcf<>(capacityHint);
            this.f = new AtomicInteger();
        }

        @Override // jz5.b
        public void c() {
            e();
        }

        @Override // jz5.b
        public void d() {
            if (this.f.getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        public void e() {
            if (this.f.getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            tcf<T> tcfVar = this.c;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (isCancelled()) {
                        tcfVar.clear();
                        return;
                    }
                    boolean z = this.e;
                    T tPoll = tcfVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        Throwable th = this.d;
                        if (th != null) {
                            b(th);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(tPoll);
                    j2++;
                }
                if (j2 == j) {
                    if (isCancelled()) {
                        tcfVar.clear();
                        return;
                    }
                    boolean z3 = this.e;
                    boolean zIsEmpty = tcfVar.isEmpty();
                    if (z3 && zIsEmpty) {
                        Throwable th2 = this.d;
                        if (th2 != null) {
                            b(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this, j2);
                }
                iAddAndGet = this.f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // jz5.b, defpackage.jq4
        public void onComplete() {
            this.e = true;
            e();
        }

        @Override // defpackage.jq4
        public void onNext(T t) {
            if (this.e || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
            } else {
                this.c.offer(t);
                e();
            }
        }

        @Override // jz5.b
        public boolean signalError(Throwable e) {
            if (this.e || isCancelled()) {
                return false;
            }
            this.d = e;
            this.e = true;
            e();
            return true;
        }
    }

    public static final class d<T> extends h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public d(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // jz5.h
        public void e() {
        }
    }

    public static final class e<T> extends h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        public e(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // jz5.h
        public void e() {
            onError(new qfa("create: could not emit value due to lack of requests"));
        }
    }

    public static final class f<T> extends b<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        public final AtomicReference<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public f(oof<? super T> downstream) {
            super(downstream);
            this.c = new AtomicReference<>();
            this.f = new AtomicInteger();
        }

        @Override // jz5.b
        public void c() {
            e();
        }

        @Override // jz5.b
        public void d() {
            if (this.f.getAndIncrement() == 0) {
                this.c.lazySet(null);
            }
        }

        public void e() {
            if (this.f.getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            AtomicReference<T> atomicReference = this.c;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (isCancelled()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z = this.e;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z2 = andSet == null;
                    if (z && z2) {
                        Throwable th = this.d;
                        if (th != null) {
                            b(th);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(andSet);
                    j2++;
                }
                if (j2 == j) {
                    if (isCancelled()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z3 = this.e;
                    boolean z4 = atomicReference.get() == null;
                    if (z3 && z4) {
                        Throwable th2 = this.d;
                        if (th2 != null) {
                            b(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this, j2);
                }
                iAddAndGet = this.f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // jz5.b, defpackage.jq4
        public void onComplete() {
            this.e = true;
            e();
        }

        @Override // defpackage.jq4
        public void onNext(T t) {
            if (this.e || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
            } else {
                this.c.set(t);
                e();
            }
        }

        @Override // jz5.b
        public boolean signalError(Throwable e) {
            if (this.e || isCancelled()) {
                return false;
            }
            this.d = e;
            this.e = true;
            e();
            return true;
        }
    }

    public static final class g<T> extends b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        public g(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.jq4
        public void onNext(T t) {
            long j;
            if (isCancelled()) {
                return;
            }
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
                return;
            }
            this.a.onNext(t);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    public static abstract class h<T> extends b<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        public h(oof<? super T> downstream) {
            super(downstream);
        }

        public abstract void e();

        @Override // defpackage.jq4
        public final void onNext(T t) {
            if (isCancelled()) {
                return;
            }
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
            } else if (get() == 0) {
                e();
            } else {
                this.a.onNext(t);
                wm0.produced(this, 1L);
            }
        }
    }

    public static final class i<T> extends AtomicInteger implements r06<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        public final b<T> a;
        public final mb0 b = new mb0();
        public final ywe<T> c = new tcf(16);
        public volatile boolean d;

        public i(b<T> emitter) {
            this.a = emitter;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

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
        public void b() {
            b<T> bVar = this.a;
            ywe<T> yweVar = this.c;
            mb0 mb0Var = this.b;
            int iAddAndGet = 1;
            while (!bVar.isCancelled()) {
                if (mb0Var.get() != null) {
                    yweVar.clear();
                    mb0Var.tryTerminateConsumer(bVar);
                    return;
                }
                boolean z = this.d;
                T tPoll = yweVar.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    bVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    bVar.onNext(tPoll);
                }
            }
            yweVar.clear();
        }

        @Override // defpackage.r06
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // defpackage.jq4
        public void onComplete() {
            if (this.a.isCancelled() || this.d) {
                return;
            }
            this.d = true;
            a();
        }

        @Override // defpackage.jq4
        public void onError(Throwable t) {
            if (tryOnError(t)) {
                return;
            }
            dxd.onError(t);
        }

        @Override // defpackage.jq4
        public void onNext(T t) {
            if (this.a.isCancelled() || this.d) {
                return;
            }
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.a.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                ywe<T> yweVar = this.c;
                synchronized (yweVar) {
                    yweVar.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.r06
        public long requested() {
            return this.a.requested();
        }

        @Override // defpackage.r06
        public r06<T> serialize() {
            return this;
        }

        @Override // defpackage.r06
        public void setCancellable(io1 c) {
            this.a.setCancellable(c);
        }

        @Override // defpackage.r06
        public void setDisposable(o84 d) {
            this.a.setDisposable(d);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.a.toString();
        }

        @Override // defpackage.r06
        public boolean tryOnError(Throwable t) {
            if (!this.a.isCancelled() && !this.d) {
                if (t == null) {
                    t = bz4.createNullPointerException("onError called with a null Throwable.");
                }
                if (this.b.tryAddThrowable(t)) {
                    this.d = true;
                    a();
                    return true;
                }
            }
            return false;
        }
    }

    public jz5(w46<T> source, cn0 backpressure) {
        this.b = source;
        this.c = backpressure;
    }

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
    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> oofVar) {
        b gVar;
        int i2 = a.a[this.c.ordinal()];
        if (i2 == 1) {
            gVar = new g(oofVar);
        } else if (i2 == 2) {
            gVar = new e(oofVar);
        } else if (i2 != 3) {
            gVar = i2 != 4 ? new c(oofVar, vw5.bufferSize()) : new f(oofVar);
        } else {
            gVar = new d(oofVar);
        }
        oofVar.onSubscribe(gVar);
        try {
            this.b.subscribe(gVar);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            gVar.onError(th);
        }
    }
}
