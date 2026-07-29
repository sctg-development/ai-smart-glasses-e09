package defpackage;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public class kvg {
    public static boolean a = false;
    public static boolean b = true;
    public static ConcurrentMap<String, Class<?>> c;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        c = concurrentHashMap;
        concurrentHashMap.put("byte", Byte.TYPE);
        c.put("short", Short.TYPE);
        c.put("int", Integer.TYPE);
        c.put("long", Long.TYPE);
        c.put(svg.b.c, Float.TYPE);
        c.put("double", Double.TYPE);
        c.put(svg.b.f, Boolean.TYPE);
        c.put("char", Character.TYPE);
        c.put("[byte", byte[].class);
        c.put("[short", short[].class);
        c.put("[int", int[].class);
        c.put("[long", long[].class);
        c.put("[float", float[].class);
        c.put("[double", double[].class);
        c.put("[boolean", boolean[].class);
        c.put("[char", char[].class);
        c.put(HashMap.class.getName(), HashMap.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T cast(Object obj, Class<T> cls, a1c a1cVar) {
        Object obj2;
        if (obj == 0) {
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        }
        if (cls == obj.getClass()) {
            return obj;
        }
        if (obj instanceof Map) {
            if (cls == Map.class) {
                return obj;
            }
            Map map = (Map) obj;
            return (cls != Object.class || map.containsKey(p48.c)) ? (T) castToJavaBean(map, cls, a1cVar) : obj;
        }
        if (cls.isArray()) {
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                T t = (T) Array.newInstance(cls.getComponentType(), collection.size());
                Iterator it = collection.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Array.set(t, i, cast(it.next(), (Class) cls.getComponentType(), a1cVar));
                    i++;
                }
                return t;
            }
            if (cls == byte[].class) {
                return (T) castToBytes(obj);
            }
        }
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return (T) castToBoolean(obj);
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return (T) castToByte(obj);
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return (T) castToShort(obj);
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return (T) castToInt(obj);
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return (T) castToLong(obj);
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return (T) castToFloat(obj);
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return (T) castToDouble(obj);
        }
        if (cls == String.class) {
            return (T) castToString(obj);
        }
        if (cls == BigDecimal.class) {
            return (T) castToBigDecimal(obj);
        }
        if (cls == BigInteger.class) {
            return (T) castToBigInteger(obj);
        }
        if (cls == Date.class) {
            return (T) castToDate(obj);
        }
        if (cls.isEnum()) {
            return (T) castToEnum(obj, cls, a1cVar);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            Date dateCastToDate = castToDate(obj);
            if (cls == Calendar.class) {
                obj2 = (T) Calendar.getInstance(p48.a, p48.b);
            } else {
                try {
                    obj2 = (T) ((Calendar) cls.newInstance());
                } catch (Exception e) {
                    throw new t48("can not cast to : " + cls.getName(), e);
                }
            }
            ((Calendar) obj2).setTime(dateCastToDate);
            return (T) obj2;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            if (cls == Currency.class) {
                return (T) Currency.getInstance(str);
            }
        }
        throw new t48("can not cast to : " + cls.getName());
    }

    public static final BigDecimal castToBigDecimal(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return new BigDecimal(string);
    }

    public static final BigInteger castToBigInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return new BigInteger(string);
    }

    public static final Boolean castToBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str) || u33.l.equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new t48("can not cast to int, value : " + obj);
    }

    public static final Byte castToByte(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to byte, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    public static final byte[] castToBytes(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return v48.decodeFast((String) obj);
        }
        throw new t48("can not cast to int, value : " + obj);
    }

    public static final Character castToChar(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to byte, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new t48("can not cast to byte, value : " + obj);
    }

    public static final Date castToDate(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        long jLongValue = obj instanceof Number ? ((Number) obj).longValue() : -1L;
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.indexOf(45) != -1) {
                if (str2.length() == p48.e.length()) {
                    str = p48.e;
                } else if (str2.length() == 10) {
                    str = "yyyy-MM-dd";
                } else {
                    str = str2.length() == 19 ? "yyyy-MM-dd HH:mm:ss" : "yyyy-MM-dd HH:mm:ss.SSS";
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, p48.b);
                simpleDateFormat.setTimeZone(p48.a);
                try {
                    return simpleDateFormat.parse(str2);
                } catch (ParseException unused) {
                    throw new t48("can not cast to Date, value : " + str2);
                }
            }
            if (str2.length() == 0 || "null".equals(str2)) {
                return null;
            }
            jLongValue = Long.parseLong(str2);
        }
        if (jLongValue >= 0) {
            return new Date(jLongValue);
        }
        throw new t48("can not cast to Date, value : " + obj);
    }

    public static final Double castToDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to double, value : " + obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(string));
    }

    public static final <T> T castToEnum(Object obj, Class<T> cls, a1c a1cVar) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(cls, str);
            }
            if (obj instanceof Number) {
                int iIntValue = ((Number) obj).intValue();
                T[] enumConstants = cls.getEnumConstants();
                if (iIntValue < enumConstants.length) {
                    return enumConstants[iIntValue];
                }
            }
            throw new t48("can not cast to : " + cls.getName());
        } catch (Exception e) {
            throw new t48("can not cast to : " + cls.getName(), e);
        }
    }

    public static final Float castToFloat(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to float, value : " + obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(string));
    }

    public static final Integer castToInt(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to int, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    public static final <T> T castToJavaBean(Object obj, Class<T> cls) {
        return (T) cast(obj, (Class) cls, a1c.e);
    }

    public static final Long castToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                v48 v48Var = new v48(str);
                Calendar calendar = v48Var.scanISO8601DateIfMatch(false) ? v48Var.getCalendar() : null;
                v48Var.close();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        throw new t48("can not cast to long, value : " + obj);
    }

    public static final Short castToShort(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            throw new t48("can not cast to short, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    public static final String castToString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:215:0x046f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0474 A[LOOP:6: B:216:0x0472->B:217:0x0474, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:218:0x0482  */
    /* JADX WARN: Code duplicated, block: B:221:0x0490 A[LOOP:7: B:219:0x048a->B:221:0x0490, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:223:0x049c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fb A[PHI: r12 r24 r25 r28 r29 r30 r31
      0x00fb: PHI (r12v14 java.util.LinkedHashMap) = 
      (r10v4 java.util.LinkedHashMap)
      (r10v4 java.util.LinkedHashMap)
      (r10v4 java.util.LinkedHashMap)
      (r10v4 java.util.LinkedHashMap)
      (r10v4 java.util.LinkedHashMap)
      (r12v17 java.util.LinkedHashMap)
     binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r24v5 int) = (r4v17 int), (r4v17 int), (r4v17 int), (r4v17 int), (r4v17 int), (r24v8 int) binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r25v5 java.lang.reflect.Method[]) = 
      (r6v5 java.lang.reflect.Method[])
      (r6v5 java.lang.reflect.Method[])
      (r6v5 java.lang.reflect.Method[])
      (r6v5 java.lang.reflect.Method[])
      (r6v5 java.lang.reflect.Method[])
      (r25v8 java.lang.reflect.Method[])
     binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r28v5 int) = (r5v7 int), (r5v7 int), (r5v7 int), (r5v7 int), (r5v7 int), (r28v7 int) binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r29v2 java.lang.Class<u48>) = 
      (r7v9 java.lang.Class<u48>)
      (r7v9 java.lang.Class<u48>)
      (r7v9 java.lang.Class<u48>)
      (r7v9 java.lang.Class<u48>)
      (r7v9 java.lang.Class<u48>)
      (r29v4 java.lang.Class<u48>)
     binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r30v8 java.lang.Class<? super ?>) = 
      (r8v4 java.lang.Class<? super ?>)
      (r8v4 java.lang.Class<? super ?>)
      (r8v4 java.lang.Class<? super ?>)
      (r8v4 java.lang.Class<? super ?>)
      (r8v4 java.lang.Class<? super ?>)
      (r30v10 java.lang.Class<? super ?>)
     binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r31v2 java.lang.reflect.Field[]) = 
      (r9v5 java.lang.reflect.Field[])
      (r9v5 java.lang.reflect.Field[])
      (r9v5 java.lang.reflect.Field[])
      (r9v5 java.lang.reflect.Field[])
      (r9v5 java.lang.reflect.Field[])
      (r31v4 java.lang.reflect.Field[])
     binds: [B:47:0x0133, B:49:0x013b, B:62:0x0184, B:64:0x018e, B:67:0x019c, B:40:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0256  */
    /* JADX WARN: Instruction removed from duplicated block: B:215:0x046f, please report this as an issue */
    public static List<mg5> computeGetters(Class<?> cls, int i, boolean z, d58 d58Var, Map<String, String> map, boolean z2, boolean z3, boolean z4, byc bycVar) {
        String[] strArrOrders;
        boolean z5;
        Iterator it;
        int i2;
        int i3;
        int i4;
        Class<u48> cls2;
        Field[] fieldArr;
        LinkedHashMap linkedHashMap;
        int iOrdinal;
        int iOf;
        Class<u48> cls3;
        Field[] fieldArr2;
        String strSubstring;
        u48 u48Var;
        int i5;
        int i6;
        String strDecapitalize;
        int i7;
        int i8;
        u48 u48Var2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Field[] declaredFields = cls.getDeclaredFields();
        Class<? super Object> cls4 = Object.class;
        Class<u48> cls5 = u48.class;
        if (!z) {
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i9 = 0;
            while (i9 < length) {
                Method method = methods[i9];
                String name = method.getName();
                if ((method.getModifiers() & 8) != 0 || method.getReturnType().equals(Void.TYPE) || method.getParameterTypes().length != 0 || method.getReturnType() == ClassLoader.class || method.getDeclaringClass() == cls4 || (name.equals("getMetaClass") && method.getReturnType().getName().equals("groovy.lang.MetaClass"))) {
                    i9 = i9;
                    length = length;
                    methods = methods;
                    cls2 = cls5;
                    cls4 = cls4;
                    fieldArr = declaredFields;
                    linkedHashMap = linkedHashMap2;
                } else {
                    u48 supperMethodAnnotation = z3 ? (u48) method.getAnnotation(cls5) : null;
                    if (supperMethodAnnotation == null && z3) {
                        supperMethodAnnotation = getSupperMethodAnnotation(cls, method);
                    }
                    u48 u48Var3 = supperMethodAnnotation;
                    if (u48Var3 != null) {
                        if (u48Var3.serialize()) {
                            iOrdinal = u48Var3.ordinal();
                            iOf = cje.of(u48Var3.serialzeFeatures());
                            if (u48Var3.name().length() != 0) {
                                String strName = u48Var3.name();
                                if (map == null || (strName = map.get(strName)) != null) {
                                    String str = strName;
                                    setAccessible(cls, method, i);
                                    i9 = i9;
                                    length = length;
                                    methods = methods;
                                    cls5 = cls5;
                                    cls4 = cls4;
                                    declaredFields = declaredFields;
                                    linkedHashMap2 = linkedHashMap2;
                                    linkedHashMap2.put(str, new mg5(str, method, null, cls, null, iOrdinal, iOf, u48Var3, null, true));
                                }
                            }
                            linkedHashMap = linkedHashMap2;
                            cls2 = cls5;
                            fieldArr = declaredFields;
                        }
                        i9 = i9;
                        length = length;
                        methods = methods;
                        cls2 = cls5;
                        cls4 = cls4;
                        fieldArr = declaredFields;
                        linkedHashMap = linkedHashMap2;
                    } else {
                        iOrdinal = 0;
                        iOf = 0;
                    }
                    if (!name.startsWith("get")) {
                        linkedHashMap2 = linkedHashMap2;
                        cls3 = cls5;
                        fieldArr2 = declaredFields;
                    } else if (name.length() < 4 || name.equals("getClass")) {
                        linkedHashMap = linkedHashMap2;
                        cls2 = cls5;
                        fieldArr = declaredFields;
                    } else {
                        char cCharAt = name.charAt(3);
                        if (Character.isUpperCase(cCharAt)) {
                            strDecapitalize = a ? decapitalize(name.substring(3)) : Character.toLowerCase(name.charAt(3)) + name.substring(4);
                        } else if (cCharAt == '_') {
                            strDecapitalize = name.substring(4);
                        } else if (cCharAt == 'f') {
                            strDecapitalize = name.substring(3);
                        } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                            linkedHashMap = linkedHashMap2;
                            cls2 = cls5;
                            fieldArr = declaredFields;
                        } else {
                            strDecapitalize = decapitalize(name.substring(3));
                        }
                        if (isJSONTypeIgnore(cls, d58Var, strDecapitalize)) {
                            linkedHashMap = linkedHashMap2;
                            cls2 = cls5;
                            fieldArr = declaredFields;
                        } else {
                            Field[] fieldArr3 = declaredFields;
                            Field field = getField(cls, strDecapitalize, fieldArr3);
                            Class<u48> cls6 = cls5;
                            if (field != null) {
                                u48 u48Var4 = z3 ? (u48) field.getAnnotation(cls6) : null;
                                if (u48Var4 != null) {
                                    if (u48Var4.serialize()) {
                                        iOrdinal = u48Var4.ordinal();
                                        iOf = cje.of(u48Var4.serialzeFeatures());
                                        if (u48Var4.name().length() != 0) {
                                            strDecapitalize = u48Var4.name();
                                            if (map == null || (strDecapitalize = map.get(strDecapitalize)) != null) {
                                            }
                                        }
                                    }
                                    cls2 = cls6;
                                    linkedHashMap = linkedHashMap2;
                                    fieldArr = fieldArr3;
                                }
                                i7 = iOf;
                                i8 = iOrdinal;
                                u48Var2 = u48Var4;
                            } else {
                                i7 = iOf;
                                i8 = iOrdinal;
                                u48Var2 = null;
                            }
                            if (bycVar != 0) {
                                strDecapitalize = bycVar.translate(strDecapitalize);
                            }
                            if (map == null || (strDecapitalize = map.get(strDecapitalize)) != null) {
                                String str2 = strDecapitalize;
                                setAccessible(cls, method, i);
                                cls3 = cls6;
                                fieldArr2 = fieldArr3;
                                linkedHashMap2 = linkedHashMap2;
                                linkedHashMap2.put(str2, new mg5(str2, method, field, cls, null, i8, i7, u48Var3, u48Var2, z4));
                                iOrdinal = i8;
                                iOf = i7;
                            } else {
                                cls2 = cls6;
                                linkedHashMap = linkedHashMap2;
                                fieldArr = fieldArr3;
                            }
                        }
                    }
                    if (!name.startsWith("is") || name.length() < 3) {
                        linkedHashMap = linkedHashMap2;
                        cls2 = cls3;
                        fieldArr = fieldArr2;
                    } else {
                        char cCharAt2 = name.charAt(2);
                        if (Character.isUpperCase(cCharAt2)) {
                            strSubstring = a ? decapitalize(name.substring(2)) : Character.toLowerCase(name.charAt(2)) + name.substring(3);
                        } else if (cCharAt2 == '_') {
                            strSubstring = name.substring(3);
                        } else if (cCharAt2 == 'f') {
                            strSubstring = name.substring(2);
                        } else {
                            linkedHashMap = linkedHashMap2;
                            cls2 = cls3;
                            fieldArr = fieldArr2;
                        }
                        fieldArr = fieldArr2;
                        Field field2 = getField(cls, strSubstring, fieldArr);
                        Field field3 = field2 == null ? getField(cls, name, fieldArr) : field2;
                        cls2 = cls3;
                        if (field3 != null) {
                            u48 u48Var5 = z3 ? (u48) field3.getAnnotation(cls2) : null;
                            if (u48Var5 == null) {
                                u48Var = u48Var5;
                            } else if (u48Var5.serialize()) {
                                int iOrdinal2 = u48Var5.ordinal();
                                int iOf2 = cje.of(u48Var5.serialzeFeatures());
                                if (u48Var5.name().length() != 0) {
                                    strSubstring = u48Var5.name();
                                    if (map == null || (strSubstring = map.get(strSubstring)) != null) {
                                    }
                                }
                                u48Var = u48Var5;
                                i5 = iOrdinal2;
                                i6 = iOf2;
                                if (bycVar != 0) {
                                    strSubstring = bycVar.translate(strSubstring);
                                }
                                if (map != null || (strSubstring = map.get(strSubstring)) != null) {
                                    String str3 = strSubstring;
                                    setAccessible(cls, field3, i);
                                    setAccessible(cls, method, i);
                                    linkedHashMap = linkedHashMap2;
                                    linkedHashMap.put(str3, new mg5(str3, method, field3, cls, null, i5, i6, u48Var3, u48Var, z4));
                                }
                            }
                            linkedHashMap = linkedHashMap2;
                        } else {
                            u48Var = null;
                        }
                        i5 = iOrdinal;
                        i6 = iOf;
                        if (bycVar != 0) {
                            strSubstring = bycVar.translate(strSubstring);
                        }
                        if (map != null) {
                        }
                        String str4 = strSubstring;
                        setAccessible(cls, field3, i);
                        setAccessible(cls, method, i);
                        linkedHashMap = linkedHashMap2;
                        linkedHashMap.put(str4, new mg5(str4, method, field3, cls, null, i5, i6, u48Var3, u48Var, z4));
                    }
                }
                i9++;
                declaredFields = fieldArr;
                cls5 = cls2;
                linkedHashMap2 = linkedHashMap;
                methods = methods;
                length = length;
                cls4 = cls4;
            }
        }
        Class<u48> cls7 = cls5;
        Class<? super Object> cls8 = cls4;
        Field[] fieldArr4 = declaredFields;
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        ArrayList arrayList = new ArrayList(fieldArr4.length);
        for (Field field4 : fieldArr4) {
            if ((field4.getModifiers() & 8) == 0 && !field4.getName().equals("this$0") && (field4.getModifiers() & 1) != 0) {
                arrayList.add(field4);
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        while (superclass != null) {
            Class<? super Object> cls9 = cls8;
            if (superclass == cls9) {
                break;
            }
            for (Field field5 : superclass.getDeclaredFields()) {
                if ((field5.getModifiers() & 8) == 0 && (field5.getModifiers() & 1) != 0) {
                    arrayList.add(field5);
                }
            }
            superclass = superclass.getSuperclass();
            cls8 = cls9;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Field field6 = (Field) it2.next();
            u48 u48Var6 = z3 ? (u48) field6.getAnnotation(cls7) : null;
            String name2 = field6.getName();
            if (u48Var6 == null) {
                i3 = 0;
                i4 = 0;
            } else if (u48Var6.serialize()) {
                int iOrdinal3 = u48Var6.ordinal();
                int iOf3 = cje.of(u48Var6.serialzeFeatures());
                if (u48Var6.name().length() != 0) {
                    name2 = u48Var6.name();
                }
                i3 = iOrdinal3;
                i4 = iOf3;
            }
            if (map == null || (name2 = map.get(name2)) != null) {
                if (bycVar != null) {
                    name2 = bycVar.translate(name2);
                }
                String str5 = name2;
                if (!linkedHashMap3.containsKey(str5)) {
                    setAccessible(cls, field6, i);
                    linkedHashMap3.put(str5, new mg5(str5, null, field6, cls, null, i3, i4, null, u48Var6, z4));
                }
                it2 = it2;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (d58Var != null) {
            strArrOrders = d58Var.orders();
            if (strArrOrders != null && strArrOrders.length == linkedHashMap3.size()) {
                int length2 = strArrOrders.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        z5 = true;
                        break;
                    }
                    if (linkedHashMap3.containsKey(strArrOrders[i10])) {
                        i10++;
                    }
                }
            }
            if (z5) {
                for (String str6 : strArrOrders) {
                    arrayList2.add((mg5) linkedHashMap3.get(str6));
                }
            } else {
                it = linkedHashMap3.values().iterator();
                while (it.hasNext()) {
                    arrayList2.add((mg5) it.next());
                }
                if (z2) {
                    Collections.sort(arrayList2);
                }
            }
            return arrayList2;
        }
        strArrOrders = null;
        z5 = false;
        if (z5) {
            while (i2 < r2) {
                arrayList2.add((mg5) linkedHashMap3.get(str6));
            }
        } else {
            it = linkedHashMap3.values().iterator();
            while (it.hasNext()) {
                arrayList2.add((mg5) it.next());
            }
            if (z2) {
                Collections.sort(arrayList2);
            }
        }
        return arrayList2;
    }

    public static String decapitalize(String str) {
        if (str == null || str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static Class<?> getClass(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getClass(((ParameterizedType) type).getRawType());
        }
        return type instanceof TypeVariable ? (Class) ((TypeVariable) type).getBounds()[0] : Object.class;
    }

    public static Field getField(Class<?> cls, String str, Field[] fieldArr) {
        Field field0 = getField0(cls, str, fieldArr);
        if (field0 == null) {
            field0 = getField0(cls, j43.m + str, fieldArr);
        }
        if (field0 == null) {
            field0 = getField0(cls, "m_" + str, fieldArr);
        }
        if (field0 != null) {
            return field0;
        }
        return getField0(cls, "m" + str.substring(0, 1).toUpperCase() + str.substring(1), fieldArr);
    }

    private static Field getField0(Class<?> cls, String str, Field[] fieldArr) {
        for (Field field : fieldArr) {
            if (str.equals(field.getName())) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        return getField(superclass, str, superclass.getDeclaredFields());
    }

    public static Type getGenericParamType(Type type) {
        return type instanceof Class ? getGenericParamType(((Class) type).getGenericSuperclass()) : type;
    }

    public static u48 getSupperMethodAnnotation(Class<?> cls, Method method) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Method method2 : cls2.getMethods()) {
                if (method2.getName().equals(method.getName())) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes.length == parameterTypes2.length) {
                        int i = 0;
                        while (true) {
                            if (i >= parameterTypes.length) {
                                u48 u48Var = (u48) method2.getAnnotation(u48.class);
                                if (u48Var == null) {
                                    break;
                                }
                                return u48Var;
                            }
                            if (!parameterTypes[i].equals(parameterTypes2[i])) {
                                break;
                            }
                            i++;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= parameterTypes3.length) {
                            u48 u48Var2 = (u48) method3.getAnnotation(u48.class);
                            if (u48Var2 == null) {
                                break;
                            }
                            return u48Var2;
                        }
                        if (!parameterTypes4[i2].equals(parameterTypes3[i2])) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return null;
    }

    public static boolean isGenericParamType(Type type) {
        if (type instanceof ParameterizedType) {
            return true;
        }
        if (!(type instanceof Class)) {
            return false;
        }
        Type genericSuperclass = ((Class) type).getGenericSuperclass();
        return genericSuperclass != Object.class && isGenericParamType(genericSuperclass);
    }

    private static boolean isJSONTypeIgnore(Class<?> cls, d58 d58Var, String str) {
        if (d58Var != null && d58Var.ignores() != null) {
            for (String str2 : d58Var.ignores()) {
                if (str.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == Object.class || superclass == null || !isJSONTypeIgnore(superclass, (d58) superclass.getAnnotation(d58.class), str)) ? false : true;
    }

    public static Class<?> loadClass(String str, ClassLoader classLoader) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Class<?> cls = c.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.charAt(0) == '[') {
            return Array.newInstance(loadClass(str.substring(1), classLoader), 0).getClass();
        }
        if (str.startsWith("L") && str.endsWith(";")) {
            return loadClass(str.substring(1, str.length() - 1), classLoader);
        }
        if (classLoader != null) {
            try {
                cls = classLoader.loadClass(str);
                c.put(str, cls);
                return cls;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                cls = contextClassLoader.loadClass(str);
                c.put(str, cls);
                return cls;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            cls = Class.forName(str);
            c.put(str, cls);
            return cls;
        } catch (Exception e3) {
            e3.printStackTrace();
            return cls;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean setAccessible(Class<?> cls, Member member, int i) {
        if (member != 0 && b) {
            Class<? super Object> superclass = cls.getSuperclass();
            if ((superclass == null || superclass == Object.class) && (member.getModifiers() & 1) != 0 && (i & 1) != 0) {
                return false;
            }
            try {
                ((AccessibleObject) member).setAccessible(true);
                return true;
            } catch (AccessControlException unused) {
                b = false;
            }
        }
        return false;
    }

    public static final <T> T castToJavaBean(Map<String, Object> map, Class<T> cls, a1c a1cVar) {
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                return (T) new StackTraceElement(str, str2, str3, number == null ? 0 : number.intValue());
            }
            Object obj = map.get(p48.c);
            if (obj instanceof String) {
                String str4 = (String) obj;
                Class<?> clsLoadClass = loadClass(str4, null);
                if (clsLoadClass == null) {
                    throw new ClassNotFoundException(str4 + " not found");
                }
                if (!clsLoadClass.equals(cls)) {
                    return (T) castToJavaBean(map, clsLoadClass, a1cVar);
                }
            }
            if (cls.isInterface()) {
                return (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, map instanceof w48 ? (w48) map : new w48(map));
            }
            if (a1cVar == null) {
                a1cVar = a1c.e;
            }
            y2b deserializer = a1cVar.getDeserializer(cls);
            x58 x58Var = deserializer instanceof x58 ? (x58) deserializer : null;
            if (x58Var != null) {
                return (T) x58Var.createInstance(map, a1cVar);
            }
            throw new t48("can not get javaBeanDeserializer");
        } catch (Exception e) {
            throw new t48(e.getMessage(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T cast(Object obj, Type type, a1c a1cVar) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) cast(obj, (Class) type, a1cVar);
        }
        if (type instanceof ParameterizedType) {
            return (T) cast(obj, (ParameterizedType) type, a1cVar);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new t48("can not cast to : " + type);
    }

    /* JADX WARN: Type inference failed for: r8v5, types: [T, java.util.HashMap, java.util.Map] */
    public static final <T> T cast(Object obj, ParameterizedType parameterizedType, a1c a1cVar) {
        T t;
        Type rawType = parameterizedType.getRawType();
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                if (rawType != Set.class && rawType != HashSet.class) {
                    if (rawType == TreeSet.class) {
                        t = (T) new TreeSet();
                    } else {
                        t = (T) new ArrayList();
                    }
                } else {
                    t = (T) new HashSet();
                }
                Iterator<T> it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    ((Collection) t).add(cast(it.next(), type, a1cVar));
                }
                return t;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r8 = (T) new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    r8.put(cast(entry.getKey(), type2, a1cVar), cast(entry.getValue(), type3, a1cVar));
                }
                return r8;
            }
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (parameterizedType.getActualTypeArguments().length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) cast(obj, rawType, a1cVar);
        }
        throw new t48("can not cast to : " + parameterizedType);
    }
}
