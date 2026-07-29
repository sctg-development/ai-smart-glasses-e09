package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class h75 extends nq6<h75, b> implements i75 {
    private static final h75 DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int EXPRESSION_FIELD_NUMBER = 1;
    public static final int LOCATION_FIELD_NUMBER = 4;
    private static volatile y0c<h75> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 2;
    private String expression_ = "";
    private String title_ = "";
    private String description_ = "";
    private String location_ = "";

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

    public static final class b extends nq6.b<h75, b> implements i75 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDescription() {
            e();
            ((h75) this.b).clearDescription();
            return this;
        }

        public b clearExpression() {
            e();
            ((h75) this.b).clearExpression();
            return this;
        }

        public b clearLocation() {
            e();
            ((h75) this.b).clearLocation();
            return this;
        }

        public b clearTitle() {
            e();
            ((h75) this.b).clearTitle();
            return this;
        }

        @Override // defpackage.i75
        public String getDescription() {
            return ((h75) this.b).getDescription();
        }

        @Override // defpackage.i75
        public ui1 getDescriptionBytes() {
            return ((h75) this.b).getDescriptionBytes();
        }

        @Override // defpackage.i75
        public String getExpression() {
            return ((h75) this.b).getExpression();
        }

        @Override // defpackage.i75
        public ui1 getExpressionBytes() {
            return ((h75) this.b).getExpressionBytes();
        }

        @Override // defpackage.i75
        public String getLocation() {
            return ((h75) this.b).getLocation();
        }

        @Override // defpackage.i75
        public ui1 getLocationBytes() {
            return ((h75) this.b).getLocationBytes();
        }

        @Override // defpackage.i75
        public String getTitle() {
            return ((h75) this.b).getTitle();
        }

        @Override // defpackage.i75
        public ui1 getTitleBytes() {
            return ((h75) this.b).getTitleBytes();
        }

        public b setDescription(String str) {
            e();
            ((h75) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((h75) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setExpression(String str) {
            e();
            ((h75) this.b).setExpression(str);
            return this;
        }

        public b setExpressionBytes(ui1 ui1Var) {
            e();
            ((h75) this.b).setExpressionBytes(ui1Var);
            return this;
        }

        public b setLocation(String str) {
            e();
            ((h75) this.b).setLocation(str);
            return this;
        }

        public b setLocationBytes(ui1 ui1Var) {
            e();
            ((h75) this.b).setLocationBytes(ui1Var);
            return this;
        }

        public b setTitle(String str) {
            e();
            ((h75) this.b).setTitle(str);
            return this;
        }

        public b setTitleBytes(ui1 ui1Var) {
            e();
            ((h75) this.b).setTitleBytes(ui1Var);
            return this;
        }

        private b() {
            super(h75.DEFAULT_INSTANCE);
        }
    }

    static {
        h75 h75Var = new h75();
        DEFAULT_INSTANCE = h75Var;
        nq6.h0(h75.class, h75Var);
    }

    private h75() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExpression() {
        this.expression_ = getDefaultInstance().getExpression();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocation() {
        this.location_ = getDefaultInstance().getLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    public static h75 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static h75 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (h75) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static h75 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (h75) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<h75> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setExpression(String str) {
        str.getClass();
        this.expression_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExpressionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.expression_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocation(String str) {
        str.getClass();
        this.location_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocationBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.location_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.title_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.i75
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.i75
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.i75
    public String getExpression() {
        return this.expression_;
    }

    @Override // defpackage.i75
    public ui1 getExpressionBytes() {
        return ui1.copyFromUtf8(this.expression_);
    }

    @Override // defpackage.i75
    public String getLocation() {
        return this.location_;
    }

    @Override // defpackage.i75
    public ui1 getLocationBytes() {
        return ui1.copyFromUtf8(this.location_);
    }

    @Override // defpackage.i75
    public String getTitle() {
        return this.title_;
    }

    @Override // defpackage.i75
    public ui1 getTitleBytes() {
        return ui1.copyFromUtf8(this.title_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new h75();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"expression_", "title_", "description_", "location_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<h75> cVar = PARSER;
                if (cVar == null) {
                    synchronized (h75.class) {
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

    public static b newBuilder(h75 h75Var) {
        return DEFAULT_INSTANCE.o(h75Var);
    }

    public static h75 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (h75) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static h75 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (h75) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static h75 parseFrom(ui1 ui1Var) throws j18 {
        return (h75) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static h75 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (h75) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static h75 parseFrom(byte[] bArr) throws j18 {
        return (h75) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static h75 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (h75) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static h75 parseFrom(InputStream inputStream) throws IOException {
        return (h75) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static h75 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (h75) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static h75 parseFrom(o42 o42Var) throws IOException {
        return (h75) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static h75 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (h75) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
