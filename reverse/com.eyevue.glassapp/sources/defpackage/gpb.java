package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class gpb extends nq6<gpb, b> implements hpb {
    private static final gpb DEFAULT_INSTANCE;
    public static final int METADATA_TYPE_FIELD_NUMBER = 2;
    private static volatile y0c<gpb> PARSER = null;
    public static final int RESPONSE_TYPE_FIELD_NUMBER = 1;
    private String responseType_ = "";
    private String metadataType_ = "";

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

    public static final class b extends nq6.b<gpb, b> implements hpb {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearMetadataType() {
            e();
            ((gpb) this.b).clearMetadataType();
            return this;
        }

        public b clearResponseType() {
            e();
            ((gpb) this.b).clearResponseType();
            return this;
        }

        @Override // defpackage.hpb
        public String getMetadataType() {
            return ((gpb) this.b).getMetadataType();
        }

        @Override // defpackage.hpb
        public ui1 getMetadataTypeBytes() {
            return ((gpb) this.b).getMetadataTypeBytes();
        }

        @Override // defpackage.hpb
        public String getResponseType() {
            return ((gpb) this.b).getResponseType();
        }

        @Override // defpackage.hpb
        public ui1 getResponseTypeBytes() {
            return ((gpb) this.b).getResponseTypeBytes();
        }

        public b setMetadataType(String str) {
            e();
            ((gpb) this.b).setMetadataType(str);
            return this;
        }

        public b setMetadataTypeBytes(ui1 ui1Var) {
            e();
            ((gpb) this.b).setMetadataTypeBytes(ui1Var);
            return this;
        }

        public b setResponseType(String str) {
            e();
            ((gpb) this.b).setResponseType(str);
            return this;
        }

        public b setResponseTypeBytes(ui1 ui1Var) {
            e();
            ((gpb) this.b).setResponseTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(gpb.DEFAULT_INSTANCE);
        }
    }

    static {
        gpb gpbVar = new gpb();
        DEFAULT_INSTANCE = gpbVar;
        nq6.h0(gpb.class, gpbVar);
    }

    private gpb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetadataType() {
        this.metadataType_ = getDefaultInstance().getMetadataType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseType() {
        this.responseType_ = getDefaultInstance().getResponseType();
    }

    public static gpb getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gpb parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gpb) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gpb parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gpb) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gpb> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetadataType(String str) {
        str.getClass();
        this.metadataType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetadataTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.metadataType_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseType(String str) {
        str.getClass();
        this.responseType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.responseType_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.hpb
    public String getMetadataType() {
        return this.metadataType_;
    }

    @Override // defpackage.hpb
    public ui1 getMetadataTypeBytes() {
        return ui1.copyFromUtf8(this.metadataType_);
    }

    @Override // defpackage.hpb
    public String getResponseType() {
        return this.responseType_;
    }

    @Override // defpackage.hpb
    public ui1 getResponseTypeBytes() {
        return ui1.copyFromUtf8(this.responseType_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gpb();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"responseType_", "metadataType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gpb> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gpb.class) {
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

    public static b newBuilder(gpb gpbVar) {
        return DEFAULT_INSTANCE.o(gpbVar);
    }

    public static gpb parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gpb) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gpb parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gpb) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gpb parseFrom(ui1 ui1Var) throws j18 {
        return (gpb) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static gpb parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gpb) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gpb parseFrom(byte[] bArr) throws j18 {
        return (gpb) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gpb parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gpb) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gpb parseFrom(InputStream inputStream) throws IOException {
        return (gpb) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gpb parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gpb) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gpb parseFrom(o42 o42Var) throws IOException {
        return (gpb) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gpb parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gpb) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
