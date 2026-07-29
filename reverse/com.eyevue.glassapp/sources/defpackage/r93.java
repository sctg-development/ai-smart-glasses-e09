package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class r93 extends nq6<r93, b> implements la3 {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final r93 DEFAULT_INSTANCE;
    private static volatile y0c<r93> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private cx7.k<fah> values_ = nq6.x();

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

    public static final class b extends nq6.b<r93, b> implements la3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllValues(Iterable<? extends fah> iterable) {
            e();
            ((r93) this.b).addAllValues(iterable);
            return this;
        }

        public b addValues(fah fahVar) {
            e();
            ((r93) this.b).addValues(fahVar);
            return this;
        }

        public b clearBefore() {
            e();
            ((r93) this.b).clearBefore();
            return this;
        }

        public b clearValues() {
            e();
            ((r93) this.b).clearValues();
            return this;
        }

        @Override // defpackage.la3
        public boolean getBefore() {
            return ((r93) this.b).getBefore();
        }

        @Override // defpackage.la3
        public fah getValues(int i) {
            return ((r93) this.b).getValues(i);
        }

        @Override // defpackage.la3
        public int getValuesCount() {
            return ((r93) this.b).getValuesCount();
        }

        @Override // defpackage.la3
        public List<fah> getValuesList() {
            return Collections.unmodifiableList(((r93) this.b).getValuesList());
        }

        public b removeValues(int i) {
            e();
            ((r93) this.b).removeValues(i);
            return this;
        }

        public b setBefore(boolean z) {
            e();
            ((r93) this.b).setBefore(z);
            return this;
        }

        public b setValues(int i, fah fahVar) {
            e();
            ((r93) this.b).setValues(i, fahVar);
            return this;
        }

        private b() {
            super(r93.DEFAULT_INSTANCE);
        }

        public b addValues(int i, fah fahVar) {
            e();
            ((r93) this.b).addValues(i, fahVar);
            return this;
        }

        public b setValues(int i, fah.b bVar) {
            e();
            ((r93) this.b).setValues(i, bVar.build());
            return this;
        }

        public b addValues(fah.b bVar) {
            e();
            ((r93) this.b).addValues(bVar.build());
            return this;
        }

        public b addValues(int i, fah.b bVar) {
            e();
            ((r93) this.b).addValues(i, bVar.build());
            return this;
        }
    }

    static {
        r93 r93Var = new r93();
        DEFAULT_INSTANCE = r93Var;
        nq6.h0(r93.class, r93Var);
    }

    private r93() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValues(Iterable<? extends fah> iterable) {
        ensureValuesIsMutable();
        e3.b(iterable, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(fah fahVar) {
        fahVar.getClass();
        ensureValuesIsMutable();
        this.values_.add(fahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBefore() {
        this.before_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValues() {
        this.values_ = nq6.x();
    }

    private void ensureValuesIsMutable() {
        cx7.k<fah> kVar = this.values_;
        if (kVar.isModifiable()) {
            return;
        }
        this.values_ = nq6.P(kVar);
    }

    public static r93 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static r93 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (r93) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static r93 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (r93) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<r93> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValues(int i) {
        ensureValuesIsMutable();
        this.values_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBefore(boolean z) {
        this.before_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int i, fah fahVar) {
        fahVar.getClass();
        ensureValuesIsMutable();
        this.values_.set(i, fahVar);
    }

    @Override // defpackage.la3
    public boolean getBefore() {
        return this.before_;
    }

    @Override // defpackage.la3
    public fah getValues(int i) {
        return this.values_.get(i);
    }

    @Override // defpackage.la3
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // defpackage.la3
    public List<fah> getValuesList() {
        return this.values_;
    }

    public sah getValuesOrBuilder(int i) {
        return this.values_.get(i);
    }

    public List<? extends sah> getValuesOrBuilderList() {
        return this.values_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new r93();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", fah.class, "before_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<r93> cVar = PARSER;
                if (cVar == null) {
                    synchronized (r93.class) {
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

    public static b newBuilder(r93 r93Var) {
        return DEFAULT_INSTANCE.o(r93Var);
    }

    public static r93 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (r93) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static r93 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (r93) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static r93 parseFrom(ui1 ui1Var) throws j18 {
        return (r93) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int i, fah fahVar) {
        fahVar.getClass();
        ensureValuesIsMutable();
        this.values_.add(i, fahVar);
    }

    public static r93 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (r93) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static r93 parseFrom(byte[] bArr) throws j18 {
        return (r93) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static r93 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (r93) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static r93 parseFrom(InputStream inputStream) throws IOException {
        return (r93) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static r93 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (r93) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static r93 parseFrom(o42 o42Var) throws IOException {
        return (r93) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static r93 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (r93) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
