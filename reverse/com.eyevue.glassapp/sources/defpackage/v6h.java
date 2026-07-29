package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class v6h extends nq6<v6h, b> implements w6h {
    public static final int ALLOW_UNREGISTERED_CALLS_FIELD_NUMBER = 2;
    private static final v6h DEFAULT_INSTANCE;
    private static volatile y0c<v6h> PARSER = null;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    public static final int SKIP_SERVICE_CONTROL_FIELD_NUMBER = 3;
    private boolean allowUnregisteredCalls_;
    private String selector_ = "";
    private boolean skipServiceControl_;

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

    public static final class b extends nq6.b<v6h, b> implements w6h {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearAllowUnregisteredCalls() {
            e();
            ((v6h) this.b).clearAllowUnregisteredCalls();
            return this;
        }

        public b clearSelector() {
            e();
            ((v6h) this.b).clearSelector();
            return this;
        }

        public b clearSkipServiceControl() {
            e();
            ((v6h) this.b).clearSkipServiceControl();
            return this;
        }

        @Override // defpackage.w6h
        public boolean getAllowUnregisteredCalls() {
            return ((v6h) this.b).getAllowUnregisteredCalls();
        }

        @Override // defpackage.w6h
        public String getSelector() {
            return ((v6h) this.b).getSelector();
        }

        @Override // defpackage.w6h
        public ui1 getSelectorBytes() {
            return ((v6h) this.b).getSelectorBytes();
        }

        @Override // defpackage.w6h
        public boolean getSkipServiceControl() {
            return ((v6h) this.b).getSkipServiceControl();
        }

        public b setAllowUnregisteredCalls(boolean z) {
            e();
            ((v6h) this.b).setAllowUnregisteredCalls(z);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((v6h) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((v6h) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        public b setSkipServiceControl(boolean z) {
            e();
            ((v6h) this.b).setSkipServiceControl(z);
            return this;
        }

        private b() {
            super(v6h.DEFAULT_INSTANCE);
        }
    }

    static {
        v6h v6hVar = new v6h();
        DEFAULT_INSTANCE = v6hVar;
        nq6.h0(v6h.class, v6hVar);
    }

    private v6h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowUnregisteredCalls() {
        this.allowUnregisteredCalls_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkipServiceControl() {
        this.skipServiceControl_ = false;
    }

    public static v6h getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static v6h parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (v6h) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static v6h parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (v6h) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<v6h> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowUnregisteredCalls(boolean z) {
        this.allowUnregisteredCalls_ = z;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkipServiceControl(boolean z) {
        this.skipServiceControl_ = z;
    }

    @Override // defpackage.w6h
    public boolean getAllowUnregisteredCalls() {
        return this.allowUnregisteredCalls_;
    }

    @Override // defpackage.w6h
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.w6h
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.w6h
    public boolean getSkipServiceControl() {
        return this.skipServiceControl_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new v6h();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0007\u0003\u0007", new Object[]{"selector_", "allowUnregisteredCalls_", "skipServiceControl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<v6h> cVar = PARSER;
                if (cVar == null) {
                    synchronized (v6h.class) {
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

    public static b newBuilder(v6h v6hVar) {
        return DEFAULT_INSTANCE.o(v6hVar);
    }

    public static v6h parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (v6h) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static v6h parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (v6h) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static v6h parseFrom(ui1 ui1Var) throws j18 {
        return (v6h) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static v6h parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (v6h) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static v6h parseFrom(byte[] bArr) throws j18 {
        return (v6h) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static v6h parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (v6h) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static v6h parseFrom(InputStream inputStream) throws IOException {
        return (v6h) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static v6h parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (v6h) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static v6h parseFrom(o42 o42Var) throws IOException {
        return (v6h) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static v6h parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (v6h) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
