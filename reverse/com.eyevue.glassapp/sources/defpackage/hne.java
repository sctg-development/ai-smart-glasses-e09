package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class hne<T> {
    public static final String b = "Set contributions cannot be null";
    public final List<T> a;

    private hne(int i) {
        this.a = new ArrayList(i);
    }

    public static <T> hne<T> newSetBuilder(int i) {
        return new hne<>(i);
    }

    public hne<T> add(T t) {
        this.a.add((T) ypc.checkNotNull(t, b));
        return this;
    }

    public hne<T> addAll(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            ypc.checkNotNull(it.next(), b);
        }
        this.a.addAll(collection);
        return this;
    }

    public Set<T> build() {
        if (this.a.isEmpty()) {
            return Collections.emptySet();
        }
        return this.a.size() == 1 ? Collections.singleton(this.a.get(0)) : Collections.unmodifiableSet(new HashSet(this.a));
    }
}
