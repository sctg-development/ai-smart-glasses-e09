package defpackage;

import android.util.Log;
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.k;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class wg1 {
    public static final Object e = "nULl";
    public static final String f = "BusUtils";
    public final Map<String, List<c>> a;
    public final Map<String, Set<Object>> b;
    public final Map<String, List<String>> c;
    public final Map<String, Map<String, Object>> d;

    public class a implements Runnable {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ c c;
        public final /* synthetic */ boolean d;

        public a(Object obj, Object obj2, c cVar, boolean z) {
            this.a = obj;
            this.b = obj2;
            this.c = cVar;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            wg1.this.realInvokeMethod(this.a, this.b, this.c, this.d);
        }
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    public @interface b {
        int priority() default 0;

        boolean sticky() default false;

        String tag();

        e threadMode() default e.POSTING;
    }

    public static final class c {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public boolean f;
        public String g;
        public int h;
        public Method i;
        public List<String> j = new CopyOnWriteArrayList();

        public c(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = z;
            this.g = str6;
            this.h = i;
        }

        private String getDesc() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append("#");
            sb.append(this.c);
            if ("".equals(this.d)) {
                str = "()";
            } else {
                str = wja.c + this.d + f.z + this.e + wja.d;
            }
            sb.append(str);
            return sb.toString();
        }

        public String toString() {
            return "BusInfo { tag : " + this.a + ", desc: " + getDesc() + ", sticky: " + this.f + ", threadMode: " + this.g + ", method: " + this.i + ", priority: " + this.h + " }";
        }
    }

    public static class d {
        public static final wg1 a = new wg1(null);

        private d() {
        }
    }

    public enum e {
        MAIN,
        IO,
        CPU,
        CACHED,
        SINGLE,
        POSTING
    }

    public /* synthetic */ wg1(a aVar) {
        this();
    }

    public static void b(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        getInstance().registerBus(str, str2, str3, str4, str5, z, str6, i);
    }

    private void consumeSticky(Object obj, String str, Object obj2) {
        List<c> list = this.a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (c cVar : list) {
            if (cVar.j.contains(obj.getClass().getName()) && cVar.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> map = this.d.get(cVar.b);
                        if (map != null && map.containsKey(str)) {
                            invokeBus(obj, obj2, cVar, true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private void consumeStickyIfExist(Object obj) {
        Map<String, Object> map = this.d.get(obj.getClass().getName());
        if (map == null) {
            return;
        }
        synchronized (this.d) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    consumeSticky(obj, entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Class getClassName(String str) throws ClassNotFoundException {
        str.hashCode();
        switch (str) {
            case "double":
                return Double.TYPE;
            case "int":
                return Integer.TYPE;
            case "byte":
                return Byte.TYPE;
            case "char":
                return Character.TYPE;
            case "long":
                return Long.TYPE;
            case "boolean":
                return Boolean.TYPE;
            case "float":
                return Float.TYPE;
            case "short":
                return Short.TYPE;
            default:
                return Class.forName(str);
        }
    }

    private static wg1 getInstance() {
        return d.a;
    }

    private Method getMethodByBusInfo(c cVar) {
        try {
            return "".equals(cVar.d) ? Class.forName(cVar.b).getDeclaredMethod(cVar.c, null) : Class.forName(cVar.b).getDeclaredMethod(cVar.c, getClassName(cVar.d));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private void init() {
    }

    private void invokeBus(Object obj, c cVar, boolean z) {
        invokeBus(null, obj, cVar, z);
    }

    private void invokeBuses(Object obj, c cVar, Set<Object> set) {
        try {
            if (obj == e) {
                Iterator<Object> it = set.iterator();
                while (it.hasNext()) {
                    cVar.i.invoke(it.next(), null);
                }
                return;
            }
            Iterator<Object> it2 = set.iterator();
            while (it2.hasNext()) {
                cVar.i.invoke(it2.next(), obj);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    private void invokeMethod(Object obj, c cVar, boolean z) {
        invokeMethod(null, obj, cVar, z);
    }

    public static void post(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        post(str, e);
    }

    private void postInner(String str, Object obj) {
        postInner(str, obj, false);
    }

    public static void postSticky(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        postSticky(str, e);
    }

    private void postStickyInner(String str, Object obj) {
        List<c> list = this.a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (c cVar : list) {
            if (cVar.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> concurrentHashMap = this.d.get(cVar.b);
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap<>();
                            this.d.put(cVar.b, concurrentHashMap);
                        }
                        concurrentHashMap.put(str, obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                invokeBus(obj, cVar, true);
            } else {
                invokeBus(obj, cVar, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realInvokeMethod(Object obj, Object obj2, c cVar, boolean z) {
        Set<Object> hashSet = new HashSet<>();
        if (obj == null) {
            Iterator<String> it = cVar.j.iterator();
            while (it.hasNext()) {
                Set<Object> set = this.b.get(it.next());
                if (set != null && !set.isEmpty()) {
                    hashSet.addAll(set);
                }
            }
            if (hashSet.size() == 0) {
                if (z) {
                    return;
                }
                Log.e(f, "The " + cVar + " was not registered before.");
                return;
            }
        } else {
            hashSet.add(obj);
        }
        invokeBuses(obj2, cVar, hashSet);
    }

    private void recordTags(Class<?> cls, String str) {
        if (this.c.get(str) == null) {
            synchronized (this.c) {
                if (this.c.get(str) == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Map.Entry<String, List<c>> entry : this.a.entrySet()) {
                        for (c cVar : entry.getValue()) {
                            try {
                                if (Class.forName(cVar.b).isAssignableFrom(cls)) {
                                    copyOnWriteArrayList.add(entry.getKey());
                                    cVar.j.add(str);
                                }
                            } catch (ClassNotFoundException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    this.c.put(str, copyOnWriteArrayList);
                }
            }
        }
    }

    public static void register(@l1b Object obj) {
        getInstance().registerInner(obj);
    }

    private void registerBus(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        registerBus(str, str2, str3, str4, str5, z, str6, 0);
    }

    private void registerInner(@l1b Object obj) {
        boolean z;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        String name = cls.getName();
        synchronized (this.b) {
            try {
                Set<Object> copyOnWriteArraySet = this.b.get(name);
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                    this.b.put(name, copyOnWriteArraySet);
                    z = true;
                } else {
                    z = false;
                }
                if (!copyOnWriteArraySet.contains(obj)) {
                    copyOnWriteArraySet.add(obj);
                    if (z) {
                        recordTags(cls, name);
                    }
                    consumeStickyIfExist(obj);
                    return;
                }
                Log.w(f, "The bus of <" + obj + "> already registered.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void removeSticky(String str) {
        getInstance().removeStickyInner(str);
    }

    private void removeStickyInner(String str) {
        List<c> list = this.a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (c cVar : list) {
            if (cVar.f) {
                synchronized (this.d) {
                    try {
                        Map<String, Object> map = this.d.get(cVar.b);
                        if (map != null && map.containsKey(str)) {
                            map.remove(str);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static String toString_() {
        return getInstance().toString();
    }

    public static void unregister(@l1b Object obj) {
        getInstance().unregisterInner(obj);
    }

    private void unregisterInner(Object obj) {
        if (obj == null) {
            return;
        }
        String name = obj.getClass().getName();
        synchronized (this.b) {
            try {
                Set<Object> set = this.b.get(name);
                if (set != null && set.contains(obj)) {
                    set.remove(obj);
                    return;
                }
                Log.e(f, "The bus of <" + obj + "> was not registered before.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "BusUtils: " + this.a;
    }

    private wg1() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        init();
    }

    private void invokeBus(Object obj, Object obj2, c cVar, boolean z) {
        if (cVar.i == null) {
            Method methodByBusInfo = getMethodByBusInfo(cVar);
            if (methodByBusInfo == null) {
                return;
            } else {
                cVar.i = methodByBusInfo;
            }
        }
        invokeMethod(obj, obj2, cVar, z);
    }

    private void invokeMethod(Object obj, Object obj2, c cVar, boolean z) {
        a aVar = new a(obj, obj2, cVar, z);
        String str = cVar.g;
        str.hashCode();
        switch (str) {
            case "SINGLE":
                k.getSinglePool().execute(aVar);
                break;
            case "IO":
                k.getIoPool().execute(aVar);
                break;
            case "CPU":
                k.getCpuPool().execute(aVar);
                break;
            case "MAIN":
                k.runOnUiThread(aVar);
                break;
            case "CACHED":
                k.getCachedPool().execute(aVar);
                break;
            default:
                aVar.run();
                break;
        }
    }

    private void postInner(String str, Object obj, boolean z) {
        List<c> list = this.a.get(str);
        if (list != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                invokeBus(obj, it.next(), z);
            }
            return;
        }
        Log.e(f, "The bus of tag <" + str + "> is not exists.");
        if (this.a.isEmpty()) {
            Log.e(f, "Please check whether the bus plugin is applied.");
        }
    }

    private void registerBus(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        List<c> copyOnWriteArrayList = this.a.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.a.put(str, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(new c(str, str2, str3, str4, str5, z, str6, i));
    }

    public static void post(@kya String str, @kya Object obj) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (obj != null) {
            getInstance().postInner(str, obj);
            return;
        }
        throw new NullPointerException("Argument 'arg' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void postSticky(@kya String str, Object obj) {
        if (str != null) {
            getInstance().postStickyInner(str, obj);
            return;
        }
        throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
