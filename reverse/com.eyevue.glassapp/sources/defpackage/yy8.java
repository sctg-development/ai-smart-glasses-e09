package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
public abstract class yy8 extends xy8.d {
    public static final yra.c a = yra.c.fromConfig(new a());

    public static final class a {
        public String toString() {
            return "service config is unused";
        }
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public abstract String getPolicyName();

    public abstract int getPriority();

    public final int hashCode() {
        return super.hashCode();
    }

    public abstract boolean isAvailable();

    public yra.c parseLoadBalancingPolicyConfig(Map<String, ?> map) {
        return a;
    }

    public final String toString() {
        return tia.toStringHelper(this).add("policy", getPolicyName()).add("priority", getPriority()).add("available", isAvailable()).toString();
    }
}
