package defpackage;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class c0c implements pvc {
    @Override // defpackage.pvc
    public Object createFromBundle(Bundle bundle) {
        return bundle.getParcelable(k28.c);
    }

    @Override // defpackage.pvc
    public boolean writeToBundle(Bundle bundle, Object obj) {
        if (!(obj instanceof Parcelable)) {
            return false;
        }
        bundle.putParcelable(k28.c, (Parcelable) obj);
        return true;
    }
}
