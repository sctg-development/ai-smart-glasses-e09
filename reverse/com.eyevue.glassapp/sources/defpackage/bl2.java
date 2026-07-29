package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposableMethod.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableMethod.jvm.kt\nandroidx/compose/runtime/reflect/ComposableMethodKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,222:1\n187#1:235\n187#1:242\n187#1:249\n1735#2,6:223\n1549#3:229\n1620#3,3:230\n1549#3:236\n1620#3,3:237\n1549#3:243\n1620#3,3:244\n1549#3:250\n1620#3,3:251\n37#4,2:233\n37#4,2:240\n37#4,2:247\n37#4,2:254\n*S KotlinDebug\n*F\n+ 1 ComposableMethod.jvm.kt\nandroidx/compose/runtime/reflect/ComposableMethodKt\n*L\n203#1:235\n212#1:242\n213#1:249\n59#1:223,6\n187#1:229\n187#1:230,3\n203#1:236\n203#1:237,3\n212#1:243\n212#1:244,3\n213#1:250\n213#1:251,3\n187#1:233,2\n203#1:240,2\n212#1:247,2\n213#1:254,2\n*E\n"})
@fb8(name = "ComposableMethodKt")
public final class bl2 {
    public static final int a = 31;

    @k1b
    public static final al2 asComposableMethod(@dza Method method) {
        tk2 composableInfo = getComposableInfo(method);
        if (composableInfo.isComposable()) {
            return new al2(method, composableInfo);
        }
        return null;
    }

    private static final int changedParamCount(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i + i2)) / 10.0d);
    }

    private static final int defaultParamCount(int i) {
        return (int) Math.ceil(((double) i) / 31.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final /* synthetic */ <T> T[] dup(T t, int i) {
        lu7 lu7VarUntil = y6d.until(0, i);
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
        Iterator<Integer> it = lu7VarUntil.iterator();
        while (it.hasNext()) {
            ((ut7) it).nextInt();
            arrayList.add(t);
        }
        t08.reifiedOperationMarker(0, "T?");
        return (T[]) arrayList.toArray(new Object[0]);
    }

    private static final tk2 getComposableInfo(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length - 1;
        if (length < 0) {
            length = -1;
            break;
        }
        while (true) {
            int i = length - 1;
            if (t08.areEqual(parameterTypes[length], jm2.class)) {
                break;
            }
            if (i < 0) {
                length = -1;
                break;
            }
            length = i;
        }
        if (length == -1) {
            return new tk2(false, method.getParameterTypes().length, 0, 0);
        }
        int iChangedParamCount = changedParamCount(length, !Modifier.isStatic(method.getModifiers()) ? 1 : 0);
        int i2 = length + 1 + iChangedParamCount;
        int length2 = method.getParameterTypes().length;
        int iDefaultParamCount = length2 != i2 ? defaultParamCount(length) : 0;
        return new tk2(i2 + iDefaultParamCount == length2, length, iChangedParamCount, iDefaultParamCount);
    }

    @dza
    public static final al2 getDeclaredComposableMethod(@dza Class<?> cls, @dza String str, @dza Class<?>... clsArr) throws NoSuchMethodException {
        Method declaredMethod;
        int iChangedParamCount = changedParamCount(clsArr.length, 0);
        try {
            icf icfVar = new icf(3);
            icfVar.addSpread(clsArr);
            icfVar.add(jm2.class);
            Class cls2 = Integer.TYPE;
            lu7 lu7VarUntil = y6d.until(0, iChangedParamCount);
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
            Iterator<Integer> it = lu7VarUntil.iterator();
            while (it.hasNext()) {
                ((ut7) it).nextInt();
                arrayList.add(cls2);
            }
            icfVar.addSpread(arrayList.toArray(new Class[0]));
            declaredMethod = cls.getDeclaredMethod(str, (Class[]) icfVar.toArray(new Class[icfVar.size()]));
        } catch (ReflectiveOperationException unused) {
            int iDefaultParamCount = defaultParamCount(clsArr.length);
            try {
                icf icfVar2 = new icf(4);
                icfVar2.addSpread(clsArr);
                icfVar2.add(jm2.class);
                Class cls3 = Integer.TYPE;
                lu7 lu7VarUntil2 = y6d.until(0, iChangedParamCount);
                ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil2, 10));
                Iterator<Integer> it2 = lu7VarUntil2.iterator();
                while (it2.hasNext()) {
                    ((ut7) it2).nextInt();
                    arrayList2.add(cls3);
                }
                icfVar2.addSpread(arrayList2.toArray(new Class[0]));
                Class cls4 = Integer.TYPE;
                lu7 lu7VarUntil3 = y6d.until(0, iDefaultParamCount);
                ArrayList arrayList3 = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil3, 10));
                Iterator<Integer> it3 = lu7VarUntil3.iterator();
                while (it3.hasNext()) {
                    ((ut7) it3).nextInt();
                    arrayList3.add(cls4);
                }
                icfVar2.addSpread(arrayList3.toArray(new Class[0]));
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) icfVar2.toArray(new Class[icfVar2.size()]));
            } catch (ReflectiveOperationException unused2) {
                declaredMethod = null;
            }
        }
        if (declaredMethod != null) {
            al2 al2VarAsComposableMethod = asComposableMethod(declaredMethod);
            t08.checkNotNull(al2VarAsComposableMethod);
            return al2VarAsComposableMethod;
        }
        throw new NoSuchMethodException(cls.getName() + jo7.c + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object getDefaultValue(Class<?> cls) {
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(0.0d);
                }
                return null;
            case 104431:
                if (name.equals("int")) {
                    return 0;
                }
                return null;
            case 3039496:
                if (name.equals("byte")) {
                    return (byte) 0;
                }
                return null;
            case 3052374:
                if (name.equals("char")) {
                    return (char) 0;
                }
                return null;
            case 3327612:
                if (name.equals("long")) {
                    return 0L;
                }
                return null;
            case 64711720:
                if (name.equals(svg.b.f)) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals(svg.b.c)) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                if (name.equals("short")) {
                    return (short) 0;
                }
                return null;
            default:
                return null;
        }
    }
}
