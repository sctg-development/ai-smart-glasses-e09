package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class suf extends nq6<suf, b> implements tuf {
    private static final suf DEFAULT_INSTANCE;
    public static final int HTTP_HEADER_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<suf> PARSER = null;
    public static final int URL_QUERY_PARAMETER_FIELD_NUMBER = 3;
    private String name_ = "";
    private String httpHeader_ = "";
    private String urlQueryParameter_ = "";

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

    public static final class b extends nq6.b<suf, b> implements tuf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearHttpHeader() {
            e();
            ((suf) this.b).clearHttpHeader();
            return this;
        }

        public b clearName() {
            e();
            ((suf) this.b).clearName();
            return this;
        }

        public b clearUrlQueryParameter() {
            e();
            ((suf) this.b).clearUrlQueryParameter();
            return this;
        }

        @Override // defpackage.tuf
        public String getHttpHeader() {
            return ((suf) this.b).getHttpHeader();
        }

        @Override // defpackage.tuf
        public ui1 getHttpHeaderBytes() {
            return ((suf) this.b).getHttpHeaderBytes();
        }

        @Override // defpackage.tuf
        public String getName() {
            return ((suf) this.b).getName();
        }

        @Override // defpackage.tuf
        public ui1 getNameBytes() {
            return ((suf) this.b).getNameBytes();
        }

        @Override // defpackage.tuf
        public String getUrlQueryParameter() {
            return ((suf) this.b).getUrlQueryParameter();
        }

        @Override // defpackage.tuf
        public ui1 getUrlQueryParameterBytes() {
            return ((suf) this.b).getUrlQueryParameterBytes();
        }

        public b setHttpHeader(String str) {
            e();
            ((suf) this.b).setHttpHeader(str);
            return this;
        }

        public b setHttpHeaderBytes(ui1 ui1Var) {
            e();
            ((suf) this.b).setHttpHeaderBytes(ui1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((suf) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((suf) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setUrlQueryParameter(String str) {
            e();
            ((suf) this.b).setUrlQueryParameter(str);
            return this;
        }

        public b setUrlQueryParameterBytes(ui1 ui1Var) {
            e();
            ((suf) this.b).setUrlQueryParameterBytes(ui1Var);
            return this;
        }

        private b() {
            super(suf.DEFAULT_INSTANCE);
        }
    }

    static {
        suf sufVar = new suf();
        DEFAULT_INSTANCE = sufVar;
        nq6.h0(suf.class, sufVar);
    }

    private suf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHttpHeader() {
        this.httpHeader_ = getDefaultInstance().getHttpHeader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUrlQueryParameter() {
        this.urlQueryParameter_ = getDefaultInstance().getUrlQueryParameter();
    }

    public static suf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static suf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (suf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static suf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (suf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<suf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHttpHeader(String str) {
        str.getClass();
        this.httpHeader_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHttpHeaderBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.httpHeader_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlQueryParameter(String str) {
        str.getClass();
        this.urlQueryParameter_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlQueryParameterBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.urlQueryParameter_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.tuf
    public String getHttpHeader() {
        return this.httpHeader_;
    }

    @Override // defpackage.tuf
    public ui1 getHttpHeaderBytes() {
        return ui1.copyFromUtf8(this.httpHeader_);
    }

    @Override // defpackage.tuf
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.tuf
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.tuf
    public String getUrlQueryParameter() {
        return this.urlQueryParameter_;
    }

    @Override // defpackage.tuf
    public ui1 getUrlQueryParameterBytes() {
        return ui1.copyFromUtf8(this.urlQueryParameter_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new suf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"name_", "httpHeader_", "urlQueryParameter_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<suf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (suf.class) {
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

    public static b newBuilder(suf sufVar) {
        return DEFAULT_INSTANCE.o(sufVar);
    }

    public static suf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (suf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static suf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (suf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static suf parseFrom(ui1 ui1Var) throws j18 {
        return (suf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static suf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (suf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static suf parseFrom(byte[] bArr) throws j18 {
        return (suf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static suf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (suf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static suf parseFrom(InputStream inputStream) throws IOException {
        return (suf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static suf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (suf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static suf parseFrom(o42 o42Var) throws IOException {
        return (suf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static suf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (suf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
