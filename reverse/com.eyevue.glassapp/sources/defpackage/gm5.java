package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class gm5 implements a07 {
    public static final String d = "fire-fst";
    public static final bda.i<String> e;
    public static final bda.i<String> f;
    public static final bda.i<String> g;
    public final zzc<p67> a;
    public final zzc<d7h> b;
    public final yn5 c;

    static {
        bda.e<String> eVar = bda.f;
        e = bda.i.of("x-firebase-client-log-type", eVar);
        f = bda.i.of(ln5.w, eVar);
        g = bda.i.of("x-firebase-gmpid", eVar);
    }

    public gm5(@kya zzc<d7h> zzcVar, @kya zzc<p67> zzcVar2, @l1b yn5 yn5Var) {
        this.b = zzcVar;
        this.a = zzcVar2;
        this.c = yn5Var;
    }

    private void maybeAddGmpAppId(@kya bda bdaVar) {
        yn5 yn5Var = this.c;
        if (yn5Var == null) {
            return;
        }
        String applicationId = yn5Var.getApplicationId();
        if (applicationId.length() != 0) {
            bdaVar.put(g, applicationId);
        }
    }

    @Override // defpackage.a07
    public void updateMetadata(@kya bda bdaVar) {
        if (this.a.get() == null || this.b.get() == null) {
            return;
        }
        int code = this.a.get().getHeartBeatCode(d).getCode();
        if (code != 0) {
            bdaVar.put(e, Integer.toString(code));
        }
        bdaVar.put(f, this.b.get().getUserAgent());
        maybeAddGmpAppId(bdaVar);
    }
}
