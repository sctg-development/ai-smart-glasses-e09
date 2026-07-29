package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class se7<V> {
    public final a<V>[] a;
    public final int b;

    public static final class a<V> {
        public final int a;
        public final Type b;
        public V c;
        public final a<V> d;

        public a(Type type, V v, int i, a<V> aVar) {
            this.b = type;
            this.c = v;
            this.d = aVar;
            this.a = i;
        }
    }

    public se7(int i) {
        this.b = i - 1;
        this.a = new a[i];
    }

    public final V get(Type type) {
        for (a<V> aVar = this.a[System.identityHashCode(type) & this.b]; aVar != null; aVar = aVar.d) {
            if (type == aVar.b) {
                return aVar.c;
            }
        }
        return null;
    }

    public boolean put(Type type, V v) {
        int iIdentityHashCode = System.identityHashCode(type);
        int i = this.b & iIdentityHashCode;
        for (a<V> aVar = this.a[i]; aVar != null; aVar = aVar.d) {
            if (type == aVar.b) {
                aVar.c = v;
                return true;
            }
        }
        this.a[i] = new a<>(type, v, iIdentityHashCode, this.a[i]);
        return false;
    }
}
