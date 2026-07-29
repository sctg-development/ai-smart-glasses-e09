package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class dt7 extends mq6<dt7, b> implements gt7 {
    private static final dt7 DEFAULT_INSTANCE;
    private static volatile z0c<dt7> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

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

    public static final class b extends mq6.b<dt7, b> implements gt7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((dt7) this.b).clearValue();
            return this;
        }

        @Override // defpackage.gt7
        public long getValue() {
            return ((dt7) this.b).getValue();
        }

        public b setValue(long value) {
            e();
            ((dt7) this.b).setValue(value);
            return this;
        }

        private b() {
            super(dt7.DEFAULT_INSTANCE);
        }
    }

    static {
        dt7 dt7Var = new dt7();
        DEFAULT_INSTANCE = dt7Var;
        mq6.g0(dt7.class, dt7Var);
    }

    private dt7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0L;
    }

    public static dt7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static dt7 of(long value) {
        return newBuilder().setValue(value).build();
    }

    public static dt7 parseDelimitedFrom(InputStream input) throws IOException {
        return (dt7) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static dt7 parseFrom(ByteBuffer data) throws i18 {
        return (dt7) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<dt7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(long value) {
        this.value_ = value;
    }

    @Override // defpackage.gt7
    public long getValue() {
        return this.value_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new dt7();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<dt7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (dt7.class) {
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

    public static b newBuilder(dt7 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static dt7 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (dt7) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static dt7 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (dt7) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static dt7 parseFrom(vi1 data) throws i18 {
        return (dt7) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static dt7 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (dt7) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static dt7 parseFrom(byte[] data) throws i18 {
        return (dt7) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static dt7 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (dt7) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static dt7 parseFrom(InputStream input) throws IOException {
        return (dt7) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static dt7 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (dt7) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static dt7 parseFrom(n42 input) throws IOException {
        return (dt7) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static dt7 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (dt7) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
