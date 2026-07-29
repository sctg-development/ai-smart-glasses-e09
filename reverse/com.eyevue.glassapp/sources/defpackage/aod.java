package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class aod extends nq6<aod, b> implements bod {
    private static final aod DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 4;
    public static final int OWNER_FIELD_NUMBER = 3;
    private static volatile y0c<aod> PARSER = null;
    public static final int RESOURCE_NAME_FIELD_NUMBER = 2;
    public static final int RESOURCE_TYPE_FIELD_NUMBER = 1;
    private String resourceType_ = "";
    private String resourceName_ = "";
    private String owner_ = "";
    private String description_ = "";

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

    public static final class b extends nq6.b<aod, b> implements bod {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDescription() {
            e();
            ((aod) this.b).clearDescription();
            return this;
        }

        public b clearOwner() {
            e();
            ((aod) this.b).clearOwner();
            return this;
        }

        public b clearResourceName() {
            e();
            ((aod) this.b).clearResourceName();
            return this;
        }

        public b clearResourceType() {
            e();
            ((aod) this.b).clearResourceType();
            return this;
        }

        @Override // defpackage.bod
        public String getDescription() {
            return ((aod) this.b).getDescription();
        }

        @Override // defpackage.bod
        public ui1 getDescriptionBytes() {
            return ((aod) this.b).getDescriptionBytes();
        }

        @Override // defpackage.bod
        public String getOwner() {
            return ((aod) this.b).getOwner();
        }

        @Override // defpackage.bod
        public ui1 getOwnerBytes() {
            return ((aod) this.b).getOwnerBytes();
        }

        @Override // defpackage.bod
        public String getResourceName() {
            return ((aod) this.b).getResourceName();
        }

        @Override // defpackage.bod
        public ui1 getResourceNameBytes() {
            return ((aod) this.b).getResourceNameBytes();
        }

        @Override // defpackage.bod
        public String getResourceType() {
            return ((aod) this.b).getResourceType();
        }

        @Override // defpackage.bod
        public ui1 getResourceTypeBytes() {
            return ((aod) this.b).getResourceTypeBytes();
        }

        public b setDescription(String str) {
            e();
            ((aod) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((aod) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setOwner(String str) {
            e();
            ((aod) this.b).setOwner(str);
            return this;
        }

        public b setOwnerBytes(ui1 ui1Var) {
            e();
            ((aod) this.b).setOwnerBytes(ui1Var);
            return this;
        }

        public b setResourceName(String str) {
            e();
            ((aod) this.b).setResourceName(str);
            return this;
        }

        public b setResourceNameBytes(ui1 ui1Var) {
            e();
            ((aod) this.b).setResourceNameBytes(ui1Var);
            return this;
        }

        public b setResourceType(String str) {
            e();
            ((aod) this.b).setResourceType(str);
            return this;
        }

        public b setResourceTypeBytes(ui1 ui1Var) {
            e();
            ((aod) this.b).setResourceTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(aod.DEFAULT_INSTANCE);
        }
    }

    static {
        aod aodVar = new aod();
        DEFAULT_INSTANCE = aodVar;
        nq6.h0(aod.class, aodVar);
    }

    private aod() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOwner() {
        this.owner_ = getDefaultInstance().getOwner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceName() {
        this.resourceName_ = getDefaultInstance().getResourceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceType() {
        this.resourceType_ = getDefaultInstance().getResourceType();
    }

    public static aod getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static aod parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (aod) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static aod parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (aod) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<aod> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescription(String str) {
        str.getClass();
        this.description_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.description_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOwner(String str) {
        str.getClass();
        this.owner_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOwnerBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.owner_ = ui1Var.toStringUtf8();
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
    public void setResourceType(String str) {
        str.getClass();
        this.resourceType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.resourceType_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.bod
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.bod
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.bod
    public String getOwner() {
        return this.owner_;
    }

    @Override // defpackage.bod
    public ui1 getOwnerBytes() {
        return ui1.copyFromUtf8(this.owner_);
    }

    @Override // defpackage.bod
    public String getResourceName() {
        return this.resourceName_;
    }

    @Override // defpackage.bod
    public ui1 getResourceNameBytes() {
        return ui1.copyFromUtf8(this.resourceName_);
    }

    @Override // defpackage.bod
    public String getResourceType() {
        return this.resourceType_;
    }

    @Override // defpackage.bod
    public ui1 getResourceTypeBytes() {
        return ui1.copyFromUtf8(this.resourceType_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new aod();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"resourceType_", "resourceName_", "owner_", "description_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<aod> cVar = PARSER;
                if (cVar == null) {
                    synchronized (aod.class) {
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

    public static b newBuilder(aod aodVar) {
        return DEFAULT_INSTANCE.o(aodVar);
    }

    public static aod parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (aod) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static aod parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (aod) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static aod parseFrom(ui1 ui1Var) throws j18 {
        return (aod) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static aod parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (aod) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static aod parseFrom(byte[] bArr) throws j18 {
        return (aod) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static aod parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (aod) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static aod parseFrom(InputStream inputStream) throws IOException {
        return (aod) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static aod parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (aod) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static aod parseFrom(o42 o42Var) throws IOException {
        return (aod) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static aod parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (aod) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
