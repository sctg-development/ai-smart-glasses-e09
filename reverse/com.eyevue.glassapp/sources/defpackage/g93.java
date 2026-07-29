package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class g93 {
    public byte[] encode(List<d93> list, long j) {
        ArrayList<Bundle> bundleArrayList = xf1.toBundleArrayList(list, new bn6() { // from class: f93
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ((d93) obj).toSerializableBundle();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", bundleArrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
