package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class kg0 extends nq6<kg0, b> implements og0 {
    private static final kg0 DEFAULT_INSTANCE;
    private static volatile y0c<kg0> PARSER = null;
    public static final int PROVIDERS_FIELD_NUMBER = 4;
    public static final int RULES_FIELD_NUMBER = 3;
    private cx7.k<pg0> rules_ = nq6.x();
    private cx7.k<gg0> providers_ = nq6.x();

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

    public static final class b extends nq6.b<kg0, b> implements og0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllProviders(Iterable<? extends gg0> iterable) {
            e();
            ((kg0) this.b).addAllProviders(iterable);
            return this;
        }

        public b addAllRules(Iterable<? extends pg0> iterable) {
            e();
            ((kg0) this.b).addAllRules(iterable);
            return this;
        }

        public b addProviders(gg0 gg0Var) {
            e();
            ((kg0) this.b).addProviders(gg0Var);
            return this;
        }

        public b addRules(pg0 pg0Var) {
            e();
            ((kg0) this.b).addRules(pg0Var);
            return this;
        }

        public b clearProviders() {
            e();
            ((kg0) this.b).clearProviders();
            return this;
        }

        public b clearRules() {
            e();
            ((kg0) this.b).clearRules();
            return this;
        }

        @Override // defpackage.og0
        public gg0 getProviders(int i) {
            return ((kg0) this.b).getProviders(i);
        }

        @Override // defpackage.og0
        public int getProvidersCount() {
            return ((kg0) this.b).getProvidersCount();
        }

        @Override // defpackage.og0
        public List<gg0> getProvidersList() {
            return Collections.unmodifiableList(((kg0) this.b).getProvidersList());
        }

        @Override // defpackage.og0
        public pg0 getRules(int i) {
            return ((kg0) this.b).getRules(i);
        }

        @Override // defpackage.og0
        public int getRulesCount() {
            return ((kg0) this.b).getRulesCount();
        }

        @Override // defpackage.og0
        public List<pg0> getRulesList() {
            return Collections.unmodifiableList(((kg0) this.b).getRulesList());
        }

        public b removeProviders(int i) {
            e();
            ((kg0) this.b).removeProviders(i);
            return this;
        }

        public b removeRules(int i) {
            e();
            ((kg0) this.b).removeRules(i);
            return this;
        }

        public b setProviders(int i, gg0 gg0Var) {
            e();
            ((kg0) this.b).setProviders(i, gg0Var);
            return this;
        }

        public b setRules(int i, pg0 pg0Var) {
            e();
            ((kg0) this.b).setRules(i, pg0Var);
            return this;
        }

        private b() {
            super(kg0.DEFAULT_INSTANCE);
        }

        public b addProviders(int i, gg0 gg0Var) {
            e();
            ((kg0) this.b).addProviders(i, gg0Var);
            return this;
        }

        public b addRules(int i, pg0 pg0Var) {
            e();
            ((kg0) this.b).addRules(i, pg0Var);
            return this;
        }

        public b setProviders(int i, gg0.b bVar) {
            e();
            ((kg0) this.b).setProviders(i, bVar.build());
            return this;
        }

        public b setRules(int i, pg0.b bVar) {
            e();
            ((kg0) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addProviders(gg0.b bVar) {
            e();
            ((kg0) this.b).addProviders(bVar.build());
            return this;
        }

        public b addRules(pg0.b bVar) {
            e();
            ((kg0) this.b).addRules(bVar.build());
            return this;
        }

        public b addProviders(int i, gg0.b bVar) {
            e();
            ((kg0) this.b).addProviders(i, bVar.build());
            return this;
        }

        public b addRules(int i, pg0.b bVar) {
            e();
            ((kg0) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        kg0 kg0Var = new kg0();
        DEFAULT_INSTANCE = kg0Var;
        nq6.h0(kg0.class, kg0Var);
    }

    private kg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProviders(Iterable<? extends gg0> iterable) {
        ensureProvidersIsMutable();
        e3.b(iterable, this.providers_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends pg0> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProviders(gg0 gg0Var) {
        gg0Var.getClass();
        ensureProvidersIsMutable();
        this.providers_.add(gg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(pg0 pg0Var) {
        pg0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(pg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProviders() {
        this.providers_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureProvidersIsMutable() {
        cx7.k<gg0> kVar = this.providers_;
        if (kVar.isModifiable()) {
            return;
        }
        this.providers_ = nq6.P(kVar);
    }

    private void ensureRulesIsMutable() {
        cx7.k<pg0> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static kg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static kg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (kg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static kg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (kg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<kg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProviders(int i) {
        ensureProvidersIsMutable();
        this.providers_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProviders(int i, gg0 gg0Var) {
        gg0Var.getClass();
        ensureProvidersIsMutable();
        this.providers_.set(i, gg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, pg0 pg0Var) {
        pg0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, pg0Var);
    }

    @Override // defpackage.og0
    public gg0 getProviders(int i) {
        return this.providers_.get(i);
    }

    @Override // defpackage.og0
    public int getProvidersCount() {
        return this.providers_.size();
    }

    @Override // defpackage.og0
    public List<gg0> getProvidersList() {
        return this.providers_;
    }

    public hg0 getProvidersOrBuilder(int i) {
        return this.providers_.get(i);
    }

    public List<? extends hg0> getProvidersOrBuilderList() {
        return this.providers_;
    }

    @Override // defpackage.og0
    public pg0 getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.og0
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.og0
    public List<pg0> getRulesList() {
        return this.rules_;
    }

    public qg0 getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends qg0> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new kg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0003\u0004\u0002\u0000\u0002\u0000\u0003\u001b\u0004\u001b", new Object[]{"rules_", pg0.class, "providers_", gg0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<kg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (kg0.class) {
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

    public static b newBuilder(kg0 kg0Var) {
        return DEFAULT_INSTANCE.o(kg0Var);
    }

    public static kg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (kg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static kg0 parseFrom(ui1 ui1Var) throws j18 {
        return (kg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProviders(int i, gg0 gg0Var) {
        gg0Var.getClass();
        ensureProvidersIsMutable();
        this.providers_.add(i, gg0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, pg0 pg0Var) {
        pg0Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, pg0Var);
    }

    public static kg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (kg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static kg0 parseFrom(byte[] bArr) throws j18 {
        return (kg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static kg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (kg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static kg0 parseFrom(InputStream inputStream) throws IOException {
        return (kg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static kg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kg0 parseFrom(o42 o42Var) throws IOException {
        return (kg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static kg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (kg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
