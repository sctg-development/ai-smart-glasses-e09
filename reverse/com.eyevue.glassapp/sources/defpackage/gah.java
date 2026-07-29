package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class gah extends nq6<gah, b> implements tah {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final gah DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile y0c<gah> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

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

    public static final class b extends nq6.b<gah, b> implements tah {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearBoolValue() {
            e();
            ((gah) this.b).clearBoolValue();
            return this;
        }

        public b clearKind() {
            e();
            ((gah) this.b).clearKind();
            return this;
        }

        public b clearListValue() {
            e();
            ((gah) this.b).clearListValue();
            return this;
        }

        public b clearNullValue() {
            e();
            ((gah) this.b).clearNullValue();
            return this;
        }

        public b clearNumberValue() {
            e();
            ((gah) this.b).clearNumberValue();
            return this;
        }

        public b clearStringValue() {
            e();
            ((gah) this.b).clearStringValue();
            return this;
        }

        public b clearStructValue() {
            e();
            ((gah) this.b).clearStructValue();
            return this;
        }

        @Override // defpackage.tah
        public boolean getBoolValue() {
            return ((gah) this.b).getBoolValue();
        }

        @Override // defpackage.tah
        public c getKindCase() {
            return ((gah) this.b).getKindCase();
        }

        @Override // defpackage.tah
        public ax8 getListValue() {
            return ((gah) this.b).getListValue();
        }

        @Override // defpackage.tah
        public f1b getNullValue() {
            return ((gah) this.b).getNullValue();
        }

        @Override // defpackage.tah
        public int getNullValueValue() {
            return ((gah) this.b).getNullValueValue();
        }

        @Override // defpackage.tah
        public double getNumberValue() {
            return ((gah) this.b).getNumberValue();
        }

        @Override // defpackage.tah
        public String getStringValue() {
            return ((gah) this.b).getStringValue();
        }

        @Override // defpackage.tah
        public ui1 getStringValueBytes() {
            return ((gah) this.b).getStringValueBytes();
        }

        @Override // defpackage.tah
        public cnf getStructValue() {
            return ((gah) this.b).getStructValue();
        }

        @Override // defpackage.tah
        public boolean hasBoolValue() {
            return ((gah) this.b).hasBoolValue();
        }

        @Override // defpackage.tah
        public boolean hasListValue() {
            return ((gah) this.b).hasListValue();
        }

        @Override // defpackage.tah
        public boolean hasNullValue() {
            return ((gah) this.b).hasNullValue();
        }

        @Override // defpackage.tah
        public boolean hasNumberValue() {
            return ((gah) this.b).hasNumberValue();
        }

        @Override // defpackage.tah
        public boolean hasStringValue() {
            return ((gah) this.b).hasStringValue();
        }

        @Override // defpackage.tah
        public boolean hasStructValue() {
            return ((gah) this.b).hasStructValue();
        }

        public b mergeListValue(ax8 value) {
            e();
            ((gah) this.b).mergeListValue(value);
            return this;
        }

        public b mergeStructValue(cnf value) {
            e();
            ((gah) this.b).mergeStructValue(value);
            return this;
        }

        public b setBoolValue(boolean value) {
            e();
            ((gah) this.b).setBoolValue(value);
            return this;
        }

        public b setListValue(ax8 value) {
            e();
            ((gah) this.b).setListValue(value);
            return this;
        }

        public b setNullValue(f1b value) {
            e();
            ((gah) this.b).setNullValue(value);
            return this;
        }

        public b setNullValueValue(int value) {
            e();
            ((gah) this.b).setNullValueValue(value);
            return this;
        }

        public b setNumberValue(double value) {
            e();
            ((gah) this.b).setNumberValue(value);
            return this;
        }

        public b setStringValue(String value) {
            e();
            ((gah) this.b).setStringValue(value);
            return this;
        }

        public b setStringValueBytes(ui1 value) {
            e();
            ((gah) this.b).setStringValueBytes(value);
            return this;
        }

        public b setStructValue(cnf value) {
            e();
            ((gah) this.b).setStructValue(value);
            return this;
        }

        private b() {
            super(gah.DEFAULT_INSTANCE);
        }

        public b setListValue(ax8.b builderForValue) {
            e();
            ((gah) this.b).setListValue(builderForValue.build());
            return this;
        }

        public b setStructValue(cnf.b builderForValue) {
            e();
            ((gah) this.b).setStructValue(builderForValue.build());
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
        gah gahVar = new gah();
        DEFAULT_INSTANCE = gahVar;
        nq6.h0(gah.class, gahVar);
    }

    private gah() {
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

    public static gah getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListValue(ax8 value) {
        value.getClass();
        if (this.kindCase_ != 6 || this.kind_ == ax8.getDefaultInstance()) {
            this.kind_ = value;
        } else {
            this.kind_ = ax8.newBuilder((ax8) this.kind_).mergeFrom(value).buildPartial();
        }
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructValue(cnf value) {
        value.getClass();
        if (this.kindCase_ != 5 || this.kind_ == cnf.getDefaultInstance()) {
            this.kind_ = value;
        } else {
            this.kind_ = cnf.newBuilder((cnf) this.kind_).mergeFrom(value).buildPartial();
        }
        this.kindCase_ = 5;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gah parseDelimitedFrom(InputStream input) throws IOException {
        return (gah) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static gah parseFrom(ByteBuffer data) throws j18 {
        return (gah) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<gah> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoolValue(boolean value) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListValue(ax8 value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNullValue(f1b value) {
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
    public void setStringValueBytes(ui1 value) {
        e3.c(value);
        this.kind_ = value.toStringUtf8();
        this.kindCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructValue(cnf value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 5;
    }

    @Override // defpackage.tah
    public boolean getBoolValue() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // defpackage.tah
    public c getKindCase() {
        return c.forNumber(this.kindCase_);
    }

    @Override // defpackage.tah
    public ax8 getListValue() {
        return this.kindCase_ == 6 ? (ax8) this.kind_ : ax8.getDefaultInstance();
    }

    @Override // defpackage.tah
    public f1b getNullValue() {
        if (this.kindCase_ != 1) {
            return f1b.NULL_VALUE;
        }
        f1b f1bVarForNumber = f1b.forNumber(((Integer) this.kind_).intValue());
        return f1bVarForNumber == null ? f1b.UNRECOGNIZED : f1bVarForNumber;
    }

    @Override // defpackage.tah
    public int getNullValueValue() {
        if (this.kindCase_ == 1) {
            return ((Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // defpackage.tah
    public double getNumberValue() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // defpackage.tah
    public String getStringValue() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }

    @Override // defpackage.tah
    public ui1 getStringValueBytes() {
        return ui1.copyFromUtf8(this.kindCase_ == 3 ? (String) this.kind_ : "");
    }

    @Override // defpackage.tah
    public cnf getStructValue() {
        return this.kindCase_ == 5 ? (cnf) this.kind_ : cnf.getDefaultInstance();
    }

    @Override // defpackage.tah
    public boolean hasBoolValue() {
        return this.kindCase_ == 4;
    }

    @Override // defpackage.tah
    public boolean hasListValue() {
        return this.kindCase_ == 6;
    }

    @Override // defpackage.tah
    public boolean hasNullValue() {
        return this.kindCase_ == 1;
    }

    @Override // defpackage.tah
    public boolean hasNumberValue() {
        return this.kindCase_ == 2;
    }

    @Override // defpackage.tah
    public boolean hasStringValue() {
        return this.kindCase_ == 3;
    }

    @Override // defpackage.tah
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new gah();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", cnf.class, ax8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gah> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gah.class) {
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

    public static b newBuilder(gah prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static gah parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (gah) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static gah parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (gah) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static gah parseFrom(ui1 data) throws j18 {
        return (gah) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static gah parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (gah) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static gah parseFrom(byte[] data) throws j18 {
        return (gah) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static gah parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (gah) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static gah parseFrom(InputStream input) throws IOException {
        return (gah) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static gah parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (gah) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static gah parseFrom(o42 input) throws IOException {
        return (gah) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static gah parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (gah) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
