package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class spc extends nq6<spc, b> implements xpc {
    private static final spc DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile y0c<spc> PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_ = 0;
    private Object conditionType_;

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

    public static final class b extends nq6.b<spc, b> implements xpc {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearConditionType() {
            e();
            ((spc) this.b).clearConditionType();
            return this;
        }

        public b clearExists() {
            e();
            ((spc) this.b).clearExists();
            return this;
        }

        public b clearUpdateTime() {
            e();
            ((spc) this.b).clearUpdateTime();
            return this;
        }

        @Override // defpackage.xpc
        public c getConditionTypeCase() {
            return ((spc) this.b).getConditionTypeCase();
        }

        @Override // defpackage.xpc
        public boolean getExists() {
            return ((spc) this.b).getExists();
        }

        @Override // defpackage.xpc
        public scg getUpdateTime() {
            return ((spc) this.b).getUpdateTime();
        }

        @Override // defpackage.xpc
        public boolean hasExists() {
            return ((spc) this.b).hasExists();
        }

        @Override // defpackage.xpc
        public boolean hasUpdateTime() {
            return ((spc) this.b).hasUpdateTime();
        }

        public b mergeUpdateTime(scg scgVar) {
            e();
            ((spc) this.b).mergeUpdateTime(scgVar);
            return this;
        }

        public b setExists(boolean z) {
            e();
            ((spc) this.b).setExists(z);
            return this;
        }

        public b setUpdateTime(scg scgVar) {
            e();
            ((spc) this.b).setUpdateTime(scgVar);
            return this;
        }

        private b() {
            super(spc.DEFAULT_INSTANCE);
        }

        public b setUpdateTime(scg.b bVar) {
            e();
            ((spc) this.b).setUpdateTime(bVar.build());
            return this;
        }
    }

    public enum c {
        EXISTS(1),
        UPDATE_TIME(2),
        CONDITIONTYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return CONDITIONTYPE_NOT_SET;
            }
            if (i == 1) {
                return EXISTS;
            }
            if (i != 2) {
                return null;
            }
            return UPDATE_TIME;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        spc spcVar = new spc();
        DEFAULT_INSTANCE = spcVar;
        nq6.h0(spc.class, spcVar);
    }

    private spc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConditionType() {
        this.conditionTypeCase_ = 0;
        this.conditionType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExists() {
        if (this.conditionTypeCase_ == 1) {
            this.conditionTypeCase_ = 0;
            this.conditionType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateTime() {
        if (this.conditionTypeCase_ == 2) {
            this.conditionTypeCase_ = 0;
            this.conditionType_ = null;
        }
    }

    public static spc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdateTime(scg scgVar) {
        scgVar.getClass();
        if (this.conditionTypeCase_ != 2 || this.conditionType_ == scg.getDefaultInstance()) {
            this.conditionType_ = scgVar;
        } else {
            this.conditionType_ = scg.newBuilder((scg) this.conditionType_).mergeFrom(scgVar).buildPartial();
        }
        this.conditionTypeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static spc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (spc) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static spc parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (spc) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<spc> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExists(boolean z) {
        this.conditionTypeCase_ = 1;
        this.conditionType_ = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateTime(scg scgVar) {
        scgVar.getClass();
        this.conditionType_ = scgVar;
        this.conditionTypeCase_ = 2;
    }

    @Override // defpackage.xpc
    public c getConditionTypeCase() {
        return c.forNumber(this.conditionTypeCase_);
    }

    @Override // defpackage.xpc
    public boolean getExists() {
        if (this.conditionTypeCase_ == 1) {
            return ((Boolean) this.conditionType_).booleanValue();
        }
        return false;
    }

    @Override // defpackage.xpc
    public scg getUpdateTime() {
        return this.conditionTypeCase_ == 2 ? (scg) this.conditionType_ : scg.getDefaultInstance();
    }

    @Override // defpackage.xpc
    public boolean hasExists() {
        return this.conditionTypeCase_ == 1;
    }

    @Override // defpackage.xpc
    public boolean hasUpdateTime() {
        return this.conditionTypeCase_ == 2;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new spc();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<spc> cVar = PARSER;
                if (cVar == null) {
                    synchronized (spc.class) {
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

    public static b newBuilder(spc spcVar) {
        return DEFAULT_INSTANCE.o(spcVar);
    }

    public static spc parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (spc) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static spc parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (spc) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static spc parseFrom(ui1 ui1Var) throws j18 {
        return (spc) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static spc parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (spc) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static spc parseFrom(byte[] bArr) throws j18 {
        return (spc) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static spc parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (spc) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static spc parseFrom(InputStream inputStream) throws IOException {
        return (spc) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static spc parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (spc) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static spc parseFrom(o42 o42Var) throws IOException {
        return (spc) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static spc parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (spc) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
