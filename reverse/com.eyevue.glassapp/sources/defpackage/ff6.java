package defpackage;

import java.util.Collection;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class ff6<E> extends eh6<E> implements BlockingQueue<E> {
    @Override // java.util.concurrent.BlockingQueue
    @vn1
    public int drainTo(Collection<? super E> c, int maxElements) {
        return m().drainTo(c, maxElements);
    }

    @Override // java.util.concurrent.BlockingQueue
    @vn1
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return m().offer(e, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingQueue
    @vn1
    @tv1
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        return m().poll(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        m().put(e);
    }

    @Override // defpackage.eh6
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract BlockingQueue<E> m();

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return m().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingQueue
    @vn1
    public E take() throws InterruptedException {
        return m().take();
    }

    @Override // java.util.concurrent.BlockingQueue
    @vn1
    public int drainTo(Collection<? super E> c) {
        return m().drainTo(c);
    }
}
