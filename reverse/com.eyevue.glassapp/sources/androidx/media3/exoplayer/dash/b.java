package androidx.media3.exoplayer.dash;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.dash.b;
import androidx.media3.exoplayer.k;
import defpackage.bge;
import defpackage.bn6;
import defpackage.dy8;
import defpackage.ez8;
import defpackage.gld;
import defpackage.gn;
import defpackage.gn2;
import defpackage.hfa;
import defpackage.hh;
import defpackage.hx1;
import defpackage.ij1;
import defpackage.iy4;
import defpackage.j9h;
import defpackage.js4;
import defpackage.k04;
import defpackage.ke3;
import defpackage.l1b;
import defpackage.l45;
import defpackage.lg9;
import defpackage.lgg;
import defpackage.mbe;
import defpackage.o4a;
import defpackage.pgg;
import defpackage.qk7;
import defpackage.qz8;
import defpackage.rs0;
import defpackage.ry4;
import defpackage.u32;
import defpackage.uic;
import defpackage.vj4;
import defpackage.w6c;
import defpackage.wj4;
import defpackage.x8h;
import defpackage.y08;
import defpackage.y2e;
import defpackage.y8a;
import defpackage.zmg;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements o4a, bge.a<hx1<androidx.media3.exoplayer.dash.a>>, hx1.b<androidx.media3.exoplayer.dash.a> {
    public static final Pattern q1 = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern r1 = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final long C;
    public final qz8 F;
    public final gn H;
    public final pgg L;
    public final a[] M;
    public final gn2 N;
    public final d Q;
    public final y8a.a Y;
    public final vj4.a Z;
    public final int a;
    public final androidx.media3.exoplayer.dash.a.InterfaceC0146a b;

    @l1b
    public final zmg c;

    @l1b
    public final u32 d;
    public final wj4 e;
    public final ez8 f;
    public final uic g1;

    @l1b
    public o4a.a h1;
    public bge k1;
    public ke3 l1;
    public final rs0 m;
    public int m1;
    public List<ry4> n1;
    public long p1;
    public boolean o1 = true;
    public hx1<androidx.media3.exoplayer.dash.a>[] i1 = newSampleStreamArray(0);
    public iy4[] j1 = new iy4[0];
    public final IdentityHashMap<hx1<androidx.media3.exoplayer.dash.a>, d.c> X = new IdentityHashMap<>();

    public static final class a {
        public static final int i = 0;
        public static final int j = 1;
        public static final int k = 2;
        public final int[] a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final qk7<androidx.media3.common.a> h;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.b$a$a, reason: collision with other inner class name */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0147a {
        }

        private a(int i2, int i3, int[] iArr, int i4, int i5, int i6, int i7, qk7<androidx.media3.common.a> qk7Var) {
            this.b = i2;
            this.a = iArr;
            this.c = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.d = i7;
            this.h = qk7Var;
        }

        public static a embeddedClosedCaptionTrack(int[] iArr, int i2, qk7<androidx.media3.common.a> qk7Var) {
            return new a(3, 1, iArr, i2, -1, -1, -1, qk7Var);
        }

        public static a embeddedEmsgTrack(int[] iArr, int i2) {
            return new a(5, 1, iArr, i2, -1, -1, -1, qk7.of());
        }

        public static a mpdEventTrack(int i2) {
            return new a(5, 2, new int[0], -1, -1, -1, i2, qk7.of());
        }

        public static a primaryTrack(int i2, int[] iArr, int i3, int i4, int i5) {
            return new a(i2, 0, iArr, i3, i4, i5, -1, qk7.of());
        }
    }

    public b(int i, ke3 ke3Var, rs0 rs0Var, int i2, androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, @l1b zmg zmgVar, @l1b u32 u32Var, wj4 wj4Var, vj4.a aVar, ez8 ez8Var, y8a.a aVar2, long j, qz8 qz8Var, gn gnVar, gn2 gn2Var, d.b bVar, uic uicVar) {
        this.a = i;
        this.l1 = ke3Var;
        this.m = rs0Var;
        this.m1 = i2;
        this.b = interfaceC0146a;
        this.c = zmgVar;
        this.d = u32Var;
        this.e = wj4Var;
        this.Z = aVar;
        this.f = ez8Var;
        this.Y = aVar2;
        this.C = j;
        this.F = qz8Var;
        this.H = gnVar;
        this.N = gn2Var;
        this.g1 = uicVar;
        this.Q = new d(ke3Var, bVar, gnVar);
        this.k1 = gn2Var.empty();
        w6c period = ke3Var.getPeriod(i2);
        List<ry4> list = period.d;
        this.n1 = list;
        Pair<pgg, a[]> pairBuildTrackGroups = buildTrackGroups(wj4Var, interfaceC0146a, period.c, list);
        this.L = (pgg) pairBuildTrackGroups.first;
        this.M = (a[]) pairBuildTrackGroups.second;
    }

    private static void buildManifestEventTrackGroupInfos(List<ry4> list, lgg[] lggVarArr, a[] aVarArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            ry4 ry4Var = list.get(i2);
            lggVarArr[i] = new lgg(ry4Var.id() + j9h.c + i2, new androidx.media3.common.a.b().setId(ry4Var.id()).setSampleMimeType(hfa.N0).build());
            aVarArr[i] = a.mpdEventTrack(i2);
            i2++;
            i++;
        }
    }

    private static int buildPrimaryAndEmbeddedTrackGroupInfos(wj4 wj4Var, androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, List<hh> list, int[][] iArr, int i, boolean[] zArr, androidx.media3.common.a[][] aVarArr, lgg[] lggVarArr, a[] aVarArr2) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).c);
            }
            int size = arrayList.size();
            androidx.media3.common.a[] aVarArr3 = new androidx.media3.common.a[size];
            for (int i7 = 0; i7 < size; i7++) {
                androidx.media3.common.a aVar = ((gld) arrayList.get(i7)).c;
                aVarArr3[i7] = aVar.buildUpon().setCryptoType(wj4Var.getCryptoType(aVar)).build();
            }
            hh hhVar = list.get(iArr2[0]);
            long j = hhVar.a;
            String string = j != -1 ? Long.toString(j) : "unset:" + i4;
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i5 + 2;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (aVarArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            maybeUpdateFormatsForParsedText(interfaceC0146a, aVarArr3);
            lggVarArr[i5] = new lgg(string, aVarArr3);
            aVarArr2[i5] = a.primaryTrack(hhVar.b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                String str = string + ":emsg";
                lggVarArr[i8] = new lgg(str, new androidx.media3.common.a.b().setId(str).setSampleMimeType(hfa.N0).build());
                aVarArr2[i8] = a.embeddedEmsgTrack(iArr2, i5);
            }
            if (i2 != -1) {
                aVarArr2[i2] = a.embeddedClosedCaptionTrack(iArr2, i5, qk7.copyOf(aVarArr[i4]));
                maybeUpdateFormatsForParsedText(interfaceC0146a, aVarArr[i4]);
                lggVarArr[i2] = new lgg(string + ":cc", aVarArr[i4]);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    private hx1<androidx.media3.exoplayer.dash.a> buildSampleStream(a aVar, l45 l45Var, long j) {
        int i;
        lgg lggVar;
        int i2;
        int i3 = aVar.f;
        boolean z = i3 != -1;
        d.c cVarNewPlayerTrackEmsgHandler = null;
        if (z) {
            lggVar = this.L.get(i3);
            i = 1;
        } else {
            i = 0;
            lggVar = null;
        }
        int i4 = aVar.g;
        qk7<androidx.media3.common.a> qk7VarOf = i4 != -1 ? this.M[i4].h : qk7.of();
        int size = i + qk7VarOf.size();
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[size];
        int[] iArr = new int[size];
        if (z) {
            aVarArr[0] = lggVar.getFormat(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < qk7VarOf.size(); i5++) {
            androidx.media3.common.a aVar2 = qk7VarOf.get(i5);
            aVarArr[i2] = aVar2;
            iArr[i2] = 3;
            arrayList.add(aVar2);
            i2++;
        }
        if (this.l1.d && z) {
            cVarNewPlayerTrackEmsgHandler = this.Q.newPlayerTrackEmsgHandler();
        }
        d.c cVar = cVarNewPlayerTrackEmsgHandler;
        hx1<androidx.media3.exoplayer.dash.a> hx1Var = new hx1<>(aVar.b, iArr, aVarArr, this.b.createDashChunkSource(this.F, this.l1, this.m, this.m1, aVar.a, l45Var, aVar.b, this.C, z, arrayList, cVar, this.c, this.g1, this.d), this, this.H, j, this.e, this.Z, this.f, this.Y, this.o1, null);
        synchronized (this) {
            this.X.put(hx1Var, cVar);
        }
        return hx1Var;
    }

    private static Pair<pgg, a[]> buildTrackGroups(wj4 wj4Var, androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, List<hh> list, List<ry4> list2) {
        int[][] groupedAdaptationSetIndices = getGroupedAdaptationSetIndices(list);
        int length = groupedAdaptationSetIndices.length;
        boolean[] zArr = new boolean[length];
        androidx.media3.common.a[][] aVarArr = new androidx.media3.common.a[length][];
        int iIdentifyEmbeddedTracks = identifyEmbeddedTracks(length, list, groupedAdaptationSetIndices, zArr, aVarArr) + length + list2.size();
        lgg[] lggVarArr = new lgg[iIdentifyEmbeddedTracks];
        a[] aVarArr2 = new a[iIdentifyEmbeddedTracks];
        buildManifestEventTrackGroupInfos(list2, lggVarArr, aVarArr2, buildPrimaryAndEmbeddedTrackGroupInfos(wj4Var, interfaceC0146a, list, groupedAdaptationSetIndices, length, zArr, aVarArr, lggVarArr, aVarArr2));
        return Pair.create(new pgg(lggVarArr), aVarArr2);
    }

    private static boolean canMergeAdaptationSets(hh hhVar, hh hhVar2) {
        if (hhVar.b != hhVar2.b) {
            return false;
        }
        if (hhVar.c.isEmpty() || hhVar2.c.isEmpty()) {
            return true;
        }
        androidx.media3.common.a aVar = hhVar.c.get(0).c;
        androidx.media3.common.a aVar2 = hhVar2.c.get(0).c;
        return Objects.equals(aVar.d, aVar2.d) && (aVar.f & (-16385)) == (aVar2.f & (-16385));
    }

    @l1b
    private static k04 findAdaptationSetSwitchingProperty(List<k04> list) {
        return findDescriptor(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @l1b
    private static k04 findDescriptor(List<k04> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if (str.equals(k04Var.a)) {
                return k04Var;
            }
        }
        return null;
    }

    @l1b
    private static k04 findTrickPlayProperty(List<k04> list) {
        return findDescriptor(list, "http://dashif.org/guidelines/trickmode");
    }

    private static androidx.media3.common.a[] getClosedCaptionTrackFormats(List<hh> list, int[] iArr) {
        for (int i : iArr) {
            hh hhVar = list.get(i);
            List<k04> list2 = list.get(i).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                k04 k04Var = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(k04Var.a)) {
                    return parseClosedCaptionDescriptor(k04Var, q1, new androidx.media3.common.a.b().setSampleMimeType(hfa.z0).setId(hhVar.a + ":cea608").build());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(k04Var.a)) {
                    return parseClosedCaptionDescriptor(k04Var, r1, new androidx.media3.common.a.b().setSampleMimeType(hfa.A0).setId(hhVar.a + ":cea708").build());
                }
            }
        }
        return new androidx.media3.common.a[0];
    }

    private static int[][] getGroupedAdaptationSetIndices(List<hh> list) {
        k04 k04VarFindAdaptationSetSwitchingProperty;
        Integer num;
        int size = list.size();
        HashMap mapNewHashMapWithExpectedSize = lg9.newHashMapWithExpectedSize(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            mapNewHashMapWithExpectedSize.put(Long.valueOf(list.get(i).a), Integer.valueOf(i));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            hh hhVar = list.get(i2);
            k04 k04VarFindTrickPlayProperty = findTrickPlayProperty(hhVar.e);
            if (k04VarFindTrickPlayProperty == null) {
                k04VarFindTrickPlayProperty = findTrickPlayProperty(hhVar.f);
            }
            int iIntValue = (k04VarFindTrickPlayProperty == null || (num = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(k04VarFindTrickPlayProperty.b)))) == null || !canMergeAdaptationSets(hhVar, list.get(num.intValue()))) ? i2 : num.intValue();
            if (iIntValue == i2 && (k04VarFindAdaptationSetSwitchingProperty = findAdaptationSetSwitchingProperty(hhVar.f)) != null) {
                for (String str : x8h.split(k04VarFindAdaptationSetSwitchingProperty.b, ",")) {
                    Integer num2 = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && canMergeAdaptationSets(hhVar, list.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i2) {
                List list2 = (List) sparseArray.get(i2);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i2, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i3 = 0; i3 < size2; i3++) {
            int[] array = y08.toArray((Collection) arrayList.get(i3));
            iArr[i3] = array;
            Arrays.sort(array);
        }
        return iArr;
    }

    private int getPrimaryStreamIndex(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.M[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.M[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    private int[] getStreamIndexToTrackGroupIndex(l45[] l45VarArr) {
        int[] iArr = new int[l45VarArr.length];
        for (int i = 0; i < l45VarArr.length; i++) {
            l45 l45Var = l45VarArr[i];
            if (l45Var != null) {
                iArr[i] = this.L.indexOf(l45Var.getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    private static boolean hasEventMessageTrack(List<hh> list, int[] iArr) {
        for (int i : iArr) {
            List<gld> list2 = list.get(i).c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).f.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int identifyEmbeddedTracks(int i, List<hh> list, int[][] iArr, boolean[] zArr, androidx.media3.common.a[][] aVarArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (hasEventMessageTrack(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            androidx.media3.common.a[] closedCaptionTrackFormats = getClosedCaptionTrackFormats(list, iArr[i3]);
            aVarArr[i3] = closedCaptionTrackFormats;
            if (closedCaptionTrackFormats.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$selectTracks$0(hx1 hx1Var) {
        return qk7.of(Integer.valueOf(hx1Var.a));
    }

    private static void maybeUpdateFormatsForParsedText(androidx.media3.exoplayer.dash.a.InterfaceC0146a interfaceC0146a, androidx.media3.common.a[] aVarArr) {
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = interfaceC0146a.getOutputTextFormat(aVarArr[i]);
        }
    }

    private static hx1<androidx.media3.exoplayer.dash.a>[] newSampleStreamArray(int i) {
        return new hx1[i];
    }

    private static androidx.media3.common.a[] parseClosedCaptionDescriptor(k04 k04Var, Pattern pattern, androidx.media3.common.a aVar) {
        String str = k04Var.b;
        if (str == null) {
            return new androidx.media3.common.a[]{aVar};
        }
        String[] strArrSplit = x8h.split(str, ";");
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            Matcher matcher = pattern.matcher(strArrSplit[i]);
            if (!matcher.matches()) {
                return new androidx.media3.common.a[]{aVar};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            aVarArr[i] = aVar.buildUpon().setId(aVar.a + j9h.c + i2).setAccessibilityChannel(i2).setLanguage(matcher.group(2)).build();
        }
        return aVarArr;
    }

    private void releaseDisabledStreams(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr) {
        for (int i = 0; i < l45VarArr.length; i++) {
            if (l45VarArr[i] == null || !zArr[i]) {
                y2e y2eVar = y2eVarArr[i];
                if (y2eVar instanceof hx1) {
                    ((hx1) y2eVar).release(this);
                } else if (y2eVar instanceof hx1.a) {
                    ((hx1.a) y2eVar).release();
                }
                y2eVarArr[i] = null;
            }
        }
    }

    private void releaseOrphanEmbeddedStreams(l45[] l45VarArr, y2e[] y2eVarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < l45VarArr.length; i++) {
            y2e y2eVar = y2eVarArr[i];
            if ((y2eVar instanceof js4) || (y2eVar instanceof hx1.a)) {
                int primaryStreamIndex = getPrimaryStreamIndex(i, iArr);
                if (primaryStreamIndex == -1) {
                    z = y2eVarArr[i] instanceof js4;
                } else {
                    y2e y2eVar2 = y2eVarArr[i];
                    z = (y2eVar2 instanceof hx1.a) && ((hx1.a) y2eVar2).a == y2eVarArr[primaryStreamIndex];
                }
                if (!z) {
                    y2e y2eVar3 = y2eVarArr[i];
                    if (y2eVar3 instanceof hx1.a) {
                        ((hx1.a) y2eVar3).release();
                    }
                    y2eVarArr[i] = null;
                }
            }
        }
    }

    private void selectNewStreams(l45[] l45VarArr, y2e[] y2eVarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < l45VarArr.length; i++) {
            l45 l45Var = l45VarArr[i];
            if (l45Var != null) {
                y2e y2eVar = y2eVarArr[i];
                if (y2eVar == null) {
                    zArr[i] = true;
                    a aVar = this.M[iArr[i]];
                    int i2 = aVar.c;
                    if (i2 == 0) {
                        y2eVarArr[i] = buildSampleStream(aVar, l45Var, j);
                    } else if (i2 == 2) {
                        y2eVarArr[i] = new iy4(this.n1.get(aVar.d), l45Var.getTrackGroup().getFormat(0), this.l1.d);
                    }
                } else if (y2eVar instanceof hx1) {
                    ((androidx.media3.exoplayer.dash.a) ((hx1) y2eVar).getChunkSource()).updateTrackSelection(l45Var);
                }
            }
        }
        for (int i3 = 0; i3 < l45VarArr.length; i3++) {
            if (y2eVarArr[i3] == null && l45VarArr[i3] != null) {
                a aVar2 = this.M[iArr[i3]];
                if (aVar2.c == 1) {
                    int primaryStreamIndex = getPrimaryStreamIndex(i3, iArr);
                    if (primaryStreamIndex == -1) {
                        y2eVarArr[i3] = new js4();
                    } else {
                        y2eVarArr[i3] = ((hx1) y2eVarArr[primaryStreamIndex]).selectEmbeddedTrack(j, aVar2.b);
                    }
                }
            }
        }
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        return this.k1.continueLoading(kVar);
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            hx1Var.discardBuffer(j, z);
        }
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            if (hx1Var.a == 2) {
                return hx1Var.getAdjustedSeekPositionUs(j, mbeVar);
            }
        }
        return j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return this.k1.getBufferedPositionUs();
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return this.k1.getNextLoadPositionUs();
    }

    @Override // defpackage.o4a
    public List<StreamKey> getStreamKeys(List<l45> list) {
        List<hh> list2 = this.l1.getPeriod(this.m1).c;
        ArrayList arrayList = new ArrayList();
        for (l45 l45Var : list) {
            a aVar = this.M[this.L.indexOf(l45Var.getTrackGroup())];
            if (aVar.c == 0) {
                int[] iArr = aVar.a;
                int length = l45Var.length();
                int[] iArr2 = new int[length];
                for (int i = 0; i < l45Var.length(); i++) {
                    iArr2[i] = l45Var.getIndexInTrackGroup(i);
                }
                Arrays.sort(iArr2);
                int size = list2.get(iArr[0]).c.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr2[i4];
                    while (true) {
                        int i6 = i3 + size;
                        if (i5 >= i6) {
                            i2++;
                            size = list2.get(iArr[i2]).c.size();
                            i3 = i6;
                        }
                    }
                    arrayList.add(new StreamKey(this.m1, iArr[i2], i5 - i3));
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.L;
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.k1.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        this.F.maybeThrowError();
    }

    @Override // hx1.b
    public synchronized void onSampleStreamReleased(hx1<androidx.media3.exoplayer.dash.a> hx1Var) {
        d.c cVarRemove = this.X.remove(hx1Var);
        if (cVarRemove != null) {
            cVarRemove.release();
        }
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.h1 = aVar;
        aVar.onPrepared(this);
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            if (hx1Var.consumeInitialDiscontinuity()) {
                return this.p1;
            }
        }
        return ij1.b;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            if (!hx1Var.isLoading()) {
                hx1Var.discardUpstreamSamplesForClippedDuration(this.l1.getPeriodDurationUs(this.m1));
            }
        }
        this.k1.reevaluateBuffer(j);
    }

    public void release() {
        this.Q.release();
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            hx1Var.release(this);
        }
        this.h1 = null;
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : this.i1) {
            hx1Var.seekToUs(j);
        }
        for (iy4 iy4Var : this.j1) {
            iy4Var.seekToUs(j);
        }
        return j;
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        int[] streamIndexToTrackGroupIndex = getStreamIndexToTrackGroupIndex(l45VarArr);
        releaseDisabledStreams(l45VarArr, zArr, y2eVarArr);
        releaseOrphanEmbeddedStreams(l45VarArr, y2eVarArr, streamIndexToTrackGroupIndex);
        selectNewStreams(l45VarArr, y2eVarArr, zArr2, j, streamIndexToTrackGroupIndex);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (y2e y2eVar : y2eVarArr) {
            if (y2eVar instanceof hx1) {
                arrayList.add((hx1) y2eVar);
            } else if (y2eVar instanceof iy4) {
                arrayList2.add((iy4) y2eVar);
            }
        }
        hx1<androidx.media3.exoplayer.dash.a>[] hx1VarArrNewSampleStreamArray = newSampleStreamArray(arrayList.size());
        this.i1 = hx1VarArrNewSampleStreamArray;
        arrayList.toArray(hx1VarArrNewSampleStreamArray);
        iy4[] iy4VarArr = new iy4[arrayList2.size()];
        this.j1 = iy4VarArr;
        arrayList2.toArray(iy4VarArr);
        this.k1 = this.N.create(arrayList, dy8.transform(arrayList, new bn6() { // from class: ne3
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return b.lambda$selectTracks$0((hx1) obj);
            }
        }));
        if (this.o1) {
            this.o1 = false;
            this.p1 = j;
        }
        return j;
    }

    public void updateManifest(ke3 ke3Var, int i) {
        this.l1 = ke3Var;
        this.m1 = i;
        this.Q.updateManifest(ke3Var);
        hx1<androidx.media3.exoplayer.dash.a>[] hx1VarArr = this.i1;
        if (hx1VarArr != null) {
            for (hx1<androidx.media3.exoplayer.dash.a> hx1Var : hx1VarArr) {
                ((androidx.media3.exoplayer.dash.a) hx1Var.getChunkSource()).updateManifest(ke3Var, i);
            }
            this.h1.onContinueLoadingRequested(this);
        }
        this.n1 = ke3Var.getPeriod(i).d;
        for (iy4 iy4Var : this.j1) {
            for (ry4 ry4Var : this.n1) {
                if (ry4Var.id().equals(iy4Var.eventStreamId())) {
                    iy4Var.updateEventStream(ry4Var, ke3Var.d && i == ke3Var.getPeriodCount() - 1);
                    break;
                }
            }
        }
    }

    @Override // bge.a
    public void onContinueLoadingRequested(hx1<androidx.media3.exoplayer.dash.a> hx1Var) {
        this.h1.onContinueLoadingRequested(this);
    }
}
