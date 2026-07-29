package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bx2 extends nq6<bx2, b> implements wx2 {
    private static final bx2 DEFAULT_INSTANCE;
    private static volatile y0c<bx2> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private cx7.k<yx2> rules_ = nq6.x();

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

    public static final class b extends nq6.b<bx2, b> implements wx2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRules(Iterable<? extends yx2> iterable) {
            e();
            ((bx2) this.b).addAllRules(iterable);
            return this;
        }

        public b addRules(yx2 yx2Var) {
            e();
            ((bx2) this.b).addRules(yx2Var);
            return this;
        }

        public b clearRules() {
            e();
            ((bx2) this.b).clearRules();
            return this;
        }

        @Override // defpackage.wx2
        public yx2 getRules(int i) {
            return ((bx2) this.b).getRules(i);
        }

        @Override // defpackage.wx2
        public int getRulesCount() {
            return ((bx2) this.b).getRulesCount();
        }

        @Override // defpackage.wx2
        public List<yx2> getRulesList() {
            return Collections.unmodifiableList(((bx2) this.b).getRulesList());
        }

        public b removeRules(int i) {
            e();
            ((bx2) this.b).removeRules(i);
            return this;
        }

        public b setRules(int i, yx2 yx2Var) {
            e();
            ((bx2) this.b).setRules(i, yx2Var);
            return this;
        }

        private b() {
            super(bx2.DEFAULT_INSTANCE);
        }

        public b addRules(int i, yx2 yx2Var) {
            e();
            ((bx2) this.b).addRules(i, yx2Var);
            return this;
        }

        public b setRules(int i, yx2.b bVar) {
            e();
            ((bx2) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addRules(yx2.b bVar) {
            e();
            ((bx2) this.b).addRules(bVar.build());
            return this;
        }

        public b addRules(int i, yx2.b bVar) {
            e();
            ((bx2) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        bx2 bx2Var = new bx2();
        DEFAULT_INSTANCE = bx2Var;
        nq6.h0(bx2.class, bx2Var);
    }

    private bx2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends yx2> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(yx2 yx2Var) {
        yx2Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(yx2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureRulesIsMutable() {
        cx7.k<yx2> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static bx2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bx2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bx2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bx2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bx2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bx2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, yx2 yx2Var) {
        yx2Var.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, yx2Var);
    }

    @Override // defpackage.wx2
    public yx2 getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.wx2
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.wx2
    public List<yx2> getRulesList() {
        return this.rules_;
    }

    public zx2 getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends zx2> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bx2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", yx2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bx2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bx2.class) {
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

    public static b newBuilder(bx2 bx2Var) {
        return DEFAULT_INSTANCE.o(bx2Var);
    }

    public static bx2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bx2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bx2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bx2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bx2 parseFrom(ui1 ui1Var) throws j18 {
        return (bx2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, yx2 yx2Var) {
        yx2Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, yx2Var);
    }

    public static bx2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bx2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bx2 parseFrom(byte[] bArr) throws j18 {
        return (bx2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bx2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bx2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bx2 parseFrom(InputStream inputStream) throws IOException {
        return (bx2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bx2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bx2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bx2 parseFrom(o42 o42Var) throws IOException {
        return (bx2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bx2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bx2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
