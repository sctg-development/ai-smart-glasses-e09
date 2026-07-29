package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class pb8 {

    @dza
    public static final pb8 a = new pb8();

    private pb8() {
    }

    @dza
    public final <T extends jhh> T createViewModel(@dza Class<T> cls) throws InvocationTargetException {
        t08.checkNotNullParameter(cls, "modelClass");
        try {
            T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            t08.checkNotNullExpressionValue(tNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return tNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        }
    }
}
