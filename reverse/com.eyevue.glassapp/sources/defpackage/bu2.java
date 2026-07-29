package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class bu2<T> implements yfe<T> {

    @dza
    public final AtomicReference<yfe<T>> a;

    public bu2(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        this.a = new AtomicReference<>(yfeVar);
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        yfe<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
