package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class xea extends nq6<xea, b> implements yea {
    private static final xea DEFAULT_INSTANCE;
    public static final int METRIC_COSTS_FIELD_NUMBER = 2;
    private static volatile y0c<xea> PARSER = null;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private lf9<String, Long> metricCosts_ = lf9.emptyMapField();
    private String selector_ = "";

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

    public static final class b extends nq6.b<xea, b> implements yea {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearMetricCosts() {
            e();
            ((xea) this.b).getMutableMetricCostsMap().clear();
            return this;
        }

        public b clearSelector() {
            e();
            ((xea) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.yea
        public boolean containsMetricCosts(String str) {
            str.getClass();
            return ((xea) this.b).getMetricCostsMap().containsKey(str);
        }

        @Override // defpackage.yea
        @Deprecated
        public Map<String, Long> getMetricCosts() {
            return getMetricCostsMap();
        }

        @Override // defpackage.yea
        public int getMetricCostsCount() {
            return ((xea) this.b).getMetricCostsMap().size();
        }

        @Override // defpackage.yea
        public Map<String, Long> getMetricCostsMap() {
            return Collections.unmodifiableMap(((xea) this.b).getMetricCostsMap());
        }

        @Override // defpackage.yea
        public long getMetricCostsOrDefault(String str, long j) {
            str.getClass();
            Map<String, Long> metricCostsMap = ((xea) this.b).getMetricCostsMap();
            return metricCostsMap.containsKey(str) ? metricCostsMap.get(str).longValue() : j;
        }

        @Override // defpackage.yea
        public long getMetricCostsOrThrow(String str) {
            str.getClass();
            Map<String, Long> metricCostsMap = ((xea) this.b).getMetricCostsMap();
            if (metricCostsMap.containsKey(str)) {
                return metricCostsMap.get(str).longValue();
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.yea
        public String getSelector() {
            return ((xea) this.b).getSelector();
        }

        @Override // defpackage.yea
        public ui1 getSelectorBytes() {
            return ((xea) this.b).getSelectorBytes();
        }

        public b putAllMetricCosts(Map<String, Long> map) {
            e();
            ((xea) this.b).getMutableMetricCostsMap().putAll(map);
            return this;
        }

        public b putMetricCosts(String str, long j) {
            str.getClass();
            e();
            ((xea) this.b).getMutableMetricCostsMap().put(str, Long.valueOf(j));
            return this;
        }

        public b removeMetricCosts(String str) {
            str.getClass();
            e();
            ((xea) this.b).getMutableMetricCostsMap().remove(str);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((xea) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((xea) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(xea.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final hf9<String, Long> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.e, 0L);

        private c() {
        }
    }

    static {
        xea xeaVar = new xea();
        DEFAULT_INSTANCE = xeaVar;
        nq6.h0(xea.class, xeaVar);
    }

    private xea() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    public static xea getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> getMutableMetricCostsMap() {
        return internalGetMutableMetricCosts();
    }

    private lf9<String, Long> internalGetMetricCosts() {
        return this.metricCosts_;
    }

    private lf9<String, Long> internalGetMutableMetricCosts() {
        if (!this.metricCosts_.isMutable()) {
            this.metricCosts_ = this.metricCosts_.mutableCopy();
        }
        return this.metricCosts_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static xea parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (xea) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static xea parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (xea) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<xea> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelector(String str) {
        str.getClass();
        this.selector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectorBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.selector_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.yea
    public boolean containsMetricCosts(String str) {
        str.getClass();
        return internalGetMetricCosts().containsKey(str);
    }

    @Override // defpackage.yea
    @Deprecated
    public Map<String, Long> getMetricCosts() {
        return getMetricCostsMap();
    }

    @Override // defpackage.yea
    public int getMetricCostsCount() {
        return internalGetMetricCosts().size();
    }

    @Override // defpackage.yea
    public Map<String, Long> getMetricCostsMap() {
        return Collections.unmodifiableMap(internalGetMetricCosts());
    }

    @Override // defpackage.yea
    public long getMetricCostsOrDefault(String str, long j) {
        str.getClass();
        lf9<String, Long> lf9VarInternalGetMetricCosts = internalGetMetricCosts();
        return lf9VarInternalGetMetricCosts.containsKey(str) ? lf9VarInternalGetMetricCosts.get(str).longValue() : j;
    }

    @Override // defpackage.yea
    public long getMetricCostsOrThrow(String str) {
        str.getClass();
        lf9<String, Long> lf9VarInternalGetMetricCosts = internalGetMetricCosts();
        if (lf9VarInternalGetMetricCosts.containsKey(str)) {
            return lf9VarInternalGetMetricCosts.get(str).longValue();
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.yea
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.yea
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new xea();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001Ȉ\u00022", new Object[]{"selector_", "metricCosts_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<xea> cVar = PARSER;
                if (cVar == null) {
                    synchronized (xea.class) {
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

    public static b newBuilder(xea xeaVar) {
        return DEFAULT_INSTANCE.o(xeaVar);
    }

    public static xea parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (xea) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static xea parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (xea) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static xea parseFrom(ui1 ui1Var) throws j18 {
        return (xea) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static xea parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (xea) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static xea parseFrom(byte[] bArr) throws j18 {
        return (xea) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static xea parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (xea) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static xea parseFrom(InputStream inputStream) throws IOException {
        return (xea) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static xea parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (xea) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static xea parseFrom(o42 o42Var) throws IOException {
        return (xea) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static xea parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (xea) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
