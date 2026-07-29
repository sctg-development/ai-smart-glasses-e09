package defpackage;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public final class fy8 {
    public static final c a;
    public static final /* synthetic */ boolean b = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b implements c {
        public static final b a = new a("INSTANCE", 0);
        public static final /* synthetic */ b[] b = $values();

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // fy8.c
            public long getLongLittleEndian(byte[] source, int offset) {
                return z89.fromBytes(source[offset + 7], source[offset + 6], source[offset + 5], source[offset + 4], source[offset + 3], source[offset + 2], source[offset + 1], source[offset]);
            }

            @Override // fy8.c
            public void putLongLittleEndian(byte[] sink, int offset, long value) {
                long j = 255;
                for (int i = 0; i < 8; i++) {
                    sink[offset + i] = (byte) ((value & j) >> (i * 8));
                    j <<= 8;
                }
            }
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{a};
        }

        private b(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) b.clone();
        }
    }

    public interface c {
        long getLongLittleEndian(byte[] array, int offset);

        void putLongLittleEndian(byte[] array, int offset, long value);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class d implements c {
        public static final Unsafe c;
        public static final int d;
        public static final d a = new a("UNSAFE_LITTLE_ENDIAN", 0);
        public static final d b = new b("UNSAFE_BIG_ENDIAN", 1);
        public static final /* synthetic */ d[] e = $values();

        public final enum a extends d {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // fy8.c
            public long getLongLittleEndian(byte[] array, int offset) {
                return d.c.getLong(array, ((long) offset) + ((long) d.d));
            }

            @Override // fy8.c
            public void putLongLittleEndian(byte[] array, int offset, long value) {
                d.c.putLong(array, ((long) offset) + ((long) d.d), value);
            }
        }

        public final enum b extends d {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // fy8.c
            public long getLongLittleEndian(byte[] array, int offset) {
                return Long.reverseBytes(d.c.getLong(array, ((long) offset) + ((long) d.d)));
            }

            @Override // fy8.c
            public void putLongLittleEndian(byte[] array, int offset, long value) {
                d.c.putLong(array, ((long) offset) + ((long) d.d), Long.reverseBytes(value));
            }
        }

        private static /* synthetic */ d[] $values() {
            return new d[]{a, b};
        }

        static {
            Unsafe unsafe = getUnsafe();
            c = unsafe;
            d = unsafe.arrayBaseOffset(byte[].class);
            if (unsafe.arrayIndexScale(byte[].class) != 1) {
                throw new AssertionError();
            }
        }

        private d(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        private static Unsafe getUnsafe() {
            try {
                try {
                    return Unsafe.getUnsafe();
                } catch (PrivilegedActionException e2) {
                    throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
                }
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: gy8
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() {
                        return fy8.d.lambda$getUnsafe$0();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Unsafe lambda$getUnsafe$0() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) e.clone();
        }
    }

    static {
        c cVar = b.a;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                cVar = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? d.a : d.b;
            }
        } catch (Throwable unused) {
        }
        a = cVar;
    }

    private fy8() {
    }

    public static int a(byte[] source, int offset) {
        return ((source[offset + 3] & 255) << 24) | (source[offset] & 255) | ((source[offset + 1] & 255) << 8) | ((source[offset + 2] & 255) << 16);
    }

    public static long b(byte[] input, int offset) {
        return a.getLongLittleEndian(input, offset);
    }

    public static long c(byte[] input, int offset, int length) {
        int iMin = Math.min(length, 8);
        long j = 0;
        for (int i = 0; i < iMin; i++) {
            j |= (((long) input[offset + i]) & 255) << (i * 8);
        }
        return j;
    }

    public static void d(byte[] sink, int offset, long value) {
        a.putLongLittleEndian(sink, offset, value);
    }

    public static boolean e() {
        return a instanceof d;
    }
}
