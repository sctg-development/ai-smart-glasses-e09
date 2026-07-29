package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class rxc extends nq6<rxc, b> implements cyc {
    private static final rxc DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<rxc> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 2;
    private int type_;
    private String name_ = "";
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

    public static final class b extends nq6.b<rxc, b> implements cyc {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDescription() {
            e();
            ((rxc) this.b).clearDescription();
            return this;
        }

        public b clearName() {
            e();
            ((rxc) this.b).clearName();
            return this;
        }

        public b clearType() {
            e();
            ((rxc) this.b).clearType();
            return this;
        }

        @Override // defpackage.cyc
        public String getDescription() {
            return ((rxc) this.b).getDescription();
        }

        @Override // defpackage.cyc
        public ui1 getDescriptionBytes() {
            return ((rxc) this.b).getDescriptionBytes();
        }

        @Override // defpackage.cyc
        public String getName() {
            return ((rxc) this.b).getName();
        }

        @Override // defpackage.cyc
        public ui1 getNameBytes() {
            return ((rxc) this.b).getNameBytes();
        }

        @Override // defpackage.cyc
        public c getType() {
            return ((rxc) this.b).getType();
        }

        @Override // defpackage.cyc
        public int getTypeValue() {
            return ((rxc) this.b).getTypeValue();
        }

        public b setDescription(String str) {
            e();
            ((rxc) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((rxc) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((rxc) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((rxc) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setType(c cVar) {
            e();
            ((rxc) this.b).setType(cVar);
            return this;
        }

        public b setTypeValue(int i) {
            e();
            ((rxc) this.b).setTypeValue(i);
            return this;
        }

        private b() {
            super(rxc.DEFAULT_INSTANCE);
        }
    }

    public enum c implements cx7.d {
        UNSPECIFIED(0),
        INT64(1),
        BOOL(2),
        STRING(3),
        DOUBLE(4),
        UNRECOGNIZED(-1);

        public static final int C = 0;
        public static final int F = 1;
        public static final int H = 2;
        public static final int L = 3;
        public static final int M = 4;
        public static final cx7.e<c> N = new a();
        public final int a;

        public class a implements cx7.e<c> {
            @Override // cx7.e
            public c findValueByNumber(int i) {
                return c.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return c.forNumber(i) != null;
            }
        }

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return UNSPECIFIED;
            }
            if (i == 1) {
                return INT64;
            }
            if (i == 2) {
                return BOOL;
            }
            if (i == 3) {
                return STRING;
            }
            if (i != 4) {
                return null;
            }
            return DOUBLE;
        }

        public static cx7.e<c> internalGetValueMap() {
            return N;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        rxc rxcVar = new rxc();
        DEFAULT_INSTANCE = rxcVar;
        nq6.h0(rxc.class, rxcVar);
    }

    private rxc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static rxc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static rxc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (rxc) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static rxc parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (rxc) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<rxc> parser() {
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
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(c cVar) {
        this.type_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    @Override // defpackage.cyc
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.cyc
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.cyc
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.cyc
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.cyc
    public c getType() {
        c cVarForNumber = c.forNumber(this.type_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.cyc
    public int getTypeValue() {
        return this.type_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new rxc();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003Ȉ", new Object[]{"name_", "type_", "description_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<rxc> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rxc.class) {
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

    public static b newBuilder(rxc rxcVar) {
        return DEFAULT_INSTANCE.o(rxcVar);
    }

    public static rxc parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rxc) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rxc parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (rxc) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static rxc parseFrom(ui1 ui1Var) throws j18 {
        return (rxc) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static rxc parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (rxc) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static rxc parseFrom(byte[] bArr) throws j18 {
        return (rxc) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static rxc parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (rxc) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static rxc parseFrom(InputStream inputStream) throws IOException {
        return (rxc) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static rxc parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rxc) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rxc parseFrom(o42 o42Var) throws IOException {
        return (rxc) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static rxc parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (rxc) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
