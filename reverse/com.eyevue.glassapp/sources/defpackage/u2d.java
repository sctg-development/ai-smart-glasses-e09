package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class u2d extends nq6<u2d, b> implements v2d {
    private static final u2d DEFAULT_INSTANCE;
    private static volatile y0c<u2d> PARSER = null;
    public static final int W_FIELD_NUMBER = 4;
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    public static final int Z_FIELD_NUMBER = 3;
    private double w_;
    private double x_;
    private double y_;
    private double z_;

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

    public static final class b extends nq6.b<u2d, b> implements v2d {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearW() {
            e();
            ((u2d) this.b).clearW();
            return this;
        }

        public b clearX() {
            e();
            ((u2d) this.b).clearX();
            return this;
        }

        public b clearY() {
            e();
            ((u2d) this.b).clearY();
            return this;
        }

        public b clearZ() {
            e();
            ((u2d) this.b).clearZ();
            return this;
        }

        @Override // defpackage.v2d
        public double getW() {
            return ((u2d) this.b).getW();
        }

        @Override // defpackage.v2d
        public double getX() {
            return ((u2d) this.b).getX();
        }

        @Override // defpackage.v2d
        public double getY() {
            return ((u2d) this.b).getY();
        }

        @Override // defpackage.v2d
        public double getZ() {
            return ((u2d) this.b).getZ();
        }

        public b setW(double d) {
            e();
            ((u2d) this.b).setW(d);
            return this;
        }

        public b setX(double d) {
            e();
            ((u2d) this.b).setX(d);
            return this;
        }

        public b setY(double d) {
            e();
            ((u2d) this.b).setY(d);
            return this;
        }

        public b setZ(double d) {
            e();
            ((u2d) this.b).setZ(d);
            return this;
        }

        private b() {
            super(u2d.DEFAULT_INSTANCE);
        }
    }

    static {
        u2d u2dVar = new u2d();
        DEFAULT_INSTANCE = u2dVar;
        nq6.h0(u2d.class, u2dVar);
    }

    private u2d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearW() {
        this.w_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearX() {
        this.x_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearY() {
        this.y_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearZ() {
        this.z_ = 0.0d;
    }

    public static u2d getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static u2d parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (u2d) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static u2d parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (u2d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<u2d> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setW(double d) {
        this.w_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setX(double d) {
        this.x_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setY(double d) {
        this.y_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZ(double d) {
        this.z_ = d;
    }

    @Override // defpackage.v2d
    public double getW() {
        return this.w_;
    }

    @Override // defpackage.v2d
    public double getX() {
        return this.x_;
    }

    @Override // defpackage.v2d
    public double getY() {
        return this.y_;
    }

    @Override // defpackage.v2d
    public double getZ() {
        return this.z_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new u2d();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003\u0000\u0004\u0000", new Object[]{"x_", "y_", "z_", "w_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<u2d> cVar = PARSER;
                if (cVar == null) {
                    synchronized (u2d.class) {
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

    public static b newBuilder(u2d u2dVar) {
        return DEFAULT_INSTANCE.o(u2dVar);
    }

    public static u2d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (u2d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static u2d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (u2d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static u2d parseFrom(ui1 ui1Var) throws j18 {
        return (u2d) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static u2d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (u2d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static u2d parseFrom(byte[] bArr) throws j18 {
        return (u2d) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static u2d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (u2d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static u2d parseFrom(InputStream inputStream) throws IOException {
        return (u2d) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static u2d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (u2d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static u2d parseFrom(o42 o42Var) throws IOException {
        return (u2d) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static u2d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (u2d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
