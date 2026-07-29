package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class ig0 extends nq6<ig0, b> implements jg0 {
    public static final int AUDIENCES_FIELD_NUMBER = 2;
    private static final ig0 DEFAULT_INSTANCE;
    private static volatile y0c<ig0> PARSER = null;
    public static final int PROVIDER_ID_FIELD_NUMBER = 1;
    private String providerId_ = "";
    private String audiences_ = "";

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

    public static final class b extends nq6.b<ig0, b> implements jg0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearAudiences() {
            e();
            ((ig0) this.b).clearAudiences();
            return this;
        }

        public b clearProviderId() {
            e();
            ((ig0) this.b).clearProviderId();
            return this;
        }

        @Override // defpackage.jg0
        public String getAudiences() {
            return ((ig0) this.b).getAudiences();
        }

        @Override // defpackage.jg0
        public ui1 getAudiencesBytes() {
            return ((ig0) this.b).getAudiencesBytes();
        }

        @Override // defpackage.jg0
        public String getProviderId() {
            return ((ig0) this.b).getProviderId();
        }

        @Override // defpackage.jg0
        public ui1 getProviderIdBytes() {
            return ((ig0) this.b).getProviderIdBytes();
        }

        public b setAudiences(String str) {
            e();
            ((ig0) this.b).setAudiences(str);
            return this;
        }

        public b setAudiencesBytes(ui1 ui1Var) {
            e();
            ((ig0) this.b).setAudiencesBytes(ui1Var);
            return this;
        }

        public b setProviderId(String str) {
            e();
            ((ig0) this.b).setProviderId(str);
            return this;
        }

        public b setProviderIdBytes(ui1 ui1Var) {
            e();
            ((ig0) this.b).setProviderIdBytes(ui1Var);
            return this;
        }

        private b() {
            super(ig0.DEFAULT_INSTANCE);
        }
    }

    static {
        ig0 ig0Var = new ig0();
        DEFAULT_INSTANCE = ig0Var;
        nq6.h0(ig0.class, ig0Var);
    }

    private ig0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAudiences() {
        this.audiences_ = getDefaultInstance().getAudiences();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProviderId() {
        this.providerId_ = getDefaultInstance().getProviderId();
    }

    public static ig0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ig0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ig0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ig0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ig0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ig0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudiences(String str) {
        str.getClass();
        this.audiences_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudiencesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.audiences_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProviderId(String str) {
        str.getClass();
        this.providerId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProviderIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.providerId_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.jg0
    public String getAudiences() {
        return this.audiences_;
    }

    @Override // defpackage.jg0
    public ui1 getAudiencesBytes() {
        return ui1.copyFromUtf8(this.audiences_);
    }

    @Override // defpackage.jg0
    public String getProviderId() {
        return this.providerId_;
    }

    @Override // defpackage.jg0
    public ui1 getProviderIdBytes() {
        return ui1.copyFromUtf8(this.providerId_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ig0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"providerId_", "audiences_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ig0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ig0.class) {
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

    public static b newBuilder(ig0 ig0Var) {
        return DEFAULT_INSTANCE.o(ig0Var);
    }

    public static ig0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ig0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ig0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ig0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ig0 parseFrom(ui1 ui1Var) throws j18 {
        return (ig0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ig0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ig0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ig0 parseFrom(byte[] bArr) throws j18 {
        return (ig0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ig0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ig0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ig0 parseFrom(InputStream inputStream) throws IOException {
        return (ig0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ig0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ig0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ig0 parseFrom(o42 o42Var) throws IOException {
        return (ig0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ig0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ig0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
