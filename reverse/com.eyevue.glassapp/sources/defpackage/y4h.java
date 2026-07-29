package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class y4h extends nq6<y4h, b> implements z4h {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final y4h DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    public static final int MASK_FIELD_NUMBER = 3;
    private static volatile y0c<y4h> PARSER = null;
    public static final int UPDATE_MASK_FIELD_NUMBER = 2;
    private int bitField0_;
    private spc currentDocument_;
    private qa4 document_;
    private gb4 mask_;
    private gb4 updateMask_;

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

    public static final class b extends nq6.b<y4h, b> implements z4h {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCurrentDocument() {
            e();
            ((y4h) this.b).clearCurrentDocument();
            return this;
        }

        public b clearDocument() {
            e();
            ((y4h) this.b).clearDocument();
            return this;
        }

        public b clearMask() {
            e();
            ((y4h) this.b).clearMask();
            return this;
        }

        public b clearUpdateMask() {
            e();
            ((y4h) this.b).clearUpdateMask();
            return this;
        }

        @Override // defpackage.z4h
        public spc getCurrentDocument() {
            return ((y4h) this.b).getCurrentDocument();
        }

        @Override // defpackage.z4h
        public qa4 getDocument() {
            return ((y4h) this.b).getDocument();
        }

        @Override // defpackage.z4h
        public gb4 getMask() {
            return ((y4h) this.b).getMask();
        }

        @Override // defpackage.z4h
        public gb4 getUpdateMask() {
            return ((y4h) this.b).getUpdateMask();
        }

        @Override // defpackage.z4h
        public boolean hasCurrentDocument() {
            return ((y4h) this.b).hasCurrentDocument();
        }

        @Override // defpackage.z4h
        public boolean hasDocument() {
            return ((y4h) this.b).hasDocument();
        }

        @Override // defpackage.z4h
        public boolean hasMask() {
            return ((y4h) this.b).hasMask();
        }

        @Override // defpackage.z4h
        public boolean hasUpdateMask() {
            return ((y4h) this.b).hasUpdateMask();
        }

        public b mergeCurrentDocument(spc spcVar) {
            e();
            ((y4h) this.b).mergeCurrentDocument(spcVar);
            return this;
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((y4h) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b mergeMask(gb4 gb4Var) {
            e();
            ((y4h) this.b).mergeMask(gb4Var);
            return this;
        }

        public b mergeUpdateMask(gb4 gb4Var) {
            e();
            ((y4h) this.b).mergeUpdateMask(gb4Var);
            return this;
        }

        public b setCurrentDocument(spc spcVar) {
            e();
            ((y4h) this.b).setCurrentDocument(spcVar);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((y4h) this.b).setDocument(qa4Var);
            return this;
        }

        public b setMask(gb4 gb4Var) {
            e();
            ((y4h) this.b).setMask(gb4Var);
            return this;
        }

        public b setUpdateMask(gb4 gb4Var) {
            e();
            ((y4h) this.b).setUpdateMask(gb4Var);
            return this;
        }

        private b() {
            super(y4h.DEFAULT_INSTANCE);
        }

        public b setCurrentDocument(spc.b bVar) {
            e();
            ((y4h) this.b).setCurrentDocument(bVar.build());
            return this;
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((y4h) this.b).setDocument(bVar.build());
            return this;
        }

        public b setMask(gb4.b bVar) {
            e();
            ((y4h) this.b).setMask(bVar.build());
            return this;
        }

        public b setUpdateMask(gb4.b bVar) {
            e();
            ((y4h) this.b).setUpdateMask(bVar.build());
            return this;
        }
    }

    static {
        y4h y4hVar = new y4h();
        DEFAULT_INSTANCE = y4hVar;
        nq6.h0(y4h.class, y4hVar);
    }

    private y4h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrentDocument() {
        this.currentDocument_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMask() {
        this.mask_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateMask() {
        this.updateMask_ = null;
        this.bitField0_ &= -3;
    }

    public static y4h getDefaultInstance() {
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
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocument(qa4 qa4Var) {
        qa4Var.getClass();
        qa4 qa4Var2 = this.document_;
        if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
            this.document_ = qa4Var;
        } else {
            this.document_ = qa4.newBuilder(this.document_).mergeFrom(qa4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMask(gb4 gb4Var) {
        gb4Var.getClass();
        gb4 gb4Var2 = this.mask_;
        if (gb4Var2 == null || gb4Var2 == gb4.getDefaultInstance()) {
            this.mask_ = gb4Var;
        } else {
            this.mask_ = gb4.newBuilder(this.mask_).mergeFrom(gb4Var).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdateMask(gb4 gb4Var) {
        gb4Var.getClass();
        gb4 gb4Var2 = this.updateMask_;
        if (gb4Var2 == null || gb4Var2 == gb4.getDefaultInstance()) {
            this.updateMask_ = gb4Var;
        } else {
            this.updateMask_ = gb4.newBuilder(this.updateMask_).mergeFrom(gb4Var).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static y4h parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (y4h) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static y4h parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (y4h) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<y4h> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentDocument(spc spcVar) {
        spcVar.getClass();
        this.currentDocument_ = spcVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.document_ = qa4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.mask_ = gb4Var;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.updateMask_ = gb4Var;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.z4h
    public spc getCurrentDocument() {
        spc spcVar = this.currentDocument_;
        return spcVar == null ? spc.getDefaultInstance() : spcVar;
    }

    @Override // defpackage.z4h
    public qa4 getDocument() {
        qa4 qa4Var = this.document_;
        return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
    }

    @Override // defpackage.z4h
    public gb4 getMask() {
        gb4 gb4Var = this.mask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.z4h
    public gb4 getUpdateMask() {
        gb4 gb4Var = this.updateMask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.z4h
    public boolean hasCurrentDocument() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.z4h
    public boolean hasDocument() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.z4h
    public boolean hasMask() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.z4h
    public boolean hasUpdateMask() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new y4h();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "document_", "updateMask_", "mask_", "currentDocument_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<y4h> cVar = PARSER;
                if (cVar == null) {
                    synchronized (y4h.class) {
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

    public static b newBuilder(y4h y4hVar) {
        return DEFAULT_INSTANCE.o(y4hVar);
    }

    public static y4h parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (y4h) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static y4h parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (y4h) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static y4h parseFrom(ui1 ui1Var) throws j18 {
        return (y4h) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static y4h parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (y4h) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static y4h parseFrom(byte[] bArr) throws j18 {
        return (y4h) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static y4h parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (y4h) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static y4h parseFrom(InputStream inputStream) throws IOException {
        return (y4h) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static y4h parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (y4h) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static y4h parseFrom(o42 o42Var) throws IOException {
        return (y4h) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static y4h parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (y4h) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
