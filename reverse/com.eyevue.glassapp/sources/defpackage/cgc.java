package defpackage;

import com.blankj.utilcode.util.f;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,214:1\n208#1,6:251\n208#1,6:257\n208#1,6:263\n208#1,6:269\n208#1,6:275\n208#1,6:281\n1#2:215\n3170#3,11:216\n1310#3,2:227\n3170#3,11:229\n3170#3,11:240\n*S KotlinDebug\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n*L\n193#1:251,6\n197#1:257,6\n198#1:263,6\n199#1:269,6\n200#1:275,6\n203#1:281,6\n73#1:216,11\n81#1:227,2\n151#1:229,11\n156#1:240,11\n*E\n"})
public final class cgc {
    private static final Object companionOrNull(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @k1b
    public static final <T> tc8<T> compiledSerializerImpl(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        return constructSerializerForGivenTypeArgs(wb8Var, (tc8<Object>[]) new tc8[0]);
    }

    @k1b
    public static final <T> tc8<T> constructSerializerForGivenTypeArgs(@dza wb8<T> wb8Var, @dza tc8<Object>... tc8VarArr) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        t08.checkNotNullParameter(tc8VarArr, f.y);
        return constructSerializerForGivenTypeArgs(pa8.getJavaClass((wb8) wb8Var), (tc8<Object>[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
    }

    private static final <T> tc8<T> createEnumSerializer(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        t08.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        t08.checkNotNull(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new aw4(canonicalName, (Enum[]) enumConstants);
    }

    private static final <T> tc8<T> findInNamedCompanion(Class<T> cls, tc8<Object>... tc8VarArr) {
        Field field;
        tc8<T> tc8VarInvokeSerializerOnCompanion;
        Object objFindNamedCompanionByAnnotation = findNamedCompanionByAnnotation(cls);
        if (objFindNamedCompanionByAnnotation != null && (tc8VarInvokeSerializerOnCompanion = invokeSerializerOnCompanion(objFindNamedCompanionByAnnotation, (tc8[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length))) != null) {
            return tc8VarInvokeSerializerOnCompanion;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            t08.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (z) {
                        break;
                    }
                } else {
                    Class<?> cls3 = declaredClasses[i];
                    if (t08.areEqual(cls3.getSimpleName(), "$serializer")) {
                        if (!z) {
                            z = true;
                            cls2 = cls3;
                        }
                    }
                    i++;
                }
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof tc8) {
                return (tc8) obj;
            }
            return null;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private static final <T> Object findNamedCompanionByAnnotation(Class<T> cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        t08.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i];
            if (cls2.getAnnotation(fsa.class) != null) {
                break;
            }
            i++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        t08.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return companionOrNull(cls, simpleName);
    }

    private static final <T> tc8<T> findObjectSerializer(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return null;
        }
        int i = 0;
        if (ulf.startsWith$default(canonicalName, "java.", false, 2, null) || ulf.startsWith$default(canonicalName, "kotlin.", false, 2, null)) {
            return null;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        t08.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        Field field = null;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= length) {
                if (!z) {
                    break;
                }
                break;
            }
            Field field2 = declaredFields[i2];
            if (t08.areEqual(field2.getName(), "INSTANCE") && t08.areEqual(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                if (!z) {
                    z = true;
                    field = field2;
                }
            }
            i2++;
            field = null;
            break;
        }
        if (field == null) {
            return null;
        }
        Object obj = field.get(null);
        Method[] methods = cls.getMethods();
        t08.checkNotNullExpressionValue(methods, "getMethods(...)");
        int length2 = methods.length;
        Method method = null;
        boolean z2 = false;
        while (true) {
            if (i >= length2) {
                if (!z2) {
                    break;
                }
                break;
            }
            Method method2 = methods[i];
            if (t08.areEqual(method2.getName(), "serializer")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                t08.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                if (parameterTypes.length == 0 && t08.areEqual(method2.getReturnType(), tc8.class)) {
                    if (!z2) {
                        method = method2;
                        z2 = true;
                    }
                }
            }
            i++;
            method = null;
            break;
        }
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(obj, null);
        if (objInvoke instanceof tc8) {
            return (tc8) objInvoke;
        }
        return null;
    }

    public static final <T> T getChecked(@dza T[] tArr, int i) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[i];
    }

    @dza
    public static final Map<wb8<?>, tc8<?>> initBuiltins() {
        Map mapCreateMapBuilder = og9.createMapBuilder();
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(String.class), qf1.serializer(yjf.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Character.TYPE), qf1.serializer(nt1.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(char[].class), qf1.CharArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Double.TYPE), qf1.serializer(id4.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(double[].class), qf1.DoubleArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Float.TYPE), qf1.serializer(ns5.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(float[].class), qf1.FloatArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Long.TYPE), qf1.serializer(n79.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(long[].class), qf1.LongArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(iyg.class), qf1.serializer(iyg.b));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Integer.TYPE), qf1.serializer(lt7.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(int[].class), qf1.IntArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(qxg.class), qf1.serializer(qxg.b));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Short.TYPE), qf1.serializer(wre.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(short[].class), qf1.ShortArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(czg.class), qf1.serializer(czg.b));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Byte.TYPE), qf1.serializer(ji1.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(byte[].class), qf1.ByteArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(axg.class), qf1.serializer(axg.b));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Boolean.TYPE), qf1.serializer(c91.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(boolean[].class), qf1.BooleanArraySerializer());
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(u1h.class), qf1.serializer(u1h.a));
        mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(Void.class), qf1.NothingSerializer());
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(dl4.class), qf1.serializer(dl4.b));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(jyg.class), qf1.ULongArraySerializer());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(zxg.class), qf1.UIntArraySerializer());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(dzg.class), qf1.UShortArraySerializer());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(bxg.class), qf1.UByteArraySerializer());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapCreateMapBuilder.put(sdd.getOrCreateKotlinClass(p9h.class), qf1.serializer(p9h.c));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return og9.build(mapCreateMapBuilder);
    }

    private static final <T> tc8<T> invokeSerializerOnCompanion(Object obj, tc8<Object>... tc8VarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (tc8VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = tc8VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = tc8.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(tc8VarArr, tc8VarArr.length));
            if (objInvoke instanceof tc8) {
                return (tc8) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final <T> tc8<T> invokeSerializerOnDefaultCompanion(Class<?> cls, tc8<Object>... tc8VarArr) {
        Object objCompanionOrNull = companionOrNull(cls, "Companion");
        if (objCompanionOrNull == null) {
            return null;
        }
        return invokeSerializerOnCompanion(objCompanionOrNull, (tc8[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
    }

    public static final <T> boolean isInterface(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        return pa8.getJavaClass((wb8) wb8Var).isInterface();
    }

    private static final <T> boolean isNotAnnotated(Class<T> cls) {
        return cls.getAnnotation(zhe.class) == null && cls.getAnnotation(cmc.class) == null;
    }

    private static final <T> boolean isPolymorphicSerializer(Class<T> cls) {
        if (cls.getAnnotation(cmc.class) != null) {
            return true;
        }
        zhe zheVar = (zhe) cls.getAnnotation(zhe.class);
        return zheVar != null && t08.areEqual(sdd.getOrCreateKotlinClass(zheVar.with()), sdd.getOrCreateKotlinClass(kmc.class));
    }

    public static final boolean isReferenceArray(@dza wb8<Object> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "rootClass");
        return pa8.getJavaClass((wb8) wb8Var).isArray();
    }

    private static final void loadSafe(dm6<u1h> dm6Var) {
        try {
            dm6Var.invoke();
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
    }

    @dza
    public static final Void platformSpecificSerializerNotRegistered(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        fhc.serializerNotRegistered(wb8Var);
        throw new bg8();
    }

    @dza
    public static final Void serializerNotRegistered(@dza Class<?> cls) {
        t08.checkNotNullParameter(cls, "<this>");
        throw new fie(fhc.notRegisteredMessage((wb8<?>) pa8.getKotlinClass(cls)));
    }

    @dza
    public static final <T, E extends T> E[] toNativeArrayImpl(@dza ArrayList<E> arrayList, @dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(arrayList, "<this>");
        t08.checkNotNullParameter(wb8Var, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) pa8.getJavaClass((wb8) wb8Var), arrayList.size());
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        t08.checkNotNullExpressionValue(eArr, "toArray(...)");
        return eArr;
    }

    @k1b
    public static final <T> tc8<T> constructSerializerForGivenTypeArgs(@dza Class<T> cls, @dza tc8<Object>... tc8VarArr) {
        t08.checkNotNullParameter(cls, "<this>");
        t08.checkNotNullParameter(tc8VarArr, f.y);
        if (cls.isEnum() && isNotAnnotated(cls)) {
            return createEnumSerializer(cls);
        }
        tc8<T> tc8VarInvokeSerializerOnDefaultCompanion = invokeSerializerOnDefaultCompanion(cls, (tc8[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
        if (tc8VarInvokeSerializerOnDefaultCompanion != null) {
            return tc8VarInvokeSerializerOnDefaultCompanion;
        }
        tc8<T> tc8VarFindObjectSerializer = findObjectSerializer(cls);
        if (tc8VarFindObjectSerializer != null) {
            return tc8VarFindObjectSerializer;
        }
        tc8<T> tc8VarFindInNamedCompanion = findInNamedCompanion(cls, (tc8[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
        if (tc8VarFindInNamedCompanion != null) {
            return tc8VarFindInNamedCompanion;
        }
        if (isPolymorphicSerializer(cls)) {
            return new kmc(pa8.getKotlinClass(cls));
        }
        return null;
    }

    public static final boolean getChecked(@dza boolean[] zArr, int i) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[i];
    }
}
