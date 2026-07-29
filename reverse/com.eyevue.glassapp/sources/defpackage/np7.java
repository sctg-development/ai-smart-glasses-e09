package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class np7 {
    public static final void requirePrecondition(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        throwIllegalArgumentException(dm6Var.invoke());
    }

    public static final void throwIllegalArgumentException(@dza String str) {
        throw new IllegalArgumentException(str);
    }
}
