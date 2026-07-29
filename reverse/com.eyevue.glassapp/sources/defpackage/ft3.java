package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ft3<T> implements v76<T> {
    public vof a;

    public final void a() {
        vof vofVar = this.a;
        this.a = cpf.CANCELLED;
        vofVar.cancel();
    }

    public void b() {
        c(Long.MAX_VALUE);
    }

    public final void c(long j) {
        vof vofVar = this.a;
        if (vofVar != null) {
            vofVar.request(j);
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public final void onSubscribe(vof vofVar) {
        if (rt4.validate(this.a, vofVar, getClass())) {
            this.a = vofVar;
            b();
        }
    }
}
