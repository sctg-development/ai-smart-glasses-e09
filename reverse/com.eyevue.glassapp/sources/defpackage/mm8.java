package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class mm8 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mq8.values().length];
            try {
                iArr[mq8.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mq8.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[mq8.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @dza
    public static <T> kk8<T> lazy(@dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "initializer");
        oo3 oo3Var = null;
        return new etf(dm6Var, oo3Var, 2, oo3Var);
    }

    @dza
    public static <T> kk8<T> lazy(@dza mq8 mq8Var, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(mq8Var, "mode");
        t08.checkNotNullParameter(dm6Var, "initializer");
        int i = a.a[mq8Var.ordinal()];
        int i2 = 2;
        if (i == 1) {
            oo3 oo3Var = null;
            return new etf(dm6Var, oo3Var, i2, oo3Var);
        }
        if (i == 2) {
            return new m2e(dm6Var);
        }
        if (i == 3) {
            return new t3h(dm6Var);
        }
        throw new ixa();
    }

    @dza
    public static final <T> kk8<T> lazy(@k1b Object obj, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "initializer");
        return new etf(dm6Var, obj);
    }
}
