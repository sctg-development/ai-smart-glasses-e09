package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class sd4 extends mq6<sd4, b> implements vd4 {
    private static final sd4 DEFAULT_INSTANCE;
    private static volatile z0c<sd4> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;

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

    public static final class b extends mq6.b<sd4, b> implements vd4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((sd4) this.b).clearValue();
            return this;
        }

        @Override // defpackage.vd4
        public double getValue() {
            return ((sd4) this.b).getValue();
        }

        public b setValue(double value) {
            e();
            ((sd4) this.b).setValue(value);
            return this;
        }

        private b() {
            super(sd4.DEFAULT_INSTANCE);
        }
    }

    static {
        sd4 sd4Var = new sd4();
        DEFAULT_INSTANCE = sd4Var;
        mq6.g0(sd4.class, sd4Var);
    }

    private sd4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0.0d;
    }

    public static sd4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static sd4 of(double value) {
        return newBuilder().setValue(value).build();
    }

    public static sd4 parseDelimitedFrom(InputStream input) throws IOException {
        return (sd4) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static sd4 parseFrom(ByteBuffer data) throws i18 {
        return (sd4) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<sd4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(double value) {
        this.value_ = value;
    }

    @Override // defpackage.vd4
    public double getValue() {
        return this.value_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new sd4();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<sd4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (sd4.class) {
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

    public static b newBuilder(sd4 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static sd4 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (sd4) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static sd4 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (sd4) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static sd4 parseFrom(vi1 data) throws i18 {
        return (sd4) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static sd4 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (sd4) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static sd4 parseFrom(byte[] data) throws i18 {
        return (sd4) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static sd4 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (sd4) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static sd4 parseFrom(InputStream input) throws IOException {
        return (sd4) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static sd4 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (sd4) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static sd4 parseFrom(n42 input) throws IOException {
        return (sd4) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static sd4 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (sd4) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
