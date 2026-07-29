package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pza<T> {
    public static final pza<Object> b = new pza<>(null);
    public final Object a;

    private pza(Object obj) {
        this.a = obj;
    }

    @hya
    public static <T> pza<T> createOnComplete() {
        return (pza<T>) b;
    }

    @hya
    public static <T> pza<T> createOnError(@hya Throwable th) {
        d3b.requireNonNull(th, "error is null");
        return new pza<>(j0b.error(th));
    }

    @hya
    public static <T> pza<T> createOnNext(@hya T t) {
        d3b.requireNonNull(t, "value is null");
        return new pza<>(t);
    }

    public boolean equals(Object obj) {
        if (obj instanceof pza) {
            return d3b.equals(this.a, ((pza) obj).a);
        }
        return false;
    }

    @g1b
    public Throwable getError() {
        Object obj = this.a;
        if (j0b.isError(obj)) {
            return j0b.getError(obj);
        }
        return null;
    }

    @g1b
    public T getValue() {
        Object obj = this.a;
        if (obj == null || j0b.isError(obj)) {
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
        return j0b.isError(this.a);
    }

    public boolean isOnNext() {
        Object obj = this.a;
        return (obj == null || j0b.isError(obj)) ? false : true;
    }

    public String toString() {
        Object obj = this.a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (j0b.isError(obj)) {
            return "OnErrorNotification[" + j0b.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.a + "]";
    }
}
