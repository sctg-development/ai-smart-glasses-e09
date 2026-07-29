package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class o8g<T> extends ThreadLocal<T> {
    public static final int b = 0;

    @dza
    public final dm6<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public o8g(@dza dm6<? extends T> dm6Var) {
        this.a = dm6Var;
    }

    @Override // java.lang.ThreadLocal
    public T get() {
        return (T) super.get();
    }

    @Override // java.lang.ThreadLocal
    @k1b
    public T initialValue() {
        return this.a.invoke();
    }

    @Override // java.lang.ThreadLocal
    public void remove() {
        super.remove();
    }

    @Override // java.lang.ThreadLocal
    public void set(T t) {
        super.set(t);
    }
}
