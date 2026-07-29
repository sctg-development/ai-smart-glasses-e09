package defpackage;

import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@np4
public abstract class uf6<E> extends eh6<E> implements Deque<E> {
    @Override // java.util.Deque
    public void addFirst(@kzb E e) {
        m().addFirst(e);
    }

    @Override // java.util.Deque
    public void addLast(@kzb E e) {
        m().addLast(e);
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return m().descendingIterator();
    }

    @Override // java.util.Deque
    @kzb
    public E getFirst() {
        return m().getFirst();
    }

    @Override // java.util.Deque
    @kzb
    public E getLast() {
        return m().getLast();
    }

    @Override // java.util.Deque
    @vn1
    public boolean offerFirst(@kzb E e) {
        return m().offerFirst(e);
    }

    @Override // java.util.Deque
    @vn1
    public boolean offerLast(@kzb E e) {
        return m().offerLast(e);
    }

    @Override // java.util.Deque
    @tv1
    public E peekFirst() {
        return m().peekFirst();
    }

    @Override // java.util.Deque
    @tv1
    public E peekLast() {
        return m().peekLast();
    }

    @Override // java.util.Deque
    @vn1
    @tv1
    public E pollFirst() {
        return m().pollFirst();
    }

    @Override // java.util.Deque
    @vn1
    @tv1
    public E pollLast() {
        return m().pollLast();
    }

    @Override // java.util.Deque
    @vn1
    @kzb
    public E pop() {
        return m().pop();
    }

    @Override // java.util.Deque
    public void push(@kzb E e) {
        m().push(e);
    }

    @Override // defpackage.eh6
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract Deque<E> m();

    @Override // java.util.Deque
    @vn1
    @kzb
    public E removeFirst() {
        return m().removeFirst();
    }

    @Override // java.util.Deque
    @vn1
    public boolean removeFirstOccurrence(@tv1 Object o) {
        return m().removeFirstOccurrence(o);
    }

    @Override // java.util.Deque
    @vn1
    @kzb
    public E removeLast() {
        return m().removeLast();
    }

    @Override // java.util.Deque
    @vn1
    public boolean removeLastOccurrence(@tv1 Object o) {
        return m().removeLastOccurrence(o);
    }
}
