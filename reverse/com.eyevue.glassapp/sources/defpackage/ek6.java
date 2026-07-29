package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ek6 extends dk6<ek6> {
    public final Method a;

    public class a extends xdd {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object[] b;

        public a(Object obj, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            this.a = obj;
            this.b = objArr;
        }

        @Override // defpackage.xdd
        public Object a() throws Throwable {
            return ek6.this.a.invoke(this.a, this.b);
        }
    }

    public ek6(Method method) {
        if (method == null) {
            throw new NullPointerException("FrameworkMethod cannot be created without an underlying method.");
        }
        this.a = method;
    }

    private Class<?>[] getParameterTypes() {
        return this.a.getParameterTypes();
    }

    @Override // defpackage.dk6
    public int a() {
        return this.a.getModifiers();
    }

    public boolean equals(Object obj) {
        if (ek6.class.isInstance(obj)) {
            return ((ek6) obj).a.equals(this.a);
        }
        return false;
    }

    @Override // defpackage.fz
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return (T) this.a.getAnnotation(cls);
    }

    @Override // defpackage.fz
    public Annotation[] getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.dk6
    public Class<?> getDeclaringClass() {
        return this.a.getDeclaringClass();
    }

    public Method getMethod() {
        return this.a;
    }

    @Override // defpackage.dk6
    public String getName() {
        return this.a.getName();
    }

    public Class<?> getReturnType() {
        return this.a.getReturnType();
    }

    @Override // defpackage.dk6
    public Class<?> getType() {
        return getReturnType();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Object invokeExplosively(Object obj, Object... objArr) throws Throwable {
        return new a(obj, objArr).run();
    }

    @Deprecated
    public boolean producesType(Type type) {
        return getParameterTypes().length == 0 && (type instanceof Class) && ((Class) type).isAssignableFrom(this.a.getReturnType());
    }

    public String toString() {
        return this.a.toString();
    }

    public void validateNoTypeParametersOnArgs(List<Throwable> list) {
        new qwa(this.a).a(list);
    }

    public void validatePublicVoid(boolean z, List<Throwable> list) {
        if (isStatic() != z) {
            list.add(new Exception("Method " + this.a.getName() + "() " + (z ? "should" : "should not") + " be static"));
        }
        if (!isPublic()) {
            list.add(new Exception("Method " + this.a.getName() + "() should be public"));
        }
        if (this.a.getReturnType() != Void.TYPE) {
            list.add(new Exception("Method " + this.a.getName() + "() should be void"));
        }
    }

    public void validatePublicVoidNoArg(boolean z, List<Throwable> list) {
        validatePublicVoid(z, list);
        if (this.a.getParameterTypes().length != 0) {
            list.add(new Exception("Method " + this.a.getName() + " should have no parameters"));
        }
    }

    @Override // defpackage.dk6
    public boolean isShadowedBy(ek6 ek6Var) {
        if (!ek6Var.getName().equals(getName()) || ek6Var.getParameterTypes().length != getParameterTypes().length) {
            return false;
        }
        for (int i = 0; i < ek6Var.getParameterTypes().length; i++) {
            if (!ek6Var.getParameterTypes()[i].equals(getParameterTypes()[i])) {
                return false;
            }
        }
        return true;
    }
}
