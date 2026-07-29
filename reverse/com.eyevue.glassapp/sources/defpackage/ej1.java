package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class ej1 extends mq6<ej1, b> implements hj1 {
    private static final ej1 DEFAULT_INSTANCE;
    private static volatile z0c<ej1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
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

    public static final class b extends mq6.b<ej1, b> implements hj1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((ej1) this.b).clearValue();
            return this;
        }

        @Override // defpackage.hj1
        public vi1 getValue() {
            return ((ej1) this.b).getValue();
        }

        public b setValue(vi1 value) {
            e();
            ((ej1) this.b).setValue(value);
            return this;
        }

        private b() {
            super(ej1.DEFAULT_INSTANCE);
        }
    }

    static {
        ej1 ej1Var = new ej1();
        DEFAULT_INSTANCE = ej1Var;
        mq6.g0(ej1.class, ej1Var);
    }

    private ej1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static ej1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static ej1 of(vi1 value) {
        return newBuilder().setValue(value).build();
    }

    public static ej1 parseDelimitedFrom(InputStream input) throws IOException {
        return (ej1) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static ej1 parseFrom(ByteBuffer data) throws i18 {
        return (ej1) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<ej1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(vi1 value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // defpackage.hj1
    public vi1 getValue() {
        return this.value_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new ej1();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<ej1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ej1.class) {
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

    public static b newBuilder(ej1 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static ej1 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ej1) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ej1 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (ej1) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ej1 parseFrom(vi1 data) throws i18 {
        return (ej1) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static ej1 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (ej1) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ej1 parseFrom(byte[] data) throws i18 {
        return (ej1) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static ej1 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (ej1) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ej1 parseFrom(InputStream input) throws IOException {
        return (ej1) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static ej1 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ej1) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ej1 parseFrom(n42 input) throws IOException {
        return (ej1) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static ej1 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (ej1) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
