package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class eah extends mq6<eah, b> implements uah {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final eah DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile z0c<eah> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mq6.i.values().length];
            a = iArr;
            try {
                iArr[mq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[mq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[mq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[mq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends mq6.b<eah, b> implements uah {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearBoolValue() {
            e();
            ((eah) this.b).clearBoolValue();
            return this;
        }

        public b clearKind() {
            e();
            ((eah) this.b).clearKind();
            return this;
        }

        public b clearListValue() {
            e();
            ((eah) this.b).clearListValue();
            return this;
        }

        public b clearNullValue() {
            e();
            ((eah) this.b).clearNullValue();
            return this;
        }

        public b clearNumberValue() {
            e();
            ((eah) this.b).clearNumberValue();
            return this;
        }

        public b clearStringValue() {
            e();
            ((eah) this.b).clearStringValue();
            return this;
        }

        public b clearStructValue() {
            e();
            ((eah) this.b).clearStructValue();
            return this;
        }

        @Override // defpackage.uah
        public boolean getBoolValue() {
            return ((eah) this.b).getBoolValue();
        }

        @Override // defpackage.uah
        public c getKindCase() {
            return ((eah) this.b).getKindCase();
        }

        @Override // defpackage.uah
        public zw8 getListValue() {
            return ((eah) this.b).getListValue();
        }

        @Override // defpackage.uah
        public e1b getNullValue() {
            return ((eah) this.b).getNullValue();
        }

        @Override // defpackage.uah
        public int getNullValueValue() {
            return ((eah) this.b).getNullValueValue();
        }

        @Override // defpackage.uah
        public double getNumberValue() {
            return ((eah) this.b).getNumberValue();
        }

        @Override // defpackage.uah
        public String getStringValue() {
            return ((eah) this.b).getStringValue();
        }

        @Override // defpackage.uah
        public vi1 getStringValueBytes() {
            return ((eah) this.b).getStringValueBytes();
        }

        @Override // defpackage.uah
        public zmf getStructValue() {
            return ((eah) this.b).getStructValue();
        }

        @Override // defpackage.uah
        public boolean hasBoolValue() {
            return ((eah) this.b).hasBoolValue();
        }

        @Override // defpackage.uah
        public boolean hasListValue() {
            return ((eah) this.b).hasListValue();
        }

        @Override // defpackage.uah
        public boolean hasNullValue() {
            return ((eah) this.b).hasNullValue();
        }

        @Override // defpackage.uah
        public boolean hasNumberValue() {
            return ((eah) this.b).hasNumberValue();
        }

        @Override // defpackage.uah
        public boolean hasStringValue() {
            return ((eah) this.b).hasStringValue();
        }

        @Override // defpackage.uah
        public boolean hasStructValue() {
            return ((eah) this.b).hasStructValue();
        }

        public b mergeListValue(zw8 value) {
            e();
            ((eah) this.b).mergeListValue(value);
            return this;
        }

        public b mergeStructValue(zmf value) {
            e();
            ((eah) this.b).mergeStructValue(value);
            return this;
        }

        public b setBoolValue(boolean value) {
            e();
            ((eah) this.b).setBoolValue(value);
            return this;
        }

        public b setListValue(zw8 value) {
            e();
            ((eah) this.b).setListValue(value);
            return this;
        }

        public b setNullValue(e1b value) {
            e();
            ((eah) this.b).setNullValue(value);
            return this;
        }

        public b setNullValueValue(int value) {
            e();
            ((eah) this.b).setNullValueValue(value);
            return this;
        }

        public b setNumberValue(double value) {
            e();
            ((eah) this.b).setNumberValue(value);
            return this;
        }

        public b setStringValue(String value) {
            e();
            ((eah) this.b).setStringValue(value);
            return this;
        }

        public b setStringValueBytes(vi1 value) {
            e();
            ((eah) this.b).setStringValueBytes(value);
            return this;
        }

        public b setStructValue(zmf value) {
            e();
            ((eah) this.b).setStructValue(value);
            return this;
        }

        private b() {
            super(eah.DEFAULT_INSTANCE);
        }

        public b setListValue(zw8.b builderForValue) {
            e();
            ((eah) this.b).setListValue(builderForValue.build());
            return this;
        }

        public b setStructValue(zmf.b builderForValue) {
            e();
            ((eah) this.b).setStructValue(builderForValue.build());
            return this;
        }
    }

    public enum c {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);

        public final int a;

        c(int value) {
            this.a = value;
        }

        public static c forNumber(int value) {
            switch (value) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int value) {
            return forNumber(value);
        }
    }

    static {
        eah eahVar = new eah();
        DEFAULT_INSTANCE = eahVar;
        mq6.g0(eah.class, eahVar);
    }

    private eah() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBoolValue() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKind() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearListValue() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNullValue() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumberValue() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValue() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructValue() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static eah getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListValue(zw8 value) {
        value.getClass();
        if (this.kindCase_ != 6 || this.kind_ == zw8.getDefaultInstance()) {
            this.kind_ = value;
        } else {
            this.kind_ = zw8.newBuilder((zw8) this.kind_).mergeFrom(value).buildPartial();
        }
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructValue(zmf value) {
        value.getClass();
        if (this.kindCase_ != 5 || this.kind_ == zmf.getDefaultInstance()) {
            this.kind_ = value;
        } else {
            this.kind_ = zmf.newBuilder((zmf) this.kind_).mergeFrom(value).buildPartial();
        }
        this.kindCase_ = 5;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static eah parseDelimitedFrom(InputStream input) throws IOException {
        return (eah) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static eah parseFrom(ByteBuffer data) throws i18 {
        return (eah) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<eah> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoolValue(boolean value) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListValue(zw8 value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValue(e1b value) {
        this.kind_ = Integer.valueOf(value.getNumber());
        this.kindCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValueValue(int value) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumberValue(double value) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValue(String value) {
        value.getClass();
        this.kindCase_ = 3;
        this.kind_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValueBytes(vi1 value) {
        d3.b(value);
        this.kind_ = value.toStringUtf8();
        this.kindCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructValue(zmf value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 5;
    }

    @Override // defpackage.uah
    public boolean getBoolValue() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // defpackage.uah
    public c getKindCase() {
        return c.forNumber(this.kindCase_);
    }

    @Override // defpackage.uah
    public zw8 getListValue() {
        return this.kindCase_ == 6 ? (zw8) this.kind_ : zw8.getDefaultInstance();
    }

    @Override // defpackage.uah
    public e1b getNullValue() {
        if (this.kindCase_ != 1) {
            return e1b.NULL_VALUE;
        }
        e1b e1bVarForNumber = e1b.forNumber(((Integer) this.kind_).intValue());
        return e1bVarForNumber == null ? e1b.UNRECOGNIZED : e1bVarForNumber;
    }

    @Override // defpackage.uah
    public int getNullValueValue() {
        if (this.kindCase_ == 1) {
            return ((Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // defpackage.uah
    public double getNumberValue() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // defpackage.uah
    public String getStringValue() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }

    @Override // defpackage.uah
    public vi1 getStringValueBytes() {
        return vi1.copyFromUtf8(this.kindCase_ == 3 ? (String) this.kind_ : "");
    }

    @Override // defpackage.uah
    public zmf getStructValue() {
        return this.kindCase_ == 5 ? (zmf) this.kind_ : zmf.getDefaultInstance();
    }

    @Override // defpackage.uah
    public boolean hasBoolValue() {
        return this.kindCase_ == 4;
    }

    @Override // defpackage.uah
    public boolean hasListValue() {
        return this.kindCase_ == 6;
    }

    @Override // defpackage.uah
    public boolean hasNullValue() {
        return this.kindCase_ == 1;
    }

    @Override // defpackage.uah
    public boolean hasNumberValue() {
        return this.kindCase_ == 2;
    }

    @Override // defpackage.uah
    public boolean hasStringValue() {
        return this.kindCase_ == 3;
    }

    @Override // defpackage.uah
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new eah();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", zmf.class, zw8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<eah> cVar = PARSER;
                if (cVar == null) {
                    synchronized (eah.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new mq6.c<>(DEFAULT_INSTANCE);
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

    public static b newBuilder(eah prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static eah parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (eah) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static eah parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (eah) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eah parseFrom(vi1 data) throws i18 {
        return (eah) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static eah parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (eah) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eah parseFrom(byte[] data) throws i18 {
        return (eah) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static eah parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (eah) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eah parseFrom(InputStream input) throws IOException {
        return (eah) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static eah parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (eah) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static eah parseFrom(n42 input) throws IOException {
        return (eah) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static eah parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (eah) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
