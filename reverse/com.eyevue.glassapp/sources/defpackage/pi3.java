package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class pi3 extends nq6<pi3, b> implements qi3 {
    private static final pi3 DEFAULT_INSTANCE;
    public static final int DETAIL_FIELD_NUMBER = 2;
    private static volatile y0c<pi3> PARSER = null;
    public static final int STACK_ENTRIES_FIELD_NUMBER = 1;
    private cx7.k<String> stackEntries_ = nq6.x();
    private String detail_ = "";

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

    public static final class b extends nq6.b<pi3, b> implements qi3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllStackEntries(Iterable<String> iterable) {
            e();
            ((pi3) this.b).addAllStackEntries(iterable);
            return this;
        }

        public b addStackEntries(String str) {
            e();
            ((pi3) this.b).addStackEntries(str);
            return this;
        }

        public b addStackEntriesBytes(ui1 ui1Var) {
            e();
            ((pi3) this.b).addStackEntriesBytes(ui1Var);
            return this;
        }

        public b clearDetail() {
            e();
            ((pi3) this.b).clearDetail();
            return this;
        }

        public b clearStackEntries() {
            e();
            ((pi3) this.b).clearStackEntries();
            return this;
        }

        @Override // defpackage.qi3
        public String getDetail() {
            return ((pi3) this.b).getDetail();
        }

        @Override // defpackage.qi3
        public ui1 getDetailBytes() {
            return ((pi3) this.b).getDetailBytes();
        }

        @Override // defpackage.qi3
        public String getStackEntries(int i) {
            return ((pi3) this.b).getStackEntries(i);
        }

        @Override // defpackage.qi3
        public ui1 getStackEntriesBytes(int i) {
            return ((pi3) this.b).getStackEntriesBytes(i);
        }

        @Override // defpackage.qi3
        public int getStackEntriesCount() {
            return ((pi3) this.b).getStackEntriesCount();
        }

        @Override // defpackage.qi3
        public List<String> getStackEntriesList() {
            return Collections.unmodifiableList(((pi3) this.b).getStackEntriesList());
        }

        public b setDetail(String str) {
            e();
            ((pi3) this.b).setDetail(str);
            return this;
        }

        public b setDetailBytes(ui1 ui1Var) {
            e();
            ((pi3) this.b).setDetailBytes(ui1Var);
            return this;
        }

        public b setStackEntries(int i, String str) {
            e();
            ((pi3) this.b).setStackEntries(i, str);
            return this;
        }

        private b() {
            super(pi3.DEFAULT_INSTANCE);
        }
    }

    static {
        pi3 pi3Var = new pi3();
        DEFAULT_INSTANCE = pi3Var;
        nq6.h0(pi3.class, pi3Var);
    }

    private pi3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllStackEntries(Iterable<String> iterable) {
        ensureStackEntriesIsMutable();
        e3.b(iterable, this.stackEntries_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStackEntries(String str) {
        str.getClass();
        ensureStackEntriesIsMutable();
        this.stackEntries_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStackEntriesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureStackEntriesIsMutable();
        this.stackEntries_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetail() {
        this.detail_ = getDefaultInstance().getDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStackEntries() {
        this.stackEntries_ = nq6.x();
    }

    private void ensureStackEntriesIsMutable() {
        cx7.k<String> kVar = this.stackEntries_;
        if (kVar.isModifiable()) {
            return;
        }
        this.stackEntries_ = nq6.P(kVar);
    }

    public static pi3 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static pi3 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (pi3) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static pi3 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (pi3) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<pi3> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetail(String str) {
        str.getClass();
        this.detail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetailBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.detail_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStackEntries(int i, String str) {
        str.getClass();
        ensureStackEntriesIsMutable();
        this.stackEntries_.set(i, str);
    }

    @Override // defpackage.qi3
    public String getDetail() {
        return this.detail_;
    }

    @Override // defpackage.qi3
    public ui1 getDetailBytes() {
        return ui1.copyFromUtf8(this.detail_);
    }

    @Override // defpackage.qi3
    public String getStackEntries(int i) {
        return this.stackEntries_.get(i);
    }

    @Override // defpackage.qi3
    public ui1 getStackEntriesBytes(int i) {
        return ui1.copyFromUtf8(this.stackEntries_.get(i));
    }

    @Override // defpackage.qi3
    public int getStackEntriesCount() {
        return this.stackEntries_.size();
    }

    @Override // defpackage.qi3
    public List<String> getStackEntriesList() {
        return this.stackEntries_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new pi3();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ț\u0002Ȉ", new Object[]{"stackEntries_", "detail_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<pi3> cVar = PARSER;
                if (cVar == null) {
                    synchronized (pi3.class) {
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

    public static b newBuilder(pi3 pi3Var) {
        return DEFAULT_INSTANCE.o(pi3Var);
    }

    public static pi3 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (pi3) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static pi3 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (pi3) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static pi3 parseFrom(ui1 ui1Var) throws j18 {
        return (pi3) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static pi3 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (pi3) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static pi3 parseFrom(byte[] bArr) throws j18 {
        return (pi3) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static pi3 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (pi3) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static pi3 parseFrom(InputStream inputStream) throws IOException {
        return (pi3) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static pi3 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (pi3) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static pi3 parseFrom(o42 o42Var) throws IOException {
        return (pi3) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static pi3 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (pi3) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
