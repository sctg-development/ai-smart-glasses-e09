package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pp7 {
    public static final long a = -9223372034707292160L;

    public static final void checkPrecondition(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        throwIllegalStateException(dm6Var.invoke());
    }

    public static final void requirePrecondition(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        throwIllegalArgumentException(dm6Var.invoke());
    }

    public static final void throwIllegalArgumentException(@dza String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void throwIllegalStateException(@dza String str) {
        throw new IllegalStateException(str);
    }
}
