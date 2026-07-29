package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class oe9 {

    @i1b
    public final b a;
    public final Map<String, b> b;
    public final Map<String, b> c;

    @i1b
    public final bqd.e0 d;

    @i1b
    public final Object e;

    @i1b
    public final Map<String, ?> f;

    public static final class b {
        public static final bm1.c<b> g = bm1.c.create("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
        public final Long a;
        public final Boolean b;
        public final Integer c;
        public final Integer d;
        public final mqd e;
        public final y67 f;

        public b(Map<String, ?> map, boolean z, int i, int i2) {
            this.a = hle.s(map);
            this.b = hle.t(map);
            Integer numI = hle.i(map);
            this.c = numI;
            if (numI != null) {
                bqc.checkArgument(numI.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numI);
            }
            Integer numH = hle.h(map);
            this.d = numH;
            if (numH != null) {
                bqc.checkArgument(numH.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numH);
            }
            Map<String, ?> mapO = z ? hle.o(map) : null;
            this.e = mapO == null ? null : retryPolicy(mapO, i);
            Map<String, ?> mapC = z ? hle.c(map) : null;
            this.f = mapC != null ? hedgingPolicy(mapC, i2) : null;
        }

        private static y67 hedgingPolicy(Map<String, ?> map, int i) {
            int iIntValue = ((Integer) bqc.checkNotNull(hle.e(map), "maxAttempts cannot be empty")).intValue();
            bqc.checkArgument(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) bqc.checkNotNull(hle.b(map), "hedgingDelay cannot be empty")).longValue();
            bqc.checkArgument(jLongValue >= 0, "hedgingDelay must not be negative: %s", jLongValue);
            return new y67(iMin, jLongValue, hle.m(map));
        }

        private static mqd retryPolicy(Map<String, ?> map, int i) {
            int iIntValue = ((Integer) bqc.checkNotNull(hle.f(map), "maxAttempts cannot be empty")).intValue();
            bqc.checkArgument(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) bqc.checkNotNull(hle.d(map), "initialBackoff cannot be empty")).longValue();
            bqc.checkArgument(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            long jLongValue2 = ((Long) bqc.checkNotNull(hle.g(map), "maxBackoff cannot be empty")).longValue();
            bqc.checkArgument(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double d = (Double) bqc.checkNotNull(hle.a(map), "backoffMultiplier cannot be empty");
            double dDoubleValue = d.doubleValue();
            bqc.checkArgument(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", d);
            Long lN = hle.n(map);
            bqc.checkArgument(lN == null || lN.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lN);
            Set<fhf.b> setP = hle.p(map);
            bqc.checkArgument((lN == null && setP.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            return new mqd(iMin, jLongValue, jLongValue2, dDoubleValue, lN, setP);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return v3b.equal(this.a, bVar.a) && v3b.equal(this.b, bVar.b) && v3b.equal(this.c, bVar.c) && v3b.equal(this.d, bVar.d) && v3b.equal(this.e, bVar.e) && v3b.equal(this.f, bVar.f);
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public String toString() {
            return tia.toStringHelper(this).add("timeoutNanos", this.a).add("waitForReady", this.b).add("maxInboundMessageSize", this.c).add("maxOutboundMessageSize", this.d).add("retryPolicy", this.e).add("hedgingPolicy", this.f).toString();
        }
    }

    public static final class c extends qx7 {
        public final oe9 b;

        @Override // defpackage.qx7
        public qx7.b selectConfig(xy8.h hVar) {
            return qx7.b.newBuilder().setConfig(this.b).build();
        }

        private c(oe9 oe9Var) {
            this.b = oe9Var;
        }
    }

    public oe9(@i1b b bVar, Map<String, b> map, Map<String, b> map2, @i1b bqd.e0 e0Var, @i1b Object obj, @i1b Map<String, ?> map3) {
        this.a = bVar;
        this.b = Collections.unmodifiableMap(new HashMap(map));
        this.c = Collections.unmodifiableMap(new HashMap(map2));
        this.d = e0Var;
        this.e = obj;
        this.f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public static oe9 a() {
        return new oe9(null, new HashMap(), new HashMap(), null, null, null);
    }

    public static oe9 b(Map<String, ?> map, boolean z, int i, int i2, @i1b Object obj) {
        bqd.e0 e0VarR = z ? hle.r(map) : null;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map<String, ?> healthCheckedService = hle.getHealthCheckedService(map);
        List<Map<String, ?>> listJ = hle.j(map);
        if (listJ == null) {
            return new oe9(null, map2, map3, e0VarR, obj, healthCheckedService);
        }
        b bVar = null;
        for (Map<String, ?> map4 : listJ) {
            b bVar2 = new b(map4, z, i, i2);
            List<Map<String, ?>> listL = hle.l(map4);
            if (listL != null && !listL.isEmpty()) {
                for (Map<String, ?> map5 : listL) {
                    String strQ = hle.q(map5);
                    String strK = hle.k(map5);
                    if (hlf.isNullOrEmpty(strQ)) {
                        bqc.checkArgument(hlf.isNullOrEmpty(strK), "missing service name for method %s", strK);
                        bqc.checkArgument(bVar == null, "Duplicate default method config in service config %s", map);
                        bVar = bVar2;
                    } else if (hlf.isNullOrEmpty(strK)) {
                        bqc.checkArgument(!map3.containsKey(strQ), "Duplicate service %s", strQ);
                        map3.put(strQ, bVar2);
                    } else {
                        String strGenerateFullMethodName = hea.generateFullMethodName(strQ, strK);
                        bqc.checkArgument(!map2.containsKey(strGenerateFullMethodName), "Duplicate method name %s", strGenerateFullMethodName);
                        map2.put(strGenerateFullMethodName, bVar2);
                    }
                }
            }
        }
        return new oe9(bVar, map2, map3, e0VarR, obj, healthCheckedService);
    }

    @i1b
    public qx7 c() {
        if (this.c.isEmpty() && this.b.isEmpty() && this.a == null) {
            return null;
        }
        return new c();
    }

    @i1b
    public Map<String, ?> d() {
        return this.f;
    }

    @i1b
    @nkh
    public Object e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oe9.class != obj.getClass()) {
            return false;
        }
        oe9 oe9Var = (oe9) obj;
        return v3b.equal(this.a, oe9Var.a) && v3b.equal(this.b, oe9Var.b) && v3b.equal(this.c, oe9Var.c) && v3b.equal(this.d, oe9Var.d) && v3b.equal(this.e, oe9Var.e);
    }

    @i1b
    public b f(hea<?, ?> heaVar) {
        b bVar = this.b.get(heaVar.getFullMethodName());
        if (bVar == null) {
            bVar = this.c.get(heaVar.getServiceName());
        }
        return bVar == null ? this.a : bVar;
    }

    @i1b
    public bqd.e0 g() {
        return this.d;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, this.c, this.d, this.e);
    }

    public String toString() {
        return tia.toStringHelper(this).add("defaultMethodConfig", this.a).add("serviceMethodMap", this.b).add("serviceMap", this.c).add("retryThrottling", this.d).add("loadBalancingConfig", this.e).toString();
    }
}
