package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class xae {

    public static final class a extends yy8 {
        public static final String b = "no service config";

        @Override // defpackage.yy8
        public String getPolicyName() {
            return "round_robin";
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
            return new htd(fVar);
        }

        @Override // defpackage.yy8
        public yra.c parseLoadBalancingPolicyConfig(Map<String, ?> map) {
            return yra.c.fromConfig(b);
        }
    }

    private xae() {
    }
}
