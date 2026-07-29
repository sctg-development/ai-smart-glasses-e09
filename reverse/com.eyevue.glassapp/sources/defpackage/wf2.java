package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wf2 extends he2 {
    public final Throwable a;

    public wf2(Throwable error) {
        this.a = error;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        ur4.error(this.a, observer);
    }
}
