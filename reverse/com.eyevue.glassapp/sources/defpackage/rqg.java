package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class rqg<T> implements jqg<T> {
    public final mqg a;
    public final String b;
    public final it4 c;
    public final ung<T, byte[]> d;
    public final sqg e;

    public rqg(mqg mqgVar, String str, it4 it4Var, ung<T, byte[]> ungVar, sqg sqgVar) {
        this.a = mqgVar;
        this.b = str;
        this.c = it4Var;
        this.d = ungVar;
        this.e = sqgVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$send$0(Exception exc) {
    }

    public mqg b() {
        return this.a;
    }

    @Override // defpackage.jqg
    public void schedule(jx4<T> jx4Var, arg argVar) {
        this.e.send(rfe.builder().setTransportContext(this.a).b(jx4Var).setTransportName(this.b).c(this.d).a(this.c).build(), argVar);
    }

    @Override // defpackage.jqg
    public void send(jx4<T> jx4Var) {
        schedule(jx4Var, new arg() { // from class: qqg
            @Override // defpackage.arg
            public final void onSchedule(Exception exc) {
                rqg.lambda$send$0(exc);
            }
        });
    }
}
