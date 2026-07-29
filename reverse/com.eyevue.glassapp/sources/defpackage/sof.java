package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public final class sof {
    public static final tz8<Class<?>, qk7<Method>> c = ck1.newBuilder().weakKeys().build(new a());
    public static final tz8<Class<?>, ml7<Class<?>>> d = ck1.newBuilder().weakKeys().build(new b());
    public final ConcurrentMap<Class<?>, CopyOnWriteArraySet<lof>> a = lg9.newConcurrentMap();

    @zoh
    public final lx4 b;

    public class a extends yk1<Class<?>, qk7<Method>> {
        @Override // defpackage.yk1
        public qk7<Method> load(Class<?> concreteClass) throws Exception {
            return sof.getAnnotatedMethodsNotCached(concreteClass);
        }
    }

    public class b extends yk1<Class<?>, ml7<Class<?>>> {
        @Override // defpackage.yk1
        public ml7<Class<?>> load(Class<?> concreteClass) {
            return ml7.copyOf((Collection) hvg.of((Class) concreteClass).getTypes().rawTypes());
        }
    }

    public static final class c {
        public final String a;
        public final List<Class<?>> b;

        public c(Method method) {
            this.a = method.getName();
            this.b = Arrays.asList(method.getParameterTypes());
        }

        public boolean equals(@tv1 Object o) {
            if (!(o instanceof c)) {
                return false;
            }
            c cVar = (c) o;
            return this.a.equals(cVar.a) && this.b.equals(cVar.b);
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }
    }

    public sof(lx4 bus) {
        this.b = (lx4) bqc.checkNotNull(bus);
    }

    @nkh
    public static ml7<Class<?>> b(Class<?> concreteClass) {
        try {
            return d.getUnchecked(concreteClass);
        } catch (h0h e) {
            throw w9g.propagate(e.getCause());
        }
    }

    private ena<Class<?>, lof> findAllSubscribers(Object listener) {
        i57 i57VarCreate = i57.create();
        i3h<Method> it = getAnnotatedMethods(listener.getClass()).iterator();
        while (it.hasNext()) {
            Method next = it.next();
            i57VarCreate.put(next.getParameterTypes()[0], lof.b(this.b, listener, next));
        }
        return i57VarCreate;
    }

    private static qk7<Method> getAnnotatedMethods(Class<?> clazz) {
        try {
            return c.getUnchecked(clazz);
        } catch (h0h e) {
            w9g.throwIfUnchecked(e.getCause());
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static qk7<Method> getAnnotatedMethodsNotCached(Class<?> clazz) {
        Set setRawTypes = hvg.of((Class) clazz).getTypes().rawTypes();
        HashMap mapNewHashMap = lg9.newHashMap();
        Iterator it = setRawTypes.iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (method.isAnnotationPresent(hof.class) && !method.isSynthetic()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    bqc.checkArgument(parameterTypes.length == 1, "Method %s has @Subscribe annotation but has %s parameters. Subscriber methods must have exactly 1 parameter.", (Object) method, parameterTypes.length);
                    bqc.checkArgument(!parameterTypes[0].isPrimitive(), "@Subscribe method %s's parameter is %s. Subscriber methods cannot accept primitives. Consider changing the parameter to %s.", method, parameterTypes[0].getName(), ztc.wrap(parameterTypes[0]).getSimpleName());
                    c cVar = new c(method);
                    if (!mapNewHashMap.containsKey(cVar)) {
                        mapNewHashMap.put(cVar, method);
                    }
                }
            }
        }
        return qk7.copyOf(mapNewHashMap.values());
    }

    public Iterator<lof> c(Object event) {
        ml7<Class<?>> ml7VarB = b(event.getClass());
        ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(ml7VarB.size());
        i3h<Class<?>> it = ml7VarB.iterator();
        while (it.hasNext()) {
            CopyOnWriteArraySet<lof> copyOnWriteArraySet = this.a.get(it.next());
            if (copyOnWriteArraySet != null) {
                arrayListNewArrayListWithCapacity.add(copyOnWriteArraySet.iterator());
            }
        }
        return f48.concat(arrayListNewArrayListWithCapacity.iterator());
    }

    @nkh
    public Set<lof> d(Class<?> eventType) {
        return (Set) tia.firstNonNull(this.a.get(eventType), ml7.of());
    }

    public void e(Object listener) {
        for (Map.Entry<Class<?>, Collection<lof>> entry : findAllSubscribers(listener).asMap().entrySet()) {
            Class<?> key = entry.getKey();
            Collection<lof> value = entry.getValue();
            CopyOnWriteArraySet<lof> copyOnWriteArraySet = this.a.get(key);
            if (copyOnWriteArraySet == null) {
                CopyOnWriteArraySet<lof> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                copyOnWriteArraySet = (CopyOnWriteArraySet) tia.firstNonNull(this.a.putIfAbsent(key, copyOnWriteArraySet2), copyOnWriteArraySet2);
            }
            copyOnWriteArraySet.addAll(value);
        }
    }

    public void f(Object listener) {
        for (Map.Entry<Class<?>, Collection<lof>> entry : findAllSubscribers(listener).asMap().entrySet()) {
            Class<?> key = entry.getKey();
            Collection<lof> value = entry.getValue();
            CopyOnWriteArraySet<lof> copyOnWriteArraySet = this.a.get(key);
            if (copyOnWriteArraySet == null || !copyOnWriteArraySet.removeAll(value)) {
                throw new IllegalArgumentException("missing event subscriber for an annotated method. Is " + listener + " registered?");
            }
        }
    }
}
