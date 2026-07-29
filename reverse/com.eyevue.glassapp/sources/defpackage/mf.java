package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mf {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final mf l = new mf(null, new b[0], 0, ij1.b, 0);
    public static final b m = new b(0).withAdCount(0);
    public static final String n = x8h.intToStringMaxRadix(1);
    public static final String o = x8h.intToStringMaxRadix(2);
    public static final String p = x8h.intToStringMaxRadix(3);
    public static final String q = x8h.intToStringMaxRadix(4);

    @l1b
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final b[] f;

    public static final class b {
        public static final String l = x8h.intToStringMaxRadix(0);
        public static final String m = x8h.intToStringMaxRadix(1);
        public static final String n = x8h.intToStringMaxRadix(2);
        public static final String o = x8h.intToStringMaxRadix(3);
        public static final String p = x8h.intToStringMaxRadix(4);
        public static final String q = x8h.intToStringMaxRadix(5);
        public static final String r = x8h.intToStringMaxRadix(6);
        public static final String s = x8h.intToStringMaxRadix(7);

        @mkh
        public static final String t = x8h.intToStringMaxRadix(8);
        public static final String u = x8h.intToStringMaxRadix(9);
        public static final String v = x8h.intToStringMaxRadix(10);
        public final long a;
        public final int b;
        public final int c;

        @Deprecated
        public final Uri[] d;
        public final h1a[] e;
        public final int[] f;
        public final long[] g;
        public final String[] h;
        public final long i;
        public final boolean j;
        public final boolean k;

        @vv1
        private static long[] copyDurationsUsWithSpaceForAdCount(long[] jArr, int i) {
            int length = jArr.length;
            int iMax = Math.max(i, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, ij1.b);
            return jArrCopyOf;
        }

        @vv1
        private static int[] copyStatesWithSpaceForAdCount(int[] iArr, int i) {
            int length = iArr.length;
            int iMax = Math.max(i, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public static b fromBundle(Bundle bundle) {
            long j = bundle.getLong(l);
            int i = bundle.getInt(m);
            int i2 = bundle.getInt(s);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(n);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(t);
            int[] intArray = bundle.getIntArray(o);
            long[] longArray = bundle.getLongArray(p);
            long j2 = bundle.getLong(q);
            boolean z = bundle.getBoolean(r);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(u);
            boolean z2 = bundle.getBoolean(v);
            if (intArray == null) {
                intArray = new int[0];
            }
            h1a[] mediaItemsFromBundleArrays = getMediaItemsFromBundleArrays(parcelableArrayList2, parcelableArrayList);
            long[] jArr = longArray == null ? new long[0] : longArray;
            String[] strArr = new String[0];
            if (stringArrayList != null) {
                strArr = (String[]) stringArrayList.toArray(strArr);
            }
            return new b(j, i, i2, intArray, mediaItemsFromBundleArrays, jArr, j2, z, strArr, z2);
        }

        private ArrayList<Bundle> getMediaItemsArrayBundles() {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            h1a[] h1aVarArr = this.e;
            int length = h1aVarArr.length;
            for (int i = 0; i < length; i++) {
                h1a h1aVar = h1aVarArr[i];
                arrayList.add(h1aVar == null ? null : h1aVar.toBundleIncludeLocalConfiguration());
            }
            return arrayList;
        }

        private static h1a[] getMediaItemsFromBundleArrays(@l1b ArrayList<Bundle> arrayList, @l1b ArrayList<Uri> arrayList2) {
            int i = 0;
            if (arrayList != null) {
                h1a[] h1aVarArr = new h1a[arrayList.size()];
                while (i < arrayList.size()) {
                    Bundle bundle = arrayList.get(i);
                    h1aVarArr[i] = bundle == null ? null : h1a.fromBundle(bundle);
                    i++;
                }
                return h1aVarArr;
            }
            if (arrayList2 == null) {
                return new h1a[0];
            }
            h1a[] h1aVarArr2 = new h1a[arrayList2.size()];
            while (i < arrayList2.size()) {
                Uri uri = arrayList2.get(i);
                h1aVarArr2[i] = uri == null ? null : h1a.fromUri(uri);
                i++;
            }
            return h1aVarArr2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b withIsPlaceholder(boolean z, boolean z2) {
            return new b(this.a, this.b, this.c, this.f, this.e, this.g, this.i, z2, this.h, z);
        }

        public b copy() {
            long j = this.a;
            int i = this.b;
            int i2 = this.c;
            int[] iArr = this.f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            h1a[] h1aVarArr = this.e;
            h1a[] h1aVarArr2 = (h1a[]) Arrays.copyOf(h1aVarArr, h1aVarArr.length);
            long[] jArr = this.g;
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            long j2 = this.i;
            boolean z = this.j;
            String[] strArr = this.h;
            return new b(j, i, i2, iArrCopyOf, h1aVarArr2, jArrCopyOf, j2, z, (String[]) Arrays.copyOf(strArr, strArr.length), this.k);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && Arrays.equals(this.e, bVar.e) && Arrays.equals(this.f, bVar.f) && Arrays.equals(this.g, bVar.g) && this.i == bVar.i && this.j == bVar.j && Arrays.equals(this.h, bVar.h) && this.k == bVar.k;
        }

        public int getFirstAdIndexToPlay() {
            return getNextAdIndexToPlay(-1);
        }

        public int getIndexOfAdId(String str) {
            int i = 0;
            while (true) {
                String[] strArr = this.h;
                if (i >= strArr.length) {
                    return -1;
                }
                if (Objects.equals(strArr[i], str)) {
                    return i;
                }
                i++;
            }
        }

        public int getNextAdIndexToPlay(@nu7(from = -1) int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.f;
                if (i3 >= iArr.length || this.j || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        public boolean hasUnplayedAds() {
            if (this.b == -1) {
                return true;
            }
            for (int i = 0; i < this.b; i++) {
                int i2 = this.f[i];
                if (i2 == 0 || i2 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = ((this.b * 31) + this.c) * 31;
            long j = this.a;
            int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.g)) * 31;
            long j2 = this.i;
            return ((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.j ? 1 : 0)) * 31) + Arrays.hashCode(this.h)) * 31) + (this.k ? 1 : 0);
        }

        public boolean isLivePostrollPlaceholder(boolean z) {
            return this.j == z && isLivePostrollPlaceholder();
        }

        public boolean shouldPlayAdGroup() {
            return this.b == -1 || getFirstAdIndexToPlay() < this.b;
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(l, this.a);
            bundle.putInt(m, this.b);
            bundle.putInt(s, this.c);
            bundle.putParcelableArrayList(n, new ArrayList<>(Arrays.asList(this.d)));
            bundle.putParcelableArrayList(t, getMediaItemsArrayBundles());
            bundle.putIntArray(o, this.f);
            bundle.putLongArray(p, this.g);
            bundle.putLong(q, this.i);
            bundle.putBoolean(r, this.j);
            bundle.putStringArrayList(u, new ArrayList<>(Arrays.asList(this.h)));
            bundle.putBoolean(v, this.k);
            return bundle;
        }

        @vv1
        public b withAdCount(int i) {
            int[] iArrCopyStatesWithSpaceForAdCount = copyStatesWithSpaceForAdCount(this.f, i);
            long[] jArrCopyDurationsUsWithSpaceForAdCount = copyDurationsUsWithSpaceForAdCount(this.g, i);
            return new b(this.a, i, this.c, iArrCopyStatesWithSpaceForAdCount, (h1a[]) Arrays.copyOf(this.e, i), jArrCopyDurationsUsWithSpaceForAdCount, this.i, this.j, (String[]) Arrays.copyOf(this.h, i), this.k);
        }

        @vv1
        public b withAdDurationsUs(long[] jArr) {
            int length = jArr.length;
            h1a[] h1aVarArr = this.e;
            if (length < h1aVarArr.length) {
                jArr = copyDurationsUsWithSpaceForAdCount(jArr, h1aVarArr.length);
            } else if (this.b != -1 && jArr.length > h1aVarArr.length) {
                jArr = Arrays.copyOf(jArr, h1aVarArr.length);
            }
            return new b(this.a, this.b, this.c, this.f, this.e, jArr, this.i, this.j, this.h, this.k);
        }

        @vv1
        public b withAdId(String str, @nu7(from = 0) int i) {
            int[] iArrCopyStatesWithSpaceForAdCount = copyStatesWithSpaceForAdCount(this.f, i + 1);
            long[] jArrCopyDurationsUsWithSpaceForAdCount = this.g;
            if (jArrCopyDurationsUsWithSpaceForAdCount.length != iArrCopyStatesWithSpaceForAdCount.length) {
                jArrCopyDurationsUsWithSpaceForAdCount = copyDurationsUsWithSpaceForAdCount(jArrCopyDurationsUsWithSpaceForAdCount, iArrCopyStatesWithSpaceForAdCount.length);
            }
            long[] jArr = jArrCopyDurationsUsWithSpaceForAdCount;
            h1a[] h1aVarArr = this.e;
            if (h1aVarArr.length != iArrCopyStatesWithSpaceForAdCount.length) {
                h1aVarArr = (h1a[]) Arrays.copyOf(h1aVarArr, iArrCopyStatesWithSpaceForAdCount.length);
            }
            h1a[] h1aVarArr2 = h1aVarArr;
            String[] strArr = this.h;
            if (strArr.length != iArrCopyStatesWithSpaceForAdCount.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrCopyStatesWithSpaceForAdCount.length);
            }
            String[] strArr2 = strArr;
            strArr2[i] = str;
            return new b(this.a, this.b, this.c, iArrCopyStatesWithSpaceForAdCount, h1aVarArr2, jArr, this.i, this.j, strArr2, this.k);
        }

        @vv1
        public b withAdMediaItem(h1a h1aVar, @nu7(from = 0) int i) {
            int[] iArrCopyStatesWithSpaceForAdCount = copyStatesWithSpaceForAdCount(this.f, i + 1);
            long[] jArrCopyDurationsUsWithSpaceForAdCount = this.g;
            if (jArrCopyDurationsUsWithSpaceForAdCount.length != iArrCopyStatesWithSpaceForAdCount.length) {
                jArrCopyDurationsUsWithSpaceForAdCount = copyDurationsUsWithSpaceForAdCount(jArrCopyDurationsUsWithSpaceForAdCount, iArrCopyStatesWithSpaceForAdCount.length);
            }
            long[] jArr = jArrCopyDurationsUsWithSpaceForAdCount;
            h1a[] h1aVarArr = (h1a[]) Arrays.copyOf(this.e, iArrCopyStatesWithSpaceForAdCount.length);
            h1aVarArr[i] = h1aVar;
            iArrCopyStatesWithSpaceForAdCount[i] = 1;
            String[] strArr = this.h;
            if (strArr.length != iArrCopyStatesWithSpaceForAdCount.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrCopyStatesWithSpaceForAdCount.length);
            }
            return new b(this.a, this.b, this.c, iArrCopyStatesWithSpaceForAdCount, h1aVarArr, jArr, this.i, this.j, strArr, this.k);
        }

        @vv1
        public b withAdState(int i, @nu7(from = 0) int i2) {
            int i3 = this.b;
            r80.checkArgument(i3 == -1 || i2 < i3);
            int[] iArrCopyStatesWithSpaceForAdCount = copyStatesWithSpaceForAdCount(this.f, i2 + 1);
            int i4 = iArrCopyStatesWithSpaceForAdCount[i2];
            r80.checkArgument(i4 == 0 || i4 == 1 || i4 == i);
            long[] jArrCopyDurationsUsWithSpaceForAdCount = this.g;
            if (jArrCopyDurationsUsWithSpaceForAdCount.length != iArrCopyStatesWithSpaceForAdCount.length) {
                jArrCopyDurationsUsWithSpaceForAdCount = copyDurationsUsWithSpaceForAdCount(jArrCopyDurationsUsWithSpaceForAdCount, iArrCopyStatesWithSpaceForAdCount.length);
            }
            long[] jArr = jArrCopyDurationsUsWithSpaceForAdCount;
            h1a[] h1aVarArr = this.e;
            if (h1aVarArr.length != iArrCopyStatesWithSpaceForAdCount.length) {
                h1aVarArr = (h1a[]) Arrays.copyOf(h1aVarArr, iArrCopyStatesWithSpaceForAdCount.length);
            }
            h1a[] h1aVarArr2 = h1aVarArr;
            String[] strArr = this.h;
            if (strArr.length != iArrCopyStatesWithSpaceForAdCount.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrCopyStatesWithSpaceForAdCount.length);
            }
            String[] strArr2 = strArr;
            iArrCopyStatesWithSpaceForAdCount[i2] = i;
            return new b(this.a, this.b, this.c, iArrCopyStatesWithSpaceForAdCount, h1aVarArr2, jArr, this.i, this.j, strArr2, this.k);
        }

        @vv1
        @Deprecated
        public b withAdUri(Uri uri, @nu7(from = 0) int i) {
            return withAdMediaItem(h1a.fromUri(uri), i);
        }

        @vv1
        public b withAllAdsReset() {
            if (this.b == -1) {
                return this;
            }
            int[] iArr = this.f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                int i2 = iArrCopyOf[i];
                if (i2 == 3 || i2 == 2 || i2 == 4) {
                    iArrCopyOf[i] = this.e[i] == null ? 0 : 1;
                }
            }
            return new b(this.a, length, this.c, iArrCopyOf, this.e, this.g, this.i, this.j, this.h, this.k);
        }

        @vv1
        public b withAllAdsSkipped() {
            if (this.b == -1) {
                return new b(this.a, 0, this.c, new int[0], new h1a[0], new long[0], this.i, this.j, this.h, this.k);
            }
            int[] iArr = this.f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                int i2 = iArrCopyOf[i];
                if (i2 == 1 || i2 == 0) {
                    iArrCopyOf[i] = 2;
                }
            }
            return new b(this.a, length, this.c, iArrCopyOf, this.e, this.g, this.i, this.j, this.h, this.k);
        }

        @vv1
        public b withContentResumeOffsetUs(long j) {
            return new b(this.a, this.b, this.c, this.f, this.e, this.g, j, this.j, this.h, this.k);
        }

        @vv1
        public b withIsServerSideInserted(boolean z) {
            return new b(this.a, this.b, this.c, this.f, this.e, this.g, this.i, z, this.h, this.k);
        }

        public b withLastAdRemoved() {
            int[] iArr = this.f;
            int length = iArr.length - 1;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            h1a[] h1aVarArr = (h1a[]) Arrays.copyOf(this.e, length);
            long[] jArrCopyOf = this.g;
            if (jArrCopyOf.length > length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, length);
            }
            long[] jArr = jArrCopyOf;
            return new b(this.a, length, this.c, iArrCopyOf, h1aVarArr, jArr, x8h.sum(jArr), this.j, (String[]) Arrays.copyOf(this.h, length), this.k);
        }

        public b withOriginalAdCount(int i) {
            return new b(this.a, this.b, i, this.f, this.e, this.g, this.i, this.j, this.h, this.k);
        }

        @vv1
        public b withTimeUs(long j) {
            return new b(j, this.b, this.c, this.f, this.e, this.g, this.i, this.j, this.h, this.k);
        }

        public b(long j) {
            this(j, -1, -1, new int[0], new h1a[0], new long[0], 0L, false, new String[0], false);
        }

        public boolean isLivePostrollPlaceholder() {
            return this.k && this.a == Long.MIN_VALUE && this.b == -1;
        }

        private b(long j, int i, int i2, int[] iArr, h1a[] h1aVarArr, long[] jArr, long j2, boolean z, String[] strArr, boolean z2) {
            int i3 = 0;
            r80.checkArgument(iArr.length == h1aVarArr.length);
            this.a = j;
            this.b = i;
            this.c = i2;
            this.f = iArr;
            this.e = h1aVarArr;
            this.g = jArr;
            this.i = j2;
            this.j = z;
            this.d = new Uri[h1aVarArr.length];
            while (true) {
                Uri[] uriArr = this.d;
                if (i3 < uriArr.length) {
                    h1a h1aVar = h1aVarArr[i3];
                    uriArr[i3] = h1aVar == null ? null : ((h1a.h) r80.checkNotNull(h1aVar.b)).a;
                    i3++;
                } else {
                    this.h = strArr;
                    this.k = z2;
                    return;
                }
            }
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public mf(Object obj, long... jArr) {
        this(obj, createEmptyAdGroups(jArr), 0L, ij1.b, 0);
    }

    private static b[] createEmptyAdGroups(long[] jArr) {
        int length = jArr.length;
        b[] bVarArr = new b[length];
        for (int i2 = 0; i2 < length; i2++) {
            bVarArr[i2] = new b(jArr[i2]);
        }
        return bVarArr;
    }

    public static mf fromAdPlaybackState(Object obj, mf mfVar) {
        int i2 = mfVar.b - mfVar.e;
        b[] bVarArr = new b[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            b bVar = mfVar.f[i3];
            long j2 = bVar.a;
            int i4 = bVar.b;
            int i5 = bVar.c;
            int[] iArr = bVar.f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            h1a[] h1aVarArr = bVar.e;
            h1a[] h1aVarArr2 = (h1a[]) Arrays.copyOf(h1aVarArr, h1aVarArr.length);
            long[] jArr = bVar.g;
            bVarArr[i3] = new b(j2, i4, i5, iArrCopyOf, h1aVarArr2, Arrays.copyOf(jArr, jArr.length), bVar.i, bVar.j, bVar.h, bVar.k);
        }
        return new mf(obj, bVarArr, mfVar.c, mfVar.d, mfVar.e);
    }

    public static mf fromBundle(Bundle bundle) {
        b[] bVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(n);
        if (parcelableArrayList == null) {
            bVarArr = new b[0];
        } else {
            b[] bVarArr2 = new b[parcelableArrayList.size()];
            for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                bVarArr2[i2] = b.fromBundle((Bundle) parcelableArrayList.get(i2));
            }
            bVarArr = bVarArr2;
        }
        String str = o;
        mf mfVar = l;
        return new mf(null, bVarArr, bundle.getLong(str, mfVar.c), bundle.getLong(p, mfVar.d), bundle.getInt(q, mfVar.e));
    }

    private boolean isPositionBeforeAdGroup(long j2, long j3, int i2) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        b adGroup = getAdGroup(i2);
        long j4 = adGroup.a;
        if (j4 == Long.MIN_VALUE) {
            return j3 == ij1.b || adGroup.isLivePostrollPlaceholder() || j2 < j3;
        }
        return j2 < j4;
    }

    @mkh
    public mf a(int i2, boolean z, boolean z2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b bVar = bVarArr[i3];
        if (bVar.k == z && bVar.j == z2) {
            return this;
        }
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withIsPlaceholder(z, z2);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf copy() {
        int length = this.f.length;
        b[] bVarArr = new b[length];
        for (int i2 = 0; i2 < length; i2++) {
            bVarArr[i2] = this.f[i2].copy();
        }
        return new mf(this.a, bVarArr, this.c, this.d, this.e);
    }

    public boolean endsWithLivePostrollPlaceHolder() {
        int i2 = this.b - 1;
        return i2 >= 0 && isLivePostrollPlaceholder(i2);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mf.class != obj.getClass()) {
            return false;
        }
        mf mfVar = (mf) obj;
        return Objects.equals(this.a, mfVar.a) && this.b == mfVar.b && this.c == mfVar.c && this.d == mfVar.d && this.e == mfVar.e && Arrays.equals(this.f, mfVar.f);
    }

    public b getAdGroup(@nu7(from = 0) int i2) {
        int i3 = this.e;
        return i2 < i3 ? m : this.f[i2 - i3];
    }

    public int getAdGroupIndexAfterPositionUs(long j2, long j3) {
        if (j2 == Long.MIN_VALUE) {
            return -1;
        }
        if (j3 != ij1.b && j2 >= j3) {
            return -1;
        }
        int i2 = this.e;
        while (i2 < this.b && ((getAdGroup(i2).a != Long.MIN_VALUE && getAdGroup(i2).a <= j2) || !getAdGroup(i2).shouldPlayAdGroup())) {
            i2++;
        }
        if (i2 >= this.b) {
            return -1;
        }
        if (j3 == ij1.b || getAdGroup(i2).a <= j3) {
            return i2;
        }
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long j2, long j3) {
        int i2 = this.b - 1;
        int i3 = i2 - (isLivePostrollPlaceholder(i2) ? 1 : 0);
        while (i3 >= 0 && isPositionBeforeAdGroup(j2, j3, i3)) {
            i3--;
        }
        if (i3 < 0 || !getAdGroup(i3).hasUnplayedAds()) {
            return -1;
        }
        return i3;
    }

    public int getAdIndexOfAdId(int i2, String str) {
        return getAdGroup(i2).getIndexOfAdId(str);
    }

    public int hashCode() {
        int i2 = this.b * 31;
        Object obj = this.a;
        return ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + this.e) * 31) + Arrays.hashCode(this.f);
    }

    public boolean isAdInErrorState(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        b adGroup;
        int i4;
        return i2 < this.b && (i4 = (adGroup = getAdGroup(i2)).b) != -1 && i3 < i4 && adGroup.f[i3] == 4;
    }

    public boolean isLivePostrollPlaceholder(int i2) {
        return i2 == this.b - 1 && getAdGroup(i2).isLivePostrollPlaceholder();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (b bVar : this.f) {
            arrayList.add(bVar.toBundle());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(n, arrayList);
        }
        long j2 = this.c;
        mf mfVar = l;
        if (j2 != mfVar.c) {
            bundle.putLong(o, j2);
        }
        long j3 = this.d;
        if (j3 != mfVar.d) {
            bundle.putLong(p, j3);
        }
        int i2 = this.e;
        if (i2 != mfVar.e) {
            bundle.putInt(q, i2);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.a);
        sb.append(", adResumePositionUs=");
        sb.append(this.c);
        sb.append(", adGroups=[");
        for (int i2 = 0; i2 < this.f.length; i2++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < this.f[i2].f.length; i3++) {
                sb.append("ad(state=");
                int i4 = this.f[i2].f[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append(t2c.n);
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f[i2].g[i3]);
                sb.append(')');
                if (i3 < this.f[i2].f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < this.f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    @vv1
    public mf withAdCount(@nu7(from = 0) int i2, @nu7(from = 1) int i3) {
        r80.checkArgument(i3 > 0);
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        if (bVarArr[i4].b == i3) {
            return this;
        }
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = this.f[i4].withAdCount(i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withAdDurationsUs(long[][] jArr) {
        int i2 = 0;
        r80.checkArgument(jArr.length == this.b);
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        while (true) {
            int i3 = this.b;
            int i4 = this.e;
            if (i2 >= i3 - i4) {
                return new mf(this.a, bVarArr2, this.c, this.d, i4);
            }
            bVarArr2[i2] = bVarArr2[i2].withAdDurationsUs(jArr[i4 + i2]);
            i2++;
        }
    }

    @vv1
    public mf withAdGroupTimeUs(@nu7(from = 0) int i2, long j2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = this.f[i3].withTimeUs(j2);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withAdId(@nu7(from = 0) int i2, @nu7(from = 0) int i3, String str) {
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = bVarArr2[i4].withAdId(str, i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withAdLoadError(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = bVarArr2[i4].withAdState(4, i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withAdResumePositionUs(long j2) {
        return this.c == j2 ? this : new mf(this.a, this.f, j2, this.d, this.e);
    }

    @vv1
    public mf withAdsId(Object obj) {
        return new mf(obj, this.f, this.c, this.d, this.e);
    }

    @vv1
    public mf withAvailableAd(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        return withAvailableAdMediaItem(i2, i3, h1a.fromUri(Uri.EMPTY));
    }

    @vv1
    public mf withAvailableAdMediaItem(@nu7(from = 0) int i2, @nu7(from = 0) int i3, h1a h1aVar) {
        h1a.h hVar;
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        r80.checkState(bVarArr2[i4].j || !((hVar = h1aVar.b) == null || hVar.a.equals(Uri.EMPTY)));
        bVarArr2[i4] = bVarArr2[i4].withAdMediaItem(h1aVar, i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    @Deprecated
    public mf withAvailableAdUri(@nu7(from = 0) int i2, @nu7(from = 0) int i3, Uri uri) {
        return withAvailableAdMediaItem(i2, i3, h1a.fromUri(uri));
    }

    @vv1
    public mf withContentDurationUs(long j2) {
        return this.d == j2 ? this : new mf(this.a, this.f, this.c, j2, this.e);
    }

    @vv1
    public mf withContentResumeOffsetUs(@nu7(from = 0) int i2, long j2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        if (bVarArr[i3].i == j2) {
            return this;
        }
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withContentResumeOffsetUs(j2);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withIsServerSideInserted(@nu7(from = 0) int i2, boolean z) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        if (bVarArr[i3].j == z) {
            return this;
        }
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withIsServerSideInserted(z);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withLastAdRemoved(@nu7(from = 0) int i2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withLastAdRemoved();
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @Deprecated
    @xp7(replacement = "this.withLivePostrollPlaceholderAppended(true)")
    public mf withLivePostrollPlaceholderAppended() {
        return withLivePostrollPlaceholderAppended(true);
    }

    @vv1
    public mf withNewAdGroup(@nu7(from = 0) int i2, long j2) {
        int i3 = i2 - this.e;
        b bVar = new b(j2);
        b[] bVarArr = (b[]) x8h.nullSafeArrayAppend(this.f, bVar);
        System.arraycopy(bVarArr, i3, bVarArr, i3 + 1, this.f.length - i3);
        bVarArr[i3] = bVar;
        return new mf(this.a, bVarArr, this.c, this.d, this.e);
    }

    @vv1
    public mf withOriginalAdCount(@nu7(from = 0) int i2, int i3) {
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        if (bVarArr[i4].c == i3) {
            return this;
        }
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = bVarArr2[i4].withOriginalAdCount(i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withPlayedAd(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = bVarArr2[i4].withAdState(3, i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withRemovedAdGroupCount(@nu7(from = 0) int i2) {
        int i3 = this.e;
        if (i3 == i2) {
            return this;
        }
        r80.checkArgument(i2 > i3);
        int i4 = this.b - i2;
        b[] bVarArr = new b[i4];
        System.arraycopy(this.f, i2 - this.e, bVarArr, 0, i4);
        return new mf(this.a, bVarArr, this.c, this.d, i2);
    }

    @vv1
    public mf withRemovedAdGroupCountBefore(long j2) {
        int i2 = this.e;
        while (i2 < this.b) {
            long j3 = getAdGroup(i2).a;
            if (j2 <= j3 || j3 == Long.MIN_VALUE) {
                break;
            }
            i2++;
        }
        return withRemovedAdGroupCount(i2);
    }

    @vv1
    public mf withResetAdGroup(@nu7(from = 0) int i2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withAllAdsReset();
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withSkippedAd(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        int i4 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i4] = bVarArr2[i4].withAdState(2, i3);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    @vv1
    public mf withSkippedAdGroup(@nu7(from = 0) int i2) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withAllAdsSkipped();
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }

    public boolean isLivePostrollPlaceholder(int i2, boolean z) {
        return i2 == this.b - 1 && getAdGroup(i2).isLivePostrollPlaceholder(z);
    }

    public mf withLivePostrollPlaceholderAppended(boolean z) {
        return withNewAdGroup(this.b, Long.MIN_VALUE).a(this.b, true, z);
    }

    private mf(@l1b Object obj, b[] bVarArr, long j2, long j3, int i2) {
        this.a = obj;
        this.c = j2;
        this.d = j3;
        this.b = bVarArr.length + i2;
        this.f = bVarArr;
        this.e = i2;
    }

    public boolean endsWithLivePostrollPlaceHolder(boolean z) {
        int i2 = this.b - 1;
        return i2 >= 0 && isLivePostrollPlaceholder(i2, z);
    }

    @vv1
    public mf withAdDurationsUs(@nu7(from = 0) int i2, long... jArr) {
        int i3 = i2 - this.e;
        b[] bVarArr = this.f;
        b[] bVarArr2 = (b[]) x8h.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i3] = bVarArr2[i3].withAdDurationsUs(jArr);
        return new mf(this.a, bVarArr2, this.c, this.d, this.e);
    }
}
