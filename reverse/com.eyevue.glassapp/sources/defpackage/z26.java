package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class z26 extends vw5<Long> {
    public final e6e b;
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
        public final AtomicReference<o84> d = new AtomicReference<>();

        public a(oof<? super Long> actual, long start, long end) {
            this.a = actual;
            this.c = start;
            this.b = end;
        }

        @Override // defpackage.vof
        public void cancel() {
            c94.dispose(this.d);
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            o84 o84Var = this.d.get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                long j = get();
                if (j == 0) {
                    this.a.onError(new qfa("Can't deliver value " + this.c + " due to lack of requests"));
                    c94.dispose(this.d);
                    return;
                }
                long j2 = this.c;
                this.a.onNext(Long.valueOf(j2));
                if (j2 == this.b) {
                    if (this.d.get() != c94Var) {
                        this.a.onComplete();
                    }
                    c94.dispose(this.d);
                } else {
                    this.c = j2 + 1;
                    if (j != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                }
            }
        }

        public void setResource(o84 d) {
            c94.setOnce(this.d, d);
        }
    }

    public z26(long start, long end, long initialDelay, long period, TimeUnit unit, e6e scheduler) {
        this.e = initialDelay;
        this.f = period;
        this.m = unit;
        this.b = scheduler;
        this.c = start;
        this.d = end;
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
    public void subscribeActual(oof<? super Long> s) {
        a aVar = new a(s, this.c, this.d);
        s.onSubscribe(aVar);
        e6e e6eVar = this.b;
        if (!(e6eVar instanceof lhg)) {
            aVar.setResource(e6eVar.schedulePeriodicallyDirect(aVar, this.e, this.f, this.m));
            return;
        }
        e6e.c cVarCreateWorker = e6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.e, this.f, this.m);
    }
}
