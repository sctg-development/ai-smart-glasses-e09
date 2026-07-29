package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class sjb implements Runnable {
    public final /* synthetic */ yjb a;

    public /* synthetic */ sjb(yjb yjbVar) {
        this.a = yjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.triggerForcefulClose();
    }
}
