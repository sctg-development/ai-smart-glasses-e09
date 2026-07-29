package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class bo1 extends nq6<bo1, b> implements co1 {
    private static final bo1 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<bo1> PARSER;
    private String name_ = "";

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

    public static final class b extends nq6.b<bo1, b> implements co1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((bo1) this.b).clearName();
            return this;
        }

        @Override // defpackage.co1
        public String getName() {
            return ((bo1) this.b).getName();
        }

        @Override // defpackage.co1
        public ui1 getNameBytes() {
            return ((bo1) this.b).getNameBytes();
        }

        public b setName(String str) {
            e();
            ((bo1) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((bo1) this.b).setNameBytes(ui1Var);
            return this;
        }

        private b() {
            super(bo1.DEFAULT_INSTANCE);
        }
    }

    static {
        bo1 bo1Var = new bo1();
        DEFAULT_INSTANCE = bo1Var;
        nq6.h0(bo1.class, bo1Var);
    }

    private bo1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    public static bo1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bo1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bo1) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bo1 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bo1) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bo1> parser() {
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

    @Override // defpackage.co1
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.co1
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bo1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"name_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bo1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bo1.class) {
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

    public static b newBuilder(bo1 bo1Var) {
        return DEFAULT_INSTANCE.o(bo1Var);
    }

    public static bo1 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bo1) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bo1 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bo1) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bo1 parseFrom(ui1 ui1Var) throws j18 {
        return (bo1) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static bo1 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bo1) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bo1 parseFrom(byte[] bArr) throws j18 {
        return (bo1) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bo1 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bo1) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bo1 parseFrom(InputStream inputStream) throws IOException {
        return (bo1) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bo1 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bo1) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bo1 parseFrom(o42 o42Var) throws IOException {
        return (bo1) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bo1 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bo1) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
