package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class kc4 extends nq6<kc4, b> implements lc4 {
    private static final kc4 DEFAULT_INSTANCE;
    public static final int DEPRECATION_DESCRIPTION_FIELD_NUMBER = 3;
    public static final int DESCRIPTION_FIELD_NUMBER = 2;
    private static volatile y0c<kc4> PARSER = null;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private String selector_ = "";
    private String description_ = "";
    private String deprecationDescription_ = "";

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

    public static final class b extends nq6.b<kc4, b> implements lc4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDeprecationDescription() {
            e();
            ((kc4) this.b).clearDeprecationDescription();
            return this;
        }

        public b clearDescription() {
            e();
            ((kc4) this.b).clearDescription();
            return this;
        }

        public b clearSelector() {
            e();
            ((kc4) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.lc4
        public String getDeprecationDescription() {
            return ((kc4) this.b).getDeprecationDescription();
        }

        @Override // defpackage.lc4
        public ui1 getDeprecationDescriptionBytes() {
            return ((kc4) this.b).getDeprecationDescriptionBytes();
        }

        @Override // defpackage.lc4
        public String getDescription() {
            return ((kc4) this.b).getDescription();
        }

        @Override // defpackage.lc4
        public ui1 getDescriptionBytes() {
            return ((kc4) this.b).getDescriptionBytes();
        }

        @Override // defpackage.lc4
        public String getSelector() {
            return ((kc4) this.b).getSelector();
        }

        @Override // defpackage.lc4
        public ui1 getSelectorBytes() {
            return ((kc4) this.b).getSelectorBytes();
        }

        public b setDeprecationDescription(String str) {
            e();
            ((kc4) this.b).setDeprecationDescription(str);
            return this;
        }

        public b setDeprecationDescriptionBytes(ui1 ui1Var) {
            e();
            ((kc4) this.b).setDeprecationDescriptionBytes(ui1Var);
            return this;
        }

        public b setDescription(String str) {
            e();
            ((kc4) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((kc4) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((kc4) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((kc4) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(kc4.DEFAULT_INSTANCE);
        }
    }

    static {
        kc4 kc4Var = new kc4();
        DEFAULT_INSTANCE = kc4Var;
        nq6.h0(kc4.class, kc4Var);
    }

    private kc4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeprecationDescription() {
        this.deprecationDescription_ = getDefaultInstance().getDeprecationDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    public static kc4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static kc4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (kc4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static kc4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (kc4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<kc4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeprecationDescription(String str) {
        str.getClass();
        this.deprecationDescription_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeprecationDescriptionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.deprecationDescription_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescription(String str) {
        str.getClass();
        this.description_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.description_ = ui1Var.toStringUtf8();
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

    @Override // defpackage.lc4
    public String getDeprecationDescription() {
        return this.deprecationDescription_;
    }

    @Override // defpackage.lc4
    public ui1 getDeprecationDescriptionBytes() {
        return ui1.copyFromUtf8(this.deprecationDescription_);
    }

    @Override // defpackage.lc4
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.lc4
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.lc4
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.lc4
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new kc4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"selector_", "description_", "deprecationDescription_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<kc4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (kc4.class) {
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

    public static b newBuilder(kc4 kc4Var) {
        return DEFAULT_INSTANCE.o(kc4Var);
    }

    public static kc4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kc4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kc4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (kc4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static kc4 parseFrom(ui1 ui1Var) throws j18 {
        return (kc4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static kc4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (kc4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static kc4 parseFrom(byte[] bArr) throws j18 {
        return (kc4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static kc4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (kc4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static kc4 parseFrom(InputStream inputStream) throws IOException {
        return (kc4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static kc4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kc4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kc4 parseFrom(o42 o42Var) throws IOException {
        return (kc4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static kc4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (kc4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
