package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zyh extends nq6<zyh, b> implements fzh {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final zyh DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile y0c<zyh> PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private spc currentDocument_;
    private Object operation_;
    private gb4 updateMask_;
    private int operationCase_ = 0;
    private cx7.k<cc4.c> updateTransforms_ = nq6.x();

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

    public static final class b extends nq6.b<zyh, b> implements fzh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllUpdateTransforms(Iterable<? extends cc4.c> iterable) {
            e();
            ((zyh) this.b).addAllUpdateTransforms(iterable);
            return this;
        }

        public b addUpdateTransforms(cc4.c cVar) {
            e();
            ((zyh) this.b).addUpdateTransforms(cVar);
            return this;
        }

        public b clearCurrentDocument() {
            e();
            ((zyh) this.b).clearCurrentDocument();
            return this;
        }

        public b clearDelete() {
            e();
            ((zyh) this.b).clearDelete();
            return this;
        }

        public b clearOperation() {
            e();
            ((zyh) this.b).clearOperation();
            return this;
        }

        public b clearTransform() {
            e();
            ((zyh) this.b).clearTransform();
            return this;
        }

        public b clearUpdate() {
            e();
            ((zyh) this.b).clearUpdate();
            return this;
        }

        public b clearUpdateMask() {
            e();
            ((zyh) this.b).clearUpdateMask();
            return this;
        }

        public b clearUpdateTransforms() {
            e();
            ((zyh) this.b).clearUpdateTransforms();
            return this;
        }

        public b clearVerify() {
            e();
            ((zyh) this.b).clearVerify();
            return this;
        }

        @Override // defpackage.fzh
        public spc getCurrentDocument() {
            return ((zyh) this.b).getCurrentDocument();
        }

        @Override // defpackage.fzh
        public String getDelete() {
            return ((zyh) this.b).getDelete();
        }

        @Override // defpackage.fzh
        public ui1 getDeleteBytes() {
            return ((zyh) this.b).getDeleteBytes();
        }

        @Override // defpackage.fzh
        public c getOperationCase() {
            return ((zyh) this.b).getOperationCase();
        }

        @Override // defpackage.fzh
        public cc4 getTransform() {
            return ((zyh) this.b).getTransform();
        }

        @Override // defpackage.fzh
        public qa4 getUpdate() {
            return ((zyh) this.b).getUpdate();
        }

        @Override // defpackage.fzh
        public gb4 getUpdateMask() {
            return ((zyh) this.b).getUpdateMask();
        }

        @Override // defpackage.fzh
        public cc4.c getUpdateTransforms(int i) {
            return ((zyh) this.b).getUpdateTransforms(i);
        }

        @Override // defpackage.fzh
        public int getUpdateTransformsCount() {
            return ((zyh) this.b).getUpdateTransformsCount();
        }

        @Override // defpackage.fzh
        public List<cc4.c> getUpdateTransformsList() {
            return Collections.unmodifiableList(((zyh) this.b).getUpdateTransformsList());
        }

        @Override // defpackage.fzh
        public String getVerify() {
            return ((zyh) this.b).getVerify();
        }

        @Override // defpackage.fzh
        public ui1 getVerifyBytes() {
            return ((zyh) this.b).getVerifyBytes();
        }

        @Override // defpackage.fzh
        public boolean hasCurrentDocument() {
            return ((zyh) this.b).hasCurrentDocument();
        }

        @Override // defpackage.fzh
        public boolean hasDelete() {
            return ((zyh) this.b).hasDelete();
        }

        @Override // defpackage.fzh
        public boolean hasTransform() {
            return ((zyh) this.b).hasTransform();
        }

        @Override // defpackage.fzh
        public boolean hasUpdate() {
            return ((zyh) this.b).hasUpdate();
        }

        @Override // defpackage.fzh
        public boolean hasUpdateMask() {
            return ((zyh) this.b).hasUpdateMask();
        }

        @Override // defpackage.fzh
        public boolean hasVerify() {
            return ((zyh) this.b).hasVerify();
        }

        public b mergeCurrentDocument(spc spcVar) {
            e();
            ((zyh) this.b).mergeCurrentDocument(spcVar);
            return this;
        }

        public b mergeTransform(cc4 cc4Var) {
            e();
            ((zyh) this.b).mergeTransform(cc4Var);
            return this;
        }

        public b mergeUpdate(qa4 qa4Var) {
            e();
            ((zyh) this.b).mergeUpdate(qa4Var);
            return this;
        }

        public b mergeUpdateMask(gb4 gb4Var) {
            e();
            ((zyh) this.b).mergeUpdateMask(gb4Var);
            return this;
        }

        public b removeUpdateTransforms(int i) {
            e();
            ((zyh) this.b).removeUpdateTransforms(i);
            return this;
        }

        public b setCurrentDocument(spc spcVar) {
            e();
            ((zyh) this.b).setCurrentDocument(spcVar);
            return this;
        }

        public b setDelete(String str) {
            e();
            ((zyh) this.b).setDelete(str);
            return this;
        }

        public b setDeleteBytes(ui1 ui1Var) {
            e();
            ((zyh) this.b).setDeleteBytes(ui1Var);
            return this;
        }

        public b setTransform(cc4 cc4Var) {
            e();
            ((zyh) this.b).setTransform(cc4Var);
            return this;
        }

        public b setUpdate(qa4 qa4Var) {
            e();
            ((zyh) this.b).setUpdate(qa4Var);
            return this;
        }

        public b setUpdateMask(gb4 gb4Var) {
            e();
            ((zyh) this.b).setUpdateMask(gb4Var);
            return this;
        }

        public b setUpdateTransforms(int i, cc4.c cVar) {
            e();
            ((zyh) this.b).setUpdateTransforms(i, cVar);
            return this;
        }

        public b setVerify(String str) {
            e();
            ((zyh) this.b).setVerify(str);
            return this;
        }

        public b setVerifyBytes(ui1 ui1Var) {
            e();
            ((zyh) this.b).setVerifyBytes(ui1Var);
            return this;
        }

        private b() {
            super(zyh.DEFAULT_INSTANCE);
        }

        public b addUpdateTransforms(int i, cc4.c cVar) {
            e();
            ((zyh) this.b).addUpdateTransforms(i, cVar);
            return this;
        }

        public b setCurrentDocument(spc.b bVar) {
            e();
            ((zyh) this.b).setCurrentDocument(bVar.build());
            return this;
        }

        public b setTransform(cc4.b bVar) {
            e();
            ((zyh) this.b).setTransform(bVar.build());
            return this;
        }

        public b setUpdate(qa4.b bVar) {
            e();
            ((zyh) this.b).setUpdate(bVar.build());
            return this;
        }

        public b setUpdateMask(gb4.b bVar) {
            e();
            ((zyh) this.b).setUpdateMask(bVar.build());
            return this;
        }

        public b setUpdateTransforms(int i, cc4.c.a aVar) {
            e();
            ((zyh) this.b).setUpdateTransforms(i, aVar.build());
            return this;
        }

        public b addUpdateTransforms(cc4.c.a aVar) {
            e();
            ((zyh) this.b).addUpdateTransforms(aVar.build());
            return this;
        }

        public b addUpdateTransforms(int i, cc4.c.a aVar) {
            e();
            ((zyh) this.b).addUpdateTransforms(i, aVar.build());
            return this;
        }
    }

    public enum c {
        UPDATE(1),
        DELETE(2),
        VERIFY(5),
        TRANSFORM(6),
        OPERATION_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return OPERATION_NOT_SET;
            }
            if (i == 1) {
                return UPDATE;
            }
            if (i == 2) {
                return DELETE;
            }
            if (i == 5) {
                return VERIFY;
            }
            if (i != 6) {
                return null;
            }
            return TRANSFORM;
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
        zyh zyhVar = new zyh();
        DEFAULT_INSTANCE = zyhVar;
        nq6.h0(zyh.class, zyhVar);
    }

    private zyh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllUpdateTransforms(Iterable<? extends cc4.c> iterable) {
        ensureUpdateTransformsIsMutable();
        e3.b(iterable, this.updateTransforms_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUpdateTransforms(cc4.c cVar) {
        cVar.getClass();
        ensureUpdateTransformsIsMutable();
        this.updateTransforms_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrentDocument() {
        this.currentDocument_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelete() {
        if (this.operationCase_ == 2) {
            this.operationCase_ = 0;
            this.operation_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOperation() {
        this.operationCase_ = 0;
        this.operation_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransform() {
        if (this.operationCase_ == 6) {
            this.operationCase_ = 0;
            this.operation_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdate() {
        if (this.operationCase_ == 1) {
            this.operationCase_ = 0;
            this.operation_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateMask() {
        this.updateMask_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateTransforms() {
        this.updateTransforms_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVerify() {
        if (this.operationCase_ == 5) {
            this.operationCase_ = 0;
            this.operation_ = null;
        }
    }

    private void ensureUpdateTransformsIsMutable() {
        cx7.k<cc4.c> kVar = this.updateTransforms_;
        if (kVar.isModifiable()) {
            return;
        }
        this.updateTransforms_ = nq6.P(kVar);
    }

    public static zyh getDefaultInstance() {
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
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTransform(cc4 cc4Var) {
        cc4Var.getClass();
        if (this.operationCase_ != 6 || this.operation_ == cc4.getDefaultInstance()) {
            this.operation_ = cc4Var;
        } else {
            this.operation_ = cc4.newBuilder((cc4) this.operation_).mergeFrom(cc4Var).buildPartial();
        }
        this.operationCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdate(qa4 qa4Var) {
        qa4Var.getClass();
        if (this.operationCase_ != 1 || this.operation_ == qa4.getDefaultInstance()) {
            this.operation_ = qa4Var;
        } else {
            this.operation_ = qa4.newBuilder((qa4) this.operation_).mergeFrom(qa4Var).buildPartial();
        }
        this.operationCase_ = 1;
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
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static zyh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (zyh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static zyh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (zyh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<zyh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeUpdateTransforms(int i) {
        ensureUpdateTransformsIsMutable();
        this.updateTransforms_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentDocument(spc spcVar) {
        spcVar.getClass();
        this.currentDocument_ = spcVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelete(String str) {
        str.getClass();
        this.operationCase_ = 2;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeleteBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.operation_ = ui1Var.toStringUtf8();
        this.operationCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransform(cc4 cc4Var) {
        cc4Var.getClass();
        this.operation_ = cc4Var;
        this.operationCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdate(qa4 qa4Var) {
        qa4Var.getClass();
        this.operation_ = qa4Var;
        this.operationCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.updateMask_ = gb4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateTransforms(int i, cc4.c cVar) {
        cVar.getClass();
        ensureUpdateTransformsIsMutable();
        this.updateTransforms_.set(i, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerify(String str) {
        str.getClass();
        this.operationCase_ = 5;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerifyBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.operation_ = ui1Var.toStringUtf8();
        this.operationCase_ = 5;
    }

    @Override // defpackage.fzh
    public spc getCurrentDocument() {
        spc spcVar = this.currentDocument_;
        return spcVar == null ? spc.getDefaultInstance() : spcVar;
    }

    @Override // defpackage.fzh
    public String getDelete() {
        return this.operationCase_ == 2 ? (String) this.operation_ : "";
    }

    @Override // defpackage.fzh
    public ui1 getDeleteBytes() {
        return ui1.copyFromUtf8(this.operationCase_ == 2 ? (String) this.operation_ : "");
    }

    @Override // defpackage.fzh
    public c getOperationCase() {
        return c.forNumber(this.operationCase_);
    }

    @Override // defpackage.fzh
    public cc4 getTransform() {
        return this.operationCase_ == 6 ? (cc4) this.operation_ : cc4.getDefaultInstance();
    }

    @Override // defpackage.fzh
    public qa4 getUpdate() {
        return this.operationCase_ == 1 ? (qa4) this.operation_ : qa4.getDefaultInstance();
    }

    @Override // defpackage.fzh
    public gb4 getUpdateMask() {
        gb4 gb4Var = this.updateMask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.fzh
    public cc4.c getUpdateTransforms(int i) {
        return this.updateTransforms_.get(i);
    }

    @Override // defpackage.fzh
    public int getUpdateTransformsCount() {
        return this.updateTransforms_.size();
    }

    @Override // defpackage.fzh
    public List<cc4.c> getUpdateTransformsList() {
        return this.updateTransforms_;
    }

    public cc4.d getUpdateTransformsOrBuilder(int i) {
        return this.updateTransforms_.get(i);
    }

    public List<? extends cc4.d> getUpdateTransformsOrBuilderList() {
        return this.updateTransforms_;
    }

    @Override // defpackage.fzh
    public String getVerify() {
        return this.operationCase_ == 5 ? (String) this.operation_ : "";
    }

    @Override // defpackage.fzh
    public ui1 getVerifyBytes() {
        return ui1.copyFromUtf8(this.operationCase_ == 5 ? (String) this.operation_ : "");
    }

    @Override // defpackage.fzh
    public boolean hasCurrentDocument() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.fzh
    public boolean hasDelete() {
        return this.operationCase_ == 2;
    }

    @Override // defpackage.fzh
    public boolean hasTransform() {
        return this.operationCase_ == 6;
    }

    @Override // defpackage.fzh
    public boolean hasUpdate() {
        return this.operationCase_ == 1;
    }

    @Override // defpackage.fzh
    public boolean hasUpdateMask() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.fzh
    public boolean hasVerify() {
        return this.operationCase_ == 5;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new zyh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", qa4.class, "updateMask_", "currentDocument_", cc4.class, "updateTransforms_", cc4.c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<zyh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zyh.class) {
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

    public static b newBuilder(zyh zyhVar) {
        return DEFAULT_INSTANCE.o(zyhVar);
    }

    public static zyh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (zyh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static zyh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (zyh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static zyh parseFrom(ui1 ui1Var) throws j18 {
        return (zyh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUpdateTransforms(int i, cc4.c cVar) {
        cVar.getClass();
        ensureUpdateTransformsIsMutable();
        this.updateTransforms_.add(i, cVar);
    }

    public static zyh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (zyh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static zyh parseFrom(byte[] bArr) throws j18 {
        return (zyh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static zyh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (zyh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static zyh parseFrom(InputStream inputStream) throws IOException {
        return (zyh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static zyh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (zyh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static zyh parseFrom(o42 o42Var) throws IOException {
        return (zyh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static zyh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (zyh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
