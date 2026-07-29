package defpackage;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: loaded from: classes3.dex */
public final class bx7 {
    public static final Charset a = Charset.forName("US-ASCII");
    public static final Charset b = Charset.forName("UTF-8");
    public static final Charset c = Charset.forName(CharsetNames.ISO_8859_1);
    public static final int d = 4096;
    public static final byte[] e;
    public static final ByteBuffer f;
    public static final n42 g;

    public interface a extends l<Boolean> {
        void addBoolean(boolean element);

        boolean getBoolean(int index);

        @Override // bx7.l
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
        l<Boolean> mutableCopyWithCapacity2(int capacity);

        @xn1
        boolean setBoolean(int index, boolean element);
    }

    public interface b extends l<Double> {
        void addDouble(double element);

        double getDouble(int index);

        @Override // bx7.l
        /* JADX INFO: renamed from: mutableCopyWithCapacity */
        l<Double> mutableCopyWithCapacity2(int capacity);

        @xn1
        double setDouble(int index, double element);
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T findValueByNumber(int number);
    }

    public interface e {
        boolean isInRange(int number);
    }

    public interface f extends l<Float> {
        void addFloat(float element);

        float getFloat(int index);

        @Override // bx7.l
        /* JADX INFO: renamed from: mutableCopyWithCapacity */
        l<Float> mutableCopyWithCapacity2(int capacity);

        @xn1
        float setFloat(int index, float element);
    }

    public interface g extends l<Integer> {
        void addInt(int element);

        int getInt(int index);

        @Override // bx7.l
        /* JADX INFO: renamed from: mutableCopyWithCapacity */
        l<Integer> mutableCopyWithCapacity2(int capacity);

        @xn1
        int setInt(int index, int element);
    }

    public static class h<T> extends AbstractList<T> {
        public final g a;
        public final a<T> b;

        public interface a<T> {
            T convert(int from);
        }

