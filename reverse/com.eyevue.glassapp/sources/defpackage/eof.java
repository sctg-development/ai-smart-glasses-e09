package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class eof<T> extends Observable<T> implements vgb<T> {
    @g1b
    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasObservers();

    public abstract boolean hasThrowable();

    @hya
    public final eof<T> toSerialized() {
        return this instanceof tie ? this : new tie(this);
    }
}
