package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ph8 extends nq6<ph8, b> implements qh8 {
    private static final ph8 DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile y0c<ph8> PARSER;
    private double latitude_;
    private double longitude_;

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

    public static final class b extends nq6.b<ph8, b> implements qh8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLatitude() {
            e();
            ((ph8) this.b).clearLatitude();
            return this;
        }

        public b clearLongitude() {
            e();
            ((ph8) this.b).clearLongitude();
            return this;
        }

        @Override // defpackage.qh8
        public double getLatitude() {
            return ((ph8) this.b).getLatitude();
        }

        @Override // defpackage.qh8
        public double getLongitude() {
            return ((ph8) this.b).getLongitude();
        }

        public b setLatitude(double d) {
            e();
            ((ph8) this.b).setLatitude(d);
            return this;
        }

        public b setLongitude(double d) {
            e();
            ((ph8) this.b).setLongitude(d);
            return this;
        }

        private b() {
            super(ph8.DEFAULT_INSTANCE);
        }
    }

    static {
        ph8 ph8Var = new ph8();
        DEFAULT_INSTANCE = ph8Var;
        nq6.h0(ph8.class, ph8Var);
    }

    private ph8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLatitude() {
        this.latitude_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLongitude() {
        this.longitude_ = 0.0d;
    }

    public static ph8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ph8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ph8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ph8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ph8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ph8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatitude(double d) {
        this.latitude_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLongitude(double d) {
        this.longitude_ = d;
    }

    @Override // defpackage.qh8
    public double getLatitude() {
        return this.latitude_;
    }

    @Override // defpackage.qh8
    public double getLongitude() {
        return this.longitude_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ph8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"latitude_", "longitude_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ph8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ph8.class) {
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

    public static b newBuilder(ph8 ph8Var) {
        return DEFAULT_INSTANCE.o(ph8Var);
    }

    public static ph8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ph8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ph8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ph8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ph8 parseFrom(ui1 ui1Var) throws j18 {
        return (ph8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ph8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ph8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ph8 parseFrom(byte[] bArr) throws j18 {
        return (ph8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ph8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ph8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ph8 parseFrom(InputStream inputStream) throws IOException {
        return (ph8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ph8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ph8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ph8 parseFrom(o42 o42Var) throws IOException {
        return (ph8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ph8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ph8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
