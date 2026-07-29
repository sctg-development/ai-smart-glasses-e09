package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class xdf {
    @bq7
    private static final Void TODO() {
        throw new bza(null, 1, null);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> T also(T t, gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        gm6Var.invoke(t);
        return t;
    }

    @bq7
    private static final <T> T apply(T t, gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        gm6Var.invoke(t);
        return t;
    }

    @bq7
    private static final <T, R> R let(T t, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        return gm6Var.invoke(t);
    }

    @bq7
    private static final void repeat(int i, gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        for (int i2 = 0; i2 < i; i2++) {
            gm6Var.invoke(Integer.valueOf(i2));
        }
    }

    @bq7
    private static final <R> R run(dm6<? extends R> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        return dm6Var.invoke();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> T takeIf(T t, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (gm6Var.invoke(t).booleanValue()) {
            return t;
        }
        return null;
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> T takeUnless(T t, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (gm6Var.invoke(t).booleanValue()) {
            return null;
        }
        return t;
    }

    @bq7
    private static final <T, R> R with(T t, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        return gm6Var.invoke(t);
    }

    @bq7
    private static final Void TODO(String str) {
        t08.checkNotNullParameter(str, "reason");
        throw new bza("An operation is not implemented: " + str);
    }

    @bq7
    private static final <T, R> R run(T t, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        return gm6Var.invoke(t);
    }
}
