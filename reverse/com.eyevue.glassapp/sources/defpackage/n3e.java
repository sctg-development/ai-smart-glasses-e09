package defpackage;

import android.app.Application;
import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class n3e {

    @dza
    public static final List<Class<?>> a = t82.listOf((Object[]) new Class[]{Application.class, x.class});

    @dza
    public static final List<Class<?>> b = s82.listOf(x.class);

    @k1b
    public static final <T> Constructor<T> findMatchingConstructor(@dza Class<T> cls, @dza List<? extends Class<?>> list) {
        t08.checkNotNullParameter(cls, "modelClass");
        t08.checkNotNullParameter(list, "signature");
        Object[] constructors = cls.getConstructors();
        t08.checkNotNullExpressionValue(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            t08.checkNotNullExpressionValue(parameterTypes, "constructor.parameterTypes");
            List list2 = a80.toList(parameterTypes);
            if (t08.areEqual(list, list2)) {
                t08.checkNotNull(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == list2.size() && list2.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final <T extends jhh> T newInstance(@dza Class<T> cls, @dza Constructor<T> constructor, @dza Object... objArr) {
        t08.checkNotNullParameter(cls, "modelClass");
        t08.checkNotNullParameter(constructor, "constructor");
        t08.checkNotNullParameter(objArr, p23.e);
        try {
            return constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
