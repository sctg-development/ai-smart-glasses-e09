package defpackage;

import java.util.Collection;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
@g17
@i48
@np4
public abstract class ef6<E> extends uf6<E> implements BlockingDeque<E> {
    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        return m().drainTo(c);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return m().offer(e, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerFirst(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return m().offerFirst(e, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerLast(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return m().offerLast(e, timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    @tv1
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        return m().poll(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    @tv1
    public E pollFirst(long timeout, TimeUnit unit) throws InterruptedException {
        return m().pollFirst(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque
    @tv1
    public E pollLast(long timeout, TimeUnit unit) throws InterruptedException {
        return m().pollLast(timeout, unit);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        m().put(e);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putFirst(E e) throws InterruptedException {
        m().putFirst(e);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putLast(E e) throws InterruptedException {
        m().putLast(e);
    }

    @Override // defpackage.uf6
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract BlockingDeque<E> m();

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return m().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        return m().take();
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeFirst() throws InterruptedException {
        return m().takeFirst();
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeLast() throws InterruptedException {
        return m().takeLast();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c, int maxElements) {
        return m().drainTo(c, maxElements);
    }
}
