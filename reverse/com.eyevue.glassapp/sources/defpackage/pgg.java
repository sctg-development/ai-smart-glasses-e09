package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pgg {
    public static final String d = "TrackGroupArray";
    public static final pgg e = new pgg(new lgg[0]);
    public static final String f = x8h.intToStringMaxRadix(0);
    public final int a;
    public final qk7<lgg> b;
    public int c;

    public pgg(lgg... lggVarArr) {
        this.b = qk7.copyOf(lggVarArr);
        this.a = lggVarArr.length;
        verifyCorrectness();
    }

    public static pgg fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f);
        return parcelableArrayList == null ? new pgg(new lgg[0]) : new pgg((lgg[]) xf1.fromBundleList(new bn6() { // from class: ogg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return lgg.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList).toArray(new lgg[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getTrackTypes$0(lgg lggVar) {
        return Integer.valueOf(lggVar.c);
    }

    private void verifyCorrectness() {
        int i = 0;
        while (i < this.b.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.b.size(); i3++) {
                if (this.b.get(i).equals(this.b.get(i3))) {
                    q49.e(d, "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pgg.class != obj.getClass()) {
            return false;
        }
        pgg pggVar = (pgg) obj;
        return this.a == pggVar.a && this.b.equals(pggVar.b);
    }

    public lgg get(int i) {
        return this.b.get(i);
    }

    public qk7<Integer> getTrackTypes() {
        return qk7.copyOf((Collection) dy8.transform(this.b, new bn6() { // from class: mgg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return pgg.lambda$getTrackTypes$0((lgg) obj);
            }
        }));
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }

    public int indexOf(lgg lggVar) {
        int iIndexOf = this.b.indexOf(lggVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.a == 0;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f, xf1.toBundleArrayList(this.b, new bn6() { // from class: ngg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ((lgg) obj).toBundle();
            }
        }));
        return bundle;
    }

    public String toString() {
        return this.b.toString();
    }
}
