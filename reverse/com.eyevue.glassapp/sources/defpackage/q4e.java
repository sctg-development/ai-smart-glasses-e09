package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class q4e implements p4e {
    public final wvd a;
    public final t39 b;

    @jp7
    public q4e(wvd wvdVar, t39 t39Var) {
        this.a = wvdVar;
        this.b = t39Var;
    }

    @Override // defpackage.p4e
    public void verify(boolean z) {
        if (!this.a.hasBluetoothAdapter()) {
            throw new o31(2);
        }
        if (!this.a.isBluetoothEnabled()) {
            throw new o31(1);
        }
        if (!this.b.isLocationPermissionOk()) {
            throw new o31(3);
        }
        if (z && !this.b.isLocationProviderOk()) {
            throw new o31(4);
        }
    }
}
