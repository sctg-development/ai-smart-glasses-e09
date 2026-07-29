package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/compose/ui/text/caches/LruCache\n+ 2 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n350#1:354\n350#1:363\n350#1:365\n350#1:367\n350#1:369\n350#1:371\n350#1:373\n26#2:355\n26#2:357\n26#2:358\n26#2:359\n26#2:360\n26#2:361\n26#2:362\n26#2:364\n26#2:366\n26#2:368\n26#2:370\n26#2:372\n26#2:374\n26#2:375\n26#2:376\n26#2:377\n1#3:356\n*S KotlinDebug\n*F\n+ 1 LruCache.kt\nandroidx/compose/ui/text/caches/LruCache\n*L\n40#1:354\n297#1:363\n303#1:365\n309#1:367\n314#1:369\n319#1:371\n324#1:373\n40#1:355\n71#1:357\n86#1:358\n104#1:359\n142#1:360\n176#1:361\n218#1:362\n297#1:364\n303#1:366\n309#1:368\n314#1:370\n319#1:372\n324#1:374\n331#1:375\n341#1:376\n350#1:377\n*E\n"})
public class ec9<K, V> {
    public static final int k = 8;

    @dza
    public final gtf a = atf.createSynchronizedObject();

    @dza
    public final HashMap<K, V> b;

    @dza
    public final LinkedHashSet<K> c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public ec9(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.e = i;
        this.b = new HashMap<>(0, 0.75f);
        this.c = new LinkedHashSet<>();
    }

    private final int safeSizeOf(K k2, V v) {
        int iC = c(k2, v);
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException(("Negative size: " + k2 + '=' + v).toString());
    }

    @k1b
    public V a(K k2) {
        return null;
    }

    public void b(boolean z, K k2, V v, @k1b V v2) {
    }

    public int c(K k2, V v) {
        return 1;
    }

    public final int createCount() {
        int i;
        synchronized (this.a) {
            i = this.g;
        }
        return i;
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i;
        synchronized (this.a) {
            i = this.h;
        }
        return i;
    }

    @k1b
    public final V get(K k2) {
        synchronized (this.a) {
            V v = this.b.get(k2);
            if (v != null) {
                this.c.remove(k2);
                this.c.add(k2);
                this.i++;
                return v;
            }
            this.j++;
            V vA = a(k2);
            if (vA == null) {
                return null;
            }
            synchronized (this.a) {
                try {
                    this.g++;
                    V vPut = this.b.put(k2, vA);
                    this.c.remove(k2);
                    this.c.add(k2);
                    if (vPut != null) {
                        this.b.put(k2, vPut);
                        v = vPut;
                    } else {
                        this.d = size() + safeSizeOf(k2, vA);
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (v != null) {
                b(false, k2, vA, v);
                return v;
            }
            trimToSize(this.e);
            return vA;
        }
    }

    public final int hitCount() {
        int i;
        synchronized (this.a) {
            i = this.i;
        }
        return i;
    }

    public final int maxSize() {
        int i;
        synchronized (this.a) {
            i = this.e;
        }
        return i;
    }

    public final int missCount() {
        int i;
        synchronized (this.a) {
            i = this.j;
        }
        return i;
    }

    @k1b
    public final V put(K k2, V v) {
        V vPut;
        if (k2 == null || v == null) {
            throw null;
        }
        synchronized (this.a) {
            try {
                this.f++;
                this.d = size() + safeSizeOf(k2, v);
                vPut = this.b.put(k2, v);
                if (vPut != null) {
                    this.d = size() - safeSizeOf(k2, vPut);
                }
                if (this.c.contains(k2)) {
                    this.c.remove(k2);
                }
                this.c.add(k2);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            b(false, k2, vPut, v);
        }
        trimToSize(this.e);
        return vPut;
    }

    public final int putCount() {
        int i;
        synchronized (this.a) {
            i = this.f;
        }
        return i;
    }

    @k1b
    public final V remove(K k2) {
        V vRemove;
        k2.getClass();
        synchronized (this.a) {
            try {
                vRemove = this.b.remove(k2);
                this.c.remove(k2);
                if (vRemove != null) {
                    this.d = size() - safeSizeOf(k2, vRemove);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vRemove != null) {
            b(false, k2, vRemove, null);
        }
        return vRemove;
    }

    public void resize(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this.a) {
            this.e = i;
            u1h u1hVar = u1h.a;
        }
        trimToSize(i);
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        int i;
        synchronized (this.a) {
            i = this.d;
        }
        return i;
    }

    @dza
    public final Map<K, V> snapshot() {
        LinkedHashMap linkedHashMap;
        synchronized (this.a) {
            linkedHashMap = new LinkedHashMap();
            for (K k2 : this.c) {
                V v = this.b.get(k2);
                t08.checkNotNull(v);
                linkedHashMap.put(k2, v);
            }
        }
        return linkedHashMap;
    }

    public final <R> R synchronizedValue$ui_text_release(@dza dm6<? extends R> dm6Var) {
        R rInvoke;
        synchronized (this.a) {
            try {
                rInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
        return rInvoke;
    }

    @dza
    public String toString() {
        String str;
        synchronized (this.a) {
            try {
                int i = this.i;
                int i2 = this.j + i;
                str = "LruCache[maxSize=" + this.e + ",hits=" + this.i + ",misses=" + this.j + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void trimToSize(int i) {
        Object objFirst;
        V v;
        while (true) {
            synchronized (this.a) {
                try {
                    if (size() >= 0 && (!this.b.isEmpty() || size() == 0)) {
                        if (this.b.isEmpty() != this.c.isEmpty()) {
                            break;
                        }
                        if (size() <= i || this.b.isEmpty()) {
                            objFirst = null;
                            v = null;
                        } else {
                            objFirst = d92.first(this.c);
                            v = this.b.get(objFirst);
                            if (v == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            kug.asMutableMap(this.b).remove(objFirst);
                            kug.asMutableCollection(this.c).remove(objFirst);
                            int size = size();
                            t08.checkNotNull(objFirst);
                            t08.checkNotNull(v);
                            this.d = size - safeSizeOf(objFirst, v);
                            this.h++;
                        }
                        u1h u1hVar = u1h.a;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objFirst == null && v == null) {
                return;
            }
            t08.checkNotNull(objFirst);
            t08.checkNotNull(v);
            b(true, objFirst, v, null);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }
}
