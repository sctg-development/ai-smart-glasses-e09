package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class ova extends du2<bva> {
    public ova(@kya Context context, @kya pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getNetworkStateTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.getRequiredNetworkType() == gva.UNMETERED || (Build.VERSION.SDK_INT >= 30 && workSpec.j.getRequiredNetworkType() == gva.TEMPORARILY_UNMETERED);
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya bva state) {
        return !state.isConnected() || state.isMetered();
    }
}
