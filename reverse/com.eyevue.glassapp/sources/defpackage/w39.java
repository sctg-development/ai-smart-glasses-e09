package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class w39 implements t39 {
    public final iw1 a;
    public final mw1 b;
    public final boolean c;
    public final int d;
    public final int e;

    @jp7
    public w39(iw1 iw1Var, mw1 mw1Var, @esa(p02.h.a) int i, @esa(p02.h.b) int i2, @esa(p02.h.c) boolean z) {
        this.a = iw1Var;
        this.b = mw1Var;
        this.d = i;
        this.e = i2;
        this.c = z;
    }

    private boolean isLocationProviderEnabledRequired() {
        return !this.c && (this.e >= 29 || this.d >= 23);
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
