package defpackage;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
public abstract class pg6 extends xy8.f {
    public abstract xy8.f a();

    @Override // xy8.f
    public he9 createOobChannel(nw4 nw4Var, String str) {
        return a().createOobChannel(nw4Var, str);
    }

    @Override // xy8.f
    public he9 createResolvingOobChannel(String str) {
        return a().createResolvingOobChannel(str);
    }

    @Override // xy8.f
    @Deprecated
    public ie9<?> createResolvingOobChannelBuilder(String str) {
        return a().createResolvingOobChannelBuilder(str);
    }

    @Override // xy8.f
    public xy8.j createSubchannel(xy8.b bVar) {
        return a().createSubchannel(bVar);
    }

    @Override // xy8.f
    public String getAuthority() {
        return a().getAuthority();
    }

    @Override // xy8.f
    public ds1 getChannelCredentials() {
        return a().getChannelCredentials();
    }

    @Override // xy8.f
    public os1 getChannelLogger() {
        return a().getChannelLogger();
    }

    @Override // xy8.f
    public yra.b getNameResolverArgs() {
        return a().getNameResolverArgs();
    }

    @Override // xy8.f
    public bsa getNameResolverRegistry() {
        return a().getNameResolverRegistry();
    }

    @Override // xy8.f
    public ScheduledExecutorService getScheduledExecutorService() {
        return a().getScheduledExecutorService();
    }

    @Override // xy8.f
    public xsf getSynchronizationContext() {
        return a().getSynchronizationContext();
    }

    @Override // xy8.f
    public ds1 getUnsafeChannelCredentials() {
        return a().getUnsafeChannelCredentials();
    }

    @Override // xy8.f
    @Deprecated
    public void ignoreRefreshNameResolutionCheck() {
        a().ignoreRefreshNameResolutionCheck();
    }

    @Override // xy8.f
    public void refreshNameResolution() {
        a().refreshNameResolution();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }

    @Override // xy8.f
    public void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
        a().updateBalancingState(ys2Var, kVar);
    }

    @Override // xy8.f
    public void updateOobChannelAddresses(he9 he9Var, nw4 nw4Var) {
        a().updateOobChannelAddresses(he9Var, nw4Var);
    }

    @Override // xy8.f
    public he9 createOobChannel(List<nw4> list, String str) {
        return a().createOobChannel(list, str);
    }

    @Override // xy8.f
    public ie9<?> createResolvingOobChannelBuilder(String str, ds1 ds1Var) {
        return a().createResolvingOobChannelBuilder(str, ds1Var);
    }

    @Override // xy8.f
    public void updateOobChannelAddresses(he9 he9Var, List<nw4> list) {
        a().updateOobChannelAddresses(he9Var, list);
    }
}
