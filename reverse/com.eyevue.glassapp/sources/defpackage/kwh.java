package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class kwh {
    public static final int a = 4;
    public static final int b = 8;
    public static final int c = 5;
    public static final int d = 10;
    public static final int e = 10;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 5;
    public static final int l = 3;
    public static final int m = 7;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = a(1, 3);
    public static final int r = a(1, 4);
    public static final int s = a(2, 0);
    public static final int t = a(3, 2);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.F.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.H.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[b.Q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[b.X.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[b.Z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[b.g1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[b.h1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[b.i1.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[b.L.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[b.M.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[b.N.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[b.Y.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class b {
        public static final b C;
        public static final b F;
        public static final b H;
        public static final b L;
        public static final b M;
        public static final b N;
        public static final b Q;
        public static final b X;
        public static final b Y;
        public static final b Z;
        public static final b c;
        public static final b d;
        public static final b e;
        public static final b f;
        public static final b g1;
        public static final b h1;
        public static final b i1;
        public static final /* synthetic */ b[] j1;
        public static final b m;
        public final c a;
        public final int b;

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // kwh.b
            public boolean isPackable() {
                return false;
            }
        }

        /* JADX INFO: renamed from: kwh$b$b, reason: collision with other inner class name */
        public final enum C0478b extends b {
            public C0478b(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // kwh.b
            public boolean isPackable() {
                return false;
            }
        }

        public final enum c extends b {
            public c(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // kwh.b
            public boolean isPackable() {
                return false;
            }
        }

        public final enum d extends b {
            public d(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // kwh.b
            public boolean isPackable() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            m = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            C = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            F = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            H = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            L = aVar;
            c cVar3 = c.MESSAGE;
            C0478b c0478b = new C0478b("GROUP", 9, cVar3, 3);
            M = c0478b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            N = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            Q = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            X = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            Y = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            Z = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            g1 = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            h1 = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            i1 = bVar14;
            j1 = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0478b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public /* synthetic */ b(String str, int i, c cVar, int i2, a aVar) {
            this(str, i, cVar, i2);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) j1.clone();
        }

        public c getJavaType() {
            return this.a;
        }

        public int getWireType() {
            return this.b;
        }

        public boolean isPackable() {
            return true;
        }

        private b(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
            super($enum$name, $enum$ordinal);
            this.a = javaType;
            this.b = wireType;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ui1.e),
        ENUM(null),
        MESSAGE(null);

        public final Object a;

        c(final Object defaultDefault) {
            this.a = defaultDefault;
        }

        public Object a() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class d {
        public static final d a;
        public static final d b;
        public static final d c;
        public static final /* synthetic */ d[] d;

        public final enum a extends d {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kwh.d
            public Object a(o42 input) throws IOException {
                return input.readString();
            }
        }

        public final enum b extends d {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kwh.d
            public Object a(o42 input) throws IOException {
                return input.readStringRequireUtf8();
            }
        }

        public final enum c extends d {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kwh.d
            public Object a(o42 input) throws IOException {
                return input.readBytes();
            }
        }

        static {
            a aVar = new a("LOOSE", 0);
            a = aVar;
            b bVar = new b("STRICT", 1);
            b = bVar;
            c cVar = new c("LAZY", 2);
            c = cVar;
            d = new d[]{aVar, bVar, cVar};
        }

        private d(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) d.clone();
        }

        public abstract Object a(o42 input) throws IOException;

        public /* synthetic */ d(String str, int i, a aVar) {
            this(str, i);
        }
    }

    private kwh() {
    }

    public static int a(final int fieldNumber, final int wireType) {
        return (fieldNumber << 3) | wireType;
    }

    public static Object b(o42 input, b type, d utf8Validation) throws IOException {
        switch (a.a[type.ordinal()]) {
            case 1:
                return Double.valueOf(input.readDouble());
            case 2:
                return Float.valueOf(input.readFloat());
            case 3:
                return Long.valueOf(input.readInt64());
            case 4:
                return Long.valueOf(input.readUInt64());
            case 5:
                return Integer.valueOf(input.readInt32());
            case 6:
                return Long.valueOf(input.readFixed64());
            case 7:
                return Integer.valueOf(input.readFixed32());
            case 8:
                return Boolean.valueOf(input.readBool());
            case 9:
                return input.readBytes();
            case 10:
                return Integer.valueOf(input.readUInt32());
            case 11:
                return Integer.valueOf(input.readSFixed32());
            case 12:
                return Long.valueOf(input.readSFixed64());
            case 13:
                return Integer.valueOf(input.readSInt32());
            case 14:
                return Long.valueOf(input.readSInt64());
            case 15:
                return utf8Validation.a(input);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int getTagFieldNumber(final int tag) {
        return tag >>> 3;
    }

    public static int getTagWireType(final int tag) {
        return tag & 7;
    }
}
