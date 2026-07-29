package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nExceptionsConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1#2:113\n11102#3:114\n11437#3,3:115\n12671#3,3:132\n1971#4,14:118\n*S KotlinDebug\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n*L\n41#1:114\n41#1:115,3\n78#1:132,3\n59#1:118,14\n*E\n"})
public final class nz4 {
    public static final int a = fieldsCountOrDefault(Throwable.class, -1);

    @dza
    public static final a93 b;

    public static final class a implements gm6 {
        public static final a a = new a();

        @Override // defpackage.gm6
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    static {
        a93 a93Var;
        try {
            a93Var = se5.getANDROID_DETECTED() ? cph.a : hz1.a;
        } catch (Throwable unused) {
            a93Var = cph.a;
        }
        b = a93Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> gm6<Throwable, Throwable> createConstructor(Class<E> cls) {
        Object next;
        gm6<Throwable, Throwable> gm6Var;
        zvb zvbVar;
        a aVar = a.a;
        if (a != fieldsCountOrDefault(cls, 0)) {
            return aVar;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        ArrayList arrayList = new ArrayList(constructors.length);
        int length = constructors.length;
        int i = 0;
        while (true) {
            next = null;
            if (i >= length) {
                break;
            }
            final Constructor<?> constructor = constructors[i];
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                zvbVar = rtg.to(safeCtor(new gm6() { // from class: mz4
                    @Override // defpackage.gm6
                    public final Object invoke(Object obj) {
                        return nz4.createConstructor$lambda$7$lambda$6(constructor, (Throwable) obj);
                    }
                }), 0);
            } else if (length2 == 1) {
                Class<?> cls2 = parameterTypes[0];
                if (t08.areEqual(cls2, String.class)) {
                    zvbVar = rtg.to(safeCtor(new gm6() { // from class: kz4
                        @Override // defpackage.gm6
                        public final Object invoke(Object obj) {
                            return nz4.createConstructor$lambda$7$lambda$3(constructor, (Throwable) obj);
                        }
                    }), 2);
                } else {
                    zvbVar = t08.areEqual(cls2, Throwable.class) ? rtg.to(safeCtor(new gm6() { // from class: lz4
                        @Override // defpackage.gm6
                        public final Object invoke(Object obj) {
                            return nz4.createConstructor$lambda$7$lambda$4(constructor, (Throwable) obj);
                        }
                    }), 1) : rtg.to(null, -1);
                }
            } else if (length2 != 2) {
                zvbVar = rtg.to(null, -1);
            } else {
                zvbVar = (t08.areEqual(parameterTypes[0], String.class) && t08.areEqual(parameterTypes[1], Throwable.class)) ? rtg.to(safeCtor(new gm6() { // from class: jz4
                    @Override // defpackage.gm6
                    public final Object invoke(Object obj) {
                        return nz4.createConstructor$lambda$7$lambda$1(constructor, (Throwable) obj);
                    }
                }), 3) : rtg.to(null, -1);
            }
            arrayList.add(zvbVar);
            i++;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((zvb) next).getSecond()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((zvb) next2).getSecond()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        zvb zvbVar2 = (zvb) next;
        return (zvbVar2 == null || (gm6Var = (gm6) zvbVar2.getFirst()) == null) ? aVar : gm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable createConstructor$lambda$7$lambda$1(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage(), th);
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable createConstructor$lambda$7$lambda$3(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage());
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable createConstructor$lambda$7$lambda$4(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th);
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable createConstructor$lambda$7$lambda$6(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(null);
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    public static /* synthetic */ int f(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return fieldsCount(cls, i);
    }

    private static final int fieldsCount(Class<?> cls, int i) {
        do {
            int i2 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    private static final int fieldsCountOrDefault(Class<?> cls, int i) {
        Object objM3125constructorimpl;
        pa8.getKotlinClass(cls);
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(Integer.valueOf(f(cls, 0, 1, null)));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = numValueOf;
        }
        return ((Number) objM3125constructorimpl).intValue();
    }

    private static final gm6<Throwable, Throwable> safeCtor(final gm6<? super Throwable, ? extends Throwable> gm6Var) {
        return new gm6() { // from class: iz4
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return nz4.safeCtor$lambda$9(gm6Var, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable safeCtor$lambda$9(gm6 gm6Var, Throwable th) {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            Throwable th2 = (Throwable) gm6Var.invoke(th);
            if (!t08.areEqual(th.getMessage(), th2.getMessage()) && !t08.areEqual(th2.getMessage(), th.toString())) {
                th2 = null;
            }
            objM3125constructorimpl = lpd.m3125constructorimpl(th2);
        } catch (Throwable th3) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th3));
        }
        return (Throwable) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public static final <E extends Throwable> E tryCopyException(@dza E e) {
        Object objM3125constructorimpl;
        if (!(e instanceof b03)) {
            return (E) b.get(e.getClass()).invoke(e);
        }
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(((b03) e).createCopy());
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = null;
        }
        return (E) objM3125constructorimpl;
    }
}
