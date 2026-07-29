package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class csd extends nq6<csd, b> implements dsd {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final csd DEFAULT_INSTANCE;
    private static volatile y0c<csd> PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 2;
    private String database_ = "";
    private ui1 transaction_ = ui1.e;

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

    public static final class b extends nq6.b<csd, b> implements dsd {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDatabase() {
            e();
            ((csd) this.b).clearDatabase();
            return this;
        }

        public b clearTransaction() {
            e();
            ((csd) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.dsd
        public String getDatabase() {
            return ((csd) this.b).getDatabase();
        }

        @Override // defpackage.dsd
        public ui1 getDatabaseBytes() {
            return ((csd) this.b).getDatabaseBytes();
        }

        @Override // defpackage.dsd
        public ui1 getTransaction() {
            return ((csd) this.b).getTransaction();
        }

        public b setDatabase(String str) {
            e();
            ((csd) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((csd) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((csd) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(csd.DEFAULT_INSTANCE);
        }
    }

    static {
        csd csdVar = new csd();
        DEFAULT_INSTANCE = csdVar;
        nq6.h0(csd.class, csdVar);
    }

    private csd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    public static csd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static csd parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (csd) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static csd parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (csd) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<csd> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabase(String str) {
        str.getClass();
        this.database_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabaseBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.database_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    @Override // defpackage.dsd
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.dsd
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.dsd
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new csd();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"database_", "transaction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<csd> cVar = PARSER;
                if (cVar == null) {
                    synchronized (csd.class) {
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

    public static b newBuilder(csd csdVar) {
        return DEFAULT_INSTANCE.o(csdVar);
    }

    public static csd parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (csd) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static csd parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (csd) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static csd parseFrom(ui1 ui1Var) throws j18 {
        return (csd) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static csd parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (csd) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static csd parseFrom(byte[] bArr) throws j18 {
        return (csd) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static csd parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (csd) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static csd parseFrom(InputStream inputStream) throws IOException {
        return (csd) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static csd parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (csd) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static csd parseFrom(o42 o42Var) throws IOException {
        return (csd) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static csd parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (csd) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
