package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class oec extends yy8 {
    public static final String b = "shuffleAddressList";
    public static boolean c;

    static {
        c = !hlf.isNullOrEmpty(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"));
    }

    @Override // defpackage.yy8
    public String getPolicyName() {
        return b07.H;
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
        return c ? new lec(fVar) : new nec(fVar);
    }

    @Override // defpackage.yy8
    public yra.c parseLoadBalancingPolicyConfig(Map<String, ?> map) {
        try {
            return yra.c.fromConfig(new nec.c(ga8.getBoolean(map, b)));
        } catch (RuntimeException e) {
            return yra.c.fromError(fhf.t.withCause(e).withDescription("Failed parsing configuration for " + getPolicyName()));
        }
    }
}
