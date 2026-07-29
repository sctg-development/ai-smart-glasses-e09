package defpackage;

import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class kpb {
    public final PriorityBlockingQueue<fd5> a = new PriorityBlockingQueue<>();

    public void add(fd5 fd5Var) {
        this.a.add(fd5Var);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public boolean remove(fd5 fd5Var) {
        for (fd5 fd5Var2 : this.a) {
            if (fd5Var2 == fd5Var) {
                return this.a.remove(fd5Var2);
            }
        }
        return false;
    }

    public fd5<?> take() throws InterruptedException {
        return this.a.take();
    }

    public fd5<?> takeNow() {
        return this.a.poll();
    }
}
