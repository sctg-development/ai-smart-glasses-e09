package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class mc3 extends nq6<mc3, b> implements nc3 {
    private static final mc3 DEFAULT_INSTANCE;
    public static final int KIND_FIELD_NUMBER = 1;
    private static volatile y0c<mc3> PARSER = null;
    public static final int PATH_FIELD_NUMBER = 2;
    private String kind_ = "";
    private String path_ = "";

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

    public static final class b extends nq6.b<mc3, b> implements nc3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearKind() {
            e();
            ((mc3) this.b).clearKind();
            return this;
        }

        public b clearPath() {
            e();
            ((mc3) this.b).clearPath();
            return this;
        }

        @Override // defpackage.nc3
        public String getKind() {
            return ((mc3) this.b).getKind();
        }

        @Override // defpackage.nc3
        public ui1 getKindBytes() {
            return ((mc3) this.b).getKindBytes();
        }

        @Override // defpackage.nc3
        public String getPath() {
            return ((mc3) this.b).getPath();
        }

        @Override // defpackage.nc3
        public ui1 getPathBytes() {
            return ((mc3) this.b).getPathBytes();
        }

        public b setKind(String str) {
            e();
            ((mc3) this.b).setKind(str);
            return this;
        }

        public b setKindBytes(ui1 ui1Var) {
            e();
            ((mc3) this.b).setKindBytes(ui1Var);
            return this;
        }

        public b setPath(String str) {
            e();
            ((mc3) this.b).setPath(str);
            return this;
        }

        public b setPathBytes(ui1 ui1Var) {
            e();
            ((mc3) this.b).setPathBytes(ui1Var);
            return this;
        }

        private b() {
            super(mc3.DEFAULT_INSTANCE);
        }
    }

    static {
        mc3 mc3Var = new mc3();
        DEFAULT_INSTANCE = mc3Var;
        nq6.h0(mc3.class, mc3Var);
    }

    private mc3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKind() {
        this.kind_ = getDefaultInstance().getKind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPath() {
        this.path_ = getDefaultInstance().getPath();
    }

    public static mc3 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mc3 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mc3) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mc3 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mc3) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mc3> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKind(String str) {
        str.getClass();
        this.kind_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKindBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.kind_ = ui1Var.toStringUtf8();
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

    @Override // defpackage.nc3
    public String getKind() {
        return this.kind_;
    }

    @Override // defpackage.nc3
    public ui1 getKindBytes() {
        return ui1.copyFromUtf8(this.kind_);
    }

    @Override // defpackage.nc3
    public String getPath() {
        return this.path_;
    }

    @Override // defpackage.nc3
    public ui1 getPathBytes() {
        return ui1.copyFromUtf8(this.path_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mc3();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"kind_", "path_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mc3> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mc3.class) {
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

    public static b newBuilder(mc3 mc3Var) {
        return DEFAULT_INSTANCE.o(mc3Var);
    }

    public static mc3 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mc3) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mc3 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mc3) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mc3 parseFrom(ui1 ui1Var) throws j18 {
        return (mc3) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mc3 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mc3) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mc3 parseFrom(byte[] bArr) throws j18 {
        return (mc3) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mc3 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mc3) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mc3 parseFrom(InputStream inputStream) throws IOException {
        return (mc3) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mc3 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mc3) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mc3 parseFrom(o42 o42Var) throws IOException {
        return (mc3) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mc3 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mc3) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
