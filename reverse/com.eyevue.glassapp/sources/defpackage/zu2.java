package defpackage;

import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class zu2<T> extends d2<T> {
    public final Queue<T> c;

    public zu2(Queue<T> queue) {
        this.c = (Queue) bqc.checkNotNull(queue);
    }

    @Override // defpackage.d2
    @tv1
    public T computeNext() {
        return this.c.isEmpty() ? a() : this.c.remove();
    }
}
