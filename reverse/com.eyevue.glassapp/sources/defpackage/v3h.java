package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public final class v3h {
    public static final Unsafe a = I();
    public static final Class<?> b = jo.a();
    public static final boolean c = p(Long.TYPE);
    public static final boolean d = p(Integer.TYPE);
    public static final e e = getMemoryAccessor();
    public static final boolean f = supportsUnsafeByteBufferOperations();
    public static final boolean g = supportsUnsafeArrayOperations();
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final long t;
    public static final long u;
    public static final int v = 8;
    public static final int w = 7;
    public static final int x;
    public static final boolean y;

    public class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    public static final class b extends e {
        public static final long b = -1;

        public b(Unsafe unsafe) {
            super(unsafe);
        }

        private static int smallAddress(long address) {
            return (int) address;
        }

        @Override // v3h.e
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public boolean getBoolean(Object target, long offset) {
            return v3h.y ? v3h.getBooleanBigEndian(target, offset) : v3h.getBooleanLittleEndian(target, offset);
        }

        @Override // v3h.e
        public byte getByte(Object target, long offset) {
            return v3h.y ? v3h.getByteBigEndian(target, offset) : v3h.getByteLittleEndian(target, offset);
        }

        @Override // v3h.e
        public double getDouble(Object target, long offset) {
            return Double.longBitsToDouble(getLong(target, offset));
        }

        @Override // v3h.e
        public float getFloat(Object target, long offset) {
            return Float.intBitsToFloat(getInt(target, offset));
        }

        @Override // v3h.e
        public int getInt(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public long getLong(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public Object getStaticObject(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // v3h.e
        public void putBoolean(Object target, long offset, boolean value) {
            if (v3h.y) {
                v3h.putBooleanBigEndian(target, offset, value);
            } else {
                v3h.putBooleanLittleEndian(target, offset, value);
            }
        }

        @Override // v3h.e
        public void putByte(Object target, long offset, byte value) {
            if (v3h.y) {
                v3h.putByteBigEndian(target, offset, value);
            } else {
                v3h.putByteLittleEndian(target, offset, value);
            }
        }

        @Override // v3h.e
        public void putDouble(Object target, long offset, double value) {
            putLong(target, offset, Double.doubleToLongBits(value));
        }

        @Override // v3h.e
        public void putFloat(Object target, long offset, float value) {
            putInt(target, offset, Float.floatToIntBits(value));
        }

        @Override // v3h.e
        public void putInt(long address, int value) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public void putLong(long address, long value) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // v3h.e
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public byte getByte(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public void putByte(long address, byte value) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // v3h.e
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public boolean getBoolean(Object target, long offset) {
            return v3h.y ? v3h.getBooleanBigEndian(target, offset) : v3h.getBooleanLittleEndian(target, offset);
        }

        @Override // v3h.e
        public byte getByte(Object target, long offset) {
            return v3h.y ? v3h.getByteBigEndian(target, offset) : v3h.getByteLittleEndian(target, offset);
        }

        @Override // v3h.e
        public double getDouble(Object target, long offset) {
            return Double.longBitsToDouble(getLong(target, offset));
        }

        @Override // v3h.e
        public float getFloat(Object target, long offset) {
            return Float.intBitsToFloat(getInt(target, offset));
        }

        @Override // v3h.e
        public int getInt(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public long getLong(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public Object getStaticObject(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // v3h.e
        public void putBoolean(Object target, long offset, boolean value) {
            if (v3h.y) {
                v3h.putBooleanBigEndian(target, offset, value);
            } else {
                v3h.putBooleanLittleEndian(target, offset, value);
            }
        }

        @Override // v3h.e
        public void putByte(Object target, long offset, byte value) {
            if (v3h.y) {
                v3h.putByteBigEndian(target, offset, value);
            } else {
                v3h.putByteLittleEndian(target, offset, value);
            }
        }

        @Override // v3h.e
        public void putDouble(Object target, long offset, double value) {
            putLong(target, offset, Double.doubleToLongBits(value));
        }

        @Override // v3h.e
        public void putFloat(Object target, long offset, float value) {
            putInt(target, offset, Float.floatToIntBits(value));
        }

        @Override // v3h.e
        public void putInt(long address, int value) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public void putLong(long address, long value) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // v3h.e
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public byte getByte(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // v3h.e
        public void putByte(long address, byte value) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // v3h.e
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            this.a.copyMemory((Object) null, srcOffset, target, v3h.h + targetIndex, length);
        }

        @Override // v3h.e
        public boolean getBoolean(Object target, long offset) {
            return this.a.getBoolean(target, offset);
        }

        @Override // v3h.e
        public byte getByte(Object target, long offset) {
            return this.a.getByte(target, offset);
        }

        @Override // v3h.e
        public double getDouble(Object target, long offset) {
            return this.a.getDouble(target, offset);
        }

        @Override // v3h.e
        public float getFloat(Object target, long offset) {
            return this.a.getFloat(target, offset);
        }

        @Override // v3h.e
        public int getInt(long address) {
            return this.a.getInt(address);
        }

        @Override // v3h.e
        public long getLong(long address) {
            return this.a.getLong(address);
        }

        @Override // v3h.e
        public Object getStaticObject(Field field) {
            return getObject(this.a.staticFieldBase(field), this.a.staticFieldOffset(field));
        }

        @Override // v3h.e
        public void putBoolean(Object target, long offset, boolean value) {
            this.a.putBoolean(target, offset, value);
        }

        @Override // v3h.e
        public void putByte(Object target, long offset, byte value) {
            this.a.putByte(target, offset, value);
        }

        @Override // v3h.e
        public void putDouble(Object target, long offset, double value) {
            this.a.putDouble(target, offset, value);
        }

        @Override // v3h.e
        public void putFloat(Object target, long offset, float value) {
            this.a.putFloat(target, offset, value);
        }

        @Override // v3h.e
        public void putInt(long address, int value) {
            this.a.putInt(address, value);
        }

        @Override // v3h.e
        public void putLong(long address, long value) {
            this.a.putLong(address, value);
        }

        @Override // v3h.e
        public boolean supportsUnsafeArrayOperations() {
            if (!super.supportsUnsafeArrayOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                v3h.logMissingMethod(th);
                return false;
            }
        }

        @Override // v3h.e
        public boolean supportsUnsafeByteBufferOperations() {
            if (!super.supportsUnsafeByteBufferOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                v3h.logMissingMethod(th);
                return false;
            }
        }

        @Override // v3h.e
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            this.a.copyMemory(src, v3h.h + srcIndex, (Object) null, targetOffset, length);
        }

        @Override // v3h.e
        public byte getByte(long address) {
            return this.a.getByte(address);
        }

        @Override // v3h.e
        public void putByte(long address, byte value) {
            this.a.putByte(address, value);
        }
    }

    public static abstract class e {
        public Unsafe a;

        public e(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int arrayBaseOffset(Class<?> clazz) {
            return this.a.arrayBaseOffset(clazz);
        }

        public final int arrayIndexScale(Class<?> clazz) {
            return this.a.arrayIndexScale(clazz);
        }

        public abstract void copyMemory(long srcOffset, byte[] target, long targetIndex, long length);

        public abstract void copyMemory(byte[] src, long srcIndex, long targetOffset, long length);

        public abstract boolean getBoolean(Object target, long offset);

        public abstract byte getByte(long address);

        public abstract byte getByte(Object target, long offset);

        public abstract double getDouble(Object target, long offset);

        public abstract float getFloat(Object target, long offset);

        public abstract int getInt(long address);

        public final int getInt(Object target, long offset) {
            return this.a.getInt(target, offset);
        }

        public abstract long getLong(long address);

        public final long getLong(Object target, long offset) {
            return this.a.getLong(target, offset);
        }

        public final Object getObject(Object target, long offset) {
            return this.a.getObject(target, offset);
        }

        public abstract Object getStaticObject(Field field);

        public final long objectFieldOffset(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void putBoolean(Object target, long offset, boolean value);

        public abstract void putByte(long address, byte value);

        public abstract void putByte(Object target, long offset, byte value);

        public abstract void putDouble(Object target, long offset, double value);

        public abstract void putFloat(Object target, long offset, float value);

        public abstract void putInt(long address, int value);

        public final void putInt(Object target, long offset, int value) {
            this.a.putInt(target, offset, value);
        }

        public abstract void putLong(long address, long value);

        public final void putLong(Object target, long offset, long value) {
            this.a.putLong(target, offset, value);
        }

        public final void putObject(Object target, long offset, Object value) {
            this.a.putObject(target, offset, value);
        }

        public boolean supportsUnsafeArrayOperations() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                v3h.logMissingMethod(th);
                return false;
            }
        }

        public boolean supportsUnsafeByteBufferOperations() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return v3h.bufferAddressField() != null;
            } catch (Throwable th) {
                v3h.logMissingMethod(th);
                return false;
            }
        }
    }

    static {
        long jArrayBaseOffset = arrayBaseOffset(byte[].class);
        h = jArrayBaseOffset;
        i = arrayBaseOffset(boolean[].class);
        j = arrayIndexScale(boolean[].class);
        k = arrayBaseOffset(int[].class);
        l = arrayIndexScale(int[].class);
        m = arrayBaseOffset(long[].class);
        n = arrayIndexScale(long[].class);
        o = arrayBaseOffset(float[].class);
        p = arrayIndexScale(float[].class);
        q = arrayBaseOffset(double[].class);
        r = arrayIndexScale(double[].class);
        s = arrayBaseOffset(Object[].class);
        t = arrayIndexScale(Object[].class);
        u = fieldOffset(bufferAddressField());
        x = (int) (jArrayBaseOffset & 7);
        y = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private v3h() {
    }

    public static int A(Object target, long offset) {
        return e.getInt(target, offset);
    }

    public static int B(int[] target, long index) {
        return e.getInt(target, k + (index * l));
    }

    public static long C(long address) {
        return e.getLong(address);
    }

    public static long D(Object target, long offset) {
        return e.getLong(target, offset);
    }

    public static long E(long[] target, long index) {
        return e.getLong(target, m + (index * n));
    }

    public static Object F(Object target, long offset) {
        return e.getObject(target, offset);
    }

    public static Object G(Object[] target, long index) {
        return e.getObject(target, s + (index * t));
    }

    public static Object H(Field field) {
        return e.getStaticObject(field);
    }

    public static Unsafe I() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean J() {
        return g;
    }

    public static boolean K() {
        return f;
    }

    public static boolean L() {
        return c;
    }

    public static int M(byte[] left, int leftOff, byte[] right, int rightOff, int length) {
        if (leftOff < 0 || rightOff < 0 || length < 0 || leftOff + length > left.length || rightOff + length > right.length) {
            throw new IndexOutOfBoundsException();
        }
        int i2 = 0;
        if (g) {
            for (int i3 = (x + leftOff) & 7; i2 < length && (i3 & 7) != 0; i3++) {
                if (left[leftOff + i2] != right[rightOff + i2]) {
                    return i2;
                }
                i2++;
            }
            int i4 = ((length - i2) & (-8)) + i2;
            while (i2 < i4) {
                long j2 = h;
                long j3 = i2;
                long jD = D(left, ((long) leftOff) + j2 + j3);
                long jD2 = D(right, j2 + ((long) rightOff) + j3);
                if (jD != jD2) {
                    return i2 + firstDifferingByteIndexNativeEndian(jD, jD2);
                }
                i2 += 8;
            }
        }
        while (i2 < length) {
            if (left[leftOff + i2] != right[rightOff + i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static long N(Field field) {
        return e.objectFieldOffset(field);
    }

    public static void O(Object target, long offset, boolean value) {
        e.putBoolean(target, offset, value);
    }

    public static void P(boolean[] target, long index, boolean value) {
        e.putBoolean(target, i + (index * j), value);
    }

    public static void Q(long address, byte value) {
        e.putByte(address, value);
    }

    public static void R(Object target, long offset, byte value) {
        e.putByte(target, offset, value);
    }

    public static void S(byte[] target, long index, byte value) {
        e.putByte(target, h + index, value);
    }

    public static void T(Object target, long offset, double value) {
        e.putDouble(target, offset, value);
    }

    public static void U(double[] target, long index, double value) {
        e.putDouble(target, q + (index * r), value);
    }

    public static void V(Object target, long offset, float value) {
        e.putFloat(target, offset, value);
    }

    public static void W(float[] target, long index, float value) {
        e.putFloat(target, o + (index * p), value);
    }

    public static void X(long address, int value) {
        e.putInt(address, value);
    }

    public static void Y(Object target, long offset, int value) {
        e.putInt(target, offset, value);
    }

    public static void Z(int[] target, long index, int value) {
        e.putInt(target, k + (index * l), value);
    }

    public static void a0(long address, long value) {
        e.putLong(address, value);
    }

    private static int arrayBaseOffset(Class<?> clazz) {
        if (g) {
            return e.arrayBaseOffset(clazz);
        }
        return -1;
    }

    private static int arrayIndexScale(Class<?> clazz) {
        if (g) {
            return e.arrayIndexScale(clazz);
        }
        return -1;
    }

    public static void b0(Object target, long offset, long value) {
        e.putLong(target, offset, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field bufferAddressField() {
        Field field;
        if (jo.b() && (field = field(Buffer.class, "effectiveDirectAddress")) != null) {
            return field;
        }
        Field field2 = field(Buffer.class, brb.c);
        if (field2 == null || field2.getType() != Long.TYPE) {
            return null;
        }
        return field2;
    }

    public static void c0(long[] target, long index, long value) {
        e.putLong(target, m + (index * n), value);
    }

    public static void d0(Object target, long offset, Object value) {
        e.putObject(target, offset, value);
    }

    public static void e0(Object[] target, long index, Object value) {
        e.putObject(target, s + (index * t), value);
    }

    private static Field field(Class<?> clazz, String fieldName) {
        try {
            return clazz.getDeclaredField(fieldName);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long fieldOffset(Field field) {
        e eVar;
        if (field == null || (eVar = e) == null) {
            return -1L;
        }
        return eVar.objectFieldOffset(field);
    }

    private static int firstDifferingByteIndexNativeEndian(long left, long right) {
        return (y ? Long.numberOfLeadingZeros(left ^ right) : Long.numberOfTrailingZeros(left ^ right)) >> 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanBigEndian(Object target, long offset) {
        return getByteBigEndian(target, offset) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanLittleEndian(Object target, long offset) {
        return getByteLittleEndian(target, offset) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteBigEndian(Object target, long offset) {
        return (byte) ((A(target, (-4) & offset) >>> ((int) (((~offset) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteLittleEndian(Object target, long offset) {
        return (byte) ((A(target, (-4) & offset) >>> ((int) ((offset & 3) << 3))) & 255);
    }

    private static e getMemoryAccessor() {
        Unsafe unsafe = a;
        if (unsafe == null) {
            return null;
        }
        if (!jo.b()) {
            return new d(unsafe);
        }
        if (c) {
            return new c(unsafe);
        }
        if (d) {
            return new b(unsafe);
        }
        return null;
    }

    public static long k(ByteBuffer buffer) {
        return e.getLong(buffer, u);
    }

    public static <T> T l(Class<T> cls) {
        try {
            return (T) a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logMissingMethod(Throwable e2) {
        Logger.getLogger(v3h.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + e2);
    }

    public static void m(long srcOffset, byte[] target, long targetIndex, long length) {
        e.copyMemory(srcOffset, target, targetIndex, length);
    }

    public static void n(byte[] src, long srcIndex, long targetOffset, long length) {
        e.copyMemory(src, srcIndex, targetOffset, length);
    }

    public static void o(byte[] src, long srcIndex, byte[] target, long targetIndex, long length) {
        System.arraycopy(src, (int) srcIndex, target, (int) targetIndex, (int) length);
    }

    public static boolean p(Class<?> addressClass) {
        if (!jo.b()) {
            return false;
        }
        try {
            Class<?> cls = b;
            Class cls2 = Boolean.TYPE;
            cls.getMethod("peekLong", addressClass, cls2);
            cls.getMethod("pokeLong", addressClass, Long.TYPE, cls2);
            Class cls3 = Integer.TYPE;
            cls.getMethod("pokeInt", addressClass, cls3, cls2);
            cls.getMethod("peekInt", addressClass, cls2);
            cls.getMethod("pokeByte", addressClass, Byte.TYPE);
            cls.getMethod("peekByte", addressClass);
            cls.getMethod("pokeByteArray", addressClass, byte[].class, cls3, cls3);
            cls.getMethod("peekByteArray", addressClass, byte[].class, cls3, cls3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanBigEndian(Object obj, long j2, boolean z) {
        putByteBigEndian(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanLittleEndian(Object obj, long j2, boolean z) {
        putByteLittleEndian(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteBigEndian(Object target, long offset, byte value) {
        long j2 = (-4) & offset;
        int iA = A(target, j2);
        int i2 = ((~((int) offset)) & 3) << 3;
        Y(target, j2, ((255 & value) << i2) | (iA & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteLittleEndian(Object target, long offset, byte value) {
        long j2 = (-4) & offset;
        int i2 = (((int) offset) & 3) << 3;
        Y(target, j2, ((255 & value) << i2) | (A(target, j2) & (~(255 << i2))));
    }

    public static boolean q(Object target, long offset) {
        return e.getBoolean(target, offset);
    }

    public static boolean r(boolean[] target, long index) {
        return e.getBoolean(target, i + (index * j));
    }

    public static byte s(long address) {
        return e.getByte(address);
    }

    private static boolean supportsUnsafeArrayOperations() {
        e eVar = e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeArrayOperations();
    }

    private static boolean supportsUnsafeByteBufferOperations() {
        e eVar = e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeByteBufferOperations();
    }

    public static byte t(Object target, long offset) {
        return e.getByte(target, offset);
    }

    public static byte u(byte[] target, long index) {
        return e.getByte(target, h + index);
    }

    public static double v(Object target, long offset) {
        return e.getDouble(target, offset);
    }

    public static double w(double[] target, long index) {
        return e.getDouble(target, q + (index * r));
    }

    public static float x(Object target, long offset) {
        return e.getFloat(target, offset);
    }

    public static float y(float[] target, long index) {
        return e.getFloat(target, o + (index * p));
    }

    public static int z(long address) {
        return e.getInt(address);
    }
}
