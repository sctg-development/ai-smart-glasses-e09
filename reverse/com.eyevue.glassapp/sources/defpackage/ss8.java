package defpackage;

import androidx.lifecycle.b;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import androidx.lifecycle.d0;
import androidx.lifecycle.g;
import androidx.lifecycle.n;
import androidx.lifecycle.u;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class ss8 {
    public static final int b = 1;
    public static final int c = 2;

    @dza
    public static final ss8 a = new ss8();

    @dza
    public static final Map<Class<?>, Integer> d = new HashMap();

    @dza
    public static final Map<Class<?>, List<Constructor<? extends g>>> e = new HashMap();

    private ss8() {
    }

    private final g createGeneratedAdapter(Constructor<? extends g> constructor, Object obj) {
        try {
            g gVarNewInstance = constructor.newInstance(obj);
            t08.checkNotNullExpressionValue(gVarNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return gVarNewInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    private final Constructor<? extends g> generatedConstructor(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            t08.checkNotNullExpressionValue(name, "fullPackage");
            if (name.length() != 0) {
                t08.checkNotNullExpressionValue(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                t08.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            t08.checkNotNullExpressionValue(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String adapterName = getAdapterName(canonicalName);
            if (name.length() != 0) {
                adapterName = name + jo7.c + adapterName;
            }
            Class<?> cls2 = Class.forName(adapterName);
            t08.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException(e2);
        }
    }

    @lb8
    @dza
    public static final String getAdapterName(@dza String str) {
        t08.checkNotNullParameter(str, "className");
        return ulf.replace$default(str, ".", j43.m, false, 4, (Object) null) + "_LifecycleAdapter";
    }

    private final int getObserverConstructorType(Class<?> cls) {
        Map<Class<?>, Integer> map = d;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iResolveObserverCallbackType = resolveObserverCallbackType(cls);
        map.put(cls, Integer.valueOf(iResolveObserverCallbackType));
        return iResolveObserverCallbackType;
    }

    private final boolean isLifecycleParent(Class<?> cls) {
        return cls != null && is8.class.isAssignableFrom(cls);
    }

    @lb8
    @dza
    public static final n lifecycleEventObserver(@dza Object obj) {
        t08.checkNotNullParameter(obj, "object");
        boolean z = obj instanceof n;
        boolean z2 = obj instanceof uq3;
        if (z && z2) {
            return new d((uq3) obj, (n) obj);
        }
        if (z2) {
            return new d((uq3) obj, null);
        }
        if (z) {
            return (n) obj;
        }
        Class<?> cls = obj.getClass();
        ss8 ss8Var = a;
        if (ss8Var.getObserverConstructorType(cls) != 2) {
            return new u(obj);
        }
        List<Constructor<? extends g>> list = e.get(cls);
        t08.checkNotNull(list);
        List<Constructor<? extends g>> list2 = list;
        if (list2.size() == 1) {
            return new d0(ss8Var.createGeneratedAdapter(list2.get(0), obj));
        }
        int size = list2.size();
        g[] gVarArr = new g[size];
        for (int i = 0; i < size; i++) {
            gVarArr[i] = a.createGeneratedAdapter(list2.get(i), obj);
        }
        return new c(gVarArr);
    }

    private final int resolveObserverCallbackType(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends g> constructorGeneratedConstructor = generatedConstructor(cls);
        if (constructorGeneratedConstructor != null) {
            e.put(cls, s82.listOf(constructorGeneratedConstructor));
            return 2;
        }
        if (b.c.b(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (isLifecycleParent(superclass)) {
            t08.checkNotNullExpressionValue(superclass, "superclass");
            if (getObserverConstructorType(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends g>> list = e.get(superclass);
            t08.checkNotNull(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        t08.checkNotNullExpressionValue(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (isLifecycleParent(cls2)) {
                t08.checkNotNullExpressionValue(cls2, "intrface");
                if (getObserverConstructorType(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends g>> list2 = e.get(cls2);
                t08.checkNotNull(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        e.put(cls, arrayList);
        return 2;
    }
}
