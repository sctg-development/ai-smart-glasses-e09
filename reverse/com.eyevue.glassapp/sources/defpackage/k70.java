package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class k70 extends nq6<k70, b> implements l70 {
    private static final k70 DEFAULT_INSTANCE;
    private static volatile y0c<k70> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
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

    public static final class b extends nq6.b<k70, b> implements l70 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllValues(Iterable<? extends fah> iterable) {
            e();
            ((k70) this.b).addAllValues(iterable);
            return this;
        }

        public b addValues(fah fahVar) {
            e();
            ((k70) this.b).addValues(fahVar);
            return this;
        }

        public b clearValues() {
            e();
            ((k70) this.b).clearValues();
            return this;
        }

        @Override // defpackage.l70
        public fah getValues(int i) {
            return ((k70) this.b).getValues(i);
        }

        @Override // defpackage.l70
        public int getValuesCount() {
            return ((k70) this.b).getValuesCount();
        }

        @Override // defpackage.l70
        public List<fah> getValuesList() {
            return Collections.unmodifiableList(((k70) this.b).getValuesList());
        }

        public b removeValues(int i) {
            e();
            ((k70) this.b).removeValues(i);
            return this;
        }

        public b setValues(int i, fah fahVar) {
            e();
            ((k70) this.b).setValues(i, fahVar);
            return this;
        }

        private b() {
            super(k70.DEFAULT_INSTANCE);
        }

        public b addValues(int i, fah fahVar) {
            e();
            ((k70) this.b).addValues(i, fahVar);
            return this;
        }

        public b setValues(int i, fah.b bVar) {
            e();
            ((k70) this.b).setValues(i, bVar.build());
            return this;
        }

        public b addValues(fah.b bVar) {
            e();
            ((k70) this.b).addValues(bVar.build());
            return this;
        }

        public b addValues(int i, fah.b bVar) {
            e();
            ((k70) this.b).addValues(i, bVar.build());
            return this;
        }
    }

    static {
        k70 k70Var = new k70();
        DEFAULT_INSTANCE = k70Var;
        nq6.h0(k70.class, k70Var);
    }

    private k70() {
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

    public static k70 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static k70 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (k70) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static k70 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (k70) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<k70> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValues(int i) {
        ensureValuesIsMutable();
        this.values_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int i, fah fahVar) {
        fahVar.getClass();
        ensureValuesIsMutable();
        this.values_.set(i, fahVar);
    }

    @Override // defpackage.l70
    public fah getValues(int i) {
        return this.values_.get(i);
    }

    @Override // defpackage.l70
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // defpackage.l70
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
                return new k70();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", fah.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<k70> cVar = PARSER;
                if (cVar == null) {
                    synchronized (k70.class) {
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

    public static b newBuilder(k70 k70Var) {
        return DEFAULT_INSTANCE.o(k70Var);
    }

    public static k70 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k70) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k70 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (k70) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static k70 parseFrom(ui1 ui1Var) throws j18 {
        return (k70) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int i, fah fahVar) {
        fahVar.getClass();
        ensureValuesIsMutable();
        this.values_.add(i, fahVar);
    }

    public static k70 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (k70) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static k70 parseFrom(byte[] bArr) throws j18 {
        return (k70) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static k70 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (k70) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static k70 parseFrom(InputStream inputStream) throws IOException {
        return (k70) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static k70 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k70) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k70 parseFrom(o42 o42Var) throws IOException {
        return (k70) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static k70 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (k70) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
