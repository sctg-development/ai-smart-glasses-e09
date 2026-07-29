package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@pxf(31)
public class y39 implements t39 {
    public final iw1 a;
    public final mw1 b;
    public final boolean c;
    public final boolean d;

    @jp7
    public y39(iw1 iw1Var, mw1 mw1Var, @esa(p02.h.c) boolean z, @esa(p02.h.d) boolean z2) {
        this.a = iw1Var;
        this.b = mw1Var;
        this.c = z;
        this.d = z2;
    }

    private boolean isLocationProviderEnabledRequired() {
        if (this.c) {
            return false;
        }
        return !this.d;
    }

    @Override // defpackage.t39
    public boolean isLocationPermissionOk() {
        return this.b.isScanRuntimePermissionGranted();
    }

    @Override // defpackage.t39
    public boolean isLocationProviderOk() {
        return !isLocationProviderEnabledRequired() || this.a.isLocationProviderEnabled();
    }
}
