package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class lod extends nq6<lod, b> implements mod {
    public static final int CHILD_TYPE_FIELD_NUMBER = 2;
    private static final lod DEFAULT_INSTANCE;
    private static volatile y0c<lod> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String type_ = "";
    private String childType_ = "";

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

    public static final class b extends nq6.b<lod, b> implements mod {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearChildType() {
            e();
            ((lod) this.b).clearChildType();
            return this;
        }

        public b clearType() {
            e();
            ((lod) this.b).clearType();
            return this;
        }

        @Override // defpackage.mod
        public String getChildType() {
            return ((lod) this.b).getChildType();
        }

        @Override // defpackage.mod
        public ui1 getChildTypeBytes() {
            return ((lod) this.b).getChildTypeBytes();
        }

        @Override // defpackage.mod
        public String getType() {
            return ((lod) this.b).getType();
        }

        @Override // defpackage.mod
        public ui1 getTypeBytes() {
            return ((lod) this.b).getTypeBytes();
        }

        public b setChildType(String str) {
            e();
            ((lod) this.b).setChildType(str);
            return this;
        }

        public b setChildTypeBytes(ui1 ui1Var) {
            e();
            ((lod) this.b).setChildTypeBytes(ui1Var);
            return this;
        }

        public b setType(String str) {
            e();
            ((lod) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((lod) this.b).setTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(lod.DEFAULT_INSTANCE);
        }
    }

    static {
        lod lodVar = new lod();
        DEFAULT_INSTANCE = lodVar;
        nq6.h0(lod.class, lodVar);
    }

    private lod() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChildType() {
        this.childType_ = getDefaultInstance().getChildType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    public static lod getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static lod parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (lod) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static lod parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (lod) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<lod> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildType(String str) {
        str.getClass();
        this.childType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.childType_ = ui1Var.toStringUtf8();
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

    @Override // defpackage.mod
    public String getChildType() {
        return this.childType_;
    }

    @Override // defpackage.mod
    public ui1 getChildTypeBytes() {
        return ui1.copyFromUtf8(this.childType_);
    }

    @Override // defpackage.mod
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.mod
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new lod();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"type_", "childType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<lod> cVar = PARSER;
                if (cVar == null) {
                    synchronized (lod.class) {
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

    public static b newBuilder(lod lodVar) {
        return DEFAULT_INSTANCE.o(lodVar);
    }

    public static lod parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lod) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lod parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (lod) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static lod parseFrom(ui1 ui1Var) throws j18 {
        return (lod) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static lod parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (lod) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static lod parseFrom(byte[] bArr) throws j18 {
        return (lod) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static lod parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (lod) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static lod parseFrom(InputStream inputStream) throws IOException {
        return (lod) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static lod parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lod) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lod parseFrom(o42 o42Var) throws IOException {
        return (lod) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static lod parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (lod) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
