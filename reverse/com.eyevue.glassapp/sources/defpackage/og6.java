package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
public abstract class og6 extends xy8 {
    public abstract xy8 a();

    @Override // defpackage.xy8
    public boolean canHandleEmptyAddressListFromNameResolution() {
        return a().canHandleEmptyAddressListFromNameResolution();
    }

    @Override // defpackage.xy8
    public void handleNameResolutionError(fhf fhfVar) {
        a().handleNameResolutionError(fhfVar);
    }

    @Override // defpackage.xy8
    public void handleResolvedAddresses(xy8.i iVar) {
        a().handleResolvedAddresses(iVar);
    }

    @Override // defpackage.xy8
    @Deprecated
    public void handleSubchannelState(xy8.j jVar, zs2 zs2Var) {
        a().handleSubchannelState(jVar, zs2Var);
    }

    @Override // defpackage.xy8
    public void requestConnection() {
        a().requestConnection();
    }

    @Override // defpackage.xy8
    public void shutdown() {
        a().shutdown();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
