package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class td4 extends nq6<td4, b> implements ud4 {
    private static final td4 DEFAULT_INSTANCE;
    private static volatile y0c<td4> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;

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

    public static final class b extends nq6.b<td4, b> implements ud4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((td4) this.b).clearValue();
            return this;
        }

        @Override // defpackage.ud4
        public double getValue() {
            return ((td4) this.b).getValue();
        }

        public b setValue(double value) {
            e();
            ((td4) this.b).setValue(value);
            return this;
        }

        private b() {
            super(td4.DEFAULT_INSTANCE);
        }
    }

    static {
        td4 td4Var = new td4();
        DEFAULT_INSTANCE = td4Var;
        nq6.h0(td4.class, td4Var);
    }

    private td4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0.0d;
    }

    public static td4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static td4 of(double value) {
        return newBuilder().setValue(value).build();
    }

    public static td4 parseDelimitedFrom(InputStream input) throws IOException {
        return (td4) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static td4 parseFrom(ByteBuffer data) throws j18 {
        return (td4) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<td4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(double value) {
        this.value_ = value;
    }

    @Override // defpackage.ud4
    public double getValue() {
        return this.value_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new td4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<td4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (td4.class) {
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

    public static b newBuilder(td4 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static td4 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (td4) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static td4 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (td4) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static td4 parseFrom(ui1 data) throws j18 {
        return (td4) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static td4 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (td4) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static td4 parseFrom(byte[] data) throws j18 {
        return (td4) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static td4 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (td4) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static td4 parseFrom(InputStream input) throws IOException {
        return (td4) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static td4 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (td4) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static td4 parseFrom(o42 input) throws IOException {
        return (td4) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static td4 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (td4) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
