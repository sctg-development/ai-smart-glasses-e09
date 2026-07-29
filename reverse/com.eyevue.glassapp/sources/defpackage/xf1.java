package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class xf1 {
    private xf1() {
    }

    public static HashMap<String, String> bundleToStringHashMap(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        if (bundle == Bundle.EMPTY) {
            return map;
        }
        for (String str : bundle.keySet()) {
            String string = bundle.getString(str);
            if (string != null) {
                map.put(str, string);
            }
        }
        return map;
    }

    public static uk7<String, String> bundleToStringImmutableMap(Bundle bundle) {
        return bundle == Bundle.EMPTY ? uk7.of() : uk7.copyOf((Map) bundleToStringHashMap(bundle));
    }

    public static void ensureClassLoader(@l1b Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) x8h.castNonNull(xf1.class.getClassLoader()));
        }
    }

    public static <T> qk7<T> fromBundleList(bn6<Bundle, T> bn6Var, List<Bundle> list) {
        qk7.a aVarBuilder = qk7.builder();
        for (int i = 0; i < list.size(); i++) {
            aVarBuilder.add(bn6Var.apply((Bundle) r80.checkNotNull(list.get(i))));
        }
        return aVarBuilder.build();
    }

    public static <T> SparseArray<T> fromBundleSparseArray(bn6<Bundle, T> bn6Var, SparseArray<Bundle> sparseArray) {
        SparseArray<T> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), bn6Var.apply(sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }

    public static Bundle getBundleWithDefault(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    public static ArrayList<Integer> getIntegerArrayListWithDefault(Bundle bundle, String str, ArrayList<Integer> arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    public static Bundle stringMapToBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static <T> ArrayList<Bundle> toBundleArrayList(Collection<T> collection, bn6<T, Bundle> bn6Var) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(bn6Var.apply(it.next()));
        }
        return arrayList;
    }

    public static <T> qk7<Bundle> toBundleList(List<T> list, bn6<T, Bundle> bn6Var) {
        qk7.a aVarBuilder = qk7.builder();
        for (int i = 0; i < list.size(); i++) {
            aVarBuilder.add(bn6Var.apply(list.get(i)));
        }
        return aVarBuilder.build();
    }

    public static <T> SparseArray<Bundle> toBundleSparseArray(SparseArray<T> sparseArray, bn6<T, Bundle> bn6Var) {
        SparseArray<Bundle> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), bn6Var.apply(sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }
}
