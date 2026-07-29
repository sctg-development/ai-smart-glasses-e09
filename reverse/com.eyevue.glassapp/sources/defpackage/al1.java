package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class al1 implements ek1 {
    public static final int g = 256;
    public static final Map<String, al1> h = new HashMap();
    public final String e;
    public final gc9<String, a> f;

    public static final class a {
        public long a;
        public Object b;

        public a(long j, Object obj) {
            this.a = j;
            this.b = obj;
        }
    }

    private al1(String str, gc9<String, a> gc9Var) {
        this.e = str;
        this.f = gc9Var;
    }

    public static al1 getInstance() {
        return getInstance(256);
    }

    public void clear() {
        this.f.evictAll();
    }

    public <T> T get(@kya String str) {
        if (str != null) {
            return (T) get(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int getCacheCount() {
        return this.f.size();
    }

    public void put(@kya String str, Object obj) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        put(str, obj, -1);
    }

    public Object remove(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        a aVarRemove = this.f.remove(str);
        if (aVarRemove == null) {
            return null;
        }
        return aVarRemove.b;
    }

    public String toString() {
        return this.e + "@" + Integer.toHexString(hashCode());
    }

    public static al1 getInstance(int i) {
        return getInstance(String.valueOf(i), i);
    }

    public static al1 getInstance(String str, int i) {
        Map<String, al1> map = h;
        al1 al1Var = map.get(str);
        if (al1Var == null) {
            synchronized (al1.class) {
                try {
                    al1Var = map.get(str);
                    if (al1Var == null) {
                        al1Var = new al1(str, new gc9(i));
                        map.put(str, al1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return al1Var;
    }

    public <T> T get(@kya String str, T t) {
        if (str != null) {
            a aVar = this.f.get(str);
            if (aVar == null) {
                return t;
            }
            long j = aVar.a;
            if (j != -1 && j < System.currentTimeMillis()) {
                this.f.remove(str);
                return t;
            }
            return (T) aVar.b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (obj == null) {
            return;
        }
        this.f.put(str, new a(i < 0 ? -1L : System.currentTimeMillis() + ((long) (i * 1000)), obj));
    }
}
