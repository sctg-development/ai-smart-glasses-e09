package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "JvmClassMappingKt")
public final class pa8 {
    @dza
    public static final <T extends Annotation> wb8<? extends T> getAnnotationClass(@dza T t) {
        t08.checkNotNullParameter(t, "<this>");
        Class<? extends Annotation> clsAnnotationType = t.annotationType();
        t08.checkNotNullExpressionValue(clsAnnotationType, "annotationType(...)");
        wb8<? extends T> kotlinClass = getKotlinClass(clsAnnotationType);
        t08.checkNotNull(kotlinClass, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return kotlinClass;
    }

    private static final <E extends Enum<E>> Class<E> getDeclaringJavaClass(Enum<E> r1) {
        t08.checkNotNullParameter(r1, "<this>");
        Class<E> declaringClass = r1.getDeclaringClass();
        t08.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        return declaringClass;
    }

    @bq7
    @nxe(version = "1.7")
    public static /* synthetic */ void getDeclaringJavaClass$annotations(Enum r0) {
    }

    @fb8(name = "getJavaClass")
    @dza
    public static final <T> Class<T> getJavaClass(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        Class<T> cls = (Class<T>) ((jy1) wb8Var).getJClass();
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return cls;
    }

    public static /* synthetic */ void getJavaClass$annotations(wb8 wb8Var) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @dza
    public static final <T> Class<T> getJavaObjectType(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        Class<T> cls = (Class<T>) ((jy1) wb8Var).getJClass();
        if (!cls.isPrimitive()) {
            t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    cls = (Class<T>) Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    cls = (Class<T>) Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    cls = (Class<T>) Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    cls = (Class<T>) Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    cls = (Class<T>) Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    cls = (Class<T>) Void.class;
                }
                break;
            case 64711720:
                if (name.equals(svg.b.f)) {
                    cls = (Class<T>) Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals(svg.b.c)) {
                    cls = (Class<T>) Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    cls = (Class<T>) Short.class;
                }
                break;
        }
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return cls;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @k1b
    public static final <T> Class<T> getJavaPrimitiveType(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        Class<T> cls = (Class<T>) ((jy1) wb8Var).getJClass();
        if (cls.isPrimitive()) {
            t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    @fb8(name = "getKotlinClass")
    @dza
    public static final <T> wb8<T> getKotlinClass(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "<this>");
        return sdd.getOrCreateKotlinClass(cls);
    }

    @fb8(name = "getRuntimeClassOfKClassInstance")
    @dza
    public static final <T> Class<wb8<T>> getRuntimeClassOfKClassInstance(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        Class<wb8<T>> cls = (Class<wb8<T>>) wb8Var.getClass();
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.reflect.KClass<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>>");
        return cls;
    }

    @qz3(level = uz3.ERROR, message = "Use 'java' property to get Java class corresponding to this Kotlin class or cast this instance to Any if you really want to get the runtime Java class of this implementation of KClass.", replaceWith = @bkd(expression = "(this as Any).javaClass", imports = {}))
    public static /* synthetic */ void getRuntimeClassOfKClassInstance$annotations(wb8 wb8Var) {
    }

    public static final /* synthetic */ boolean isArrayOf(Object[] objArr) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.reifiedOperationMarker(4, "T");
        return Object.class.isAssignableFrom(objArr.getClass().getComponentType());
    }

    @dza
    public static final <T> Class<T> getJavaClass(@dza T t) {
        t08.checkNotNullParameter(t, "<this>");
        Class<T> cls = (Class<T>) t.getClass();
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaClass>>");
        return cls;
    }
}
