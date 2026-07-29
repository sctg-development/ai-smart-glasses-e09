package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fa7 extends nq6<fa7, b> implements ga7 {
    public static final int CONTENT_TYPE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 2;
    private static final fa7 DEFAULT_INSTANCE;
    public static final int EXTENSIONS_FIELD_NUMBER = 3;
    private static volatile y0c<fa7> PARSER;
    private String contentType_ = "";
    private ui1 data_ = ui1.e;
    private cx7.k<vz> extensions_ = nq6.x();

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

    public static final class b extends nq6.b<fa7, b> implements ga7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllExtensions(Iterable<? extends vz> iterable) {
            e();
            ((fa7) this.b).addAllExtensions(iterable);
            return this;
        }

        public b addExtensions(vz vzVar) {
            e();
            ((fa7) this.b).addExtensions(vzVar);
            return this;
        }

        public b clearContentType() {
            e();
            ((fa7) this.b).clearContentType();
            return this;
        }

        public b clearData() {
            e();
            ((fa7) this.b).clearData();
            return this;
        }

        public b clearExtensions() {
            e();
            ((fa7) this.b).clearExtensions();
            return this;
        }

        @Override // defpackage.ga7
        public String getContentType() {
            return ((fa7) this.b).getContentType();
        }

        @Override // defpackage.ga7
        public ui1 getContentTypeBytes() {
            return ((fa7) this.b).getContentTypeBytes();
        }

        @Override // defpackage.ga7
        public ui1 getData() {
            return ((fa7) this.b).getData();
        }

        @Override // defpackage.ga7
        public vz getExtensions(int i) {
            return ((fa7) this.b).getExtensions(i);
        }

        @Override // defpackage.ga7
        public int getExtensionsCount() {
            return ((fa7) this.b).getExtensionsCount();
        }

        @Override // defpackage.ga7
        public List<vz> getExtensionsList() {
            return Collections.unmodifiableList(((fa7) this.b).getExtensionsList());
        }

        public b removeExtensions(int i) {
            e();
            ((fa7) this.b).removeExtensions(i);
            return this;
        }

        public b setContentType(String str) {
            e();
            ((fa7) this.b).setContentType(str);
            return this;
        }

        public b setContentTypeBytes(ui1 ui1Var) {
            e();
            ((fa7) this.b).setContentTypeBytes(ui1Var);
            return this;
        }

        public b setData(ui1 ui1Var) {
            e();
            ((fa7) this.b).setData(ui1Var);
            return this;
        }

        public b setExtensions(int i, vz vzVar) {
            e();
            ((fa7) this.b).setExtensions(i, vzVar);
            return this;
        }

        private b() {
            super(fa7.DEFAULT_INSTANCE);
        }

        public b addExtensions(int i, vz vzVar) {
            e();
            ((fa7) this.b).addExtensions(i, vzVar);
            return this;
        }

        public b setExtensions(int i, vz.b bVar) {
            e();
            ((fa7) this.b).setExtensions(i, bVar.build());
            return this;
        }

        public b addExtensions(vz.b bVar) {
            e();
            ((fa7) this.b).addExtensions(bVar.build());
            return this;
        }

        public b addExtensions(int i, vz.b bVar) {
            e();
            ((fa7) this.b).addExtensions(i, bVar.build());
            return this;
        }
    }

    static {
        fa7 fa7Var = new fa7();
        DEFAULT_INSTANCE = fa7Var;
        nq6.h0(fa7.class, fa7Var);
    }

    private fa7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExtensions(Iterable<? extends vz> iterable) {
        ensureExtensionsIsMutable();
        e3.b(iterable, this.extensions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtensions(vz vzVar) {
        vzVar.getClass();
        ensureExtensionsIsMutable();
        this.extensions_.add(vzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContentType() {
        this.contentType_ = getDefaultInstance().getContentType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = getDefaultInstance().getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtensions() {
        this.extensions_ = nq6.x();
    }

    private void ensureExtensionsIsMutable() {
        cx7.k<vz> kVar = this.extensions_;
        if (kVar.isModifiable()) {
            return;
        }
        this.extensions_ = nq6.P(kVar);
    }

    public static fa7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fa7 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (fa7) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static fa7 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (fa7) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<fa7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeExtensions(int i) {
        ensureExtensionsIsMutable();
        this.extensions_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentType(String str) {
        str.getClass();
        this.contentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.contentType_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(ui1 ui1Var) {
        ui1Var.getClass();
        this.data_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtensions(int i, vz vzVar) {
        vzVar.getClass();
        ensureExtensionsIsMutable();
        this.extensions_.set(i, vzVar);
    }

    @Override // defpackage.ga7
    public String getContentType() {
        return this.contentType_;
    }

    @Override // defpackage.ga7
    public ui1 getContentTypeBytes() {
        return ui1.copyFromUtf8(this.contentType_);
    }

    @Override // defpackage.ga7
    public ui1 getData() {
        return this.data_;
    }

    @Override // defpackage.ga7
    public vz getExtensions(int i) {
        return this.extensions_.get(i);
    }

    @Override // defpackage.ga7
    public int getExtensionsCount() {
        return this.extensions_.size();
    }

    @Override // defpackage.ga7
    public List<vz> getExtensionsList() {
        return this.extensions_;
    }

    public xz getExtensionsOrBuilder(int i) {
        return this.extensions_.get(i);
    }

    public List<? extends xz> getExtensionsOrBuilderList() {
        return this.extensions_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new fa7();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b", new Object[]{"contentType_", "data_", "extensions_", vz.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fa7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fa7.class) {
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

    public static b newBuilder(fa7 fa7Var) {
        return DEFAULT_INSTANCE.o(fa7Var);
    }

    public static fa7 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fa7) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fa7 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (fa7) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static fa7 parseFrom(ui1 ui1Var) throws j18 {
        return (fa7) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtensions(int i, vz vzVar) {
        vzVar.getClass();
        ensureExtensionsIsMutable();
        this.extensions_.add(i, vzVar);
    }

    public static fa7 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (fa7) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static fa7 parseFrom(byte[] bArr) throws j18 {
        return (fa7) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static fa7 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (fa7) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static fa7 parseFrom(InputStream inputStream) throws IOException {
        return (fa7) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static fa7 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fa7) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fa7 parseFrom(o42 o42Var) throws IOException {
        return (fa7) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static fa7 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (fa7) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
