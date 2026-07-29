package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class mua extends du2<bva> {
    public mua(Context context, pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getNetworkStateTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.getRequiredNetworkType() == gva.CONNECTED;
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya bva state) {
        return (state.isConnected() && state.isValidated()) ? false : true;
    }
}
