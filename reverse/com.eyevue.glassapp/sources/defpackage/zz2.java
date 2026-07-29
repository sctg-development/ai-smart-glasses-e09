package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zz2<E> implements Iterable<E> {
    public final Object a = new Object();

    @k07("lock")
    public final Map<E, Integer> b = new HashMap();

    @k07("lock")
    public Set<E> c = Collections.emptySet();

    @k07("lock")
    public List<E> d = Collections.emptyList();

    public void add(E e) {
        synchronized (this.a) {
            try {
                ArrayList arrayList = new ArrayList(this.d);
                arrayList.add(e);
                this.d = Collections.unmodifiableList(arrayList);
                Integer num = this.b.get(e);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.c);
                    hashSet.add(e);
                    this.c = Collections.unmodifiableSet(hashSet);
                }
                this.b.put(e, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int count(E e) {
        int iIntValue;
        synchronized (this.a) {
            try {
                iIntValue = this.b.containsKey(e) ? this.b.get(e).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.a) {
            set = this.c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.a) {
            it = this.d.iterator();
        }
        return it;
    }

    public void remove(E e) {
        synchronized (this.a) {
            try {
                Integer num = this.b.get(e);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.d);
                arrayList.remove(e);
                this.d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.b.remove(e);
                    HashSet hashSet = new HashSet(this.c);
                    hashSet.remove(e);
                    this.c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.b.put(e, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
