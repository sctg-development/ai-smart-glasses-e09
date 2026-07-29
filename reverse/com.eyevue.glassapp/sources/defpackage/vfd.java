package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class vfd<T> extends c4b<T> implements tu2<T> {
    public abstract void accept(@iya T t);

    public abstract boolean hasObservers();

    @iya
    @zv1
    public final vfd<T> toSerialized() {
        return this instanceof sie ? this : new sie(this);
    }
}
