package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class tb0 extends nq6<tb0, f> implements ub0 {
    public static final int API_FIELD_NUMBER = 6;
    private static final tb0 DEFAULT_INSTANCE;
    public static final int DESTINATION_FIELD_NUMBER = 2;
    public static final int ORIGIN_FIELD_NUMBER = 7;
    private static volatile y0c<tb0> PARSER = null;
    public static final int REQUEST_FIELD_NUMBER = 3;
    public static final int RESOURCE_FIELD_NUMBER = 5;
    public static final int RESPONSE_FIELD_NUMBER = 4;
    public static final int SOURCE_FIELD_NUMBER = 1;
    private b api_;
    private int bitField0_;
    private g destination_;
    private g origin_;
    private i request_;
    private k resource_;
    private m response_;
    private g source_;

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

    public static final class b extends nq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int OPERATION_FIELD_NUMBER = 2;
        private static volatile y0c<b> PARSER = null;
        public static final int PROTOCOL_FIELD_NUMBER = 3;
        public static final int SERVICE_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 4;
        private String service_ = "";
        private String operation_ = "";
        private String protocol_ = "";
        private String version_ = "";

        public static final class a extends nq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearOperation() {
                e();
                ((b) this.b).clearOperation();
                return this;
            }

            public a clearProtocol() {
                e();
                ((b) this.b).clearProtocol();
                return this;
            }

            public a clearService() {
                e();
                ((b) this.b).clearService();
                return this;
            }

            public a clearVersion() {
                e();
                ((b) this.b).clearVersion();
                return this;
            }

            @Override // tb0.c
            public String getOperation() {
                return ((b) this.b).getOperation();
            }

            @Override // tb0.c
            public ui1 getOperationBytes() {
                return ((b) this.b).getOperationBytes();
            }

            @Override // tb0.c
            public String getProtocol() {
                return ((b) this.b).getProtocol();
            }

            @Override // tb0.c
            public ui1 getProtocolBytes() {
                return ((b) this.b).getProtocolBytes();
            }

            @Override // tb0.c
            public String getService() {
                return ((b) this.b).getService();
            }

            @Override // tb0.c
            public ui1 getServiceBytes() {
                return ((b) this.b).getServiceBytes();
            }

            @Override // tb0.c
            public String getVersion() {
                return ((b) this.b).getVersion();
            }

            @Override // tb0.c
            public ui1 getVersionBytes() {
                return ((b) this.b).getVersionBytes();
            }

            public a setOperation(String str) {
                e();
                ((b) this.b).setOperation(str);
                return this;
            }

            public a setOperationBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setOperationBytes(ui1Var);
                return this;
            }

            public a setProtocol(String str) {
                e();
                ((b) this.b).setProtocol(str);
                return this;
            }

            public a setProtocolBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setProtocolBytes(ui1Var);
                return this;
            }

            public a setService(String str) {
                e();
                ((b) this.b).setService(str);
                return this;
            }

            public a setServiceBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setServiceBytes(ui1Var);
                return this;
            }

            public a setVersion(String str) {
                e();
                ((b) this.b).setVersion(str);
                return this;
            }

            public a setVersionBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setVersionBytes(ui1Var);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            nq6.h0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperation() {
            this.operation_ = getDefaultInstance().getOperation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtocol() {
            this.protocol_ = getDefaultInstance().getProtocol();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearService() {
            this.service_ = getDefaultInstance().getService();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = getDefaultInstance().getVersion();
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<b> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperation(String str) {
            str.getClass();
            this.operation_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperationBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.operation_ = ui1Var.toStringUtf8();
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
        public void setService(String str) {
            str.getClass();
            this.service_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setServiceBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.service_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(String str) {
            str.getClass();
            this.version_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersionBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.version_ = ui1Var.toStringUtf8();
        }

        @Override // tb0.c
        public String getOperation() {
            return this.operation_;
        }

        @Override // tb0.c
        public ui1 getOperationBytes() {
            return ui1.copyFromUtf8(this.operation_);
        }

        @Override // tb0.c
        public String getProtocol() {
            return this.protocol_;
        }

        @Override // tb0.c
        public ui1 getProtocolBytes() {
            return ui1.copyFromUtf8(this.protocol_);
        }

        @Override // tb0.c
        public String getService() {
            return this.service_;
        }

        @Override // tb0.c
        public ui1 getServiceBytes() {
            return ui1.copyFromUtf8(this.service_);
        }

        @Override // tb0.c
        public String getVersion() {
            return this.version_;
        }

        @Override // tb0.c
        public ui1 getVersionBytes() {
            return ui1.copyFromUtf8(this.version_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"service_", "operation_", "protocol_", "version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<b> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (b.class) {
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

        public static a newBuilder(b bVar) {
            return DEFAULT_INSTANCE.o(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static b parseFrom(ui1 ui1Var) throws j18 {
            return (b) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static b parseFrom(byte[] bArr) throws j18 {
            return (b) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(o42 o42Var) throws IOException {
            return (b) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface c extends nca {
        String getOperation();

        ui1 getOperationBytes();

        String getProtocol();

        ui1 getProtocolBytes();

        String getService();

        ui1 getServiceBytes();

        String getVersion();

        ui1 getVersionBytes();
    }

    public static final class d extends nq6<d, a> implements e {
        public static final int ACCESS_LEVELS_FIELD_NUMBER = 5;
        public static final int AUDIENCES_FIELD_NUMBER = 2;
        public static final int CLAIMS_FIELD_NUMBER = 4;
        private static final d DEFAULT_INSTANCE;
        private static volatile y0c<d> PARSER = null;
        public static final int PRESENTER_FIELD_NUMBER = 3;
        public static final int PRINCIPAL_FIELD_NUMBER = 1;
        private int bitField0_;
        private cnf claims_;
        private String principal_ = "";
        private cx7.k<String> audiences_ = nq6.x();
        private String presenter_ = "";
        private cx7.k<String> accessLevels_ = nq6.x();

        public static final class a extends nq6.b<d, a> implements e {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAccessLevels(String str) {
                e();
                ((d) this.b).addAccessLevels(str);
                return this;
            }

            public a addAccessLevelsBytes(ui1 ui1Var) {
                e();
                ((d) this.b).addAccessLevelsBytes(ui1Var);
                return this;
            }

            public a addAllAccessLevels(Iterable<String> iterable) {
                e();
                ((d) this.b).addAllAccessLevels(iterable);
                return this;
            }

            public a addAllAudiences(Iterable<String> iterable) {
                e();
                ((d) this.b).addAllAudiences(iterable);
                return this;
            }

            public a addAudiences(String str) {
                e();
                ((d) this.b).addAudiences(str);
                return this;
            }

            public a addAudiencesBytes(ui1 ui1Var) {
                e();
                ((d) this.b).addAudiencesBytes(ui1Var);
                return this;
            }

            public a clearAccessLevels() {
                e();
                ((d) this.b).clearAccessLevels();
                return this;
            }

            public a clearAudiences() {
                e();
                ((d) this.b).clearAudiences();
                return this;
            }

            public a clearClaims() {
                e();
                ((d) this.b).clearClaims();
                return this;
            }

            public a clearPresenter() {
                e();
                ((d) this.b).clearPresenter();
                return this;
            }

            public a clearPrincipal() {
                e();
                ((d) this.b).clearPrincipal();
                return this;
            }

            @Override // tb0.e
            public String getAccessLevels(int i) {
                return ((d) this.b).getAccessLevels(i);
            }

            @Override // tb0.e
            public ui1 getAccessLevelsBytes(int i) {
                return ((d) this.b).getAccessLevelsBytes(i);
            }

            @Override // tb0.e
            public int getAccessLevelsCount() {
                return ((d) this.b).getAccessLevelsCount();
            }

            @Override // tb0.e
            public List<String> getAccessLevelsList() {
                return Collections.unmodifiableList(((d) this.b).getAccessLevelsList());
            }

            @Override // tb0.e
            public String getAudiences(int i) {
                return ((d) this.b).getAudiences(i);
            }

            @Override // tb0.e
            public ui1 getAudiencesBytes(int i) {
                return ((d) this.b).getAudiencesBytes(i);
            }

            @Override // tb0.e
            public int getAudiencesCount() {
                return ((d) this.b).getAudiencesCount();
            }

            @Override // tb0.e
            public List<String> getAudiencesList() {
                return Collections.unmodifiableList(((d) this.b).getAudiencesList());
            }

            @Override // tb0.e
            public cnf getClaims() {
                return ((d) this.b).getClaims();
            }

            @Override // tb0.e
            public String getPresenter() {
                return ((d) this.b).getPresenter();
            }

            @Override // tb0.e
            public ui1 getPresenterBytes() {
                return ((d) this.b).getPresenterBytes();
            }

            @Override // tb0.e
            public String getPrincipal() {
                return ((d) this.b).getPrincipal();
            }

            @Override // tb0.e
            public ui1 getPrincipalBytes() {
                return ((d) this.b).getPrincipalBytes();
            }

            @Override // tb0.e
            public boolean hasClaims() {
                return ((d) this.b).hasClaims();
            }

            public a mergeClaims(cnf cnfVar) {
                e();
                ((d) this.b).mergeClaims(cnfVar);
                return this;
            }

            public a setAccessLevels(int i, String str) {
                e();
                ((d) this.b).setAccessLevels(i, str);
                return this;
            }

            public a setAudiences(int i, String str) {
                e();
                ((d) this.b).setAudiences(i, str);
                return this;
            }

            public a setClaims(cnf cnfVar) {
                e();
                ((d) this.b).setClaims(cnfVar);
                return this;
            }

            public a setPresenter(String str) {
                e();
                ((d) this.b).setPresenter(str);
                return this;
            }

            public a setPresenterBytes(ui1 ui1Var) {
                e();
                ((d) this.b).setPresenterBytes(ui1Var);
                return this;
            }

            public a setPrincipal(String str) {
                e();
                ((d) this.b).setPrincipal(str);
                return this;
            }

            public a setPrincipalBytes(ui1 ui1Var) {
                e();
                ((d) this.b).setPrincipalBytes(ui1Var);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }

            public a setClaims(cnf.b bVar) {
                e();
                ((d) this.b).setClaims(bVar.build());
                return this;
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            nq6.h0(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAccessLevels(String str) {
            str.getClass();
            ensureAccessLevelsIsMutable();
            this.accessLevels_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAccessLevelsBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            ensureAccessLevelsIsMutable();
            this.accessLevels_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAccessLevels(Iterable<String> iterable) {
            ensureAccessLevelsIsMutable();
            e3.b(iterable, this.accessLevels_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAudiences(Iterable<String> iterable) {
            ensureAudiencesIsMutable();
            e3.b(iterable, this.audiences_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAudiences(String str) {
            str.getClass();
            ensureAudiencesIsMutable();
            this.audiences_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAudiencesBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            ensureAudiencesIsMutable();
            this.audiences_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccessLevels() {
            this.accessLevels_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAudiences() {
            this.audiences_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClaims() {
            this.claims_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresenter() {
            this.presenter_ = getDefaultInstance().getPresenter();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrincipal() {
            this.principal_ = getDefaultInstance().getPrincipal();
        }

        private void ensureAccessLevelsIsMutable() {
            cx7.k<String> kVar = this.accessLevels_;
            if (kVar.isModifiable()) {
                return;
            }
            this.accessLevels_ = nq6.P(kVar);
        }

        private void ensureAudiencesIsMutable() {
            cx7.k<String> kVar = this.audiences_;
            if (kVar.isModifiable()) {
                return;
            }
            this.audiences_ = nq6.P(kVar);
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeClaims(cnf cnfVar) {
            cnfVar.getClass();
            cnf cnfVar2 = this.claims_;
            if (cnfVar2 == null || cnfVar2 == cnf.getDefaultInstance()) {
                this.claims_ = cnfVar;
            } else {
                this.claims_ = cnf.newBuilder(this.claims_).mergeFrom(cnfVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<d> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccessLevels(int i, String str) {
            str.getClass();
            ensureAccessLevelsIsMutable();
            this.accessLevels_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAudiences(int i, String str) {
            str.getClass();
            ensureAudiencesIsMutable();
            this.audiences_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClaims(cnf cnfVar) {
            cnfVar.getClass();
            this.claims_ = cnfVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresenter(String str) {
            str.getClass();
            this.presenter_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresenterBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.presenter_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrincipal(String str) {
            str.getClass();
            this.principal_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrincipalBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.principal_ = ui1Var.toStringUtf8();
        }

        @Override // tb0.e
        public String getAccessLevels(int i) {
            return this.accessLevels_.get(i);
        }

        @Override // tb0.e
        public ui1 getAccessLevelsBytes(int i) {
            return ui1.copyFromUtf8(this.accessLevels_.get(i));
        }

        @Override // tb0.e
        public int getAccessLevelsCount() {
            return this.accessLevels_.size();
        }

        @Override // tb0.e
        public List<String> getAccessLevelsList() {
            return this.accessLevels_;
        }

        @Override // tb0.e
        public String getAudiences(int i) {
            return this.audiences_.get(i);
        }

        @Override // tb0.e
        public ui1 getAudiencesBytes(int i) {
            return ui1.copyFromUtf8(this.audiences_.get(i));
        }

        @Override // tb0.e
        public int getAudiencesCount() {
            return this.audiences_.size();
        }

        @Override // tb0.e
        public List<String> getAudiencesList() {
            return this.audiences_;
        }

        @Override // tb0.e
        public cnf getClaims() {
            cnf cnfVar = this.claims_;
            return cnfVar == null ? cnf.getDefaultInstance() : cnfVar;
        }

        @Override // tb0.e
        public String getPresenter() {
            return this.presenter_;
        }

        @Override // tb0.e
        public ui1 getPresenterBytes() {
            return ui1.copyFromUtf8(this.presenter_);
        }

        @Override // tb0.e
        public String getPrincipal() {
            return this.principal_;
        }

        @Override // tb0.e
        public ui1 getPrincipalBytes() {
            return ui1.copyFromUtf8(this.principal_);
        }

        @Override // tb0.e
        public boolean hasClaims() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002Ț\u0003Ȉ\u0004ဉ\u0000\u0005Ț", new Object[]{"bitField0_", "principal_", "audiences_", "presenter_", "claims_", "accessLevels_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<d> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (d.class) {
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

        public static a newBuilder(d dVar) {
            return DEFAULT_INSTANCE.o(dVar);
        }

        public static d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static d parseFrom(ui1 ui1Var) throws j18 {
            return (d) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static d parseFrom(byte[] bArr) throws j18 {
            return (d) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static d parseFrom(InputStream inputStream) throws IOException {
            return (d) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(o42 o42Var) throws IOException {
            return (d) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface e extends nca {
        String getAccessLevels(int i);

        ui1 getAccessLevelsBytes(int i);

        int getAccessLevelsCount();

        List<String> getAccessLevelsList();

        String getAudiences(int i);

        ui1 getAudiencesBytes(int i);

        int getAudiencesCount();

        List<String> getAudiencesList();

        cnf getClaims();

        String getPresenter();

        ui1 getPresenterBytes();

        String getPrincipal();

        ui1 getPrincipalBytes();

        boolean hasClaims();
    }

    public static final class f extends nq6.b<tb0, f> implements ub0 {
        public /* synthetic */ f(a aVar) {
            this();
        }

        public f clearApi() {
            e();
            ((tb0) this.b).clearApi();
            return this;
        }

        public f clearDestination() {
            e();
            ((tb0) this.b).clearDestination();
            return this;
        }

        public f clearOrigin() {
            e();
            ((tb0) this.b).clearOrigin();
            return this;
        }

        public f clearRequest() {
            e();
            ((tb0) this.b).clearRequest();
            return this;
        }

        public f clearResource() {
            e();
            ((tb0) this.b).clearResource();
            return this;
        }

        public f clearResponse() {
            e();
            ((tb0) this.b).clearResponse();
            return this;
        }

        public f clearSource() {
            e();
            ((tb0) this.b).clearSource();
            return this;
        }

        @Override // defpackage.ub0
        public b getApi() {
            return ((tb0) this.b).getApi();
        }

        @Override // defpackage.ub0
        public g getDestination() {
            return ((tb0) this.b).getDestination();
        }

        @Override // defpackage.ub0
        public g getOrigin() {
            return ((tb0) this.b).getOrigin();
        }

        @Override // defpackage.ub0
        public i getRequest() {
            return ((tb0) this.b).getRequest();
        }

        @Override // defpackage.ub0
        public k getResource() {
            return ((tb0) this.b).getResource();
        }

        @Override // defpackage.ub0
        public m getResponse() {
            return ((tb0) this.b).getResponse();
        }

        @Override // defpackage.ub0
        public g getSource() {
            return ((tb0) this.b).getSource();
        }

        @Override // defpackage.ub0
        public boolean hasApi() {
            return ((tb0) this.b).hasApi();
        }

        @Override // defpackage.ub0
        public boolean hasDestination() {
            return ((tb0) this.b).hasDestination();
        }

        @Override // defpackage.ub0
        public boolean hasOrigin() {
            return ((tb0) this.b).hasOrigin();
        }

        @Override // defpackage.ub0
        public boolean hasRequest() {
            return ((tb0) this.b).hasRequest();
        }

        @Override // defpackage.ub0
        public boolean hasResource() {
            return ((tb0) this.b).hasResource();
        }

        @Override // defpackage.ub0
        public boolean hasResponse() {
            return ((tb0) this.b).hasResponse();
        }

        @Override // defpackage.ub0
        public boolean hasSource() {
            return ((tb0) this.b).hasSource();
        }

        public f mergeApi(b bVar) {
            e();
            ((tb0) this.b).mergeApi(bVar);
            return this;
        }

        public f mergeDestination(g gVar) {
            e();
            ((tb0) this.b).mergeDestination(gVar);
            return this;
        }

        public f mergeOrigin(g gVar) {
            e();
            ((tb0) this.b).mergeOrigin(gVar);
            return this;
        }

        public f mergeRequest(i iVar) {
            e();
            ((tb0) this.b).mergeRequest(iVar);
            return this;
        }

        public f mergeResource(k kVar) {
            e();
            ((tb0) this.b).mergeResource(kVar);
            return this;
        }

        public f mergeResponse(m mVar) {
            e();
            ((tb0) this.b).mergeResponse(mVar);
            return this;
        }

        public f mergeSource(g gVar) {
            e();
            ((tb0) this.b).mergeSource(gVar);
            return this;
        }

        public f setApi(b bVar) {
            e();
            ((tb0) this.b).setApi(bVar);
            return this;
        }

        public f setDestination(g gVar) {
            e();
            ((tb0) this.b).setDestination(gVar);
            return this;
        }

        public f setOrigin(g gVar) {
            e();
            ((tb0) this.b).setOrigin(gVar);
            return this;
        }

        public f setRequest(i iVar) {
            e();
            ((tb0) this.b).setRequest(iVar);
            return this;
        }

        public f setResource(k kVar) {
            e();
            ((tb0) this.b).setResource(kVar);
            return this;
        }

        public f setResponse(m mVar) {
            e();
            ((tb0) this.b).setResponse(mVar);
            return this;
        }

        public f setSource(g gVar) {
            e();
            ((tb0) this.b).setSource(gVar);
            return this;
        }

        private f() {
            super(tb0.DEFAULT_INSTANCE);
        }

        public f setApi(b.a aVar) {
            e();
            ((tb0) this.b).setApi(aVar.build());
            return this;
        }

        public f setDestination(g.a aVar) {
            e();
            ((tb0) this.b).setDestination(aVar.build());
            return this;
        }

        public f setOrigin(g.a aVar) {
            e();
            ((tb0) this.b).setOrigin(aVar.build());
            return this;
        }

        public f setRequest(i.a aVar) {
            e();
            ((tb0) this.b).setRequest(aVar.build());
            return this;
        }

        public f setResource(k.a aVar) {
            e();
            ((tb0) this.b).setResource(aVar.build());
            return this;
        }

        public f setResponse(m.a aVar) {
            e();
            ((tb0) this.b).setResponse(aVar.build());
            return this;
        }

        public f setSource(g.a aVar) {
            e();
            ((tb0) this.b).setSource(aVar.build());
            return this;
        }
    }

    public static final class g extends nq6<g, a> implements h {
        private static final g DEFAULT_INSTANCE;
        public static final int IP_FIELD_NUMBER = 1;
        public static final int LABELS_FIELD_NUMBER = 6;
        private static volatile y0c<g> PARSER = null;
        public static final int PORT_FIELD_NUMBER = 2;
        public static final int PRINCIPAL_FIELD_NUMBER = 7;
        public static final int REGION_CODE_FIELD_NUMBER = 8;
        private long port_;
        private lf9<String, String> labels_ = lf9.emptyMapField();
        private String ip_ = "";
        private String principal_ = "";
        private String regionCode_ = "";

        public static final class a extends nq6.b<g, a> implements h {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearIp() {
                e();
                ((g) this.b).clearIp();
                return this;
            }

            public a clearLabels() {
                e();
                ((g) this.b).getMutableLabelsMap().clear();
                return this;
            }

            public a clearPort() {
                e();
                ((g) this.b).clearPort();
                return this;
            }

            public a clearPrincipal() {
                e();
                ((g) this.b).clearPrincipal();
                return this;
            }

            public a clearRegionCode() {
                e();
                ((g) this.b).clearRegionCode();
                return this;
            }

            @Override // tb0.h
            public boolean containsLabels(String str) {
                str.getClass();
                return ((g) this.b).getLabelsMap().containsKey(str);
            }

            @Override // tb0.h
            public String getIp() {
                return ((g) this.b).getIp();
            }

            @Override // tb0.h
            public ui1 getIpBytes() {
                return ((g) this.b).getIpBytes();
            }

            @Override // tb0.h
            @Deprecated
            public Map<String, String> getLabels() {
                return getLabelsMap();
            }

            @Override // tb0.h
            public int getLabelsCount() {
                return ((g) this.b).getLabelsMap().size();
            }

            @Override // tb0.h
            public Map<String, String> getLabelsMap() {
                return Collections.unmodifiableMap(((g) this.b).getLabelsMap());
            }

            @Override // tb0.h
            public String getLabelsOrDefault(String str, String str2) {
                str.getClass();
                Map<String, String> labelsMap = ((g) this.b).getLabelsMap();
                return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
            }

            @Override // tb0.h
            public String getLabelsOrThrow(String str) {
                str.getClass();
                Map<String, String> labelsMap = ((g) this.b).getLabelsMap();
                if (labelsMap.containsKey(str)) {
                    return labelsMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // tb0.h
            public long getPort() {
                return ((g) this.b).getPort();
            }

            @Override // tb0.h
            public String getPrincipal() {
                return ((g) this.b).getPrincipal();
            }

            @Override // tb0.h
            public ui1 getPrincipalBytes() {
                return ((g) this.b).getPrincipalBytes();
            }

            @Override // tb0.h
            public String getRegionCode() {
                return ((g) this.b).getRegionCode();
            }

            @Override // tb0.h
            public ui1 getRegionCodeBytes() {
                return ((g) this.b).getRegionCodeBytes();
            }

            public a putAllLabels(Map<String, String> map) {
                e();
                ((g) this.b).getMutableLabelsMap().putAll(map);
                return this;
            }

            public a putLabels(String str, String str2) {
                str.getClass();
                str2.getClass();
                e();
                ((g) this.b).getMutableLabelsMap().put(str, str2);
                return this;
            }

            public a removeLabels(String str) {
                str.getClass();
                e();
                ((g) this.b).getMutableLabelsMap().remove(str);
                return this;
            }

            public a setIp(String str) {
                e();
                ((g) this.b).setIp(str);
                return this;
            }

            public a setIpBytes(ui1 ui1Var) {
                e();
                ((g) this.b).setIpBytes(ui1Var);
                return this;
            }

            public a setPort(long j) {
                e();
                ((g) this.b).setPort(j);
                return this;
            }

            public a setPrincipal(String str) {
                e();
                ((g) this.b).setPrincipal(str);
                return this;
            }

            public a setPrincipalBytes(ui1 ui1Var) {
                e();
                ((g) this.b).setPrincipalBytes(ui1Var);
                return this;
            }

            public a setRegionCode(String str) {
                e();
                ((g) this.b).setRegionCode(str);
                return this;
            }

            public a setRegionCodeBytes(ui1 ui1Var) {
                e();
                ((g) this.b).setRegionCodeBytes(ui1Var);
                return this;
            }

            private a() {
                super(g.DEFAULT_INSTANCE);
            }
        }

        public static final class b {
            public static final hf9<String, String> a;

            static {
                kwh.b bVar = kwh.b.L;
                a = hf9.newDefaultInstance(bVar, "", bVar, "");
            }

            private b() {
            }
        }

        static {
            g gVar = new g();
            DEFAULT_INSTANCE = gVar;
            nq6.h0(g.class, gVar);
        }

        private g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIp() {
            this.ip_ = getDefaultInstance().getIp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPort() {
            this.port_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrincipal() {
            this.principal_ = getDefaultInstance().getPrincipal();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRegionCode() {
            this.regionCode_ = getDefaultInstance().getRegionCode();
        }

        public static g getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> getMutableLabelsMap() {
            return internalGetMutableLabels();
        }

        private lf9<String, String> internalGetLabels() {
            return this.labels_;
        }

        private lf9<String, String> internalGetMutableLabels() {
            if (!this.labels_.isMutable()) {
                this.labels_ = this.labels_.mutableCopy();
            }
            return this.labels_;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static g parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (g) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static g parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (g) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<g> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIp(String str) {
            str.getClass();
            this.ip_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIpBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.ip_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPort(long j) {
            this.port_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrincipal(String str) {
            str.getClass();
            this.principal_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrincipalBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.principal_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegionCode(String str) {
            str.getClass();
            this.regionCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegionCodeBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.regionCode_ = ui1Var.toStringUtf8();
        }

        @Override // tb0.h
        public boolean containsLabels(String str) {
            str.getClass();
            return internalGetLabels().containsKey(str);
        }

        @Override // tb0.h
        public String getIp() {
            return this.ip_;
        }

        @Override // tb0.h
        public ui1 getIpBytes() {
            return ui1.copyFromUtf8(this.ip_);
        }

        @Override // tb0.h
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // tb0.h
        public int getLabelsCount() {
            return internalGetLabels().size();
        }

        @Override // tb0.h
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(internalGetLabels());
        }

        @Override // tb0.h
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
            return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
        }

        @Override // tb0.h
        public String getLabelsOrThrow(String str) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
            if (lf9VarInternalGetLabels.containsKey(str)) {
                return lf9VarInternalGetLabels.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // tb0.h
        public long getPort() {
            return this.port_;
        }

        @Override // tb0.h
        public String getPrincipal() {
            return this.principal_;
        }

        @Override // tb0.h
        public ui1 getPrincipalBytes() {
            return ui1.copyFromUtf8(this.principal_);
        }

        @Override // tb0.h
        public String getRegionCode() {
            return this.regionCode_;
        }

        @Override // tb0.h
        public ui1 getRegionCodeBytes() {
            return ui1.copyFromUtf8(this.regionCode_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\b\u0005\u0001\u0000\u0000\u0001Ȉ\u0002\u0002\u00062\u0007Ȉ\bȈ", new Object[]{"ip_", "port_", "labels_", b.a, "principal_", "regionCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<g> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (g.class) {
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

        public static a newBuilder(g gVar) {
            return DEFAULT_INSTANCE.o(gVar);
        }

        public static g parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (g) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static g parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (g) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static g parseFrom(ui1 ui1Var) throws j18 {
            return (g) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static g parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (g) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static g parseFrom(byte[] bArr) throws j18 {
            return (g) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static g parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (g) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static g parseFrom(InputStream inputStream) throws IOException {
            return (g) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static g parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (g) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static g parseFrom(o42 o42Var) throws IOException {
            return (g) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static g parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (g) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface h extends nca {
        boolean containsLabels(String str);

        String getIp();

        ui1 getIpBytes();

        @Deprecated
        Map<String, String> getLabels();

        int getLabelsCount();

        Map<String, String> getLabelsMap();

        String getLabelsOrDefault(String str, String str2);

        String getLabelsOrThrow(String str);

        long getPort();

        String getPrincipal();

        ui1 getPrincipalBytes();

        String getRegionCode();

        ui1 getRegionCodeBytes();
    }

    public static final class i extends nq6<i, a> implements j {
        public static final int AUTH_FIELD_NUMBER = 13;
        private static final i DEFAULT_INSTANCE;
        public static final int HEADERS_FIELD_NUMBER = 3;
        public static final int HOST_FIELD_NUMBER = 5;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int METHOD_FIELD_NUMBER = 2;
        private static volatile y0c<i> PARSER = null;
        public static final int PATH_FIELD_NUMBER = 4;
        public static final int PROTOCOL_FIELD_NUMBER = 11;
        public static final int QUERY_FIELD_NUMBER = 7;
        public static final int REASON_FIELD_NUMBER = 12;
        public static final int SCHEME_FIELD_NUMBER = 6;
        public static final int SIZE_FIELD_NUMBER = 10;
        public static final int TIME_FIELD_NUMBER = 9;
        private d auth_;
        private int bitField0_;
        private long size_;
        private scg time_;
        private lf9<String, String> headers_ = lf9.emptyMapField();
        private String id_ = "";
        private String method_ = "";
        private String path_ = "";
        private String host_ = "";
        private String scheme_ = "";
        private String query_ = "";
        private String protocol_ = "";
        private String reason_ = "";

        public static final class a extends nq6.b<i, a> implements j {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearAuth() {
                e();
                ((i) this.b).clearAuth();
                return this;
            }

            public a clearHeaders() {
                e();
                ((i) this.b).getMutableHeadersMap().clear();
                return this;
            }

            public a clearHost() {
                e();
                ((i) this.b).clearHost();
                return this;
            }

            public a clearId() {
                e();
                ((i) this.b).clearId();
                return this;
            }

            public a clearMethod() {
                e();
                ((i) this.b).clearMethod();
                return this;
            }

            public a clearPath() {
                e();
                ((i) this.b).clearPath();
                return this;
            }

            public a clearProtocol() {
                e();
                ((i) this.b).clearProtocol();
                return this;
            }

            public a clearQuery() {
                e();
                ((i) this.b).clearQuery();
                return this;
            }

            public a clearReason() {
                e();
                ((i) this.b).clearReason();
                return this;
            }

            public a clearScheme() {
                e();
                ((i) this.b).clearScheme();
                return this;
            }

            public a clearSize() {
                e();
                ((i) this.b).clearSize();
                return this;
            }

            public a clearTime() {
                e();
                ((i) this.b).clearTime();
                return this;
            }

            @Override // tb0.j
            public boolean containsHeaders(String str) {
                str.getClass();
                return ((i) this.b).getHeadersMap().containsKey(str);
            }

            @Override // tb0.j
            public d getAuth() {
                return ((i) this.b).getAuth();
            }

            @Override // tb0.j
            @Deprecated
            public Map<String, String> getHeaders() {
                return getHeadersMap();
            }

            @Override // tb0.j
            public int getHeadersCount() {
                return ((i) this.b).getHeadersMap().size();
            }

            @Override // tb0.j
            public Map<String, String> getHeadersMap() {
                return Collections.unmodifiableMap(((i) this.b).getHeadersMap());
            }

            @Override // tb0.j
            public String getHeadersOrDefault(String str, String str2) {
                str.getClass();
                Map<String, String> headersMap = ((i) this.b).getHeadersMap();
                return headersMap.containsKey(str) ? headersMap.get(str) : str2;
            }

            @Override // tb0.j
            public String getHeadersOrThrow(String str) {
                str.getClass();
                Map<String, String> headersMap = ((i) this.b).getHeadersMap();
                if (headersMap.containsKey(str)) {
                    return headersMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // tb0.j
            public String getHost() {
                return ((i) this.b).getHost();
            }

            @Override // tb0.j
            public ui1 getHostBytes() {
                return ((i) this.b).getHostBytes();
            }

            @Override // tb0.j
            public String getId() {
                return ((i) this.b).getId();
            }

            @Override // tb0.j
            public ui1 getIdBytes() {
                return ((i) this.b).getIdBytes();
            }

            @Override // tb0.j
            public String getMethod() {
                return ((i) this.b).getMethod();
            }

            @Override // tb0.j
            public ui1 getMethodBytes() {
                return ((i) this.b).getMethodBytes();
            }

            @Override // tb0.j
            public String getPath() {
                return ((i) this.b).getPath();
            }

            @Override // tb0.j
            public ui1 getPathBytes() {
                return ((i) this.b).getPathBytes();
            }

            @Override // tb0.j
            public String getProtocol() {
                return ((i) this.b).getProtocol();
            }

            @Override // tb0.j
            public ui1 getProtocolBytes() {
                return ((i) this.b).getProtocolBytes();
            }

            @Override // tb0.j
            public String getQuery() {
                return ((i) this.b).getQuery();
            }

            @Override // tb0.j
            public ui1 getQueryBytes() {
                return ((i) this.b).getQueryBytes();
            }

            @Override // tb0.j
            public String getReason() {
                return ((i) this.b).getReason();
            }

            @Override // tb0.j
            public ui1 getReasonBytes() {
                return ((i) this.b).getReasonBytes();
            }

            @Override // tb0.j
            public String getScheme() {
                return ((i) this.b).getScheme();
            }

            @Override // tb0.j
            public ui1 getSchemeBytes() {
                return ((i) this.b).getSchemeBytes();
            }

            @Override // tb0.j
            public long getSize() {
                return ((i) this.b).getSize();
            }

            @Override // tb0.j
            public scg getTime() {
                return ((i) this.b).getTime();
            }

            @Override // tb0.j
            public boolean hasAuth() {
                return ((i) this.b).hasAuth();
            }

            @Override // tb0.j
            public boolean hasTime() {
                return ((i) this.b).hasTime();
            }

            public a mergeAuth(d dVar) {
                e();
                ((i) this.b).mergeAuth(dVar);
                return this;
            }

            public a mergeTime(scg scgVar) {
                e();
                ((i) this.b).mergeTime(scgVar);
                return this;
            }

            public a putAllHeaders(Map<String, String> map) {
                e();
                ((i) this.b).getMutableHeadersMap().putAll(map);
                return this;
            }

            public a putHeaders(String str, String str2) {
                str.getClass();
                str2.getClass();
                e();
                ((i) this.b).getMutableHeadersMap().put(str, str2);
                return this;
            }

            public a removeHeaders(String str) {
                str.getClass();
                e();
                ((i) this.b).getMutableHeadersMap().remove(str);
                return this;
            }

            public a setAuth(d dVar) {
                e();
                ((i) this.b).setAuth(dVar);
                return this;
            }

            public a setHost(String str) {
                e();
                ((i) this.b).setHost(str);
                return this;
            }

            public a setHostBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setHostBytes(ui1Var);
                return this;
            }

            public a setId(String str) {
                e();
                ((i) this.b).setId(str);
                return this;
            }

            public a setIdBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setIdBytes(ui1Var);
                return this;
            }

            public a setMethod(String str) {
                e();
                ((i) this.b).setMethod(str);
                return this;
            }

            public a setMethodBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setMethodBytes(ui1Var);
                return this;
            }

            public a setPath(String str) {
                e();
                ((i) this.b).setPath(str);
                return this;
            }

            public a setPathBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setPathBytes(ui1Var);
                return this;
            }

            public a setProtocol(String str) {
                e();
                ((i) this.b).setProtocol(str);
                return this;
            }

            public a setProtocolBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setProtocolBytes(ui1Var);
                return this;
            }

            public a setQuery(String str) {
                e();
                ((i) this.b).setQuery(str);
                return this;
            }

            public a setQueryBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setQueryBytes(ui1Var);
                return this;
            }

            public a setReason(String str) {
                e();
                ((i) this.b).setReason(str);
                return this;
            }

            public a setReasonBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setReasonBytes(ui1Var);
                return this;
            }

            public a setScheme(String str) {
                e();
                ((i) this.b).setScheme(str);
                return this;
            }

            public a setSchemeBytes(ui1 ui1Var) {
                e();
                ((i) this.b).setSchemeBytes(ui1Var);
                return this;
            }

            public a setSize(long j) {
                e();
                ((i) this.b).setSize(j);
                return this;
            }

            public a setTime(scg scgVar) {
                e();
                ((i) this.b).setTime(scgVar);
                return this;
            }

            private a() {
                super(i.DEFAULT_INSTANCE);
            }

            public a setAuth(d.a aVar) {
                e();
                ((i) this.b).setAuth(aVar.build());
                return this;
            }

            public a setTime(scg.b bVar) {
                e();
                ((i) this.b).setTime(bVar.build());
                return this;
            }
        }

        public static final class b {
            public static final hf9<String, String> a;

            static {
                kwh.b bVar = kwh.b.L;
                a = hf9.newDefaultInstance(bVar, "", bVar, "");
            }

            private b() {
            }
        }

        static {
            i iVar = new i();
            DEFAULT_INSTANCE = iVar;
            nq6.h0(i.class, iVar);
        }

        private i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAuth() {
            this.auth_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHost() {
            this.host_ = getDefaultInstance().getHost();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMethod() {
            this.method_ = getDefaultInstance().getMethod();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPath() {
            this.path_ = getDefaultInstance().getPath();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtocol() {
            this.protocol_ = getDefaultInstance().getProtocol();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuery() {
            this.query_ = getDefaultInstance().getQuery();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReason() {
            this.reason_ = getDefaultInstance().getReason();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearScheme() {
            this.scheme_ = getDefaultInstance().getScheme();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSize() {
            this.size_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTime() {
            this.time_ = null;
            this.bitField0_ &= -2;
        }

        public static i getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> getMutableHeadersMap() {
            return internalGetMutableHeaders();
        }

        private lf9<String, String> internalGetHeaders() {
            return this.headers_;
        }

        private lf9<String, String> internalGetMutableHeaders() {
            if (!this.headers_.isMutable()) {
                this.headers_ = this.headers_.mutableCopy();
            }
            return this.headers_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAuth(d dVar) {
            dVar.getClass();
            d dVar2 = this.auth_;
            if (dVar2 == null || dVar2 == d.getDefaultInstance()) {
                this.auth_ = dVar;
            } else {
                this.auth_ = d.newBuilder(this.auth_).mergeFrom(dVar).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTime(scg scgVar) {
            scgVar.getClass();
            scg scgVar2 = this.time_;
            if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
                this.time_ = scgVar;
            } else {
                this.time_ = scg.newBuilder(this.time_).mergeFrom(scgVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static i parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (i) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static i parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (i) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<i> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAuth(d dVar) {
            dVar.getClass();
            this.auth_ = dVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHost(String str) {
            str.getClass();
            this.host_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHostBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.host_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(String str) {
            str.getClass();
            this.id_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.id_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethod(String str) {
            str.getClass();
            this.method_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethodBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.method_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPath(String str) {
            str.getClass();
            this.path_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPathBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.path_ = ui1Var.toStringUtf8();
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
        public void setQuery(String str) {
            str.getClass();
            this.query_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQueryBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.query_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReason(String str) {
            str.getClass();
            this.reason_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.reason_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setScheme(String str) {
            str.getClass();
            this.scheme_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSchemeBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.scheme_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSize(long j) {
            this.size_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTime(scg scgVar) {
            scgVar.getClass();
            this.time_ = scgVar;
            this.bitField0_ |= 1;
        }

        @Override // tb0.j
        public boolean containsHeaders(String str) {
            str.getClass();
            return internalGetHeaders().containsKey(str);
        }

        @Override // tb0.j
        public d getAuth() {
            d dVar = this.auth_;
            return dVar == null ? d.getDefaultInstance() : dVar;
        }

        @Override // tb0.j
        @Deprecated
        public Map<String, String> getHeaders() {
            return getHeadersMap();
        }

        @Override // tb0.j
        public int getHeadersCount() {
            return internalGetHeaders().size();
        }

        @Override // tb0.j
        public Map<String, String> getHeadersMap() {
            return Collections.unmodifiableMap(internalGetHeaders());
        }

        @Override // tb0.j
        public String getHeadersOrDefault(String str, String str2) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetHeaders = internalGetHeaders();
            return lf9VarInternalGetHeaders.containsKey(str) ? lf9VarInternalGetHeaders.get(str) : str2;
        }

        @Override // tb0.j
        public String getHeadersOrThrow(String str) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetHeaders = internalGetHeaders();
            if (lf9VarInternalGetHeaders.containsKey(str)) {
                return lf9VarInternalGetHeaders.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // tb0.j
        public String getHost() {
            return this.host_;
        }

        @Override // tb0.j
        public ui1 getHostBytes() {
            return ui1.copyFromUtf8(this.host_);
        }

        @Override // tb0.j
        public String getId() {
            return this.id_;
        }

        @Override // tb0.j
        public ui1 getIdBytes() {
            return ui1.copyFromUtf8(this.id_);
        }

        @Override // tb0.j
        public String getMethod() {
            return this.method_;
        }

        @Override // tb0.j
        public ui1 getMethodBytes() {
            return ui1.copyFromUtf8(this.method_);
        }

        @Override // tb0.j
        public String getPath() {
            return this.path_;
        }

        @Override // tb0.j
        public ui1 getPathBytes() {
            return ui1.copyFromUtf8(this.path_);
        }

        @Override // tb0.j
        public String getProtocol() {
            return this.protocol_;
        }

        @Override // tb0.j
        public ui1 getProtocolBytes() {
            return ui1.copyFromUtf8(this.protocol_);
        }

        @Override // tb0.j
        public String getQuery() {
            return this.query_;
        }

        @Override // tb0.j
        public ui1 getQueryBytes() {
            return ui1.copyFromUtf8(this.query_);
        }

        @Override // tb0.j
        public String getReason() {
            return this.reason_;
        }

        @Override // tb0.j
        public ui1 getReasonBytes() {
            return ui1.copyFromUtf8(this.reason_);
        }

        @Override // tb0.j
        public String getScheme() {
            return this.scheme_;
        }

        @Override // tb0.j
        public ui1 getSchemeBytes() {
            return ui1.copyFromUtf8(this.scheme_);
        }

        @Override // tb0.j
        public long getSize() {
            return this.size_;
        }

        @Override // tb0.j
        public scg getTime() {
            scg scgVar = this.time_;
            return scgVar == null ? scg.getDefaultInstance() : scgVar;
        }

        @Override // tb0.j
        public boolean hasAuth() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // tb0.j
        public boolean hasTime() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new i();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\f\u0000\u0001\u0001\r\f\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\tဉ\u0000\n\u0002\u000bȈ\fȈ\rဉ\u0001", new Object[]{"bitField0_", "id_", "method_", "headers_", b.a, "path_", "host_", "scheme_", "query_", "time_", "size_", "protocol_", "reason_", "auth_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<i> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (i.class) {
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

        public static a newBuilder(i iVar) {
            return DEFAULT_INSTANCE.o(iVar);
        }

        public static i parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (i) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static i parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (i) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static i parseFrom(ui1 ui1Var) throws j18 {
            return (i) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static i parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (i) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static i parseFrom(byte[] bArr) throws j18 {
            return (i) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static i parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (i) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static i parseFrom(InputStream inputStream) throws IOException {
            return (i) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static i parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (i) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static i parseFrom(o42 o42Var) throws IOException {
            return (i) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static i parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (i) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface j extends nca {
        boolean containsHeaders(String str);

        d getAuth();

        @Deprecated
        Map<String, String> getHeaders();

        int getHeadersCount();

        Map<String, String> getHeadersMap();

        String getHeadersOrDefault(String str, String str2);

        String getHeadersOrThrow(String str);

        String getHost();

        ui1 getHostBytes();

        String getId();

        ui1 getIdBytes();

        String getMethod();

        ui1 getMethodBytes();

        String getPath();

        ui1 getPathBytes();

        String getProtocol();

        ui1 getProtocolBytes();

        String getQuery();

        ui1 getQueryBytes();

        String getReason();

        ui1 getReasonBytes();

        String getScheme();

        ui1 getSchemeBytes();

        long getSize();

        scg getTime();

        boolean hasAuth();

        boolean hasTime();
    }

    public static final class k extends nq6<k, a> implements l {
        private static final k DEFAULT_INSTANCE;
        public static final int LABELS_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 2;
        private static volatile y0c<k> PARSER = null;
        public static final int SERVICE_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 3;
        private lf9<String, String> labels_ = lf9.emptyMapField();
        private String service_ = "";
        private String name_ = "";
        private String type_ = "";

        public static final class a extends nq6.b<k, a> implements l {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearLabels() {
                e();
                ((k) this.b).getMutableLabelsMap().clear();
                return this;
            }

            public a clearName() {
                e();
                ((k) this.b).clearName();
                return this;
            }

            public a clearService() {
                e();
                ((k) this.b).clearService();
                return this;
            }

            public a clearType() {
                e();
                ((k) this.b).clearType();
                return this;
            }

            @Override // tb0.l
            public boolean containsLabels(String str) {
                str.getClass();
                return ((k) this.b).getLabelsMap().containsKey(str);
            }

            @Override // tb0.l
            @Deprecated
            public Map<String, String> getLabels() {
                return getLabelsMap();
            }

            @Override // tb0.l
            public int getLabelsCount() {
                return ((k) this.b).getLabelsMap().size();
            }

            @Override // tb0.l
            public Map<String, String> getLabelsMap() {
                return Collections.unmodifiableMap(((k) this.b).getLabelsMap());
            }

            @Override // tb0.l
            public String getLabelsOrDefault(String str, String str2) {
                str.getClass();
                Map<String, String> labelsMap = ((k) this.b).getLabelsMap();
                return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
            }

            @Override // tb0.l
            public String getLabelsOrThrow(String str) {
                str.getClass();
                Map<String, String> labelsMap = ((k) this.b).getLabelsMap();
                if (labelsMap.containsKey(str)) {
                    return labelsMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // tb0.l
            public String getName() {
                return ((k) this.b).getName();
            }

            @Override // tb0.l
            public ui1 getNameBytes() {
                return ((k) this.b).getNameBytes();
            }

            @Override // tb0.l
            public String getService() {
                return ((k) this.b).getService();
            }

            @Override // tb0.l
            public ui1 getServiceBytes() {
                return ((k) this.b).getServiceBytes();
            }

            @Override // tb0.l
            public String getType() {
                return ((k) this.b).getType();
            }

            @Override // tb0.l
            public ui1 getTypeBytes() {
                return ((k) this.b).getTypeBytes();
            }

            public a putAllLabels(Map<String, String> map) {
                e();
                ((k) this.b).getMutableLabelsMap().putAll(map);
                return this;
            }

            public a putLabels(String str, String str2) {
                str.getClass();
                str2.getClass();
                e();
                ((k) this.b).getMutableLabelsMap().put(str, str2);
                return this;
            }

            public a removeLabels(String str) {
                str.getClass();
                e();
                ((k) this.b).getMutableLabelsMap().remove(str);
                return this;
            }

            public a setName(String str) {
                e();
                ((k) this.b).setName(str);
                return this;
            }

            public a setNameBytes(ui1 ui1Var) {
                e();
                ((k) this.b).setNameBytes(ui1Var);
                return this;
            }

            public a setService(String str) {
                e();
                ((k) this.b).setService(str);
                return this;
            }

            public a setServiceBytes(ui1 ui1Var) {
                e();
                ((k) this.b).setServiceBytes(ui1Var);
                return this;
            }

            public a setType(String str) {
                e();
                ((k) this.b).setType(str);
                return this;
            }

            public a setTypeBytes(ui1 ui1Var) {
                e();
                ((k) this.b).setTypeBytes(ui1Var);
                return this;
            }

            private a() {
                super(k.DEFAULT_INSTANCE);
            }
        }

        public static final class b {
            public static final hf9<String, String> a;

            static {
                kwh.b bVar = kwh.b.L;
                a = hf9.newDefaultInstance(bVar, "", bVar, "");
            }

            private b() {
            }
        }

        static {
            k kVar = new k();
            DEFAULT_INSTANCE = kVar;
            nq6.h0(k.class, kVar);
        }

        private k() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearService() {
            this.service_ = getDefaultInstance().getService();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = getDefaultInstance().getType();
        }

        public static k getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> getMutableLabelsMap() {
            return internalGetMutableLabels();
        }

        private lf9<String, String> internalGetLabels() {
            return this.labels_;
        }

        private lf9<String, String> internalGetMutableLabels() {
            if (!this.labels_.isMutable()) {
                this.labels_ = this.labels_.mutableCopy();
            }
            return this.labels_;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static k parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (k) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static k parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (k) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<k> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
        public void setService(String str) {
            str.getClass();
            this.service_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setServiceBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.service_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(String str) {
            str.getClass();
            this.type_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.type_ = ui1Var.toStringUtf8();
        }

        @Override // tb0.l
        public boolean containsLabels(String str) {
            str.getClass();
            return internalGetLabels().containsKey(str);
        }

        @Override // tb0.l
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // tb0.l
        public int getLabelsCount() {
            return internalGetLabels().size();
        }

        @Override // tb0.l
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(internalGetLabels());
        }

        @Override // tb0.l
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
            return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
        }

        @Override // tb0.l
        public String getLabelsOrThrow(String str) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
            if (lf9VarInternalGetLabels.containsKey(str)) {
                return lf9VarInternalGetLabels.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // tb0.l
        public String getName() {
            return this.name_;
        }

        @Override // tb0.l
        public ui1 getNameBytes() {
            return ui1.copyFromUtf8(this.name_);
        }

        @Override // tb0.l
        public String getService() {
            return this.service_;
        }

        @Override // tb0.l
        public ui1 getServiceBytes() {
            return ui1.copyFromUtf8(this.service_);
        }

        @Override // tb0.l
        public String getType() {
            return this.type_;
        }

        @Override // tb0.l
        public ui1 getTypeBytes() {
            return ui1.copyFromUtf8(this.type_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new k();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u00042", new Object[]{"service_", "name_", "type_", "labels_", b.a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<k> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (k.class) {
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

        public static a newBuilder(k kVar) {
            return DEFAULT_INSTANCE.o(kVar);
        }

        public static k parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (k) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static k parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (k) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static k parseFrom(ui1 ui1Var) throws j18 {
            return (k) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static k parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (k) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static k parseFrom(byte[] bArr) throws j18 {
            return (k) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static k parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (k) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static k parseFrom(InputStream inputStream) throws IOException {
            return (k) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static k parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (k) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static k parseFrom(o42 o42Var) throws IOException {
            return (k) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static k parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (k) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface l extends nca {
        boolean containsLabels(String str);

        @Deprecated
        Map<String, String> getLabels();

        int getLabelsCount();

        Map<String, String> getLabelsMap();

        String getLabelsOrDefault(String str, String str2);

        String getLabelsOrThrow(String str);

        String getName();

        ui1 getNameBytes();

        String getService();

        ui1 getServiceBytes();

        String getType();

        ui1 getTypeBytes();
    }

    public static final class m extends nq6<m, a> implements n {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final m DEFAULT_INSTANCE;
        public static final int HEADERS_FIELD_NUMBER = 3;
        private static volatile y0c<m> PARSER = null;
        public static final int SIZE_FIELD_NUMBER = 2;
        public static final int TIME_FIELD_NUMBER = 4;
        private int bitField0_;
        private long code_;
        private lf9<String, String> headers_ = lf9.emptyMapField();
        private long size_;
        private scg time_;

        public static final class a extends nq6.b<m, a> implements n {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearCode() {
                e();
                ((m) this.b).clearCode();
                return this;
            }

            public a clearHeaders() {
                e();
                ((m) this.b).getMutableHeadersMap().clear();
                return this;
            }

            public a clearSize() {
                e();
                ((m) this.b).clearSize();
                return this;
            }

            public a clearTime() {
                e();
                ((m) this.b).clearTime();
                return this;
            }

            @Override // tb0.n
            public boolean containsHeaders(String str) {
                str.getClass();
                return ((m) this.b).getHeadersMap().containsKey(str);
            }

            @Override // tb0.n
            public long getCode() {
                return ((m) this.b).getCode();
            }

            @Override // tb0.n
            @Deprecated
            public Map<String, String> getHeaders() {
                return getHeadersMap();
            }

            @Override // tb0.n
            public int getHeadersCount() {
                return ((m) this.b).getHeadersMap().size();
            }

            @Override // tb0.n
            public Map<String, String> getHeadersMap() {
                return Collections.unmodifiableMap(((m) this.b).getHeadersMap());
            }

            @Override // tb0.n
            public String getHeadersOrDefault(String str, String str2) {
                str.getClass();
                Map<String, String> headersMap = ((m) this.b).getHeadersMap();
                return headersMap.containsKey(str) ? headersMap.get(str) : str2;
            }

            @Override // tb0.n
            public String getHeadersOrThrow(String str) {
                str.getClass();
                Map<String, String> headersMap = ((m) this.b).getHeadersMap();
                if (headersMap.containsKey(str)) {
                    return headersMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // tb0.n
            public long getSize() {
                return ((m) this.b).getSize();
            }

            @Override // tb0.n
            public scg getTime() {
                return ((m) this.b).getTime();
            }

            @Override // tb0.n
            public boolean hasTime() {
                return ((m) this.b).hasTime();
            }

            public a mergeTime(scg scgVar) {
                e();
                ((m) this.b).mergeTime(scgVar);
                return this;
            }

            public a putAllHeaders(Map<String, String> map) {
                e();
                ((m) this.b).getMutableHeadersMap().putAll(map);
                return this;
            }

            public a putHeaders(String str, String str2) {
                str.getClass();
                str2.getClass();
                e();
                ((m) this.b).getMutableHeadersMap().put(str, str2);
                return this;
            }

            public a removeHeaders(String str) {
                str.getClass();
                e();
                ((m) this.b).getMutableHeadersMap().remove(str);
                return this;
            }

            public a setCode(long j) {
                e();
                ((m) this.b).setCode(j);
                return this;
            }

            public a setSize(long j) {
                e();
                ((m) this.b).setSize(j);
                return this;
            }

            public a setTime(scg scgVar) {
                e();
                ((m) this.b).setTime(scgVar);
                return this;
            }

            private a() {
                super(m.DEFAULT_INSTANCE);
            }

            public a setTime(scg.b bVar) {
                e();
                ((m) this.b).setTime(bVar.build());
                return this;
            }
        }

        public static final class b {
            public static final hf9<String, String> a;

            static {
                kwh.b bVar = kwh.b.L;
                a = hf9.newDefaultInstance(bVar, "", bVar, "");
            }

            private b() {
            }
        }

        static {
            m mVar = new m();
            DEFAULT_INSTANCE = mVar;
            nq6.h0(m.class, mVar);
        }

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSize() {
            this.size_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTime() {
            this.time_ = null;
            this.bitField0_ &= -2;
        }

        public static m getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> getMutableHeadersMap() {
            return internalGetMutableHeaders();
        }

        private lf9<String, String> internalGetHeaders() {
            return this.headers_;
        }

        private lf9<String, String> internalGetMutableHeaders() {
            if (!this.headers_.isMutable()) {
                this.headers_ = this.headers_.mutableCopy();
            }
            return this.headers_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTime(scg scgVar) {
            scgVar.getClass();
            scg scgVar2 = this.time_;
            if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
                this.time_ = scgVar;
            } else {
                this.time_ = scg.newBuilder(this.time_).mergeFrom(scgVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static m parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (m) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static m parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (m) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<m> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(long j) {
            this.code_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSize(long j) {
            this.size_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTime(scg scgVar) {
            scgVar.getClass();
            this.time_ = scgVar;
            this.bitField0_ |= 1;
        }

        @Override // tb0.n
        public boolean containsHeaders(String str) {
            str.getClass();
            return internalGetHeaders().containsKey(str);
        }

        @Override // tb0.n
        public long getCode() {
            return this.code_;
        }

        @Override // tb0.n
        @Deprecated
        public Map<String, String> getHeaders() {
            return getHeadersMap();
        }

        @Override // tb0.n
        public int getHeadersCount() {
            return internalGetHeaders().size();
        }

        @Override // tb0.n
        public Map<String, String> getHeadersMap() {
            return Collections.unmodifiableMap(internalGetHeaders());
        }

        @Override // tb0.n
        public String getHeadersOrDefault(String str, String str2) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetHeaders = internalGetHeaders();
            return lf9VarInternalGetHeaders.containsKey(str) ? lf9VarInternalGetHeaders.get(str) : str2;
        }

        @Override // tb0.n
        public String getHeadersOrThrow(String str) {
            str.getClass();
            lf9<String, String> lf9VarInternalGetHeaders = internalGetHeaders();
            if (lf9VarInternalGetHeaders.containsKey(str)) {
                return lf9VarInternalGetHeaders.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // tb0.n
        public long getSize() {
            return this.size_;
        }

        @Override // tb0.n
        public scg getTime() {
            scg scgVar = this.time_;
            return scgVar == null ? scg.getDefaultInstance() : scgVar;
        }

        @Override // tb0.n
        public boolean hasTime() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new m();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0002\u0002\u0002\u00032\u0004ဉ\u0000", new Object[]{"bitField0_", "code_", "size_", "headers_", b.a, "time_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<m> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (m.class) {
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

        public static a newBuilder(m mVar) {
            return DEFAULT_INSTANCE.o(mVar);
        }

        public static m parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (m) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static m parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (m) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static m parseFrom(ui1 ui1Var) throws j18 {
            return (m) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static m parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (m) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static m parseFrom(byte[] bArr) throws j18 {
            return (m) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static m parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (m) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static m parseFrom(InputStream inputStream) throws IOException {
            return (m) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static m parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (m) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static m parseFrom(o42 o42Var) throws IOException {
            return (m) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static m parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (m) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface n extends nca {
        boolean containsHeaders(String str);

        long getCode();

        @Deprecated
        Map<String, String> getHeaders();

        int getHeadersCount();

        Map<String, String> getHeadersMap();

        String getHeadersOrDefault(String str, String str2);

        String getHeadersOrThrow(String str);

        long getSize();

        scg getTime();

        boolean hasTime();
    }

    static {
        tb0 tb0Var = new tb0();
        DEFAULT_INSTANCE = tb0Var;
        nq6.h0(tb0.class, tb0Var);
    }

    private tb0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearApi() {
        this.api_ = null;
        this.bitField0_ &= -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDestination() {
        this.destination_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOrigin() {
        this.origin_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequest() {
        this.request_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = null;
        this.bitField0_ &= -33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponse() {
        this.response_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSource() {
        this.source_ = null;
        this.bitField0_ &= -3;
    }

    public static tb0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeApi(b bVar) {
        bVar.getClass();
        b bVar2 = this.api_;
        if (bVar2 == null || bVar2 == b.getDefaultInstance()) {
            this.api_ = bVar;
        } else {
            this.api_ = b.newBuilder(this.api_).mergeFrom(bVar).buildPartial();
        }
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDestination(g gVar) {
        gVar.getClass();
        g gVar2 = this.destination_;
        if (gVar2 == null || gVar2 == g.getDefaultInstance()) {
            this.destination_ = gVar;
        } else {
            this.destination_ = g.newBuilder(this.destination_).mergeFrom(gVar).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOrigin(g gVar) {
        gVar.getClass();
        g gVar2 = this.origin_;
        if (gVar2 == null || gVar2 == g.getDefaultInstance()) {
            this.origin_ = gVar;
        } else {
            this.origin_ = g.newBuilder(this.origin_).mergeFrom(gVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRequest(i iVar) {
        iVar.getClass();
        i iVar2 = this.request_;
        if (iVar2 == null || iVar2 == i.getDefaultInstance()) {
            this.request_ = iVar;
        } else {
            this.request_ = i.newBuilder(this.request_).mergeFrom(iVar).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResource(k kVar) {
        kVar.getClass();
        k kVar2 = this.resource_;
        if (kVar2 == null || kVar2 == k.getDefaultInstance()) {
            this.resource_ = kVar;
        } else {
            this.resource_ = k.newBuilder(this.resource_).mergeFrom(kVar).buildPartial();
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResponse(m mVar) {
        mVar.getClass();
        m mVar2 = this.response_;
        if (mVar2 == null || mVar2 == m.getDefaultInstance()) {
            this.response_ = mVar;
        } else {
            this.response_ = m.newBuilder(this.response_).mergeFrom(mVar).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSource(g gVar) {
        gVar.getClass();
        g gVar2 = this.source_;
        if (gVar2 == null || gVar2 == g.getDefaultInstance()) {
            this.source_ = gVar;
        } else {
            this.source_ = g.newBuilder(this.source_).mergeFrom(gVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static f newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static tb0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tb0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tb0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tb0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tb0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setApi(b bVar) {
        bVar.getClass();
        this.api_ = bVar;
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDestination(g gVar) {
        gVar.getClass();
        this.destination_ = gVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrigin(g gVar) {
        gVar.getClass();
        this.origin_ = gVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequest(i iVar) {
        iVar.getClass();
        this.request_ = iVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(k kVar) {
        kVar.getClass();
        this.resource_ = kVar;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponse(m mVar) {
        mVar.getClass();
        this.response_ = mVar;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSource(g gVar) {
        gVar.getClass();
        this.source_ = gVar;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.ub0
    public b getApi() {
        b bVar = this.api_;
        return bVar == null ? b.getDefaultInstance() : bVar;
    }

    @Override // defpackage.ub0
    public g getDestination() {
        g gVar = this.destination_;
        return gVar == null ? g.getDefaultInstance() : gVar;
    }

    @Override // defpackage.ub0
    public g getOrigin() {
        g gVar = this.origin_;
        return gVar == null ? g.getDefaultInstance() : gVar;
    }

    @Override // defpackage.ub0
    public i getRequest() {
        i iVar = this.request_;
        return iVar == null ? i.getDefaultInstance() : iVar;
    }

    @Override // defpackage.ub0
    public k getResource() {
        k kVar = this.resource_;
        return kVar == null ? k.getDefaultInstance() : kVar;
    }

    @Override // defpackage.ub0
    public m getResponse() {
        m mVar = this.response_;
        return mVar == null ? m.getDefaultInstance() : mVar;
    }

    @Override // defpackage.ub0
    public g getSource() {
        g gVar = this.source_;
        return gVar == null ? g.getDefaultInstance() : gVar;
    }

    @Override // defpackage.ub0
    public boolean hasApi() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasDestination() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasOrigin() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasRequest() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasResource() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasResponse() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // defpackage.ub0
    public boolean hasSource() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tb0();
            case 2:
                return new f(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0003\u0004ဉ\u0004\u0005ဉ\u0005\u0006ဉ\u0006\u0007ဉ\u0000", new Object[]{"bitField0_", "source_", "destination_", "request_", "response_", "resource_", "api_", "origin_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tb0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tb0.class) {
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

    public static f newBuilder(tb0 tb0Var) {
        return DEFAULT_INSTANCE.o(tb0Var);
    }

    public static tb0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tb0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tb0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tb0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tb0 parseFrom(ui1 ui1Var) throws j18 {
        return (tb0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static tb0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tb0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tb0 parseFrom(byte[] bArr) throws j18 {
        return (tb0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tb0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tb0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tb0 parseFrom(InputStream inputStream) throws IOException {
        return (tb0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tb0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tb0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tb0 parseFrom(o42 o42Var) throws IOException {
        return (tb0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tb0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tb0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
