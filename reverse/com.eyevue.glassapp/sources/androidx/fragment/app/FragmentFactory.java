package androidx.fragment.app;

import defpackage.kya;
import defpackage.rte;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentFactory {
    private static final rte<ClassLoader, rte<String, Class<?>>> sClassCacheMap = new rte<>();

    public static boolean isFragmentClass(@kya ClassLoader classLoader, @kya String str) {
        try {
            return Fragment.class.isAssignableFrom(loadClass(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @kya
    private static Class<?> loadClass(@kya ClassLoader classLoader, @kya String str) throws ClassNotFoundException {
        rte<ClassLoader, rte<String, Class<?>>> rteVar = sClassCacheMap;
        rte<String, Class<?>> rteVar2 = rteVar.get(classLoader);
        if (rteVar2 == null) {
            rteVar2 = new rte<>();
            rteVar.put(classLoader, rteVar2);
        }
        Class<?> cls = rteVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        rteVar2.put(str, cls2);
        return cls2;
    }

    @kya
    public static Class<? extends Fragment> loadFragmentClass(@kya ClassLoader classLoader, @kya String str) {
        try {
            return loadClass(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    @kya
    public Fragment instantiate(@kya ClassLoader classLoader, @kya String str) {
        try {
            return loadFragmentClass(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }
}
