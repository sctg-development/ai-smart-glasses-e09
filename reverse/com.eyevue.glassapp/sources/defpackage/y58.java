package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class y58 {
    public final Constructor<?> a;
    public final int b;
    public final Constructor<?> c;
    public final Method d;
    public final mg5[] e;
    public final mg5[] f;
    public final d58 g;
    public boolean h = false;
    public final boolean i;
    public final String j;
    public final int k;

    public y58(Class<?> cls, Constructor<?> constructor, Constructor<?> constructor2, Method method, mg5[] mg5VarArr, mg5[] mg5VarArr2, d58 d58Var) {
        int i;
        boolean z;
        this.a = constructor;
        this.c = constructor2;
        this.d = method;
        this.e = mg5VarArr;
        this.g = d58Var;
        if (d58Var != null) {
            String strTypeName = d58Var.typeName();
            if (strTypeName.length() != 0) {
                this.j = strTypeName;
            } else {
                this.j = cls.getName();
            }
            i = 0;
            for (te5 te5Var : d58Var.parseFeatures()) {
                i |= te5Var.a;
            }
        } else {
            this.j = cls.getName();
            i = 0;
        }
        this.k = i;
        if (d58Var != null) {
            te5[] features = d58Var.parseFeatures();
            z = false;
            for (te5 te5Var2 : features) {
                if (te5Var2 == te5.SupportArrayToBean) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        this.i = z;
        mg5[] mg5VarArrComputeSortedFields = computeSortedFields(mg5VarArr, mg5VarArr2);
        this.f = Arrays.equals(mg5VarArr, mg5VarArrComputeSortedFields) ? mg5VarArr : mg5VarArrComputeSortedFields;
        this.b = constructor != null ? constructor.getParameterTypes().length : 0;
    }

    public static boolean a(List<mg5> list, mg5 mg5Var, boolean z) {
        if (!z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                mg5 mg5Var2 = list.get(i);
                if (mg5Var2.a.equals(mg5Var.a) && (!mg5Var2.H || mg5Var.H)) {
                    return false;
                }
            }
        }
        list.add(mg5Var);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x02f6 A[PHI: r21 r23 r26 r27 r29 r30 r31
      0x02f6: PHI (r21v7 java.lang.reflect.Method[]) = 
      (r6v13 java.lang.reflect.Method[])
      (r6v13 java.lang.reflect.Method[])
      (r6v13 java.lang.reflect.Method[])
      (r21v9 java.lang.reflect.Method[])
     binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r23v7 java.lang.reflect.Constructor<?>) = 
      (r7v18 java.lang.reflect.Constructor<?>)
      (r7v18 java.lang.reflect.Constructor<?>)
      (r7v18 java.lang.reflect.Constructor<?>)
      (r23v10 java.lang.reflect.Constructor<?>)
     binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r26v6 int) = (r0v24 int), (r0v24 int), (r0v24 int), (r26v8 int) binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r27v6 int) = (r1v37 int), (r1v37 int), (r1v37 int), (r27v8 int) binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r29v2 java.lang.Class<u48>) = (r5v14 java.lang.Class<u48>), (r5v14 java.lang.Class<u48>), (r5v14 java.lang.Class<u48>), (r29v4 java.lang.Class<u48>) binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r30v7 java.lang.Class<d58>) = (r8v13 java.lang.Class<d58>), (r8v13 java.lang.Class<d58>), (r8v13 java.lang.Class<d58>), (r30v9 java.lang.Class<d58>) binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r31v9 java.lang.Class<? super ?>) = 
      (r9v19 java.lang.Class<? super ?>)
      (r9v19 java.lang.Class<? super ?>)
      (r9v19 java.lang.Class<? super ?>)
      (r31v11 java.lang.Class<? super ?>)
     binds: [B:149:0x032d, B:165:0x0382, B:167:0x038c, B:144:0x02b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03da  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:183:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:186:0x0425  */
    /* JADX WARN: Code duplicated, block: B:188:0x042f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0436  */
    /* JADX WARN: Code duplicated, block: B:191:0x0439  */
    /* JADX WARN: Code duplicated, block: B:192:0x043f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0450  */
    /* JADX WARN: Code duplicated, block: B:210:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:212:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:229:0x0507  */
    /* JADX WARN: Code duplicated, block: B:231:0x050b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0635  */
    /* JADX WARN: Code duplicated, block: B:323:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x050e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:287:0x0635, please report this as an issue */
    public static y58 build(Class<?> cls, int i, Type type, boolean z, boolean z2, boolean z3, boolean z4, byc bycVar) {
        Constructor<?> declaredConstructor;
        Constructor<?> constructor;
        Class<Map> cls2;
        Class<Map> cls3;
        String strName;
        int i2;
        int i3;
        boolean z5;
        Class<u48> cls4;
        Class<?> returnType;
        u48 u48Var;
        int i4;
        int iOf;
        String strDecapitalize;
        Field field;
        boolean z6;
        Field field2;
        int i5;
        u48 u48Var2;
        int i6;
        Class<u48> cls5;
        u48 u48Var3;
        int iOrdinal;
        int iOf2;
        Constructor<?> constructor2;
        Method method;
        u48 u48Var4;
        u48 u48Var5;
        Class<?> cls6 = cls;
        ArrayList arrayList = new ArrayList();
        int i7 = i & 1024;
        boolean z7 = true;
        int i8 = 0;
        if (i7 == 0) {
            try {
                declaredConstructor = cls6.getDeclaredConstructor(null);
            } catch (Exception unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null || !cls.isMemberClass() || (i & 8) != 0) {
                constructor = declaredConstructor;
                break;
            }
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            int length = declaredConstructors.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    constructor = declaredConstructor;
                    break;
                }
                Constructor<?> constructor3 = declaredConstructors[i9];
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    constructor = constructor3;
                    break;
                }
                i9++;
            }
        } else {
            constructor = null;
        }
        Method[] methods = z ? null : cls.getMethods();
        Field[] declaredFields = cls.getDeclaredFields();
        Class<d58> cls7 = d58.class;
        if (constructor == null && !cls.isInterface() && i7 == 0) {
            Constructor<?>[] declaredConstructors2 = cls.getDeclaredConstructors();
            int length2 = declaredConstructors2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length2) {
                    constructor2 = null;
                    break;
                }
                Constructor<?> constructor4 = declaredConstructors2[i10];
                if (((s48) constructor4.getAnnotation(s48.class)) != null) {
                    constructor2 = constructor4;
                    break;
                }
                i10++;
            }
            if (constructor2 != null) {
                kvg.setAccessible(cls6, constructor2, i);
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                Type[] genericParameterTypes = z4 ? constructor2.getGenericParameterTypes() : parameterTypes2;
                int i11 = 0;
                while (i11 < parameterTypes2.length) {
                    Annotation[] annotationArr = constructor2.getParameterAnnotations()[i11];
                    int length3 = annotationArr.length;
                    int i12 = i8;
                    while (true) {
                        if (i12 >= length3) {
                            u48Var5 = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i12];
                        if (annotation instanceof u48) {
                            u48Var5 = (u48) annotation;
                            break;
                        }
                        i12++;
                    }
                    if (u48Var5 == null) {
                        throw new t48("illegal json creator");
                    }
                    Class<?> cls8 = parameterTypes2[i11];
                    Type type2 = genericParameterTypes[i11];
                    Field field3 = kvg.getField(cls6, u48Var5.name(), declaredFields);
                    if (field3 != null) {
                        kvg.setAccessible(cls6, field3, i);
                    }
                    a(arrayList, new mg5(u48Var5.name(), cls, cls8, type2, field3, u48Var5.ordinal(), cje.of(u48Var5.serialzeFeatures())), z);
                    i11++;
                    cls7 = cls7;
                    parameterTypes2 = parameterTypes2;
                    declaredFields = declaredFields;
                    i8 = 0;
                }
                Class<d58> cls9 = cls7;
                int size = arrayList.size();
                mg5[] mg5VarArr = new mg5[size];
                arrayList.toArray(mg5VarArr);
                mg5[] mg5VarArr2 = new mg5[size];
                System.arraycopy(mg5VarArr, 0, mg5VarArr2, 0, size);
                Arrays.sort(mg5VarArr2);
                return new y58(cls, null, constructor2, null, mg5VarArr, mg5VarArr2, z2 ? (d58) cls6.getAnnotation(cls9) : null);
            }
            Field[] fieldArr = declaredFields;
            int length4 = methods.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length4) {
                    method = null;
                    break;
                }
                Method method2 = methods[i13];
                if (Modifier.isStatic(method2.getModifiers()) && cls6.isAssignableFrom(method2.getReturnType()) && ((s48) method2.getAnnotation(s48.class)) != null) {
                    method = method2;
                    break;
                }
                i13++;
            }
            if (method == null) {
                throw new t48("default constructor not found. " + cls6);
            }
            kvg.setAccessible(cls6, method, i);
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            Type[] genericParameterTypes2 = z4 ? method.getGenericParameterTypes() : parameterTypes3;
            int i14 = 0;
            while (i14 < parameterTypes3.length) {
                Annotation[] annotationArr2 = method.getParameterAnnotations()[i14];
                int length5 = annotationArr2.length;
                int i15 = 0;
                while (true) {
                    if (i15 >= length5) {
                        u48Var4 = null;
                        break;
                    }
                    Annotation annotation2 = annotationArr2[i15];
                    if (annotation2 instanceof u48) {
                        u48Var4 = (u48) annotation2;
                        break;
                    }
                    i15++;
                }
                if (u48Var4 == null) {
                    throw new t48("illegal json creator");
                }
                Field[] fieldArr2 = fieldArr;
                a(arrayList, new mg5(u48Var4.name(), cls, parameterTypes3[i14], genericParameterTypes2[i14], kvg.getField(cls6, u48Var4.name(), fieldArr2), u48Var4.ordinal(), cje.of(u48Var4.serialzeFeatures())), z);
                i14++;
                parameterTypes3 = parameterTypes3;
                fieldArr = fieldArr2;
            }
            int size2 = arrayList.size();
            mg5[] mg5VarArr3 = new mg5[size2];
            arrayList.toArray(mg5VarArr3);
            mg5[] mg5VarArr4 = new mg5[size2];
            System.arraycopy(mg5VarArr3, 0, mg5VarArr4, 0, size2);
            Arrays.sort(mg5VarArr4);
            return new y58(cls, null, null, method, mg5VarArr3, Arrays.equals(mg5VarArr3, mg5VarArr4) ? mg5VarArr3 : mg5VarArr4, z2 ? (d58) cls6.getAnnotation(cls7) : null);
        }
        Class<d58> cls10 = cls7;
        Field[] fieldArr3 = declaredFields;
        if (constructor != null) {
            kvg.setAccessible(cls6, constructor, i);
        }
        Class<? super Object> cls11 = Object.class;
        Class<u48> cls12 = u48.class;
        int i16 = 4;
        if (!z) {
            int length6 = methods.length;
            int i17 = 0;
            while (i17 < length6) {
                Method method3 = methods[i17];
                String name = method3.getName();
                if (name.length() < i16 || Modifier.isStatic(method3.getModifiers()) || !((returnType = method3.getReturnType()) == Void.TYPE || returnType == method3.getDeclaringClass())) {
                    z5 = true;
                } else {
                    if (method3.getParameterTypes().length == 1 && method3.getDeclaringClass() != cls11) {
                        u48 supperMethodAnnotation = z3 ? (u48) method3.getAnnotation(cls12) : null;
                        if (supperMethodAnnotation == null && z3) {
                            supperMethodAnnotation = kvg.getSupperMethodAnnotation(cls6, method3);
                        }
                        u48 u48Var6 = supperMethodAnnotation;
                        if (u48Var6 == null) {
                            u48Var = null;
                            i4 = 0;
                            iOf = 0;
                        } else if (u48Var6.deserialize()) {
                            int iOrdinal2 = u48Var6.ordinal();
                            iOf = cje.of(u48Var6.serialzeFeatures());
                            if (u48Var6.name().length() != 0) {
                                i17 = i17;
                                length6 = length6;
                                cls12 = cls12;
                                methods = methods;
                                constructor = constructor;
                                cls10 = cls10;
                                cls11 = cls11;
                                a(arrayList, new mg5(u48Var6.name(), method3, null, cls, type, iOrdinal2, iOf, u48Var6, null, z4), z);
                                kvg.setAccessible(cls6, method3, i);
                            } else {
                                u48Var = null;
                                i4 = iOrdinal2;
                            }
                            cls6 = cls6;
                            fieldArr3 = fieldArr3;
                            cls4 = cls12;
                            z5 = true;
                            i17++;
                            cls12 = cls4;
                            methods = methods;
                            constructor = constructor;
                            length6 = length6;
                            cls10 = cls10;
                            cls11 = cls11;
                            fieldArr3 = fieldArr3;
                            i16 = 4;
                            cls6 = cls6;
                            z7 = z5;
                        }
                        if (name.startsWith("set")) {
                            char cCharAt = name.charAt(3);
                            if (Character.isUpperCase(cCharAt)) {
                                if (kvg.a) {
                                    strDecapitalize = kvg.decapitalize(name.substring(3));
                                } else {
                                    strDecapitalize = Character.toLowerCase(name.charAt(3)) + name.substring(4);
                                }
                                field = kvg.getField(cls6, strDecapitalize, fieldArr3);
                                if (field != null && method3.getParameterTypes()[0] == Boolean.TYPE) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("is");
                                    sb.append(Character.toUpperCase(strDecapitalize.charAt(0)));
                                    z6 = true;
                                    sb.append(strDecapitalize.substring(1));
                                    field = kvg.getField(cls6, sb.toString(), fieldArr3);
                                }
                                field2 = field;
                                if (field2 != null) {
                                    cls5 = cls12;
                                    if (z3) {
                                        u48Var3 = (u48) field2.getAnnotation(cls5);
                                    } else {
                                        u48Var3 = u48Var;
                                    }
                                    if (u48Var3 != null) {
                                        iOrdinal = u48Var3.ordinal();
                                        iOf2 = cje.of(u48Var3.serialzeFeatures());
                                        if (u48Var3.name().length() != 0) {
                                            fieldArr3 = fieldArr3;
                                            a(arrayList, new mg5(u48Var3.name(), method3, field2, cls, type, iOrdinal, iOf2, u48Var6, u48Var3, z4), z);
                                            cls6 = cls;
                                            cls4 = cls5;
                                            z5 = z6;
                                        } else {
                                            cls4 = cls5;
                                            boolean z8 = z6;
                                            fieldArr3 = fieldArr3;
                                            i5 = iOrdinal;
                                            if (u48Var6 == null) {
                                                u48Var2 = u48Var3;
                                            } else {
                                                u48Var2 = u48Var6;
                                            }
                                            i6 = iOf2;
                                            z5 = z8;
                                            if (bycVar != 0) {
                                                strDecapitalize = bycVar.translate(strDecapitalize);
                                            }
                                            a(arrayList, new mg5(strDecapitalize, method3, null, cls, type, i5, i6, u48Var2, null, z4), z);
                                            cls6 = cls;
                                            kvg.setAccessible(cls6, method3, i);
                                        }
                                    } else {
                                        cls4 = cls5;
                                    }
                                } else {
                                    cls4 = cls12;
                                }
                                i5 = i4;
                                u48Var2 = u48Var6;
                                z5 = z6;
                                i6 = iOf;
                                if (bycVar != 0) {
                                    strDecapitalize = bycVar.translate(strDecapitalize);
                                }
                                a(arrayList, new mg5(strDecapitalize, method3, null, cls, type, i5, i6, u48Var2, null, z4), z);
                                cls6 = cls;
                                kvg.setAccessible(cls6, method3, i);
                            } else if (cCharAt == '_') {
                                strDecapitalize = name.substring(4);
                            } else if (cCharAt == 'f') {
                                strDecapitalize = name.substring(3);
                            } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                cls6 = cls6;
                                fieldArr3 = fieldArr3;
                                cls4 = cls12;
                                z5 = true;
                            } else {
                                strDecapitalize = kvg.decapitalize(name.substring(3));
                            }
                            field = kvg.getField(cls6, strDecapitalize, fieldArr3);
                            z6 = field != null ? true : true;
                            field2 = field;
                            if (field2 != null) {
                                cls5 = cls12;
                                if (z3) {
                                    u48Var3 = (u48) field2.getAnnotation(cls5);
                                } else {
                                    u48Var3 = u48Var;
                                }
                                if (u48Var3 != null) {
                                    iOrdinal = u48Var3.ordinal();
                                    iOf2 = cje.of(u48Var3.serialzeFeatures());
                                    if (u48Var3.name().length() != 0) {
                                        fieldArr3 = fieldArr3;
                                        a(arrayList, new mg5(u48Var3.name(), method3, field2, cls, type, iOrdinal, iOf2, u48Var6, u48Var3, z4), z);
                                        cls6 = cls;
                                        cls4 = cls5;
                                        z5 = z6;
                                    } else {
                                        cls4 = cls5;
                                        boolean z9 = z6;
                                        fieldArr3 = fieldArr3;
                                        i5 = iOrdinal;
                                        if (u48Var6 == null) {
                                            u48Var2 = u48Var3;
                                        } else {
                                            u48Var2 = u48Var6;
                                        }
                                        i6 = iOf2;
                                        z5 = z9;
                                        if (bycVar != 0) {
                                            strDecapitalize = bycVar.translate(strDecapitalize);
                                        }
                                        a(arrayList, new mg5(strDecapitalize, method3, null, cls, type, i5, i6, u48Var2, null, z4), z);
                                        cls6 = cls;
                                        kvg.setAccessible(cls6, method3, i);
                                    }
                                } else {
                                    cls4 = cls5;
                                }
                            } else {
                                cls4 = cls12;
                            }
                            i5 = i4;
                            u48Var2 = u48Var6;
                            z5 = z6;
                            i6 = iOf;
                            if (bycVar != 0) {
                                strDecapitalize = bycVar.translate(strDecapitalize);
                            }
                            a(arrayList, new mg5(strDecapitalize, method3, null, cls, type, i5, i6, u48Var2, null, z4), z);
                            cls6 = cls;
                            kvg.setAccessible(cls6, method3, i);
                        } else {
                            cls6 = cls6;
                            fieldArr3 = fieldArr3;
                            cls4 = cls12;
                            z5 = true;
                        }
                        i17++;
                        cls12 = cls4;
                        methods = methods;
                        constructor = constructor;
                        length6 = length6;
                        cls10 = cls10;
                        cls11 = cls11;
                        fieldArr3 = fieldArr3;
                        i16 = 4;
                        cls6 = cls6;
                        z7 = z5;
                    }
                    z5 = true;
                }
                cls4 = cls12;
                i17++;
                cls12 = cls4;
                methods = methods;
                constructor = constructor;
                length6 = length6;
                cls10 = cls10;
                cls11 = cls11;
                fieldArr3 = fieldArr3;
                i16 = 4;
                cls6 = cls6;
                z7 = z5;
            }
        }
        Constructor<?> constructor5 = constructor;
        Class<d58> cls13 = cls10;
        Class<? super Object> cls14 = cls11;
        boolean z10 = z7;
        Class<?> cls15 = cls6;
        Field[] fieldArr4 = fieldArr3;
        Class<u48> cls16 = cls12;
        ArrayList<Field> arrayList2 = new ArrayList(fieldArr4.length);
        int length7 = fieldArr4.length;
        int i18 = 0;
        while (true) {
            cls2 = Map.class;
            if (i18 >= length7) {
                break;
            }
            Field field4 = fieldArr4[i18];
            int modifiers = field4.getModifiers();
            if ((modifiers & 8) == 0) {
                if ((modifiers & 16) != 0) {
                    Class<?> type3 = field4.getType();
                    if (cls2.isAssignableFrom(type3) || Collection.class.isAssignableFrom(type3)) {
                        if ((field4.getModifiers() & 1) != 0) {
                            arrayList2.add(field4);
                        }
                    }
                } else if ((field4.getModifiers() & 1) != 0) {
                    arrayList2.add(field4);
                }
            }
            i18++;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        while (superclass != null) {
            Class<? super Object> cls17 = cls14;
            if (superclass == cls17) {
                break;
            }
            for (Field field5 : superclass.getDeclaredFields()) {
                int modifiers2 = field5.getModifiers();
                if ((modifiers2 & 8) == 0) {
                    if ((modifiers2 & 16) != 0) {
                        Class<?> type4 = field5.getType();
                        if (cls2.isAssignableFrom(type4) || Collection.class.isAssignableFrom(type4)) {
                            if ((modifiers2 & 1) != 0) {
                                arrayList2.add(field5);
                            }
                        }
                    } else if ((modifiers2 & 1) != 0) {
                        arrayList2.add(field5);
                    }
                }
            }
            superclass = superclass.getSuperclass();
            cls14 = cls17;
        }
        for (Field field6 : arrayList2) {
            String name2 = field6.getName();
            int size3 = arrayList.size();
            boolean z11 = false;
            for (int i19 = 0; i19 < size3; i19++) {
                if (((mg5) arrayList.get(i19)).a.equals(name2)) {
                    z11 = z10;
                }
            }
            if (!z11) {
                u48 u48Var7 = z3 ? (u48) field6.getAnnotation(cls16) : null;
                if (u48Var7 != null) {
                    int iOrdinal3 = u48Var7.ordinal();
                    int iOf3 = cje.of(u48Var7.serialzeFeatures());
                    if (u48Var7.name().length() != 0) {
                        name2 = u48Var7.name();
                    }
                    i2 = iOrdinal3;
                    i3 = iOf3;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                if (bycVar != 0) {
                    name2 = bycVar.translate(name2);
                }
                kvg.setAccessible(cls15, field6, i);
                a(arrayList, new mg5(name2, null, field6, cls, type, i2, i3, null, u48Var7, z4), z);
                cls15 = cls;
                cls2 = cls2;
            }
        }
        Class<Map> cls18 = cls2;
        if (!z) {
            Method[] methods2 = cls.getMethods();
            int length8 = methods2.length;
            int i20 = 0;
            while (i20 < length8) {
                Method method4 = methods2[i20];
                String name3 = method4.getName();
                if (name3.length() >= 4 && !Modifier.isStatic(method4.getModifiers()) && name3.startsWith("get") && Character.isUpperCase(name3.charAt(3)) && method4.getParameterTypes().length == 0) {
                    Class<?> returnType2 = method4.getReturnType();
                    Class<Map> cls19 = cls18;
                    if (Collection.class.isAssignableFrom(returnType2) || cls19.isAssignableFrom(returnType2)) {
                        u48 u48Var8 = z3 ? (u48) method4.getAnnotation(cls16) : null;
                        if (u48Var8 != null) {
                            strName = u48Var8.name();
                            if (strName.length() <= 0) {
                                strName = Character.toLowerCase(name3.charAt(3)) + name3.substring(4);
                            }
                        } else {
                            strName = Character.toLowerCase(name3.charAt(3)) + name3.substring(4);
                        }
                        cls3 = cls19;
                        a(arrayList, new mg5(strName, method4, null, cls, type, 0, 0, u48Var8, null, z4), z);
                        kvg.setAccessible(cls, method4, i);
                    } else {
                        cls3 = cls19;
                    }
                } else {
                    cls3 = cls18;
                }
                i20++;
                length8 = length8;
                methods2 = methods2;
                cls18 = cls3;
            }
        }
        int size4 = arrayList.size();
        mg5[] mg5VarArr5 = new mg5[size4];
        arrayList.toArray(mg5VarArr5);
        mg5[] mg5VarArr6 = new mg5[size4];
        System.arraycopy(mg5VarArr5, 0, mg5VarArr6, 0, size4);
        Arrays.sort(mg5VarArr6);
        return new y58(cls, constructor5, null, null, mg5VarArr5, mg5VarArr6, z2 ? (d58) cls.getAnnotation(cls13) : null);
    }

    private mg5[] computeSortedFields(mg5[] mg5VarArr, mg5[] mg5VarArr2) {
        String[] strArrOrders;
        d58 d58Var = this.g;
        if (d58Var != null && (strArrOrders = d58Var.orders()) != null && strArrOrders.length != 0) {
            for (String str : strArrOrders) {
                for (mg5 mg5Var : mg5VarArr2) {
                    if (mg5Var.a.equals(str)) {
                    }
                }
                return mg5VarArr2;
            }
            if (strArrOrders.length == mg5VarArr.length) {
                for (int i = 0; i < strArrOrders.length; i++) {
                    if (!mg5VarArr2[i].a.equals(strArrOrders[i])) {
                        mg5[] mg5VarArr3 = new mg5[mg5VarArr2.length];
                        for (int i2 = 0; i2 < strArrOrders.length; i2++) {
                            for (int i3 = 0; i3 < mg5VarArr2.length; i3++) {
                                if (mg5VarArr2[i3].a.equals(strArrOrders[i2])) {
                                    mg5VarArr3[i2] = mg5VarArr2[i3];
                                    break;
                                }
                            }
                        }
                        this.h = true;
                        return mg5VarArr3;
                    }
                }
                return mg5VarArr2;
            }
            int length = mg5VarArr2.length;
            mg5[] mg5VarArr4 = new mg5[length];
            for (int i4 = 0; i4 < strArrOrders.length; i4++) {
                for (int i5 = 0; i5 < mg5VarArr2.length; i5++) {
                    if (mg5VarArr2[i5].a.equals(strArrOrders[i4])) {
                        mg5VarArr4[i4] = mg5VarArr2[i5];
                        break;
                    }
                }
            }
            int length2 = strArrOrders.length;
            for (int i6 = 0; i6 < mg5VarArr2.length; i6++) {
                int i7 = 0;
                while (true) {
                    if (i7 >= length || i7 >= length2) {
                        mg5VarArr4[length2] = mg5VarArr2[i6];
                        length2++;
                        break;
                    }
                    if (mg5VarArr4[i6].equals(mg5VarArr2[i7])) {
                        break;
                    }
                    i7++;
                }
            }
            this.h = true;
        }
        return mg5VarArr2;
    }
}
