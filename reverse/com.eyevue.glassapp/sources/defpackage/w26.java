package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class w26 extends ww5<Long> {
    public final d6e b;
    public final long c;
    public final long d;
    public final TimeUnit e;

    public static final class a extends AtomicLong implements vof, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final oof<? super Long> a;
        public long b;
        public final AtomicReference<p84> c = new AtomicReference<>();

        public a(oof<? super Long> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            d94.dispose(this.c);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.get() != d94.DISPOSED) {
                if (get() != 0) {
                    oof<? super Long> oofVar = this.a;
                    long j = this.b;
                    this.b = j + 1;
                    oofVar.onNext(Long.valueOf(j));
                    xm0.produced(this, 1L);
                    return;
                }
                this.a.onError(new rfa("Can't deliver value " + this.b + " due to lack of requests"));
                d94.dispose(this.c);
            }
        }

        public void setResource(p84 p84Var) {
            d94.setOnce(this.c, p84Var);
        }
    }

    public w26(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.b = d6eVar;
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
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        d6e d6eVar = this.b;
        if (!(d6eVar instanceof khg)) {
            aVar.setResource(d6eVar.schedulePeriodicallyDirect(aVar, this.c, this.d, this.e));
            return;
        }
        d6e.c cVarCreateWorker = d6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.c, this.d, this.e);
    }
}
