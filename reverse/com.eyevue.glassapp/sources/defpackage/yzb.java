package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class yzb {
    public static final String a = "a";

    private yzb() {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static <T extends edh> T fromInputStream(InputStream inputStream) {
        return (T) new ddh(inputStream, null).l();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static <T extends edh> T fromParcelable(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).getVersionedParcel();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    @l1b
    public static <T extends edh> T getVersionedParcelable(@kya Bundle bundle, @kya String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(yzb.class.getClassLoader());
            return (T) fromParcelable(bundle2.getParcelable("a"));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @l1b
    public static <T extends edh> List<T> getVersionedParcelableList(Bundle bundle, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            bundle2.setClassLoader(yzb.class.getClassLoader());
            Iterator it = bundle2.getParcelableArrayList("a").iterator();
            while (it.hasNext()) {
                arrayList.add(fromParcelable((Parcelable) it.next()));
            }
            return arrayList;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static void putVersionedParcelable(@kya Bundle bundle, @kya String str, @l1b edh edhVar) {
        if (edhVar == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("a", toParcelable(edhVar));
        bundle.putParcelable(str, bundle2);
    }

    public static void putVersionedParcelableList(@kya Bundle bundle, @kya String str, @kya List<? extends edh> list) {
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<? extends edh> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toParcelable(it.next()));
        }
        bundle2.putParcelableArrayList("a", arrayList);
        bundle.putParcelable(str, bundle2);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static void toOutputStream(edh edhVar, OutputStream outputStream) {
        ddh ddhVar = new ddh(null, outputStream);
        ddhVar.v(edhVar);
        ddhVar.closeField();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static Parcelable toParcelable(edh edhVar) {
        return new ParcelImpl(edhVar);
    }
}
