package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPreconditions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preconditions.kt\nkotlin/PreconditionsKt__PreconditionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
public class kqc extends jqc {
    @bq7
    private static final void check(boolean z) {
        if (!z) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @bq7
    private static final <T> T checkNotNull(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @bq7
    private static final Void error(Object obj) {
        t08.checkNotNullParameter(obj, ax4.h);
        throw new IllegalStateException(obj.toString());
    }

    @bq7
    private static final void require(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @bq7
    private static final <T> T requireNotNull(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @bq7
    private static final void check(boolean z, dm6<? extends Object> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "lazyMessage");
        if (!z) {
            throw new IllegalStateException(dm6Var.invoke().toString());
        }
    }

    @bq7
    private static final <T> T checkNotNull(T t, dm6<? extends Object> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "lazyMessage");
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(dm6Var.invoke().toString());
    }

    @bq7
    private static final void require(boolean z, dm6<? extends Object> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "lazyMessage");
        if (!z) {
            throw new IllegalArgumentException(dm6Var.invoke().toString());
        }
    }

    @bq7
    private static final <T> T requireNotNull(T t, dm6<? extends Object> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "lazyMessage");
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(dm6Var.invoke().toString());
    }
}
