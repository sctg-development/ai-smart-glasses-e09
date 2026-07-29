package defpackage;

import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPhotoDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataRepository.kt\ncom/eyevue/glassapp/view/photo/viewmodel/PhotoDataRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1863#2,2:53\n*S KotlinDebug\n*F\n+ 1 PhotoDataRepository.kt\ncom/eyevue/glassapp/view/photo/viewmodel/PhotoDataRepository\n*L\n40#1:53,2\n*E\n"})
public final class mcc {

    @dza
    public static final mcc a = new mcc();

    @dza
    public static final yoa<CopyOnWriteArrayList<Uri>> b = new yoa<>();
    public static final int c = 8;

    private mcc() {
    }

    public final void addFilterPhotoListLiveData(@dza ArrayList<Uri> arrayList) {
        t08.checkNotNullParameter(arrayList, "filterPhotoList");
        CopyOnWriteArrayList<Uri> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        yoa<CopyOnWriteArrayList<Uri>> yoaVar = b;
        CopyOnWriteArrayList<Uri> value = yoaVar.getValue();
        if (value != null) {
            copyOnWriteArrayList.addAll(value);
        }
        copyOnWriteArrayList.addAll(arrayList);
        List listDistinct = d92.distinct(copyOnWriteArrayList);
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(listDistinct);
        yoaVar.setValue(copyOnWriteArrayList);
        Log.e("xtest", "PhotoViewModel函数中setFilterPhotoListLiveData设置成功，内容：" + copyOnWriteArrayList);
    }

    @k1b
    public final CopyOnWriteArrayList<Uri> getFilterPhotoListLiveData() {
        return b.getValue();
    }

    public final void removeFilterPhotoListLiveData(@dza Uri uri) {
        t08.checkNotNullParameter(uri, "path");
        CopyOnWriteArrayList<Uri> value = b.getValue();
        ArrayList arrayList = new ArrayList();
        if (value != null) {
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String string = value.get(i).toString();
                t08.checkNotNullExpressionValue(string, "toString(...)");
                String strReplace$default = ulf.replace$default(string, plh.b, "", false, 4, (Object) null);
                String string2 = uri.toString();
                t08.checkNotNullExpressionValue(string2, "toString(...)");
                if (t08.areEqual(strReplace$default, ulf.replace$default(string2, plh.b, "", false, 4, (Object) null))) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Log.e("xtest", "PhotoViewModel函数中removeFilterPhotoListLiveData移出成功，本次下标：" + iIntValue + ",移出的内容：" + uri);
            if (value != null) {
                value.remove(iIntValue);
            }
        }
        if (value != null) {
            b.setValue(value);
        }
    }
}
