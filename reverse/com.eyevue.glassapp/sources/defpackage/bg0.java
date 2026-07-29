package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bg0 extends nq6<bg0, b> implements cg0 {
    public static final int AUTHENTICATION_INFO_FIELD_NUMBER = 3;
    public static final int AUTHORIZATION_INFO_FIELD_NUMBER = 9;
    private static final bg0 DEFAULT_INSTANCE;
    public static final int METHOD_NAME_FIELD_NUMBER = 8;
    public static final int NUM_RESPONSE_ITEMS_FIELD_NUMBER = 12;
    private static volatile y0c<bg0> PARSER = null;
    public static final int REQUEST_FIELD_NUMBER = 16;
    public static final int REQUEST_METADATA_FIELD_NUMBER = 4;
    public static final int RESOURCE_NAME_FIELD_NUMBER = 11;
    public static final int RESPONSE_FIELD_NUMBER = 17;
    public static final int SERVICE_DATA_FIELD_NUMBER = 15;
    public static final int SERVICE_NAME_FIELD_NUMBER = 7;
    public static final int STATUS_FIELD_NUMBER = 2;
    private mg0 authenticationInfo_;
    private int bitField0_;
    private long numResponseItems_;
    private dmd requestMetadata_;
    private cnf request_;
    private cnf response_;
    private vz serviceData_;
    private ehf status_;
    private String serviceName_ = "";
    private String methodName_ = "";
    private String resourceName_ = "";
    private cx7.k<vg0> authorizationInfo_ = nq6.x();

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

    public static final class b extends nq6.b<bg0, b> implements cg0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllAuthorizationInfo(Iterable<? extends vg0> iterable) {
            e();
            ((bg0) this.b).addAllAuthorizationInfo(iterable);
            return this;
        }

        public b addAuthorizationInfo(vg0 vg0Var) {
            e();
            ((bg0) this.b).addAuthorizationInfo(vg0Var);
            return this;
        }

        public b clearAuthenticationInfo() {
            e();
            ((bg0) this.b).clearAuthenticationInfo();
            return this;
        }

        public b clearAuthorizationInfo() {
            e();
            ((bg0) this.b).clearAuthorizationInfo();
            return this;
        }

        public b clearMethodName() {
            e();
            ((bg0) this.b).clearMethodName();
            return this;
        }

        public b clearNumResponseItems() {
            e();
            ((bg0) this.b).clearNumResponseItems();
            return this;
        }

        public b clearRequest() {
            e();
            ((bg0) this.b).clearRequest();
            return this;
        }

        public b clearRequestMetadata() {
            e();
            ((bg0) this.b).clearRequestMetadata();
            return this;
        }

        public b clearResourceName() {
            e();
            ((bg0) this.b).clearResourceName();
            return this;
        }

        public b clearResponse() {
            e();
            ((bg0) this.b).clearResponse();
            return this;
        }

        public b clearServiceData() {
            e();
            ((bg0) this.b).clearServiceData();
            return this;
        }

        public b clearServiceName() {
            e();
            ((bg0) this.b).clearServiceName();
            return this;
        }

        public b clearStatus() {
            e();
            ((bg0) this.b).clearStatus();
            return this;
        }

        @Override // defpackage.cg0
        public mg0 getAuthenticationInfo() {
            return ((bg0) this.b).getAuthenticationInfo();
        }

        @Override // defpackage.cg0
        public vg0 getAuthorizationInfo(int i) {
            return ((bg0) this.b).getAuthorizationInfo(i);
        }

        @Override // defpackage.cg0
        public int getAuthorizationInfoCount() {
            return ((bg0) this.b).getAuthorizationInfoCount();
        }

        @Override // defpackage.cg0
        public List<vg0> getAuthorizationInfoList() {
            return Collections.unmodifiableList(((bg0) this.b).getAuthorizationInfoList());
        }

        @Override // defpackage.cg0
        public String getMethodName() {
            return ((bg0) this.b).getMethodName();
        }

        @Override // defpackage.cg0
        public ui1 getMethodNameBytes() {
            return ((bg0) this.b).getMethodNameBytes();
        }

        @Override // defpackage.cg0
        public long getNumResponseItems() {
            return ((bg0) this.b).getNumResponseItems();
        }

        @Override // defpackage.cg0
        public cnf getRequest() {
            return ((bg0) this.b).getRequest();
        }

        @Override // defpackage.cg0
        public dmd getRequestMetadata() {
            return ((bg0) this.b).getRequestMetadata();
        }

        @Override // defpackage.cg0
        public String getResourceName() {
            return ((bg0) this.b).getResourceName();
        }

        @Override // defpackage.cg0
        public ui1 getResourceNameBytes() {
            return ((bg0) this.b).getResourceNameBytes();
        }

        @Override // defpackage.cg0
        public cnf getResponse() {
            return ((bg0) this.b).getResponse();
        }

        @Override // defpackage.cg0
        public vz getServiceData() {
            return ((bg0) this.b).getServiceData();
        }

        @Override // defpackage.cg0
        public String getServiceName() {
            return ((bg0) this.b).getServiceName();
        }

        @Override // defpackage.cg0
        public ui1 getServiceNameBytes() {
            return ((bg0) this.b).getServiceNameBytes();
        }

        @Override // defpackage.cg0
        public ehf getStatus() {
            return ((bg0) this.b).getStatus();
        }

        @Override // defpackage.cg0
        public boolean hasAuthenticationInfo() {
            return ((bg0) this.b).hasAuthenticationInfo();
        }

        @Override // defpackage.cg0
        public boolean hasRequest() {
            return ((bg0) this.b).hasRequest();
        }

        @Override // defpackage.cg0
        public boolean hasRequestMetadata() {
            return ((bg0) this.b).hasRequestMetadata();
        }

        @Override // defpackage.cg0
        public boolean hasResponse() {
            return ((bg0) this.b).hasResponse();
        }

        @Override // defpackage.cg0
        public boolean hasServiceData() {
            return ((bg0) this.b).hasServiceData();
        }

        @Override // defpackage.cg0
        public boolean hasStatus() {
            return ((bg0) this.b).hasStatus();
        }

        public b mergeAuthenticationInfo(mg0 mg0Var) {
            e();
            ((bg0) this.b).mergeAuthenticationInfo(mg0Var);
            return this;
        }

        public b mergeRequest(cnf cnfVar) {
            e();
            ((bg0) this.b).mergeRequest(cnfVar);
            return this;
        }

        public b mergeRequestMetadata(dmd dmdVar) {
            e();
            ((bg0) this.b).mergeRequestMetadata(dmdVar);
            return this;
        }

        public b mergeResponse(cnf cnfVar) {
            e();
            ((bg0) this.b).mergeResponse(cnfVar);
            return this;
        }

        public b mergeServiceData(vz vzVar) {
            e();
            ((bg0) this.b).mergeServiceData(vzVar);
            return this;
        }

        public b mergeStatus(ehf ehfVar) {
            e();
            ((bg0) this.b).mergeStatus(ehfVar);
            return this;
        }

        public b removeAuthorizationInfo(int i) {
            e();
            ((bg0) this.b).removeAuthorizationInfo(i);
            return this;
        }

        public b setAuthenticationInfo(mg0 mg0Var) {
            e();
            ((bg0) this.b).setAuthenticationInfo(mg0Var);
            return this;
        }

        public b setAuthorizationInfo(int i, vg0 vg0Var) {
            e();
            ((bg0) this.b).setAuthorizationInfo(i, vg0Var);
            return this;
        }

        public b setMethodName(String str) {
            e();
            ((bg0) this.b).setMethodName(str);
            return this;
        }

        public b setMethodNameBytes(ui1 ui1Var) {
            e();
            ((bg0) this.b).setMethodNameBytes(ui1Var);
            return this;
        }

        public b setNumResponseItems(long j) {
            e();
            ((bg0) this.b).setNumResponseItems(j);
            return this;
        }

        public b setRequest(cnf cnfVar) {
            e();
            ((bg0) this.b).setRequest(cnfVar);
            return this;
        }

        public b setRequestMetadata(dmd dmdVar) {
            e();
            ((bg0) this.b).setRequestMetadata(dmdVar);
            return this;
        }

        public b setResourceName(String str) {
            e();
            ((bg0) this.b).setResourceName(str);
            return this;
        }

        public b setResourceNameBytes(ui1 ui1Var) {
            e();
            ((bg0) this.b).setResourceNameBytes(ui1Var);
            return this;
        }

        public b setResponse(cnf cnfVar) {
            e();
            ((bg0) this.b).setResponse(cnfVar);
            return this;
        }

        public b setServiceData(vz vzVar) {
            e();
            ((bg0) this.b).setServiceData(vzVar);
            return this;
        }

        public b setServiceName(String str) {
            e();
            ((bg0) this.b).setServiceName(str);
            return this;
        }

        public b setServiceNameBytes(ui1 ui1Var) {
            e();
            ((bg0) this.b).setServiceNameBytes(ui1Var);
            return this;
        }

        public b setStatus(ehf ehfVar) {
            e();
            ((bg0) this.b).setStatus(ehfVar);
            return this;
        }

        private b() {
            super(bg0.DEFAULT_INSTANCE);
        }

        public b addAuthorizationInfo(int i, vg0 vg0Var) {
            e();
            ((bg0) this.b).addAuthorizationInfo(i, vg0Var);
            return this;
        }

        public b setAuthenticationInfo(mg0.b bVar) {
            e();
            ((bg0) this.b).setAuthenticationInfo(bVar.build());
            return this;
        }

        public b setAuthorizationInfo(int i, vg0.b bVar) {
            e();
            ((bg0) this.b).setAuthorizationInfo(i, bVar.build());
            return this;
        }

        public b setRequest(cnf.b bVar) {
            e();
            ((bg0) this.b).setRequest(bVar.build());
            return this;
        }

        public b setRequestMetadata(dmd.b bVar) {
            e();
            ((bg0) this.b).setRequestMetadata(bVar.build());
            return this;
        }

        public b setResponse(cnf.b bVar) {
            e();
            ((bg0) this.b).setResponse(bVar.build());
            return this;
        }

        public b setServiceData(vz.b bVar) {
            e();
            ((bg0) this.b).setServiceData(bVar.build());
            return this;
        }

        public b setStatus(ehf.b bVar) {
            e();
            ((bg0) this.b).setStatus(bVar.build());
            return this;
        }

        public b addAuthorizationInfo(vg0.b bVar) {
            e();
            ((bg0) this.b).addAuthorizationInfo(bVar.build());
            return this;
        }

        public b addAuthorizationInfo(int i, vg0.b bVar) {
            e();
            ((bg0) this.b).addAuthorizationInfo(i, bVar.build());
            return this;
        }
    }

    static {
        bg0 bg0Var = new bg0();
        DEFAULT_INSTANCE = bg0Var;
        nq6.h0(bg0.class, bg0Var);
    }

    private bg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAuthorizationInfo(Iterable<? extends vg0> iterable) {
        ensureAuthorizationInfoIsMutable();
        e3.b(iterable, this.authorizationInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAuthorizationInfo(vg0 vg0Var) {
        vg0Var.getClass();
        ensureAuthorizationInfoIsMutable();
        this.authorizationInfo_.add(vg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthenticationInfo() {
        this.authenticationInfo_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthorizationInfo() {
        this.authorizationInfo_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethodName() {
        this.methodName_ = getDefaultInstance().getMethodName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumResponseItems() {
        this.numResponseItems_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequest() {
        this.request_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestMetadata() {
        this.requestMetadata_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceName() {
        this.resourceName_ = getDefaultInstance().getResourceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponse() {
        this.response_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceData() {
        this.serviceData_ = null;
        this.bitField0_ &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceName() {
        this.serviceName_ = getDefaultInstance().getServiceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    private void ensureAuthorizationInfoIsMutable() {
        cx7.k<vg0> kVar = this.authorizationInfo_;
        if (kVar.isModifiable()) {
            return;
        }
        this.authorizationInfo_ = nq6.P(kVar);
    }

    public static bg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAuthenticationInfo(mg0 mg0Var) {
        mg0Var.getClass();
        mg0 mg0Var2 = this.authenticationInfo_;
        if (mg0Var2 == null || mg0Var2 == mg0.getDefaultInstance()) {
            this.authenticationInfo_ = mg0Var;
        } else {
            this.authenticationInfo_ = mg0.newBuilder(this.authenticationInfo_).mergeFrom(mg0Var).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRequest(cnf cnfVar) {
        cnfVar.getClass();
        cnf cnfVar2 = this.request_;
        if (cnfVar2 == null || cnfVar2 == cnf.getDefaultInstance()) {
            this.request_ = cnfVar;
        } else {
            this.request_ = cnf.newBuilder(this.request_).mergeFrom(cnfVar).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRequestMetadata(dmd dmdVar) {
        dmdVar.getClass();
        dmd dmdVar2 = this.requestMetadata_;
        if (dmdVar2 == null || dmdVar2 == dmd.getDefaultInstance()) {
            this.requestMetadata_ = dmdVar;
        } else {
            this.requestMetadata_ = dmd.newBuilder(this.requestMetadata_).mergeFrom(dmdVar).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResponse(cnf cnfVar) {
        cnfVar.getClass();
        cnf cnfVar2 = this.response_;
        if (cnfVar2 == null || cnfVar2 == cnf.getDefaultInstance()) {
            this.response_ = cnfVar;
        } else {
            this.response_ = cnf.newBuilder(this.response_).mergeFrom(cnfVar).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeServiceData(vz vzVar) {
        vzVar.getClass();
        vz vzVar2 = this.serviceData_;
        if (vzVar2 == null || vzVar2 == vz.getDefaultInstance()) {
            this.serviceData_ = vzVar;
        } else {
            this.serviceData_ = vz.newBuilder(this.serviceData_).mergeFrom(vzVar).buildPartial();
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStatus(ehf ehfVar) {
        ehfVar.getClass();
        ehf ehfVar2 = this.status_;
        if (ehfVar2 == null || ehfVar2 == ehf.getDefaultInstance()) {
            this.status_ = ehfVar;
        } else {
            this.status_ = ehf.newBuilder(this.status_).mergeFrom(ehfVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAuthorizationInfo(int i) {
        ensureAuthorizationInfoIsMutable();
        this.authorizationInfo_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthenticationInfo(mg0 mg0Var) {
        mg0Var.getClass();
        this.authenticationInfo_ = mg0Var;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthorizationInfo(int i, vg0 vg0Var) {
        vg0Var.getClass();
        ensureAuthorizationInfoIsMutable();
        this.authorizationInfo_.set(i, vg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethodName(String str) {
        str.getClass();
        this.methodName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethodNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.methodName_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumResponseItems(long j) {
        this.numResponseItems_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequest(cnf cnfVar) {
        cnfVar.getClass();
        this.request_ = cnfVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestMetadata(dmd dmdVar) {
        dmdVar.getClass();
        this.requestMetadata_ = dmdVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceName(String str) {
        str.getClass();
        this.resourceName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.resourceName_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponse(cnf cnfVar) {
        cnfVar.getClass();
        this.response_ = cnfVar;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceData(vz vzVar) {
        vzVar.getClass();
        this.serviceData_ = vzVar;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceName(String str) {
        str.getClass();
        this.serviceName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.serviceName_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(ehf ehfVar) {
        ehfVar.getClass();
        this.status_ = ehfVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.cg0
    public mg0 getAuthenticationInfo() {
        mg0 mg0Var = this.authenticationInfo_;
        return mg0Var == null ? mg0.getDefaultInstance() : mg0Var;
    }

    @Override // defpackage.cg0
    public vg0 getAuthorizationInfo(int i) {
        return this.authorizationInfo_.get(i);
    }

    @Override // defpackage.cg0
    public int getAuthorizationInfoCount() {
        return this.authorizationInfo_.size();
    }

    @Override // defpackage.cg0
    public List<vg0> getAuthorizationInfoList() {
        return this.authorizationInfo_;
    }

    public wg0 getAuthorizationInfoOrBuilder(int i) {
        return this.authorizationInfo_.get(i);
    }

    public List<? extends wg0> getAuthorizationInfoOrBuilderList() {
        return this.authorizationInfo_;
    }

    @Override // defpackage.cg0
    public String getMethodName() {
        return this.methodName_;
    }

    @Override // defpackage.cg0
    public ui1 getMethodNameBytes() {
        return ui1.copyFromUtf8(this.methodName_);
    }

    @Override // defpackage.cg0
    public long getNumResponseItems() {
        return this.numResponseItems_;
    }

    @Override // defpackage.cg0
    public cnf getRequest() {
        cnf cnfVar = this.request_;
        return cnfVar == null ? cnf.getDefaultInstance() : cnfVar;
    }

    @Override // defpackage.cg0
    public dmd getRequestMetadata() {
        dmd dmdVar = this.requestMetadata_;
        return dmdVar == null ? dmd.getDefaultInstance() : dmdVar;
    }

    @Override // defpackage.cg0
    public String getResourceName() {
        return this.resourceName_;
    }

    @Override // defpackage.cg0
    public ui1 getResourceNameBytes() {
        return ui1.copyFromUtf8(this.resourceName_);
    }

    @Override // defpackage.cg0
    public cnf getResponse() {
        cnf cnfVar = this.response_;
        return cnfVar == null ? cnf.getDefaultInstance() : cnfVar;
    }

    @Override // defpackage.cg0
    public vz getServiceData() {
        vz vzVar = this.serviceData_;
        return vzVar == null ? vz.getDefaultInstance() : vzVar;
    }

    @Override // defpackage.cg0
    public String getServiceName() {
        return this.serviceName_;
    }

    @Override // defpackage.cg0
    public ui1 getServiceNameBytes() {
        return ui1.copyFromUtf8(this.serviceName_);
    }

    @Override // defpackage.cg0
    public ehf getStatus() {
        ehf ehfVar = this.status_;
        return ehfVar == null ? ehf.getDefaultInstance() : ehfVar;
    }

    @Override // defpackage.cg0
    public boolean hasAuthenticationInfo() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.cg0
    public boolean hasRequest() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.cg0
    public boolean hasRequestMetadata() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.cg0
    public boolean hasResponse() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // defpackage.cg0
    public boolean hasServiceData() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // defpackage.cg0
    public boolean hasStatus() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0002\u0011\u000b\u0000\u0001\u0000\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0007Ȉ\bȈ\t\u001b\u000bȈ\f\u0002\u000fဉ\u0005\u0010ဉ\u0003\u0011ဉ\u0004", new Object[]{"bitField0_", "status_", "authenticationInfo_", "requestMetadata_", "serviceName_", "methodName_", "authorizationInfo_", vg0.class, "resourceName_", "numResponseItems_", "serviceData_", "request_", "response_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bg0.class) {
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

    public static b newBuilder(bg0 bg0Var) {
        return DEFAULT_INSTANCE.o(bg0Var);
    }

    public static bg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bg0 parseFrom(ui1 ui1Var) throws j18 {
        return (bg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAuthorizationInfo(int i, vg0 vg0Var) {
        vg0Var.getClass();
        ensureAuthorizationInfoIsMutable();
        this.authorizationInfo_.add(i, vg0Var);
    }

    public static bg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bg0 parseFrom(byte[] bArr) throws j18 {
        return (bg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bg0 parseFrom(InputStream inputStream) throws IOException {
        return (bg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bg0 parseFrom(o42 o42Var) throws IOException {
        return (bg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
