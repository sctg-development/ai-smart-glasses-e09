package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class yx3 implements go4 {
    public static final int a = 0;

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        mo4Var.replace$ui_text_release(0, mo4Var.getLength$ui_text_release(), "");
    }

    public boolean equals(@k1b Object obj) {
        return obj instanceof yx3;
    }

    public int hashCode() {
        return sdd.getOrCreateKotlinClass(yx3.class).hashCode();
    }

    @dza
    public String toString() {
        return "DeleteAllCommand()";
    }
}
