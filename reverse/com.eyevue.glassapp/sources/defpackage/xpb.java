package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class xpb extends mq6<xpb, b> implements bqb {
    private static final xpb DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile z0c<xpb> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private uz value_;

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

    public static final class b extends mq6.b<xpb, b> implements bqb {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((xpb) this.b).clearName();
            return this;
        }

        public b clearValue() {
            e();
            ((xpb) this.b).clearValue();
            return this;
        }

        @Override // defpackage.bqb
        public String getName() {
            return ((xpb) this.b).getName();
        }

        @Override // defpackage.bqb
        public vi1 getNameBytes() {
            return ((xpb) this.b).getNameBytes();
        }

        @Override // defpackage.bqb
        public uz getValue() {
            return ((xpb) this.b).getValue();
        }

        @Override // defpackage.bqb
        public boolean hasValue() {
            return ((xpb) this.b).hasValue();
        }

        public b mergeValue(uz value) {
            e();
            ((xpb) this.b).mergeValue(value);
            return this;
        }

        public b setName(String value) {
            e();
            ((xpb) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((xpb) this.b).setNameBytes(value);
            return this;
        }

        public b setValue(uz value) {
            e();
            ((xpb) this.b).setValue(value);
            return this;
        }

        private b() {
            super(xpb.DEFAULT_INSTANCE);
        }

        public b setValue(uz.b builderForValue) {
            e();
            ((xpb) this.b).setValue(builderForValue.build());
            return this;
        }
    }

    static {
        xpb xpbVar = new xpb();
        DEFAULT_INSTANCE = xpbVar;
        mq6.g0(xpb.class, xpbVar);
    }

    private xpb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    public static xpb getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeValue(uz value) {
        value.getClass();
        uz uzVar = this.value_;
        if (uzVar == null || uzVar == uz.getDefaultInstance()) {
            this.value_ = value;
        } else {
            this.value_ = uz.newBuilder(this.value_).mergeFrom(value).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static xpb parseDelimitedFrom(InputStream input) throws IOException {
        return (xpb) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static xpb parseFrom(ByteBuffer data) throws i18 {
        return (xpb) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<xpb> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setValue(uz value) {
        value.getClass();
        this.value_ = value;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.bqb
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.bqb
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.bqb
    public uz getValue() {
        uz uzVar = this.value_;
        return uzVar == null ? uz.getDefaultInstance() : uzVar;
    }

    @Override // defpackage.bqb
    public boolean hasValue() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new xpb();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<xpb> cVar = PARSER;
                if (cVar == null) {
                    synchronized (xpb.class) {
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

    public static b newBuilder(xpb prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static xpb parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (xpb) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static xpb parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (xpb) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static xpb parseFrom(vi1 data) throws i18 {
        return (xpb) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static xpb parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (xpb) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static xpb parseFrom(byte[] data) throws i18 {
        return (xpb) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static xpb parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (xpb) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static xpb parseFrom(InputStream input) throws IOException {
        return (xpb) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static xpb parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (xpb) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static xpb parseFrom(n42 input) throws IOException {
        return (xpb) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static xpb parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (xpb) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
