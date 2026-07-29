package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ybg extends nq6<ybg, b> implements zbg {
    private static final ybg DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile y0c<ybg> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private String id_ = "";
    private String version_ = "";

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

    public static final class b extends nq6.b<ybg, b> implements zbg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearId() {
            e();
            ((ybg) this.b).clearId();
            return this;
        }

        public b clearVersion() {
            e();
            ((ybg) this.b).clearVersion();
            return this;
        }

        @Override // defpackage.zbg
        public String getId() {
            return ((ybg) this.b).getId();
        }

        @Override // defpackage.zbg
        public ui1 getIdBytes() {
            return ((ybg) this.b).getIdBytes();
        }

        @Override // defpackage.zbg
        public String getVersion() {
            return ((ybg) this.b).getVersion();
        }

        @Override // defpackage.zbg
        public ui1 getVersionBytes() {
            return ((ybg) this.b).getVersionBytes();
        }

        public b setId(String str) {
            e();
            ((ybg) this.b).setId(str);
            return this;
        }

        public b setIdBytes(ui1 ui1Var) {
            e();
            ((ybg) this.b).setIdBytes(ui1Var);
            return this;
        }

        public b setVersion(String str) {
            e();
            ((ybg) this.b).setVersion(str);
            return this;
        }

        public b setVersionBytes(ui1 ui1Var) {
            e();
            ((ybg) this.b).setVersionBytes(ui1Var);
            return this;
        }

        private b() {
            super(ybg.DEFAULT_INSTANCE);
        }
    }

    static {
        ybg ybgVar = new ybg();
        DEFAULT_INSTANCE = ybgVar;
        nq6.h0(ybg.class, ybgVar);
    }

    private ybg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    public static ybg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ybg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ybg) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ybg parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ybg) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ybg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setVersion(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.version_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.zbg
    public String getId() {
        return this.id_;
    }

    @Override // defpackage.zbg
    public ui1 getIdBytes() {
        return ui1.copyFromUtf8(this.id_);
    }

    @Override // defpackage.zbg
    public String getVersion() {
        return this.version_;
    }

    @Override // defpackage.zbg
    public ui1 getVersionBytes() {
        return ui1.copyFromUtf8(this.version_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ybg();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"id_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ybg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ybg.class) {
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

    public static b newBuilder(ybg ybgVar) {
        return DEFAULT_INSTANCE.o(ybgVar);
    }

    public static ybg parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ybg) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ybg parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ybg) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ybg parseFrom(ui1 ui1Var) throws j18 {
        return (ybg) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ybg parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ybg) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ybg parseFrom(byte[] bArr) throws j18 {
        return (ybg) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ybg parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ybg) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ybg parseFrom(InputStream inputStream) throws IOException {
        return (ybg) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ybg parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ybg) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ybg parseFrom(o42 o42Var) throws IOException {
        return (ybg) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ybg parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ybg) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
