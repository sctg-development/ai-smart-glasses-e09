package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class by3 extends nq6<by3, b> implements cy3 {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 2;
    private static final by3 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<by3> PARSER;
    private int bitField0_;
    private spc currentDocument_;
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

    public static final class b extends nq6.b<by3, b> implements cy3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCurrentDocument() {
            e();
            ((by3) this.b).clearCurrentDocument();
            return this;
        }

        public b clearName() {
            e();
            ((by3) this.b).clearName();
            return this;
        }

        @Override // defpackage.cy3
        public spc getCurrentDocument() {
            return ((by3) this.b).getCurrentDocument();
        }

        @Override // defpackage.cy3
        public String getName() {
            return ((by3) this.b).getName();
        }

        @Override // defpackage.cy3
        public ui1 getNameBytes() {
            return ((by3) this.b).getNameBytes();
        }

        @Override // defpackage.cy3
        public boolean hasCurrentDocument() {
            return ((by3) this.b).hasCurrentDocument();
        }

        public b mergeCurrentDocument(spc spcVar) {
            e();
            ((by3) this.b).mergeCurrentDocument(spcVar);
            return this;
        }

        public b setCurrentDocument(spc spcVar) {
            e();
            ((by3) this.b).setCurrentDocument(spcVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((by3) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((by3) this.b).setNameBytes(ui1Var);
            return this;
        }

        private b() {
            super(by3.DEFAULT_INSTANCE);
        }

        public b setCurrentDocument(spc.b bVar) {
            e();
            ((by3) this.b).setCurrentDocument(bVar.build());
            return this;
        }
    }

    static {
        by3 by3Var = new by3();
        DEFAULT_INSTANCE = by3Var;
        nq6.h0(by3.class, by3Var);
    }

    private by3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrentDocument() {
        this.currentDocument_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    public static by3 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCurrentDocument(spc spcVar) {
        spcVar.getClass();
        spc spcVar2 = this.currentDocument_;
        if (spcVar2 == null || spcVar2 == spc.getDefaultInstance()) {
            this.currentDocument_ = spcVar;
        } else {
            this.currentDocument_ = spc.newBuilder(this.currentDocument_).mergeFrom(spcVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static by3 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (by3) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static by3 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (by3) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<by3> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentDocument(spc spcVar) {
        spcVar.getClass();
        this.currentDocument_ = spcVar;
        this.bitField0_ |= 1;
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

    @Override // defpackage.cy3
    public spc getCurrentDocument() {
        spc spcVar = this.currentDocument_;
        return spcVar == null ? spc.getDefaultInstance() : spcVar;
    }

    @Override // defpackage.cy3
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.cy3
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.cy3
    public boolean hasCurrentDocument() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new by3();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "currentDocument_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<by3> cVar = PARSER;
                if (cVar == null) {
                    synchronized (by3.class) {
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

    public static b newBuilder(by3 by3Var) {
        return DEFAULT_INSTANCE.o(by3Var);
    }

    public static by3 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (by3) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static by3 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (by3) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static by3 parseFrom(ui1 ui1Var) throws j18 {
        return (by3) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static by3 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (by3) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static by3 parseFrom(byte[] bArr) throws j18 {
        return (by3) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static by3 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (by3) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static by3 parseFrom(InputStream inputStream) throws IOException {
        return (by3) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static by3 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (by3) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static by3 parseFrom(o42 o42Var) throws IOException {
        return (by3) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static by3 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (by3) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
