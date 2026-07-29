package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ihg {
    public static final ihg b = new ihg(qk7.of());
    public static final String c = x8h.intToStringMaxRadix(0);
    public final qk7<a> a;

    public static final class a {
        public static final String f = x8h.intToStringMaxRadix(0);
        public static final String g = x8h.intToStringMaxRadix(1);
        public static final String h = x8h.intToStringMaxRadix(3);
        public static final String i = x8h.intToStringMaxRadix(4);
        public final int a;
        public final lgg b;
        public final boolean c;
        public final int[] d;
        public final boolean[] e;

        @f4h
        public a(lgg lggVar, boolean z, int[] iArr, boolean[] zArr) {
            int i2 = lggVar.a;
            this.a = i2;
            boolean z2 = false;
            r80.checkArgument(i2 == iArr.length && i2 == zArr.length);
            this.b = lggVar;
            if (z && i2 > 1) {
                z2 = true;
            }
            this.c = z2;
            this.d = (int[]) iArr.clone();
            this.e = (boolean[]) zArr.clone();
        }

        @f4h
        public static a fromBundle(Bundle bundle) {
            lgg lggVarFromBundle = lgg.fromBundle((Bundle) r80.checkNotNull(bundle.getBundle(f)));
            return new a(lggVarFromBundle, bundle.getBoolean(i, false), (int[]) tia.firstNonNull(bundle.getIntArray(g), new int[lggVarFromBundle.a]), (boolean[]) tia.firstNonNull(bundle.getBooleanArray(h), new boolean[lggVarFromBundle.a]));
        }

        @f4h
        public a copyWithId(String str) {
            return new a(this.b.copyWithId(str), this.c, this.d, this.e);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.c == aVar.c && this.b.equals(aVar.b) && Arrays.equals(this.d, aVar.d) && Arrays.equals(this.e, aVar.e);
        }

        public lgg getMediaTrackGroup() {
            return this.b;
        }

        public androidx.media3.common.a getTrackFormat(int i2) {
            return this.b.getFormat(i2);
        }

        @f4h
        public int getTrackSupport(int i2) {
            return this.d[i2];
        }

        public int getType() {
            return this.b.c;
        }

        public int hashCode() {
            return (((((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e);
        }

        public boolean isAdaptiveSupported() {
            return this.c;
        }

        public boolean isSelected() {
            return o91.contains(this.e, true);
        }

        public boolean isSupported() {
            return isSupported(false);
        }

        public boolean isTrackSelected(int i2) {
            return this.e[i2];
        }

        public boolean isTrackSupported(int i2) {
            return isTrackSupported(i2, false);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f, this.b.toBundle());
            bundle.putIntArray(g, this.d);
            bundle.putBooleanArray(h, this.e);
            bundle.putBoolean(i, this.c);
            return bundle;
        }

        public boolean isSupported(boolean z) {
            for (int i2 = 0; i2 < this.d.length; i2++) {
                if (isTrackSupported(i2, z)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isTrackSupported(int i2, boolean z) {
            int i3 = this.d[i2];
            return i3 == 4 || (z && i3 == 3);
        }
    }

    @f4h
    public ihg(List<a> list) {
        this.a = qk7.copyOf((Collection) list);
    }

    @f4h
    public static ihg fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(c);
        return new ihg(parcelableArrayList == null ? qk7.of() : xf1.fromBundleList(new bn6() { // from class: hhg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ihg.a.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList));
    }

    public boolean containsType(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (this.a.get(i2).getType() == i) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ihg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ihg) obj).a);
    }

    public qk7<a> getGroups() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public boolean isTypeSelected(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            a aVar = this.a.get(i2);
            if (aVar.isSelected() && aVar.getType() == i) {
                return true;
            }
        }
        return false;
    }

    public boolean isTypeSupported(int i) {
        return isTypeSupported(i, false);
    }

    @f4h
    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i) {
        return isTypeSupportedOrEmpty(i, false);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(c, xf1.toBundleArrayList(this.a, new bn6() { // from class: ghg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ((ihg.a) obj).toBundle();
            }
        }));
        return bundle;
    }

    public boolean isTypeSupported(int i, boolean z) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (this.a.get(i2).getType() == i && this.a.get(i2).isSupported(z)) {
                return true;
            }
        }
        return false;
    }

    @f4h
    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i, boolean z) {
        return !containsType(i) || isTypeSupported(i, z);
    }
}
