package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@nkh
public final class s3e extends yra.i {
    public final boolean a;
    public final int b;
    public final int c;
    public final gh0 d;

    public s3e(boolean z, int i, int i2, gh0 gh0Var) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = (gh0) bqc.checkNotNull(gh0Var, "autoLoadBalancerFactory");
    }

    @Override // yra.i
    public yra.c parseServiceConfig(Map<String, ?> map) {
        Object config;
        try {
            yra.c cVarD = this.d.d(map);
            if (cVarD == null) {
                config = null;
            } else {
                if (cVarD.getError() != null) {
                    return yra.c.fromError(cVarD.getError());
                }
                config = cVarD.getConfig();
            }
            return yra.c.fromConfig(oe9.b(map, this.a, this.b, this.c, config));
        } catch (RuntimeException e) {
            return yra.c.fromError(fhf.g.withDescription("failed to parse service config").withCause(e));
        }
    }
}
