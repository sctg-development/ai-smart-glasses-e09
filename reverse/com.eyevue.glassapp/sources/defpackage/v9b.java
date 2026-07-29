package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class v9b extends Observable<Long> {
    public final d6e a;
    public final long b;
    public final long c;
    public final TimeUnit d;

    public static final class a extends AtomicReference<p84> implements p84, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        public final vgb<? super Long> a;
        public long b;

        public a(vgb<? super Long> vgbVar) {
            this.a = vgbVar;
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
            if (get() != d94.DISPOSED) {
                vgb<? super Long> vgbVar = this.a;
                long j = this.b;
                this.b = 1 + j;
                vgbVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public v9b(long j, long j2, TimeUnit timeUnit, d6e d6eVar) {
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.a = d6eVar;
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
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        d6e d6eVar = this.a;
        if (!(d6eVar instanceof khg)) {
            aVar.setResource(d6eVar.schedulePeriodicallyDirect(aVar, this.b, this.c, this.d));
            return;
        }
        d6e.c cVarCreateWorker = d6eVar.createWorker();
        aVar.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(aVar, this.b, this.c, this.d);
    }
}
