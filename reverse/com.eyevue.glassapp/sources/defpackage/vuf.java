package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class vuf extends nq6<vuf, b> implements wuf {
    private static final vuf DEFAULT_INSTANCE;
    public static final int PARAMETERS_FIELD_NUMBER = 2;
    private static volatile y0c<vuf> PARSER = null;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private String selector_ = "";
    private cx7.k<suf> parameters_ = nq6.x();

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

    public static final class b extends nq6.b<vuf, b> implements wuf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllParameters(Iterable<? extends suf> iterable) {
            e();
            ((vuf) this.b).addAllParameters(iterable);
            return this;
        }

        public b addParameters(suf sufVar) {
            e();
            ((vuf) this.b).addParameters(sufVar);
            return this;
        }

        public b clearParameters() {
            e();
            ((vuf) this.b).clearParameters();
            return this;
        }

        public b clearSelector() {
            e();
            ((vuf) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.wuf
        public suf getParameters(int i) {
            return ((vuf) this.b).getParameters(i);
        }

        @Override // defpackage.wuf
        public int getParametersCount() {
            return ((vuf) this.b).getParametersCount();
        }

        @Override // defpackage.wuf
        public List<suf> getParametersList() {
            return Collections.unmodifiableList(((vuf) this.b).getParametersList());
        }

        @Override // defpackage.wuf
        public String getSelector() {
            return ((vuf) this.b).getSelector();
        }

        @Override // defpackage.wuf
        public ui1 getSelectorBytes() {
            return ((vuf) this.b).getSelectorBytes();
        }

        public b removeParameters(int i) {
            e();
            ((vuf) this.b).removeParameters(i);
            return this;
        }

        public b setParameters(int i, suf sufVar) {
            e();
            ((vuf) this.b).setParameters(i, sufVar);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((vuf) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((vuf) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(vuf.DEFAULT_INSTANCE);
        }

        public b addParameters(int i, suf sufVar) {
            e();
            ((vuf) this.b).addParameters(i, sufVar);
            return this;
        }

        public b setParameters(int i, suf.b bVar) {
            e();
            ((vuf) this.b).setParameters(i, bVar.build());
            return this;
        }

        public b addParameters(suf.b bVar) {
            e();
            ((vuf) this.b).addParameters(bVar.build());
            return this;
        }

        public b addParameters(int i, suf.b bVar) {
            e();
            ((vuf) this.b).addParameters(i, bVar.build());
            return this;
        }
    }

    static {
        vuf vufVar = new vuf();
        DEFAULT_INSTANCE = vufVar;
        nq6.h0(vuf.class, vufVar);
    }

    private vuf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllParameters(Iterable<? extends suf> iterable) {
        ensureParametersIsMutable();
        e3.b(iterable, this.parameters_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addParameters(suf sufVar) {
        sufVar.getClass();
        ensureParametersIsMutable();
        this.parameters_.add(sufVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParameters() {
        this.parameters_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    private void ensureParametersIsMutable() {
        cx7.k<suf> kVar = this.parameters_;
        if (kVar.isModifiable()) {
            return;
        }
        this.parameters_ = nq6.P(kVar);
    }

    public static vuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vuf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vuf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vuf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vuf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeParameters(int i) {
        ensureParametersIsMutable();
        this.parameters_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParameters(int i, suf sufVar) {
        sufVar.getClass();
        ensureParametersIsMutable();
        this.parameters_.set(i, sufVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelector(String str) {
        str.getClass();
        this.selector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectorBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.selector_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.wuf
    public suf getParameters(int i) {
        return this.parameters_.get(i);
    }

    @Override // defpackage.wuf
    public int getParametersCount() {
        return this.parameters_.size();
    }

    @Override // defpackage.wuf
    public List<suf> getParametersList() {
        return this.parameters_;
    }

    public tuf getParametersOrBuilder(int i) {
        return this.parameters_.get(i);
    }

    public List<? extends tuf> getParametersOrBuilderList() {
        return this.parameters_;
    }

    @Override // defpackage.wuf
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.wuf
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vuf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"selector_", "parameters_", suf.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vuf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vuf.class) {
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

    public static b newBuilder(vuf vufVar) {
        return DEFAULT_INSTANCE.o(vufVar);
    }

    public static vuf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vuf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vuf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vuf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vuf parseFrom(ui1 ui1Var) throws j18 {
        return (vuf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addParameters(int i, suf sufVar) {
        sufVar.getClass();
        ensureParametersIsMutable();
        this.parameters_.add(i, sufVar);
    }

    public static vuf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vuf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vuf parseFrom(byte[] bArr) throws j18 {
        return (vuf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vuf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vuf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vuf parseFrom(InputStream inputStream) throws IOException {
        return (vuf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vuf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vuf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vuf parseFrom(o42 o42Var) throws IOException {
        return (vuf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vuf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vuf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
