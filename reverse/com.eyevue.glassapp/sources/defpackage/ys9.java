package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ys9 extends nq6<ys9, b> implements zs9 {
    private static final ys9 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile y0c<ys9> PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_ = 0;
    private Object documentType_;
    private boolean hasCommittedMutations_;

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

    public static final class b extends nq6.b<ys9, b> implements zs9 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocument() {
            e();
            ((ys9) this.b).clearDocument();
            return this;
        }

        public b clearDocumentType() {
            e();
            ((ys9) this.b).clearDocumentType();
            return this;
        }

        public b clearHasCommittedMutations() {
            e();
            ((ys9) this.b).clearHasCommittedMutations();
            return this;
        }

        public b clearNoDocument() {
            e();
            ((ys9) this.b).clearNoDocument();
            return this;
        }

        public b clearUnknownDocument() {
            e();
            ((ys9) this.b).clearUnknownDocument();
            return this;
        }

        @Override // defpackage.zs9
        public qa4 getDocument() {
            return ((ys9) this.b).getDocument();
        }

        @Override // defpackage.zs9
        public c getDocumentTypeCase() {
            return ((ys9) this.b).getDocumentTypeCase();
        }

        @Override // defpackage.zs9
        public boolean getHasCommittedMutations() {
            return ((ys9) this.b).getHasCommittedMutations();
        }

        @Override // defpackage.zs9
        public nwa getNoDocument() {
            return ((ys9) this.b).getNoDocument();
        }

        @Override // defpackage.zs9
        public g2h getUnknownDocument() {
            return ((ys9) this.b).getUnknownDocument();
        }

        @Override // defpackage.zs9
        public boolean hasDocument() {
            return ((ys9) this.b).hasDocument();
        }

        @Override // defpackage.zs9
        public boolean hasNoDocument() {
            return ((ys9) this.b).hasNoDocument();
        }

        @Override // defpackage.zs9
        public boolean hasUnknownDocument() {
            return ((ys9) this.b).hasUnknownDocument();
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((ys9) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b mergeNoDocument(nwa nwaVar) {
            e();
            ((ys9) this.b).mergeNoDocument(nwaVar);
            return this;
        }

        public b mergeUnknownDocument(g2h g2hVar) {
            e();
            ((ys9) this.b).mergeUnknownDocument(g2hVar);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((ys9) this.b).setDocument(qa4Var);
            return this;
        }

        public b setHasCommittedMutations(boolean z) {
            e();
            ((ys9) this.b).setHasCommittedMutations(z);
            return this;
        }

        public b setNoDocument(nwa nwaVar) {
            e();
            ((ys9) this.b).setNoDocument(nwaVar);
            return this;
        }

        public b setUnknownDocument(g2h g2hVar) {
            e();
            ((ys9) this.b).setUnknownDocument(g2hVar);
            return this;
        }

        private b() {
            super(ys9.DEFAULT_INSTANCE);
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((ys9) this.b).setDocument(bVar.build());
            return this;
        }

        public b setNoDocument(nwa.b bVar) {
            e();
            ((ys9) this.b).setNoDocument(bVar.build());
            return this;
        }

        public b setUnknownDocument(g2h.b bVar) {
            e();
            ((ys9) this.b).setUnknownDocument(bVar.build());
            return this;
        }
    }

    public enum c {
        NO_DOCUMENT(1),
        DOCUMENT(2),
        UNKNOWN_DOCUMENT(3),
        DOCUMENTTYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return DOCUMENTTYPE_NOT_SET;
            }
            if (i == 1) {
                return NO_DOCUMENT;
            }
            if (i == 2) {
                return DOCUMENT;
            }
            if (i != 3) {
                return null;
            }
            return UNKNOWN_DOCUMENT;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        ys9 ys9Var = new ys9();
        DEFAULT_INSTANCE = ys9Var;
        nq6.h0(ys9.class, ys9Var);
    }

    private ys9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        if (this.documentTypeCase_ == 2) {
            this.documentTypeCase_ = 0;
            this.documentType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentType() {
        this.documentTypeCase_ = 0;
        this.documentType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHasCommittedMutations() {
        this.hasCommittedMutations_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNoDocument() {
        if (this.documentTypeCase_ == 1) {
            this.documentTypeCase_ = 0;
            this.documentType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnknownDocument() {
        if (this.documentTypeCase_ == 3) {
            this.documentTypeCase_ = 0;
            this.documentType_ = null;
        }
    }

    public static ys9 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocument(qa4 qa4Var) {
        qa4Var.getClass();
        if (this.documentTypeCase_ != 2 || this.documentType_ == qa4.getDefaultInstance()) {
            this.documentType_ = qa4Var;
        } else {
            this.documentType_ = qa4.newBuilder((qa4) this.documentType_).mergeFrom(qa4Var).buildPartial();
        }
        this.documentTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNoDocument(nwa nwaVar) {
        nwaVar.getClass();
        if (this.documentTypeCase_ != 1 || this.documentType_ == nwa.getDefaultInstance()) {
            this.documentType_ = nwaVar;
        } else {
            this.documentType_ = nwa.newBuilder((nwa) this.documentType_).mergeFrom(nwaVar).buildPartial();
        }
        this.documentTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUnknownDocument(g2h g2hVar) {
        g2hVar.getClass();
        if (this.documentTypeCase_ != 3 || this.documentType_ == g2h.getDefaultInstance()) {
            this.documentType_ = g2hVar;
        } else {
            this.documentType_ = g2h.newBuilder((g2h) this.documentType_).mergeFrom(g2hVar).buildPartial();
        }
        this.documentTypeCase_ = 3;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ys9 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ys9) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ys9 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ys9) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ys9> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.documentType_ = qa4Var;
        this.documentTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasCommittedMutations(boolean z) {
        this.hasCommittedMutations_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoDocument(nwa nwaVar) {
        nwaVar.getClass();
        this.documentType_ = nwaVar;
        this.documentTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnknownDocument(g2h g2hVar) {
        g2hVar.getClass();
        this.documentType_ = g2hVar;
        this.documentTypeCase_ = 3;
    }

    @Override // defpackage.zs9
    public qa4 getDocument() {
        return this.documentTypeCase_ == 2 ? (qa4) this.documentType_ : qa4.getDefaultInstance();
    }

    @Override // defpackage.zs9
    public c getDocumentTypeCase() {
        return c.forNumber(this.documentTypeCase_);
    }

    @Override // defpackage.zs9
    public boolean getHasCommittedMutations() {
        return this.hasCommittedMutations_;
    }

    @Override // defpackage.zs9
    public nwa getNoDocument() {
        return this.documentTypeCase_ == 1 ? (nwa) this.documentType_ : nwa.getDefaultInstance();
    }

    @Override // defpackage.zs9
    public g2h getUnknownDocument() {
        return this.documentTypeCase_ == 3 ? (g2h) this.documentType_ : g2h.getDefaultInstance();
    }

    @Override // defpackage.zs9
    public boolean hasDocument() {
        return this.documentTypeCase_ == 2;
    }

    @Override // defpackage.zs9
    public boolean hasNoDocument() {
        return this.documentTypeCase_ == 1;
    }

    @Override // defpackage.zs9
    public boolean hasUnknownDocument() {
        return this.documentTypeCase_ == 3;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ys9();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", nwa.class, qa4.class, g2h.class, "hasCommittedMutations_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ys9> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ys9.class) {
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

    public static b newBuilder(ys9 ys9Var) {
        return DEFAULT_INSTANCE.o(ys9Var);
    }

    public static ys9 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ys9) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ys9 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ys9) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ys9 parseFrom(ui1 ui1Var) throws j18 {
        return (ys9) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ys9 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ys9) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ys9 parseFrom(byte[] bArr) throws j18 {
        return (ys9) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ys9 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ys9) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ys9 parseFrom(InputStream inputStream) throws IOException {
        return (ys9) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ys9 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ys9) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ys9 parseFrom(o42 o42Var) throws IOException {
        return (ys9) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ys9 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ys9) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
