package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class lgg {
    public static final String f = "TrackGroup";
    public static final String g = x8h.intToStringMaxRadix(0);
    public static final String h = x8h.intToStringMaxRadix(1);

    @f4h
    public final int a;

    @f4h
    public final String b;

    @f4h
    public final int c;
    public final a[] d;
    public int e;

    @f4h
    public lgg(a... aVarArr) {
        this("", aVarArr);
    }

    @f4h
    public static lgg fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g);
        return new lgg(bundle.getString(h, ""), (a[]) (parcelableArrayList == null ? qk7.of() : xf1.fromBundleList(new bn6() { // from class: kgg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return a.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList)).toArray(new a[0]));
    }

    private static void logErrorMessage(String str, @l1b String str2, @l1b String str3, int i) {
        q49.e(f, "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i + wja.d));
    }

    private static String normalizeLanguage(@l1b String str) {
        return (str == null || str.equals(ij1.n1)) ? "" : str;
    }

    private static int normalizeRoleFlags(int i) {
        return i | 16384;
    }

    private void verifyCorrectness() {
        String strNormalizeLanguage = normalizeLanguage(this.d[0].d);
        int iNormalizeRoleFlags = normalizeRoleFlags(this.d[0].f);
        int i = 1;
        while (true) {
            a[] aVarArr = this.d;
            if (i >= aVarArr.length) {
                return;
            }
            if (!strNormalizeLanguage.equals(normalizeLanguage(aVarArr[i].d))) {
                a[] aVarArr2 = this.d;
                logErrorMessage("languages", aVarArr2[0].d, aVarArr2[i].d, i);
                return;
            } else {
                if (iNormalizeRoleFlags != normalizeRoleFlags(this.d[i].f)) {
                    logErrorMessage("role flags", Integer.toBinaryString(this.d[0].f), Integer.toBinaryString(this.d[i].f), i);
                    return;
                }
                i++;
            }
        }
    }

    @vv1
    @f4h
    public lgg copyWithId(String str) {
        return new lgg(str, this.d);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lgg.class != obj.getClass()) {
            return false;
        }
        lgg lggVar = (lgg) obj;
        return this.b.equals(lggVar.b) && Arrays.equals(this.d, lggVar.d);
    }

    @f4h
    public a getFormat(int i) {
        return this.d[i];
    }

    public int hashCode() {
        if (this.e == 0) {
            this.e = ((527 + this.b.hashCode()) * 31) + Arrays.hashCode(this.d);
        }
        return this.e;
    }

    @f4h
    public int indexOf(a aVar) {
        int i = 0;
        while (true) {
            a[] aVarArr = this.d;
            if (i >= aVarArr.length) {
                return -1;
            }
            if (aVar == aVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.d.length);
        for (a aVar : this.d) {
            arrayList.add(aVar.toBundle());
        }
        bundle.putParcelableArrayList(g, arrayList);
        bundle.putString(h, this.b);
        return bundle;
    }

    public String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }

    @f4h
    public lgg(String str, a... aVarArr) {
        r80.checkArgument(aVarArr.length > 0);
        this.b = str;
        this.d = aVarArr;
        this.a = aVarArr.length;
        int trackType = hfa.getTrackType(aVarArr[0].o);
        this.c = trackType == -1 ? hfa.getTrackType(aVarArr[0].n) : trackType;
        verifyCorrectness();
    }
}
