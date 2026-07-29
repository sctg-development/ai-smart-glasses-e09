package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes3.dex */
public class mg5 implements Comparable<mg5> {
    public final Type C;
    public final Class<?> F;
    public final boolean H;
    public final u48 L;
    public final u48 M;
    public final char[] N;
    public final boolean Q;
    public final String X;
    public final String a;
    public final Method b;
    public final Field c;
    public final boolean d;
    public final boolean e;
    public int f;
    public final Class<?> m;

    public mg5(String str, Class<?> cls, Class<?> cls2, Type type, Field field, int i, int i2) {
        this.a = str;
        this.F = cls;
        this.m = cls2;
        this.C = type;
        this.b = null;
        this.c = field;
        this.f = i;
        this.Q = cls2.isEnum();
        this.L = null;
        this.M = null;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.d = true;
            this.e = Modifier.isTransient(modifiers);
        } else {
            this.d = false;
            this.e = false;
        }
        this.H = false;
        int length = str.length();
        char[] cArr = new char[length + 3];
        this.N = cArr;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        this.X = null;
    }

    public static Type getFieldType(Class<?> cls, Type type, Type type2) {
        TypeVariable<Class<? super Object>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type fieldType = getFieldType(cls, type, genericComponentType);
                return genericComponentType != fieldType ? Array.newInstance(kvg.getClass(fieldType), 0).getClass() : type2;
            }
            if (!kvg.isGenericParamType(type)) {
                return type2;
            }
            if (type2 instanceof TypeVariable) {
                ParameterizedType parameterizedType2 = (ParameterizedType) kvg.getGenericParamType(type);
                Class<?> cls2 = kvg.getClass(parameterizedType2);
                TypeVariable typeVariable = (TypeVariable) type2;
                for (int i = 0; i < cls2.getTypeParameters().length; i++) {
                    if (cls2.getTypeParameters()[i].getName().equals(typeVariable.getName())) {
                        return parameterizedType2.getActualTypeArguments()[i];
                    }
                }
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                Type[] actualTypeArguments2 = null;
                if (type instanceof ParameterizedType) {
                    parameterizedType = (ParameterizedType) type;
                    typeParameters = cls.getTypeParameters();
                } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                    parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                    typeParameters = cls.getSuperclass().getTypeParameters();
                } else {
                    typeParameters = null;
                    parameterizedType = null;
                }
                boolean z = false;
                for (int i2 = 0; i2 < actualTypeArguments.length && parameterizedType != null; i2++) {
                    Type type3 = actualTypeArguments[i2];
                    if (type3 instanceof TypeVariable) {
                        TypeVariable typeVariable2 = (TypeVariable) type3;
                        for (int i3 = 0; i3 < typeParameters.length; i3++) {
                            if (typeParameters[i3].getName().equals(typeVariable2.getName())) {
                                if (actualTypeArguments2 == null) {
                                    actualTypeArguments2 = parameterizedType.getActualTypeArguments();
                                }
                                actualTypeArguments[i2] = actualTypeArguments2[i3];
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    return new yyb(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType());
                }
            }
        }
        return type2;
    }

    public static Type getInheritGenericType(Class<?> cls, TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        while (true) {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass == null) {
                return null;
            }
            if (genericSuperclass instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
                if (parameterizedType.getRawType() == genericDeclaration) {
                    TypeVariable<?>[] typeParameters = genericDeclaration.getTypeParameters();
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    for (int i = 0; i < typeParameters.length; i++) {
                        if (typeParameters[i] == typeVariable) {
                            return actualTypeArguments[i];
                        }
                    }
                    return null;
                }
            }
            cls = kvg.getClass(genericSuperclass);
        }
    }

    public boolean equals(mg5 mg5Var) {
        return mg5Var == this || compareTo(mg5Var) == 0;
    }

    public Object get(Object obj) throws IllegalAccessException, InvocationTargetException {
        return this.d ? this.c.get(obj) : this.b.invoke(obj, null);
    }

    public u48 getAnnotation() {
        u48 u48Var = this.L;
        return u48Var != null ? u48Var : this.M;
    }

    public void set(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Method method = this.b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.c.set(obj, obj2);
        }
    }

    public String toString() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public int compareTo(mg5 mg5Var) {
        int i = this.f;
        int i2 = mg5Var.f;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return this.a.compareTo(mg5Var.a);
    }

    public mg5(String str, Method method, Field field, Class<?> cls, Type type, int i, int i2, u48 u48Var, u48 u48Var2, boolean z) {
        Type genericType;
        Class<?> returnType;
        Type inheritGenericType;
        this.a = str;
        this.b = method;
        this.c = field;
        this.f = i;
        this.M = u48Var;
        this.L = u48Var2;
        u48 annotation = getAnnotation();
        String str2 = null;
        if (annotation != null) {
            String str3 = annotation.format();
            if (str3.trim().length() != 0) {
                str2 = str3;
            }
        }
        this.X = str2;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.d = method == null || ((modifiers & 1) != 0 && method.getReturnType() == field.getType());
            this.e = (modifiers & 128) != 0;
        } else {
            this.d = false;
            this.e = false;
        }
        int length = str.length();
        char[] cArr = new char[length + 3];
        this.N = cArr;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                returnType = parameterTypes[0];
                genericType = (returnType == Class.class || returnType == String.class || returnType.isPrimitive() || !z) ? returnType : method.getGenericParameterTypes()[0];
                this.H = false;
            } else {
                returnType = method.getReturnType();
                genericType = (returnType != Class.class && z) ? method.getGenericReturnType() : returnType;
                this.H = true;
            }
            this.F = method.getDeclaringClass();
        } else {
            Class<?> type2 = field.getType();
            genericType = (type2.isPrimitive() || type2 == String.class || type2.isEnum() || !z) ? type2 : field.getGenericType();
            this.F = field.getDeclaringClass();
            this.H = Modifier.isFinal(field.getModifiers());
            returnType = type2;
        }
        if (cls != null && returnType == Object.class && (genericType instanceof TypeVariable) && (inheritGenericType = getInheritGenericType(cls, (TypeVariable) genericType)) != null) {
            this.m = kvg.getClass(inheritGenericType);
            this.C = inheritGenericType;
            this.Q = returnType.isEnum();
            return;
        }
        if (!(genericType instanceof Class)) {
            Type fieldType = getFieldType(cls, type == null ? cls : type, genericType);
            if (fieldType != genericType && ((fieldType instanceof ParameterizedType) || (fieldType instanceof Class))) {
                returnType = kvg.getClass(fieldType);
            }
            genericType = fieldType;
        }
        this.C = genericType;
        this.m = returnType;
        this.Q = !returnType.isArray() && returnType.isEnum();
    }
}
