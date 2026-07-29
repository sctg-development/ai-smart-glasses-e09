package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class bif extends du2<Boolean> {
    public bif(@kya Context context, @kya pyf taskExecutor) {
        super(fhg.getInstance(context, taskExecutor).getStorageNotLowTracker());
    }

    @Override // defpackage.du2
    public boolean a(@kya rxh workSpec) {
        return workSpec.j.requiresStorageNotLow();
    }

    @Override // defpackage.du2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@kya Boolean isStorageNotLow) {
        return !isStorageNotLow.booleanValue();
    }
}
