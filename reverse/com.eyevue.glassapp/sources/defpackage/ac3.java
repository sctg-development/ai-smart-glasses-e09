package defpackage;

import android.net.Uri;
import com.blankj.utilcode.util.f;
import com.google.firebase.Timestamp;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public class ac3 {
    public static final int a = 500;
    public static final ConcurrentMap<Class<?>, a<?>> b = new ConcurrentHashMap();

    public static class b {
        public final c a;
        public final com.google.firebase.firestore.c b;

        public b(c cVar, com.google.firebase.firestore.c cVar2) {
            this.a = cVar;
            this.b = cVar2;
        }

        public b a(c cVar) {
            return new b(cVar, this.b);
        }
    }

    public static class c {
        public static final c d = new c(null, null, 0);
        public final int a;
        public final c b;
        public final String c;

        public c(c cVar, String str, int i) {
            this.b = cVar;
            this.c = str;
            this.a = i;
        }

        public c a(String str) {
            return new c(this, str, this.a + 1);
        }

        public int b() {
            return this.a;
        }

        public String toString() {
            int i = this.a;
            if (i == 0) {
                return "";
            }
            if (i == 1) {
                return this.c;
            }
            return this.b.toString() + "." + this.c;
        }
    }

    private static <T> T convertBean(Object obj, Class<T> cls, b bVar) {
        a aVarLoadOrCreateBeanMapperForClass = loadOrCreateBeanMapperForClass(cls);
        if (obj instanceof Map) {
            return (T) aVarLoadOrCreateBeanMapperForClass.c(expectMap(obj, bVar), bVar);
        }
        throw deserializeError(bVar.a, "Can't convert object of type " + obj.getClass().getName() + " to type " + cls.getName());
    }

    private static e41 convertBlob(Object obj, b bVar) {
        if (obj instanceof e41) {
            return (e41) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to Blob");
    }

    private static Boolean convertBoolean(Object obj, b bVar) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to boolean");
    }

    private static Date convertDate(Object obj, b bVar) {
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Timestamp) {
            return ((Timestamp) obj).toDate();
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to Date");
    }

    private static com.google.firebase.firestore.c convertDocumentReference(Object obj, b bVar) {
        if (obj instanceof com.google.firebase.firestore.c) {
            return (com.google.firebase.firestore.c) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to DocumentReference");
    }

    private static Double convertDouble(Object obj, b bVar) {
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            throw deserializeError(bVar.a, "Failed to convert a value of type " + obj.getClass().getName() + " to double");
        }
        Long l = (Long) obj;
        Double dValueOf = Double.valueOf(l.doubleValue());
        if (dValueOf.longValue() == l.longValue()) {
            return dValueOf;
        }
        throw deserializeError(bVar.a, "Loss of precision while converting number to double: " + obj + ". Did you mean to use a 64-bit long instead?");
    }

    private static vq6 convertGeoPoint(Object obj, b bVar) {
        if (obj instanceof vq6) {
            return (vq6) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to GeoPoint");
    }

    private static Integer convertInteger(Object obj, b bVar) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            throw deserializeError(bVar.a, "Failed to convert a value of type " + obj.getClass().getName() + " to int");
        }
        Number number = (Number) obj;
        double dDoubleValue = number.doubleValue();
        if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
            return Integer.valueOf(number.intValue());
        }
        throw deserializeError(bVar.a, "Numeric value out of 32-bit integer range: " + dDoubleValue + ". Did you mean to use a long or double instead of an int?");
    }

    private static Long convertLong(Object obj, b bVar) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            throw deserializeError(bVar.a, "Failed to convert a value of type " + obj.getClass().getName() + " to long");
        }
        Double d = (Double) obj;
        if (d.doubleValue() >= -9.223372036854776E18d && d.doubleValue() <= 9.223372036854776E18d) {
            return Long.valueOf(d.longValue());
        }
        throw deserializeError(bVar.a, "Numeric value out of 64-bit long range: " + d + ". Did you mean to use a double instead of a long?");
    }

    private static String convertString(Object obj, b bVar) {
        if (obj instanceof String) {
            return (String) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to String");
    }

    private static Timestamp convertTimestamp(Object obj, b bVar) {
        if (obj instanceof Timestamp) {
            return (Timestamp) obj;
        }
        if (obj instanceof Date) {
            return new Timestamp((Date) obj);
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to Timestamp");
    }

    public static <T> T convertToCustomClass(Object obj, Class<T> cls, com.google.firebase.firestore.c cVar) {
        return (T) deserializeToClass(obj, cls, new b(c.d, cVar));
    }

    public static Object convertToPlainJavaTypes(Object obj) {
        return serialize(obj);
    }

    private static ubh convertVectorValue(Object obj, b bVar) {
        if (obj instanceof ubh) {
            return (ubh) obj;
        }
        throw deserializeError(bVar.a, "Failed to convert value of type " + obj.getClass().getName() + " to VectorValue");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RuntimeException deserializeError(c cVar, String str) {
        String str2 = "Could not deserialize object. " + str;
        if (cVar.b() > 0) {
            str2 = str2 + " (found in field '" + cVar.toString() + "')";
        }
        return new RuntimeException(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T deserializeToClass(Object obj, Class<T> cls, b bVar) {
        if (obj == 0) {
            return null;
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls) || Character.class.isAssignableFrom(cls)) {
            return (T) deserializeToPrimitive(obj, cls, bVar);
        }
        if (String.class.isAssignableFrom(cls)) {
            return (T) convertString(obj, bVar);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return (T) convertDate(obj, bVar);
        }
        if (Timestamp.class.isAssignableFrom(cls)) {
            return (T) convertTimestamp(obj, bVar);
        }
        if (e41.class.isAssignableFrom(cls)) {
            return (T) convertBlob(obj, bVar);
        }
        if (vq6.class.isAssignableFrom(cls)) {
            return (T) convertGeoPoint(obj, bVar);
        }
        if (com.google.firebase.firestore.c.class.isAssignableFrom(cls)) {
            return (T) convertDocumentReference(obj, bVar);
        }
        if (ubh.class.isAssignableFrom(cls)) {
            return (T) convertVectorValue(obj, bVar);
        }
        if (cls.isArray()) {
            throw deserializeError(bVar.a, "Converting to Arrays is not supported, please use Lists instead");
        }
        if (cls.getTypeParameters().length <= 0) {
            if (cls.equals(Object.class)) {
                return obj;
            }
            return cls.isEnum() ? (T) deserializeToEnum(obj, cls, bVar) : (T) convertBean(obj, cls, bVar);
        }
        throw deserializeError(bVar.a, "Class " + cls.getName() + " has generic type parameters");
    }

    private static <T> T deserializeToEnum(Object obj, Class<T> cls, b bVar) {
        if (!(obj instanceof String)) {
            throw deserializeError(bVar.a, "Expected a String while deserializing to enum " + cls + " but got a " + obj.getClass());
        }
        String name = (String) obj;
        for (Field field : cls.getFields()) {
            if (field.isEnumConstant() && name.equals(a.propertyName(field))) {
                name = field.getName();
                break;
            }
        }
        try {
            return (T) Enum.valueOf(cls, name);
        } catch (IllegalArgumentException unused) {
            throw deserializeError(bVar.a, "Could not find enum value of " + cls.getName() + " for value \"" + name + "\"");
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.ArrayList, java.util.List] */
    private static <T> T deserializeToParameterizedType(Object obj, ParameterizedType parameterizedType, b bVar) {
        Class cls = (Class) parameterizedType.getRawType();
        int i = 0;
        if (List.class.isAssignableFrom(cls)) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (!(obj instanceof List)) {
                throw deserializeError(bVar.a, "Expected a List, but got a " + obj.getClass());
            }
            List list = (List) obj;
            ?? r0 = (T) new ArrayList(list.size());
            while (i < list.size()) {
                r0.add(deserializeToType(list.get(i), type, bVar.a(bVar.a.a("[" + i + "]"))));
                i++;
            }
            return r0;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            if (Collection.class.isAssignableFrom(cls)) {
                throw deserializeError(bVar.a, "Collections are not supported, please use Lists instead");
            }
            Map<String, Object> mapExpectMap = expectMap(obj, bVar);
            a aVarLoadOrCreateBeanMapperForClass = loadOrCreateBeanMapperForClass(cls);
            HashMap map = new HashMap();
            TypeVariable<Class<T>>[] typeParameters = aVarLoadOrCreateBeanMapperForClass.a.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length != typeParameters.length) {
                throw new IllegalStateException("Mismatched lengths for type variables and actual types");
            }
            while (i < typeParameters.length) {
                map.put(typeParameters[i], actualTypeArguments[i]);
                i++;
            }
            return (T) aVarLoadOrCreateBeanMapperForClass.d(mapExpectMap, map, bVar);
        }
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = parameterizedType.getActualTypeArguments()[1];
        if (!type2.equals(String.class)) {
            throw deserializeError(bVar.a, "Only Maps with string keys are supported, but found Map with key type " + type2);
        }
        Map<String, Object> mapExpectMap2 = expectMap(obj, bVar);
        ?? r1 = (T) new HashMap();
        for (Map.Entry<String, Object> entry : mapExpectMap2.entrySet()) {
            r1.put(entry.getKey(), deserializeToType(entry.getValue(), type3, bVar.a(bVar.a.a(entry.getKey()))));
        }
        return r1;
    }

    private static <T> T deserializeToPrimitive(Object obj, Class<T> cls, b bVar) {
        if (Integer.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls)) {
            return (T) convertInteger(obj, bVar);
        }
        if (Boolean.class.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls)) {
            return (T) convertBoolean(obj, bVar);
        }
        if (Double.class.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls)) {
            return (T) convertDouble(obj, bVar);
        }
        if (Long.class.isAssignableFrom(cls) || Long.TYPE.isAssignableFrom(cls)) {
            return (T) convertLong(obj, bVar);
        }
        if (Float.class.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls)) {
            return (T) Float.valueOf(convertDouble(obj, bVar).floatValue());
        }
        throw deserializeError(bVar.a, String.format("Deserializing values to %s is not supported", cls.getSimpleName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T deserializeToType(Object obj, Type type, b bVar) {
        if (obj == null) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return (T) deserializeToParameterizedType(obj, (ParameterizedType) type, bVar);
        }
        if (type instanceof Class) {
            return (T) deserializeToClass(obj, (Class) type, bVar);
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length > 0) {
                throw deserializeError(bVar.a, "Generic lower-bounded wildcard types are not supported");
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            hardAssert(upperBounds.length > 0, "Unexpected type bounds on wildcard " + type);
            return (T) deserializeToType(obj, upperBounds[0], bVar);
        }
        if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable) type).getBounds();
            hardAssert(bounds.length > 0, "Unexpected type bounds on type variable " + type);
            return (T) deserializeToType(obj, bounds[0], bVar);
        }
        if (type instanceof GenericArrayType) {
            throw deserializeError(bVar.a, "Generic Arrays are not supported, please use Lists instead");
        }
        throw deserializeError(bVar.a, "Unknown type encountered: " + type);
    }

    private static Map<String, Object> expectMap(Object obj, b bVar) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw deserializeError(bVar.a, "Expected a Map while deserializing, but got a " + obj.getClass());
    }

    private static void hardAssert(boolean z) {
        hardAssert(z, "Internal inconsistency");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> a<T> loadOrCreateBeanMapperForClass(Class<T> cls) {
        ConcurrentMap<Class<?>, a<?>> concurrentMap = b;
        a<T> aVar = (a) concurrentMap.get(cls);
        if (aVar != null) {
            return aVar;
        }
        a<T> aVar2 = (a<T>) new a(cls);
        concurrentMap.put((Class<?>) cls, (a<?>) aVar2);
        return aVar2;
    }

    private static <T> Object serialize(T t) {
        return serialize(t, c.d);
    }

    private static IllegalArgumentException serializeError(c cVar, String str) {
        String str2 = "Could not serialize object. " + str;
        if (cVar.b() > 0) {
            str2 = str2 + " (found in field '" + cVar.toString() + "')";
        }
        return new IllegalArgumentException(str2);
    }

    public static class a<T> {
        public final Class<T> a;
        public final Constructor<T> b;
        public final boolean c;
        public final boolean d;
        public final Map<String, String> e = new HashMap();
        public final Map<String, Method> g = new HashMap();
        public final Map<String, Method> f = new HashMap();
        public final Map<String, Field> h = new HashMap();
        public final HashSet<String> i = new HashSet<>();
        public final HashSet<String> j = new HashSet<>();

        public a(Class<T> cls) {
            this.a = cls;
            this.c = cls.isAnnotationPresent(r9g.class);
            this.d = !cls.isAnnotationPresent(ve7.class);
            Constructor<T> constructor = null;
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                constructor = declaredConstructor;
            } catch (NoSuchMethodException unused) {
            }
            this.b = constructor;
            for (Method method : cls.getMethods()) {
                if (shouldIncludeGetter(method)) {
                    String strPropertyName = propertyName(method);
                    addProperty(strPropertyName);
                    method.setAccessible(true);
                    if (this.f.containsKey(strPropertyName)) {
                        throw new RuntimeException("Found conflicting getters for name " + method.getName() + " on class " + cls.getName());
                    }
                    this.f.put(strPropertyName, method);
                    applyGetterAnnotations(method);
                }
            }
            for (Field field : cls.getFields()) {
                if (shouldIncludeField(field)) {
                    addProperty(propertyName(field));
                    applyFieldAnnotations(field);
                }
            }
            HashMap map = new HashMap();
            Class<T> superclass = cls;
            do {
                for (Method method2 : superclass.getDeclaredMethods()) {
                    if (shouldIncludeSetter(method2)) {
                        String strPropertyName2 = propertyName(method2);
                        String str = this.e.get(strPropertyName2.toLowerCase(Locale.US));
                        if (str == null) {
                            continue;
                        } else {
                            if (!str.equals(strPropertyName2)) {
                                throw new RuntimeException("Found setter on " + superclass.getName() + " with invalid case-sensitive name: " + method2.getName());
                            }
                            if (method2.isBridge()) {
                                map.put(strPropertyName2, method2);
                            } else {
                                Method method3 = this.g.get(strPropertyName2);
                                Method method4 = (Method) map.get(strPropertyName2);
                                if (method3 == null) {
                                    method2.setAccessible(true);
                                    this.g.put(strPropertyName2, method2);
                                    applySetterAnnotations(method2);
                                } else if (!isSetterOverride(method2, method3) && (method4 == null || !isSetterOverride(method2, method4))) {
                                    if (superclass == cls) {
                                        throw new RuntimeException("Class " + cls.getName() + " has multiple setter overloads with name " + method2.getName());
                                    }
                                    throw new RuntimeException("Found conflicting setters with name: " + method2.getName() + " (conflicts with " + method3.getName() + " defined on " + method3.getDeclaringClass().getName() + wja.d);
                                }
                            }
                        }
                    }
                }
                for (Field field2 : superclass.getDeclaredFields()) {
                    String strPropertyName3 = propertyName(field2);
                    if (this.e.containsKey(strPropertyName3.toLowerCase(Locale.US)) && !this.h.containsKey(strPropertyName3)) {
                        field2.setAccessible(true);
                        this.h.put(strPropertyName3, field2);
                        applyFieldAnnotations(field2);
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } while (!superclass.equals(Object.class));
            if (this.e.isEmpty()) {
                throw new RuntimeException("No properties to serialize found on class " + cls.getName());
            }
            for (String str2 : this.j) {
                if (!this.g.containsKey(str2) && !this.h.containsKey(str2)) {
                    throw new RuntimeException("@DocumentId is annotated on property " + str2 + " of class " + cls.getName() + " but no field or public setter was found");
                }
            }
        }

        private void addProperty(String str) {
            Map<String, String> map = this.e;
            Locale locale = Locale.US;
            String strPut = map.put(str.toLowerCase(locale), str);
            if (strPut == null || str.equals(strPut)) {
                return;
            }
            throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
        }

        private static String annotatedName(AccessibleObject accessibleObject) {
            if (accessibleObject.isAnnotationPresent(ayc.class)) {
                return ((ayc) accessibleObject.getAnnotation(ayc.class)).value();
            }
            return null;
        }

        private void applyFieldAnnotations(Field field) {
            if (field.isAnnotationPresent(yke.class)) {
                Class<?> type = field.getType();
                if (type != Date.class && type != Timestamp.class) {
                    throw new IllegalArgumentException("Field " + field.getName() + " is annotated with @ServerTimestamp but is " + type + " instead of Date or Timestamp.");
                }
                this.i.add(propertyName(field));
            }
            if (field.isAnnotationPresent(db4.class)) {
                ensureValidDocumentIdType("Field", "is", field.getType());
                this.j.add(propertyName(field));
            }
        }

        private void applyGetterAnnotations(Method method) {
            if (method.isAnnotationPresent(yke.class)) {
                Class<?> returnType = method.getReturnType();
                if (returnType != Date.class && returnType != Timestamp.class) {
                    throw new IllegalArgumentException("Method " + method.getName() + " is annotated with @ServerTimestamp but returns " + returnType + " instead of Date or Timestamp.");
                }
                this.i.add(propertyName(method));
            }
            if (method.isAnnotationPresent(db4.class)) {
                ensureValidDocumentIdType("Method", "returns", method.getReturnType());
                this.j.add(propertyName(method));
            }
        }

        private void applySetterAnnotations(Method method) {
            if (method.isAnnotationPresent(yke.class)) {
                throw new IllegalArgumentException("Method " + method.getName() + " is annotated with @ServerTimestamp but should not be. @ServerTimestamp can only be applied to fields and getters, not setters.");
            }
            if (method.isAnnotationPresent(db4.class)) {
                ensureValidDocumentIdType("Method", "accepts", method.getParameterTypes()[0]);
                this.j.add(propertyName(method));
            }
        }

        private void ensureValidDocumentIdType(String str, String str2, Type type) {
            if (type == String.class || type == com.google.firebase.firestore.c.class) {
                return;
            }
            throw new IllegalArgumentException(str + " is annotated with @DocumentId but " + str2 + f.z + type + " instead of String or DocumentReference.");
        }

        private static boolean isSetterOverride(Method method, Method method2) {
            ac3.hardAssert(method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()), "Expected override from a base class");
            Class<?> returnType = method.getReturnType();
            Class cls = Void.TYPE;
            ac3.hardAssert(returnType.equals(cls), "Expected void return type");
            ac3.hardAssert(method2.getReturnType().equals(cls), "Expected void return type");
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            ac3.hardAssert(parameterTypes.length == 1, "Expected exactly one parameter");
            ac3.hardAssert(parameterTypes2.length == 1, "Expected exactly one parameter");
            return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
        }

        private void populateDocumentIdProperties(Map<TypeVariable<Class<T>>, Type> map, b bVar, T t, HashSet<String> hashSet) {
            for (String str : this.j) {
                if (hashSet.contains(str)) {
                    throw new RuntimeException("'" + str + "' was found from document " + bVar.b.getPath() + ", cannot apply @DocumentId on this property for class " + this.a.getName());
                }
                c cVarA = bVar.a.a(str);
                if (this.g.containsKey(str)) {
                    Method method = this.g.get(str);
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    if (genericParameterTypes.length != 1) {
                        throw ac3.deserializeError(cVarA, "Setter does not have exactly one parameter");
                    }
                    if (resolveType(genericParameterTypes[0], map) == String.class) {
                        k10.a(method, t, bVar.b.getId());
                    } else {
                        k10.a(method, t, bVar.b);
                    }
                } else {
                    Field field = this.h.get(str);
                    try {
                        if (field.getType() == String.class) {
                            field.set(t, bVar.b.getId());
                        } else {
                            field.set(t, bVar.b);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String propertyName(Field field) {
            String strAnnotatedName = annotatedName(field);
            return strAnnotatedName != null ? strAnnotatedName : field.getName();
        }

        private Type resolveType(Type type, Map<TypeVariable<Class<T>>, Type> map) {
            if (!(type instanceof TypeVariable)) {
                return type;
            }
            Type type2 = map.get(type);
            if (type2 != null) {
                return type2;
            }
            throw new IllegalStateException("Could not resolve type " + type);
        }

        private static String serializedName(String str) {
            String[] strArr = {"get", "set", "is"};
            String str2 = null;
            for (int i = 0; i < 3; i++) {
                String str3 = strArr[i];
                if (str.startsWith(str3)) {
                    str2 = str3;
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("Unknown Bean prefix for method: " + str);
            }
            char[] charArray = str.substring(str2.length()).toCharArray();
            for (int i2 = 0; i2 < charArray.length && Character.isUpperCase(charArray[i2]); i2++) {
                charArray[i2] = Character.toLowerCase(charArray[i2]);
            }
            return new String(charArray);
        }

        private static boolean shouldIncludeField(Field field) {
            return (field.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers()) || field.isAnnotationPresent(sz4.class)) ? false : true;
        }

        private static boolean shouldIncludeGetter(Method method) {
            return ((!method.getName().startsWith("get") && !method.getName().startsWith("is")) || method.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers()) || method.getReturnType().equals(Void.TYPE) || method.getParameterTypes().length != 0 || method.isBridge() || method.isAnnotationPresent(sz4.class)) ? false : true;
        }

        private static boolean shouldIncludeSetter(Method method) {
            return method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(Void.TYPE) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(sz4.class);
        }

        public T c(Map<String, Object> map, b bVar) {
            return d(map, Collections.emptyMap(), bVar);
        }

        public T d(Map<String, Object> map, Map<TypeVariable<Class<T>>, Type> map2, b bVar) {
            Constructor<T> constructor = this.b;
            if (constructor == null) {
                throw ac3.deserializeError(bVar.a, "Class " + this.a.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped");
            }
            T t = (T) k10.b(constructor);
            HashSet<String> hashSet = new HashSet<>();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                c cVarA = bVar.a.a(key);
                if (this.g.containsKey(key)) {
                    Method method = this.g.get(key);
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    if (genericParameterTypes.length != 1) {
                        throw ac3.deserializeError(cVarA, "Setter does not have exactly one parameter");
                    }
                    k10.a(method, t, ac3.deserializeToType(entry.getValue(), resolveType(genericParameterTypes[0], map2), bVar.a(cVarA)));
                    hashSet.add(key);
                } else if (this.h.containsKey(key)) {
                    Field field = this.h.get(key);
                    try {
                        field.set(t, ac3.deserializeToType(entry.getValue(), resolveType(field.getGenericType(), map2), bVar.a(cVarA)));
                        hashSet.add(key);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    String str = "No setter/field for " + key + " found on class " + this.a.getName();
                    if (this.e.containsKey(key.toLowerCase(Locale.US))) {
                        str = str + " (fields/setters are case sensitive!)";
                    }
                    if (this.c) {
                        throw new RuntimeException(str);
                    }
                    if (this.d) {
                        x59.warn(ac3.class.getSimpleName(), "%s", str);
                    }
                }
            }
            populateDocumentIdProperties(map2, bVar, t, hashSet);
            return t;
        }

        public Map<String, Object> e(T t, c cVar) {
            Object objA;
            if (!this.a.isAssignableFrom(t.getClass())) {
                throw new IllegalArgumentException("Can't serialize object of class " + t.getClass() + " with BeanMapper for class " + this.a);
            }
            HashMap map = new HashMap();
            for (String str : this.e.values()) {
                if (!this.j.contains(str)) {
                    if (this.f.containsKey(str)) {
                        objA = k10.a(this.f.get(str), t, new Object[0]);
                    } else {
                        Field field = this.h.get(str);
                        if (field == null) {
                            throw new IllegalStateException("Bean property without field or getter: " + str);
                        }
                        try {
                            objA = field.get(t);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    map.put(str, (this.i.contains(str) && objA == null) ? hh5.serverTimestamp() : ac3.serialize(objA, cVar.a(str)));
                }
            }
            return map;
        }

        private static String propertyName(Method method) {
            String strAnnotatedName = annotatedName(method);
            return strAnnotatedName != null ? strAnnotatedName : serializedName(method.getName());
        }
    }

    public static Map<String, Object> convertToPlainJavaTypes(Map<?, Object> map) {
        Object objSerialize = serialize(map);
        hardAssert(objSerialize instanceof Map);
        return (Map) objSerialize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hardAssert(boolean z, String str) {
        if (z) {
            return;
        }
        throw new RuntimeException("Hard assert failed: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Object serialize(T t, c cVar) {
        if (cVar.b() > 500) {
            throw serializeError(cVar, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
        }
        if (t == 0) {
            return null;
        }
        if (t instanceof Number) {
            if ((t instanceof Long) || (t instanceof Integer) || (t instanceof Double) || (t instanceof Float)) {
                return t;
            }
            throw serializeError(cVar, String.format("Numbers of type %s are not supported, please use an int, long, float or double", t.getClass().getSimpleName()));
        }
        if ((t instanceof String) || (t instanceof Boolean)) {
            return t;
        }
        if (t instanceof Character) {
            throw serializeError(cVar, "Characters are not supported, please use Strings");
        }
        if (t instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) t).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw serializeError(cVar, "Maps with non-string keys are not supported");
                }
                String str = (String) key;
                map.put(str, serialize(entry.getValue(), cVar.a(str)));
            }
            return map;
        }
        if (t instanceof Collection) {
            if (!(t instanceof List)) {
                throw serializeError(cVar, "Serializing Collections is not supported, please use Lists instead");
            }
            List list = (List) t;
            ArrayList arrayList = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(serialize(list.get(i), cVar.a("[" + i + "]")));
            }
            return arrayList;
        }
        if (t.getClass().isArray()) {
            throw serializeError(cVar, "Serializing Arrays is not supported, please use Lists instead");
        }
        if (t instanceof Enum) {
            String strName = ((Enum) t).name();
            try {
                return a.propertyName(t.getClass().getField(strName));
            } catch (NoSuchFieldException unused) {
                return strName;
            }
        }
        if ((t instanceof Date) || (t instanceof Timestamp) || (t instanceof vq6) || (t instanceof e41) || (t instanceof com.google.firebase.firestore.c) || (t instanceof hh5) || (t instanceof ubh)) {
            return t;
        }
        return ((t instanceof Uri) || (t instanceof URI) || (t instanceof URL)) ? t.toString() : loadOrCreateBeanMapperForClass(t.getClass()).e(t, cVar);
    }
}
