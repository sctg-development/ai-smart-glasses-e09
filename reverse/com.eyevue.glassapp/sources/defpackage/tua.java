package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class tua extends du2<bva> {
    public static final String e = u59.tagWithPrefix("NetworkMeteredCtrlr");

    public tua(Context context, pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getNetworkStateTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.getRequiredNetworkType() == gva.METERED;
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya bva state) {
        return (state.isConnected() && state.isMetered()) ? false : true;
    }
}
