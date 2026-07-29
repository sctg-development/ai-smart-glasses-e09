package defpackage;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.8")
public final class tv4<T extends Enum<T>> extends l2<T> implements qv4<T>, Serializable {

    @dza
    public final T[] a;

    public tv4(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entries");
        this.a = tArr;
    }

    private final Object writeReplace() {
        return new uv4(this.a);
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((Enum) obj);
        }
        return false;
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.a.length;
    }

    @Override // defpackage.l2, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }

    @Override // defpackage.l2, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((Enum) obj);
        }
        return -1;
    }

    public boolean contains(@dza T t) {
        t08.checkNotNullParameter(t, "element");
        return ((Enum) a80.getOrNull(this.a, t.ordinal())) == t;
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public T get(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, this.a.length);
        return this.a[i];
    }

    public int indexOf(@dza T t) {
        t08.checkNotNullParameter(t, "element");
        int iOrdinal = t.ordinal();
        if (((Enum) a80.getOrNull(this.a, iOrdinal)) == t) {
            return iOrdinal;
        }
        return -1;
    }

    public int lastIndexOf(@dza T t) {
        t08.checkNotNullParameter(t, "element");
        return indexOf((Object) t);
    }
}