        public h(g fromList, a<T> converter) {
            this.a = fromList;
            this.b = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int index) {
            return this.b.convert(this.a.getInt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public static class i<F, T> extends AbstractList<T> {
        public final List<F> a;
        public final a<F, T> b;

        public interface a<F, T> {
            T convert(F from);
        }

        public i(List<F> fromList, a<F, T> converter) {
            this.a = fromList;
            this.b = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return (T) this.b.convert(this.a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public interface j extends l<Long> {
        void addLong(long element);

        long getLong(int index);

        @Override // bx7.l
        /* JADX INFO: renamed from: mutableCopyWithCapacity */
        l<Long> mutableCopyWithCapacity2(int capacity);

        @xn1
        long setLong(int index, long element);
    }

    public static class k<K, V, RealValue> extends AbstractMap<K, V> {
        public final Map<K, RealValue> a;
        public final b<RealValue, V> b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        public class a<T> implements b<Integer, T> {
            public final /* synthetic */ d a;
            public final /* synthetic */ c b;

            public a(final d val$enumMap, final c val$unrecognizedValue) {
                this.a = val$enumMap;
                this.b = val$unrecognizedValue;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
            @Override // bx7.k.b
            public Integer doBackward(c value) {
                return Integer.valueOf(value.getNumber());
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
            @Override // bx7.k.b
            public c doForward(Integer value) {
                c cVarFindValueByNumber = this.a.findValueByNumber(value.intValue());
                return cVarFindValueByNumber == null ? this.b : cVarFindValueByNumber;
            }
        }

        public interface b<A, B> {
            A doBackward(B object);

            B doForward(A object);
        }

        public class c implements Map.Entry<K, V> {
            public final Map.Entry<K, RealValue> a;

            public c(Map.Entry<K, RealValue> realEntry) {
                this.a = realEntry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object o) {
                if (o == this) {
                    return true;
                }
                if (o instanceof Map.Entry) {
                    return getKey().equals(((Map.Entry) o).getKey()) && getValue().equals(getValue());
                }
                return false;
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.a.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) k.this.b.doForward(this.a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.a.hashCode();
            }

            @Override // java.util.Map.Entry
            public V setValue(V v) {
                RealValue value = this.a.setValue((RealValue) k.this.b.doBackward(v));
                if (value == null) {
                    return null;
                }
                return (V) k.this.b.doForward(value);
            }
        }

        public class d implements Iterator<Map.Entry<K, V>> {
            public final Iterator<Map.Entry<K, RealValue>> a;

            public d(Iterator<Map.Entry<K, RealValue>> realIterator) {
                this.a = realIterator;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return new c(this.a.next());
            }
        }

        public class e extends AbstractSet<Map.Entry<K, V>> {
            public final Set<Map.Entry<K, RealValue>> a;

            public e(Set<Map.Entry<K, RealValue>> realSet) {
                this.a = realSet;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.a.size();
            }
        }

        public k(Map<K, RealValue> realMap, b<RealValue, V> valueConverter) {
            this.a = realMap;
            this.b = valueConverter;
        }

        public static <T extends c> b<Integer, T> newEnumConverter(final d<T> enumMap, final T unrecognizedValue) {
            return new a(enumMap, unrecognizedValue);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object key) {
            RealValue realvalue = this.a.get(key);
            if (realvalue == null) {
                return null;
            }
            return this.b.doForward(realvalue);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            RealValue realvaluePut = this.a.put(k, this.b.doBackward(v));
            if (realvaluePut == null) {
                return null;
            }
            return this.b.doForward(realvaluePut);
        }
    }

    public interface l<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        /* JADX INFO: renamed from: mutableCopyWithCapacity */
        l<E> mutableCopyWithCapacity2(int capacity);
    }

    static {
        byte[] bArr = new byte[0];
        e = bArr;
        f = ByteBuffer.wrap(bArr);
        g = n42.newInstance(bArr);
    }

    private bx7() {
    }

    public static <T> T a(T obj) {
        obj.getClass();
        return obj;
    }

    public static <T> T b(T obj, String message) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(message);
    }

    public static byte[] byteArrayDefaultValue(String bytes) {
        return bytes.getBytes(c);
    }

    public static ByteBuffer byteBufferDefaultValue(String bytes) {
        return ByteBuffer.wrap(byteArrayDefaultValue(bytes));
    }

    public static vi1 bytesDefaultValue(String bytes) {
        return vi1.copyFrom(bytes.getBytes(c));
    }

    public static int c(byte[] bytes, int offset, int length) {
        int iE = e(length, bytes, offset, length);
        if (iE == 0) {
            return 1;
        }
        return iE;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer source) {
        ByteBuffer byteBufferDuplicate = source.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static Object d(Object destination, Object source) {
        return ((lca) destination).toBuilder().mergeFrom((lca) source).buildPartial();
    }

    public static int e(int h2, byte[] bytes, int offset, int length) {
        for (int i2 = offset; i2 < offset + length; i2++) {
            h2 = (h2 * 31) + bytes[i2];
        }
        return h2;
    }

    public static boolean equals(List<byte[]> a2, List<byte[]> b2) {
        if (a2.size() != b2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < a2.size(); i2++) {
            if (!Arrays.equals(a2.get(i2), b2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer a2, ByteBuffer b2) {
        if (a2.capacity() != b2.capacity()) {
            return false;
        }
        ByteBuffer byteBufferDuplicate = a2.duplicate();
        w58.a(byteBufferDuplicate);
        ByteBuffer byteBufferDuplicate2 = b2.duplicate();
        w58.a(byteBufferDuplicate2);
        return byteBufferDuplicate.equals(byteBufferDuplicate2);
    }

    public static <T extends lca> T getDefaultInstance(Class<T> clazz) {
        try {
            Method method = clazz.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e2) {
            throw new RuntimeException("Failed to get default instance for " + clazz, e2);
        }
    }

    public static int hashBoolean(boolean b2) {
        return b2 ? 1231 : 1237;
    }

    public static int hashCode(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + hashCode(it.next());
        }
        return iHashCode;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iHashCodeByteBuffer = 1;
        while (it.hasNext()) {
            iHashCodeByteBuffer = (iHashCodeByteBuffer * 31) + hashCodeByteBuffer(it.next());
        }
        return iHashCodeByteBuffer;
    }

    public static int hashEnum(c e2) {
        return e2.getNumber();
    }

    public static int hashEnumList(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashLong(long n) {
        return (int) (n ^ (n >>> 32));
    }

    public static boolean isValidUtf8(vi1 byteString) {
        return byteString.isValidUtf8();
    }

    public static String stringDefaultValue(String bytes) {
        return new String(bytes.getBytes(c), b);
    }

    public static byte[] toByteArray(String value) {
        return value.getBytes(b);
    }

    public static String toStringUtf8(byte[] bytes) {
        return new String(bytes, b);
    }

    public static boolean isValidUtf8(byte[] byteArray) {
        return u7h.m(byteArray);
    }

    public static int hashCode(byte[] bytes) {
        return c(bytes, 0, bytes.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer bytes) {
        if (bytes.hasArray()) {
            int iE = e(bytes.capacity(), bytes.array(), bytes.arrayOffset(), bytes.capacity());
            if (iE == 0) {
                return 1;
            }
            return iE;
        }
        int iCapacity = bytes.capacity() <= 4096 ? bytes.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = bytes.duplicate();
        w58.a(byteBufferDuplicate);
        int iCapacity2 = bytes.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = e(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> a2, List<ByteBuffer> b2) {
        if (a2.size() != b2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < a2.size(); i2++) {
            if (!equalsByteBuffer(a2.get(i2), b2.get(i2))) {
                return false;
            }
        }
        return true;
    }
}
