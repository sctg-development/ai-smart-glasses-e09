package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a56<T> extends vw5<T> implements qvc<T, T>, u76<T> {
    @h1b
    @zv1
    public abstract Throwable getThrowable();

    @zv1
    public abstract boolean hasComplete();

    @zv1
    public abstract boolean hasSubscribers();

    @zv1
    public abstract boolean hasThrowable();

    @iya
    @zv1
    public final a56<T> toSerialized() {
        return this instanceof qie ? this : new qie(this);
    }
}
