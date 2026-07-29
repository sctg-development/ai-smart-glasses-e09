package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x26 extends vw5<Long> {
    public final e6e b;
    public final long c;
    public final long d;
    public final TimeUnit e;

    public static final class a extends AtomicLong implements vof, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final oof<? super Long> a;
        public long b;
        public final AtomicReference<o84> c = new AtomicReference<>();

        public a(oof<? super Long> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            c94.dispose(this.c);
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.get() != c94.DISPOSED) {
                if (get() != 0) {
                    oof<? super Long> oofVar = this.a;
                    long j = this.b;
                    this.b = j + 1;
                    oofVar.onNext(Long.valueOf(j));
                    wm0.produced(this, 1L);
                    return;
                }
                this.a.onError(new qfa("Can't deliver value " + this.b + " due to lack of requests"));
                c94.dispose(this.c);
            }
        }

        public void setResource(o84 d) {
            c94.setOnce(this.c, d);
        }
    }

    public x26(long initialDelay, long period, TimeUnit unit, e6e scheduler) {
        this.c = initialDelay;
        this.d = period;
        this.e = unit;
        this.b = scheduler;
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
        a aVar = new a(s);
        s.onSubscribe(aVar);
        e6e e6eVar = this.b;
        if (!(e6eVar instanceof lhg)) {
            aVar.setResource(e6eVar.schedulePeriodicallyDirect(aVar, this.c, this.d, this.e));
            return;
        }
        e6e.c cVarCreateWorker = e6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.c, this.d, this.e);
    }
}
