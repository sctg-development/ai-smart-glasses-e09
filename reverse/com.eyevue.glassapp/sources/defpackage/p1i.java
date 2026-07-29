package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p1i implements ik {
    public jk<?, ?> a;

    public void ref(jk<?, ?> jkVar) {
        this.a = jkVar;
    }

    @Override // defpackage.ik
    public void syncCtrl(int i) {
        this.a.f(i);
    }

    @Override // defpackage.ik
    public void syncDesc(int i) {
        this.a.g(i);
    }
}
