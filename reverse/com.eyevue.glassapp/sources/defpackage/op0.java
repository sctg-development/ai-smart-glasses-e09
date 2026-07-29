package defpackage;

import defpackage.rmc;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public abstract class op0<T extends rmc> {
    public static final int b = 20;
    public final Queue<T> a = z8h.createQueue(20);

    public abstract T a();

    public T b() {
        T tPoll = this.a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void offer(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
