package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class gg0 extends nq6<gg0, b> implements hg0 {
    public static final int AUDIENCES_FIELD_NUMBER = 4;
    public static final int AUTHORIZATION_URL_FIELD_NUMBER = 5;
    private static final gg0 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int ISSUER_FIELD_NUMBER = 2;
    public static final int JWKS_URI_FIELD_NUMBER = 3;
    public static final int JWT_LOCATIONS_FIELD_NUMBER = 6;
    private static volatile y0c<gg0> PARSER;
    private String id_ = "";
    private String issuer_ = "";
    private String jwksUri_ = "";
    private String audiences_ = "";
    private String authorizationUrl_ = "";
    private cx7.k<rb8> jwtLocations_ = nq6.x();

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

    public static final class b extends nq6.b<gg0, b> implements hg0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllJwtLocations(Iterable<? extends rb8> iterable) {
            e();
            ((gg0) this.b).addAllJwtLocations(iterable);
            return this;
        }

        public b addJwtLocations(rb8 rb8Var) {
            e();
            ((gg0) this.b).addJwtLocations(rb8Var);
            return this;
        }

        public b clearAudiences() {
            e();
            ((gg0) this.b).clearAudiences();
            return this;
        }

        public b clearAuthorizationUrl() {
            e();
            ((gg0) this.b).clearAuthorizationUrl();
            return this;
        }

        public b clearId() {
            e();
            ((gg0) this.b).clearId();
            return this;
        }

        public b clearIssuer() {
            e();
            ((gg0) this.b).clearIssuer();
            return this;
        }

        public b clearJwksUri() {
            e();
            ((gg0) this.b).clearJwksUri();
            return this;
        }

        public b clearJwtLocations() {
            e();
            ((gg0) this.b).clearJwtLocations();
            return this;
        }

        @Override // defpackage.hg0
        public String getAudiences() {
            return ((gg0) this.b).getAudiences();
        }

        @Override // defpackage.hg0
        public ui1 getAudiencesBytes() {
            return ((gg0) this.b).getAudiencesBytes();
        }

        @Override // defpackage.hg0
        public String getAuthorizationUrl() {
            return ((gg0) this.b).getAuthorizationUrl();
        }

        @Override // defpackage.hg0
        public ui1 getAuthorizationUrlBytes() {
            return ((gg0) this.b).getAuthorizationUrlBytes();
        }

        @Override // defpackage.hg0
        public String getId() {
            return ((gg0) this.b).getId();
        }

        @Override // defpackage.hg0
        public ui1 getIdBytes() {
            return ((gg0) this.b).getIdBytes();
        }

        @Override // defpackage.hg0
        public String getIssuer() {
            return ((gg0) this.b).getIssuer();
        }

        @Override // defpackage.hg0
        public ui1 getIssuerBytes() {
            return ((gg0) this.b).getIssuerBytes();
        }

        @Override // defpackage.hg0
        public String getJwksUri() {
            return ((gg0) this.b).getJwksUri();
        }

        @Override // defpackage.hg0
        public ui1 getJwksUriBytes() {
            return ((gg0) this.b).getJwksUriBytes();
        }

        @Override // defpackage.hg0
        public rb8 getJwtLocations(int i) {
            return ((gg0) this.b).getJwtLocations(i);
        }

        @Override // defpackage.hg0
        public int getJwtLocationsCount() {
            return ((gg0) this.b).getJwtLocationsCount();
        }

        @Override // defpackage.hg0
        public List<rb8> getJwtLocationsList() {
            return Collections.unmodifiableList(((gg0) this.b).getJwtLocationsList());
        }

        public b removeJwtLocations(int i) {
            e();
            ((gg0) this.b).removeJwtLocations(i);
            return this;
        }

        public b setAudiences(String str) {
            e();
            ((gg0) this.b).setAudiences(str);
            return this;
        }

        public b setAudiencesBytes(ui1 ui1Var) {
            e();
            ((gg0) this.b).setAudiencesBytes(ui1Var);
            return this;
        }

        public b setAuthorizationUrl(String str) {
            e();
            ((gg0) this.b).setAuthorizationUrl(str);
            return this;
        }

        public b setAuthorizationUrlBytes(ui1 ui1Var) {
            e();
            ((gg0) this.b).setAuthorizationUrlBytes(ui1Var);
            return this;
        }

        public b setId(String str) {
            e();
            ((gg0) this.b).setId(str);
            return this;
        }

        public b setIdBytes(ui1 ui1Var) {
            e();
            ((gg0) this.b).setIdBytes(ui1Var);
            return this;
        }

        public b setIssuer(String str) {
            e();
            ((gg0) this.b).setIssuer(str);
            return this;
        }

        public b setIssuerBytes(ui1 ui1Var) {
            e();
            ((gg0) this.b).setIssuerBytes(ui1Var);
            return this;
        }

        public b setJwksUri(String str) {
            e();
            ((gg0) this.b).setJwksUri(str);
            return this;
        }

        public b setJwksUriBytes(ui1 ui1Var) {
            e();
            ((gg0) this.b).setJwksUriBytes(ui1Var);
            return this;
        }

        public b setJwtLocations(int i, rb8 rb8Var) {
            e();
            ((gg0) this.b).setJwtLocations(i, rb8Var);
            return this;
        }

        private b() {
            super(gg0.DEFAULT_INSTANCE);
        }

        public b addJwtLocations(int i, rb8 rb8Var) {
            e();
            ((gg0) this.b).addJwtLocations(i, rb8Var);
            return this;
        }

        public b setJwtLocations(int i, rb8.b bVar) {
            e();
            ((gg0) this.b).setJwtLocations(i, bVar.build());
            return this;
        }

        public b addJwtLocations(rb8.b bVar) {
            e();
            ((gg0) this.b).addJwtLocations(bVar.build());
            return this;
        }

        public b addJwtLocations(int i, rb8.b bVar) {
            e();
            ((gg0) this.b).addJwtLocations(i, bVar.build());
            return this;
        }
    }

    static {
        gg0 gg0Var = new gg0();
        DEFAULT_INSTANCE = gg0Var;
        nq6.h0(gg0.class, gg0Var);
    }

    private gg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllJwtLocations(Iterable<? extends rb8> iterable) {
        ensureJwtLocationsIsMutable();
        e3.b(iterable, this.jwtLocations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addJwtLocations(rb8 rb8Var) {
        rb8Var.getClass();
        ensureJwtLocationsIsMutable();
        this.jwtLocations_.add(rb8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAudiences() {
        this.audiences_ = getDefaultInstance().getAudiences();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthorizationUrl() {
        this.authorizationUrl_ = getDefaultInstance().getAuthorizationUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIssuer() {
        this.issuer_ = getDefaultInstance().getIssuer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJwksUri() {
        this.jwksUri_ = getDefaultInstance().getJwksUri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJwtLocations() {
        this.jwtLocations_ = nq6.x();
    }

    private void ensureJwtLocationsIsMutable() {
        cx7.k<rb8> kVar = this.jwtLocations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.jwtLocations_ = nq6.P(kVar);
    }

    public static gg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeJwtLocations(int i) {
        ensureJwtLocationsIsMutable();
        this.jwtLocations_.remove(i);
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
    public void setAuthorizationUrl(String str) {
        str.getClass();
        this.authorizationUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthorizationUrlBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.authorizationUrl_ = ui1Var.toStringUtf8();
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
    public void setIssuer(String str) {
        str.getClass();
        this.issuer_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIssuerBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.issuer_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJwksUri(String str) {
        str.getClass();
        this.jwksUri_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJwksUriBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.jwksUri_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJwtLocations(int i, rb8 rb8Var) {
        rb8Var.getClass();
        ensureJwtLocationsIsMutable();
        this.jwtLocations_.set(i, rb8Var);
    }

    @Override // defpackage.hg0
    public String getAudiences() {
        return this.audiences_;
    }

    @Override // defpackage.hg0
    public ui1 getAudiencesBytes() {
        return ui1.copyFromUtf8(this.audiences_);
    }

    @Override // defpackage.hg0
    public String getAuthorizationUrl() {
        return this.authorizationUrl_;
    }

    @Override // defpackage.hg0
    public ui1 getAuthorizationUrlBytes() {
        return ui1.copyFromUtf8(this.authorizationUrl_);
    }

    @Override // defpackage.hg0
    public String getId() {
        return this.id_;
    }

    @Override // defpackage.hg0
    public ui1 getIdBytes() {
        return ui1.copyFromUtf8(this.id_);
    }

    @Override // defpackage.hg0
    public String getIssuer() {
        return this.issuer_;
    }

    @Override // defpackage.hg0
    public ui1 getIssuerBytes() {
        return ui1.copyFromUtf8(this.issuer_);
    }

    @Override // defpackage.hg0
    public String getJwksUri() {
        return this.jwksUri_;
    }

    @Override // defpackage.hg0
    public ui1 getJwksUriBytes() {
        return ui1.copyFromUtf8(this.jwksUri_);
    }

    @Override // defpackage.hg0
    public rb8 getJwtLocations(int i) {
        return this.jwtLocations_.get(i);
    }

    @Override // defpackage.hg0
    public int getJwtLocationsCount() {
        return this.jwtLocations_.size();
    }

    @Override // defpackage.hg0
    public List<rb8> getJwtLocationsList() {
        return this.jwtLocations_;
    }

    public sb8 getJwtLocationsOrBuilder(int i) {
        return this.jwtLocations_.get(i);
    }

    public List<? extends sb8> getJwtLocationsOrBuilderList() {
        return this.jwtLocations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"id_", "issuer_", "jwksUri_", "audiences_", "authorizationUrl_", "jwtLocations_", rb8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gg0.class) {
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

    public static b newBuilder(gg0 gg0Var) {
        return DEFAULT_INSTANCE.o(gg0Var);
    }

    public static gg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gg0 parseFrom(ui1 ui1Var) throws j18 {
        return (gg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addJwtLocations(int i, rb8 rb8Var) {
        rb8Var.getClass();
        ensureJwtLocationsIsMutable();
        this.jwtLocations_.add(i, rb8Var);
    }

    public static gg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gg0 parseFrom(byte[] bArr) throws j18 {
        return (gg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gg0 parseFrom(InputStream inputStream) throws IOException {
        return (gg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gg0 parseFrom(o42 o42Var) throws IOException {
        return (gg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
