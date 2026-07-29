package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ss7 {
    @dza
    public static final rn5 getInstallations(@dza fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        rn5 rn5Var = rn5.getInstance();
        t08.checkNotNullExpressionValue(rn5Var, "getInstance(...)");
        return rn5Var;
    }

    @dza
    public static final rn5 installations(@dza fl5 fl5Var, @dza jl5 jl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(jl5Var, "app");
        rn5 rn5Var = rn5.getInstance(jl5Var);
        t08.checkNotNullExpressionValue(rn5Var, "getInstance(...)");
        return rn5Var;
    }
}
