package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class iz6<K, T> extends Observable<T> {
    public final K a;

    public iz6(@g1b K k) {
        this.a = k;
    }

    @g1b
    public K getKey() {
        return this.a;
    }
}
