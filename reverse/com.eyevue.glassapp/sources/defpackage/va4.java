package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class va4 extends nq6<va4, b> implements wa4 {
    private static final va4 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile y0c<va4> PARSER = null;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    public static final int TARGET_IDS_FIELD_NUMBER = 5;
    private int bitField0_;
    private qa4 document_;
    private int targetIdsMemoizedSerializedSize = -1;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private cx7.h targetIds_ = nq6.v();
    private cx7.h removedTargetIds_ = nq6.v();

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

    public static final class b extends nq6.b<va4, b> implements wa4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRemovedTargetIds(Iterable<? extends Integer> iterable) {
            e();
            ((va4) this.b).addAllRemovedTargetIds(iterable);
            return this;
        }

        public b addAllTargetIds(Iterable<? extends Integer> iterable) {
            e();
            ((va4) this.b).addAllTargetIds(iterable);
            return this;
        }

        public b addRemovedTargetIds(int i) {
            e();
            ((va4) this.b).addRemovedTargetIds(i);
            return this;
        }

        public b addTargetIds(int i) {
            e();
            ((va4) this.b).addTargetIds(i);
            return this;
        }

        public b clearDocument() {
            e();
            ((va4) this.b).clearDocument();
            return this;
        }

        public b clearRemovedTargetIds() {
            e();
            ((va4) this.b).clearRemovedTargetIds();
            return this;
        }

        public b clearTargetIds() {
            e();
            ((va4) this.b).clearTargetIds();
            return this;
        }

        @Override // defpackage.wa4
        public qa4 getDocument() {
            return ((va4) this.b).getDocument();
        }

        @Override // defpackage.wa4
        public int getRemovedTargetIds(int i) {
            return ((va4) this.b).getRemovedTargetIds(i);
        }

        @Override // defpackage.wa4
        public int getRemovedTargetIdsCount() {
            return ((va4) this.b).getRemovedTargetIdsCount();
        }

        @Override // defpackage.wa4
        public List<Integer> getRemovedTargetIdsList() {
            return Collections.unmodifiableList(((va4) this.b).getRemovedTargetIdsList());
        }

        @Override // defpackage.wa4
        public int getTargetIds(int i) {
            return ((va4) this.b).getTargetIds(i);
        }

        @Override // defpackage.wa4
        public int getTargetIdsCount() {
            return ((va4) this.b).getTargetIdsCount();
        }

        @Override // defpackage.wa4
        public List<Integer> getTargetIdsList() {
            return Collections.unmodifiableList(((va4) this.b).getTargetIdsList());
        }

        @Override // defpackage.wa4
        public boolean hasDocument() {
            return ((va4) this.b).hasDocument();
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((va4) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((va4) this.b).setDocument(qa4Var);
            return this;
        }

        public b setRemovedTargetIds(int i, int i2) {
            e();
            ((va4) this.b).setRemovedTargetIds(i, i2);
            return this;
        }

        public b setTargetIds(int i, int i2) {
            e();
            ((va4) this.b).setTargetIds(i, i2);
            return this;
        }

        private b() {
            super(va4.DEFAULT_INSTANCE);
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((va4) this.b).setDocument(bVar.build());
            return this;
        }
    }

    static {
        va4 va4Var = new va4();
        DEFAULT_INSTANCE = va4Var;
        nq6.h0(va4.class, va4Var);
    }

    private va4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRemovedTargetIds(Iterable<? extends Integer> iterable) {
        ensureRemovedTargetIdsIsMutable();
        e3.b(iterable, this.removedTargetIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTargetIds(Iterable<? extends Integer> iterable) {
        ensureTargetIdsIsMutable();
        e3.b(iterable, this.targetIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRemovedTargetIds(int i) {
        ensureRemovedTargetIdsIsMutable();
        this.removedTargetIds_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTargetIds(int i) {
        ensureTargetIdsIsMutable();
        this.targetIds_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemovedTargetIds() {
        this.removedTargetIds_ = nq6.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetIds() {
        this.targetIds_ = nq6.v();
    }

    private void ensureRemovedTargetIdsIsMutable() {
        cx7.h hVar = this.removedTargetIds_;
        if (hVar.isModifiable()) {
            return;
        }
        this.removedTargetIds_ = nq6.N(hVar);
    }

    private void ensureTargetIdsIsMutable() {
        cx7.h hVar = this.targetIds_;
        if (hVar.isModifiable()) {
            return;
        }
        this.targetIds_ = nq6.N(hVar);
    }

    public static va4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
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

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static va4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (va4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static va4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (va4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<va4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.document_ = qa4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemovedTargetIds(int i, int i2) {
        ensureRemovedTargetIdsIsMutable();
        this.removedTargetIds_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetIds(int i, int i2) {
        ensureTargetIdsIsMutable();
        this.targetIds_.setInt(i, i2);
    }

    @Override // defpackage.wa4
    public qa4 getDocument() {
        qa4 qa4Var = this.document_;
        return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
    }

    @Override // defpackage.wa4
    public int getRemovedTargetIds(int i) {
        return this.removedTargetIds_.getInt(i);
    }

    @Override // defpackage.wa4
    public int getRemovedTargetIdsCount() {
        return this.removedTargetIds_.size();
    }

    @Override // defpackage.wa4
    public List<Integer> getRemovedTargetIdsList() {
        return this.removedTargetIds_;
    }

    @Override // defpackage.wa4
    public int getTargetIds(int i) {
        return this.targetIds_.getInt(i);
    }

    @Override // defpackage.wa4
    public int getTargetIdsCount() {
        return this.targetIds_.size();
    }

    @Override // defpackage.wa4
    public List<Integer> getTargetIdsList() {
        return this.targetIds_;
    }

    @Override // defpackage.wa4
    public boolean hasDocument() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new va4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0005'\u0006'", new Object[]{"bitField0_", "document_", "targetIds_", "removedTargetIds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<va4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (va4.class) {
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

    public static b newBuilder(va4 va4Var) {
        return DEFAULT_INSTANCE.o(va4Var);
    }

    public static va4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (va4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static va4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (va4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static va4 parseFrom(ui1 ui1Var) throws j18 {
        return (va4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static va4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (va4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static va4 parseFrom(byte[] bArr) throws j18 {
        return (va4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static va4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (va4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static va4 parseFrom(InputStream inputStream) throws IOException {
        return (va4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static va4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (va4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static va4 parseFrom(o42 o42Var) throws IOException {
        return (va4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static va4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (va4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
