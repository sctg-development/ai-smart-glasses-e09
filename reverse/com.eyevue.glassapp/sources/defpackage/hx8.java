package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class hx8 extends nq6<hx8, b> implements ix8 {
    private static final hx8 DEFAULT_INSTANCE;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile y0c<hx8> PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_ = 0;
    private Object responseType_;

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

    public static final class b extends nq6.b<hx8, b> implements ix8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocumentChange() {
            e();
            ((hx8) this.b).clearDocumentChange();
            return this;
        }

        public b clearDocumentDelete() {
            e();
            ((hx8) this.b).clearDocumentDelete();
            return this;
        }

        public b clearDocumentRemove() {
            e();
            ((hx8) this.b).clearDocumentRemove();
            return this;
        }

        public b clearFilter() {
            e();
            ((hx8) this.b).clearFilter();
            return this;
        }

        public b clearResponseType() {
            e();
            ((hx8) this.b).clearResponseType();
            return this;
        }

        public b clearTargetChange() {
            e();
            ((hx8) this.b).clearTargetChange();
            return this;
        }

        @Override // defpackage.ix8
        public va4 getDocumentChange() {
            return ((hx8) this.b).getDocumentChange();
        }

        @Override // defpackage.ix8
        public ab4 getDocumentDelete() {
            return ((hx8) this.b).getDocumentDelete();
        }

        @Override // defpackage.ix8
        public yb4 getDocumentRemove() {
            return ((hx8) this.b).getDocumentRemove();
        }

        @Override // defpackage.ix8
        public f15 getFilter() {
            return ((hx8) this.b).getFilter();
        }

        @Override // defpackage.ix8
        public c getResponseTypeCase() {
            return ((hx8) this.b).getResponseTypeCase();
        }

        @Override // defpackage.ix8
        public txf getTargetChange() {
            return ((hx8) this.b).getTargetChange();
        }

        @Override // defpackage.ix8
        public boolean hasDocumentChange() {
            return ((hx8) this.b).hasDocumentChange();
        }

        @Override // defpackage.ix8
        public boolean hasDocumentDelete() {
            return ((hx8) this.b).hasDocumentDelete();
        }

        @Override // defpackage.ix8
        public boolean hasDocumentRemove() {
            return ((hx8) this.b).hasDocumentRemove();
        }

        @Override // defpackage.ix8
        public boolean hasFilter() {
            return ((hx8) this.b).hasFilter();
        }

        @Override // defpackage.ix8
        public boolean hasTargetChange() {
            return ((hx8) this.b).hasTargetChange();
        }

        public b mergeDocumentChange(va4 va4Var) {
            e();
            ((hx8) this.b).mergeDocumentChange(va4Var);
            return this;
        }

        public b mergeDocumentDelete(ab4 ab4Var) {
            e();
            ((hx8) this.b).mergeDocumentDelete(ab4Var);
            return this;
        }

        public b mergeDocumentRemove(yb4 yb4Var) {
            e();
            ((hx8) this.b).mergeDocumentRemove(yb4Var);
            return this;
        }

        public b mergeFilter(f15 f15Var) {
            e();
            ((hx8) this.b).mergeFilter(f15Var);
            return this;
        }

        public b mergeTargetChange(txf txfVar) {
            e();
            ((hx8) this.b).mergeTargetChange(txfVar);
            return this;
        }

        public b setDocumentChange(va4 va4Var) {
            e();
            ((hx8) this.b).setDocumentChange(va4Var);
            return this;
        }

        public b setDocumentDelete(ab4 ab4Var) {
            e();
            ((hx8) this.b).setDocumentDelete(ab4Var);
            return this;
        }

        public b setDocumentRemove(yb4 yb4Var) {
            e();
            ((hx8) this.b).setDocumentRemove(yb4Var);
            return this;
        }

        public b setFilter(f15 f15Var) {
            e();
            ((hx8) this.b).setFilter(f15Var);
            return this;
        }

        public b setTargetChange(txf txfVar) {
            e();
            ((hx8) this.b).setTargetChange(txfVar);
            return this;
        }

        private b() {
            super(hx8.DEFAULT_INSTANCE);
        }

        public b setDocumentChange(va4.b bVar) {
            e();
            ((hx8) this.b).setDocumentChange(bVar.build());
            return this;
        }

        public b setDocumentDelete(ab4.b bVar) {
            e();
            ((hx8) this.b).setDocumentDelete(bVar.build());
            return this;
        }

        public b setDocumentRemove(yb4.b bVar) {
            e();
            ((hx8) this.b).setDocumentRemove(bVar.build());
            return this;
        }

        public b setFilter(f15.b bVar) {
            e();
            ((hx8) this.b).setFilter(bVar.build());
            return this;
        }

        public b setTargetChange(txf.b bVar) {
            e();
            ((hx8) this.b).setTargetChange(bVar.build());
            return this;
        }
    }

    public enum c {
        TARGET_CHANGE(2),
        DOCUMENT_CHANGE(3),
        DOCUMENT_DELETE(4),
        DOCUMENT_REMOVE(6),
        FILTER(5),
        RESPONSETYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return RESPONSETYPE_NOT_SET;
            }
            if (i == 2) {
                return TARGET_CHANGE;
            }
            if (i == 3) {
                return DOCUMENT_CHANGE;
            }
            if (i == 4) {
                return DOCUMENT_DELETE;
            }
            if (i == 5) {
                return FILTER;
            }
            if (i != 6) {
                return null;
            }
            return DOCUMENT_REMOVE;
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
        hx8 hx8Var = new hx8();
        DEFAULT_INSTANCE = hx8Var;
        nq6.h0(hx8.class, hx8Var);
    }

    private hx8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentChange() {
        if (this.responseTypeCase_ == 3) {
            this.responseTypeCase_ = 0;
            this.responseType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentDelete() {
        if (this.responseTypeCase_ == 4) {
            this.responseTypeCase_ = 0;
            this.responseType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentRemove() {
        if (this.responseTypeCase_ == 6) {
            this.responseTypeCase_ = 0;
            this.responseType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFilter() {
        if (this.responseTypeCase_ == 5) {
            this.responseTypeCase_ = 0;
            this.responseType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseType() {
        this.responseTypeCase_ = 0;
        this.responseType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetChange() {
        if (this.responseTypeCase_ == 2) {
            this.responseTypeCase_ = 0;
            this.responseType_ = null;
        }
    }

    public static hx8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocumentChange(va4 va4Var) {
        va4Var.getClass();
        if (this.responseTypeCase_ != 3 || this.responseType_ == va4.getDefaultInstance()) {
            this.responseType_ = va4Var;
        } else {
            this.responseType_ = va4.newBuilder((va4) this.responseType_).mergeFrom(va4Var).buildPartial();
        }
        this.responseTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocumentDelete(ab4 ab4Var) {
        ab4Var.getClass();
        if (this.responseTypeCase_ != 4 || this.responseType_ == ab4.getDefaultInstance()) {
            this.responseType_ = ab4Var;
        } else {
            this.responseType_ = ab4.newBuilder((ab4) this.responseType_).mergeFrom(ab4Var).buildPartial();
        }
        this.responseTypeCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocumentRemove(yb4 yb4Var) {
        yb4Var.getClass();
        if (this.responseTypeCase_ != 6 || this.responseType_ == yb4.getDefaultInstance()) {
            this.responseType_ = yb4Var;
        } else {
            this.responseType_ = yb4.newBuilder((yb4) this.responseType_).mergeFrom(yb4Var).buildPartial();
        }
        this.responseTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFilter(f15 f15Var) {
        f15Var.getClass();
        if (this.responseTypeCase_ != 5 || this.responseType_ == f15.getDefaultInstance()) {
            this.responseType_ = f15Var;
        } else {
            this.responseType_ = f15.newBuilder((f15) this.responseType_).mergeFrom(f15Var).buildPartial();
        }
        this.responseTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTargetChange(txf txfVar) {
        txfVar.getClass();
        if (this.responseTypeCase_ != 2 || this.responseType_ == txf.getDefaultInstance()) {
            this.responseType_ = txfVar;
        } else {
            this.responseType_ = txf.newBuilder((txf) this.responseType_).mergeFrom(txfVar).buildPartial();
        }
        this.responseTypeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static hx8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hx8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hx8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hx8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hx8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentChange(va4 va4Var) {
        va4Var.getClass();
        this.responseType_ = va4Var;
        this.responseTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentDelete(ab4 ab4Var) {
        ab4Var.getClass();
        this.responseType_ = ab4Var;
        this.responseTypeCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentRemove(yb4 yb4Var) {
        yb4Var.getClass();
        this.responseType_ = yb4Var;
        this.responseTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilter(f15 f15Var) {
        f15Var.getClass();
        this.responseType_ = f15Var;
        this.responseTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetChange(txf txfVar) {
        txfVar.getClass();
        this.responseType_ = txfVar;
        this.responseTypeCase_ = 2;
    }

    @Override // defpackage.ix8
    public va4 getDocumentChange() {
        return this.responseTypeCase_ == 3 ? (va4) this.responseType_ : va4.getDefaultInstance();
    }

    @Override // defpackage.ix8
    public ab4 getDocumentDelete() {
        return this.responseTypeCase_ == 4 ? (ab4) this.responseType_ : ab4.getDefaultInstance();
    }

    @Override // defpackage.ix8
    public yb4 getDocumentRemove() {
        return this.responseTypeCase_ == 6 ? (yb4) this.responseType_ : yb4.getDefaultInstance();
    }

    @Override // defpackage.ix8
    public f15 getFilter() {
        return this.responseTypeCase_ == 5 ? (f15) this.responseType_ : f15.getDefaultInstance();
    }

    @Override // defpackage.ix8
    public c getResponseTypeCase() {
        return c.forNumber(this.responseTypeCase_);
    }

    @Override // defpackage.ix8
    public txf getTargetChange() {
        return this.responseTypeCase_ == 2 ? (txf) this.responseType_ : txf.getDefaultInstance();
    }

    @Override // defpackage.ix8
    public boolean hasDocumentChange() {
        return this.responseTypeCase_ == 3;
    }

    @Override // defpackage.ix8
    public boolean hasDocumentDelete() {
        return this.responseTypeCase_ == 4;
    }

    @Override // defpackage.ix8
    public boolean hasDocumentRemove() {
        return this.responseTypeCase_ == 6;
    }

    @Override // defpackage.ix8
    public boolean hasFilter() {
        return this.responseTypeCase_ == 5;
    }

    @Override // defpackage.ix8
    public boolean hasTargetChange() {
        return this.responseTypeCase_ == 2;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hx8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", txf.class, va4.class, ab4.class, f15.class, yb4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hx8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hx8.class) {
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

    public static b newBuilder(hx8 hx8Var) {
        return DEFAULT_INSTANCE.o(hx8Var);
    }

    public static hx8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hx8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hx8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hx8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hx8 parseFrom(ui1 ui1Var) throws j18 {
        return (hx8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static hx8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hx8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hx8 parseFrom(byte[] bArr) throws j18 {
        return (hx8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hx8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hx8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hx8 parseFrom(InputStream inputStream) throws IOException {
        return (hx8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hx8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hx8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hx8 parseFrom(o42 o42Var) throws IOException {
        return (hx8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hx8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hx8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
