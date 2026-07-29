package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x3<T, U> extends Observable<U> implements u47<T> {
    public final eeb<T> a;

    public x3(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // defpackage.u47
    public final eeb<T> source() {
        return this.a;
    }
}
