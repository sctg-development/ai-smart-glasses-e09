package defpackage;

import java.net.SocketAddress;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class djb extends me9 {
    @Override // defpackage.me9
    public Collection<Class<? extends SocketAddress>> a() {
        return cjb.i();
    }

    @Override // defpackage.me9
    public boolean isAvailable() {
        return true;
    }

    @Override // defpackage.me9
    public me9.a newChannelBuilder(String str, ds1 ds1Var) {
        cjb.g gVarK = cjb.k(ds1Var);
        String str2 = gVarK.c;
        return str2 != null ? me9.a.error(str2) : me9.a.channelBuilder(new cjb(str, ds1Var, gVarK.b, gVarK.a));
    }

    @Override // defpackage.me9
    public int priority() {
        return zy7.isAndroid(djb.class.getClassLoader()) ? 8 : 3;
    }

    @Override // defpackage.me9
    public cjb builderForAddress(String str, int i) {
        return cjb.forAddress(str, i);
    }

    @Override // defpackage.me9
    public cjb builderForTarget(String str) {
        return cjb.forTarget(str);
    }
}
