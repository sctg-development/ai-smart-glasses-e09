package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fof<T> extends c4b<T> implements wgb<T> {
    @h1b
    @zv1
    public abstract Throwable getThrowable();

    @zv1
    public abstract boolean hasComplete();

    @zv1
    public abstract boolean hasObservers();

    @zv1
    public abstract boolean hasThrowable();

    @iya
    @zv1
    public final fof<T> toSerialized() {
        return this instanceof uie ? this : new uie(this);
    }
}
