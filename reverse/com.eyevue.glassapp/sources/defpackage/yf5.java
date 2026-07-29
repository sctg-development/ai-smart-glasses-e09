package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yf5 extends mq6<yf5, b> implements xg5 {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    private static final yf5 DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    private static volatile z0c<yf5> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private int cardinality_;
    private int kind_;
    private int number_;
    private int oneofIndex_;
    private boolean packed_;
    private String name_ = "";
    private String typeUrl_ = "";
    private bx7.l<xpb> options_ = mq6.w();
    private String jsonName_ = "";
    private String defaultValue_ = "";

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

    public static final class b extends mq6.b<yf5, b> implements xg5 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((yf5) this.b).addAllOptions(values);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((yf5) this.b).addOptions(value);
            return this;
        }

        public b clearCardinality() {
            e();
            ((yf5) this.b).clearCardinality();
            return this;
        }

        public b clearDefaultValue() {
            e();
            ((yf5) this.b).clearDefaultValue();
            return this;
        }

        public b clearJsonName() {
            e();
            ((yf5) this.b).clearJsonName();
            return this;
        }

        public b clearKind() {
            e();
            ((yf5) this.b).clearKind();
            return this;
        }

        public b clearName() {
            e();
            ((yf5) this.b).clearName();
            return this;
        }

        public b clearNumber() {
            e();
            ((yf5) this.b).clearNumber();
            return this;
        }

        public b clearOneofIndex() {
            e();
            ((yf5) this.b).clearOneofIndex();
            return this;
        }

        public b clearOptions() {
            e();
            ((yf5) this.b).clearOptions();
            return this;
        }

        public b clearPacked() {
            e();
            ((yf5) this.b).clearPacked();
            return this;
        }

        public b clearTypeUrl() {
            e();
            ((yf5) this.b).clearTypeUrl();
            return this;
        }

        @Override // defpackage.xg5
        public c getCardinality() {
            return ((yf5) this.b).getCardinality();
        }

        @Override // defpackage.xg5
        public int getCardinalityValue() {
            return ((yf5) this.b).getCardinalityValue();
        }

        @Override // defpackage.xg5
        public String getDefaultValue() {
            return ((yf5) this.b).getDefaultValue();
        }

        @Override // defpackage.xg5
        public vi1 getDefaultValueBytes() {
            return ((yf5) this.b).getDefaultValueBytes();
        }

        @Override // defpackage.xg5
        public String getJsonName() {
            return ((yf5) this.b).getJsonName();
        }

        @Override // defpackage.xg5
        public vi1 getJsonNameBytes() {
            return ((yf5) this.b).getJsonNameBytes();
        }

        @Override // defpackage.xg5
        public d getKind() {
            return ((yf5) this.b).getKind();
        }

        @Override // defpackage.xg5
        public int getKindValue() {
            return ((yf5) this.b).getKindValue();
        }

        @Override // defpackage.xg5
        public String getName() {
            return ((yf5) this.b).getName();
        }

        @Override // defpackage.xg5
        public vi1 getNameBytes() {
            return ((yf5) this.b).getNameBytes();
        }

        @Override // defpackage.xg5
        public int getNumber() {
            return ((yf5) this.b).getNumber();
        }

        @Override // defpackage.xg5
        public int getOneofIndex() {
            return ((yf5) this.b).getOneofIndex();
        }

        @Override // defpackage.xg5
        public xpb getOptions(int index) {
            return ((yf5) this.b).getOptions(index);
        }

        @Override // defpackage.xg5
        public int getOptionsCount() {
            return ((yf5) this.b).getOptionsCount();
        }

        @Override // defpackage.xg5
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((yf5) this.b).getOptionsList());
        }

        @Override // defpackage.xg5
        public boolean getPacked() {
            return ((yf5) this.b).getPacked();
        }

        @Override // defpackage.xg5
        public String getTypeUrl() {
            return ((yf5) this.b).getTypeUrl();
        }

        @Override // defpackage.xg5
        public vi1 getTypeUrlBytes() {
            return ((yf5) this.b).getTypeUrlBytes();
        }

        public b removeOptions(int index) {
            e();
            ((yf5) this.b).removeOptions(index);
            return this;
        }

        public b setCardinality(c value) {
            e();
            ((yf5) this.b).setCardinality(value);
            return this;
        }

        public b setCardinalityValue(int value) {
            e();
            ((yf5) this.b).setCardinalityValue(value);
            return this;
        }

        public b setDefaultValue(String value) {
            e();
            ((yf5) this.b).setDefaultValue(value);
            return this;
        }

        public b setDefaultValueBytes(vi1 value) {
            e();
            ((yf5) this.b).setDefaultValueBytes(value);
            return this;
        }

        public b setJsonName(String value) {
            e();
            ((yf5) this.b).setJsonName(value);
            return this;
        }

        public b setJsonNameBytes(vi1 value) {
            e();
            ((yf5) this.b).setJsonNameBytes(value);
            return this;
        }

        public b setKind(d value) {
            e();
            ((yf5) this.b).setKind(value);
            return this;
        }

        public b setKindValue(int value) {
            e();
            ((yf5) this.b).setKindValue(value);
            return this;
        }

        public b setName(String value) {
            e();
            ((yf5) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((yf5) this.b).setNameBytes(value);
            return this;
        }

        public b setNumber(int value) {
            e();
            ((yf5) this.b).setNumber(value);
            return this;
        }

        public b setOneofIndex(int value) {
            e();
            ((yf5) this.b).setOneofIndex(value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((yf5) this.b).setOptions(index, value);
            return this;
        }

        public b setPacked(boolean value) {
            e();
            ((yf5) this.b).setPacked(value);
            return this;
        }

        public b setTypeUrl(String value) {
            e();
            ((yf5) this.b).setTypeUrl(value);
            return this;
        }

        public b setTypeUrlBytes(vi1 value) {
            e();
            ((yf5) this.b).setTypeUrlBytes(value);
            return this;
        }

        private b() {
            super(yf5.DEFAULT_INSTANCE);
        }

        public b addOptions(int index, xpb value) {
            e();
            ((yf5) this.b).addOptions(index, value);
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((yf5) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((yf5) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((yf5) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    public enum c implements bx7.c {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);

        public static final int C = 1;
        public static final int F = 2;
        public static final int H = 3;
        public static final bx7.d<c> L = new a();
        public static final int m = 0;
        public final int a;

        public class a implements bx7.d<c> {
            @Override // bx7.d
            public c findValueByNumber(int number) {
                return c.forNumber(number);
            }
        }

        public static final class b implements bx7.e {
            public static final bx7.e a = new b();

            private b() {
            }

            @Override // bx7.e
            public boolean isInRange(int number) {
                return c.forNumber(number) != null;
            }
        }

        c(int value) {
            this.a = value;
        }

        public static c forNumber(int value) {
            if (value == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (value == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (value == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (value != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static bx7.d<c> internalGetValueMap() {
            return L;
        }

        public static bx7.e internalGetVerifier() {
            return b.a;
        }

        @Override // bx7.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int value) {
            return forNumber(value);
        }
    }

    public enum d implements bx7.c {
        TYPE_UNKNOWN(0),
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);

        public static final int A1 = 16;
        public static final int B1 = 17;
        public static final int C1 = 18;
        public static final bx7.d<d> D1 = new a();
        public static final int k1 = 0;
        public static final int l1 = 1;
        public static final int m1 = 2;
        public static final int n1 = 3;
        public static final int o1 = 4;
        public static final int p1 = 5;
        public static final int q1 = 6;
        public static final int r1 = 7;
        public static final int s1 = 8;
        public static final int t1 = 9;
        public static final int u1 = 10;
        public static final int v1 = 11;
        public static final int w1 = 12;
        public static final int x1 = 13;
        public static final int y1 = 14;
        public static final int z1 = 15;
        public final int a;

        public class a implements bx7.d<d> {
            @Override // bx7.d
            public d findValueByNumber(int number) {
                return d.forNumber(number);
            }
        }

        public static final class b implements bx7.e {
            public static final bx7.e a = new b();

            private b() {
            }

            @Override // bx7.e
            public boolean isInRange(int number) {
                return d.forNumber(number) != null;
            }
        }

        d(int value) {
            this.a = value;
        }

        public static d forNumber(int value) {
            switch (value) {
                case 0:
                    return TYPE_UNKNOWN;
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }

        public static bx7.d<d> internalGetValueMap() {
            return D1;
        }

        public static bx7.e internalGetVerifier() {
            return b.a;
        }

        @Override // bx7.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static d valueOf(int value) {
            return forNumber(value);
        }
    }

    static {
        yf5 yf5Var = new yf5();
        DEFAULT_INSTANCE = yf5Var;
        mq6.g0(yf5.class, yf5Var);
    }

    private yf5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends xpb> values) {
        ensureOptionsIsMutable();
        d3.a(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCardinality() {
        this.cardinality_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDefaultValue() {
        this.defaultValue_ = getDefaultInstance().getDefaultValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJsonName() {
        this.jsonName_ = getDefaultInstance().getJsonName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKind() {
        this.kind_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOneofIndex() {
        this.oneofIndex_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = mq6.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPacked() {
        this.packed_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    private void ensureOptionsIsMutable() {
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static yf5 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static yf5 parseDelimitedFrom(InputStream input) throws IOException {
        return (yf5) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static yf5 parseFrom(ByteBuffer data) throws i18 {
        return (yf5) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<yf5> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOptions(int index) {
        ensureOptionsIsMutable();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCardinality(c value) {
        this.cardinality_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCardinalityValue(int value) {
        this.cardinality_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultValue(String value) {
        value.getClass();
        this.defaultValue_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultValueBytes(vi1 value) {
        d3.b(value);
        this.defaultValue_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonName(String value) {
        value.getClass();
        this.jsonName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonNameBytes(vi1 value) {
        d3.b(value);
        this.jsonName_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKind(d value) {
        this.kind_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKindValue(int value) {
        this.kind_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(vi1 value) {
        d3.b(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(int value) {
        this.number_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOneofIndex(int value) {
        this.oneofIndex_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPacked(boolean value) {
        this.packed_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrl(String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrlBytes(vi1 value) {
        d3.b(value);
        this.typeUrl_ = value.toStringUtf8();
    }

    @Override // defpackage.xg5
    public c getCardinality() {
        c cVarForNumber = c.forNumber(this.cardinality_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.xg5
    public int getCardinalityValue() {
        return this.cardinality_;
    }

    @Override // defpackage.xg5
    public String getDefaultValue() {
        return this.defaultValue_;
    }

    @Override // defpackage.xg5
    public vi1 getDefaultValueBytes() {
        return vi1.copyFromUtf8(this.defaultValue_);
    }

    @Override // defpackage.xg5
    public String getJsonName() {
        return this.jsonName_;
    }

    @Override // defpackage.xg5
    public vi1 getJsonNameBytes() {
        return vi1.copyFromUtf8(this.jsonName_);
    }

    @Override // defpackage.xg5
    public d getKind() {
        d dVarForNumber = d.forNumber(this.kind_);
        return dVarForNumber == null ? d.UNRECOGNIZED : dVarForNumber;
    }

    @Override // defpackage.xg5
    public int getKindValue() {
        return this.kind_;
    }

    @Override // defpackage.xg5
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.xg5
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.xg5
    public int getNumber() {
        return this.number_;
    }

    @Override // defpackage.xg5
    public int getOneofIndex() {
        return this.oneofIndex_;
    }

    @Override // defpackage.xg5
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.xg5
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.xg5
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.xg5
    public boolean getPacked() {
        return this.packed_;
    }

    @Override // defpackage.xg5
    public String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // defpackage.xg5
    public vi1 getTypeUrlBytes() {
        return vi1.copyFromUtf8(this.typeUrl_);
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new yf5();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", xpb.class, "jsonName_", "defaultValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<yf5> cVar = PARSER;
                if (cVar == null) {
                    synchronized (yf5.class) {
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

    public static b newBuilder(yf5 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static yf5 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (yf5) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static yf5 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (yf5) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static yf5 parseFrom(vi1 data) throws i18 {
        return (yf5) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static yf5 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (yf5) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static yf5 parseFrom(byte[] data) throws i18 {
        return (yf5) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static yf5 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (yf5) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static yf5 parseFrom(InputStream input) throws IOException {
        return (yf5) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static yf5 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (yf5) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static yf5 parseFrom(n42 input) throws IOException {
        return (yf5) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static yf5 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (yf5) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
