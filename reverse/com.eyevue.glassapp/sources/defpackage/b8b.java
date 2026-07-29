package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class b8b<T> extends feb<T> {
    public final boolean c;
    public final T d;

    public b8b(boolean hasDefault, T defaultItem) {
        this.c = hasDefault;
        this.d = defaultItem;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (isDone()) {
            return;
        }
        a();
        if (this.c) {
            complete(this.d);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        complete(t);
    }
}
