package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class mqb<T> implements zzc<T>, aw3<T> {
    public static final aw3.a<Object> c = new aw3.a() { // from class: jqb
        @Override // aw3.a
        public final void handle(zzc zzcVar) {
            mqb.lambda$static$0(zzcVar);
        }
    };
    public static final zzc<Object> d = new zzc() { // from class: kqb
        @Override // defpackage.zzc
        public final Object get() {
            return mqb.lambda$static$1();
        }
    };

    @k07("this")
    public aw3.a<T> a;
    public volatile zzc<T> b;

    private mqb(aw3.a<T> aVar, zzc<T> zzcVar) {
        this.a = aVar;
        this.b = zzcVar;
    }

    public static <T> mqb<T> d() {
        return new mqb<>(c, d);
    }

    public static <T> mqb<T> e(zzc<T> zzcVar) {
        return new mqb<>(null, zzcVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(zzc zzcVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$1() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$whenAvailable$2(aw3.a aVar, aw3.a aVar2, zzc zzcVar) {
        aVar.handle(zzcVar);
        aVar2.handle(zzcVar);
    }

    public void f(zzc<T> zzcVar) {
        aw3.a<T> aVar;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.a;
            this.a = null;
            this.b = zzcVar;
        }
        aVar.handle(zzcVar);
    }

    @Override // defpackage.zzc
    public T get() {
        return this.b.get();
    }

    @Override // defpackage.aw3
    public void whenAvailable(@kya final aw3.a<T> aVar) {
        zzc<T> zzcVar;
        zzc<T> zzcVar2;
        zzc<T> zzcVar3 = this.b;
        zzc<Object> zzcVar4 = d;
        if (zzcVar3 != zzcVar4) {
            aVar.handle(zzcVar3);
            return;
        }
        synchronized (this) {
            zzcVar = this.b;
            if (zzcVar != zzcVar4) {
                zzcVar2 = zzcVar;
            } else {
                final aw3.a<T> aVar2 = this.a;
                this.a = new aw3.a() { // from class: lqb
                    @Override // aw3.a
                    public final void handle(zzc zzcVar5) {
                        mqb.lambda$whenAvailable$2(aVar2, aVar, zzcVar5);
                    }
                };
                zzcVar2 = null;
            }
        }
        if (zzcVar2 != null) {
            aVar.handle(zzcVar);
        }
    }
}
