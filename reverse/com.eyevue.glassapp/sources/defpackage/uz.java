package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class uz extends mq6<uz, b> implements yz {
    private static final uz DEFAULT_INSTANCE;
    private static volatile z0c<uz> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private vi1 value_ = vi1.e;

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

    public static final class b extends mq6.b<uz, b> implements yz {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearTypeUrl() {
            e();
            ((uz) this.b).clearTypeUrl();
            return this;
        }

        public b clearValue() {
            e();
            ((uz) this.b).clearValue();
            return this;
        }

        @Override // defpackage.yz
        public String getTypeUrl() {
            return ((uz) this.b).getTypeUrl();
        }

        @Override // defpackage.yz
        public vi1 getTypeUrlBytes() {
            return ((uz) this.b).getTypeUrlBytes();
        }

        @Override // defpackage.yz
        public vi1 getValue() {
            return ((uz) this.b).getValue();
        }

        public b setTypeUrl(String value) {
            e();
            ((uz) this.b).setTypeUrl(value);
            return this;
        }

        public b setTypeUrlBytes(vi1 value) {
            e();
            ((uz) this.b).setTypeUrlBytes(value);
            return this;
        }

        public b setValue(vi1 value) {
            e();
            ((uz) this.b).setValue(value);
            return this;
        }

        private b() {
            super(uz.DEFAULT_INSTANCE);
        }
    }

    static {
        uz uzVar = new uz();
        DEFAULT_INSTANCE = uzVar;
        mq6.g0(uz.class, uzVar);
    }

    private uz() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static uz getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static uz parseDelimitedFrom(InputStream input) throws IOException {
        return (uz) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static uz parseFrom(ByteBuffer data) throws i18 {
        return (uz) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<uz> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(vi1 value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // defpackage.yz
    public String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // defpackage.yz
    public vi1 getTypeUrlBytes() {
        return vi1.copyFromUtf8(this.typeUrl_);
    }

    @Override // defpackage.yz
    public vi1 getValue() {
        return this.value_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new uz();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<uz> cVar = PARSER;
                if (cVar == null) {
                    synchronized (uz.class) {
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

    public static b newBuilder(uz prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static uz parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (uz) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static uz parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (uz) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static uz parseFrom(vi1 data) throws i18 {
        return (uz) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static uz parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (uz) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static uz parseFrom(byte[] data) throws i18 {
        return (uz) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static uz parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (uz) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static uz parseFrom(InputStream input) throws IOException {
        return (uz) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static uz parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (uz) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static uz parseFrom(n42 input) throws IOException {
        return (uz) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static uz parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (uz) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
