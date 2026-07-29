package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class op7 {
    public static final void checkPrecondition(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        throwIllegalStateException(dm6Var.invoke());
    }

    @dza
    public static final <T> T checkPreconditionNotNull(@k1b T t, @dza dm6<String> dm6Var) {
        if (t != null) {
            return t;
        }
        throwIllegalStateExceptionForNullCheck(dm6Var.invoke());
        throw new bg8();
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

    @dza
    public static final Void throwIllegalStateExceptionForNullCheck(@dza String str) {
        throw new IllegalStateException(str);
    }

    public static final void checkPrecondition(boolean z) {
        if (z) {
            return;
        }
        throwIllegalStateException("Check failed.");
    }

    @dza
    public static final <T> T checkPreconditionNotNull(@k1b T t) {
        if (t != null) {
            return t;
        }
        throwIllegalStateExceptionForNullCheck("Required value was null.");
        throw new bg8();
    }
}
