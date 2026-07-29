package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class lg5 implements Comparable<lg5> {
    public final boolean C;
    public final iob F;
    public final Field H;
    public final Class<?> L;
    public final Object M;
    public final bx7.e N;
    public final Field a;
    public final eh5 b;
    public final Class<?> c;
    public final int d;
    public final Field e;
    public final int f;
    public final boolean m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[eh5.values().length];
            a = iArr;
            try {
                iArr[eh5.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[eh5.l1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[eh5.v1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[eh5.R1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {
        public Field a;
        public eh5 b;
        public int c;
        public Field d;
        public int e;
        public boolean f;
        public boolean g;
        public iob h;
        public Class<?> i;
        public Object j;
        public bx7.e k;
        public Field l;

        public /* synthetic */ b(a aVar) {
            this();
        }

        public lg5 build() {
            iob iobVar = this.h;
            if (iobVar != null) {
                return lg5.forOneofMemberField(this.c, this.b, iobVar, this.i, this.g, this.k);
            }
            Object obj = this.j;
            if (obj != null) {
                return lg5.forMapField(this.a, this.c, obj, this.k);
            }
            Field field = this.d;
            if (field != null) {
                return this.f ? lg5.forLegacyRequiredField(this.a, this.c, this.b, field, this.e, this.g, this.k) : lg5.forExplicitPresenceField(this.a, this.c, this.b, field, this.e, this.g, this.k);
            }
            bx7.e eVar = this.k;
            if (eVar != null) {
                Field field2 = this.l;
                return field2 == null ? lg5.forFieldWithEnumVerifier(this.a, this.c, this.b, eVar) : lg5.forPackedFieldWithEnumVerifier(this.a, this.c, this.b, eVar, field2);
            }
            Field field3 = this.l;
            return field3 == null ? lg5.forField(this.a, this.c, this.b, this.g) : lg5.forPackedField(this.a, this.c, this.b, field3);
        }

        public b withCachedSizeField(Field cachedSizeField) {
            this.l = cachedSizeField;
            return this;
        }

        public b withEnforceUtf8(boolean enforceUtf8) {
            this.g = enforceUtf8;
            return this;
        }

        public b withEnumVerifier(bx7.e enumVerifier) {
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

        public b withOneof(iob oneof, Class<?> oneofStoredType) {
            if (this.a != null || this.d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.h = oneof;
            this.i = oneofStoredType;
            return this;
        }

        public b withPresence(Field presenceField, int presenceMask) {
            this.d = (Field) bx7.b(presenceField, "presenceField");
            this.e = presenceMask;
            return this;
        }

        public b withRequired(boolean required) {
            this.f = required;
            return this;
        }

        public b withType(eh5 type) {
            this.b = type;
            return this;
        }

        private b() {
        }
    }

    private lg5(Field field, int fieldNumber, eh5 type, Class<?> messageClass, Field presenceField, int presenceMask, boolean required, boolean enforceUtf8, iob oneof, Class<?> oneofStoredType, Object mapDefaultEntry, bx7.e enumVerifier, Field cachedSizeField) {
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

    public static lg5 forExplicitPresenceField(Field field, int fieldNumber, eh5 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, bx7.e enumVerifier) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        bx7.b(fieldType, "fieldType");
        bx7.b(presenceField, "presenceField");
        if (presenceField == null || isExactlyOneBitSet(presenceMask)) {
            return new lg5(field, fieldNumber, fieldType, null, presenceField, presenceMask, false, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + presenceMask);
    }

    public static lg5 forField(Field field, int fieldNumber, eh5 fieldType, boolean enforceUtf8) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        bx7.b(fieldType, "fieldType");
        if (fieldType == eh5.v1 || fieldType == eh5.R1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new lg5(field, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, null, null, null, null, null);
    }

    public static lg5 forFieldWithEnumVerifier(Field field, int fieldNumber, eh5 fieldType, bx7.e enumVerifier) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        return new lg5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    public static lg5 forLegacyRequiredField(Field field, int fieldNumber, eh5 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, bx7.e enumVerifier) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        bx7.b(fieldType, "fieldType");
        bx7.b(presenceField, "presenceField");
        if (presenceField == null || isExactlyOneBitSet(presenceMask)) {
            return new lg5(field, fieldNumber, fieldType, null, presenceField, presenceMask, true, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + presenceMask);
    }

    public static lg5 forMapField(Field field, int fieldNumber, Object mapDefaultEntry, bx7.e enumVerifier) {
        bx7.b(mapDefaultEntry, "mapDefaultEntry");
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        return new lg5(field, fieldNumber, eh5.S1, null, null, 0, false, true, null, null, mapDefaultEntry, enumVerifier, null);
    }

    public static lg5 forOneofMemberField(int fieldNumber, eh5 fieldType, iob oneof, Class<?> oneofStoredType, boolean enforceUtf8, bx7.e enumVerifier) {
        checkFieldNumber(fieldNumber);
        bx7.b(fieldType, "fieldType");
        bx7.b(oneof, "oneof");
        bx7.b(oneofStoredType, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new lg5(null, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, oneof, oneofStoredType, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + fieldNumber + " is of type " + fieldType);
    }

    public static lg5 forPackedField(Field field, int fieldNumber, eh5 fieldType, Field cachedSizeField) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        bx7.b(fieldType, "fieldType");
        if (fieldType == eh5.v1 || fieldType == eh5.R1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new lg5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, null, cachedSizeField);
    }

    public static lg5 forPackedFieldWithEnumVerifier(Field field, int fieldNumber, eh5 fieldType, bx7.e enumVerifier, Field cachedSizeField) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        return new lg5(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, cachedSizeField);
    }

    public static lg5 forRepeatedMessageField(Field field, int fieldNumber, eh5 fieldType, Class<?> messageClass) {
        checkFieldNumber(fieldNumber);
        bx7.b(field, "field");
        bx7.b(fieldType, "fieldType");
        bx7.b(messageClass, "messageClass");
        return new lg5(field, fieldNumber, fieldType, messageClass, null, 0, false, false, null, null, null, null, null);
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

    public bx7.e getEnumVerifier() {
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

    public iob getOneof() {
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

    public eh5 getType() {
        return this.b;
    }

    public boolean isEnforceUtf8() {
        return this.C;
    }

    public boolean isRequired() {
        return this.m;
    }

    @Override // java.lang.Comparable
    public int compareTo(lg5 o) {
        return this.d - o.d;
    }
}
