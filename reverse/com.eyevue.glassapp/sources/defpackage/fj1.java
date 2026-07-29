package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class fj1 extends nq6<fj1, b> implements gj1 {
    private static final fj1 DEFAULT_INSTANCE;
    private static volatile y0c<fj1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private ui1 value_ = ui1.e;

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

    public static final class b extends nq6.b<fj1, b> implements gj1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((fj1) this.b).clearValue();
            return this;
        }

        @Override // defpackage.gj1
        public ui1 getValue() {
            return ((fj1) this.b).getValue();
        }

        public b setValue(ui1 value) {
            e();
            ((fj1) this.b).setValue(value);
            return this;
        }

        private b() {
            super(fj1.DEFAULT_INSTANCE);
        }
    }

    static {
        fj1 fj1Var = new fj1();
        DEFAULT_INSTANCE = fj1Var;
        nq6.h0(fj1.class, fj1Var);
    }

    private fj1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static fj1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fj1 of(ui1 value) {
        return newBuilder().setValue(value).build();
    }

    public static fj1 parseDelimitedFrom(InputStream input) throws IOException {
        return (fj1) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static fj1 parseFrom(ByteBuffer data) throws j18 {
        return (fj1) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<fj1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(ui1 value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // defpackage.gj1
    public ui1 getValue() {
        return this.value_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new fj1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fj1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fj1.class) {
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

    public static b newBuilder(fj1 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static fj1 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fj1) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fj1 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (fj1) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fj1 parseFrom(ui1 data) throws j18 {
        return (fj1) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static fj1 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (fj1) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fj1 parseFrom(byte[] data) throws j18 {
        return (fj1) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static fj1 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (fj1) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fj1 parseFrom(InputStream input) throws IOException {
        return (fj1) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static fj1 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fj1) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fj1 parseFrom(o42 input) throws IOException {
        return (fj1) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static fj1 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (fj1) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
