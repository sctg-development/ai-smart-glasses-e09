package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class vg8 extends nq6<vg8, b> implements wg8 {
    private static final vg8 DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile y0c<vg8> PARSER = null;
    public static final int VALUE_TYPE_FIELD_NUMBER = 2;
    private int valueType_;
    private String key_ = "";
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

    public static final class b extends nq6.b<vg8, b> implements wg8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDescription() {
            e();
            ((vg8) this.b).clearDescription();
            return this;
        }

        public b clearKey() {
            e();
            ((vg8) this.b).clearKey();
            return this;
        }

        public b clearValueType() {
            e();
            ((vg8) this.b).clearValueType();
            return this;
        }

        @Override // defpackage.wg8
        public String getDescription() {
            return ((vg8) this.b).getDescription();
        }

        @Override // defpackage.wg8
        public ui1 getDescriptionBytes() {
            return ((vg8) this.b).getDescriptionBytes();
        }

        @Override // defpackage.wg8
        public String getKey() {
            return ((vg8) this.b).getKey();
        }

        @Override // defpackage.wg8
        public ui1 getKeyBytes() {
            return ((vg8) this.b).getKeyBytes();
        }

        @Override // defpackage.wg8
        public c getValueType() {
            return ((vg8) this.b).getValueType();
        }

        @Override // defpackage.wg8
        public int getValueTypeValue() {
            return ((vg8) this.b).getValueTypeValue();
        }

        public b setDescription(String str) {
            e();
            ((vg8) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((vg8) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setKey(String str) {
            e();
            ((vg8) this.b).setKey(str);
            return this;
        }

        public b setKeyBytes(ui1 ui1Var) {
            e();
            ((vg8) this.b).setKeyBytes(ui1Var);
            return this;
        }

        public b setValueType(c cVar) {
            e();
            ((vg8) this.b).setValueType(cVar);
            return this;
        }

        public b setValueTypeValue(int i) {
            e();
            ((vg8) this.b).setValueTypeValue(i);
            return this;
        }

        private b() {
            super(vg8.DEFAULT_INSTANCE);
        }
    }

    public enum c implements cx7.d {
        STRING(0),
        BOOL(1),
        INT64(2),
        UNRECOGNIZED(-1);

        public static final int C = 2;
        public static final cx7.e<c> F = new a();
        public static final int f = 0;
        public static final int m = 1;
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
                return STRING;
            }
            if (i == 1) {
                return BOOL;
            }
            if (i != 2) {
                return null;
            }
            return INT64;
        }

        public static cx7.e<c> internalGetValueMap() {
            return F;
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
        vg8 vg8Var = new vg8();
        DEFAULT_INSTANCE = vg8Var;
        nq6.h0(vg8.class, vg8Var);
    }

    private vg8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = getDefaultInstance().getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValueType() {
        this.valueType_ = 0;
    }

    public static vg8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vg8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vg8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vg8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vg8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vg8> parser() {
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
    public void setKey(String str) {
        str.getClass();
        this.key_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.key_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueType(c cVar) {
        this.valueType_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueTypeValue(int i) {
        this.valueType_ = i;
    }

    @Override // defpackage.wg8
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.wg8
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.wg8
    public String getKey() {
        return this.key_;
    }

    @Override // defpackage.wg8
    public ui1 getKeyBytes() {
        return ui1.copyFromUtf8(this.key_);
    }

    @Override // defpackage.wg8
    public c getValueType() {
        c cVarForNumber = c.forNumber(this.valueType_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.wg8
    public int getValueTypeValue() {
        return this.valueType_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vg8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003Ȉ", new Object[]{"key_", "valueType_", "description_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vg8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vg8.class) {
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

    public static b newBuilder(vg8 vg8Var) {
        return DEFAULT_INSTANCE.o(vg8Var);
    }

    public static vg8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vg8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vg8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vg8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vg8 parseFrom(ui1 ui1Var) throws j18 {
        return (vg8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static vg8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vg8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vg8 parseFrom(byte[] bArr) throws j18 {
        return (vg8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vg8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vg8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vg8 parseFrom(InputStream inputStream) throws IOException {
        return (vg8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vg8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vg8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vg8 parseFrom(o42 o42Var) throws IOException {
        return (vg8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vg8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vg8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
