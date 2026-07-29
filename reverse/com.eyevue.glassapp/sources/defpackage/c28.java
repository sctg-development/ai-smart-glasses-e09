package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public abstract class c28<T, R> implements AnnotatedElement, Member {
    public static final boolean c = initAnnotatedTypeExists();
    public final AccessibleObject a;
    public final Member b;

    public static class a<T> extends c28<T, T> {
        public final Constructor<?> d;

        public a(Constructor<?> constructor) {
            super(constructor);
            this.d = constructor;
        }

        private boolean mayNeedHiddenThis() {
            Class<?> declaringClass = this.d.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            Method enclosingMethod = declaringClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                return !Modifier.isStatic(enclosingMethod.getModifiers());
            }
            return (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        @Override // defpackage.c28
        public Type[] a() {
            return this.d.getGenericExceptionTypes();
        }

        @Override // defpackage.c28
        public Type[] b() {
            Type[] genericParameterTypes = this.d.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !mayNeedHiddenThis()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.d.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        @Override // defpackage.c28
        public Type c() {
            Class<? super T> declaringClass = getDeclaringClass();
            TypeVariable<Class<? super T>>[] typeParameters = declaringClass.getTypeParameters();
            return typeParameters.length > 0 ? owg.j(declaringClass, typeParameters) : declaringClass;
        }

        @Override // defpackage.c28
        public final Annotation[][] d() {
            return this.d.getParameterAnnotations();
        }

        @Override // defpackage.c28
        public final Object e(@tv1 Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException {
            try {
                return this.d.newInstance(args);
            } catch (InstantiationException e) {
                throw new RuntimeException(this.d + " failed.", e);
            }
        }

        @Override // defpackage.c28
        public final TypeVariable<?>[] getTypeParameters() {
            TypeVariable<Class<? super T>>[] typeParameters = getDeclaringClass().getTypeParameters();
            TypeVariable<Constructor<?>>[] typeParameters2 = this.d.getTypeParameters();
            TypeVariable<?>[] typeVariableArr = new TypeVariable[typeParameters.length + typeParameters2.length];
            System.arraycopy(typeParameters, 0, typeVariableArr, 0, typeParameters.length);
            System.arraycopy(typeParameters2, 0, typeVariableArr, typeParameters.length, typeParameters2.length);
            return typeVariableArr;
        }

        @Override // defpackage.c28
        public final boolean isOverridable() {
            return false;
        }

        @Override // defpackage.c28
        public final boolean isVarArgs() {
            return this.d.isVarArgs();
        }
    }

    public static class b<T> extends c28<T, Object> {
        public final Method d;

        public b(Method method) {
            super(method);
            this.d = method;
        }

        @Override // defpackage.c28
        public Type[] a() {
            return this.d.getGenericExceptionTypes();
        }

        @Override // defpackage.c28
        public Type[] b() {
            return this.d.getGenericParameterTypes();
        }

        @Override // defpackage.c28
        public Type c() {
            return this.d.getGenericReturnType();
        }

        @Override // defpackage.c28
        public final Annotation[][] d() {
            return this.d.getParameterAnnotations();
        }

        @Override // defpackage.c28
        @tv1
        public final Object e(@tv1 Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException {
            return this.d.invoke(receiver, args);
        }

        @Override // defpackage.c28
        public final TypeVariable<?>[] getTypeParameters() {
            return this.d.getTypeParameters();
        }

        @Override // defpackage.c28
        public final boolean isOverridable() {
            return (isFinal() || isPrivate() || isStatic() || Modifier.isFinal(getDeclaringClass().getModifiers())) ? false : true;
        }

        @Override // defpackage.c28
        public final boolean isVarArgs() {
            return this.d.isVarArgs();
        }
    }

    public <M extends AccessibleObject & Member> c28(M member) {
        bqc.checkNotNull(member);
        this.a = member;
        this.b = member;
    }

    public static c28<?, Object> from(Method method) {
        return new b(method);
    }

    private static boolean initAnnotatedTypeExists() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public abstract Type[] a();

    public abstract Type[] b();

    public abstract Type c();

    public abstract Annotation[][] d();

    @tv1
    public abstract Object e(@tv1 Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException;

    public boolean equals(@tv1 Object obj) {
        if (!(obj instanceof c28)) {
            return false;
        }
        c28 c28Var = (c28) obj;
        return getOwnerType().equals(c28Var.getOwnerType()) && this.b.equals(c28Var.b);
    }

    public final boolean f() {
        return Modifier.isTransient(getModifiers());
    }

    public final boolean g() {
        return Modifier.isVolatile(getModifiers());
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tv1
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.b.getDeclaringClass();
    }

    public final qk7<hvg<? extends Throwable>> getExceptionTypes() {
        qk7.a aVarBuilder = qk7.builder();
        for (Type type : a()) {
            aVarBuilder.add(hvg.of(type));
        }
        return aVarBuilder.build();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.b.getName();
    }

    public hvg<T> getOwnerType() {
        return hvg.of((Class) getDeclaringClass());
    }

    @bf7
    public final qk7<ryb> getParameters() {
        Type[] typeArrB = b();
        Annotation[][] annotationArrD = d();
        Object[] objArr = new Object[typeArrB.length];
        qk7.a aVarBuilder = qk7.builder();
        for (int i = 0; i < typeArrB.length; i++) {
            aVarBuilder.add(new ryb(this, i, hvg.of(typeArrB[i]), annotationArrD[i], objArr[i]));
        }
        return aVarBuilder.build();
    }

    public final hvg<? extends R> getReturnType() {
        return (hvg<? extends R>) hvg.of(c());
    }

    public abstract TypeVariable<?>[] getTypeParameters();

    public int hashCode() {
        return this.b.hashCode();
    }

    @vn1
    @tv1
    public final R invoke(@tv1 T t, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        return (R) e(t, (Object[]) bqc.checkNotNull(objArr));
    }

    public final boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    public final boolean isAccessible() {
        return this.a.isAccessible();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> annotationClass) {
        return this.a.isAnnotationPresent(annotationClass);
    }

    public final boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    public final boolean isNative() {
        return Modifier.isNative(getModifiers());
    }

    public abstract boolean isOverridable();

    public final boolean isPackagePrivate() {
        return (isPrivate() || isPublic() || isProtected()) ? false : true;
    }

    public final boolean isPrivate() {
        return Modifier.isPrivate(getModifiers());
    }

    public final boolean isProtected() {
        return Modifier.isProtected(getModifiers());
    }

    public final boolean isPublic() {
        return Modifier.isPublic(getModifiers());
    }

    public final boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }

    public final boolean isSynchronized() {
        return Modifier.isSynchronized(getModifiers());
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.b.isSynthetic();
    }

    public abstract boolean isVarArgs();

    public final <R1 extends R> c28<T, R1> returning(Class<R1> returnType) {
        return returning(hvg.of((Class) returnType));
    }

    public final void setAccessible(boolean flag) {
        this.a.setAccessible(flag);
    }

    public String toString() {
        return this.b.toString();
    }

    public final boolean trySetAccessible() {
        try {
            this.a.setAccessible(true);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static <T> c28<T, T> from(Constructor<T> constructor) {
        return new a(constructor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R1 extends R> c28<T, R1> returning(hvg<R1> returnType) {
        if (returnType.isSupertypeOf(getReturnType())) {
            return this;
        }
        throw new IllegalArgumentException("Invokable is known to return " + getReturnType() + ", not " + returnType);
    }
}
