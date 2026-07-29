package defpackage;

import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class eh6<E> extends pf6<E> implements Queue<E> {
    @Override // java.util.Queue
    @kzb
    public E element() {
        return m().element();
    }

    @Override // defpackage.pf6, defpackage.ch6
    public abstract Queue<E> m();

    public boolean n(@kzb E e) {
        try {
            return add(e);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @tv1
    public E o() {
        try {
            return element();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @Override // java.util.Queue
    @vn1
    public boolean offer(@kzb E o) {
        return m().offer(o);
    }

    @tv1
    public E p() {
        try {
            return remove();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @Override // java.util.Queue
    @tv1
    public E peek() {
        return m().peek();
    }

    @Override // java.util.Queue
    @vn1
    @tv1
    public E poll() {
        return m().poll();
    }

    @Override // java.util.Queue
    @vn1
    @kzb
    public E remove() {
        return m().remove();
    }
}
