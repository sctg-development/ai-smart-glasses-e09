package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class qb7 extends nq6<qb7, b> implements sb7 {
    public static final int CACHE_FILL_BYTES_FIELD_NUMBER = 12;
    public static final int CACHE_HIT_FIELD_NUMBER = 9;
    public static final int CACHE_LOOKUP_FIELD_NUMBER = 11;
    public static final int CACHE_VALIDATED_WITH_ORIGIN_SERVER_FIELD_NUMBER = 10;
    private static final qb7 DEFAULT_INSTANCE;
    public static final int LATENCY_FIELD_NUMBER = 14;
    private static volatile y0c<qb7> PARSER = null;
    public static final int PROTOCOL_FIELD_NUMBER = 15;
    public static final int REFERER_FIELD_NUMBER = 8;
    public static final int REMOTE_IP_FIELD_NUMBER = 7;
    public static final int REQUEST_METHOD_FIELD_NUMBER = 1;
    public static final int REQUEST_SIZE_FIELD_NUMBER = 3;
    public static final int REQUEST_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_SIZE_FIELD_NUMBER = 5;
    public static final int SERVER_IP_FIELD_NUMBER = 13;
    public static final int STATUS_FIELD_NUMBER = 4;
    public static final int USER_AGENT_FIELD_NUMBER = 6;
    private int bitField0_;
    private long cacheFillBytes_;
    private boolean cacheHit_;
    private boolean cacheLookup_;
    private boolean cacheValidatedWithOriginServer_;
    private cl4 latency_;
    private long requestSize_;
    private long responseSize_;
    private int status_;
    private String requestMethod_ = "";
    private String requestUrl_ = "";
    private String userAgent_ = "";
    private String remoteIp_ = "";
    private String serverIp_ = "";
    private String referer_ = "";
    private String protocol_ = "";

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

    public static final class b extends nq6.b<qb7, b> implements sb7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCacheFillBytes() {
            e();
            ((qb7) this.b).clearCacheFillBytes();
            return this;
        }

        public b clearCacheHit() {
            e();
            ((qb7) this.b).clearCacheHit();
            return this;
        }

        public b clearCacheLookup() {
            e();
            ((qb7) this.b).clearCacheLookup();
            return this;
        }

        public b clearCacheValidatedWithOriginServer() {
            e();
            ((qb7) this.b).clearCacheValidatedWithOriginServer();
            return this;
        }

        public b clearLatency() {
            e();
            ((qb7) this.b).clearLatency();
            return this;
        }

        public b clearProtocol() {
            e();
            ((qb7) this.b).clearProtocol();
            return this;
        }

        public b clearReferer() {
            e();
            ((qb7) this.b).clearReferer();
            return this;
        }

        public b clearRemoteIp() {
            e();
            ((qb7) this.b).clearRemoteIp();
            return this;
        }

        public b clearRequestMethod() {
            e();
            ((qb7) this.b).clearRequestMethod();
            return this;
        }

        public b clearRequestSize() {
            e();
            ((qb7) this.b).clearRequestSize();
            return this;
        }

        public b clearRequestUrl() {
            e();
            ((qb7) this.b).clearRequestUrl();
            return this;
        }

        public b clearResponseSize() {
            e();
            ((qb7) this.b).clearResponseSize();
            return this;
        }

        public b clearServerIp() {
            e();
            ((qb7) this.b).clearServerIp();
            return this;
        }

        public b clearStatus() {
            e();
            ((qb7) this.b).clearStatus();
            return this;
        }

        public b clearUserAgent() {
            e();
            ((qb7) this.b).clearUserAgent();
            return this;
        }

        @Override // defpackage.sb7
        public long getCacheFillBytes() {
            return ((qb7) this.b).getCacheFillBytes();
        }

        @Override // defpackage.sb7
        public boolean getCacheHit() {
            return ((qb7) this.b).getCacheHit();
        }

        @Override // defpackage.sb7
        public boolean getCacheLookup() {
            return ((qb7) this.b).getCacheLookup();
        }

        @Override // defpackage.sb7
        public boolean getCacheValidatedWithOriginServer() {
            return ((qb7) this.b).getCacheValidatedWithOriginServer();
        }

        @Override // defpackage.sb7
        public cl4 getLatency() {
            return ((qb7) this.b).getLatency();
        }

        @Override // defpackage.sb7
        public String getProtocol() {
            return ((qb7) this.b).getProtocol();
        }

        @Override // defpackage.sb7
        public ui1 getProtocolBytes() {
            return ((qb7) this.b).getProtocolBytes();
        }

        @Override // defpackage.sb7
        public String getReferer() {
            return ((qb7) this.b).getReferer();
        }

        @Override // defpackage.sb7
        public ui1 getRefererBytes() {
            return ((qb7) this.b).getRefererBytes();
        }

        @Override // defpackage.sb7
        public String getRemoteIp() {
            return ((qb7) this.b).getRemoteIp();
        }

        @Override // defpackage.sb7
        public ui1 getRemoteIpBytes() {
            return ((qb7) this.b).getRemoteIpBytes();
        }

        @Override // defpackage.sb7
        public String getRequestMethod() {
            return ((qb7) this.b).getRequestMethod();
        }

        @Override // defpackage.sb7
        public ui1 getRequestMethodBytes() {
            return ((qb7) this.b).getRequestMethodBytes();
        }

        @Override // defpackage.sb7
        public long getRequestSize() {
            return ((qb7) this.b).getRequestSize();
        }

        @Override // defpackage.sb7
        public String getRequestUrl() {
            return ((qb7) this.b).getRequestUrl();
        }

        @Override // defpackage.sb7
        public ui1 getRequestUrlBytes() {
            return ((qb7) this.b).getRequestUrlBytes();
        }

        @Override // defpackage.sb7
        public long getResponseSize() {
            return ((qb7) this.b).getResponseSize();
        }

        @Override // defpackage.sb7
        public String getServerIp() {
            return ((qb7) this.b).getServerIp();
        }

        @Override // defpackage.sb7
        public ui1 getServerIpBytes() {
            return ((qb7) this.b).getServerIpBytes();
        }

        @Override // defpackage.sb7
        public int getStatus() {
            return ((qb7) this.b).getStatus();
        }

        @Override // defpackage.sb7
        public String getUserAgent() {
            return ((qb7) this.b).getUserAgent();
        }

        @Override // defpackage.sb7
        public ui1 getUserAgentBytes() {
            return ((qb7) this.b).getUserAgentBytes();
        }

        @Override // defpackage.sb7
        public boolean hasLatency() {
            return ((qb7) this.b).hasLatency();
        }

        public b mergeLatency(cl4 cl4Var) {
            e();
            ((qb7) this.b).mergeLatency(cl4Var);
            return this;
        }

        public b setCacheFillBytes(long j) {
            e();
            ((qb7) this.b).setCacheFillBytes(j);
            return this;
        }

        public b setCacheHit(boolean z) {
            e();
            ((qb7) this.b).setCacheHit(z);
            return this;
        }

        public b setCacheLookup(boolean z) {
            e();
            ((qb7) this.b).setCacheLookup(z);
            return this;
        }

        public b setCacheValidatedWithOriginServer(boolean z) {
            e();
            ((qb7) this.b).setCacheValidatedWithOriginServer(z);
            return this;
        }

        public b setLatency(cl4 cl4Var) {
            e();
            ((qb7) this.b).setLatency(cl4Var);
            return this;
        }

        public b setProtocol(String str) {
            e();
            ((qb7) this.b).setProtocol(str);
            return this;
        }

        public b setProtocolBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setProtocolBytes(ui1Var);
            return this;
        }

        public b setReferer(String str) {
            e();
            ((qb7) this.b).setReferer(str);
            return this;
        }

        public b setRefererBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setRefererBytes(ui1Var);
            return this;
        }

        public b setRemoteIp(String str) {
            e();
            ((qb7) this.b).setRemoteIp(str);
            return this;
        }

        public b setRemoteIpBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setRemoteIpBytes(ui1Var);
            return this;
        }

        public b setRequestMethod(String str) {
            e();
            ((qb7) this.b).setRequestMethod(str);
            return this;
        }

        public b setRequestMethodBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setRequestMethodBytes(ui1Var);
            return this;
        }

        public b setRequestSize(long j) {
            e();
            ((qb7) this.b).setRequestSize(j);
            return this;
        }

        public b setRequestUrl(String str) {
            e();
            ((qb7) this.b).setRequestUrl(str);
            return this;
        }

        public b setRequestUrlBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setRequestUrlBytes(ui1Var);
            return this;
        }

        public b setResponseSize(long j) {
            e();
            ((qb7) this.b).setResponseSize(j);
            return this;
        }

        public b setServerIp(String str) {
            e();
            ((qb7) this.b).setServerIp(str);
            return this;
        }

        public b setServerIpBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setServerIpBytes(ui1Var);
            return this;
        }

        public b setStatus(int i) {
            e();
            ((qb7) this.b).setStatus(i);
            return this;
        }

        public b setUserAgent(String str) {
            e();
            ((qb7) this.b).setUserAgent(str);
            return this;
        }

        public b setUserAgentBytes(ui1 ui1Var) {
            e();
            ((qb7) this.b).setUserAgentBytes(ui1Var);
            return this;
        }

        private b() {
            super(qb7.DEFAULT_INSTANCE);
        }

        public b setLatency(cl4.b bVar) {
            e();
            ((qb7) this.b).setLatency(bVar.build());
            return this;
        }
    }

    static {
        qb7 qb7Var = new qb7();
        DEFAULT_INSTANCE = qb7Var;
        nq6.h0(qb7.class, qb7Var);
    }

    private qb7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCacheFillBytes() {
        this.cacheFillBytes_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCacheHit() {
        this.cacheHit_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCacheLookup() {
        this.cacheLookup_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCacheValidatedWithOriginServer() {
        this.cacheValidatedWithOriginServer_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLatency() {
        this.latency_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocol() {
        this.protocol_ = getDefaultInstance().getProtocol();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReferer() {
        this.referer_ = getDefaultInstance().getReferer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoteIp() {
        this.remoteIp_ = getDefaultInstance().getRemoteIp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestMethod() {
        this.requestMethod_ = getDefaultInstance().getRequestMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestSize() {
        this.requestSize_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestUrl() {
        this.requestUrl_ = getDefaultInstance().getRequestUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseSize() {
        this.responseSize_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServerIp() {
        this.serverIp_ = getDefaultInstance().getServerIp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserAgent() {
        this.userAgent_ = getDefaultInstance().getUserAgent();
    }

    public static qb7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLatency(cl4 cl4Var) {
        cl4Var.getClass();
        cl4 cl4Var2 = this.latency_;
        if (cl4Var2 == null || cl4Var2 == cl4.getDefaultInstance()) {
            this.latency_ = cl4Var;
        } else {
            this.latency_ = cl4.newBuilder(this.latency_).mergeFrom(cl4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static qb7 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (qb7) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static qb7 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (qb7) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<qb7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCacheFillBytes(long j) {
        this.cacheFillBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCacheHit(boolean z) {
        this.cacheHit_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCacheLookup(boolean z) {
        this.cacheLookup_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCacheValidatedWithOriginServer(boolean z) {
        this.cacheValidatedWithOriginServer_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatency(cl4 cl4Var) {
        cl4Var.getClass();
        this.latency_ = cl4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocol(String str) {
        str.getClass();
        this.protocol_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtocolBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.protocol_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferer(String str) {
        str.getClass();
        this.referer_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRefererBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.referer_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoteIp(String str) {
        str.getClass();
        this.remoteIp_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoteIpBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.remoteIp_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestMethod(String str) {
        str.getClass();
        this.requestMethod_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestMethodBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.requestMethod_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestSize(long j) {
        this.requestSize_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestUrl(String str) {
        str.getClass();
        this.requestUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestUrlBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.requestUrl_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseSize(long j) {
        this.responseSize_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServerIp(String str) {
        str.getClass();
        this.serverIp_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServerIpBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.serverIp_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserAgent(String str) {
        str.getClass();
        this.userAgent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserAgentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.userAgent_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.sb7
    public long getCacheFillBytes() {
        return this.cacheFillBytes_;
    }

    @Override // defpackage.sb7
    public boolean getCacheHit() {
        return this.cacheHit_;
    }

    @Override // defpackage.sb7
    public boolean getCacheLookup() {
        return this.cacheLookup_;
    }

    @Override // defpackage.sb7
    public boolean getCacheValidatedWithOriginServer() {
        return this.cacheValidatedWithOriginServer_;
    }

    @Override // defpackage.sb7
    public cl4 getLatency() {
        cl4 cl4Var = this.latency_;
        return cl4Var == null ? cl4.getDefaultInstance() : cl4Var;
    }

    @Override // defpackage.sb7
    public String getProtocol() {
        return this.protocol_;
    }

    @Override // defpackage.sb7
    public ui1 getProtocolBytes() {
        return ui1.copyFromUtf8(this.protocol_);
    }

    @Override // defpackage.sb7
    public String getReferer() {
        return this.referer_;
    }

    @Override // defpackage.sb7
    public ui1 getRefererBytes() {
        return ui1.copyFromUtf8(this.referer_);
    }

    @Override // defpackage.sb7
    public String getRemoteIp() {
        return this.remoteIp_;
    }

    @Override // defpackage.sb7
    public ui1 getRemoteIpBytes() {
        return ui1.copyFromUtf8(this.remoteIp_);
    }

    @Override // defpackage.sb7
    public String getRequestMethod() {
        return this.requestMethod_;
    }

    @Override // defpackage.sb7
    public ui1 getRequestMethodBytes() {
        return ui1.copyFromUtf8(this.requestMethod_);
    }

    @Override // defpackage.sb7
    public long getRequestSize() {
        return this.requestSize_;
    }

    @Override // defpackage.sb7
    public String getRequestUrl() {
        return this.requestUrl_;
    }

    @Override // defpackage.sb7
    public ui1 getRequestUrlBytes() {
        return ui1.copyFromUtf8(this.requestUrl_);
    }

    @Override // defpackage.sb7
    public long getResponseSize() {
        return this.responseSize_;
    }

    @Override // defpackage.sb7
    public String getServerIp() {
        return this.serverIp_;
    }

    @Override // defpackage.sb7
    public ui1 getServerIpBytes() {
        return ui1.copyFromUtf8(this.serverIp_);
    }

    @Override // defpackage.sb7
    public int getStatus() {
        return this.status_;
    }

    @Override // defpackage.sb7
    public String getUserAgent() {
        return this.userAgent_;
    }

    @Override // defpackage.sb7
    public ui1 getUserAgentBytes() {
        return ui1.copyFromUtf8(this.userAgent_);
    }

    @Override // defpackage.sb7
    public boolean hasLatency() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new qb7();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004\u0004\u0005\u0002\u0006Ȉ\u0007Ȉ\bȈ\t\u0007\n\u0007\u000b\u0007\f\u0002\rȈ\u000eဉ\u0000\u000fȈ", new Object[]{"bitField0_", "requestMethod_", "requestUrl_", "requestSize_", "status_", "responseSize_", "userAgent_", "remoteIp_", "referer_", "cacheHit_", "cacheValidatedWithOriginServer_", "cacheLookup_", "cacheFillBytes_", "serverIp_", "latency_", "protocol_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<qb7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (qb7.class) {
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

    public static b newBuilder(qb7 qb7Var) {
        return DEFAULT_INSTANCE.o(qb7Var);
    }

    public static qb7 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qb7) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qb7 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (qb7) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static qb7 parseFrom(ui1 ui1Var) throws j18 {
        return (qb7) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static qb7 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (qb7) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static qb7 parseFrom(byte[] bArr) throws j18 {
        return (qb7) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static qb7 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (qb7) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static qb7 parseFrom(InputStream inputStream) throws IOException {
        return (qb7) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static qb7 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qb7) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qb7 parseFrom(o42 o42Var) throws IOException {
        return (qb7) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static qb7 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (qb7) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
