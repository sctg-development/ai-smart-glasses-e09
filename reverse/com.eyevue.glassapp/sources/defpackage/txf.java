package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class txf extends nq6<txf, b> implements vxf {
    public static final int CAUSE_FIELD_NUMBER = 3;
    private static final txf DEFAULT_INSTANCE;
    private static volatile y0c<txf> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_CHANGE_TYPE_FIELD_NUMBER = 1;
    public static final int TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private ehf cause_;
    private scg readTime_;
    private int targetChangeType_;
    private int targetIdsMemoizedSerializedSize = -1;
    private cx7.h targetIds_ = nq6.v();
    private ui1 resumeToken_ = ui1.e;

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

    public static final class b extends nq6.b<txf, b> implements vxf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllTargetIds(Iterable<? extends Integer> iterable) {
            e();
            ((txf) this.b).addAllTargetIds(iterable);
            return this;
        }

        public b addTargetIds(int i) {
            e();
            ((txf) this.b).addTargetIds(i);
            return this;
        }

        public b clearCause() {
            e();
            ((txf) this.b).clearCause();
            return this;
        }

        public b clearReadTime() {
            e();
            ((txf) this.b).clearReadTime();
            return this;
        }

        public b clearResumeToken() {
            e();
            ((txf) this.b).clearResumeToken();
            return this;
        }

        public b clearTargetChangeType() {
            e();
            ((txf) this.b).clearTargetChangeType();
            return this;
        }

        public b clearTargetIds() {
            e();
            ((txf) this.b).clearTargetIds();
            return this;
        }

        @Override // defpackage.vxf
        public ehf getCause() {
            return ((txf) this.b).getCause();
        }

        @Override // defpackage.vxf
        public scg getReadTime() {
            return ((txf) this.b).getReadTime();
        }

        @Override // defpackage.vxf
        public ui1 getResumeToken() {
            return ((txf) this.b).getResumeToken();
        }

        @Override // defpackage.vxf
        public c getTargetChangeType() {
            return ((txf) this.b).getTargetChangeType();
        }

        @Override // defpackage.vxf
        public int getTargetChangeTypeValue() {
            return ((txf) this.b).getTargetChangeTypeValue();
        }

        @Override // defpackage.vxf
        public int getTargetIds(int i) {
            return ((txf) this.b).getTargetIds(i);
        }

        @Override // defpackage.vxf
        public int getTargetIdsCount() {
            return ((txf) this.b).getTargetIdsCount();
        }

        @Override // defpackage.vxf
        public List<Integer> getTargetIdsList() {
            return Collections.unmodifiableList(((txf) this.b).getTargetIdsList());
        }

        @Override // defpackage.vxf
        public boolean hasCause() {
            return ((txf) this.b).hasCause();
        }

        @Override // defpackage.vxf
        public boolean hasReadTime() {
            return ((txf) this.b).hasReadTime();
        }

        public b mergeCause(ehf ehfVar) {
            e();
            ((txf) this.b).mergeCause(ehfVar);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((txf) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setCause(ehf ehfVar) {
            e();
            ((txf) this.b).setCause(ehfVar);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((txf) this.b).setReadTime(scgVar);
            return this;
        }

        public b setResumeToken(ui1 ui1Var) {
            e();
            ((txf) this.b).setResumeToken(ui1Var);
            return this;
        }

        public b setTargetChangeType(c cVar) {
            e();
            ((txf) this.b).setTargetChangeType(cVar);
            return this;
        }

        public b setTargetChangeTypeValue(int i) {
            e();
            ((txf) this.b).setTargetChangeTypeValue(i);
            return this;
        }

        public b setTargetIds(int i, int i2) {
            e();
            ((txf) this.b).setTargetIds(i, i2);
            return this;
        }

        private b() {
            super(txf.DEFAULT_INSTANCE);
        }

        public b setCause(ehf.b bVar) {
            e();
            ((txf) this.b).setCause(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((txf) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public enum c implements cx7.d {
        NO_CHANGE(0),
        ADD(1),
        REMOVE(2),
        CURRENT(3),
        RESET(4),
        UNRECOGNIZED(-1);

        public static final int C = 0;
        public static final int F = 1;
        public static final int H = 2;
        public static final int L = 3;
        public static final int M = 4;
        public static final cx7.e<c> N = new a();
        public final int a;

        public class a implements cx7.e<c> {
            @Override // cx7.e
            public c findValueByNumber(int i) {
                return c.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return c.forNumber(i) != null;
            }
        }

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return NO_CHANGE;
            }
            if (i == 1) {
                return ADD;
            }
            if (i == 2) {
                return REMOVE;
            }
            if (i == 3) {
                return CURRENT;
            }
            if (i != 4) {
                return null;
            }
            return RESET;
        }

        public static cx7.e<c> internalGetValueMap() {
            return N;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        txf txfVar = new txf();
        DEFAULT_INSTANCE = txfVar;
        nq6.h0(txf.class, txfVar);
    }

    private txf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTargetIds(Iterable<? extends Integer> iterable) {
        ensureTargetIdsIsMutable();
        e3.b(iterable, this.targetIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTargetIds(int i) {
        ensureTargetIdsIsMutable();
        this.targetIds_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCause() {
        this.cause_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResumeToken() {
        this.resumeToken_ = getDefaultInstance().getResumeToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetChangeType() {
        this.targetChangeType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetIds() {
        this.targetIds_ = nq6.v();
    }

    private void ensureTargetIdsIsMutable() {
        cx7.h hVar = this.targetIds_;
        if (hVar.isModifiable()) {
            return;
        }
        this.targetIds_ = nq6.N(hVar);
    }

    public static txf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCause(ehf ehfVar) {
        ehfVar.getClass();
        ehf ehfVar2 = this.cause_;
        if (ehfVar2 == null || ehfVar2 == ehf.getDefaultInstance()) {
            this.cause_ = ehfVar;
        } else {
            this.cause_ = ehf.newBuilder(this.cause_).mergeFrom(ehfVar).buildPartial();
        }
        this.bitField0_ |= 1;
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
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static txf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (txf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static txf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (txf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<txf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCause(ehf ehfVar) {
        ehfVar.getClass();
        this.cause_ = ehfVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResumeToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.resumeToken_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetChangeType(c cVar) {
        this.targetChangeType_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetChangeTypeValue(int i) {
        this.targetChangeType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetIds(int i, int i2) {
        ensureTargetIdsIsMutable();
        this.targetIds_.setInt(i, i2);
    }

    @Override // defpackage.vxf
    public ehf getCause() {
        ehf ehfVar = this.cause_;
        return ehfVar == null ? ehf.getDefaultInstance() : ehfVar;
    }

    @Override // defpackage.vxf
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.vxf
    public ui1 getResumeToken() {
        return this.resumeToken_;
    }

    @Override // defpackage.vxf
    public c getTargetChangeType() {
        c cVarForNumber = c.forNumber(this.targetChangeType_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.vxf
    public int getTargetChangeTypeValue() {
        return this.targetChangeType_;
    }

    @Override // defpackage.vxf
    public int getTargetIds(int i) {
        return this.targetIds_.getInt(i);
    }

    @Override // defpackage.vxf
    public int getTargetIdsCount() {
        return this.targetIds_.size();
    }

    @Override // defpackage.vxf
    public List<Integer> getTargetIdsList() {
        return this.targetIds_;
    }

    @Override // defpackage.vxf
    public boolean hasCause() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.vxf
    public boolean hasReadTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new txf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\f\u0002'\u0003ဉ\u0000\u0004\n\u0006ဉ\u0001", new Object[]{"bitField0_", "targetChangeType_", "targetIds_", "cause_", "resumeToken_", "readTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<txf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (txf.class) {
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

    public static b newBuilder(txf txfVar) {
        return DEFAULT_INSTANCE.o(txfVar);
    }

    public static txf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (txf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static txf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (txf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static txf parseFrom(ui1 ui1Var) throws j18 {
        return (txf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static txf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (txf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static txf parseFrom(byte[] bArr) throws j18 {
        return (txf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static txf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (txf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static txf parseFrom(InputStream inputStream) throws IOException {
        return (txf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static txf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (txf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static txf parseFrom(o42 o42Var) throws IOException {
        return (txf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static txf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (txf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
