package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class av0 extends du2<Boolean> {
    public av0(Context context, pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getBatteryNotLowTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.requiresBatteryNotLow();
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya Boolean isBatteryNotLow) {
        return !isBatteryNotLow.booleanValue();
    }
}
