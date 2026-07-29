package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class gt5 implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return Float.valueOf(bundle.getFloat(k28.c));
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        bundle.putFloat(k28.c, ((Float) obj).floatValue());
        return true;
    }
}
