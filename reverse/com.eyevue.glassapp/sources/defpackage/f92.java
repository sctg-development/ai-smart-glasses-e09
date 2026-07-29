package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class f92 extends nq6<f92, b> implements v92 {
    public static final int ALPHA_FIELD_NUMBER = 4;
    public static final int BLUE_FIELD_NUMBER = 3;
    private static final f92 DEFAULT_INSTANCE;
    public static final int GREEN_FIELD_NUMBER = 2;
    private static volatile y0c<f92> PARSER = null;
    public static final int RED_FIELD_NUMBER = 1;
    private tt5 alpha_;
    private int bitField0_;
    private float blue_;
    private float green_;
    private float red_;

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

    public static final class b extends nq6.b<f92, b> implements v92 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearAlpha() {
            e();
            ((f92) this.b).clearAlpha();
            return this;
        }

        public b clearBlue() {
            e();
            ((f92) this.b).clearBlue();
            return this;
        }

        public b clearGreen() {
            e();
            ((f92) this.b).clearGreen();
            return this;
        }

        public b clearRed() {
            e();
            ((f92) this.b).clearRed();
            return this;
        }

        @Override // defpackage.v92
        public tt5 getAlpha() {
            return ((f92) this.b).getAlpha();
        }

        @Override // defpackage.v92
        public float getBlue() {
            return ((f92) this.b).getBlue();
        }

        @Override // defpackage.v92
        public float getGreen() {
            return ((f92) this.b).getGreen();
        }

        @Override // defpackage.v92
        public float getRed() {
            return ((f92) this.b).getRed();
        }

        @Override // defpackage.v92
        public boolean hasAlpha() {
            return ((f92) this.b).hasAlpha();
        }

        public b mergeAlpha(tt5 tt5Var) {
            e();
            ((f92) this.b).mergeAlpha(tt5Var);
            return this;
        }

        public b setAlpha(tt5 tt5Var) {
            e();
            ((f92) this.b).setAlpha(tt5Var);
            return this;
        }

        public b setBlue(float f) {
            e();
            ((f92) this.b).setBlue(f);
            return this;
        }

        public b setGreen(float f) {
            e();
            ((f92) this.b).setGreen(f);
            return this;
        }

        public b setRed(float f) {
            e();
            ((f92) this.b).setRed(f);
            return this;
        }

        private b() {
            super(f92.DEFAULT_INSTANCE);
        }

        public b setAlpha(tt5.b bVar) {
            e();
            ((f92) this.b).setAlpha(bVar.build());
            return this;
        }
    }

    static {
        f92 f92Var = new f92();
        DEFAULT_INSTANCE = f92Var;
        nq6.h0(f92.class, f92Var);
    }

    private f92() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlpha() {
        this.alpha_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBlue() {
        this.blue_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGreen() {
        this.green_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRed() {
        this.red_ = 0.0f;
    }

    public static f92 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAlpha(tt5 tt5Var) {
        tt5Var.getClass();
        tt5 tt5Var2 = this.alpha_;
        if (tt5Var2 == null || tt5Var2 == tt5.getDefaultInstance()) {
            this.alpha_ = tt5Var;
        } else {
            this.alpha_ = tt5.newBuilder(this.alpha_).mergeFrom(tt5Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static f92 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (f92) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static f92 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (f92) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<f92> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlpha(tt5 tt5Var) {
        tt5Var.getClass();
        this.alpha_ = tt5Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlue(float f) {
        this.blue_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGreen(float f) {
        this.green_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRed(float f) {
        this.red_ = f;
    }

    @Override // defpackage.v92
    public tt5 getAlpha() {
        tt5 tt5Var = this.alpha_;
        return tt5Var == null ? tt5.getDefaultInstance() : tt5Var;
    }

    @Override // defpackage.v92
    public float getBlue() {
        return this.blue_;
    }

    @Override // defpackage.v92
    public float getGreen() {
        return this.green_;
    }

    @Override // defpackage.v92
    public float getRed() {
        return this.red_;
    }

    @Override // defpackage.v92
    public boolean hasAlpha() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new f92();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0001\u0002\u0001\u0003\u0001\u0004ဉ\u0000", new Object[]{"bitField0_", "red_", "green_", "blue_", "alpha_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<f92> cVar = PARSER;
                if (cVar == null) {
                    synchronized (f92.class) {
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

    public static b newBuilder(f92 f92Var) {
        return DEFAULT_INSTANCE.o(f92Var);
    }

    public static f92 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (f92) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static f92 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (f92) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static f92 parseFrom(ui1 ui1Var) throws j18 {
        return (f92) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static f92 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (f92) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static f92 parseFrom(byte[] bArr) throws j18 {
        return (f92) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static f92 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (f92) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static f92 parseFrom(InputStream inputStream) throws IOException {
        return (f92) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static f92 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (f92) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static f92 parseFrom(o42 o42Var) throws IOException {
        return (f92) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static f92 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (f92) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
