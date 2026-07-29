package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class blf extends mq6<blf, b> implements elf {
    private static final blf DEFAULT_INSTANCE;
    private static volatile z0c<blf> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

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

    public static final class b extends mq6.b<blf, b> implements elf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((blf) this.b).clearValue();
            return this;
        }

        @Override // defpackage.elf
        public String getValue() {
            return ((blf) this.b).getValue();
        }

        @Override // defpackage.elf
        public vi1 getValueBytes() {
            return ((blf) this.b).getValueBytes();
        }

        public b setValue(String value) {
            e();
            ((blf) this.b).setValue(value);
            return this;
        }

        public b setValueBytes(vi1 value) {
            e();
            ((blf) this.b).setValueBytes(value);
            return this;
        }

        private b() {
            super(blf.DEFAULT_INSTANCE);
        }
    }

    static {
        blf blfVar = new blf();
        DEFAULT_INSTANCE = blfVar;
        mq6.g0(blf.class, blfVar);
    }

    private blf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static blf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static blf of(String value) {
        return newBuilder().setValue(value).build();
    }

    public static blf parseDelimitedFrom(InputStream input) throws IOException {
        return (blf) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static blf parseFrom(ByteBuffer data) throws i18 {
        return (blf) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<blf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String value) {
        value.getClass();
        this.value_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(vi1 value) {
        d3.b(value);
        this.value_ = value.toStringUtf8();
    }

    @Override // defpackage.elf
    public String getValue() {
        return this.value_;
    }

    @Override // defpackage.elf
    public vi1 getValueBytes() {
        return vi1.copyFromUtf8(this.value_);
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new blf();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<blf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (blf.class) {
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

    public static b newBuilder(blf prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static blf parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (blf) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static blf parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (blf) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static blf parseFrom(vi1 data) throws i18 {
        return (blf) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static blf parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (blf) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static blf parseFrom(byte[] data) throws i18 {
        return (blf) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static blf parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (blf) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static blf parseFrom(InputStream input) throws IOException {
        return (blf) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static blf parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (blf) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static blf parseFrom(n42 input) throws IOException {
        return (blf) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static blf parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (blf) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
