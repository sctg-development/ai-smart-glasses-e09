package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ix4<T> {
    public final Class<T> a;
    public final T b;

    public ix4(Class<T> cls, T t) {
        this.a = (Class) cqc.checkNotNull(cls);
        this.b = (T) cqc.checkNotNull(t);
    }

    public T getPayload() {
        return this.b;
    }

    public Class<T> getType() {
        return this.a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.b);
    }
}
