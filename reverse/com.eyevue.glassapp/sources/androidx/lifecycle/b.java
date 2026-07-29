package androidx.lifecycle;

import defpackage.js8;
import defpackage.l1b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class b {
    public static b c = new b();
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public final Map<Class<?>, a> a = new HashMap();
    public final Map<Class<?>, Boolean> b = new HashMap();

    @Deprecated
    public static class a {
        public final Map<j.a, List<C0129b>> a = new HashMap();
        public final Map<C0129b, j.a> b;

        public a(Map<C0129b, j.a> map) {
            this.b = map;
            for (Map.Entry<C0129b, j.a> entry : map.entrySet()) {
                j.a value = entry.getValue();
                List<C0129b> arrayList = this.a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void invokeMethodsForEvent(List<C0129b> list, js8 js8Var, j.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(js8Var, aVar, obj);
                }
            }
        }

        public void a(js8 js8Var, j.a aVar, Object obj) {
            invokeMethodsForEvent(this.a.get(aVar), js8Var, aVar, obj);
            invokeMethodsForEvent(this.a.get(j.a.ON_ANY), js8Var, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    @Deprecated
    public static final class C0129b {
        public final int a;
        public final Method b;

        public C0129b(int i, Method method) {
            this.a = i;
            this.b = method;
            method.setAccessible(true);
        }

        public void a(js8 js8Var, j.a aVar, Object obj) {
            try {
                int i = this.a;
                if (i == 0) {
                    this.b.invoke(obj, null);
                } else if (i == 1) {
                    this.b.invoke(obj, js8Var);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.b.invoke(obj, js8Var, aVar);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0129b)) {
                return false;
            }
            C0129b c0129b = (C0129b) obj;
            return this.a == c0129b.a && this.b.getName().equals(c0129b.b.getName());
        }

        public int hashCode() {
            return (this.a * 31) + this.b.getName().hashCode();
        }
    }

    private a createInfo(Class<?> cls, @l1b Method[] methodArr) {
        int i;
        a aVarA;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarA = a(superclass)) != null) {
            map.putAll(aVarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0129b, j.a> entry : a(cls2).b.entrySet()) {
                verifyAndPutHandler(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = getDeclaredMethods(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            r rVar = (r) method.getAnnotation(r.class);
            if (rVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!js8.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                j.a aVarValue = rVar.value();
                if (parameterTypes.length > 1) {
                    if (!j.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != j.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                verifyAndPutHandler(map, new C0129b(i, method), aVarValue, cls);
                z = true;
            }
        }
        a aVar = new a(map);
        this.a.put(cls, aVar);
        this.b.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    private Method[] getDeclaredMethods(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e2) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
        }
    }

    private void verifyAndPutHandler(Map<C0129b, j.a> map, C0129b c0129b, j.a aVar, Class<?> cls) {
        j.a aVar2 = map.get(c0129b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0129b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0129b.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    public a a(Class<?> cls) {
        a aVar = this.a.get(cls);
        return aVar != null ? aVar : createInfo(cls, null);
    }

    public boolean b(Class<?> cls) {
        Boolean bool = this.b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] declaredMethods = getDeclaredMethods(cls);
        for (Method method : declaredMethods) {
            if (((r) method.getAnnotation(r.class)) != null) {
                createInfo(cls, declaredMethods);
                return true;
            }
        }
        this.b.put(cls, Boolean.FALSE);
        return false;
    }
}
