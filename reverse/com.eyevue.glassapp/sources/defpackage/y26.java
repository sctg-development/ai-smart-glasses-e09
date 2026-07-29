package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y26 extends ww5<Long> {
    public final d6e b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final TimeUnit m;

    public static final class a extends AtomicLong implements vof, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final oof<? super Long> a;
        public final long b;
        public long c;
        public final AtomicReference<p84> d = new AtomicReference<>();

        public a(oof<? super Long> oofVar, long j, long j2) {
            this.a = oofVar;
            this.c = j;
            this.b = j2;
        }

        @Override // defpackage.vof
        public void cancel() {
            d94.dispose(this.d);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            p84 p84Var = this.d.get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var != d94Var) {
                long j = get();
                if (j == 0) {
                    this.a.onError(new rfa("Can't deliver value " + this.c + " due to lack of requests"));
                    d94.dispose(this.d);
                    return;
                }
                long j2 = this.c;
                this.a.onNext(Long.valueOf(j2));
                if (j2 == this.b) {
                    if (this.d.get() != d94Var) {
                        this.a.onComplete();
                    }
                    d94.dispose(this.d);
                } else {
                    this.c = j2 + 1;
                    if (j != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                }
            }
        }

        public void setResource(p84 p84Var) {
            d94.setOnce(this.d, p84Var);
        }
    }

    public y26(long j, long j2, long j3, long j4, TimeUnit timeUnit, d6e d6eVar) {
        this.e = j3;
        this.f = j4;
        this.m = timeUnit;
        this.b = d6eVar;
        this.c = j;
        this.d = j2;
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
    public void subscribeActual(oof<? super Long> oofVar) {
        a aVar = new a(oofVar, this.c, this.d);
        oofVar.onSubscribe(aVar);
        d6e d6eVar = this.b;
        if (!(d6eVar instanceof khg)) {
            aVar.setResource(d6eVar.schedulePeriodicallyDirect(aVar, this.e, this.f, this.m));
            return;
        }
        d6e.c cVarCreateWorker = d6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.e, this.f, this.m);
    }
}
