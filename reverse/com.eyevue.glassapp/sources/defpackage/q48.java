package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public class q48 extends p48 implements List<Object>, Cloneable, RandomAccess, Serializable {
    public final List<Object> C;
    public transient Object F;
    public transient Type H;

    public q48() {
        this.C = new ArrayList(10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.C.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends Object> collection) {
        return this.C.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.C.clear();
    }

    public Object clone() {
        return new q48(new ArrayList(this.C));
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.C.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.C.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.C.equals(obj);
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.C.get(i);
    }

    public BigDecimal getBigDecimal(int i) {
        return kvg.castToBigDecimal(get(i));
    }

    public BigInteger getBigInteger(int i) {
        return kvg.castToBigInteger(get(i));
    }

    public Boolean getBoolean(int i) {
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        return kvg.castToBoolean(obj);
    }

    public boolean getBooleanValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return false;
        }
        return kvg.castToBoolean(obj).booleanValue();
    }

    public Byte getByte(int i) {
        return kvg.castToByte(get(i));
    }

    public byte getByteValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return (byte) 0;
        }
        return kvg.castToByte(obj).byteValue();
    }

    public Type getComponentType() {
        return this.H;
    }

    public Date getDate(int i) {
        return kvg.castToDate(get(i));
    }

    public Double getDouble(int i) {
        return kvg.castToDouble(get(i));
    }

    public double getDoubleValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0.0d;
        }
        return kvg.castToDouble(obj).doubleValue();
    }

    public Float getFloat(int i) {
        return kvg.castToFloat(get(i));
    }

    public float getFloatValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0.0f;
        }
        return kvg.castToFloat(obj).floatValue();
    }

    public int getIntValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0;
        }
        return kvg.castToInt(obj).intValue();
    }

    public Integer getInteger(int i) {
        return kvg.castToInt(get(i));
    }

    public q48 getJSONArray(int i) {
        Object obj = this.C.get(i);
        return obj instanceof q48 ? (q48) obj : (q48) p48.toJSON(obj);
    }

    public w48 getJSONObject(int i) {
        Object obj = this.C.get(i);
        return obj instanceof w48 ? (w48) obj : (w48) p48.toJSON(obj);
    }

    public Long getLong(int i) {
        return kvg.castToLong(get(i));
    }

    public long getLongValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0L;
        }
        return kvg.castToLong(obj).longValue();
    }

    public <T> T getObject(int i, Class<T> cls) {
        return (T) kvg.castToJavaBean(this.C.get(i), cls);
    }

    public Object getRelatedArray() {
        return this.F;
    }

    public Short getShort(int i) {
        return kvg.castToShort(get(i));
    }

    public short getShortValue(int i) {
        Object obj = get(i);
        if (obj == null) {
            return (short) 0;
        }
        return kvg.castToShort(obj).shortValue();
    }

    public String getString(int i) {
        return kvg.castToString(get(i));
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.C.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.C.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.C.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.C.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.C.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return this.C.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.C.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.C.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.C.retainAll(collection);
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        return this.C.set(i, obj);
    }

    public void setComponentType(Type type) {
        this.H = type;
    }

    public void setRelatedArray(Object obj) {
        this.F = obj;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.C.size();
    }

    @Override // java.util.List
    public List<Object> subList(int i, int i2) {
        return this.C.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.C.toArray();
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        this.C.add(i, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends Object> collection) {
        return this.C.addAll(i, collection);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int i) {
        return this.C.listIterator(i);
    }

    @Override // java.util.List
    public Object remove(int i) {
        return this.C.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.C.toArray(tArr);
    }

    public q48(List<Object> list) {
        this.C = list;
    }

    public q48(int i) {
        this.C = new ArrayList(i);
    }
}
