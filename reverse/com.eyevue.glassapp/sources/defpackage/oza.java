package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class oza<T> {
    public static final oza<Object> b = new oza<>(null);
    public final Object a;

    private oza(@h1b Object value) {
        this.a = value;
    }

    @iya
    public static <T> oza<T> createOnComplete() {
        return (oza<T>) b;
    }

    @iya
    public static <T> oza<T> createOnError(@iya Throwable error) {
        Objects.requireNonNull(error, "error is null");
        return new oza<>(k0b.error(error));
    }

    @iya
    public static <T> oza<T> createOnNext(T value) {
        Objects.requireNonNull(value, "value is null");
        return new oza<>(value);
    }

    public boolean equals(Object obj) {
        if (obj instanceof oza) {
            return Objects.equals(this.a, ((oza) obj).a);
        }
        return false;
    }

    @h1b
    public Throwable getError() {
        Object obj = this.a;
        if (k0b.isError(obj)) {
            return k0b.getError(obj);
        }
        return null;
    }

    @h1b
    public T getValue() {
        Object obj = this.a;
        if (obj == null || k0b.isError(obj)) {
            return null;
        }
        return (T) this.a;
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public boolean isOnComplete() {
        return this.a == null;
    }

    public boolean isOnError() {
        return k0b.isError(this.a);
    }

    public boolean isOnNext() {
        Object obj = this.a;
        return (obj == null || k0b.isError(obj)) ? false : true;
    }

    public String toString() {
        Object obj = this.a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (k0b.isError(obj)) {
            return "OnErrorNotification[" + k0b.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.a + "]";
    }
}
