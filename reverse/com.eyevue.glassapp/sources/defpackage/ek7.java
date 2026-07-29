package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ek7 implements bff<Boolean> {
    public final boolean a;

    public ek7(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @dza
    public Boolean getValue() {
        return Boolean.valueOf(this.a);
    }
}
