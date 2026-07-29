package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class dmd extends nq6<dmd, b> implements emd {
    public static final int CALLER_IP_FIELD_NUMBER = 1;
    public static final int CALLER_SUPPLIED_USER_AGENT_FIELD_NUMBER = 2;
    private static final dmd DEFAULT_INSTANCE;
    private static volatile y0c<dmd> PARSER;
    private String callerIp_ = "";
    private String callerSuppliedUserAgent_ = "";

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

    public static final class b extends nq6.b<dmd, b> implements emd {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCallerIp() {
            e();
            ((dmd) this.b).clearCallerIp();
            return this;
        }

        public b clearCallerSuppliedUserAgent() {
            e();
            ((dmd) this.b).clearCallerSuppliedUserAgent();
            return this;
        }

        @Override // defpackage.emd
        public String getCallerIp() {
            return ((dmd) this.b).getCallerIp();
        }

        @Override // defpackage.emd
        public ui1 getCallerIpBytes() {
            return ((dmd) this.b).getCallerIpBytes();
        }

        @Override // defpackage.emd
        public String getCallerSuppliedUserAgent() {
            return ((dmd) this.b).getCallerSuppliedUserAgent();
        }

        @Override // defpackage.emd
        public ui1 getCallerSuppliedUserAgentBytes() {
            return ((dmd) this.b).getCallerSuppliedUserAgentBytes();
        }

        public b setCallerIp(String str) {
            e();
            ((dmd) this.b).setCallerIp(str);
            return this;
        }

        public b setCallerIpBytes(ui1 ui1Var) {
            e();
            ((dmd) this.b).setCallerIpBytes(ui1Var);
            return this;
        }

        public b setCallerSuppliedUserAgent(String str) {
            e();
            ((dmd) this.b).setCallerSuppliedUserAgent(str);
            return this;
        }

        public b setCallerSuppliedUserAgentBytes(ui1 ui1Var) {
            e();
            ((dmd) this.b).setCallerSuppliedUserAgentBytes(ui1Var);
            return this;
        }

        private b() {
            super(dmd.DEFAULT_INSTANCE);
        }
    }

    static {
        dmd dmdVar = new dmd();
        DEFAULT_INSTANCE = dmdVar;
        nq6.h0(dmd.class, dmdVar);
    }

    private dmd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCallerIp() {
        this.callerIp_ = getDefaultInstance().getCallerIp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCallerSuppliedUserAgent() {
        this.callerSuppliedUserAgent_ = getDefaultInstance().getCallerSuppliedUserAgent();
    }

    public static dmd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static dmd parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (dmd) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static dmd parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (dmd) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<dmd> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallerIp(String str) {
        str.getClass();
        this.callerIp_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallerIpBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.callerIp_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallerSuppliedUserAgent(String str) {
        str.getClass();
        this.callerSuppliedUserAgent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallerSuppliedUserAgentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.callerSuppliedUserAgent_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.emd
    public String getCallerIp() {
        return this.callerIp_;
    }

    @Override // defpackage.emd
    public ui1 getCallerIpBytes() {
        return ui1.copyFromUtf8(this.callerIp_);
    }

    @Override // defpackage.emd
    public String getCallerSuppliedUserAgent() {
        return this.callerSuppliedUserAgent_;
    }

    @Override // defpackage.emd
    public ui1 getCallerSuppliedUserAgentBytes() {
        return ui1.copyFromUtf8(this.callerSuppliedUserAgent_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new dmd();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"callerIp_", "callerSuppliedUserAgent_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<dmd> cVar = PARSER;
                if (cVar == null) {
                    synchronized (dmd.class) {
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

    public static b newBuilder(dmd dmdVar) {
        return DEFAULT_INSTANCE.o(dmdVar);
    }

    public static dmd parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (dmd) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static dmd parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (dmd) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static dmd parseFrom(ui1 ui1Var) throws j18 {
        return (dmd) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static dmd parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (dmd) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static dmd parseFrom(byte[] bArr) throws j18 {
        return (dmd) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static dmd parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (dmd) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static dmd parseFrom(InputStream inputStream) throws IOException {
        return (dmd) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static dmd parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (dmd) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static dmd parseFrom(o42 o42Var) throws IOException {
        return (dmd) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static dmd parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (dmd) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
