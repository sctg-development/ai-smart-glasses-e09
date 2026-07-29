package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class fah extends nq6<fah, b> implements sah {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final fah DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile y0c<fah> PARSER = null;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nq6.i.values().length];
            a = iArr;
            try {
                iArr[nq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[nq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[nq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[nq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[nq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends nq6.b<fah, b> implements sah {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearArrayValue() {
            e();
            ((fah) this.b).clearArrayValue();
            return this;
        }

        public b clearBooleanValue() {
            e();
            ((fah) this.b).clearBooleanValue();
            return this;
        }

        public b clearBytesValue() {
            e();
            ((fah) this.b).clearBytesValue();
            return this;
        }

        public b clearDoubleValue() {
            e();
            ((fah) this.b).clearDoubleValue();
            return this;
        }

        public b clearGeoPointValue() {
            e();
            ((fah) this.b).clearGeoPointValue();
            return this;
        }

        public b clearIntegerValue() {
            e();
            ((fah) this.b).clearIntegerValue();
            return this;
        }

        public b clearMapValue() {
            e();
            ((fah) this.b).clearMapValue();
            return this;
        }

        public b clearNullValue() {
            e();
            ((fah) this.b).clearNullValue();
            return this;
        }

        public b clearReferenceValue() {
            e();
            ((fah) this.b).clearReferenceValue();
            return this;
        }

        public b clearStringValue() {
            e();
            ((fah) this.b).clearStringValue();
            return this;
        }

        public b clearTimestampValue() {
            e();
            ((fah) this.b).clearTimestampValue();
            return this;
        }

        public b clearValueType() {
            e();
            ((fah) this.b).clearValueType();
            return this;
        }

        @Override // defpackage.sah
        public k70 getArrayValue() {
            return ((fah) this.b).getArrayValue();
        }

        @Override // defpackage.sah
        public boolean getBooleanValue() {
            return ((fah) this.b).getBooleanValue();
        }

        @Override // defpackage.sah
        public ui1 getBytesValue() {
            return ((fah) this.b).getBytesValue();
        }

        @Override // defpackage.sah
        public double getDoubleValue() {
            return ((fah) this.b).getDoubleValue();
        }

        @Override // defpackage.sah
        public ph8 getGeoPointValue() {
            return ((fah) this.b).getGeoPointValue();
        }

        @Override // defpackage.sah
        public long getIntegerValue() {
            return ((fah) this.b).getIntegerValue();
        }

        @Override // defpackage.sah
        public fg9 getMapValue() {
            return ((fah) this.b).getMapValue();
        }

        @Override // defpackage.sah
        public f1b getNullValue() {
            return ((fah) this.b).getNullValue();
        }

        @Override // defpackage.sah
        public int getNullValueValue() {
            return ((fah) this.b).getNullValueValue();
        }

        @Override // defpackage.sah
        public String getReferenceValue() {
            return ((fah) this.b).getReferenceValue();
        }

        @Override // defpackage.sah
        public ui1 getReferenceValueBytes() {
            return ((fah) this.b).getReferenceValueBytes();
        }

        @Override // defpackage.sah
        public String getStringValue() {
            return ((fah) this.b).getStringValue();
        }

        @Override // defpackage.sah
        public ui1 getStringValueBytes() {
            return ((fah) this.b).getStringValueBytes();
        }

        @Override // defpackage.sah
        public scg getTimestampValue() {
            return ((fah) this.b).getTimestampValue();
        }

        @Override // defpackage.sah
        public c getValueTypeCase() {
            return ((fah) this.b).getValueTypeCase();
        }

        @Override // defpackage.sah
        public boolean hasArrayValue() {
            return ((fah) this.b).hasArrayValue();
        }

        @Override // defpackage.sah
        public boolean hasBooleanValue() {
            return ((fah) this.b).hasBooleanValue();
        }

        @Override // defpackage.sah
        public boolean hasBytesValue() {
            return ((fah) this.b).hasBytesValue();
        }

        @Override // defpackage.sah
        public boolean hasDoubleValue() {
            return ((fah) this.b).hasDoubleValue();
        }

        @Override // defpackage.sah
        public boolean hasGeoPointValue() {
            return ((fah) this.b).hasGeoPointValue();
        }

        @Override // defpackage.sah
        public boolean hasIntegerValue() {
            return ((fah) this.b).hasIntegerValue();
        }

        @Override // defpackage.sah
        public boolean hasMapValue() {
            return ((fah) this.b).hasMapValue();
        }

        @Override // defpackage.sah
        public boolean hasNullValue() {
            return ((fah) this.b).hasNullValue();
        }

        @Override // defpackage.sah
        public boolean hasReferenceValue() {
            return ((fah) this.b).hasReferenceValue();
        }

        @Override // defpackage.sah
        public boolean hasStringValue() {
            return ((fah) this.b).hasStringValue();
        }

        @Override // defpackage.sah
        public boolean hasTimestampValue() {
            return ((fah) this.b).hasTimestampValue();
        }

        public b mergeArrayValue(k70 k70Var) {
            e();
            ((fah) this.b).mergeArrayValue(k70Var);
            return this;
        }

        public b mergeGeoPointValue(ph8 ph8Var) {
            e();
            ((fah) this.b).mergeGeoPointValue(ph8Var);
            return this;
        }

        public b mergeMapValue(fg9 fg9Var) {
            e();
            ((fah) this.b).mergeMapValue(fg9Var);
            return this;
        }

        public b mergeTimestampValue(scg scgVar) {
            e();
            ((fah) this.b).mergeTimestampValue(scgVar);
            return this;
        }

        public b setArrayValue(k70 k70Var) {
            e();
            ((fah) this.b).setArrayValue(k70Var);
            return this;
        }

        public b setBooleanValue(boolean z) {
            e();
            ((fah) this.b).setBooleanValue(z);
            return this;
        }

        public b setBytesValue(ui1 ui1Var) {
            e();
            ((fah) this.b).setBytesValue(ui1Var);
            return this;
        }

        public b setDoubleValue(double d) {
            e();
            ((fah) this.b).setDoubleValue(d);
            return this;
        }

        public b setGeoPointValue(ph8 ph8Var) {
            e();
            ((fah) this.b).setGeoPointValue(ph8Var);
            return this;
        }

        public b setIntegerValue(long j) {
            e();
            ((fah) this.b).setIntegerValue(j);
            return this;
        }

        public b setMapValue(fg9 fg9Var) {
            e();
            ((fah) this.b).setMapValue(fg9Var);
            return this;
        }

        public b setNullValue(f1b f1bVar) {
            e();
            ((fah) this.b).setNullValue(f1bVar);
            return this;
        }

        public b setNullValueValue(int i) {
            e();
            ((fah) this.b).setNullValueValue(i);
            return this;
        }

        public b setReferenceValue(String str) {
            e();
            ((fah) this.b).setReferenceValue(str);
            return this;
        }

        public b setReferenceValueBytes(ui1 ui1Var) {
            e();
            ((fah) this.b).setReferenceValueBytes(ui1Var);
            return this;
        }

        public b setStringValue(String str) {
            e();
            ((fah) this.b).setStringValue(str);
            return this;
        }

        public b setStringValueBytes(ui1 ui1Var) {
            e();
            ((fah) this.b).setStringValueBytes(ui1Var);
            return this;
        }

        public b setTimestampValue(scg scgVar) {
            e();
            ((fah) this.b).setTimestampValue(scgVar);
            return this;
        }

        private b() {
            super(fah.DEFAULT_INSTANCE);
        }

        public b setArrayValue(k70.b bVar) {
            e();
            ((fah) this.b).setArrayValue(bVar.build());
            return this;
        }

        public b setGeoPointValue(ph8.b bVar) {
            e();
            ((fah) this.b).setGeoPointValue(bVar.build());
            return this;
        }

        public b setMapValue(fg9.b bVar) {
            e();
            ((fah) this.b).setMapValue(bVar.build());
            return this;
        }

        public b setTimestampValue(scg.b bVar) {
            e();
            ((fah) this.b).setTimestampValue(bVar.build());
            return this;
        }
    }

    public enum c {
        NULL_VALUE(11),
        BOOLEAN_VALUE(1),
        INTEGER_VALUE(2),
        DOUBLE_VALUE(3),
        TIMESTAMP_VALUE(10),
        STRING_VALUE(17),
        BYTES_VALUE(18),
        REFERENCE_VALUE(5),
        GEO_POINT_VALUE(8),
        ARRAY_VALUE(9),
        MAP_VALUE(6),
        VALUETYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return VALUETYPE_NOT_SET;
            }
            if (i == 1) {
                return BOOLEAN_VALUE;
            }
            if (i == 2) {
                return INTEGER_VALUE;
            }
            if (i == 3) {
                return DOUBLE_VALUE;
            }
            if (i == 5) {
                return REFERENCE_VALUE;
            }
            if (i == 6) {
                return MAP_VALUE;
            }
            if (i == 17) {
                return STRING_VALUE;
            }
            if (i == 18) {
                return BYTES_VALUE;
            }
            switch (i) {
                case 8:
                    return GEO_POINT_VALUE;
                case 9:
                    return ARRAY_VALUE;
                case 10:
                    return TIMESTAMP_VALUE;
                case 11:
                    return NULL_VALUE;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        fah fahVar = new fah();
        DEFAULT_INSTANCE = fahVar;
        nq6.h0(fah.class, fahVar);
    }

    private fah() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArrayValue() {
        if (this.valueTypeCase_ == 9) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBooleanValue() {
        if (this.valueTypeCase_ == 1) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBytesValue() {
        if (this.valueTypeCase_ == 18) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDoubleValue() {
        if (this.valueTypeCase_ == 3) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGeoPointValue() {
        if (this.valueTypeCase_ == 8) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntegerValue() {
        if (this.valueTypeCase_ == 2) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMapValue() {
        if (this.valueTypeCase_ == 6) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNullValue() {
        if (this.valueTypeCase_ == 11) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReferenceValue() {
        if (this.valueTypeCase_ == 5) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValue() {
        if (this.valueTypeCase_ == 17) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestampValue() {
        if (this.valueTypeCase_ == 10) {
            this.valueTypeCase_ = 0;
            this.valueType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValueType() {
        this.valueTypeCase_ = 0;
        this.valueType_ = null;
    }

    public static fah getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeArrayValue(k70 k70Var) {
        k70Var.getClass();
        if (this.valueTypeCase_ != 9 || this.valueType_ == k70.getDefaultInstance()) {
            this.valueType_ = k70Var;
        } else {
            this.valueType_ = k70.newBuilder((k70) this.valueType_).mergeFrom(k70Var).buildPartial();
        }
        this.valueTypeCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGeoPointValue(ph8 ph8Var) {
        ph8Var.getClass();
        if (this.valueTypeCase_ != 8 || this.valueType_ == ph8.getDefaultInstance()) {
            this.valueType_ = ph8Var;
        } else {
            this.valueType_ = ph8.newBuilder((ph8) this.valueType_).mergeFrom(ph8Var).buildPartial();
        }
        this.valueTypeCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMapValue(fg9 fg9Var) {
        fg9Var.getClass();
        if (this.valueTypeCase_ != 6 || this.valueType_ == fg9.getDefaultInstance()) {
            this.valueType_ = fg9Var;
        } else {
            this.valueType_ = fg9.newBuilder((fg9) this.valueType_).mergeFrom(fg9Var).buildPartial();
        }
        this.valueTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTimestampValue(scg scgVar) {
        scgVar.getClass();
        if (this.valueTypeCase_ != 10 || this.valueType_ == scg.getDefaultInstance()) {
            this.valueType_ = scgVar;
        } else {
            this.valueType_ = scg.newBuilder((scg) this.valueType_).mergeFrom(scgVar).buildPartial();
        }
        this.valueTypeCase_ = 10;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fah parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (fah) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static fah parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (fah) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<fah> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArrayValue(k70 k70Var) {
        k70Var.getClass();
        this.valueType_ = k70Var;
        this.valueTypeCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBooleanValue(boolean z) {
        this.valueTypeCase_ = 1;
        this.valueType_ = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBytesValue(ui1 ui1Var) {
        ui1Var.getClass();
        this.valueTypeCase_ = 18;
        this.valueType_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDoubleValue(double d) {
        this.valueTypeCase_ = 3;
        this.valueType_ = Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGeoPointValue(ph8 ph8Var) {
        ph8Var.getClass();
        this.valueType_ = ph8Var;
        this.valueTypeCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntegerValue(long j) {
        this.valueTypeCase_ = 2;
        this.valueType_ = Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMapValue(fg9 fg9Var) {
        fg9Var.getClass();
        this.valueType_ = fg9Var;
        this.valueTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValue(f1b f1bVar) {
        this.valueType_ = Integer.valueOf(f1bVar.getNumber());
        this.valueTypeCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValueValue(int i) {
        this.valueTypeCase_ = 11;
        this.valueType_ = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferenceValue(String str) {
        str.getClass();
        this.valueTypeCase_ = 5;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferenceValueBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.valueType_ = ui1Var.toStringUtf8();
        this.valueTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValue(String str) {
        str.getClass();
        this.valueTypeCase_ = 17;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValueBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.valueType_ = ui1Var.toStringUtf8();
        this.valueTypeCase_ = 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestampValue(scg scgVar) {
        scgVar.getClass();
        this.valueType_ = scgVar;
        this.valueTypeCase_ = 10;
    }

    @Override // defpackage.sah
    public k70 getArrayValue() {
        return this.valueTypeCase_ == 9 ? (k70) this.valueType_ : k70.getDefaultInstance();
    }

    @Override // defpackage.sah
    public boolean getBooleanValue() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    @Override // defpackage.sah
    public ui1 getBytesValue() {
        return this.valueTypeCase_ == 18 ? (ui1) this.valueType_ : ui1.e;
    }

    @Override // defpackage.sah
    public double getDoubleValue() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    @Override // defpackage.sah
    public ph8 getGeoPointValue() {
        return this.valueTypeCase_ == 8 ? (ph8) this.valueType_ : ph8.getDefaultInstance();
    }

    @Override // defpackage.sah
    public long getIntegerValue() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    @Override // defpackage.sah
    public fg9 getMapValue() {
        return this.valueTypeCase_ == 6 ? (fg9) this.valueType_ : fg9.getDefaultInstance();
    }

    @Override // defpackage.sah
    public f1b getNullValue() {
        if (this.valueTypeCase_ != 11) {
            return f1b.NULL_VALUE;
        }
        f1b f1bVarForNumber = f1b.forNumber(((Integer) this.valueType_).intValue());
        return f1bVarForNumber == null ? f1b.UNRECOGNIZED : f1bVarForNumber;
    }

    @Override // defpackage.sah
    public int getNullValueValue() {
        if (this.valueTypeCase_ == 11) {
            return ((Integer) this.valueType_).intValue();
        }
        return 0;
    }

    @Override // defpackage.sah
    public String getReferenceValue() {
        return this.valueTypeCase_ == 5 ? (String) this.valueType_ : "";
    }

    @Override // defpackage.sah
    public ui1 getReferenceValueBytes() {
        return ui1.copyFromUtf8(this.valueTypeCase_ == 5 ? (String) this.valueType_ : "");
    }

    @Override // defpackage.sah
    public String getStringValue() {
        return this.valueTypeCase_ == 17 ? (String) this.valueType_ : "";
    }

    @Override // defpackage.sah
    public ui1 getStringValueBytes() {
        return ui1.copyFromUtf8(this.valueTypeCase_ == 17 ? (String) this.valueType_ : "");
    }

    @Override // defpackage.sah
    public scg getTimestampValue() {
        return this.valueTypeCase_ == 10 ? (scg) this.valueType_ : scg.getDefaultInstance();
    }

    @Override // defpackage.sah
    public c getValueTypeCase() {
        return c.forNumber(this.valueTypeCase_);
    }

    @Override // defpackage.sah
    public boolean hasArrayValue() {
        return this.valueTypeCase_ == 9;
    }

    @Override // defpackage.sah
    public boolean hasBooleanValue() {
        return this.valueTypeCase_ == 1;
    }

    @Override // defpackage.sah
    public boolean hasBytesValue() {
        return this.valueTypeCase_ == 18;
    }

    @Override // defpackage.sah
    public boolean hasDoubleValue() {
        return this.valueTypeCase_ == 3;
    }

    @Override // defpackage.sah
    public boolean hasGeoPointValue() {
        return this.valueTypeCase_ == 8;
    }

    @Override // defpackage.sah
    public boolean hasIntegerValue() {
        return this.valueTypeCase_ == 2;
    }

    @Override // defpackage.sah
    public boolean hasMapValue() {
        return this.valueTypeCase_ == 6;
    }

    @Override // defpackage.sah
    public boolean hasNullValue() {
        return this.valueTypeCase_ == 11;
    }

    @Override // defpackage.sah
    public boolean hasReferenceValue() {
        return this.valueTypeCase_ == 5;
    }

    @Override // defpackage.sah
    public boolean hasStringValue() {
        return this.valueTypeCase_ == 17;
    }

    @Override // defpackage.sah
    public boolean hasTimestampValue() {
        return this.valueTypeCase_ == 10;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new fah();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0012\u000b\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000", new Object[]{"valueType_", "valueTypeCase_", fg9.class, ph8.class, k70.class, scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fah> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fah.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static b newBuilder(fah fahVar) {
        return DEFAULT_INSTANCE.o(fahVar);
    }

    public static fah parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fah) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fah parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (fah) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static fah parseFrom(ui1 ui1Var) throws j18 {
        return (fah) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static fah parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (fah) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static fah parseFrom(byte[] bArr) throws j18 {
        return (fah) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static fah parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (fah) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static fah parseFrom(InputStream inputStream) throws IOException {
        return (fah) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static fah parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fah) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fah parseFrom(o42 o42Var) throws IOException {
        return (fah) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static fah parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (fah) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
