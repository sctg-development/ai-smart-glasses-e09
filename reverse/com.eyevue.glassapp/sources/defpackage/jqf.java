package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes7.dex */
public class jqf extends g58 {
    public jqf(Class<?> cls) throws Throwable {
        super(testFromSuiteMethod(cls));
    }

    public static ozf testFromSuiteMethod(Class<?> cls) throws Exception {
        try {
            Method method = cls.getMethod(ks0.b, null);
            if (Modifier.isStatic(method.getModifiers())) {
                return (ozf) method.invoke(null, null);
            }
            throw new Exception(cls.getName() + ".suite() must be static");
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
