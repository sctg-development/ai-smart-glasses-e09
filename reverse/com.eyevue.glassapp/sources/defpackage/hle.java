package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class hle {

    public static final class a {
        public final String a;
        public final Map<String, ?> b;

        public a(String str, Map<String, ?> map) {
            this.a = (String) bqc.checkNotNull(str, "policyName");
            this.b = (Map) bqc.checkNotNull(map, "rawConfigValue");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b.equals(aVar.b);
        }

        public String getPolicyName() {
            return this.a;
        }

        public Map<String, ?> getRawConfigValue() {
            return this.b;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return tia.toStringHelper(this).add("policyName", this.a).add("rawConfigValue", this.b).toString();
        }
    }

    public static final class b {
        public final yy8 a;

        @i1b
        public final Object b;

        public b(yy8 yy8Var, @i1b Object obj) {
            this.a = (yy8) bqc.checkNotNull(yy8Var, "provider");
            this.b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return v3b.equal(this.a, bVar.a) && v3b.equal(this.b, bVar.b);
        }

        @i1b
        public Object getConfig() {
            return this.b;
        }

        public yy8 getProvider() {
            return this.a;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return tia.toStringHelper(this).add("provider", this.a).add("config", this.b).toString();
        }
    }

    private hle() {
    }

    @i1b
    public static Double a(Map<String, ?> map) {
        return ga8.getNumberAsDouble(map, "backoffMultiplier");
    }

    @i1b
    public static Long b(Map<String, ?> map) {
        return ga8.getStringAsDuration(map, "hedgingDelay");
    }

    @i1b
    public static Map<String, ?> c(Map<String, ?> map) {
        return ga8.getObject(map, "hedgingPolicy");
    }

    @i1b
    public static Long d(Map<String, ?> map) {
        return ga8.getStringAsDuration(map, "initialBackoff");
    }

    @i1b
    public static Integer e(Map<String, ?> map) {
        return ga8.getNumberAsInteger(map, "maxAttempts");
    }

    @i1b
    public static Integer f(Map<String, ?> map) {
        return ga8.getNumberAsInteger(map, "maxAttempts");
    }

    @i1b
    public static Long g(Map<String, ?> map) {
        return ga8.getStringAsDuration(map, "maxBackoff");
    }

    @i1b
    public static Map<String, ?> getHealthCheckedService(@i1b Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return ga8.getObject(map, "healthCheckConfig");
    }

    @i1b
    public static String getHealthCheckedServiceName(@i1b Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return ga8.getString(map, "serviceName");
    }

    private static Set<fhf.b> getListOfStatusCodesAsSet(Map<String, ?> map, String str) {
        List<?> list = ga8.getList(map, str);
        if (list == null) {
            return null;
        }
        return getStatusCodesFromList(list);
    }

    @nkh
    public static List<Map<String, ?>> getLoadBalancingConfigsFromServiceConfig(Map<String, ?> map) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            arrayList.addAll(ga8.getListOfObjects(map, "loadBalancingConfig"));
        }
        if (arrayList.isEmpty() && (string = ga8.getString(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(string.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static Set<fhf.b> getStatusCodesFromList(List<?> list) {
        fhf.b bVarValueOf;
        EnumSet enumSetNoneOf = EnumSet.noneOf(fhf.b.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                uch.verify(((double) iIntValue) == d.doubleValue(), "Status code %s is not integral", obj);
                bVarValueOf = fhf.fromCodeValue(iIntValue).getCode();
                uch.verify(bVarValueOf.value() == d.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    throw new vch("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
                }
                try {
                    bVarValueOf = fhf.b.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new vch("Status code " + obj + " is not valid", e);
                }
            }
            enumSetNoneOf.add(bVarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    @i1b
    public static Integer h(Map<String, ?> map) {
        return ga8.getNumberAsInteger(map, "maxRequestMessageBytes");
    }

    @i1b
    public static Integer i(Map<String, ?> map) {
        return ga8.getNumberAsInteger(map, "maxResponseMessageBytes");
    }

    @i1b
    public static List<Map<String, ?>> j(Map<String, ?> map) {
        return ga8.getListOfObjects(map, "methodConfig");
    }

    @i1b
    public static String k(Map<String, ?> map) {
        return ga8.getString(map, FirebaseAnalytics.d.v);
    }

    @i1b
    public static List<Map<String, ?>> l(Map<String, ?> map) {
        return ga8.getListOfObjects(map, "name");
    }

    public static Set<fhf.b> m(Map<String, ?> map) {
        Set<fhf.b> listOfStatusCodesAsSet = getListOfStatusCodesAsSet(map, "nonFatalStatusCodes");
        if (listOfStatusCodesAsSet == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(fhf.b.class));
        }
        uch.verify(!listOfStatusCodesAsSet.contains(fhf.b.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return listOfStatusCodesAsSet;
    }

    @i1b
    public static Long n(Map<String, ?> map) {
        return ga8.getStringAsDuration(map, "perAttemptRecvTimeout");
    }

    @i1b
    public static Map<String, ?> o(Map<String, ?> map) {
        return ga8.getObject(map, "retryPolicy");
    }

    public static Set<fhf.b> p(Map<String, ?> map) {
        Set<fhf.b> listOfStatusCodesAsSet = getListOfStatusCodesAsSet(map, "retryableStatusCodes");
        uch.verify(listOfStatusCodesAsSet != null, "%s is required in retry policy", "retryableStatusCodes");
        uch.verify(true ^ listOfStatusCodesAsSet.contains(fhf.b.OK), "%s must not contain OK", "retryableStatusCodes");
        return listOfStatusCodesAsSet;
    }

    @i1b
    public static String q(Map<String, ?> map) {
        return ga8.getString(map, "service");
    }

    @i1b
    public static bqd.e0 r(@i1b Map<String, ?> map) {
        Map<String, ?> object;
        if (map == null || (object = ga8.getObject(map, "retryThrottling")) == null) {
            return null;
        }
        float fFloatValue = ga8.getNumberAsDouble(object, "maxTokens").floatValue();
        float fFloatValue2 = ga8.getNumberAsDouble(object, "tokenRatio").floatValue();
        bqc.checkState(fFloatValue > 0.0f, "maxToken should be greater than zero");
        bqc.checkState(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
        return new bqd.e0(fFloatValue, fFloatValue2);
    }

    @i1b
    public static Long s(Map<String, ?> map) {
        return ga8.getStringAsDuration(map, p02.g.b);
    }

    public static yra.c selectLbPolicyFromList(List<a> list, zy8 zy8Var) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            String policyName = aVar.getPolicyName();
            yy8 provider = zy8Var.getProvider(policyName);
            if (provider != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(hle.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                yra.c loadBalancingPolicyConfig = provider.parseLoadBalancingPolicyConfig(aVar.getRawConfigValue());
                return loadBalancingPolicyConfig.getError() != null ? loadBalancingPolicyConfig : yra.c.fromConfig(new b(provider, loadBalancingPolicyConfig.getConfig()));
            }
            arrayList.add(policyName);
        }
        return yra.c.fromError(fhf.g.withDescription("None of " + arrayList + " specified by Service Config are available."));
    }

    @i1b
    public static Boolean t(Map<String, ?> map) {
        return ga8.getBoolean(map, "waitForReady");
    }

    public static a unwrapLoadBalancingConfig(Map<String, ?> map) {
        if (map.size() == 1) {
            String key = map.entrySet().iterator().next().getKey();
            return new a(key, ga8.getObject(map, key));
        }
        throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
    }

    public static List<a> unwrapLoadBalancingConfigList(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, ?>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(unwrapLoadBalancingConfig(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
