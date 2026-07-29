package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class rxg extends mq6<rxg, b> implements uxg {
    private static final rxg DEFAULT_INSTANCE;
    private static volatile z0c<rxg> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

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

    public static final class b extends mq6.b<rxg, b> implements uxg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((rxg) this.b).clearValue();
            return this;
        }

        @Override // defpackage.uxg
        public int getValue() {
            return ((rxg) this.b).getValue();
        }

        public b setValue(int value) {
            e();
            ((rxg) this.b).setValue(value);
            return this;
        }

        private b() {
            super(rxg.DEFAULT_INSTANCE);
        }
    }

    static {
        rxg rxgVar = new rxg();
        DEFAULT_INSTANCE = rxgVar;
        mq6.g0(rxg.class, rxgVar);
    }

    private rxg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static rxg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static rxg of(int value) {
        return newBuilder().setValue(value).build();
    }

    public static rxg parseDelimitedFrom(InputStream input) throws IOException {
        return (rxg) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static rxg parseFrom(ByteBuffer data) throws i18 {
        return (rxg) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<rxg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int value) {
        this.value_ = value;
    }

    @Override // defpackage.uxg
    public int getValue() {
        return this.value_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new rxg();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<rxg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rxg.class) {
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

    public static b newBuilder(rxg prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static rxg parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (rxg) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rxg parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (rxg) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rxg parseFrom(vi1 data) throws i18 {
        return (rxg) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static rxg parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (rxg) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rxg parseFrom(byte[] data) throws i18 {
        return (rxg) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static rxg parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (rxg) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rxg parseFrom(InputStream input) throws IOException {
        return (rxg) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static rxg parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (rxg) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rxg parseFrom(n42 input) throws IOException {
        return (rxg) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static rxg parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (rxg) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
