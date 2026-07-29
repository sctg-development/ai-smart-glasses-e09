package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class vl0 extends nq6<vl0, b> implements xl0 {
    private static final vl0 DEFAULT_INSTANCE;
    private static volatile y0c<vl0> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private cx7.k<dm0> rules_ = nq6.x();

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

    public static final class b extends nq6.b<vl0, b> implements xl0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRules(Iterable<? extends dm0> iterable) {
            e();
            ((vl0) this.b).addAllRules(iterable);
            return this;
        }

        public b addRules(dm0 dm0Var) {
            e();
            ((vl0) this.b).addRules(dm0Var);
            return this;
        }

        public b clearRules() {
            e();
            ((vl0) this.b).clearRules();
            return this;
        }

        @Override // defpackage.xl0
        public dm0 getRules(int i) {
            return ((vl0) this.b).getRules(i);
        }

        @Override // defpackage.xl0
        public int getRulesCount() {
            return ((vl0) this.b).getRulesCount();
        }

        @Override // defpackage.xl0
        public List<dm0> getRulesList() {
            return Collections.unmodifiableList(((vl0) this.b).getRulesList());
        }

        public b removeRules(int i) {
            e();
            ((vl0) this.b).removeRules(i);
            return this;
        }

        public b setRules(int i, dm0 dm0Var) {
            e();
            ((vl0) this.b).setRules(i, dm0Var);
            return this;
        }

        private b() {
            super(vl0.DEFAULT_INSTANCE);
        }

        public b addRules(int i, dm0 dm0Var) {
            e();
            ((vl0) this.b).addRules(i, dm0Var);
            return this;
        }

        public b setRules(int i, dm0.c cVar) {
            e();
            ((vl0) this.b).setRules(i, cVar.build());
            return this;
        }

        public b addRules(dm0.c cVar) {
            e();
            ((vl0) this.b).addRules(cVar.build());
            return this;
        }

        public b addRules(int i, dm0.c cVar) {
            e();
            ((vl0) this.b).addRules(i, cVar.build());
            return this;
        }
    }

    static {
        vl0 vl0Var = new vl0();
        DEFAULT_INSTANCE = vl0Var;
        nq6.h0(vl0.class, vl0Var);
    }

    private vl0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends dm0> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(dm0 dm0Var) {
        dm0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(dm0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureRulesIsMutable() {
        cx7.k<dm0> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static vl0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vl0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vl0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vl0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vl0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vl0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, dm0 dm0Var) {
        dm0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, dm0Var);
    }

    @Override // defpackage.xl0
    public dm0 getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.xl0
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.xl0
    public List<dm0> getRulesList() {
        return this.rules_;
    }

    public em0 getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends em0> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vl0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", dm0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vl0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vl0.class) {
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

    public static b newBuilder(vl0 vl0Var) {
        return DEFAULT_INSTANCE.o(vl0Var);
    }

    public static vl0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vl0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vl0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vl0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vl0 parseFrom(ui1 ui1Var) throws j18 {
        return (vl0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, dm0 dm0Var) {
        dm0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, dm0Var);
    }

    public static vl0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vl0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vl0 parseFrom(byte[] bArr) throws j18 {
        return (vl0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vl0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vl0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vl0 parseFrom(InputStream inputStream) throws IOException {
        return (vl0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vl0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vl0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vl0 parseFrom(o42 o42Var) throws IOException {
        return (vl0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vl0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vl0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
