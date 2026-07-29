package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gt3<T> implements u76<T> {
    public vof a;

    public final void a() {
        vof vofVar = this.a;
        this.a = bpf.CANCELLED;
        vofVar.cancel();
    }

    public void b() {
        c(Long.MAX_VALUE);
    }

    public final void c(long n) {
        vof vofVar = this.a;
        if (vofVar != null) {
            vofVar.request(n);
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (qt4.validate(this.a, s, getClass())) {
            this.a = s;
            b();
        }
    }
}
