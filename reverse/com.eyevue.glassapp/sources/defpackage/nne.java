package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class nne<T> implements ld5<Set<T>> {
    public static final ld5<Set<Object>> c = ws7.create(Collections.emptySet());
    public final List<c0d<T>> a;
    public final List<c0d<Collection<T>>> b;

    public static final class b<T> {
        public static final /* synthetic */ boolean c = false;
        public final List<c0d<T>> a;
        public final List<c0d<Collection<T>>> b;

        public b<T> addCollectionProvider(c0d<? extends Collection<? extends T>> c0dVar) {
            this.b.add(c0dVar);
            return this;
        }

        public b<T> addProvider(c0d<? extends T> c0dVar) {
            this.a.add(c0dVar);
            return this;
        }

        public nne<T> build() {
            return new nne<>(this.a, this.b);
        }

        private b(int i, int i2) {
            this.a = be3.presizedList(i);
            this.b = be3.presizedList(i2);
        }
    }

    public static <T> b<T> builder(int i, int i2) {
        return new b<>(i, i2);
    }

    public static <T> ld5<Set<T>> empty() {
        return (ld5<Set<T>>) c;
    }

    private nne(List<c0d<T>> list, List<c0d<Collection<T>>> list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // defpackage.c0d
    public Set<T> get() {
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(this.b.size());
        int size2 = this.b.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collection = this.b.get(i).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetA = be3.a(size);
        int size3 = this.a.size();
        for (int i2 = 0; i2 < size3; i2++) {
            hashSetA.add(ypc.checkNotNull(this.a.get(i2).get()));
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            Iterator it = ((Collection) arrayList.get(i3)).iterator();
            while (it.hasNext()) {
                hashSetA.add(ypc.checkNotNull(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetA);
    }
}
