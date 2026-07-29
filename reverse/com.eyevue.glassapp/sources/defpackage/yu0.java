package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class yu0 extends du2<Boolean> {
    public yu0(Context context, pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getBatteryChargingTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.requiresCharging();
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya Boolean isBatteryCharging) {
        return !isBatteryCharging.booleanValue();
    }
}
