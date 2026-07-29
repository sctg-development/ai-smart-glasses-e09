package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class f15 extends nq6<f15, b> implements h15 {
    public static final int COUNT_FIELD_NUMBER = 2;
    private static final f15 DEFAULT_INSTANCE;
    private static volatile y0c<f15> PARSER = null;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    public static final int UNCHANGED_NAMES_FIELD_NUMBER = 3;
    private int bitField0_;
    private int count_;
    private int targetId_;
    private v61 unchangedNames_;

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

    public static final class b extends nq6.b<f15, b> implements h15 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCount() {
            e();
            ((f15) this.b).clearCount();
            return this;
        }

        public b clearTargetId() {
            e();
            ((f15) this.b).clearTargetId();
            return this;
        }

        public b clearUnchangedNames() {
            e();
            ((f15) this.b).clearUnchangedNames();
            return this;
        }

        @Override // defpackage.h15
        public int getCount() {
            return ((f15) this.b).getCount();
        }

        @Override // defpackage.h15
        public int getTargetId() {
            return ((f15) this.b).getTargetId();
        }

        @Override // defpackage.h15
        public v61 getUnchangedNames() {
            return ((f15) this.b).getUnchangedNames();
        }

        @Override // defpackage.h15
        public boolean hasUnchangedNames() {
            return ((f15) this.b).hasUnchangedNames();
        }

        public b mergeUnchangedNames(v61 v61Var) {
            e();
            ((f15) this.b).mergeUnchangedNames(v61Var);
            return this;
        }

        public b setCount(int i) {
            e();
            ((f15) this.b).setCount(i);
            return this;
        }

        public b setTargetId(int i) {
            e();
            ((f15) this.b).setTargetId(i);
            return this;
        }

        public b setUnchangedNames(v61 v61Var) {
            e();
            ((f15) this.b).setUnchangedNames(v61Var);
            return this;
        }

        private b() {
            super(f15.DEFAULT_INSTANCE);
        }

        public b setUnchangedNames(v61.b bVar) {
            e();
            ((f15) this.b).setUnchangedNames(bVar.build());
            return this;
        }
    }

    static {
        f15 f15Var = new f15();
        DEFAULT_INSTANCE = f15Var;
        nq6.h0(f15.class, f15Var);
    }

    private f15() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCount() {
        this.count_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetId() {
        this.targetId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnchangedNames() {
        this.unchangedNames_ = null;
        this.bitField0_ &= -2;
    }

    public static f15 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUnchangedNames(v61 v61Var) {
        v61Var.getClass();
        v61 v61Var2 = this.unchangedNames_;
        if (v61Var2 == null || v61Var2 == v61.getDefaultInstance()) {
            this.unchangedNames_ = v61Var;
        } else {
            this.unchangedNames_ = v61.newBuilder(this.unchangedNames_).mergeFrom(v61Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static f15 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (f15) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static f15 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (f15) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<f15> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCount(int i) {
        this.count_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetId(int i) {
        this.targetId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnchangedNames(v61 v61Var) {
        v61Var.getClass();
        this.unchangedNames_ = v61Var;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.h15
    public int getCount() {
        return this.count_;
    }

    @Override // defpackage.h15
    public int getTargetId() {
        return this.targetId_;
    }

    @Override // defpackage.h15
    public v61 getUnchangedNames() {
        v61 v61Var = this.unchangedNames_;
        return v61Var == null ? v61.getDefaultInstance() : v61Var;
    }

    @Override // defpackage.h15
    public boolean hasUnchangedNames() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new f15();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "targetId_", "count_", "unchangedNames_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<f15> cVar = PARSER;
                if (cVar == null) {
                    synchronized (f15.class) {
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

    public static b newBuilder(f15 f15Var) {
        return DEFAULT_INSTANCE.o(f15Var);
    }

    public static f15 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (f15) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static f15 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (f15) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static f15 parseFrom(ui1 ui1Var) throws j18 {
        return (f15) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static f15 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (f15) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static f15 parseFrom(byte[] bArr) throws j18 {
        return (f15) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static f15 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (f15) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static f15 parseFrom(InputStream inputStream) throws IOException {
        return (f15) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static f15 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (f15) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static f15 parseFrom(o42 o42Var) throws IOException {
        return (f15) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static f15 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (f15) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
