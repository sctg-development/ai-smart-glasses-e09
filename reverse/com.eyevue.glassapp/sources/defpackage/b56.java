package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b56<T> extends ww5<T> implements qvc<T, T>, v76<T> {
    @g1b
    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasSubscribers();

    public abstract boolean hasThrowable();

    @yv1
    @hya
    public final b56<T> toSerialized() {
        return this instanceof rie ? this : new rie(this);
    }
}
