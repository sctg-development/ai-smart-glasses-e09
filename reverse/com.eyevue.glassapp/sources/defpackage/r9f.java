package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class r9f extends nq6<r9f, b> implements s9f {
    private static final r9f DEFAULT_INSTANCE;
    private static volatile y0c<r9f> PARSER = null;
    public static final int SOURCE_FILES_FIELD_NUMBER = 1;
    private cx7.k<vz> sourceFiles_ = nq6.x();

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

    public static final class b extends nq6.b<r9f, b> implements s9f {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllSourceFiles(Iterable<? extends vz> iterable) {
            e();
            ((r9f) this.b).addAllSourceFiles(iterable);
            return this;
        }

        public b addSourceFiles(vz vzVar) {
            e();
            ((r9f) this.b).addSourceFiles(vzVar);
            return this;
        }

        public b clearSourceFiles() {
            e();
            ((r9f) this.b).clearSourceFiles();
            return this;
        }

        @Override // defpackage.s9f
        public vz getSourceFiles(int i) {
            return ((r9f) this.b).getSourceFiles(i);
        }

        @Override // defpackage.s9f
        public int getSourceFilesCount() {
            return ((r9f) this.b).getSourceFilesCount();
        }

        @Override // defpackage.s9f
        public List<vz> getSourceFilesList() {
            return Collections.unmodifiableList(((r9f) this.b).getSourceFilesList());
        }

        public b removeSourceFiles(int i) {
            e();
            ((r9f) this.b).removeSourceFiles(i);
            return this;
        }

        public b setSourceFiles(int i, vz vzVar) {
            e();
            ((r9f) this.b).setSourceFiles(i, vzVar);
            return this;
        }

        private b() {
            super(r9f.DEFAULT_INSTANCE);
        }

        public b addSourceFiles(int i, vz vzVar) {
            e();
            ((r9f) this.b).addSourceFiles(i, vzVar);
            return this;
        }

        public b setSourceFiles(int i, vz.b bVar) {
            e();
            ((r9f) this.b).setSourceFiles(i, bVar.build());
            return this;
        }

        public b addSourceFiles(vz.b bVar) {
            e();
            ((r9f) this.b).addSourceFiles(bVar.build());
            return this;
        }

        public b addSourceFiles(int i, vz.b bVar) {
            e();
            ((r9f) this.b).addSourceFiles(i, bVar.build());
            return this;
        }
    }

    static {
        r9f r9fVar = new r9f();
        DEFAULT_INSTANCE = r9fVar;
        nq6.h0(r9f.class, r9fVar);
    }

    private r9f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSourceFiles(Iterable<? extends vz> iterable) {
        ensureSourceFilesIsMutable();
        e3.b(iterable, this.sourceFiles_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSourceFiles(vz vzVar) {
        vzVar.getClass();
        ensureSourceFilesIsMutable();
        this.sourceFiles_.add(vzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSourceFiles() {
        this.sourceFiles_ = nq6.x();
    }

    private void ensureSourceFilesIsMutable() {
        cx7.k<vz> kVar = this.sourceFiles_;
        if (kVar.isModifiable()) {
            return;
        }
        this.sourceFiles_ = nq6.P(kVar);
    }

    public static r9f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static r9f parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (r9f) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static r9f parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (r9f) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<r9f> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSourceFiles(int i) {
        ensureSourceFilesIsMutable();
        this.sourceFiles_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceFiles(int i, vz vzVar) {
        vzVar.getClass();
        ensureSourceFilesIsMutable();
        this.sourceFiles_.set(i, vzVar);
    }

    @Override // defpackage.s9f
    public vz getSourceFiles(int i) {
        return this.sourceFiles_.get(i);
    }

    @Override // defpackage.s9f
    public int getSourceFilesCount() {
        return this.sourceFiles_.size();
    }

    @Override // defpackage.s9f
    public List<vz> getSourceFilesList() {
        return this.sourceFiles_;
    }

    public xz getSourceFilesOrBuilder(int i) {
        return this.sourceFiles_.get(i);
    }

    public List<? extends xz> getSourceFilesOrBuilderList() {
        return this.sourceFiles_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new r9f();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"sourceFiles_", vz.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<r9f> cVar = PARSER;
                if (cVar == null) {
                    synchronized (r9f.class) {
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

    public static b newBuilder(r9f r9fVar) {
        return DEFAULT_INSTANCE.o(r9fVar);
    }

    public static r9f parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (r9f) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static r9f parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (r9f) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static r9f parseFrom(ui1 ui1Var) throws j18 {
        return (r9f) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSourceFiles(int i, vz vzVar) {
        vzVar.getClass();
        ensureSourceFilesIsMutable();
        this.sourceFiles_.add(i, vzVar);
    }

    public static r9f parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (r9f) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static r9f parseFrom(byte[] bArr) throws j18 {
        return (r9f) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static r9f parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (r9f) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static r9f parseFrom(InputStream inputStream) throws IOException {
        return (r9f) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static r9f parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (r9f) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static r9f parseFrom(o42 o42Var) throws IOException {
        return (r9f) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static r9f parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (r9f) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
