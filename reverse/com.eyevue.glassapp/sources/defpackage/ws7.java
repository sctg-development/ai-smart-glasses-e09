package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ws7<T> implements ld5<T>, lk8<T> {
    public static final ws7<Object> b = new ws7<>(null);
    public final T a;

    private ws7(T t) {
        this.a = t;
    }

    public static <T> ld5<T> create(T t) {
        return new ws7(ypc.checkNotNull(t, "instance cannot be null"));
    }

    public static <T> ld5<T> createNullable(T t) {
        return t == null ? nullInstanceFactory() : new ws7(t);
    }

    private static <T> ws7<T> nullInstanceFactory() {
        return (ws7<T>) b;
    }

    @Override // defpackage.c0d
    public T get() {
        return this.a;
    }
}
