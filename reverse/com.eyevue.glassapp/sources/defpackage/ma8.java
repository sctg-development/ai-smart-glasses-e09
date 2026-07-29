package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ma8 {
    public static /* synthetic */ void AtomicInt$annotations() {
    }

    @dza
    public static final Object nativeClass(@dza Object obj) {
        return obj.getClass();
    }

    @dza
    public static final String simpleIdentityToString(@dza Object obj, @k1b String str) {
        if (str == null) {
            str = obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('@');
        yjf yjfVar = yjf.a;
        String str2 = String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb.append(str2);
        return sb.toString();
    }

    @o1d
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m3253synchronized(@dza Object obj, @dza dm6<? extends R> dm6Var) {
        R rInvoke;
        synchronized (obj) {
            try {
                rInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
        return rInvoke;
    }
}
