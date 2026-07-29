package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class vs7<T> implements jd5<T>, jk8<T> {
    public static final vs7<Object> b = new vs7<>(null);
    public final T a;

    private vs7(T t) {
        this.a = t;
    }

    public static <T> jd5<T> create(T t) {
        return new vs7(eqc.checkNotNull(t, "instance cannot be null"));
    }

    public static <T> jd5<T> createNullable(T t) {
        return t == null ? nullInstanceFactory() : new vs7(t);
    }

    private static <T> vs7<T> nullInstanceFactory() {
        return (vs7<T>) b;
    }

    @Override // defpackage.b0d
    public T get() {
        return this.a;
    }
}
