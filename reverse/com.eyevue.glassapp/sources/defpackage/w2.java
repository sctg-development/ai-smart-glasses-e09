package defpackage;

import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 8)
public abstract class w2<E extends Map.Entry<? extends K, ? extends V>, K, V> extends k3<E> {
    public static final int a = 0;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean containsEntry(@dza Map.Entry<? extends K, ? extends V> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return remove((Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean removeEntry(@dza Map.Entry<? extends K, ? extends V> entry);

    public final boolean contains(@dza E e) {
        if ((e != null ? e : null) == null) {
            return false;
        }
        return containsEntry(e);
    }

    public final boolean remove(@dza E e) {
        if ((e != null ? e : null) == null) {
            return false;
        }
        return removeEntry(e);
    }
}
