package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x9b extends Observable<Long> {
    public final d6e a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        public final vgb<? super Long> a;
        public final long b;
        public long c;

        public a(vgb<? super Long> vgbVar, long j, long j2) {
            this.a = vgbVar;
            this.c = j;
            this.b = j2;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == d94.DISPOSED;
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
            } else {
                d94.dispose(this);
                this.a.onComplete();
            }
        }

        public void setResource(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public x9b(long j, long j2, long j3, long j4, TimeUnit timeUnit, d6e d6eVar) {
        this.d = j3;
        this.e = j4;
        this.f = timeUnit;
        this.a = d6eVar;
        this.b = j;
        this.c = j2;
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
    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Long> vgbVar) {
        a aVar = new a(vgbVar, this.b, this.c);
        vgbVar.onSubscribe(aVar);
        d6e d6eVar = this.a;
        if (!(d6eVar instanceof khg)) {
            aVar.setResource(d6eVar.schedulePeriodicallyDirect(aVar, this.d, this.e, this.f));
            return;
        }
        d6e.c cVarCreateWorker = d6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.d, this.e, this.f);
    }
}
