package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class xuf extends nq6<xuf, b> implements yuf {
    private static final xuf DEFAULT_INSTANCE;
    private static volatile y0c<xuf> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private cx7.k<vuf> rules_ = nq6.x();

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

    public static final class b extends nq6.b<xuf, b> implements yuf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRules(Iterable<? extends vuf> iterable) {
            e();
            ((xuf) this.b).addAllRules(iterable);
            return this;
        }

        public b addRules(vuf vufVar) {
            e();
            ((xuf) this.b).addRules(vufVar);
            return this;
        }

        public b clearRules() {
            e();
            ((xuf) this.b).clearRules();
            return this;
        }

        @Override // defpackage.yuf
        public vuf getRules(int i) {
            return ((xuf) this.b).getRules(i);
        }

        @Override // defpackage.yuf
        public int getRulesCount() {
            return ((xuf) this.b).getRulesCount();
        }

        @Override // defpackage.yuf
        public List<vuf> getRulesList() {
            return Collections.unmodifiableList(((xuf) this.b).getRulesList());
        }

        public b removeRules(int i) {
            e();
            ((xuf) this.b).removeRules(i);
            return this;
        }

        public b setRules(int i, vuf vufVar) {
            e();
            ((xuf) this.b).setRules(i, vufVar);
            return this;
        }

        private b() {
            super(xuf.DEFAULT_INSTANCE);
        }

        public b addRules(int i, vuf vufVar) {
            e();
            ((xuf) this.b).addRules(i, vufVar);
            return this;
        }

        public b setRules(int i, vuf.b bVar) {
            e();
            ((xuf) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addRules(vuf.b bVar) {
            e();
            ((xuf) this.b).addRules(bVar.build());
            return this;
        }

        public b addRules(int i, vuf.b bVar) {
            e();
            ((xuf) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        xuf xufVar = new xuf();
        DEFAULT_INSTANCE = xufVar;
        nq6.h0(xuf.class, xufVar);
    }

    private xuf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends vuf> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(vuf vufVar) {
        vufVar.getClass();
        ensureRulesIsMutable();
        this.rules_.add(vufVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureRulesIsMutable() {
        cx7.k<vuf> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static xuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static xuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (xuf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static xuf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (xuf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<xuf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, vuf vufVar) {
        vufVar.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, vufVar);
    }

    @Override // defpackage.yuf
    public vuf getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.yuf
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.yuf
    public List<vuf> getRulesList() {
        return this.rules_;
    }

    public wuf getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends wuf> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new xuf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", vuf.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<xuf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (xuf.class) {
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

    public static b newBuilder(xuf xufVar) {
        return DEFAULT_INSTANCE.o(xufVar);
    }

    public static xuf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (xuf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static xuf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (xuf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static xuf parseFrom(ui1 ui1Var) throws j18 {
        return (xuf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, vuf vufVar) {
        vufVar.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, vufVar);
    }

    public static xuf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (xuf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static xuf parseFrom(byte[] bArr) throws j18 {
        return (xuf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static xuf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (xuf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static xuf parseFrom(InputStream inputStream) throws IOException {
        return (xuf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static xuf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (xuf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static xuf parseFrom(o42 o42Var) throws IOException {
        return (xuf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static xuf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (xuf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
