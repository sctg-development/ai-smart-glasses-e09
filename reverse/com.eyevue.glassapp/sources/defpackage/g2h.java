package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class g2h extends nq6<g2h, b> implements h2h {
    private static final g2h DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<g2h> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private scg version_;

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

    public static final class b extends nq6.b<g2h, b> implements h2h {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((g2h) this.b).clearName();
            return this;
        }

        public b clearVersion() {
            e();
            ((g2h) this.b).clearVersion();
            return this;
        }

        @Override // defpackage.h2h
        public String getName() {
            return ((g2h) this.b).getName();
        }

        @Override // defpackage.h2h
        public ui1 getNameBytes() {
            return ((g2h) this.b).getNameBytes();
        }

        @Override // defpackage.h2h
        public scg getVersion() {
            return ((g2h) this.b).getVersion();
        }

        @Override // defpackage.h2h
        public boolean hasVersion() {
            return ((g2h) this.b).hasVersion();
        }

        public b mergeVersion(scg scgVar) {
            e();
            ((g2h) this.b).mergeVersion(scgVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((g2h) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((g2h) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setVersion(scg scgVar) {
            e();
            ((g2h) this.b).setVersion(scgVar);
            return this;
        }

        private b() {
            super(g2h.DEFAULT_INSTANCE);
        }

        public b setVersion(scg.b bVar) {
            e();
            ((g2h) this.b).setVersion(bVar.build());
            return this;
        }
    }

    static {
        g2h g2hVar = new g2h();
        DEFAULT_INSTANCE = g2hVar;
        nq6.h0(g2h.class, g2hVar);
    }

    private g2h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = null;
        this.bitField0_ &= -2;
    }

    public static g2h getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeVersion(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.version_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.version_ = scgVar;
        } else {
            this.version_ = scg.newBuilder(this.version_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static g2h parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (g2h) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static g2h parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (g2h) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<g2h> parser() {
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
    public void setVersion(scg scgVar) {
        scgVar.getClass();
        this.version_ = scgVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.h2h
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.h2h
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.h2h
    public scg getVersion() {
        scg scgVar = this.version_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.h2h
    public boolean hasVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new g2h();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<g2h> cVar = PARSER;
                if (cVar == null) {
                    synchronized (g2h.class) {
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

    public static b newBuilder(g2h g2hVar) {
        return DEFAULT_INSTANCE.o(g2hVar);
    }

    public static g2h parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (g2h) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static g2h parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (g2h) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static g2h parseFrom(ui1 ui1Var) throws j18 {
        return (g2h) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static g2h parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (g2h) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static g2h parseFrom(byte[] bArr) throws j18 {
        return (g2h) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static g2h parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (g2h) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static g2h parseFrom(InputStream inputStream) throws IOException {
        return (g2h) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static g2h parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (g2h) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static g2h parseFrom(o42 o42Var) throws IOException {
        return (g2h) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static g2h parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (g2h) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
