package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class lzh extends nq6<lzh, b> implements mzh {
    private static final lzh DEFAULT_INSTANCE;
    private static volatile y0c<lzh> PARSER = null;
    public static final int TRANSFORM_RESULTS_FIELD_NUMBER = 2;
    public static final int UPDATE_TIME_FIELD_NUMBER = 1;
    private int bitField0_;
    private cx7.k<fah> transformResults_ = nq6.x();
    private scg updateTime_;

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

    public static final class b extends nq6.b<lzh, b> implements mzh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllTransformResults(Iterable<? extends fah> iterable) {
            e();
            ((lzh) this.b).addAllTransformResults(iterable);
            return this;
        }

        public b addTransformResults(fah fahVar) {
            e();
            ((lzh) this.b).addTransformResults(fahVar);
            return this;
        }

        public b clearTransformResults() {
            e();
            ((lzh) this.b).clearTransformResults();
            return this;
        }

        public b clearUpdateTime() {
            e();
            ((lzh) this.b).clearUpdateTime();
            return this;
        }

        @Override // defpackage.mzh
        public fah getTransformResults(int i) {
            return ((lzh) this.b).getTransformResults(i);
        }

        @Override // defpackage.mzh
        public int getTransformResultsCount() {
            return ((lzh) this.b).getTransformResultsCount();
        }

        @Override // defpackage.mzh
        public List<fah> getTransformResultsList() {
            return Collections.unmodifiableList(((lzh) this.b).getTransformResultsList());
        }

        @Override // defpackage.mzh
        public scg getUpdateTime() {
            return ((lzh) this.b).getUpdateTime();
        }

        @Override // defpackage.mzh
        public boolean hasUpdateTime() {
            return ((lzh) this.b).hasUpdateTime();
        }

        public b mergeUpdateTime(scg scgVar) {
            e();
            ((lzh) this.b).mergeUpdateTime(scgVar);
            return this;
        }

        public b removeTransformResults(int i) {
            e();
            ((lzh) this.b).removeTransformResults(i);
            return this;
        }

        public b setTransformResults(int i, fah fahVar) {
            e();
            ((lzh) this.b).setTransformResults(i, fahVar);
            return this;
        }

        public b setUpdateTime(scg scgVar) {
            e();
            ((lzh) this.b).setUpdateTime(scgVar);
            return this;
        }

        private b() {
            super(lzh.DEFAULT_INSTANCE);
        }

        public b addTransformResults(int i, fah fahVar) {
            e();
            ((lzh) this.b).addTransformResults(i, fahVar);
            return this;
        }

        public b setTransformResults(int i, fah.b bVar) {
            e();
            ((lzh) this.b).setTransformResults(i, bVar.build());
            return this;
        }

        public b setUpdateTime(scg.b bVar) {
            e();
            ((lzh) this.b).setUpdateTime(bVar.build());
            return this;
        }

        public b addTransformResults(fah.b bVar) {
            e();
            ((lzh) this.b).addTransformResults(bVar.build());
            return this;
        }

        public b addTransformResults(int i, fah.b bVar) {
            e();
            ((lzh) this.b).addTransformResults(i, bVar.build());
            return this;
        }
    }

    static {
        lzh lzhVar = new lzh();
        DEFAULT_INSTANCE = lzhVar;
        nq6.h0(lzh.class, lzhVar);
    }

    private lzh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTransformResults(Iterable<? extends fah> iterable) {
        ensureTransformResultsIsMutable();
        e3.b(iterable, this.transformResults_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTransformResults(fah fahVar) {
        fahVar.getClass();
        ensureTransformResultsIsMutable();
        this.transformResults_.add(fahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransformResults() {
        this.transformResults_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateTime() {
        this.updateTime_ = null;
        this.bitField0_ &= -2;
    }

    private void ensureTransformResultsIsMutable() {
        cx7.k<fah> kVar = this.transformResults_;
        if (kVar.isModifiable()) {
            return;
        }
        this.transformResults_ = nq6.P(kVar);
    }

    public static lzh getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdateTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.updateTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.updateTime_ = scgVar;
        } else {
            this.updateTime_ = scg.newBuilder(this.updateTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static lzh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (lzh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static lzh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (lzh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<lzh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTransformResults(int i) {
        ensureTransformResultsIsMutable();
        this.transformResults_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransformResults(int i, fah fahVar) {
        fahVar.getClass();
        ensureTransformResultsIsMutable();
        this.transformResults_.set(i, fahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateTime(scg scgVar) {
        scgVar.getClass();
        this.updateTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.mzh
    public fah getTransformResults(int i) {
        return this.transformResults_.get(i);
    }

    @Override // defpackage.mzh
    public int getTransformResultsCount() {
        return this.transformResults_.size();
    }

    @Override // defpackage.mzh
    public List<fah> getTransformResultsList() {
        return this.transformResults_;
    }

    public sah getTransformResultsOrBuilder(int i) {
        return this.transformResults_.get(i);
    }

    public List<? extends sah> getTransformResultsOrBuilderList() {
        return this.transformResults_;
    }

    @Override // defpackage.mzh
    public scg getUpdateTime() {
        scg scgVar = this.updateTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.mzh
    public boolean hasUpdateTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new lzh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "updateTime_", "transformResults_", fah.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<lzh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (lzh.class) {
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

    public static b newBuilder(lzh lzhVar) {
        return DEFAULT_INSTANCE.o(lzhVar);
    }

    public static lzh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lzh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lzh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (lzh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static lzh parseFrom(ui1 ui1Var) throws j18 {
        return (lzh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTransformResults(int i, fah fahVar) {
        fahVar.getClass();
        ensureTransformResultsIsMutable();
        this.transformResults_.add(i, fahVar);
    }

    public static lzh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (lzh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static lzh parseFrom(byte[] bArr) throws j18 {
        return (lzh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static lzh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (lzh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static lzh parseFrom(InputStream inputStream) throws IOException {
        return (lzh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static lzh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lzh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lzh parseFrom(o42 o42Var) throws IOException {
        return (lzh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static lzh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (lzh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
