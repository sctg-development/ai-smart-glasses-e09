package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l6b<T> extends c4b<T> {
    public final jbb<T> a;

    public static final class a<T> extends AtomicReference<o84> implements s7b<T>, o84 {
        private static final long serialVersionUID = -3434801548987643227L;
        public final wgb<? super T> a;

        public a(wgb<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.s7b, defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.jq4
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                dispose();
            }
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
            if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.a.onNext(t);
            }
        }

        @Override // defpackage.s7b
        public s7b<T> serialize() {
            return new b(this);
        }

        @Override // defpackage.s7b
        public void setCancellable(io1 c) {
            setDisposable(new po1(c));
        }

        @Override // defpackage.s7b
        public void setDisposable(o84 d) {
            c94.set(this, d);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.s7b
        public boolean tryOnError(Throwable t) {
            if (t == null) {
                t = bz4.createNullPointerException("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.a.onError(t);
                return true;
            } finally {
                dispose();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements s7b<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        public final s7b<T> a;
        public final mb0 b = new mb0();
        public final tcf<T> c = new tcf<>(16);
        public volatile boolean d;

        public b(s7b<T> emitter) {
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
            s7b<T> s7bVar = this.a;
            tcf<T> tcfVar = this.c;
            mb0 mb0Var = this.b;
            int iAddAndGet = 1;
            while (!s7bVar.isDisposed()) {
                if (mb0Var.get() != null) {
                    tcfVar.clear();
                    mb0Var.tryTerminateConsumer(s7bVar);
                    return;
                }
                boolean z = this.d;
                T tPoll = tcfVar.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    s7bVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    s7bVar.onNext(tPoll);
                }
            }
            tcfVar.clear();
        }

        @Override // defpackage.s7b, defpackage.o84
        public boolean isDisposed() {
            return this.a.isDisposed();
        }

        @Override // defpackage.jq4
        public void onComplete() {
            if (this.d || this.a.isDisposed()) {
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
            if (this.d || this.a.isDisposed()) {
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
                tcf<T> tcfVar = this.c;
                synchronized (tcfVar) {
                    tcfVar.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.s7b
        public s7b<T> serialize() {
            return this;
        }

        @Override // defpackage.s7b
        public void setCancellable(io1 c) {
            this.a.setCancellable(c);
        }

        @Override // defpackage.s7b
        public void setDisposable(o84 d) {
            this.a.setDisposable(d);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.a.toString();
        }

        @Override // defpackage.s7b
        public boolean tryOnError(Throwable t) {
            if (!this.d && !this.a.isDisposed()) {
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

    public l6b(jbb<T> source) {
        this.a = source;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
