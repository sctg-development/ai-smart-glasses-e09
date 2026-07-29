package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class us7<T> implements id5<T>, hk8<T> {
    public static final us7<Object> b = new us7<>(null);
    public final T a;

    private us7(T t) {
        this.a = t;
    }

    public static <T> id5<T> create(T t) {
        return new us7(aqc.checkNotNull(t, "instance cannot be null"));
    }

    public static <T> id5<T> createNullable(T t) {
        return t == null ? nullInstanceFactory() : new us7(t);
    }

    private static <T> us7<T> nullInstanceFactory() {
        return (us7<T>) b;
    }

    @Override // defpackage.b0d
    public T get() {
        return this.a;
    }
}
