package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class urb extends yy8 {
    private yra.c parseLoadBalancingPolicyConfigInternal(Map<String, ?> map) {
        Long stringAsDuration = ga8.getStringAsDuration(map, "interval");
        Long stringAsDuration2 = ga8.getStringAsDuration(map, "baseEjectionTime");
        Long stringAsDuration3 = ga8.getStringAsDuration(map, "maxEjectionTime");
        Integer numberAsInteger = ga8.getNumberAsInteger(map, "maxEjectionPercentage");
        trb.g.a aVar = new trb.g.a();
        if (stringAsDuration != null) {
            aVar.setIntervalNanos(stringAsDuration);
        }
        if (stringAsDuration2 != null) {
            aVar.setBaseEjectionTimeNanos(stringAsDuration2);
        }
        if (stringAsDuration3 != null) {
            aVar.setMaxEjectionTimeNanos(stringAsDuration3);
        }
        if (numberAsInteger != null) {
            aVar.setMaxEjectionPercent(numberAsInteger);
        }
        Map<String, ?> object = ga8.getObject(map, "successRateEjection");
        if (object != null) {
            trb.g.c.a aVar2 = new trb.g.c.a();
            Integer numberAsInteger2 = ga8.getNumberAsInteger(object, "stdevFactor");
            Integer numberAsInteger3 = ga8.getNumberAsInteger(object, "enforcementPercentage");
            Integer numberAsInteger4 = ga8.getNumberAsInteger(object, "minimumHosts");
            Integer numberAsInteger5 = ga8.getNumberAsInteger(object, "requestVolume");
            if (numberAsInteger2 != null) {
                aVar2.setStdevFactor(numberAsInteger2);
            }
            if (numberAsInteger3 != null) {
                aVar2.setEnforcementPercentage(numberAsInteger3);
            }
            if (numberAsInteger4 != null) {
                aVar2.setMinimumHosts(numberAsInteger4);
            }
            if (numberAsInteger5 != null) {
                aVar2.setRequestVolume(numberAsInteger5);
            }
            aVar.setSuccessRateEjection(aVar2.build());
        }
        Map<String, ?> object2 = ga8.getObject(map, "failurePercentageEjection");
        if (object2 != null) {
            trb.g.b.a aVar3 = new trb.g.b.a();
            Integer numberAsInteger6 = ga8.getNumberAsInteger(object2, "threshold");
            Integer numberAsInteger7 = ga8.getNumberAsInteger(object2, "enforcementPercentage");
            Integer numberAsInteger8 = ga8.getNumberAsInteger(object2, "minimumHosts");
            Integer numberAsInteger9 = ga8.getNumberAsInteger(object2, "requestVolume");
            if (numberAsInteger6 != null) {
                aVar3.setThreshold(numberAsInteger6);
            }
            if (numberAsInteger7 != null) {
                aVar3.setEnforcementPercentage(numberAsInteger7);
            }
            if (numberAsInteger8 != null) {
                aVar3.setMinimumHosts(numberAsInteger8);
            }
            if (numberAsInteger9 != null) {
                aVar3.setRequestVolume(numberAsInteger9);
            }
            aVar.setFailurePercentageEjection(aVar3.build());
        }
        List<hle.a> listUnwrapLoadBalancingConfigList = hle.unwrapLoadBalancingConfigList(ga8.getListOfObjects(map, "childPolicy"));
        if (listUnwrapLoadBalancingConfigList == null || listUnwrapLoadBalancingConfigList.isEmpty()) {
            return yra.c.fromError(fhf.s.withDescription("No child policy in outlier_detection_experimental LB policy: " + map));
        }
        yra.c cVarSelectLbPolicyFromList = hle.selectLbPolicyFromList(listUnwrapLoadBalancingConfigList, zy8.getDefaultRegistry());
        if (cVarSelectLbPolicyFromList.getError() != null) {
            return cVarSelectLbPolicyFromList;
        }
        aVar.setChildPolicy((hle.b) cVarSelectLbPolicyFromList.getConfig());
        return yra.c.fromConfig(aVar.build());
    }

    @Override // defpackage.yy8
    public String getPolicyName() {
        return "outlier_detection_experimental";
    }

    @Override // defpackage.yy8
    public int getPriority() {
        return 5;
    }

    @Override // defpackage.yy8
    public boolean isAvailable() {
        return true;
    }

    @Override // xy8.d
    public xy8 newLoadBalancer(xy8.f fVar) {
        return new trb(fVar, jbg.a);
    }

    @Override // defpackage.yy8
    public yra.c parseLoadBalancingPolicyConfig(Map<String, ?> map) {
        try {
            return parseLoadBalancingPolicyConfigInternal(map);
        } catch (RuntimeException e) {
            return yra.c.fromError(fhf.t.withCause(e).withDescription("Failed parsing configuration for " + getPolicyName()));
        }
    }
}
