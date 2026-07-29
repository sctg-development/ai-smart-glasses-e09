package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class x5d extends nq6<x5d, b> implements d6d {
    private static final x5d DEFAULT_INSTANCE;
    public static final int LIMITS_FIELD_NUMBER = 3;
    public static final int METRIC_RULES_FIELD_NUMBER = 4;
    private static volatile y0c<x5d> PARSER;
    private cx7.k<b6d> limits_ = nq6.x();
    private cx7.k<xea> metricRules_ = nq6.x();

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

    public static final class b extends nq6.b<x5d, b> implements d6d {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllLimits(Iterable<? extends b6d> iterable) {
            e();
            ((x5d) this.b).addAllLimits(iterable);
            return this;
        }

        public b addAllMetricRules(Iterable<? extends xea> iterable) {
            e();
            ((x5d) this.b).addAllMetricRules(iterable);
            return this;
        }

        public b addLimits(b6d b6dVar) {
            e();
            ((x5d) this.b).addLimits(b6dVar);
            return this;
        }

        public b addMetricRules(xea xeaVar) {
            e();
            ((x5d) this.b).addMetricRules(xeaVar);
            return this;
        }

        public b clearLimits() {
            e();
            ((x5d) this.b).clearLimits();
            return this;
        }

        public b clearMetricRules() {
            e();
            ((x5d) this.b).clearMetricRules();
            return this;
        }

        @Override // defpackage.d6d
        public b6d getLimits(int i) {
            return ((x5d) this.b).getLimits(i);
        }

        @Override // defpackage.d6d
        public int getLimitsCount() {
            return ((x5d) this.b).getLimitsCount();
        }

        @Override // defpackage.d6d
        public List<b6d> getLimitsList() {
            return Collections.unmodifiableList(((x5d) this.b).getLimitsList());
        }

        @Override // defpackage.d6d
        public xea getMetricRules(int i) {
            return ((x5d) this.b).getMetricRules(i);
        }

        @Override // defpackage.d6d
        public int getMetricRulesCount() {
            return ((x5d) this.b).getMetricRulesCount();
        }

        @Override // defpackage.d6d
        public List<xea> getMetricRulesList() {
            return Collections.unmodifiableList(((x5d) this.b).getMetricRulesList());
        }

        public b removeLimits(int i) {
            e();
            ((x5d) this.b).removeLimits(i);
            return this;
        }

        public b removeMetricRules(int i) {
            e();
            ((x5d) this.b).removeMetricRules(i);
            return this;
        }

        public b setLimits(int i, b6d b6dVar) {
            e();
            ((x5d) this.b).setLimits(i, b6dVar);
            return this;
        }

        public b setMetricRules(int i, xea xeaVar) {
            e();
            ((x5d) this.b).setMetricRules(i, xeaVar);
            return this;
        }

        private b() {
            super(x5d.DEFAULT_INSTANCE);
        }

        public b addLimits(int i, b6d b6dVar) {
            e();
            ((x5d) this.b).addLimits(i, b6dVar);
            return this;
        }

        public b addMetricRules(int i, xea xeaVar) {
            e();
            ((x5d) this.b).addMetricRules(i, xeaVar);
            return this;
        }

        public b setLimits(int i, b6d.b bVar) {
            e();
            ((x5d) this.b).setLimits(i, bVar.build());
            return this;
        }

        public b setMetricRules(int i, xea.b bVar) {
            e();
            ((x5d) this.b).setMetricRules(i, bVar.build());
            return this;
        }

        public b addLimits(b6d.b bVar) {
            e();
            ((x5d) this.b).addLimits(bVar.build());
            return this;
        }

        public b addMetricRules(xea.b bVar) {
            e();
            ((x5d) this.b).addMetricRules(bVar.build());
            return this;
        }

        public b addLimits(int i, b6d.b bVar) {
            e();
            ((x5d) this.b).addLimits(i, bVar.build());
            return this;
        }

        public b addMetricRules(int i, xea.b bVar) {
            e();
            ((x5d) this.b).addMetricRules(i, bVar.build());
            return this;
        }
    }

    static {
        x5d x5dVar = new x5d();
        DEFAULT_INSTANCE = x5dVar;
        nq6.h0(x5d.class, x5dVar);
    }

    private x5d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLimits(Iterable<? extends b6d> iterable) {
        ensureLimitsIsMutable();
        e3.b(iterable, this.limits_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMetricRules(Iterable<? extends xea> iterable) {
        ensureMetricRulesIsMutable();
        e3.b(iterable, this.metricRules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLimits(b6d b6dVar) {
        b6dVar.getClass();
        ensureLimitsIsMutable();
        this.limits_.add(b6dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetricRules(xea xeaVar) {
        xeaVar.getClass();
        ensureMetricRulesIsMutable();
        this.metricRules_.add(xeaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLimits() {
        this.limits_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetricRules() {
        this.metricRules_ = nq6.x();
    }

    private void ensureLimitsIsMutable() {
        cx7.k<b6d> kVar = this.limits_;
        if (kVar.isModifiable()) {
            return;
        }
        this.limits_ = nq6.P(kVar);
    }

    private void ensureMetricRulesIsMutable() {
        cx7.k<xea> kVar = this.metricRules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.metricRules_ = nq6.P(kVar);
    }

    public static x5d getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static x5d parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (x5d) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static x5d parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (x5d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<x5d> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLimits(int i) {
        ensureLimitsIsMutable();
        this.limits_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMetricRules(int i) {
        ensureMetricRulesIsMutable();
        this.metricRules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLimits(int i, b6d b6dVar) {
        b6dVar.getClass();
        ensureLimitsIsMutable();
        this.limits_.set(i, b6dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricRules(int i, xea xeaVar) {
        xeaVar.getClass();
        ensureMetricRulesIsMutable();
        this.metricRules_.set(i, xeaVar);
    }

    @Override // defpackage.d6d
    public b6d getLimits(int i) {
        return this.limits_.get(i);
    }

    @Override // defpackage.d6d
    public int getLimitsCount() {
        return this.limits_.size();
    }

    @Override // defpackage.d6d
    public List<b6d> getLimitsList() {
        return this.limits_;
    }

    public c6d getLimitsOrBuilder(int i) {
        return this.limits_.get(i);
    }

    public List<? extends c6d> getLimitsOrBuilderList() {
        return this.limits_;
    }

    @Override // defpackage.d6d
    public xea getMetricRules(int i) {
        return this.metricRules_.get(i);
    }

    @Override // defpackage.d6d
    public int getMetricRulesCount() {
        return this.metricRules_.size();
    }

    @Override // defpackage.d6d
    public List<xea> getMetricRulesList() {
        return this.metricRules_;
    }

    public yea getMetricRulesOrBuilder(int i) {
        return this.metricRules_.get(i);
    }

    public List<? extends yea> getMetricRulesOrBuilderList() {
        return this.metricRules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new x5d();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0003\u0004\u0002\u0000\u0002\u0000\u0003\u001b\u0004\u001b", new Object[]{"limits_", b6d.class, "metricRules_", xea.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<x5d> cVar = PARSER;
                if (cVar == null) {
                    synchronized (x5d.class) {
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

    public static b newBuilder(x5d x5dVar) {
        return DEFAULT_INSTANCE.o(x5dVar);
    }

    public static x5d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (x5d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static x5d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (x5d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static x5d parseFrom(ui1 ui1Var) throws j18 {
        return (x5d) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLimits(int i, b6d b6dVar) {
        b6dVar.getClass();
        ensureLimitsIsMutable();
        this.limits_.add(i, b6dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetricRules(int i, xea xeaVar) {
        xeaVar.getClass();
        ensureMetricRulesIsMutable();
        this.metricRules_.add(i, xeaVar);
    }

    public static x5d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (x5d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static x5d parseFrom(byte[] bArr) throws j18 {
        return (x5d) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static x5d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (x5d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static x5d parseFrom(InputStream inputStream) throws IOException {
        return (x5d) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static x5d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (x5d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static x5d parseFrom(o42 o42Var) throws IOException {
        return (x5d) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static x5d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (x5d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
