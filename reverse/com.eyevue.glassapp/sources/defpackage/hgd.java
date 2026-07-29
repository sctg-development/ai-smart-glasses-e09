package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class hgd {
    public final aw3<zn5> a;

    public hgd(aw3<zn5> aw3Var) {
        this.a = aw3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupListener$0(s33 s33Var, zzc zzcVar) {
        ((zn5) zzcVar.get()).registerRolloutsStateSubscriber(am5.a, s33Var);
        w59.getLogger().d("Registering RemoteConfig Rollouts subscriber");
    }

    public void setupListener(p7h p7hVar) {
        if (p7hVar == null) {
            w59.getLogger().w("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final s33 s33Var = new s33(p7hVar);
            this.a.whenAvailable(new aw3.a() { // from class: ggd
                @Override // aw3.a
                public final void handle(zzc zzcVar) {
                    hgd.lambda$setupListener$0(s33Var, zzcVar);
                }
            });
        }
    }
}
