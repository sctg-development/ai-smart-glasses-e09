package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class sm2 {
    @dza
    public static final km2 Composer(@dza hy7 hy7Var, @dza j78 j78Var) {
        t08.checkNotNullParameter(hy7Var, "sb");
        t08.checkNotNullParameter(j78Var, "json");
        return j78Var.getConfiguration().getPrettyPrint() ? new rm2(hy7Var, j78Var) : new km2(hy7Var);
    }
}
