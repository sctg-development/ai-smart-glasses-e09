package defpackage;

import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class pjb extends pke {
    @Override // defpackage.pke
    public boolean b() {
        return true;
    }

    @Override // defpackage.pke
    public pke.a c(int i, gke gkeVar) {
        ojb.c cVarC = ojb.c(gkeVar);
        String str = cVarC.b;
        return str != null ? pke.a.error(str) : pke.a.serverBuilder(new ojb(new InetSocketAddress(i), cVarC.a));
    }

    @Override // defpackage.pke
    public int d() {
        return 4;
    }

    @Override // defpackage.pke
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ojb a(int i) {
        throw new UnsupportedOperationException("Use Grpc.newServerBuilderForPort() instead");
    }
}
