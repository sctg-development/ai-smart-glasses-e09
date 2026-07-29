package androidx.work;

import android.util.Log;
import defpackage.fpd;
import defpackage.hug;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.nrf;
import defpackage.qqh;
import defpackage.u59;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final String b = u59.tagWithPrefix("Data");
    public static final b c = new a().build();

    @nrf({"MinMaxConstant"})
    public static final int d = 10240;
    public Map<String, Object> a;

    public static final class a {
        public Map<String, Object> a = new HashMap();

        @kya
        public b build() throws Throwable {
            b bVar = new b((Map<String, ?>) this.a);
            b.toByteArrayInternal(bVar);
            return bVar;
        }

        @kya
        @fpd({fpd.a.LIBRARY_GROUP})
        public a put(@kya String key, @l1b Object value) {
            if (value == null) {
                this.a.put(key, null);
            } else {
                Class<?> cls = value.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.a.put(key, value);
                } else if (cls == boolean[].class) {
                    this.a.put(key, b.convertPrimitiveBooleanArray((boolean[]) value));
                } else if (cls == byte[].class) {
                    this.a.put(key, b.convertPrimitiveByteArray((byte[]) value));
                } else if (cls == int[].class) {
                    this.a.put(key, b.convertPrimitiveIntArray((int[]) value));
                } else if (cls == long[].class) {
                    this.a.put(key, b.convertPrimitiveLongArray((long[]) value));
                } else if (cls == float[].class) {
                    this.a.put(key, b.convertPrimitiveFloatArray((float[]) value));
                } else {
                    if (cls != double[].class) {
                        throw new IllegalArgumentException(String.format("Key %s has invalid type %s", key, cls));
                    }
                    this.a.put(key, b.convertPrimitiveDoubleArray((double[]) value));
                }
            }
            return this;
        }

        @kya
        public a putAll(@kya b data) {
            putAll(data.a);
            return this;
        }

        @kya
        public a putBoolean(@kya String key, boolean value) {
            this.a.put(key, Boolean.valueOf(value));
            return this;
        }

        @kya
        public a putBooleanArray(@kya String key, @kya boolean[] value) {
            this.a.put(key, b.convertPrimitiveBooleanArray(value));
            return this;
        }

        @kya
        public a putByte(@kya String key, byte value) {
            this.a.put(key, Byte.valueOf(value));
            return this;
        }

        @kya
        public a putByteArray(@kya String key, @kya byte[] value) {
            this.a.put(key, b.convertPrimitiveByteArray(value));
            return this;
        }

        @kya
        public a putDouble(@kya String key, double value) {
            this.a.put(key, Double.valueOf(value));
            return this;
        }

        @kya
        public a putDoubleArray(@kya String key, @kya double[] value) {
            this.a.put(key, b.convertPrimitiveDoubleArray(value));
            return this;
        }

        @kya
        public a putFloat(@kya String key, float value) {
            this.a.put(key, Float.valueOf(value));
            return this;
        }

        @kya
        public a putFloatArray(@kya String key, @kya float[] value) {
            this.a.put(key, b.convertPrimitiveFloatArray(value));
            return this;
        }

        @kya
        public a putInt(@kya String key, int value) {
            this.a.put(key, Integer.valueOf(value));
            return this;
        }

        @kya
        public a putIntArray(@kya String key, @kya int[] value) {
            this.a.put(key, b.convertPrimitiveIntArray(value));
            return this;
        }

        @kya
        public a putLong(@kya String key, long value) {
            this.a.put(key, Long.valueOf(value));
            return this;
        }

        @kya
        public a putLongArray(@kya String key, @kya long[] value) {
            this.a.put(key, b.convertPrimitiveLongArray(value));
            return this;
        }

        @kya
        public a putString(@kya String key, @l1b String value) {
            this.a.put(key, value);
            return this;
        }

        @kya
        public a putStringArray(@kya String key, @kya String[] value) {
            this.a.put(key, value);
            return this;
        }

        @kya
        public a putAll(@kya Map<String, Object> values) {
            for (Map.Entry<String, Object> entry : values.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public b() {
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Boolean[] convertPrimitiveBooleanArray(@kya boolean[] value) {
        Boolean[] boolArr = new Boolean[value.length];
        for (int i = 0; i < value.length; i++) {
            boolArr[i] = Boolean.valueOf(value[i]);
        }
        return boolArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Byte[] convertPrimitiveByteArray(@kya byte[] value) {
        Byte[] bArr = new Byte[value.length];
        for (int i = 0; i < value.length; i++) {
            bArr[i] = Byte.valueOf(value[i]);
        }
        return bArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Double[] convertPrimitiveDoubleArray(@kya double[] value) {
        Double[] dArr = new Double[value.length];
        for (int i = 0; i < value.length; i++) {
            dArr[i] = Double.valueOf(value[i]);
        }
        return dArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Float[] convertPrimitiveFloatArray(@kya float[] value) {
        Float[] fArr = new Float[value.length];
        for (int i = 0; i < value.length; i++) {
            fArr[i] = Float.valueOf(value[i]);
        }
        return fArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Integer[] convertPrimitiveIntArray(@kya int[] value) {
        Integer[] numArr = new Integer[value.length];
        for (int i = 0; i < value.length; i++) {
            numArr[i] = Integer.valueOf(value[i]);
        }
        return numArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static Long[] convertPrimitiveLongArray(@kya long[] value) {
        Long[] lArr = new Long[value.length];
        for (int i = 0; i < value.length; i++) {
            lArr[i] = Long.valueOf(value[i]);
        }
        return lArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static boolean[] convertToPrimitiveArray(@kya Boolean[] array) {
        boolean[] zArr = new boolean[array.length];
        for (int i = 0; i < array.length; i++) {
            zArr[i] = array[i].booleanValue();
        }
        return zArr;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @hug
    @kya
    public static b fromByteArray(@kya byte[] bytes) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable e;
        if (bytes.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i = objectInputStream.readInt(); i > 0; i--) {
                            map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException e2) {
                            Log.e(b, "Error in Data#fromByteArray: ", e2);
                        }
                        byteArrayInputStream.close();
                    } catch (IOException e3) {
                        e = e3;
                        Log.e(b, "Error in Data#fromByteArray: ", e);
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e4) {
                                Log.e(b, "Error in Data#fromByteArray: ", e4);
                            }
                        }
                        byteArrayInputStream.close();
                    } catch (ClassNotFoundException e5) {
                        e = e5;
                        Log.e(b, "Error in Data#fromByteArray: ", e);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        byteArrayInputStream.close();
                    }
                } catch (IOException e6) {
                    Log.e(b, "Error in Data#fromByteArray: ", e6);
                }
            } catch (IOException e7) {
                e = e7;
                Throwable th = e;
                objectInputStream = null;
                e = th;
                Log.e(b, "Error in Data#fromByteArray: ", e);
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                byteArrayInputStream.close();
                return new b(map);
            } catch (ClassNotFoundException e8) {
                e = e8;
                Throwable th2 = e;
                objectInputStream = null;
                e = th2;
                Log.e(b, "Error in Data#fromByteArray: ", e);
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                byteArrayInputStream.close();
                return new b(map);
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e9) {
                        Log.e(b, "Error in Data#fromByteArray: ", e9);
                    }
                }
                try {
                    byteArrayInputStream.close();
                    throw th;
                } catch (IOException e10) {
                    Log.e(b, "Error in Data#fromByteArray: ", e10);
                    throw th;
                }
            }
            return new b(map);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @hug
    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static byte[] toByteArrayInternal(@kya b data) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(data.size());
                    for (Map.Entry<String, Object> entry : data.a.entrySet()) {
                        objectOutputStream2.writeUTF(entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e) {
                        Log.e(b, "Error in Data#toByteArray: ", e);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        Log.e(b, "Error in Data#toByteArray: ", e2);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                } catch (IOException e3) {
                    e = e3;
                    objectOutputStream = objectOutputStream2;
                    Log.e(b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e4) {
                            Log.e(b, "Error in Data#toByteArray: ", e4);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e5) {
                        Log.e(b, "Error in Data#toByteArray: ", e5);
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e6) {
                            Log.e(b, "Error in Data#toByteArray: ", e6);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e7) {
                        Log.e(b, "Error in Data#toByteArray: ", e7);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e = e8;
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || b.class != o.getClass()) {
            return false;
        }
        b bVar = (b) o;
        Set<String> setKeySet = this.a.keySet();
        if (!setKeySet.equals(bVar.a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj = this.a.get(str);
            Object obj2 = bVar.a.get(str);
            if (!((obj == null || obj2 == null) ? obj == obj2 : ((obj instanceof Object[]) && (obj2 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj, (Object[]) obj2) : obj.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public boolean getBoolean(@kya String key, boolean defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : defaultValue;
    }

    @l1b
    public boolean[] getBooleanArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Boolean[]) {
            return convertToPrimitiveArray((Boolean[]) obj);
        }
        return null;
    }

    public byte getByte(@kya String key, byte defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Byte ? ((Byte) obj).byteValue() : defaultValue;
    }

    @l1b
    public byte[] getByteArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Byte[]) {
            return convertToPrimitiveArray((Byte[]) obj);
        }
        return null;
    }

    public double getDouble(@kya String key, double defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Double ? ((Double) obj).doubleValue() : defaultValue;
    }

    @l1b
    public double[] getDoubleArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Double[]) {
            return convertToPrimitiveArray((Double[]) obj);
        }
        return null;
    }

    public float getFloat(@kya String key, float defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Float ? ((Float) obj).floatValue() : defaultValue;
    }

    @l1b
    public float[] getFloatArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Float[]) {
            return convertToPrimitiveArray((Float[]) obj);
        }
        return null;
    }

    public int getInt(@kya String key, int defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Integer ? ((Integer) obj).intValue() : defaultValue;
    }

    @l1b
    public int[] getIntArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Integer[]) {
            return convertToPrimitiveArray((Integer[]) obj);
        }
        return null;
    }

    @kya
    public Map<String, Object> getKeyValueMap() {
        return Collections.unmodifiableMap(this.a);
    }

    public long getLong(@kya String key, long defaultValue) {
        Object obj = this.a.get(key);
        return obj instanceof Long ? ((Long) obj).longValue() : defaultValue;
    }

    @l1b
    public long[] getLongArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof Long[]) {
            return convertToPrimitiveArray((Long[]) obj);
        }
        return null;
    }

    @l1b
    public String getString(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @l1b
    public String[] getStringArray(@kya String key) {
        Object obj = this.a.get(key);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    public <T> boolean hasKeyWithValueOfType(@kya String key, @kya Class<T> klass) {
        Object obj = this.a.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public int size() {
        return this.a.size();
    }

    @kya
    public byte[] toByteArray() {
        return toByteArrayInternal(this);
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.a.isEmpty()) {
            for (String str : this.a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append(qqh.e);
        return sb.toString();
    }

    public b(@kya b other) {
        this.a = new HashMap(other.a);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public b(@kya Map<String, ?> values) {
        this.a = new HashMap(values);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static byte[] convertToPrimitiveArray(@kya Byte[] array) {
        byte[] bArr = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            bArr[i] = array[i].byteValue();
        }
        return bArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static int[] convertToPrimitiveArray(@kya Integer[] array) {
        int[] iArr = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            iArr[i] = array[i].intValue();
        }
        return iArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static long[] convertToPrimitiveArray(@kya Long[] array) {
        long[] jArr = new long[array.length];
        for (int i = 0; i < array.length; i++) {
            jArr[i] = array[i].longValue();
        }
        return jArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static float[] convertToPrimitiveArray(@kya Float[] array) {
        float[] fArr = new float[array.length];
        for (int i = 0; i < array.length; i++) {
            fArr[i] = array[i].floatValue();
        }
        return fArr;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static double[] convertToPrimitiveArray(@kya Double[] array) {
        double[] dArr = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            dArr[i] = array[i].doubleValue();
        }
        return dArr;
    }
}
