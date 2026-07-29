package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@i48
@np4
public final class wv4<E extends Enum<E>> extends g3<E> implements Serializable {

    @g17
    private static final long serialVersionUID = 0;
    public transient Class<E> c;
    public transient E[] d;
    public transient int[] e;
    public transient int f;
    public transient long m;

    public class a extends wv4<E>.c<E> {
        public a() {
            super();
        }

        @Override // wv4.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(int i) {
            return (E) wv4.this.d[i];
        }
    }

    public class b extends wv4<E>.c<nna.a<E>> {

        public class a extends ona.f<E> {
            public final /* synthetic */ int a;
            public final /* synthetic */ b b;

            public a(final b this$1, final int val$index) {
                this.a = val$index;
                this.b = this$1;
            }

            @Override // nna.a
            public int getCount() {
                return wv4.this.e[this.a];
            }

            @Override // nna.a
            public E getElement() {
                return (E) wv4.this.d[this.a];
            }
        }

        public b() {
            super();
        }

        @Override // wv4.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public nna.a<E> a(final int index) {
            return new a(this, index);
        }
    }

    public abstract class c<T> implements Iterator<T> {
        public int a = 0;
        public int b = -1;

        public c() {
        }

        public abstract T a(int index);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < wv4.this.d.length) {
                int[] iArr = wv4.this.e;
                int i = this.a;
                if (iArr[i] > 0) {
                    return true;
                }
                this.a = i + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.a);
            int i = this.a;
            this.b = i;
            this.a = i + 1;
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            a82.e(this.b >= 0);
            if (wv4.this.e[this.b] > 0) {
                wv4.g(wv4.this);
                wv4 wv4Var = wv4.this;
                wv4.h(wv4Var, wv4Var.e[this.b]);
                wv4.this.e[this.b] = 0;
            }
            this.b = -1;
        }
    }

    private wv4(Class<E> type) {
        this.c = type;
        bqc.checkArgument(type.isEnum());
        E[] enumConstants = type.getEnumConstants();
        this.d = enumConstants;
        this.e = new int[enumConstants.length];
    }

    private void checkIsE(Object element) {
        bqc.checkNotNull(element);
        if (isActuallyE(element)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.c + " but got " + element);
    }

    public static <E extends Enum<E>> wv4<E> create(Class<E> type) {
        return new wv4<>(type);
    }

    public static /* synthetic */ int g(wv4 wv4Var) {
        int i = wv4Var.f;
        wv4Var.f = i - 1;
        return i;
    }

    public static /* synthetic */ long h(wv4 wv4Var, long j) {
        long j2 = wv4Var.m - j;
        wv4Var.m = j2;
        return j2;
    }

    private boolean isActuallyE(@tv1 Object o) {
        if (!(o instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) o;
        int iOrdinal = r5.ordinal();
        E[] eArr = this.d;
        return iOrdinal < eArr.length && eArr[iOrdinal] == r5;
    }

    @g17
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        Class<E> cls = (Class) object;
        this.c = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.d = enumConstants;
        this.e = new int[enumConstants.length];
        die.f(this, stream);
    }

    @g17
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.c);
        die.k(this, stream);
    }

    @Override // defpackage.g3
    public int b() {
        return this.f;
    }

    @Override // defpackage.g3
    public Iterator<E> c() {
        return new a();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.e, 0);
        this.m = 0L;
        this.f = 0;
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public /* bridge */ /* synthetic */ boolean contains(@tv1 Object element) {
        return super.contains(element);
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        if (element == null || !isActuallyE(element)) {
            return 0;
        }
        return this.e[((Enum) element).ordinal()];
    }

    @Override // defpackage.g3
    public Iterator<nna.a<E>> d() {
        return new b();
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
    public Iterator<E> iterator() {
        return ona.f(this);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int remove(@tv1 Object element, int occurrences) {
        if (element == null || !isActuallyE(element)) {
            return 0;
        }
        Enum r1 = (Enum) element;
        a82.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int iOrdinal = r1.ordinal();
        int[] iArr = this.e;
        int i = iArr[iOrdinal];
        if (i == 0) {
            return 0;
        }
        if (i <= occurrences) {
            iArr[iOrdinal] = 0;
            this.f--;
            this.m -= (long) i;
        } else {
            iArr[iOrdinal] = i - occurrences;
            this.m -= (long) occurrences;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        return y08.saturatedCast(this.m);
    }

    public static <E extends Enum<E>> wv4<E> create(Iterable<E> elements) {
        Iterator<E> it = elements.iterator();
        bqc.checkArgument(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        wv4<E> wv4Var = new wv4<>(it.next().getDeclaringClass());
        e48.addAll(wv4Var, elements);
        return wv4Var;
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int add(E element, int occurrences) {
        checkIsE(element);
        a82.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int iOrdinal = element.ordinal();
        int i = this.e[iOrdinal];
        long j = occurrences;
        long j2 = ((long) i) + j;
        bqc.checkArgument(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.e[iOrdinal] = (int) j2;
        if (i == 0) {
            this.f++;
        }
        this.m += j;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.g3, defpackage.nna
    @vn1
    public /* bridge */ /* synthetic */ boolean setCount(@kzb Object element, int oldCount, int newCount) {
        return super.setCount(element, oldCount, newCount);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int setCount(E element, int count) {
        checkIsE(element);
        a82.b(count, "count");
        int iOrdinal = element.ordinal();
        int[] iArr = this.e;
        int i = iArr[iOrdinal];
        iArr[iOrdinal] = count;
        this.m += (long) (count - i);
        if (i == 0 && count > 0) {
            this.f++;
        } else if (i > 0 && count == 0) {
            this.f--;
        }
        return i;
    }

    public static <E extends Enum<E>> wv4<E> create(Iterable<E> elements, Class<E> type) {
        wv4<E> wv4VarCreate = create(type);
        e48.addAll(wv4VarCreate, elements);
        return wv4VarCreate;
    }
}
