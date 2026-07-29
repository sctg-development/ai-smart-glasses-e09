package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class uld extends nq6<uld, b> implements vld {
    private static final uld DEFAULT_INSTANCE;
    private static volatile y0c<uld> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    public static final int SERVING_DATA_FIELD_NUMBER = 2;
    private String requestId_ = "";
    private String servingData_ = "";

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

    public static final class b extends nq6.b<uld, b> implements vld {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearRequestId() {
            e();
            ((uld) this.b).clearRequestId();
            return this;
        }

        public b clearServingData() {
            e();
            ((uld) this.b).clearServingData();
            return this;
        }

        @Override // defpackage.vld
        public String getRequestId() {
            return ((uld) this.b).getRequestId();
        }

        @Override // defpackage.vld
        public ui1 getRequestIdBytes() {
            return ((uld) this.b).getRequestIdBytes();
        }

        @Override // defpackage.vld
        public String getServingData() {
            return ((uld) this.b).getServingData();
        }

        @Override // defpackage.vld
        public ui1 getServingDataBytes() {
            return ((uld) this.b).getServingDataBytes();
        }

        public b setRequestId(String str) {
            e();
            ((uld) this.b).setRequestId(str);
            return this;
        }

        public b setRequestIdBytes(ui1 ui1Var) {
            e();
            ((uld) this.b).setRequestIdBytes(ui1Var);
            return this;
        }

        public b setServingData(String str) {
            e();
            ((uld) this.b).setServingData(str);
            return this;
        }

        public b setServingDataBytes(ui1 ui1Var) {
            e();
            ((uld) this.b).setServingDataBytes(ui1Var);
            return this;
        }

        private b() {
            super(uld.DEFAULT_INSTANCE);
        }
    }

    static {
        uld uldVar = new uld();
        DEFAULT_INSTANCE = uldVar;
        nq6.h0(uld.class, uldVar);
    }

    private uld() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServingData() {
        this.servingData_ = getDefaultInstance().getServingData();
    }

    public static uld getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static uld parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (uld) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static uld parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (uld) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<uld> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestId(String str) {
        str.getClass();
        this.requestId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.requestId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServingData(String str) {
        str.getClass();
        this.servingData_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServingDataBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.servingData_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.vld
    public String getRequestId() {
        return this.requestId_;
    }

    @Override // defpackage.vld
    public ui1 getRequestIdBytes() {
        return ui1.copyFromUtf8(this.requestId_);
    }

    @Override // defpackage.vld
    public String getServingData() {
        return this.servingData_;
    }

    @Override // defpackage.vld
    public ui1 getServingDataBytes() {
        return ui1.copyFromUtf8(this.servingData_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new uld();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"requestId_", "servingData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<uld> cVar = PARSER;
                if (cVar == null) {
                    synchronized (uld.class) {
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

    public static b newBuilder(uld uldVar) {
        return DEFAULT_INSTANCE.o(uldVar);
    }

    public static uld parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (uld) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static uld parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (uld) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static uld parseFrom(ui1 ui1Var) throws j18 {
        return (uld) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static uld parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (uld) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static uld parseFrom(byte[] bArr) throws j18 {
        return (uld) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static uld parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (uld) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static uld parseFrom(InputStream inputStream) throws IOException {
        return (uld) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static uld parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (uld) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static uld parseFrom(o42 o42Var) throws IOException {
        return (uld) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static uld parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (uld) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
