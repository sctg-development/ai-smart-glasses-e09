package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k93 {
    public static final wqb<d93> c = wqb.natural().onResultOf(new bn6() { // from class: h93
        @Override // defpackage.bn6
        public final Object apply(Object obj) {
            return k93.lambda$static$0((d93) obj);
        }
    });

    @f4h
    public static final k93 d = new k93(qk7.of(), 0);
    public static final String e = x8h.intToStringMaxRadix(0);
    public static final String f = x8h.intToStringMaxRadix(1);
    public final qk7<d93> a;

    @f4h
    public final long b;

    @f4h
    public k93(List<d93> list, long j) {
        this.a = qk7.sortedCopyOf(c, list);
        this.b = j;
    }

    private static qk7<d93> filterOutBitmapCues(List<d93> list) {
        qk7.a aVarBuilder = qk7.builder();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).d == null) {
                aVarBuilder.add(list.get(i));
            }
        }
        return aVarBuilder.build();
    }

    @f4h
    public static k93 fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(e);
        return new k93(parcelableArrayList == null ? qk7.of() : xf1.fromBundleList(new i93(), parcelableArrayList), bundle.getLong(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$static$0(d93 d93Var) {
        return Integer.valueOf(d93Var.r);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(e, xf1.toBundleArrayList(filterOutBitmapCues(this.a), new bn6() { // from class: j93
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ((d93) obj).toBinderBasedBundle();
            }
        }));
        bundle.putLong(f, this.b);
        return bundle;
    }
}
