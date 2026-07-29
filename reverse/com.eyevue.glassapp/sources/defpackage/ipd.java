package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public abstract class ipd extends wo0 {
    public ipd(@k1b uy2<Object> uy2Var) {
        super(uy2Var);
        if (uy2Var != null && uy2Var.getContext() != tr4.a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return tr4.a;
    }
}
