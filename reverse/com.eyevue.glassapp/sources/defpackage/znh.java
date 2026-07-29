package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class znh extends nq6<znh, b> implements aoh {
    private static final znh DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<znh> PARSER = null;
    public static final int TIMEOUT_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private cl4 timeout_;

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

    public static final class b extends nq6.b<znh, b> implements aoh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((znh) this.b).clearName();
            return this;
        }

        public b clearTimeout() {
            e();
            ((znh) this.b).clearTimeout();
            return this;
        }

        @Override // defpackage.aoh
        public String getName() {
            return ((znh) this.b).getName();
        }

        @Override // defpackage.aoh
        public ui1 getNameBytes() {
            return ((znh) this.b).getNameBytes();
        }

        @Override // defpackage.aoh
        public cl4 getTimeout() {
            return ((znh) this.b).getTimeout();
        }

        @Override // defpackage.aoh
        public boolean hasTimeout() {
            return ((znh) this.b).hasTimeout();
        }

        public b mergeTimeout(cl4 cl4Var) {
            e();
            ((znh) this.b).mergeTimeout(cl4Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((znh) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((znh) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setTimeout(cl4 cl4Var) {
            e();
            ((znh) this.b).setTimeout(cl4Var);
            return this;
        }

        private b() {
            super(znh.DEFAULT_INSTANCE);
        }

        public b setTimeout(cl4.b bVar) {
            e();
            ((znh) this.b).setTimeout(bVar.build());
            return this;
        }
    }

    static {
        znh znhVar = new znh();
        DEFAULT_INSTANCE = znhVar;
        nq6.h0(znh.class, znhVar);
    }

    private znh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeout() {
        this.timeout_ = null;
        this.bitField0_ &= -2;
    }

    public static znh getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTimeout(cl4 cl4Var) {
        cl4Var.getClass();
        cl4 cl4Var2 = this.timeout_;
        if (cl4Var2 == null || cl4Var2 == cl4.getDefaultInstance()) {
            this.timeout_ = cl4Var;
        } else {
            this.timeout_ = cl4.newBuilder(this.timeout_).mergeFrom(cl4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static znh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (znh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static znh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (znh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<znh> parser() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeout(cl4 cl4Var) {
        cl4Var.getClass();
        this.timeout_ = cl4Var;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.aoh
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.aoh
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.aoh
    public cl4 getTimeout() {
        cl4 cl4Var = this.timeout_;
        return cl4Var == null ? cl4.getDefaultInstance() : cl4Var;
    }

    @Override // defpackage.aoh
    public boolean hasTimeout() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new znh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "timeout_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<znh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (znh.class) {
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

    public static b newBuilder(znh znhVar) {
        return DEFAULT_INSTANCE.o(znhVar);
    }

    public static znh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (znh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static znh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (znh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static znh parseFrom(ui1 ui1Var) throws j18 {
        return (znh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static znh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (znh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static znh parseFrom(byte[] bArr) throws j18 {
        return (znh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static znh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (znh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static znh parseFrom(InputStream inputStream) throws IOException {
        return (znh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static znh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (znh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static znh parseFrom(o42 o42Var) throws IOException {
        return (znh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static znh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (znh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
