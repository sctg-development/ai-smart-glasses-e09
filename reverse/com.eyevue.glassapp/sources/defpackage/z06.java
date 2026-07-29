package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class z06<T> extends r76<T> {
    public final boolean c;
    public final T d;

    public z06(boolean hasDefault, T defaultItem) {
        this.c = hasDefault;
        this.d = defaultItem;
    }

    @Override // defpackage.r76
    public void a(vof s) {
        s.request(1L);
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (isDone()) {
            return;
        }
        c();
        if (this.c) {
            complete(this.d);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        complete(t);
    }
}
