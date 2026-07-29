package defpackage;

import androidx.lifecycle.x;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e70 {
    public static final int a = 4;

    public static final <E> void addAllInternal(@dza c70<E> c70Var, @dza c70<? extends E> c70Var2) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(c70Var2, "array");
        int i = c70Var2.get_size$collection();
        c70Var.ensureCapacity(c70Var.get_size$collection() + i);
        if (c70Var.get_size$collection() != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                c70Var.add(c70Var2.valueAt(i2));
            }
            return;
        }
        if (i > 0) {
            q70.copyInto$default(c70Var2.getHashes$collection(), c70Var.getHashes$collection(), 0, 0, i, 6, (Object) null);
            q70.copyInto$default(c70Var2.getArray$collection(), c70Var.getArray$collection(), 0, 0, i, 6, (Object) null);
            if (c70Var.get_size$collection() != 0) {
                throw new ConcurrentModificationException();
            }
            c70Var.set_size$collection(i);
        }
    }

    public static final <E> boolean addInternal(@dza c70<E> c70Var, E e) {
        int i;
        int iIndexOf;
        t08.checkNotNullParameter(c70Var, "<this>");
        int i2 = c70Var.get_size$collection();
        if (e == null) {
            iIndexOf = indexOfNull(c70Var);
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iIndexOf = indexOf(c70Var, e, iHashCode);
        }
        if (iIndexOf >= 0) {
            return false;
        }
        int i3 = ~iIndexOf;
        if (i2 >= c70Var.getHashes$collection().length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            int[] hashes$collection = c70Var.getHashes$collection();
            Object[] array$collection = c70Var.getArray$collection();
            allocArrays(c70Var, i4);
            if (i2 != c70Var.get_size$collection()) {
                throw new ConcurrentModificationException();
            }
            if (!(c70Var.getHashes$collection().length == 0)) {
                q70.copyInto$default(hashes$collection, c70Var.getHashes$collection(), 0, 0, hashes$collection.length, 6, (Object) null);
                q70.copyInto$default(array$collection, c70Var.getArray$collection(), 0, 0, array$collection.length, 6, (Object) null);
            }
        }
        if (i3 < i2) {
            int i5 = i3 + 1;
            q70.copyInto(c70Var.getHashes$collection(), c70Var.getHashes$collection(), i5, i3, i2);
            q70.copyInto(c70Var.getArray$collection(), c70Var.getArray$collection(), i5, i3, i2);
        }
        if (i2 != c70Var.get_size$collection() || i3 >= c70Var.getHashes$collection().length) {
            throw new ConcurrentModificationException();
        }
        c70Var.getHashes$collection()[i3] = i;
        c70Var.getArray$collection()[i3] = e;
        c70Var.set_size$collection(c70Var.get_size$collection() + 1);
        return true;
    }

    public static final <E> void allocArrays(@dza c70<E> c70Var, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        c70Var.setHashes$collection(new int[i]);
        c70Var.setArray$collection(new Object[i]);
    }

    @dza
    public static final <T> c70<T> arraySetOf() {
        return new c70<>(0, 1, null);
    }

    public static final <E> int binarySearchInternal(@dza c70<E> c70Var, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        try {
            return bv2.binarySearch(c70Var.getHashes$collection(), c70Var.get_size$collection(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> void clearInternal(@dza c70<E> c70Var) {
        t08.checkNotNullParameter(c70Var, "<this>");
        if (c70Var.get_size$collection() != 0) {
            c70Var.setHashes$collection(bv2.a);
            c70Var.setArray$collection(bv2.c);
            c70Var.set_size$collection(0);
        }
        if (c70Var.get_size$collection() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean containsAllInternal(@dza c70<E> c70Var, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            if (!c70Var.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final <E> boolean containsInternal(@dza c70<E> c70Var, E e) {
        t08.checkNotNullParameter(c70Var, "<this>");
        return c70Var.indexOf(e) >= 0;
    }

    public static final <E> void ensureCapacityInternal(@dza c70<E> c70Var, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        int i2 = c70Var.get_size$collection();
        if (c70Var.getHashes$collection().length < i) {
            int[] hashes$collection = c70Var.getHashes$collection();
            Object[] array$collection = c70Var.getArray$collection();
            allocArrays(c70Var, i);
            if (c70Var.get_size$collection() > 0) {
                q70.copyInto$default(hashes$collection, c70Var.getHashes$collection(), 0, 0, c70Var.get_size$collection(), 6, (Object) null);
                q70.copyInto$default(array$collection, c70Var.getArray$collection(), 0, 0, c70Var.get_size$collection(), 6, (Object) null);
            }
        }
        if (c70Var.get_size$collection() != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean equalsInternal(@dza c70<E> c70Var, @k1b Object obj) {
        t08.checkNotNullParameter(c70Var, "<this>");
        if (c70Var == obj) {
            return true;
        }
        if (!(obj instanceof Set) || c70Var.size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = c70Var.get_size$collection();
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(c70Var.valueAt(i2))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final <E> int hashCodeInternal(@dza c70<E> c70Var) {
        t08.checkNotNullParameter(c70Var, "<this>");
        int[] hashes$collection = c70Var.getHashes$collection();
        int i = c70Var.get_size$collection();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += hashes$collection[i3];
        }
        return i2;
    }

    public static final <E> int indexOf(@dza c70<E> c70Var, @k1b Object obj, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        int i2 = c70Var.get_size$collection();
        if (i2 == 0) {
            return -1;
        }
        int iBinarySearchInternal = binarySearchInternal(c70Var, i);
        if (iBinarySearchInternal < 0 || t08.areEqual(obj, c70Var.getArray$collection()[iBinarySearchInternal])) {
            return iBinarySearchInternal;
        }
        int i3 = iBinarySearchInternal + 1;
        while (i3 < i2 && c70Var.getHashes$collection()[i3] == i) {
            if (t08.areEqual(obj, c70Var.getArray$collection()[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iBinarySearchInternal - 1; i4 >= 0 && c70Var.getHashes$collection()[i4] == i; i4--) {
            if (t08.areEqual(obj, c70Var.getArray$collection()[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    public static final <E> int indexOfInternal(@dza c70<E> c70Var, @k1b Object obj) {
        t08.checkNotNullParameter(c70Var, "<this>");
        return obj == null ? indexOfNull(c70Var) : indexOf(c70Var, obj, obj.hashCode());
    }

    public static final <E> int indexOfNull(@dza c70<E> c70Var) {
        t08.checkNotNullParameter(c70Var, "<this>");
        return indexOf(c70Var, null, 0);
    }

    public static final <E> boolean isEmptyInternal(@dza c70<E> c70Var) {
        t08.checkNotNullParameter(c70Var, "<this>");
        return c70Var.get_size$collection() <= 0;
    }

    public static final <E> boolean removeAllInternal(@dza c70<E> c70Var, @dza c70<? extends E> c70Var2) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(c70Var2, "array");
        int i = c70Var2.get_size$collection();
        int i2 = c70Var.get_size$collection();
        for (int i3 = 0; i3 < i; i3++) {
            c70Var.remove(c70Var2.valueAt(i3));
        }
        return i2 != c70Var.get_size$collection();
    }

    public static final <E> E removeAtInternal(@dza c70<E> c70Var, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        int i2 = c70Var.get_size$collection();
        E e = (E) c70Var.getArray$collection()[i];
        if (i2 <= 1) {
            c70Var.clear();
        } else {
            int i3 = i2 - 1;
            if (c70Var.getHashes$collection().length <= 8 || c70Var.get_size$collection() >= c70Var.getHashes$collection().length / 3) {
                if (i < i3) {
                    int i4 = i + 1;
                    q70.copyInto(c70Var.getHashes$collection(), c70Var.getHashes$collection(), i, i4, i2);
                    q70.copyInto(c70Var.getArray$collection(), c70Var.getArray$collection(), i, i4, i2);
                }
                c70Var.getArray$collection()[i3] = null;
            } else {
                int i5 = c70Var.get_size$collection() > 8 ? c70Var.get_size$collection() + (c70Var.get_size$collection() >> 1) : 8;
                int[] hashes$collection = c70Var.getHashes$collection();
                Object[] array$collection = c70Var.getArray$collection();
                allocArrays(c70Var, i5);
                if (i > 0) {
                    q70.copyInto$default(hashes$collection, c70Var.getHashes$collection(), 0, 0, i, 6, (Object) null);
                    q70.copyInto$default(array$collection, c70Var.getArray$collection(), 0, 0, i, 6, (Object) null);
                }
                if (i < i3) {
                    int i6 = i + 1;
                    q70.copyInto(hashes$collection, c70Var.getHashes$collection(), i, i6, i2);
                    q70.copyInto(array$collection, c70Var.getArray$collection(), i, i6, i2);
                }
            }
            if (i2 != c70Var.get_size$collection()) {
                throw new ConcurrentModificationException();
            }
            c70Var.set_size$collection(i3);
        }
        return e;
    }

    public static final <E> boolean removeInternal(@dza c70<E> c70Var, E e) {
        t08.checkNotNullParameter(c70Var, "<this>");
        int iIndexOf = c70Var.indexOf(e);
        if (iIndexOf < 0) {
            return false;
        }
        c70Var.removeAt(iIndexOf);
        return true;
    }

    public static final <E> boolean retainAllInternal(@dza c70<E> c70Var, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        boolean z = false;
        for (int i = c70Var.get_size$collection() - 1; -1 < i; i--) {
            if (!d92.contains(collection, c70Var.getArray$collection()[i])) {
                c70Var.removeAt(i);
                z = true;
            }
        }
        return z;
    }

    @dza
    public static final <E> String toStringInternal(@dza c70<E> c70Var) {
        t08.checkNotNullParameter(c70Var, "<this>");
        if (c70Var.isEmpty()) {
            return eca.c;
        }
        StringBuilder sb = new StringBuilder(c70Var.get_size$collection() * 14);
        sb.append('{');
        int i = c70Var.get_size$collection();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            E eValueAt = c70Var.valueAt(i2);
            if (eValueAt != c70Var) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> E valueAtInternal(@dza c70<E> c70Var, int i) {
        t08.checkNotNullParameter(c70Var, "<this>");
        return (E) c70Var.getArray$collection()[i];
    }

    @dza
    public static final <T> c70<T> arraySetOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, x.g);
        c70<T> c70Var = new c70<>(tArr.length);
        for (T t : tArr) {
            c70Var.add(t);
        }
        return c70Var;
    }

    public static final <E> boolean removeAllInternal(@dza c70<E> c70Var, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        Iterator<? extends E> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= c70Var.remove(it.next());
        }
        return zRemove;
    }

    public static final <E> boolean addAllInternal(@dza c70<E> c70Var, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(c70Var, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        c70Var.ensureCapacity(c70Var.get_size$collection() + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= c70Var.add(it.next());
        }
        return zAdd;
    }
}
