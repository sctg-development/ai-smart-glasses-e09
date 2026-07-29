package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pqd extends yg6 {
    public static final cc0.c<b> e = cc0.c.create("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    public final yra b;
    public final nqd c;
    public final xsf d;

    @nkh
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            pqd.this.refresh();
        }
    }

    public class b {
        public b() {
        }

        public void resolutionAttempted(fhf fhfVar) {
            if (fhfVar.isOk()) {
                pqd.this.c.reset();
            } else {
                pqd.this.c.schedule(pqd.this.new a());
            }
        }
    }

    public class c extends yra.e {
        public yra.e a;

        public c(yra.e eVar) {
            this.a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$0() {
            pqd.this.c.schedule(pqd.this.new a());
        }

        @Override // yra.e, yra.f
        public void onError(fhf fhfVar) {
            this.a.onError(fhfVar);
            pqd.this.d.execute(new Runnable() { // from class: qqd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onError$0();
                }
            });
        }

        @Override // yra.e
        public void onResult(yra.g gVar) {
            cc0 attributes = gVar.getAttributes();
            cc0.c<b> cVar = pqd.e;
            if (attributes.get(cVar) != null) {
                throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
            }
            this.a.onResult(gVar.toBuilder().setAttributes(gVar.getAttributes().toBuilder().set(cVar, pqd.this.new b()).build()).build());
        }
    }

    public pqd(yra yraVar, nqd nqdVar, xsf xsfVar) {
        super(yraVar);
        this.b = yraVar;
        this.c = nqdVar;
        this.d = xsfVar;
    }

    @nkh
    public yra c() {
        return this.b;
    }

    @Override // defpackage.yg6, defpackage.yra
    public void shutdown() {
        super.shutdown();
        this.c.reset();
    }

    @Override // defpackage.yg6, defpackage.yra
    public void start(yra.e eVar) {
        super.start((yra.e) new c(eVar));
    }
}
