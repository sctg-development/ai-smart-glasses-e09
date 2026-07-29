package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class nwa extends nq6<nwa, b> implements owa {
    private static final nwa DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<nwa> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private scg readTime_;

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

    public static final class b extends nq6.b<nwa, b> implements owa {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((nwa) this.b).clearName();
            return this;
        }

        public b clearReadTime() {
            e();
            ((nwa) this.b).clearReadTime();
            return this;
        }

        @Override // defpackage.owa
        public String getName() {
            return ((nwa) this.b).getName();
        }

        @Override // defpackage.owa
        public ui1 getNameBytes() {
            return ((nwa) this.b).getNameBytes();
        }

        @Override // defpackage.owa
        public scg getReadTime() {
            return ((nwa) this.b).getReadTime();
        }

        @Override // defpackage.owa
        public boolean hasReadTime() {
            return ((nwa) this.b).hasReadTime();
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((nwa) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((nwa) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((nwa) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((nwa) this.b).setReadTime(scgVar);
            return this;
        }

        private b() {
            super(nwa.DEFAULT_INSTANCE);
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((nwa) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    static {
        nwa nwaVar = new nwa();
        DEFAULT_INSTANCE = nwaVar;
        nq6.h0(nwa.class, nwaVar);
    }

    private nwa() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -2;
    }

    public static nwa getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.readTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.readTime_ = scgVar;
        } else {
            this.readTime_ = scg.newBuilder(this.readTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static nwa parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (nwa) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static nwa parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (nwa) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<nwa> parser() {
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
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.owa
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.owa
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.owa
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.owa
    public boolean hasReadTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new nwa();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "readTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<nwa> cVar = PARSER;
                if (cVar == null) {
                    synchronized (nwa.class) {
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

    public static b newBuilder(nwa nwaVar) {
        return DEFAULT_INSTANCE.o(nwaVar);
    }

    public static nwa parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nwa) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nwa parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (nwa) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static nwa parseFrom(ui1 ui1Var) throws j18 {
        return (nwa) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static nwa parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (nwa) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static nwa parseFrom(byte[] bArr) throws j18 {
        return (nwa) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static nwa parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (nwa) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static nwa parseFrom(InputStream inputStream) throws IOException {
        return (nwa) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static nwa parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nwa) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nwa parseFrom(o42 o42Var) throws IOException {
        return (nwa) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static nwa parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (nwa) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
