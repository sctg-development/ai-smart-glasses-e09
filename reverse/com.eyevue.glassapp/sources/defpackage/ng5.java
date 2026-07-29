package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class ng5 implements Comparable<ng5> {
    public final boolean C;
    public final hob F;
    public final Field H;
    public final Class<?> L;
    public final Object M;
    public final cx7.f N;
    public final Field a;
    public final fh5 b;
    public final Class<?> c;
    public final int d;
    public final Field e;
    public final int f;
    public final boolean m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fh5.values().length];
            a = iArr;
            try {
                iArr[fh5.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fh5.l1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fh5.v1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fh5.R1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {
        public Field a;
        public fh5 b;
        public int c;
        public Field d;
        public int e;
        public boolean f;
        public boolean g;
        public hob h;
        public Class<?> i;
        public Object j;
        public cx7.f k;
        public Field l;

        public /* synthetic */ b(a aVar) {
            this();
        }

        public ng5 build() {
            hob hobVar = this.h;
            if (hobVar != null) {
                return ng5.forOneofMemberField(this.c, this.b, hobVar, this.i, this.g, this.k);
            }
            Object obj = this.j;
            if (obj != null) {
                return ng5.forMapField(this.a, this.c, obj, this.k);
            }
            Field field = this.d;
            if (field != null) {
                return this.f ? ng5.forLegacyRequiredField(this.a, this.c, this.b, field, this.e, this.g, this.k) : ng5.forExplicitPresenceField(this.a, this.c, this.b, field, this.e, this.g, this.k);
            }
            cx7.f fVar = this.k;
            if (fVar != null) {
                Field field2 = this.l;
                return field2 == null ? ng5.forFieldWithEnumVerifier(this.a, this.c, this.b, fVar) : ng5.forPackedFieldWithEnumVerifier(this.a, this.c, this.b, fVar, field2);
            }
            Field field3 = this.l;
            return field3 == null ? ng5.forField(this.a, this.c, this.b, this.g) : ng5.forPackedField(this.a, this.c, this.b, field3);
        }

        public b withCachedSizeField(Field cachedSizeField) {
            this.l = cachedSizeField;
            return this;
        }

        public b withEnforceUtf8(boolean enforceUtf8) {
            this.g = enforceUtf8;
            return this;
        }

        public b withEnumVerifier(cx7.f enumVerifier) {
            this.k = enumVerifier;
            return this;
        }

        public b withField(Field field) {
            if (this.h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.a = field;
            return this;
        }

        public b withFieldNumber(int fieldNumber) {
            this.c = fieldNumber;
            return this;
        }

        public b withMapDefaultEntry(Object mapDefaultEntry) {
            this.j = mapDefaultEntry;
            return this;
        }

        public b withOneof(hob oneof, Class<?> oneofStoredType) {
            if (this.a != null || this.d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.h = oneof;
            this.i = oneofStoredType;
            return this;
        }

        public b withPresence(Field presenceField, int presenceMask) {
            this.d = (Field) cx7.b(presenceField, "presenceField");
            this.e = presenceMask;
            return this;
        }

        public b withRequired(boolean required) {
            this.f = required;
            return this;
        }

        public b withType(fh5 type) {
            this.b = type;
            return this;
        }

        private b() {
        }
    }

    private ng5(Field field, int fieldNumber, fh5 type, Class<?> messageClass, Field presenceField, int presenceMask, boolean required, boolean enforceUtf8, hob oneof, Class<?> oneofStoredType, Object mapDefaultEntry, cx7.f enumVerifier, Field cachedSizeField) {
        this.a = field;
        this.b = type;
        this.c = messageClass;
        this.d = fieldNumber;
        this.e = presenceField;
        this.f = presenceMask;
        this.m = required;
        this.C = enforceUtf8;
        this.F = oneof;
        this.L = oneofStoredType;
        this.M = mapDefaultEntry;
        this.N = enumVerifier;
        this.H = cachedSizeField;
    }

    private static void checkFieldNumber(int fieldNumber) {
        if (fieldNumber > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + fieldNumber);
    }

    public static ng5 forExplicitPresenceField(Field field, int fieldNumber, fh5 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, cx7.f enumVerifier) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        cx7.b(fieldType, "fieldType");
        cx7.b(presenceField, "presenceField");
        if (presenceField == null || isExactlyOneBitSet(presenceMask)) {
            return new ng5(field, fieldNumber, fieldType, null, presenceField, presenceMask, false, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + presenceMask);
    }

    public static ng5 forField(Field field, int fieldNumber, fh5 fieldType, boolean enforceUtf8) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        cx7.b(fieldType, "fieldType");
        if (fieldType == fh5.v1 || fieldType == fh5.R1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new ng5(field, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, null, null, null, null, null);
    }

    public static ng5 forFieldWithEnumVerifier(Field field, int fieldNumber, fh5 fieldType, cx7.f enumVerifier) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        return new ng5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    public static ng5 forLegacyRequiredField(Field field, int fieldNumber, fh5 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, cx7.f enumVerifier) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        cx7.b(fieldType, "fieldType");
        cx7.b(presenceField, "presenceField");
        if (presenceField == null || isExactlyOneBitSet(presenceMask)) {
            return new ng5(field, fieldNumber, fieldType, null, presenceField, presenceMask, true, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + presenceMask);
    }

    public static ng5 forMapField(Field field, int fieldNumber, Object mapDefaultEntry, cx7.f enumVerifier) {
        cx7.b(mapDefaultEntry, "mapDefaultEntry");
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        return new ng5(field, fieldNumber, fh5.S1, null, null, 0, false, true, null, null, mapDefaultEntry, enumVerifier, null);
    }

    public static ng5 forOneofMemberField(int fieldNumber, fh5 fieldType, hob oneof, Class<?> oneofStoredType, boolean enforceUtf8, cx7.f enumVerifier) {
        checkFieldNumber(fieldNumber);
        cx7.b(fieldType, "fieldType");
        cx7.b(oneof, "oneof");
        cx7.b(oneofStoredType, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new ng5(null, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, oneof, oneofStoredType, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + fieldNumber + " is of type " + fieldType);
    }

    public static ng5 forPackedField(Field field, int fieldNumber, fh5 fieldType, Field cachedSizeField) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        cx7.b(fieldType, "fieldType");
        if (fieldType == fh5.v1 || fieldType == fh5.R1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new ng5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, null, cachedSizeField);
    }

    public static ng5 forPackedFieldWithEnumVerifier(Field field, int fieldNumber, fh5 fieldType, cx7.f enumVerifier, Field cachedSizeField) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        return new ng5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, cachedSizeField);
    }

    public static ng5 forRepeatedMessageField(Field field, int fieldNumber, fh5 fieldType, Class<?> messageClass) {
        checkFieldNumber(fieldNumber);
        cx7.b(field, "field");
        cx7.b(fieldType, "fieldType");
        cx7.b(messageClass, "messageClass");
        return new ng5(field, fieldNumber, fieldType, messageClass, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean isExactlyOneBitSet(int value) {
        return value != 0 && (value & (value + (-1))) == 0;
    }

    public static b newBuilder() {
        return new b(null);
    }

    public Field getCachedSizeField() {
        return this.H;
    }

    public cx7.f getEnumVerifier() {
        return this.N;
    }

    public Field getField() {
        return this.a;
    }

    public int getFieldNumber() {
        return this.d;
    }

    public Class<?> getListElementType() {
        return this.c;
    }

    public Object getMapDefaultEntry() {
        return this.M;
    }

    public Class<?> getMessageFieldClass() {
        int i = a.a[this.b.ordinal()];
        if (i == 1 || i == 2) {
            Field field = this.a;
            return field != null ? field.getType() : this.L;
        }
        if (i == 3 || i == 4) {
            return this.c;
        }
        return null;
    }

    public hob getOneof() {
        return this.F;
    }

    public Class<?> getOneofStoredType() {
        return this.L;
    }

    public Field getPresenceField() {
        return this.e;
    }

    public int getPresenceMask() {
        return this.f;
    }

    public fh5 getType() {
        return this.b;
    }

    public boolean isEnforceUtf8() {
        return this.C;
    }

    public boolean isRequired() {
        return this.m;
    }

    @Override // java.lang.Comparable
    public int compareTo(ng5 o) {
        return this.d - o.d;
    }
}
