package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class i36<T> extends r76<T> {
    public final boolean c;
    public final T d;

    public i36(boolean hasDefault, T defaultItem) {
        this.c = hasDefault;
        this.d = defaultItem;
    }

    @Override // defpackage.r76
    public void a(vof s) {
        s.request(Long.MAX_VALUE);
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (isDone()) {
            return;
        }
        T t = this.b;
        c();
        if (t != null) {
            complete(t);
        } else if (this.c) {
            complete(this.d);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.b = t;
    }
}
