package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class gi extends nq6<gi, b> implements hi {
    private static final gi DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 2;
    private static volatile y0c<gi> PARSER;
    private String description_ = "";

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

    public static final class b extends nq6.b<gi, b> implements hi {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDescription() {
            e();
            ((gi) this.b).clearDescription();
            return this;
        }

        @Override // defpackage.hi
        public String getDescription() {
            return ((gi) this.b).getDescription();
        }

        @Override // defpackage.hi
        public ui1 getDescriptionBytes() {
            return ((gi) this.b).getDescriptionBytes();
        }

        public b setDescription(String str) {
            e();
            ((gi) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((gi) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        private b() {
            super(gi.DEFAULT_INSTANCE);
        }
    }

    static {
        gi giVar = new gi();
        DEFAULT_INSTANCE = giVar;
        nq6.h0(gi.class, giVar);
    }

    private gi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    public static gi getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gi parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gi) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gi parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gi) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gi> parser() {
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

    @Override // defpackage.hi
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.hi
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gi();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"description_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gi> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gi.class) {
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

    public static b newBuilder(gi giVar) {
        return DEFAULT_INSTANCE.o(giVar);
    }

    public static gi parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gi) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gi parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gi) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gi parseFrom(ui1 ui1Var) throws j18 {
        return (gi) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static gi parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gi) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gi parseFrom(byte[] bArr) throws j18 {
        return (gi) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gi parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gi) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gi parseFrom(InputStream inputStream) throws IOException {
        return (gi) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gi parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gi) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gi parseFrom(o42 o42Var) throws IOException {
        return (gi) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gi parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gi) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
