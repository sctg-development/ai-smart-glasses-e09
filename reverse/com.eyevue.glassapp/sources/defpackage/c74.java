package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class c74 implements ss2 {
    public final v12 a;
    public final g74 b;

    @jp7
    public c74(v12 v12Var, g74 g74Var) {
        this.a = v12Var;
        this.b = g74Var;
    }

    @Override // defpackage.ss2
    public void onConnectionSubscribed() {
    }

    @Override // defpackage.ss2
    public void onConnectionUnsubscribed() {
        this.a.queue(this.b).subscribe(io6.emptyConsumer(), io6.emptyConsumer());
    }
}
