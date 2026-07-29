package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class cc9 implements v60 {
    public static final int h = 4194304;

    @mkh
    public static final int i = 8;
    public static final int j = 2;
    public final gz6<a, Object> b;
    public final b c;
    public final Map<Class<?>, NavigableMap<Integer, Integer>> d;
    public final Map<Class<?>, g50<?>> e;
    public final int f;
    public int g;

    public static final class a implements rmc {
        public final b a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.a = bVar;
        }

        public void a(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // defpackage.rmc
        public void offer() {
            this.a.offer(this);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    public static final class b extends op0<a> {
        @Override // defpackage.op0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a d(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.a(i, cls);
            return aVarB;
        }
    }

    @mkh
    public cc9() {
        this.b = new gz6<>();
        this.c = new b();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = 4194304;
    }

    private void decrementArrayOfSize(int i2, Class<?> cls) {
        NavigableMap<Integer, Integer> sizesForAdapter = getSizesForAdapter(cls);
        Integer num = sizesForAdapter.get(Integer.valueOf(i2));
        if (num != null) {
            if (num.intValue() == 1) {
                sizesForAdapter.remove(Integer.valueOf(i2));
                return;
            } else {
                sizesForAdapter.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
    }

    private void evict() {
        evictToSize(this.f);
    }

    private void evictToSize(int i2) {
        while (this.g > i2) {
            Object objRemoveLast = this.b.removeLast();
            zpc.checkNotNull(objRemoveLast);
            g50 adapterFromObject = getAdapterFromObject(objRemoveLast);
            this.g -= adapterFromObject.getArrayLength(objRemoveLast) * adapterFromObject.getElementSizeInBytes();
            decrementArrayOfSize(adapterFromObject.getArrayLength(objRemoveLast), objRemoveLast.getClass());
            if (Log.isLoggable(adapterFromObject.getTag(), 2)) {
                adapterFromObject.getTag();
                StringBuilder sb = new StringBuilder();
                sb.append("evicted: ");
                sb.append(adapterFromObject.getArrayLength(objRemoveLast));
            }
        }
    }

    private <T> g50<T> getAdapterFromObject(T t) {
        return getAdapterFromType(t.getClass());
    }

    private <T> g50<T> getAdapterFromType(Class<T> cls) {
        g50<T> zg1Var = (g50) this.e.get(cls);
        if (zg1Var == null) {
            if (cls.equals(int[].class)) {
                zg1Var = new gv7();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                zg1Var = new zg1();
            }
            this.e.put(cls, zg1Var);
        }
        return zg1Var;
    }

    @l1b
    private <T> T getArrayForKey(a aVar) {
        return (T) this.b.get(aVar);
    }

    private <T> T getForKey(a aVar, Class<T> cls) {
        g50<T> adapterFromType = getAdapterFromType(cls);
        T t = (T) getArrayForKey(aVar);
        if (t != null) {
            this.g -= adapterFromType.getArrayLength(t) * adapterFromType.getElementSizeInBytes();
            decrementArrayOfSize(adapterFromType.getArrayLength(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(adapterFromType.getTag(), 2)) {
            adapterFromType.getTag();
            StringBuilder sb = new StringBuilder();
            sb.append("Allocated ");
            sb.append(aVar.b);
            sb.append(" bytes");
        }
        return adapterFromType.newArray(aVar.b);
    }

    private NavigableMap<Integer, Integer> getSizesForAdapter(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.d.put(cls, treeMap);
        return treeMap;
    }

    private boolean isNoMoreThanHalfFull() {
        int i2 = this.g;
        return i2 == 0 || this.f / i2 >= 2;
    }

    private boolean isSmallEnoughForReuse(int i2) {
        return i2 <= this.f / 2;
    }

    private boolean mayFillRequest(int i2, Integer num) {
        return num != null && (isNoMoreThanHalfFull() || num.intValue() <= i2 * 8);
    }

    public int a() {
        int iIntValue = 0;
        for (Class<?> cls : this.d.keySet()) {
            for (Integer num : this.d.get(cls).keySet()) {
                iIntValue += num.intValue() * this.d.get(cls).get(num).intValue() * getAdapterFromType(cls).getElementSizeInBytes();
            }
        }
        return iIntValue;
    }

    @Override // defpackage.v60
    public synchronized void clearMemory() {
        evictToSize(0);
    }

    @Override // defpackage.v60
    public synchronized <T> T get(int i2, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = getSizesForAdapter(cls).ceilingKey(Integer.valueOf(i2));
        } catch (Throwable th) {
            throw th;
        }
        return (T) getForKey(mayFillRequest(i2, numCeilingKey) ? this.c.d(numCeilingKey.intValue(), cls) : this.c.d(i2, cls), cls);
    }

    @Override // defpackage.v60
    public synchronized <T> T getExact(int i2, Class<T> cls) {
        return (T) getForKey(this.c.d(i2, cls), cls);
    }

    @Override // defpackage.v60
    @Deprecated
    public <T> void put(T t, Class<T> cls) {
        put(t);
    }

    @Override // defpackage.v60
    public synchronized void trimMemory(int i2) {
        try {
            if (i2 >= 40) {
                clearMemory();
            } else if (i2 >= 20 || i2 == 15) {
                evictToSize(this.f / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.v60
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        g50<T> adapterFromType = getAdapterFromType(cls);
        int arrayLength = adapterFromType.getArrayLength(t);
        int elementSizeInBytes = adapterFromType.getElementSizeInBytes() * arrayLength;
        if (isSmallEnoughForReuse(elementSizeInBytes)) {
            a aVarD = this.c.d(arrayLength, cls);
            this.b.put(aVarD, t);
            NavigableMap<Integer, Integer> sizesForAdapter = getSizesForAdapter(cls);
            Integer num = sizesForAdapter.get(Integer.valueOf(aVarD.b));
            Integer numValueOf = Integer.valueOf(aVarD.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            sizesForAdapter.put(numValueOf, Integer.valueOf(iIntValue));
            this.g += elementSizeInBytes;
            evict();
        }
    }

    public cc9(int i2) {
        this.b = new gz6<>();
        this.c = new b();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = i2;
    }
}
