package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class dm0 extends nq6<dm0, c> implements em0 {
    public static final int ADDRESS_FIELD_NUMBER = 2;
    public static final int DEADLINE_FIELD_NUMBER = 3;
    private static final dm0 DEFAULT_INSTANCE;
    public static final int DISABLE_AUTH_FIELD_NUMBER = 8;
    public static final int JWT_AUDIENCE_FIELD_NUMBER = 7;
    public static final int MIN_DEADLINE_FIELD_NUMBER = 4;
    public static final int OPERATION_DEADLINE_FIELD_NUMBER = 5;
    private static volatile y0c<dm0> PARSER = null;
    public static final int PATH_TRANSLATION_FIELD_NUMBER = 6;
    public static final int PROTOCOL_FIELD_NUMBER = 9;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private Object authentication_;
    private double deadline_;
    private double minDeadline_;
    private double operationDeadline_;
    private int pathTranslation_;
    private int authenticationCase_ = 0;
    private String selector_ = "";
    private String address_ = "";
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

    public enum b {
        JWT_AUDIENCE(7),
        DISABLE_AUTH(8),
        AUTHENTICATION_NOT_SET(0);

        public final int a;

        b(int i) {
            this.a = i;
        }

        public static b forNumber(int i) {
            if (i == 0) {
                return AUTHENTICATION_NOT_SET;
            }
            if (i == 7) {
                return JWT_AUDIENCE;
            }
            if (i != 8) {
                return null;
            }
            return DISABLE_AUTH;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static b valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class c extends nq6.b<dm0, c> implements em0 {
        public /* synthetic */ c(a aVar) {
            this();
        }

        public c clearAddress() {
            e();
            ((dm0) this.b).clearAddress();
            return this;
        }

        public c clearAuthentication() {
            e();
            ((dm0) this.b).clearAuthentication();
            return this;
        }

        public c clearDeadline() {
            e();
            ((dm0) this.b).clearDeadline();
            return this;
        }

        public c clearDisableAuth() {
            e();
            ((dm0) this.b).clearDisableAuth();
            return this;
        }

        public c clearJwtAudience() {
            e();
            ((dm0) this.b).clearJwtAudience();
            return this;
        }

        public c clearMinDeadline() {
            e();
            ((dm0) this.b).clearMinDeadline();
            return this;
        }

        public c clearOperationDeadline() {
            e();
            ((dm0) this.b).clearOperationDeadline();
            return this;
        }

        public c clearPathTranslation() {
            e();
            ((dm0) this.b).clearPathTranslation();
            return this;
        }

        public c clearProtocol() {
            e();
            ((dm0) this.b).clearProtocol();
            return this;
        }

        public c clearSelector() {
            e();
            ((dm0) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.em0
        public String getAddress() {
            return ((dm0) this.b).getAddress();
        }

        @Override // defpackage.em0
        public ui1 getAddressBytes() {
            return ((dm0) this.b).getAddressBytes();
        }

        @Override // defpackage.em0
        public b getAuthenticationCase() {
            return ((dm0) this.b).getAuthenticationCase();
        }

        @Override // defpackage.em0
        public double getDeadline() {
            return ((dm0) this.b).getDeadline();
        }

        @Override // defpackage.em0
        public boolean getDisableAuth() {
            return ((dm0) this.b).getDisableAuth();
        }

        @Override // defpackage.em0
        public String getJwtAudience() {
            return ((dm0) this.b).getJwtAudience();
        }

        @Override // defpackage.em0
        public ui1 getJwtAudienceBytes() {
            return ((dm0) this.b).getJwtAudienceBytes();
        }

        @Override // defpackage.em0
        public double getMinDeadline() {
            return ((dm0) this.b).getMinDeadline();
        }

        @Override // defpackage.em0
        public double getOperationDeadline() {
            return ((dm0) this.b).getOperationDeadline();
        }

        @Override // defpackage.em0
        public d getPathTranslation() {
            return ((dm0) this.b).getPathTranslation();
        }

        @Override // defpackage.em0
        public int getPathTranslationValue() {
            return ((dm0) this.b).getPathTranslationValue();
        }

        @Override // defpackage.em0
        public String getProtocol() {
            return ((dm0) this.b).getProtocol();
        }

        @Override // defpackage.em0
        public ui1 getProtocolBytes() {
            return ((dm0) this.b).getProtocolBytes();
        }

        @Override // defpackage.em0
        public String getSelector() {
            return ((dm0) this.b).getSelector();
        }

        @Override // defpackage.em0
        public ui1 getSelectorBytes() {
            return ((dm0) this.b).getSelectorBytes();
        }

        @Override // defpackage.em0
        public boolean hasDisableAuth() {
            return ((dm0) this.b).hasDisableAuth();
        }

        @Override // defpackage.em0
        public boolean hasJwtAudience() {
            return ((dm0) this.b).hasJwtAudience();
        }

        public c setAddress(String str) {
            e();
            ((dm0) this.b).setAddress(str);
            return this;
        }

        public c setAddressBytes(ui1 ui1Var) {
            e();
            ((dm0) this.b).setAddressBytes(ui1Var);
            return this;
        }

        public c setDeadline(double d) {
            e();
            ((dm0) this.b).setDeadline(d);
            return this;
        }

        public c setDisableAuth(boolean z) {
            e();
            ((dm0) this.b).setDisableAuth(z);
            return this;
        }

        public c setJwtAudience(String str) {
            e();
            ((dm0) this.b).setJwtAudience(str);
            return this;
        }

        public c setJwtAudienceBytes(ui1 ui1Var) {
            e();
            ((dm0) this.b).setJwtAudienceBytes(ui1Var);
            return this;
        }

        public c setMinDeadline(double d) {
            e();
            ((dm0) this.b).setMinDeadline(d);
            return this;
        }

        public c setOperationDeadline(double d) {
            e();
            ((dm0) this.b).setOperationDeadline(d);
            return this;
        }

        public c setPathTranslation(d dVar) {
            e();
            ((dm0) this.b).setPathTranslation(dVar);
            return this;
        }

        public c setPathTranslationValue(int i) {
            e();
            ((dm0) this.b).setPathTranslationValue(i);
            return this;
        }

        public c setProtocol(String str) {
            e();
            ((dm0) this.b).setProtocol(str);
            return this;
        }

        public c setProtocolBytes(ui1 ui1Var) {
            e();
            ((dm0) this.b).setProtocolBytes(ui1Var);
            return this;
        }

        public c setSelector(String str) {
            e();
            ((dm0) this.b).setSelector(str);
            return this;
        }

        public c setSelectorBytes(ui1 ui1Var) {
            e();
            ((dm0) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private c() {
            super(dm0.DEFAULT_INSTANCE);
        }
    }

    public enum d implements cx7.d {
        PATH_TRANSLATION_UNSPECIFIED(0),
        CONSTANT_ADDRESS(1),
        APPEND_PATH_TO_ADDRESS(2),
        UNRECOGNIZED(-1);

        public static final int C = 2;
        public static final cx7.e<d> F = new a();
        public static final int f = 0;
        public static final int m = 1;
        public final int a;

        public class a implements cx7.e<d> {
            @Override // cx7.e
            public d findValueByNumber(int i) {
                return d.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return d.forNumber(i) != null;
            }
        }

        d(int i) {
            this.a = i;
        }

        public static d forNumber(int i) {
            if (i == 0) {
                return PATH_TRANSLATION_UNSPECIFIED;
            }
            if (i == 1) {
                return CONSTANT_ADDRESS;
            }
            if (i != 2) {
                return null;
            }
            return APPEND_PATH_TO_ADDRESS;
        }

        public static cx7.e<d> internalGetValueMap() {
            return F;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static d valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        dm0 dm0Var = new dm0();
        DEFAULT_INSTANCE = dm0Var;
        nq6.h0(dm0.class, dm0Var);
    }

    private dm0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddress() {
        this.address_ = getDefaultInstance().getAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthentication() {
        this.authenticationCase_ = 0;
        this.authentication_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeadline() {
        this.deadline_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisableAuth() {
        if (this.authenticationCase_ == 8) {
            this.authenticationCase_ = 0;
            this.authentication_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJwtAudience() {
        if (this.authenticationCase_ == 7) {
            this.authenticationCase_ = 0;
            this.authentication_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMinDeadline() {
        this.minDeadline_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOperationDeadline() {
        this.operationDeadline_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPathTranslation() {
        this.pathTranslation_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtocol() {
        this.protocol_ = getDefaultInstance().getProtocol();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    public static dm0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static c newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static dm0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (dm0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static dm0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (dm0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<dm0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddress(String str) {
        str.getClass();
        this.address_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddressBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.address_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeadline(double d2) {
        this.deadline_ = d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisableAuth(boolean z) {
        this.authenticationCase_ = 8;
        this.authentication_ = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJwtAudience(String str) {
        str.getClass();
        this.authenticationCase_ = 7;
        this.authentication_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJwtAudienceBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.authentication_ = ui1Var.toStringUtf8();
        this.authenticationCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMinDeadline(double d2) {
        this.minDeadline_ = d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOperationDeadline(double d2) {
        this.operationDeadline_ = d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPathTranslation(d dVar) {
        this.pathTranslation_ = dVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPathTranslationValue(int i) {
        this.pathTranslation_ = i;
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
    public void setSelector(String str) {
        str.getClass();
        this.selector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectorBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.selector_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.em0
    public String getAddress() {
        return this.address_;
    }

    @Override // defpackage.em0
    public ui1 getAddressBytes() {
        return ui1.copyFromUtf8(this.address_);
    }

    @Override // defpackage.em0
    public b getAuthenticationCase() {
        return b.forNumber(this.authenticationCase_);
    }

    @Override // defpackage.em0
    public double getDeadline() {
        return this.deadline_;
    }

    @Override // defpackage.em0
    public boolean getDisableAuth() {
        if (this.authenticationCase_ == 8) {
            return ((Boolean) this.authentication_).booleanValue();
        }
        return false;
    }

    @Override // defpackage.em0
    public String getJwtAudience() {
        return this.authenticationCase_ == 7 ? (String) this.authentication_ : "";
    }

    @Override // defpackage.em0
    public ui1 getJwtAudienceBytes() {
        return ui1.copyFromUtf8(this.authenticationCase_ == 7 ? (String) this.authentication_ : "");
    }

    @Override // defpackage.em0
    public double getMinDeadline() {
        return this.minDeadline_;
    }

    @Override // defpackage.em0
    public double getOperationDeadline() {
        return this.operationDeadline_;
    }

    @Override // defpackage.em0
    public d getPathTranslation() {
        d dVarForNumber = d.forNumber(this.pathTranslation_);
        return dVarForNumber == null ? d.UNRECOGNIZED : dVarForNumber;
    }

    @Override // defpackage.em0
    public int getPathTranslationValue() {
        return this.pathTranslation_;
    }

    @Override // defpackage.em0
    public String getProtocol() {
        return this.protocol_;
    }

    @Override // defpackage.em0
    public ui1 getProtocolBytes() {
        return ui1.copyFromUtf8(this.protocol_);
    }

    @Override // defpackage.em0
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.em0
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.em0
    public boolean hasDisableAuth() {
        return this.authenticationCase_ == 8;
    }

    @Override // defpackage.em0
    public boolean hasJwtAudience() {
        return this.authenticationCase_ == 7;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new dm0();
            case 2:
                return new c(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\t\u0001\u0000\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0000\u0004\u0000\u0005\u0000\u0006\f\u0007Ȼ\u0000\b:\u0000\tȈ", new Object[]{"authentication_", "authenticationCase_", "selector_", "address_", "deadline_", "minDeadline_", "operationDeadline_", "pathTranslation_", "protocol_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<dm0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (dm0.class) {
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

    public static c newBuilder(dm0 dm0Var) {
        return DEFAULT_INSTANCE.o(dm0Var);
    }

    public static dm0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (dm0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static dm0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (dm0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static dm0 parseFrom(ui1 ui1Var) throws j18 {
        return (dm0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static dm0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (dm0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static dm0 parseFrom(byte[] bArr) throws j18 {
        return (dm0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static dm0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (dm0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static dm0 parseFrom(InputStream inputStream) throws IOException {
        return (dm0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static dm0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (dm0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static dm0 parseFrom(o42 o42Var) throws IOException {
        return (dm0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static dm0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (dm0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
