package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.1")
public abstract class r4<E> extends s0<E> implements Set<E>, cc8 {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean setEquals$kotlin_stdlib(@dza Set<?> set, @dza Set<?> set2) {
            t08.checkNotNullParameter(set, "c");
            t08.checkNotNullParameter(set2, "other");
            if (set.size() != set2.size()) {
                return false;
            }
            return set.containsAll(set2);
        }

        public final int unorderedHashCode$kotlin_stdlib(@dza Collection<?> collection) {
            t08.checkNotNullParameter(collection, "c");
            Iterator<?> it = collection.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode += next != null ? next.hashCode() : 0;
            }
            return iHashCode;
        }

        private a() {
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@k1b Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            return a.setEquals$kotlin_stdlib(this, (Set) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return a.unorderedHashCode$kotlin_stdlib(this);
    }

    @Override // defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
