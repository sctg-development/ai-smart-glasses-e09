package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m9h {
    public static final int a = 32;
    public static final int b = 5;
    public static final int c = 31;
    public static final int d = 33;

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    @dza
    public static final <E> qac<E> persistentVectorOf() {
        return k5f.c.getEMPTY();
    }

    @dza
    public static final Object[] presizedBufferWith(@k1b Object obj) {
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return objArr;
    }

    public static final int rootSize(int i) {
        return (i - 1) & (-32);
    }
}
