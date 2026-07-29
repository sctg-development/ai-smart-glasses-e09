package androidx.compose.ui.layout;

import defpackage.cc8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.n82;
import defpackage.oo3;
import defpackage.y82;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public interface z {

    @ddf(parameters = 0)
    public static final class a implements Collection<Object>, cc8 {
        public static final int b = 8;

        @dza
        public final Set<Object> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // java.util.Collection
        /* JADX INFO: renamed from: add$ui_release, reason: merged with bridge method [inline-methods] */
        public final boolean add(@k1b Object obj) {
            return this.a.add(obj);
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final void clear() {
            this.a.clear();
        }

        @Override // java.util.Collection
        public boolean contains(@k1b Object obj) {
            return this.a.contains(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(@dza Collection<? extends Object> collection) {
            return this.a.containsAll(collection);
        }

        public int getSize() {
            return this.a.size();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @dza
        public Iterator<Object> iterator() {
            return this.a.iterator();
        }

        @Override // java.util.Collection
        public final boolean remove(@k1b Object obj) {
            return this.a.remove(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(@dza Collection<? extends Object> collection) {
            return this.a.remove(collection);
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super Object> predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(@dza Collection<? extends Object> collection) {
            return this.a.retainAll(collection);
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return n82.toArray(this);
        }

        public a(@dza Set<Object> set) {
            this.a = set;
        }

        public final boolean removeAll(@dza gm6<Object, Boolean> gm6Var) {
            return y82.removeAll(this.a, gm6Var);
        }

        public final boolean retainAll(@dza gm6<Object, Boolean> gm6Var) {
            return y82.retainAll(this.a, gm6Var);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) n82.toArray(this, tArr);
        }

        public /* synthetic */ a(Set set, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? new LinkedHashSet() : set);
        }
    }

    boolean areCompatible(@k1b Object obj, @k1b Object obj2);

    void getSlotsToRetain(@dza a aVar);
}
