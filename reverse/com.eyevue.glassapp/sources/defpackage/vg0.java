package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class vg0 extends nq6<vg0, b> implements wg0 {
    private static final vg0 DEFAULT_INSTANCE;
    public static final int GRANTED_FIELD_NUMBER = 3;
    private static volatile y0c<vg0> PARSER = null;
    public static final int PERMISSION_FIELD_NUMBER = 2;
    public static final int RESOURCE_FIELD_NUMBER = 1;
    private boolean granted_;
    private String resource_ = "";
    private String permission_ = "";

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

    public static final class b extends nq6.b<vg0, b> implements wg0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearGranted() {
            e();
            ((vg0) this.b).clearGranted();
            return this;
        }

        public b clearPermission() {
            e();
            ((vg0) this.b).clearPermission();
            return this;
        }

        public b clearResource() {
            e();
            ((vg0) this.b).clearResource();
            return this;
        }

        @Override // defpackage.wg0
        public boolean getGranted() {
            return ((vg0) this.b).getGranted();
        }

        @Override // defpackage.wg0
        public String getPermission() {
            return ((vg0) this.b).getPermission();
        }

        @Override // defpackage.wg0
        public ui1 getPermissionBytes() {
            return ((vg0) this.b).getPermissionBytes();
        }

        @Override // defpackage.wg0
        public String getResource() {
            return ((vg0) this.b).getResource();
        }

        @Override // defpackage.wg0
        public ui1 getResourceBytes() {
            return ((vg0) this.b).getResourceBytes();
        }

        public b setGranted(boolean z) {
            e();
            ((vg0) this.b).setGranted(z);
            return this;
        }

        public b setPermission(String str) {
            e();
            ((vg0) this.b).setPermission(str);
            return this;
        }

        public b setPermissionBytes(ui1 ui1Var) {
            e();
            ((vg0) this.b).setPermissionBytes(ui1Var);
            return this;
        }

        public b setResource(String str) {
            e();
            ((vg0) this.b).setResource(str);
            return this;
        }

        public b setResourceBytes(ui1 ui1Var) {
            e();
            ((vg0) this.b).setResourceBytes(ui1Var);
            return this;
        }

        private b() {
            super(vg0.DEFAULT_INSTANCE);
        }
    }

    static {
        vg0 vg0Var = new vg0();
        DEFAULT_INSTANCE = vg0Var;
        nq6.h0(vg0.class, vg0Var);
    }

    private vg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGranted() {
        this.granted_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPermission() {
        this.permission_ = getDefaultInstance().getPermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = getDefaultInstance().getResource();
    }

    public static vg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGranted(boolean z) {
        this.granted_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermission(String str) {
        str.getClass();
        this.permission_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermissionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.permission_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(String str) {
        str.getClass();
        this.resource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.resource_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.wg0
    public boolean getGranted() {
        return this.granted_;
    }

    @Override // defpackage.wg0
    public String getPermission() {
        return this.permission_;
    }

    @Override // defpackage.wg0
    public ui1 getPermissionBytes() {
        return ui1.copyFromUtf8(this.permission_);
    }

    @Override // defpackage.wg0
    public String getResource() {
        return this.resource_;
    }

    @Override // defpackage.wg0
    public ui1 getResourceBytes() {
        return ui1.copyFromUtf8(this.resource_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007", new Object[]{"resource_", "permission_", "granted_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vg0.class) {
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

    public static b newBuilder(vg0 vg0Var) {
        return DEFAULT_INSTANCE.o(vg0Var);
    }

    public static vg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vg0 parseFrom(ui1 ui1Var) throws j18 {
        return (vg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static vg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vg0 parseFrom(byte[] bArr) throws j18 {
        return (vg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vg0 parseFrom(InputStream inputStream) throws IOException {
        return (vg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vg0 parseFrom(o42 o42Var) throws IOException {
        return (vg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
