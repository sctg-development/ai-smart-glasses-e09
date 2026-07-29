package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y9b extends c4b<Long> {
    public final e6e a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public static final class a extends AtomicReference<o84> implements o84, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        public final wgb<? super Long> a;
        public final long b;
        public long c;

        public a(wgb<? super Long> actual, long start, long end) {
            this.a = actual;
            this.c = start;
            this.b = end;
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
            if (isDisposed()) {
                return;
            }
            long j = this.c;
            this.a.onNext(Long.valueOf(j));
            if (j != this.b) {
                this.c = j + 1;
                return;
            }
            if (!isDisposed()) {
                this.a.onComplete();
            }
            c94.dispose(this);
        }

        public void setResource(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public y9b(long start, long end, long initialDelay, long period, TimeUnit unit, e6e scheduler) {
        this.d = initialDelay;
        this.e = period;
        this.f = unit;
        this.a = scheduler;
        this.b = start;
        this.c = end;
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
        a aVar = new a(observer, this.b, this.c);
        observer.onSubscribe(aVar);
        e6e e6eVar = this.a;
        if (!(e6eVar instanceof lhg)) {
            aVar.setResource(e6eVar.schedulePeriodicallyDirect(aVar, this.d, this.e, this.f));
            return;
        }
        e6e.c cVarCreateWorker = e6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.d, this.e, this.f);
    }
}
