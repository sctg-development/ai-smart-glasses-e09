package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class cl5 implements go4 {
    public static final int a = 0;

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        mo4Var.commitComposition$ui_text_release();
    }

    public boolean equals(@k1b Object obj) {
        return obj instanceof cl5;
    }

    public int hashCode() {
        return sdd.getOrCreateKotlinClass(cl5.class).hashCode();
    }

    @dza
    public String toString() {
        return "FinishComposingTextCommand()";
    }
}
