package defpackage;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class w48 extends p48 implements Map<String, Object>, Cloneable, Serializable, InvocationHandler {
    public final Map<String, Object> C;

    public w48() {
        this(16, false);
    }

    @Override // java.util.Map
    public void clear() {
        this.C.clear();
    }

    public Object clone() {
        return new w48(new LinkedHashMap(this.C));
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.C.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.C.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return this.C.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.C.equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.C.get(obj);
    }

    public BigDecimal getBigDecimal(String str) {
        return kvg.castToBigDecimal(get(str));
    }

    public BigInteger getBigInteger(String str) {
        return kvg.castToBigInteger(get(str));
    }

    public Boolean getBoolean(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return kvg.castToBoolean(obj);
    }

    public boolean getBooleanValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return false;
        }
        return kvg.castToBoolean(obj).booleanValue();
    }

    public Byte getByte(String str) {
        return kvg.castToByte(get(str));
    }

    public byte getByteValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return (byte) 0;
        }
        return kvg.castToByte(obj).byteValue();
    }

    public byte[] getBytes(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return kvg.castToBytes(obj);
    }

    public Date getDate(String str) {
        return kvg.castToDate(get(str));
    }

    public Double getDouble(String str) {
        return kvg.castToDouble(get(str));
    }

    public double getDoubleValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0.0d;
        }
        return kvg.castToDouble(obj).doubleValue();
    }

    public Float getFloat(String str) {
        return kvg.castToFloat(get(str));
    }

    public float getFloatValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0.0f;
        }
        return kvg.castToFloat(obj).floatValue();
    }

    public Map<String, Object> getInnerMap() {
        return this.C;
    }

    public int getIntValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0;
        }
        return kvg.castToInt(obj).intValue();
    }

    public Integer getInteger(String str) {
        return kvg.castToInt(get(str));
    }

    public q48 getJSONArray(String str) {
        Object obj = this.C.get(str);
        if (obj instanceof q48) {
            return (q48) obj;
        }
        return obj instanceof String ? (q48) p48.parse((String) obj) : (q48) p48.toJSON(obj);
    }

    public w48 getJSONObject(String str) {
        Object obj = this.C.get(str);
        if (obj instanceof w48) {
            return (w48) obj;
        }
        return obj instanceof String ? p48.parseObject((String) obj) : (w48) p48.toJSON(obj);
    }

    public Long getLong(String str) {
        return kvg.castToLong(get(str));
    }

    public long getLongValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0L;
        }
        return kvg.castToLong(obj).longValue();
    }

    public <T> T getObject(String str, Class<T> cls) {
        return (T) kvg.castToJavaBean(this.C.get(str), cls);
    }

    public Short getShort(String str) {
        return kvg.castToShort(get(str));
    }

    public short getShortValue(String str) {
        Object obj = get(str);
        if (obj == null) {
            return (short) 0;
        }
        return kvg.castToShort(obj).shortValue();
    }

    public String getString(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.C.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Class<?>[] parameterTypes = method.getParameterTypes();
        String strName = null;
        if (parameterTypes.length == 1) {
            if (method.getName().equals("equals")) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() != Void.TYPE) {
                throw new t48("illegal setter");
            }
            u48 u48Var = (u48) method.getAnnotation(u48.class);
            String strName2 = (u48Var == null || u48Var.name().length() == 0) ? null : u48Var.name();
            if (strName2 == null) {
                String name = method.getName();
                if (!name.startsWith("set")) {
                    throw new t48("illegal setter");
                }
                String strSubstring = name.substring(3);
                if (strSubstring.length() == 0) {
                    throw new t48("illegal setter");
                }
                strName2 = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            this.C.put(strName2, objArr[0]);
            return null;
        }
        if (parameterTypes.length != 0) {
            throw new UnsupportedOperationException(method.toGenericString());
        }
        if (method.getReturnType() == Void.TYPE) {
            throw new t48("illegal getter");
        }
        u48 u48Var2 = (u48) method.getAnnotation(u48.class);
        if (u48Var2 != null && u48Var2.name().length() != 0) {
            strName = u48Var2.name();
        }
        if (strName == null) {
            String name2 = method.getName();
            if (name2.startsWith("get")) {
                String strSubstring2 = name2.substring(3);
                if (strSubstring2.length() == 0) {
                    throw new t48("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
            } else {
                if (!name2.startsWith("is")) {
                    if (name2.startsWith("hashCode")) {
                        return Integer.valueOf(hashCode());
                    }
                    if (name2.startsWith("toString")) {
                        return toString();
                    }
                    throw new t48("illegal getter");
                }
                String strSubstring3 = name2.substring(2);
                if (strSubstring3.length() == 0) {
                    throw new t48("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1);
            }
        }
        return kvg.cast(this.C.get(strName), method.getGenericReturnType(), a1c.e);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.C.isEmpty();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.C.keySet();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        this.C.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.C.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.C.size();
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.C.values();
    }

    public w48(Map<String, Object> map) {
        this.C = map;
    }

    @Override // java.util.Map
    public Object put(String str, Object obj) {
        return this.C.put(str, obj);
    }

    public w48(boolean z) {
        this(16, z);
    }

    public w48(int i) {
        this(i, false);
    }

    public w48(int i, boolean z) {
        if (z) {
            this.C = new LinkedHashMap(i);
        } else {
            this.C = new HashMap(i);
        }
    }
}
