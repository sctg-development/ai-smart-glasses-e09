package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class k3h extends AbstractList<String> implements lq8, RandomAccess {
    public final lq8 a;

    public class a implements ListIterator<String> {
        public ListIterator<String> a;
        public final /* synthetic */ int b;

        public a(final int val$index) {
            this.b = val$index;
            this.a = k3h.this.a.listIterator(val$index);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(String o) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public String next() {
            return this.a.next();
        }

        @Override // java.util.ListIterator
        public String previous() {
            return this.a.previous();
        }

        @Override // java.util.ListIterator
        public void set(String o) {
            throw new UnsupportedOperationException();
        }
    }

    public class b implements Iterator<String> {
        public Iterator<String> a;

        public b() {
            this.a = k3h.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public String next() {
            return this.a.next();
        }
    }

    public k3h(lq8 list) {
        this.a = list;
    }

    @Override // defpackage.lq8
    public void add(vi1 element) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lq8
    public boolean addAllByteArray(Collection<byte[]> element) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lq8
    public boolean addAllByteString(Collection<? extends vi1> element) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lq8
    public List<byte[]> asByteArrayList() {
        return Collections.unmodifiableList(this.a.asByteArrayList());
    }

    @Override // defpackage.qzc
    public List<vi1> asByteStringList() {
        return Collections.unmodifiableList(this.a.asByteStringList());
    }

    @Override // defpackage.lq8
    public byte[] getByteArray(int index) {
        return this.a.getByteArray(index);
    }

    @Override // defpackage.lq8
    public vi1 getByteString(int index) {
        return this.a.getByteString(index);
    }

    @Override // defpackage.lq8
    public Object getRaw(int index) {
        return this.a.getRaw(index);
    }

    @Override // defpackage.lq8
    public List<?> getUnderlyingElements() {
        return this.a.getUnderlyingElements();
    }

    @Override // defpackage.lq8
    public lq8 getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(final int index) {
        return new a(index);
    }

    @Override // defpackage.lq8
    public void mergeFrom(lq8 other) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lq8
    public void set(int index, vi1 element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.a.size();
    }

    @Override // defpackage.lq8
    public void add(byte[] element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int index) {
        return this.a.get(index);
    }

    @Override // defpackage.lq8
    public void set(int index, byte[] element) {
        throw new UnsupportedOperationException();
    }
}
