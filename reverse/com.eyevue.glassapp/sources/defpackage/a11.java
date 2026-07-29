package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class a11 extends nq6<a11, b> implements b11 {
    public static final int BITMAP_FIELD_NUMBER = 1;
    private static final a11 DEFAULT_INSTANCE;
    public static final int PADDING_FIELD_NUMBER = 2;
    private static volatile y0c<a11> PARSER;
    private ui1 bitmap_ = ui1.e;
    private int padding_;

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

    public static final class b extends nq6.b<a11, b> implements b11 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearBitmap() {
            e();
            ((a11) this.b).clearBitmap();
            return this;
        }

        public b clearPadding() {
            e();
            ((a11) this.b).clearPadding();
            return this;
        }

        @Override // defpackage.b11
        public ui1 getBitmap() {
            return ((a11) this.b).getBitmap();
        }

        @Override // defpackage.b11
        public int getPadding() {
            return ((a11) this.b).getPadding();
        }

        public b setBitmap(ui1 ui1Var) {
            e();
            ((a11) this.b).setBitmap(ui1Var);
            return this;
        }

        public b setPadding(int i) {
            e();
            ((a11) this.b).setPadding(i);
            return this;
        }

        private b() {
            super(a11.DEFAULT_INSTANCE);
        }
    }

    static {
        a11 a11Var = new a11();
        DEFAULT_INSTANCE = a11Var;
        nq6.h0(a11.class, a11Var);
    }

    private a11() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBitmap() {
        this.bitmap_ = getDefaultInstance().getBitmap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPadding() {
        this.padding_ = 0;
    }

    public static a11 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static a11 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (a11) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static a11 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (a11) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<a11> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBitmap(ui1 ui1Var) {
        ui1Var.getClass();
        this.bitmap_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPadding(int i) {
        this.padding_ = i;
    }

    @Override // defpackage.b11
    public ui1 getBitmap() {
        return this.bitmap_;
    }

    @Override // defpackage.b11
    public int getPadding() {
        return this.padding_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new a11();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0004", new Object[]{"bitmap_", "padding_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<a11> cVar = PARSER;
                if (cVar == null) {
                    synchronized (a11.class) {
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

    public static b newBuilder(a11 a11Var) {
        return DEFAULT_INSTANCE.o(a11Var);
    }

    public static a11 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (a11) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static a11 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (a11) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static a11 parseFrom(ui1 ui1Var) throws j18 {
        return (a11) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static a11 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (a11) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static a11 parseFrom(byte[] bArr) throws j18 {
        return (a11) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static a11 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (a11) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static a11 parseFrom(InputStream inputStream) throws IOException {
        return (a11) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static a11 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (a11) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static a11 parseFrom(o42 o42Var) throws IOException {
        return (a11) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static a11 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (a11) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
