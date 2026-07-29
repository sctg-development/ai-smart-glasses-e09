package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class lxc extends nq6<lxc, b> implements mxc {
    private static final lxc DEFAULT_INSTANCE;
    private static volatile y0c<lxc> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 1;
    private cx7.k<rxc> properties_ = nq6.x();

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

    public static final class b extends nq6.b<lxc, b> implements mxc {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllProperties(Iterable<? extends rxc> iterable) {
            e();
            ((lxc) this.b).addAllProperties(iterable);
            return this;
        }

        public b addProperties(rxc rxcVar) {
            e();
            ((lxc) this.b).addProperties(rxcVar);
            return this;
        }

        public b clearProperties() {
            e();
            ((lxc) this.b).clearProperties();
            return this;
        }

        @Override // defpackage.mxc
        public rxc getProperties(int i) {
            return ((lxc) this.b).getProperties(i);
        }

        @Override // defpackage.mxc
        public int getPropertiesCount() {
            return ((lxc) this.b).getPropertiesCount();
        }

        @Override // defpackage.mxc
        public List<rxc> getPropertiesList() {
            return Collections.unmodifiableList(((lxc) this.b).getPropertiesList());
        }

        public b removeProperties(int i) {
            e();
            ((lxc) this.b).removeProperties(i);
            return this;
        }

        public b setProperties(int i, rxc rxcVar) {
            e();
            ((lxc) this.b).setProperties(i, rxcVar);
            return this;
        }

        private b() {
            super(lxc.DEFAULT_INSTANCE);
        }

        public b addProperties(int i, rxc rxcVar) {
            e();
            ((lxc) this.b).addProperties(i, rxcVar);
            return this;
        }

        public b setProperties(int i, rxc.b bVar) {
            e();
            ((lxc) this.b).setProperties(i, bVar.build());
            return this;
        }

        public b addProperties(rxc.b bVar) {
            e();
            ((lxc) this.b).addProperties(bVar.build());
            return this;
        }

        public b addProperties(int i, rxc.b bVar) {
            e();
            ((lxc) this.b).addProperties(i, bVar.build());
            return this;
        }
    }

    static {
        lxc lxcVar = new lxc();
        DEFAULT_INSTANCE = lxcVar;
        nq6.h0(lxc.class, lxcVar);
    }

    private lxc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProperties(Iterable<? extends rxc> iterable) {
        ensurePropertiesIsMutable();
        e3.b(iterable, this.properties_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProperties(rxc rxcVar) {
        rxcVar.getClass();
        ensurePropertiesIsMutable();
        this.properties_.add(rxcVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProperties() {
        this.properties_ = nq6.x();
    }

    private void ensurePropertiesIsMutable() {
        cx7.k<rxc> kVar = this.properties_;
        if (kVar.isModifiable()) {
            return;
        }
        this.properties_ = nq6.P(kVar);
    }

    public static lxc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static lxc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (lxc) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static lxc parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (lxc) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<lxc> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProperties(int i) {
        ensurePropertiesIsMutable();
        this.properties_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProperties(int i, rxc rxcVar) {
        rxcVar.getClass();
        ensurePropertiesIsMutable();
        this.properties_.set(i, rxcVar);
    }

    @Override // defpackage.mxc
    public rxc getProperties(int i) {
        return this.properties_.get(i);
    }

    @Override // defpackage.mxc
    public int getPropertiesCount() {
        return this.properties_.size();
    }

    @Override // defpackage.mxc
    public List<rxc> getPropertiesList() {
        return this.properties_;
    }

    public cyc getPropertiesOrBuilder(int i) {
        return this.properties_.get(i);
    }

    public List<? extends cyc> getPropertiesOrBuilderList() {
        return this.properties_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new lxc();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"properties_", rxc.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<lxc> cVar = PARSER;
                if (cVar == null) {
                    synchronized (lxc.class) {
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

    public static b newBuilder(lxc lxcVar) {
        return DEFAULT_INSTANCE.o(lxcVar);
    }

    public static lxc parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lxc) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lxc parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (lxc) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static lxc parseFrom(ui1 ui1Var) throws j18 {
        return (lxc) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProperties(int i, rxc rxcVar) {
        rxcVar.getClass();
        ensurePropertiesIsMutable();
        this.properties_.add(i, rxcVar);
    }

    public static lxc parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (lxc) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static lxc parseFrom(byte[] bArr) throws j18 {
        return (lxc) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static lxc parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (lxc) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static lxc parseFrom(InputStream inputStream) throws IOException {
        return (lxc) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static lxc parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lxc) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lxc parseFrom(o42 o42Var) throws IOException {
        return (lxc) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static lxc parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (lxc) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
