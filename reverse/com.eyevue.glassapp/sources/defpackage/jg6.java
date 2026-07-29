package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class jg6<E> extends hg6<E> implements ListIterator<E> {
    @Override // java.util.ListIterator
    public void add(@kzb E element) {
        p().add(element);
    }

    @Override // defpackage.hg6, defpackage.ch6
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract ListIterator<E> p();

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return p().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return p().nextIndex();
    }

    @Override // java.util.ListIterator
    @vn1
    @kzb
    public E previous() {
        return p().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return p().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(@kzb E element) {
        p().set(element);
    }
}
