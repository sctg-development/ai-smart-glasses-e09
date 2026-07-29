package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class k29 extends nq6<k29, b> implements l29 {
    private static final k29 DEFAULT_INSTANCE;
    public static final int LOCALE_FIELD_NUMBER = 1;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile y0c<k29> PARSER;
    private String locale_ = "";
    private String message_ = "";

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

    public static final class b extends nq6.b<k29, b> implements l29 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLocale() {
            e();
            ((k29) this.b).clearLocale();
            return this;
        }

        public b clearMessage() {
            e();
            ((k29) this.b).clearMessage();
            return this;
        }

        @Override // defpackage.l29
        public String getLocale() {
            return ((k29) this.b).getLocale();
        }

        @Override // defpackage.l29
        public ui1 getLocaleBytes() {
            return ((k29) this.b).getLocaleBytes();
        }

        @Override // defpackage.l29
        public String getMessage() {
            return ((k29) this.b).getMessage();
        }

        @Override // defpackage.l29
        public ui1 getMessageBytes() {
            return ((k29) this.b).getMessageBytes();
        }

        public b setLocale(String str) {
            e();
            ((k29) this.b).setLocale(str);
            return this;
        }

        public b setLocaleBytes(ui1 ui1Var) {
            e();
            ((k29) this.b).setLocaleBytes(ui1Var);
            return this;
        }

        public b setMessage(String str) {
            e();
            ((k29) this.b).setMessage(str);
            return this;
        }

        public b setMessageBytes(ui1 ui1Var) {
            e();
            ((k29) this.b).setMessageBytes(ui1Var);
            return this;
        }

        private b() {
            super(k29.DEFAULT_INSTANCE);
        }
    }

    static {
        k29 k29Var = new k29();
        DEFAULT_INSTANCE = k29Var;
        nq6.h0(k29.class, k29Var);
    }

    private k29() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocale() {
        this.locale_ = getDefaultInstance().getLocale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
    }

    public static k29 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static k29 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (k29) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static k29 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (k29) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<k29> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocale(String str) {
        str.getClass();
        this.locale_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocaleBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.locale_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessage(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.message_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.l29
    public String getLocale() {
        return this.locale_;
    }

    @Override // defpackage.l29
    public ui1 getLocaleBytes() {
        return ui1.copyFromUtf8(this.locale_);
    }

    @Override // defpackage.l29
    public String getMessage() {
        return this.message_;
    }

    @Override // defpackage.l29
    public ui1 getMessageBytes() {
        return ui1.copyFromUtf8(this.message_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new k29();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"locale_", "message_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<k29> cVar = PARSER;
                if (cVar == null) {
                    synchronized (k29.class) {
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

    public static b newBuilder(k29 k29Var) {
        return DEFAULT_INSTANCE.o(k29Var);
    }

    public static k29 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k29) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k29 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (k29) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static k29 parseFrom(ui1 ui1Var) throws j18 {
        return (k29) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static k29 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (k29) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static k29 parseFrom(byte[] bArr) throws j18 {
        return (k29) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static k29 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (k29) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static k29 parseFrom(InputStream inputStream) throws IOException {
        return (k29) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static k29 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (k29) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static k29 parseFrom(o42 o42Var) throws IOException {
        return (k29) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static k29 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (k29) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
