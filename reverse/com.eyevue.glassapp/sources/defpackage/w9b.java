package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class w9b extends c4b<Long> {
    public final e6e a;
    public final long b;
    public final long c;
    public final TimeUnit d;

    public static final class a extends AtomicReference<o84> implements o84, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        public final wgb<? super Long> a;
        public long b;

        public a(wgb<? super Long> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == c94.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != c94.DISPOSED) {
                wgb<? super Long> wgbVar = this.a;
                long j = this.b;
                this.b = 1 + j;
                wgbVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public w9b(long initialDelay, long period, TimeUnit unit, e6e scheduler) {
        this.b = initialDelay;
        this.c = period;
        this.d = unit;
        this.a = scheduler;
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
    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Long> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        e6e e6eVar = this.a;
        if (!(e6eVar instanceof lhg)) {
            aVar.setResource(e6eVar.schedulePeriodicallyDirect(aVar, this.b, this.c, this.d));
            return;
        }
        e6e.c cVarCreateWorker = e6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.b, this.c, this.d);
    }
}
