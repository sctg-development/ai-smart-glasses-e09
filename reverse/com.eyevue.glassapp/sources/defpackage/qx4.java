package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class qx4 implements rx4 {

    @dza
    public static final a b = new a(null);

    @dza
    public static final String c = "FIREBASE_APPQUALITY_SESSION";

    @dza
    public final zzc<nqg> a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @ip7
    public qx4(@dza zzc<nqg> zzcVar) {
        t08.checkNotNullParameter(zzcVar, "transportFactoryProvider");
        this.a = zzcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] encode(dme dmeVar) {
        String strEncode = eme.a.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(dmeVar);
        t08.checkNotNullExpressionValue(strEncode, "encode(...)");
        StringBuilder sb = new StringBuilder();
        sb.append("Session Event Type: ");
        sb.append(dmeVar.getEventType().name());
        byte[] bytes = strEncode.getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // defpackage.rx4
    public void log(@dza dme dmeVar) {
        t08.checkNotNullParameter(dmeVar, "sessionEvent");
        this.a.get().getTransport(c, dme.class, it4.of("json"), new ung() { // from class: px4
            @Override // defpackage.ung
            public final Object apply(Object obj) {
                return this.a.encode((dme) obj);
            }
        }).send(jx4.ofData(dmeVar));
    }
}
