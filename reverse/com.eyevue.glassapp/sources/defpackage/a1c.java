package defpackage;

import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class a1c {
    public static a1c e = new a1c();
    public final se7<y2b> a;
    public final vsf b;
    public ClassLoader c;
    public byc d;

    public a1c() {
        se7<y2b> se7Var = new se7<>(1024);
        this.a = se7Var;
        this.b = new vsf(16384);
        ofa ofaVar = ofa.a;
        se7Var.put(SimpleDateFormat.class, ofaVar);
        sh3 sh3Var = sh3.a;
        se7Var.put(Date.class, sh3Var);
        se7Var.put(Calendar.class, sh3Var);
        se7Var.put(Map.class, bf9.a);
        se7Var.put(HashMap.class, bf9.a);
        se7Var.put(LinkedHashMap.class, bf9.a);
        se7Var.put(TreeMap.class, bf9.a);
        se7Var.put(ConcurrentMap.class, bf9.a);
        se7Var.put(ConcurrentHashMap.class, bf9.a);
        b82 b82Var = b82.a;
        se7Var.put(Collection.class, b82Var);
        se7Var.put(List.class, b82Var);
        se7Var.put(ArrayList.class, b82Var);
        g68 g68Var = g68.a;
        se7Var.put(Object.class, g68Var);
        se7Var.put(String.class, xjf.a);
        se7Var.put(Character.TYPE, ofaVar);
        se7Var.put(Character.class, ofaVar);
        Class cls = Byte.TYPE;
        b2b b2bVar = b2b.b;
        se7Var.put(cls, b2bVar);
        se7Var.put(Byte.class, b2bVar);
        se7Var.put(Short.TYPE, b2bVar);
        se7Var.put(Short.class, b2bVar);
        se7Var.put(Integer.TYPE, hv7.a);
        se7Var.put(Integer.class, hv7.a);
        se7Var.put(Long.TYPE, hv7.a);
        se7Var.put(Long.class, hv7.a);
        mz0 mz0Var = mz0.a;
        se7Var.put(BigInteger.class, mz0Var);
        se7Var.put(BigDecimal.class, mz0Var);
        se7Var.put(Float.TYPE, b2bVar);
        se7Var.put(Float.class, b2bVar);
        se7Var.put(Double.TYPE, b2bVar);
        se7Var.put(Double.class, b2bVar);
        Class cls2 = Boolean.TYPE;
        b91 b91Var = b91.a;
        se7Var.put(cls2, b91Var);
        se7Var.put(Boolean.class, b91Var);
        se7Var.put(Class.class, ofaVar);
        q50 q50Var = q50.a;
        se7Var.put(char[].class, q50Var);
        se7Var.put(Object[].class, q50Var);
        se7Var.put(UUID.class, ofaVar);
        se7Var.put(TimeZone.class, ofaVar);
        se7Var.put(Locale.class, ofaVar);
        se7Var.put(Currency.class, ofaVar);
        se7Var.put(URI.class, ofaVar);
        se7Var.put(URL.class, ofaVar);
        se7Var.put(Pattern.class, ofaVar);
        se7Var.put(Charset.class, ofaVar);
        se7Var.put(Number.class, b2bVar);
        se7Var.put(StackTraceElement.class, ofaVar);
        se7Var.put(Serializable.class, g68Var);
        se7Var.put(Cloneable.class, g68Var);
        se7Var.put(Comparable.class, g68Var);
        se7Var.put(Closeable.class, g68Var);
    }

    public static a1c getGlobalInstance() {
        return e;
    }

    public static boolean isPrimitive(Class<?> cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls == java.sql.Date.class || cls == Time.class || cls == Timestamp.class;
    }

    public gg5 createFieldDeserializer(a1c a1cVar, Class<?> cls, mg5 mg5Var) {
        Class<?> cls2 = mg5Var.m;
        return (cls2 == List.class || cls2 == ArrayList.class || (cls2.isArray() && !cls2.getComponentType().isPrimitive())) ? new vw8(a1cVar, cls, mg5Var) : new rp3(a1cVar, cls, mg5Var);
    }

    public y2b getDeserializer(Type type) {
        y2b y2bVar = this.a.get(type);
        if (y2bVar != null) {
            return y2bVar;
        }
        if (type instanceof Class) {
            return getDeserializer((Class) type, type);
        }
        if (!(type instanceof ParameterizedType)) {
            return g68.a;
        }
        Type rawType = ((ParameterizedType) type).getRawType();
        return rawType instanceof Class ? getDeserializer((Class) rawType, type) : getDeserializer(rawType);
    }

    public void putDeserializer(Type type, y2b y2bVar) {
        this.a.put(type, y2bVar);
    }

    public y2b registerIfNotExists(Class<?> cls) {
        return registerIfNotExists(cls, cls.getModifiers(), false, true, true, true);
    }

    public y2b registerIfNotExists(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        y2b y2bVar = this.a.get(cls);
        if (y2bVar != null) {
            return y2bVar;
        }
        x58 x58Var = new x58(this, cls, cls, y58.build(cls, i, cls, z, z2, z3, z4, this.d));
        putDeserializer(cls, x58Var);
        return x58Var;
    }

    public y2b getDeserializer(Class<?> cls, Type type) {
        y2b x58Var;
        d58 d58Var;
        Class<?> clsMappingTo;
        y2b y2bVar = this.a.get(type);
        if (y2bVar != null) {
            return y2bVar;
        }
        if (type == null) {
            type = cls;
        }
        y2b y2bVar2 = this.a.get(type);
        if (y2bVar2 != null) {
            return y2bVar2;
        }
        if (!isPrimitive(cls) && (d58Var = (d58) cls.getAnnotation(d58.class)) != null && (clsMappingTo = d58Var.mappingTo()) != Void.class) {
            return getDeserializer(clsMappingTo, clsMappingTo);
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable) || (type instanceof ParameterizedType)) {
            y2bVar2 = this.a.get(cls);
        }
        if (y2bVar2 != null) {
            return y2bVar2;
        }
        y2b y2bVar3 = this.a.get(type);
        if (y2bVar3 != null) {
            return y2bVar3;
        }
        if (cls.isEnum()) {
            x58Var = new pv4(cls);
        } else if (cls.isArray()) {
            x58Var = q50.a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class || Collection.class.isAssignableFrom(cls)) {
            x58Var = b82.a;
        } else if (Map.class.isAssignableFrom(cls)) {
            x58Var = bf9.a;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            x58Var = new t9g(this, cls);
        } else {
            x58Var = new x58(this, cls, type);
        }
        putDeserializer(type, x58Var);
        return x58Var;
    }
}
