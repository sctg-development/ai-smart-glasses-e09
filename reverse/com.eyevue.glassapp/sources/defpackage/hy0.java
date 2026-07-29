package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class hy0 extends nq6<hy0, b> implements iy0 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final hy0 DEFAULT_INSTANCE;
    public static final int OPTIONS_FIELD_NUMBER = 2;
    private static volatile y0c<hy0> PARSER;
    private int bitField0_;
    private String database_ = "";
    private smg options_;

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

    public static final class b extends nq6.b<hy0, b> implements iy0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDatabase() {
            e();
            ((hy0) this.b).clearDatabase();
            return this;
        }

        public b clearOptions() {
            e();
            ((hy0) this.b).clearOptions();
            return this;
        }

        @Override // defpackage.iy0
        public String getDatabase() {
            return ((hy0) this.b).getDatabase();
        }

        @Override // defpackage.iy0
        public ui1 getDatabaseBytes() {
            return ((hy0) this.b).getDatabaseBytes();
        }

        @Override // defpackage.iy0
        public smg getOptions() {
            return ((hy0) this.b).getOptions();
        }

        @Override // defpackage.iy0
        public boolean hasOptions() {
            return ((hy0) this.b).hasOptions();
        }

        public b mergeOptions(smg smgVar) {
            e();
            ((hy0) this.b).mergeOptions(smgVar);
            return this;
        }

        public b setDatabase(String str) {
            e();
            ((hy0) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((hy0) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setOptions(smg smgVar) {
            e();
            ((hy0) this.b).setOptions(smgVar);
            return this;
        }

        private b() {
            super(hy0.DEFAULT_INSTANCE);
        }

        public b setOptions(smg.b bVar) {
            e();
            ((hy0) this.b).setOptions(bVar.build());
            return this;
        }
    }

    static {
        hy0 hy0Var = new hy0();
        DEFAULT_INSTANCE = hy0Var;
        nq6.h0(hy0.class, hy0Var);
    }

    private hy0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -2;
    }

    public static hy0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(smg smgVar) {
        smgVar.getClass();
        smg smgVar2 = this.options_;
        if (smgVar2 == null || smgVar2 == smg.getDefaultInstance()) {
            this.options_ = smgVar;
        } else {
            this.options_ = smg.newBuilder(this.options_).mergeFrom(smgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static hy0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hy0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hy0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hy0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hy0> parser() {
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
    public void setOptions(smg smgVar) {
        smgVar.getClass();
        this.options_ = smgVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.iy0
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.iy0
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.iy0
    public smg getOptions() {
        smg smgVar = this.options_;
        return smgVar == null ? smg.getDefaultInstance() : smgVar;
    }

    @Override // defpackage.iy0
    public boolean hasOptions() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hy0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "database_", "options_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hy0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hy0.class) {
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

    public static b newBuilder(hy0 hy0Var) {
        return DEFAULT_INSTANCE.o(hy0Var);
    }

    public static hy0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hy0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hy0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hy0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hy0 parseFrom(ui1 ui1Var) throws j18 {
        return (hy0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static hy0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hy0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hy0 parseFrom(byte[] bArr) throws j18 {
        return (hy0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hy0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hy0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hy0 parseFrom(InputStream inputStream) throws IOException {
        return (hy0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hy0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hy0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hy0 parseFrom(o42 o42Var) throws IOException {
        return (hy0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hy0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hy0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
