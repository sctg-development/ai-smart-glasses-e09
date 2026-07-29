package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class sdb<T> extends feb<T> {
    public final boolean c;
    public final T d;

    public sdb(boolean hasDefault, T defaultItem) {
        this.c = hasDefault;
        this.d = defaultItem;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (isDone()) {
            return;
        }
        T t = this.b;
        a();
        if (t != null) {
            complete(t);
        } else if (this.c) {
            complete(this.d);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (this.b == null) {
            this.b = t;
        } else {
            this.b = null;
            completeExceptionally(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }
}
