package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class u81 extends nq6<u81, b> implements v81 {
    private static final u81 DEFAULT_INSTANCE;
    private static volatile y0c<u81> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private boolean value_;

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

    public static final class b extends nq6.b<u81, b> implements v81 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((u81) this.b).clearValue();
            return this;
        }

        @Override // defpackage.v81
        public boolean getValue() {
            return ((u81) this.b).getValue();
        }

        public b setValue(boolean value) {
            e();
            ((u81) this.b).setValue(value);
            return this;
        }

        private b() {
            super(u81.DEFAULT_INSTANCE);
        }
    }

    static {
        u81 u81Var = new u81();
        DEFAULT_INSTANCE = u81Var;
        nq6.h0(u81.class, u81Var);
    }

    private u81() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = false;
    }

    public static u81 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static u81 of(boolean value) {
        return newBuilder().setValue(value).build();
    }

    public static u81 parseDelimitedFrom(InputStream input) throws IOException {
        return (u81) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static u81 parseFrom(ByteBuffer data) throws j18 {
        return (u81) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<u81> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(boolean value) {
        this.value_ = value;
    }

    @Override // defpackage.v81
    public boolean getValue() {
        return this.value_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new u81();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<u81> cVar = PARSER;
                if (cVar == null) {
                    synchronized (u81.class) {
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

    public static b newBuilder(u81 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static u81 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (u81) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u81 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (u81) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u81 parseFrom(ui1 data) throws j18 {
        return (u81) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static u81 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (u81) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u81 parseFrom(byte[] data) throws j18 {
        return (u81) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static u81 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (u81) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u81 parseFrom(InputStream input) throws IOException {
        return (u81) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static u81 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (u81) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u81 parseFrom(o42 input) throws IOException {
        return (u81) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static u81 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (u81) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
