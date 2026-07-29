package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class s66<T, R> extends n1<T, R> {
    public final fz0<R, ? super T, R> c;
    public final Callable<R> d;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -1776795561228106469L;
        public volatile boolean C;
        public Throwable F;
        public vof H;
        public R L;
        public int M;
        public final oof<? super R> a;
        public final fz0<R, ? super T, R> b;
        public final zwe<R> c;
        public final AtomicLong d;
        public final int e;
        public final int f;
        public volatile boolean m;

        public a(oof<? super R> oofVar, fz0<R, ? super T, R> fz0Var, R r, int i) {
            this.a = oofVar;
            this.b = fz0Var;
            this.L = r;
            this.e = i;
            this.f = i - (i >> 2);
            scf scfVar = new scf(i);
            this.c = scfVar;
            scfVar.offer(r);
            this.d = new AtomicLong();
        }

        public void a() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            zwe<R> zweVar = this.c;
            int i = this.f;
            int i2 = this.M;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.m) {
                        zweVar.clear();
                        return;
                    }
                    boolean z = this.C;
                    if (z && (th = this.F) != null) {
                        zweVar.clear();
                        oofVar.onError(th);
                        return;
                    }
                    R rPoll = zweVar.poll();
                    boolean z2 = rPoll == null;
                    if (z && z2) {
                        oofVar.onComplete();
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(rPoll);
                    j2++;
                    i2++;
                    if (i2 == i) {
                        this.H.request(i);
                        i2 = 0;
                    }
                }
                if (j2 == j && this.C) {
                    Throwable th2 = this.F;
                    if (th2 != null) {
                        zweVar.clear();
                        oofVar.onError(th2);
                        return;
                    } else if (zweVar.isEmpty()) {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    xm0.produced(this.d, j2);
                }
                this.M = i2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.m = true;
            this.H.cancel();
            if (getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.F = th;
            this.C = true;
            a();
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
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            try {
                R r = (R) d3b.requireNonNull(this.b.apply(this.L, t), "The accumulator returned a null value");
                this.L = r;
                this.c.offer(r);
                a();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.H.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.H, vofVar)) {
                this.H = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(this.e - 1);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.d, j);
                a();
            }
        }
    }

    public s66(ww5<T> ww5Var, Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        super(ww5Var);
        this.c = fz0Var;
        this.d = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        try {
            this.b.subscribe((v76) new a(oofVar, this.c, d3b.requireNonNull(this.d.call(), "The seed supplied is null"), ww5.bufferSize()));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
