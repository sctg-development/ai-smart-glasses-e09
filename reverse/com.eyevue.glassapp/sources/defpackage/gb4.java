package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class gb4 extends nq6<gb4, b> implements hb4 {
    private static final gb4 DEFAULT_INSTANCE;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile y0c<gb4> PARSER;
    private cx7.k<String> fieldPaths_ = nq6.x();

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

    public static final class b extends nq6.b<gb4, b> implements hb4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFieldPaths(Iterable<String> iterable) {
            e();
            ((gb4) this.b).addAllFieldPaths(iterable);
            return this;
        }

        public b addFieldPaths(String str) {
            e();
            ((gb4) this.b).addFieldPaths(str);
            return this;
        }

        public b addFieldPathsBytes(ui1 ui1Var) {
            e();
            ((gb4) this.b).addFieldPathsBytes(ui1Var);
            return this;
        }

        public b clearFieldPaths() {
            e();
            ((gb4) this.b).clearFieldPaths();
            return this;
        }

        @Override // defpackage.hb4
        public String getFieldPaths(int i) {
            return ((gb4) this.b).getFieldPaths(i);
        }

        @Override // defpackage.hb4
        public ui1 getFieldPathsBytes(int i) {
            return ((gb4) this.b).getFieldPathsBytes(i);
        }

        @Override // defpackage.hb4
        public int getFieldPathsCount() {
            return ((gb4) this.b).getFieldPathsCount();
        }

        @Override // defpackage.hb4
        public List<String> getFieldPathsList() {
            return Collections.unmodifiableList(((gb4) this.b).getFieldPathsList());
        }

        public b setFieldPaths(int i, String str) {
            e();
            ((gb4) this.b).setFieldPaths(i, str);
            return this;
        }

        private b() {
            super(gb4.DEFAULT_INSTANCE);
        }
    }

    static {
        gb4 gb4Var = new gb4();
        DEFAULT_INSTANCE = gb4Var;
        nq6.h0(gb4.class, gb4Var);
    }

    private gb4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFieldPaths(Iterable<String> iterable) {
        ensureFieldPathsIsMutable();
        e3.b(iterable, this.fieldPaths_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldPaths(String str) {
        str.getClass();
        ensureFieldPathsIsMutable();
        this.fieldPaths_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldPathsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureFieldPathsIsMutable();
        this.fieldPaths_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFieldPaths() {
        this.fieldPaths_ = nq6.x();
    }

    private void ensureFieldPathsIsMutable() {
        cx7.k<String> kVar = this.fieldPaths_;
        if (kVar.isModifiable()) {
            return;
        }
        this.fieldPaths_ = nq6.P(kVar);
    }

    public static gb4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gb4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gb4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gb4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gb4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gb4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldPaths(int i, String str) {
        str.getClass();
        ensureFieldPathsIsMutable();
        this.fieldPaths_.set(i, str);
    }

    @Override // defpackage.hb4
    public String getFieldPaths(int i) {
        return this.fieldPaths_.get(i);
    }

    @Override // defpackage.hb4
    public ui1 getFieldPathsBytes(int i) {
        return ui1.copyFromUtf8(this.fieldPaths_.get(i));
    }

    @Override // defpackage.hb4
    public int getFieldPathsCount() {
        return this.fieldPaths_.size();
    }

    @Override // defpackage.hb4
    public List<String> getFieldPathsList() {
        return this.fieldPaths_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gb4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gb4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gb4.class) {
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

    public static b newBuilder(gb4 gb4Var) {
        return DEFAULT_INSTANCE.o(gb4Var);
    }

    public static gb4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gb4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gb4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gb4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gb4 parseFrom(ui1 ui1Var) throws j18 {
        return (gb4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static gb4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gb4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gb4 parseFrom(byte[] bArr) throws j18 {
        return (gb4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gb4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gb4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gb4 parseFrom(InputStream inputStream) throws IOException {
        return (gb4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gb4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gb4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gb4 parseFrom(o42 o42Var) throws IOException {
        return (gb4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gb4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gb4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
