package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class iz5<T> extends ww5<T> {
    public final x46<T> b;
    public final dn0 c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dn0.values().length];
            a = iArr;
            try {
                iArr[dn0.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dn0.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dn0.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[dn0.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static abstract class b<T> extends AtomicLong implements s06<T>, vof {
        private static final long serialVersionUID = 7326289992464377023L;
        public final oof<? super T> a;
        public final dhe b = new dhe();

        public b(oof<? super T> oofVar) {
            this.a = oofVar;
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

        public boolean b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isCancelled()) {
                return false;
            }
            try {
                this.a.onError(th);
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

        @Override // defpackage.s06
        public final boolean isCancelled() {
            return this.b.isDisposed();
        }

        @Override // defpackage.kq4
        public void onComplete() {
            a();
        }

        @Override // defpackage.kq4
        public final void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.vof
        public final void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
                c();
            }
        }

        @Override // defpackage.s06
        public final long requested() {
            return get();
        }

        @Override // defpackage.s06
        public final s06<T> serialize() {
            return new i(this);
        }

        @Override // defpackage.s06
        public final void setCancellable(ho1 ho1Var) {
            setDisposable(new qo1(ho1Var));
        }

        @Override // defpackage.s06
        public final void setDisposable(p84 p84Var) {
            this.b.update(p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        @Override // defpackage.s06
        public boolean tryOnError(Throwable th) {
            return b(th);
        }
    }

    public static final class c<T> extends b<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        public final ucf<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public c(oof<? super T> oofVar, int i) {
            super(oofVar);
            this.c = new ucf<>(i);
            this.f = new AtomicInteger();
        }

        @Override // iz5.b
        public void c() {
            e();
        }

        @Override // iz5.b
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
            ucf<T> ucfVar = this.c;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (isCancelled()) {
                        ucfVar.clear();
                        return;
                    }
                    boolean z = this.e;
                    T tPoll = ucfVar.poll();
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
                        ucfVar.clear();
                        return;
                    }
                    boolean z3 = this.e;
                    boolean zIsEmpty = ucfVar.isEmpty();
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
                    xm0.produced(this, j2);
                }
                iAddAndGet = this.f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // iz5.b, defpackage.kq4
        public void onComplete() {
            this.e = true;
            e();
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.e || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.c.offer(t);
                e();
            }
        }

        @Override // iz5.b, defpackage.s06
        public boolean tryOnError(Throwable th) {
            if (this.e || isCancelled()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.d = th;
            this.e = true;
            e();
            return true;
        }
    }

    public static final class d<T> extends h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public d(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // iz5.h
        public void e() {
        }
    }

    public static final class e<T> extends h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        public e(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // iz5.h
        public void e() {
            onError(new rfa("create: could not emit value due to lack of requests"));
        }
    }

    public static final class f<T> extends b<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        public final AtomicReference<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public f(oof<? super T> oofVar) {
            super(oofVar);
            this.c = new AtomicReference<>();
            this.f = new AtomicInteger();
        }

        @Override // iz5.b
        public void c() {
            e();
        }

        @Override // iz5.b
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
                    xm0.produced(this, j2);
                }
                iAddAndGet = this.f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // iz5.b, defpackage.kq4
        public void onComplete() {
            this.e = true;
            e();
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.e || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.c.set(t);
                e();
            }
        }

        @Override // iz5.b, defpackage.s06
        public boolean tryOnError(Throwable th) {
            if (this.e || isCancelled()) {
                return false;
            }
            if (th == null) {
                onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.d = th;
            this.e = true;
            e();
            return true;
        }
    }

    public static final class g<T> extends b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        public g(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            long j;
            if (isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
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

        public h(oof<? super T> oofVar) {
            super(oofVar);
        }

        public abstract void e();

        @Override // defpackage.kq4
        public final void onNext(T t) {
            if (isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() == 0) {
                e();
            } else {
                this.a.onNext(t);
                xm0.produced(this, 1L);
            }
        }
    }

    public static final class i<T> extends AtomicInteger implements s06<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        public final b<T> a;
        public final nb0 b = new nb0();
        public final zwe<T> c = new ucf(16);
        public volatile boolean d;

        public i(b<T> bVar) {
            this.a = bVar;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            b<T> bVar = this.a;
            zwe<T> zweVar = this.c;
            nb0 nb0Var = this.b;
            int iAddAndGet = 1;
            while (!bVar.isCancelled()) {
                if (nb0Var.get() != null) {
                    zweVar.clear();
                    bVar.onError(nb0Var.terminate());
                    return;
                }
                boolean z = this.d;
                T tPoll = zweVar.poll();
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
            zweVar.clear();
        }

        @Override // defpackage.s06
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // defpackage.kq4
        public void onComplete() {
            if (this.a.isCancelled() || this.d) {
                return;
            }
            this.d = true;
            a();
        }

        @Override // defpackage.kq4
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.a.isCancelled() || this.d) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.a.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                zwe<T> zweVar = this.c;
                synchronized (zweVar) {
                    zweVar.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.s06
        public long requested() {
            return this.a.requested();
        }

        @Override // defpackage.s06
        public s06<T> serialize() {
            return this;
        }

        @Override // defpackage.s06
        public void setCancellable(ho1 ho1Var) {
            this.a.setCancellable(ho1Var);
        }

        @Override // defpackage.s06
        public void setDisposable(p84 p84Var) {
            this.a.setDisposable(p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.a.toString();
        }

        @Override // defpackage.s06
        public boolean tryOnError(Throwable th) {
            if (!this.a.isCancelled() && !this.d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.b.addThrowable(th)) {
                    this.d = true;
                    a();
                    return true;
                }
            }
            return false;
        }
    }

    public iz5(x46<T> x46Var, dn0 dn0Var) {
        this.b = x46Var;
        this.c = dn0Var;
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
    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        b gVar;
        int i2 = a.a[this.c.ordinal()];
        if (i2 == 1) {
            gVar = new g(oofVar);
        } else if (i2 == 2) {
            gVar = new e(oofVar);
        } else if (i2 != 3) {
            gVar = i2 != 4 ? new c(oofVar, ww5.bufferSize()) : new f(oofVar);
        } else {
            gVar = new d(oofVar);
        }
        oofVar.onSubscribe(gVar);
        try {
            this.b.subscribe(gVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            gVar.onError(th);
        }
    }
}
