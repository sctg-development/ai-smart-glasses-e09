package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class mk7<E extends Enum<E>> extends ml7<E> {

    @jm8
    public transient int C;
    public final transient EnumSet<E> m;

    @i48
    public static class b<E extends Enum<E>> implements Serializable {
        private static final long serialVersionUID = 0;
        public final EnumSet<E> a;

        public b(EnumSet<E> delegate) {
            this.a = delegate;
        }

        public Object readResolve() {
            return new mk7(this.a.clone());
        }
    }

    public static <E extends Enum<E>> ml7<E> j(EnumSet<E> set) {
        int size = set.size();
        if (size != 0) {
            return size != 1 ? new mk7(set) : ml7.of((Enum) e48.getOnlyElement(set));
        }
        return ml7.of();
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return this.m.contains(object);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof mk7) {
            collection = ((mk7) collection).m;
        }
        return this.m.containsAll(collection);
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof mk7) {
            object = ((mk7) object).m;
        }
        return this.m.equals(object);
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public int hashCode() {
        int i = this.C;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.m.hashCode();
        this.C = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.ml7
    public boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.m.isEmpty();
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.m.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.m.toString();
    }

    @Override // defpackage.ml7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return new b(this.m);
    }

    private mk7(EnumSet<E> delegate) {
        this.m = delegate;
    }

    @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return f48.unmodifiableIterator(this.m.iterator());
    }
}
