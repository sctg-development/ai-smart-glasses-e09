package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class rea {
    public final List<Throwable> a = new ArrayList();
    public rzf b;

    public rea(rzf rzfVar) {
        this.b = rzfVar;
    }

    private void validateTestMethods(Class<? extends Annotation> cls, boolean z) {
        for (Method method : this.b.getAnnotatedMethods(cls)) {
            if (Modifier.isStatic(method.getModifiers()) != z) {
                String str = z ? "should" : "should not";
                this.a.add(new Exception("Method " + method.getName() + "() " + str + " be static"));
            }
            if (!Modifier.isPublic(method.getDeclaringClass().getModifiers())) {
                this.a.add(new Exception("Class " + method.getDeclaringClass().getName() + " should be public"));
            }
            if (!Modifier.isPublic(method.getModifiers())) {
                this.a.add(new Exception("Method " + method.getName() + " should be public"));
            }
            if (method.getReturnType() != Void.TYPE) {
                this.a.add(new Exception("Method " + method.getName() + " should be void"));
            }
            if (method.getParameterTypes().length != 0) {
                this.a.add(new Exception("Method " + method.getName() + " should have no parameters"));
            }
        }
    }

    public void assertValid() throws xo7 {
        if (!this.a.isEmpty()) {
            throw new xo7(this.a);
        }
    }

    public void validateInstanceMethods() {
        validateTestMethods(mi.class, false);
        validateTestMethods(hv0.class, false);
        validateTestMethods(nzf.class, false);
        if (this.b.getAnnotatedMethods(nzf.class).size() == 0) {
            this.a.add(new Exception("No runnable methods"));
        }
    }

    public List<Throwable> validateMethodsForDefaultRunner() {
        validateNoArgConstructor();
        validateStaticMethods();
        validateInstanceMethods();
        return this.a;
    }

    public void validateNoArgConstructor() {
        try {
            this.b.getConstructor();
        } catch (Exception e) {
            this.a.add(new Exception("Test class should have public zero-argument constructor", e));
        }
    }

    public void validateStaticMethods() {
        validateTestMethods(iv0.class, true);
        validateTestMethods(ni.class, true);
    }
}
