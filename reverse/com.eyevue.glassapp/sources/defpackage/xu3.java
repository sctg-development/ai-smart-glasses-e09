package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.a;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class xu3 extends kg9 implements s.f {
    public static final String l = "DefaultTrackSelector";
    public static final String m = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.";
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final float q = 0.98f;
    public static final wqb<Integer> r = wqb.from(new Comparator() { // from class: nu3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return xu3.lambda$static$0((Integer) obj, (Integer) obj2);
        }
    });
    public final Object d;

    @l1b
    public final Context e;
    public final l45.b f;

    @k07("lock")
    public e g;

    @k07("lock")
    @l1b
    public Thread h;

    @l1b
    public h i;
    public dc0 j;
    public Boolean k;

    public static final class b extends j<b> implements Comparable<b> {
        public final e C;
        public final boolean F;
        public final int H;
        public final int L;
        public final int M;
        public final boolean N;
        public final boolean Q;
        public final int X;
        public final int Y;
        public final boolean Z;
        public final int e;
        public final boolean f;
        public final int g1;
        public final int h1;
        public final int i1;
        public final int j1;
        public final boolean k1;
        public final boolean l1;

        @l1b
        public final String m;
        public final boolean m1;

        public b(int i, lgg lggVar, int i2, e eVar, int i3, boolean z, rqc<androidx.media3.common.a> rqcVar, int i4) {
            int i5;
            int iR;
            int iR2;
            super(i, lggVar, i2);
            this.C = eVar;
            int i6 = eVar.z0 ? 24 : 16;
            this.N = eVar.v0 && (i4 & i6) != 0;
            this.m = xu3.t(this.d.d);
            this.F = s.isFormatSupported(i3, false);
            int i7 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i7 >= eVar.p.size()) {
                    iR = 0;
                    i7 = Integer.MAX_VALUE;
                    break;
                } else {
                    iR = xu3.r(this.d, eVar.p.get(i7), false);
                    if (iR > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.L = i7;
            this.H = iR;
            this.M = xu3.getRoleFlagMatchScore(this.d.f, eVar.q);
            androidx.media3.common.a aVar = this.d;
            int i8 = aVar.f;
            this.Q = i8 == 0 || (i8 & 1) != 0;
            this.Z = (aVar.e & 1) != 0;
            this.m1 = xu3.isObjectBasedAudio(aVar);
            androidx.media3.common.a aVar2 = this.d;
            int i9 = aVar2.G;
            this.g1 = i9;
            this.h1 = aVar2.H;
            int i10 = aVar2.j;
            this.i1 = i10;
            this.f = (i10 == -1 || i10 <= eVar.s) && (i9 == -1 || i9 <= eVar.r) && rqcVar.apply(aVar2);
            String[] systemLanguageCodes = x8h.getSystemLanguageCodes();
            int i11 = 0;
            while (true) {
                if (i11 >= systemLanguageCodes.length) {
                    iR2 = 0;
                    i11 = Integer.MAX_VALUE;
                    break;
                } else {
                    iR2 = xu3.r(this.d, systemLanguageCodes[i11], false);
                    if (iR2 > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.X = i11;
            this.Y = iR2;
            for (int i12 = 0; i12 < eVar.t.size(); i12++) {
                String str = this.d.o;
                if (str != null && str.equals(eVar.t.get(i12))) {
                    i5 = i12;
                    break;
                }
            }
            this.j1 = i5;
            this.k1 = s.getDecoderSupport(i3) == 128;
            this.l1 = s.getHardwareAccelerationSupport(i3) == 64;
            this.e = evaluateSelectionEligibility(i3, z, i6);
        }

        public static int compareSelections(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static qk7<b> createForTrackGroup(int i, lgg lggVar, e eVar, int[] iArr, boolean z, rqc<androidx.media3.common.a> rqcVar, int i2) {
            qk7.a aVarBuilder = qk7.builder();
            for (int i3 = 0; i3 < lggVar.a; i3++) {
                aVarBuilder.add(new b(i, lggVar, i3, eVar, iArr[i3], z, rqcVar, i2));
            }
            return aVarBuilder.build();
        }

        private int evaluateSelectionEligibility(int i, boolean z, int i2) {
            if (!s.isFormatSupported(i, this.C.B0)) {
                return 0;
            }
            if (!this.f && !this.C.u0) {
                return 0;
            }
            e eVar = this.C;
            if (eVar.u.a == 2 && !xu3.rendererSupportsOffload(eVar, i, this.d)) {
                return 0;
            }
            if (s.isFormatSupported(i, false) && this.f && this.d.j != -1) {
                e eVar2 = this.C;
                if (!eVar2.C && !eVar2.B && ((eVar2.D0 || !z) && eVar2.u.a != 2 && (i & i2) != 0)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // xu3.j
        public int getSelectionEligibility() {
            return this.e;
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            wqb wqbVarReverse = (this.f && this.F) ? xu3.r : xu3.r.reverse();
            ld2 ld2VarCompare = ld2.start().compareFalseFirst(this.F, bVar.F).compare(Integer.valueOf(this.L), Integer.valueOf(bVar.L), wqb.natural().reverse()).compare(this.H, bVar.H).compare(this.M, bVar.M).compareFalseFirst(this.Z, bVar.Z).compareFalseFirst(this.Q, bVar.Q).compare(Integer.valueOf(this.X), Integer.valueOf(bVar.X), wqb.natural().reverse()).compare(this.Y, bVar.Y).compareFalseFirst(this.f, bVar.f).compare(Integer.valueOf(this.j1), Integer.valueOf(bVar.j1), wqb.natural().reverse());
            if (this.C.B) {
                ld2VarCompare = ld2VarCompare.compare(Integer.valueOf(this.i1), Integer.valueOf(bVar.i1), xu3.r.reverse());
            }
            ld2 ld2VarCompare2 = ld2VarCompare.compareFalseFirst(this.k1, bVar.k1).compareFalseFirst(this.l1, bVar.l1).compareFalseFirst(this.m1, bVar.m1).compare(Integer.valueOf(this.g1), Integer.valueOf(bVar.g1), wqbVarReverse).compare(Integer.valueOf(this.h1), Integer.valueOf(bVar.h1), wqbVarReverse);
            if (Objects.equals(this.m, bVar.m)) {
                ld2VarCompare2 = ld2VarCompare2.compare(Integer.valueOf(this.i1), Integer.valueOf(bVar.i1), wqbVarReverse);
            }
            return ld2VarCompare2.result();
        }

        @Override // xu3.j
        public boolean isCompatibleForAdaptationWith(b bVar) {
            int i;
            String str;
            int i2;
            if ((this.C.x0 || ((i2 = this.d.G) != -1 && i2 == bVar.d.G)) && (this.N || ((str = this.d.o) != null && TextUtils.equals(str, bVar.d.o)))) {
                e eVar = this.C;
                if ((eVar.w0 || ((i = this.d.H) != -1 && i == bVar.d.H)) && (eVar.y0 || (this.k1 == bVar.k1 && this.l1 == bVar.l1))) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class c extends j<c> implements Comparable<c> {
        public final int e;
        public final int f;

        public c(int i, lgg lggVar, int i2, e eVar, int i3) {
            super(i, lggVar, i2);
            this.e = s.isFormatSupported(i3, eVar.B0) ? 1 : 0;
            this.f = this.d.getPixelCount();
        }

        public static int compareSelections(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static qk7<c> createForTrackGroup(int i, lgg lggVar, e eVar, int[] iArr) {
            qk7.a aVarBuilder = qk7.builder();
            for (int i2 = 0; i2 < lggVar.a; i2++) {
                aVarBuilder.add(new c(i, lggVar, i2, eVar, iArr[i2]));
            }
            return aVarBuilder.build();
        }

        @Override // xu3.j
        public int getSelectionEligibility() {
            return this.e;
        }

        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            return Integer.compare(this.f, cVar.f);
        }

        @Override // xu3.j
        public boolean isCompatibleForAdaptationWith(c cVar) {
            return false;
        }
    }

    public static final class d implements Comparable<d> {
        public final boolean a;
        public final boolean b;

        public d(androidx.media3.common.a aVar, int i) {
            this.a = (aVar.e & 1) != 0;
            this.b = s.isFormatSupported(i, false);
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            return ld2.start().compareFalseFirst(this.b, dVar.b).compareFalseFirst(this.a, dVar.a).result();
        }
    }

    public static final class e extends zgg {
        public static final e H0;

        @Deprecated
        public static final e I0;
        public static final String J0;
        public static final String K0;
        public static final String L0;
        public static final String M0;
        public static final String N0;
        public static final String O0;
        public static final String P0;
        public static final String Q0;
        public static final String R0;
        public static final String S0;
        public static final String T0;
        public static final String U0;
        public static final String V0;
        public static final String W0;
        public static final String X0;
        public static final String Y0;
        public static final String Z0;
        public static final String a1;
        public static final String b1;
        public final boolean A0;
        public final boolean B0;
        public final boolean C0;
        public final boolean D0;
        public final boolean E0;
        public final SparseArray<Map<pgg, g>> F0;
        public final SparseBooleanArray G0;
        public final boolean q0;
        public final boolean r0;
        public final boolean s0;
        public final boolean t0;
        public final boolean u0;
        public final boolean v0;
        public final boolean w0;
        public final boolean x0;
        public final boolean y0;
        public final boolean z0;

        public static final class a extends zgg.c {
            public boolean F;
            public boolean G;
            public boolean H;
            public boolean I;
            public boolean J;
            public boolean K;
            public boolean L;
            public boolean M;
            public boolean N;
            public boolean O;
            public boolean P;
            public boolean Q;
            public boolean R;
            public boolean S;
            public boolean T;
            public final SparseArray<Map<pgg, g>> U;
            public final SparseBooleanArray V;

            private static SparseArray<Map<pgg, g>> cloneSelectionOverrides(SparseArray<Map<pgg, g>> sparseArray) {
                SparseArray<Map<pgg, g>> sparseArray2 = new SparseArray<>();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
                }
                return sparseArray2;
            }

            private void init() {
                this.F = true;
                this.G = false;
                this.H = true;
                this.I = false;
                this.J = true;
                this.K = false;
                this.L = false;
                this.M = false;
                this.N = false;
                this.O = true;
                this.P = true;
                this.Q = true;
                this.R = false;
                this.S = true;
                this.T = false;
            }

            private SparseBooleanArray makeSparseBooleanArrayFromTrueKeys(@l1b int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i : iArr) {
                    sparseBooleanArray.append(i, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void setSelectionOverridesFromBundle(Bundle bundle) {
                int[] intArray = bundle.getIntArray(e.T0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(e.U0);
                qk7 qk7VarOf = parcelableArrayList == null ? qk7.of() : xf1.fromBundleList(new bn6() { // from class: av3
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return pgg.fromBundle((Bundle) obj);
                    }
                }, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(e.V0);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : xf1.fromBundleSparseArray(new bn6() { // from class: bv3
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return xu3.g.fromBundle((Bundle) obj);
                    }
                }, sparseParcelableArray);
                if (intArray == null || intArray.length != qk7VarOf.size()) {
                    return;
                }
                for (int i = 0; i < intArray.length; i++) {
                    setSelectionOverride(intArray[i], (pgg) qk7VarOf.get(i), (g) sparseArray.get(i));
                }
            }

            @Override // zgg.c
            @vn1
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public a F(zgg zggVar) {
                super.F(zggVar);
                return this;
            }

            @vn1
            @Deprecated
            public a clearSelectionOverride(int i, pgg pggVar) {
                Map<pgg, g> map = this.U.get(i);
                if (map != null && map.containsKey(pggVar)) {
                    map.remove(pggVar);
                    if (map.isEmpty()) {
                        this.U.remove(i);
                    }
                }
                return this;
            }

            @vn1
            @Deprecated
            public a clearSelectionOverrides(int i) {
                Map<pgg, g> map = this.U.get(i);
                if (map != null && !map.isEmpty()) {
                    this.U.remove(i);
                }
                return this;
            }

            @vn1
            public a setAllowAudioMixedChannelCountAdaptiveness(boolean z) {
                this.M = z;
                return this;
            }

            @vn1
            public a setAllowAudioMixedDecoderSupportAdaptiveness(boolean z) {
                this.N = z;
                return this;
            }

            @vn1
            public a setAllowAudioMixedMimeTypeAdaptiveness(boolean z) {
                this.K = z;
                return this;
            }

            @vn1
            public a setAllowAudioMixedSampleRateAdaptiveness(boolean z) {
                this.L = z;
                return this;
            }

            @vn1
            public a setAllowAudioNonSeamlessAdaptiveness(boolean z) {
                this.O = z;
                return this;
            }

            @vn1
            public a setAllowInvalidateSelectionsOnRendererCapabilitiesChange(boolean z) {
                this.T = z;
                return this;
            }

            @vn1
            public a setAllowMultipleAdaptiveSelections(boolean z) {
                this.S = z;
                return this;
            }

            @vn1
            public a setAllowVideoMixedDecoderSupportAdaptiveness(boolean z) {
                this.I = z;
                return this;
            }

            @vn1
            public a setAllowVideoMixedMimeTypeAdaptiveness(boolean z) {
                this.G = z;
                return this;
            }

            @vn1
            public a setAllowVideoNonSeamlessAdaptiveness(boolean z) {
                this.H = z;
                return this;
            }

            @vn1
            public a setConstrainAudioChannelCountToDeviceCapabilities(boolean z) {
                this.P = z;
                return this;
            }

            @vn1
            @Deprecated
            public a setDisabledTextTrackSelectionFlags(int i) {
                return setIgnoredTextSelectionFlags(i);
            }

            @Override // zgg.c
            @vn1
            public /* bridge */ /* synthetic */ zgg.c setDisabledTrackTypes(Set set) {
                return setDisabledTrackTypes((Set<Integer>) set);
            }

            @vn1
            public a setExceedAudioConstraintsIfNecessary(boolean z) {
                this.J = z;
                return this;
            }

            @vn1
            public a setExceedRendererCapabilitiesIfNecessary(boolean z) {
                this.Q = z;
                return this;
            }

            @vn1
            public a setExceedVideoConstraintsIfNecessary(boolean z) {
                this.F = z;
                return this;
            }

            @vn1
            public a setRendererDisabled(int i, boolean z) {
                if (this.V.get(i) == z) {
                    return this;
                }
                if (z) {
                    this.V.put(i, true);
                } else {
                    this.V.delete(i);
                }
                return this;
            }

            @vn1
            @Deprecated
            public a setSelectionOverride(int i, pgg pggVar, @l1b g gVar) {
                Map<pgg, g> map = this.U.get(i);
                if (map == null) {
                    map = new HashMap<>();
                    this.U.put(i, map);
                }
                if (map.containsKey(pggVar) && Objects.equals(map.get(pggVar), gVar)) {
                    return this;
                }
                map.put(pggVar, gVar);
                return this;
            }

            @vn1
            public a setTunnelingEnabled(boolean z) {
                this.R = z;
                return this;
            }

            @Override // zgg.c
            @vn1
            public a addOverride(xgg xggVar) {
                super.addOverride(xggVar);
                return this;
            }

            @Override // zgg.c
            public e build() {
                return new e(this);
            }

            @Override // zgg.c
            @vn1
            public a clearOverride(lgg lggVar) {
                super.clearOverride(lggVar);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a clearOverrides() {
                super.clearOverrides();
                return this;
            }

            @Override // zgg.c
            @vn1
            public a clearOverridesOfType(int i) {
                super.clearOverridesOfType(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a clearVideoSizeConstraints() {
                super.clearVideoSizeConstraints();
                return this;
            }

            @Override // zgg.c
            @vn1
            public a clearViewportSizeConstraints() {
                super.clearViewportSizeConstraints();
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setAudioOffloadPreferences(zgg.b bVar) {
                super.setAudioOffloadPreferences(bVar);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setDisabledTrackTypes(Set<Integer> set) {
                super.setDisabledTrackTypes(set);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setForceHighestSupportedBitrate(boolean z) {
                super.setForceHighestSupportedBitrate(z);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setForceLowestBitrate(boolean z) {
                super.setForceLowestBitrate(z);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setIgnoredTextSelectionFlags(int i) {
                super.setIgnoredTextSelectionFlags(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxAudioBitrate(int i) {
                super.setMaxAudioBitrate(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxAudioChannelCount(int i) {
                super.setMaxAudioChannelCount(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxVideoBitrate(int i) {
                super.setMaxVideoBitrate(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxVideoFrameRate(int i) {
                super.setMaxVideoFrameRate(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxVideoSize(int i, int i2) {
                super.setMaxVideoSize(i, i2);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMaxVideoSizeSd() {
                super.setMaxVideoSizeSd();
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMinVideoBitrate(int i) {
                super.setMinVideoBitrate(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMinVideoFrameRate(int i) {
                super.setMinVideoFrameRate(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setMinVideoSize(int i, int i2) {
                super.setMinVideoSize(i, i2);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setOverrideForType(xgg xggVar) {
                super.setOverrideForType(xggVar);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredAudioLanguage(@l1b String str) {
                super.setPreferredAudioLanguage(str);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredAudioLanguages(String... strArr) {
                super.setPreferredAudioLanguages(strArr);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredAudioMimeType(@l1b String str) {
                super.setPreferredAudioMimeType(str);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredAudioMimeTypes(String... strArr) {
                super.setPreferredAudioMimeTypes(strArr);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredAudioRoleFlags(int i) {
                super.setPreferredAudioRoleFlags(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredTextLanguage(@l1b String str) {
                super.setPreferredTextLanguage(str);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredTextLanguages(String... strArr) {
                super.setPreferredTextLanguages(strArr);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredTextRoleFlags(int i) {
                super.setPreferredTextRoleFlags(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredVideoLanguage(@l1b String str) {
                super.setPreferredVideoLanguage(str);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredVideoLanguages(String... strArr) {
                super.setPreferredVideoLanguages(strArr);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredVideoMimeType(@l1b String str) {
                super.setPreferredVideoMimeType(str);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredVideoMimeTypes(String... strArr) {
                super.setPreferredVideoMimeTypes(strArr);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPreferredVideoRoleFlags(int i) {
                super.setPreferredVideoRoleFlags(i);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setPrioritizeImageOverVideoEnabled(boolean z) {
                super.setPrioritizeImageOverVideoEnabled(z);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setSelectUndeterminedTextLanguage(boolean z) {
                super.setSelectUndeterminedTextLanguage(z);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setTrackTypeDisabled(int i, boolean z) {
                super.setTrackTypeDisabled(i, z);
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setViewportSize(int i, int i2, boolean z) {
                super.setViewportSize(i, i2, z);
                return this;
            }

            public a() {
                this.U = new SparseArray<>();
                this.V = new SparseBooleanArray();
                init();
            }

            @Override // zgg.c
            @vn1
            public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
                return this;
            }

            @Override // zgg.c
            @vn1
            public a setViewportSizeToPhysicalDisplaySize(boolean z) {
                super.setViewportSizeToPhysicalDisplaySize(z);
                return this;
            }

            @Override // zgg.c
            @vn1
            @Deprecated
            public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
                return this;
            }

            @Override // zgg.c
            @vn1
            @Deprecated
            public a setViewportSizeToPhysicalDisplaySize(Context context, boolean z) {
                super.setViewportSizeToPhysicalDisplaySize(context, z);
                return this;
            }

            @vn1
            @Deprecated
            public a clearSelectionOverrides() {
                if (this.U.size() == 0) {
                    return this;
                }
                this.U.clear();
                return this;
            }

            @Deprecated
            @xp7(replacement = "this()")
            public a(Context context) {
                this();
            }

            private a(e eVar) {
                super(eVar);
                this.F = eVar.q0;
                this.G = eVar.r0;
                this.H = eVar.s0;
                this.I = eVar.t0;
                this.J = eVar.u0;
                this.K = eVar.v0;
                this.L = eVar.w0;
                this.M = eVar.x0;
                this.N = eVar.y0;
                this.O = eVar.z0;
                this.P = eVar.A0;
                this.Q = eVar.B0;
                this.R = eVar.C0;
                this.S = eVar.D0;
                this.T = eVar.E0;
                this.U = cloneSelectionOverrides(eVar.F0);
                this.V = eVar.G0.clone();
            }

            private a(Bundle bundle) {
                super(bundle);
                init();
                e eVar = e.H0;
                setExceedVideoConstraintsIfNecessary(bundle.getBoolean(e.J0, eVar.q0));
                setAllowVideoMixedMimeTypeAdaptiveness(bundle.getBoolean(e.K0, eVar.r0));
                setAllowVideoNonSeamlessAdaptiveness(bundle.getBoolean(e.L0, eVar.s0));
                setAllowVideoMixedDecoderSupportAdaptiveness(bundle.getBoolean(e.X0, eVar.t0));
                setExceedAudioConstraintsIfNecessary(bundle.getBoolean(e.M0, eVar.u0));
                setAllowAudioMixedMimeTypeAdaptiveness(bundle.getBoolean(e.N0, eVar.v0));
                setAllowAudioMixedSampleRateAdaptiveness(bundle.getBoolean(e.O0, eVar.w0));
                setAllowAudioMixedChannelCountAdaptiveness(bundle.getBoolean(e.P0, eVar.x0));
                setAllowAudioMixedDecoderSupportAdaptiveness(bundle.getBoolean(e.Y0, eVar.y0));
                setAllowAudioNonSeamlessAdaptiveness(bundle.getBoolean(e.b1, eVar.z0));
                setConstrainAudioChannelCountToDeviceCapabilities(bundle.getBoolean(e.Z0, eVar.A0));
                setExceedRendererCapabilitiesIfNecessary(bundle.getBoolean(e.Q0, eVar.B0));
                setTunnelingEnabled(bundle.getBoolean(e.R0, eVar.C0));
                setAllowMultipleAdaptiveSelections(bundle.getBoolean(e.S0, eVar.D0));
                setAllowInvalidateSelectionsOnRendererCapabilitiesChange(bundle.getBoolean(e.a1, eVar.E0));
                this.U = new SparseArray<>();
                setSelectionOverridesFromBundle(bundle);
                this.V = makeSparseBooleanArrayFromTrueKeys(bundle.getIntArray(e.W0));
            }
        }

        static {
            e eVarBuild = new a().build();
            H0 = eVarBuild;
            I0 = eVarBuild;
            J0 = x8h.intToStringMaxRadix(1000);
            K0 = x8h.intToStringMaxRadix(1001);
            L0 = x8h.intToStringMaxRadix(1002);
            M0 = x8h.intToStringMaxRadix(1003);
            N0 = x8h.intToStringMaxRadix(1004);
            O0 = x8h.intToStringMaxRadix(1005);
            P0 = x8h.intToStringMaxRadix(1006);
            Q0 = x8h.intToStringMaxRadix(1007);
            R0 = x8h.intToStringMaxRadix(1008);
            S0 = x8h.intToStringMaxRadix(1009);
            T0 = x8h.intToStringMaxRadix(1010);
            U0 = x8h.intToStringMaxRadix(1011);
            V0 = x8h.intToStringMaxRadix(1012);
            W0 = x8h.intToStringMaxRadix(1013);
            X0 = x8h.intToStringMaxRadix(1014);
            Y0 = x8h.intToStringMaxRadix(1015);
            Z0 = x8h.intToStringMaxRadix(1016);
            a1 = x8h.intToStringMaxRadix(1017);
            b1 = x8h.intToStringMaxRadix(1018);
        }

        private static boolean areRendererDisabledFlagsEqual(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean areSelectionOverridesEqual(SparseArray<Map<pgg, g>> sparseArray, SparseArray<Map<pgg, g>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !areSelectionOverridesEqual(sparseArray.valueAt(i), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        public static e fromBundle(Bundle bundle) {
            return new a(bundle).build();
        }

        @Deprecated
        public static e getDefaults(Context context) {
            return H0;
        }

        private static int[] getKeysFromSparseBooleanArray(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i = 0; i < sparseBooleanArray.size(); i++) {
                iArr[i] = sparseBooleanArray.keyAt(i);
            }
            return iArr;
        }

        private static void putSelectionOverridesToBundle(Bundle bundle, SparseArray<Map<pgg, g>> sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i = 0; i < sparseArray.size(); i++) {
                int iKeyAt = sparseArray.keyAt(i);
                for (Map.Entry<pgg, g> entry : sparseArray.valueAt(i).entrySet()) {
                    g value = entry.getValue();
                    if (value != null) {
                        sparseArray2.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(T0, y08.toArray(arrayList));
                bundle.putParcelableArrayList(U0, xf1.toBundleArrayList(arrayList2, new bn6() { // from class: yu3
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return ((pgg) obj).toBundle();
                    }
                }));
                bundle.putSparseParcelableArray(V0, xf1.toBundleSparseArray(sparseArray2, new bn6() { // from class: zu3
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return ((xu3.g) obj).toBundle();
                    }
                }));
            }
        }

        @Override // defpackage.zgg
        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return super.equals(eVar) && this.q0 == eVar.q0 && this.r0 == eVar.r0 && this.s0 == eVar.s0 && this.t0 == eVar.t0 && this.u0 == eVar.u0 && this.v0 == eVar.v0 && this.w0 == eVar.w0 && this.x0 == eVar.x0 && this.y0 == eVar.y0 && this.z0 == eVar.z0 && this.A0 == eVar.A0 && this.B0 == eVar.B0 && this.C0 == eVar.C0 && this.D0 == eVar.D0 && this.E0 == eVar.E0 && areRendererDisabledFlagsEqual(this.G0, eVar.G0) && areSelectionOverridesEqual(this.F0, eVar.F0);
        }

        public boolean getRendererDisabled(int i) {
            return this.G0.get(i);
        }

        @l1b
        @Deprecated
        public g getSelectionOverride(int i, pgg pggVar) {
            Map<pgg, g> map = this.F0.get(i);
            if (map != null) {
                return map.get(pggVar);
            }
            return null;
        }

        @Deprecated
        public boolean hasSelectionOverride(int i, pgg pggVar) {
            Map<pgg, g> map = this.F0.get(i);
            return map != null && map.containsKey(pggVar);
        }

        @Override // defpackage.zgg
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.q0 ? 1 : 0)) * 31) + (this.r0 ? 1 : 0)) * 31) + (this.s0 ? 1 : 0)) * 31) + (this.t0 ? 1 : 0)) * 31) + (this.u0 ? 1 : 0)) * 31) + (this.v0 ? 1 : 0)) * 31) + (this.w0 ? 1 : 0)) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.y0 ? 1 : 0)) * 31) + (this.z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0)) * 31) + (this.E0 ? 1 : 0);
        }

        @Override // defpackage.zgg
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(J0, this.q0);
            bundle.putBoolean(K0, this.r0);
            bundle.putBoolean(L0, this.s0);
            bundle.putBoolean(X0, this.t0);
            bundle.putBoolean(M0, this.u0);
            bundle.putBoolean(N0, this.v0);
            bundle.putBoolean(O0, this.w0);
            bundle.putBoolean(P0, this.x0);
            bundle.putBoolean(Y0, this.y0);
            bundle.putBoolean(b1, this.z0);
            bundle.putBoolean(Z0, this.A0);
            bundle.putBoolean(Q0, this.B0);
            bundle.putBoolean(R0, this.C0);
            bundle.putBoolean(S0, this.D0);
            bundle.putBoolean(a1, this.E0);
            putSelectionOverridesToBundle(bundle, this.F0);
            bundle.putIntArray(W0, getKeysFromSparseBooleanArray(this.G0));
            return bundle;
        }

        private e(a aVar) {
            super(aVar);
            this.q0 = aVar.F;
            this.r0 = aVar.G;
            this.s0 = aVar.H;
            this.t0 = aVar.I;
            this.u0 = aVar.J;
            this.v0 = aVar.K;
            this.w0 = aVar.L;
            this.x0 = aVar.M;
            this.y0 = aVar.N;
            this.z0 = aVar.O;
            this.A0 = aVar.P;
            this.B0 = aVar.Q;
            this.C0 = aVar.R;
            this.D0 = aVar.S;
            this.E0 = aVar.T;
            this.F0 = aVar.U;
            this.G0 = aVar.V;
        }

        @Override // defpackage.zgg
        public a buildUpon() {
            return new a();
        }

        private static boolean areSelectionOverridesEqual(Map<pgg, g> map, Map<pgg, g> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<pgg, g> entry : map.entrySet()) {
                pgg key = entry.getKey();
                if (!map2.containsKey(key) || !Objects.equals(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Deprecated
    public static final class f extends zgg.c {
        public final e.a F;

        public f() {
            this.F = new e.a();
        }

        @Override // zgg.c
        @vn1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public f F(zgg zggVar) {
            this.F.F(zggVar);
            return this;
        }

        @vn1
        @Deprecated
        public f clearSelectionOverride(int i, pgg pggVar) {
            this.F.clearSelectionOverride(i, pggVar);
            return this;
        }

        @vn1
        @Deprecated
        public f clearSelectionOverrides(int i) {
            this.F.clearSelectionOverrides(i);
            return this;
        }

        @vn1
        public f setAllowAudioMixedChannelCountAdaptiveness(boolean z) {
            this.F.setAllowAudioMixedChannelCountAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowAudioMixedDecoderSupportAdaptiveness(boolean z) {
            this.F.setAllowAudioMixedDecoderSupportAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowAudioMixedMimeTypeAdaptiveness(boolean z) {
            this.F.setAllowAudioMixedMimeTypeAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowAudioMixedSampleRateAdaptiveness(boolean z) {
            this.F.setAllowAudioMixedSampleRateAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowMultipleAdaptiveSelections(boolean z) {
            this.F.setAllowMultipleAdaptiveSelections(z);
            return this;
        }

        @vn1
        public f setAllowVideoMixedDecoderSupportAdaptiveness(boolean z) {
            this.F.setAllowVideoMixedDecoderSupportAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowVideoMixedMimeTypeAdaptiveness(boolean z) {
            this.F.setAllowVideoMixedMimeTypeAdaptiveness(z);
            return this;
        }

        @vn1
        public f setAllowVideoNonSeamlessAdaptiveness(boolean z) {
            this.F.setAllowVideoNonSeamlessAdaptiveness(z);
            return this;
        }

        @vn1
        @Deprecated
        public f setDisabledTextTrackSelectionFlags(int i) {
            this.F.setDisabledTextTrackSelectionFlags(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public /* bridge */ /* synthetic */ zgg.c setDisabledTrackTypes(Set set) {
            return setDisabledTrackTypes((Set<Integer>) set);
        }

        @vn1
        public f setExceedAudioConstraintsIfNecessary(boolean z) {
            this.F.setExceedAudioConstraintsIfNecessary(z);
            return this;
        }

        @vn1
        public f setExceedRendererCapabilitiesIfNecessary(boolean z) {
            this.F.setExceedRendererCapabilitiesIfNecessary(z);
            return this;
        }

        @vn1
        public f setExceedVideoConstraintsIfNecessary(boolean z) {
            this.F.setExceedVideoConstraintsIfNecessary(z);
            return this;
        }

        @vn1
        public f setRendererDisabled(int i, boolean z) {
            this.F.setRendererDisabled(i, z);
            return this;
        }

        @vn1
        @Deprecated
        public f setSelectionOverride(int i, pgg pggVar, @l1b g gVar) {
            this.F.setSelectionOverride(i, pggVar, gVar);
            return this;
        }

        @vn1
        public f setTunnelingEnabled(boolean z) {
            this.F.setTunnelingEnabled(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f addOverride(xgg xggVar) {
            this.F.addOverride(xggVar);
            return this;
        }

        @Override // zgg.c
        public e build() {
            return this.F.build();
        }

        @Override // zgg.c
        @vn1
        public f clearOverride(lgg lggVar) {
            this.F.clearOverride(lggVar);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f clearOverrides() {
            this.F.clearOverrides();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f clearOverridesOfType(int i) {
            this.F.clearOverridesOfType(i);
            return this;
        }

        @vn1
        @Deprecated
        public f clearSelectionOverrides() {
            this.F.clearSelectionOverrides();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f clearVideoSizeConstraints() {
            this.F.clearVideoSizeConstraints();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f clearViewportSizeConstraints() {
            this.F.clearViewportSizeConstraints();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setAudioOffloadPreferences(zgg.b bVar) {
            this.F.setAudioOffloadPreferences(bVar);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setDisabledTrackTypes(Set<Integer> set) {
            this.F.setDisabledTrackTypes(set);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setForceHighestSupportedBitrate(boolean z) {
            this.F.setForceHighestSupportedBitrate(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setForceLowestBitrate(boolean z) {
            this.F.setForceLowestBitrate(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setIgnoredTextSelectionFlags(int i) {
            this.F.setIgnoredTextSelectionFlags(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxAudioBitrate(int i) {
            this.F.setMaxAudioBitrate(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxAudioChannelCount(int i) {
            this.F.setMaxAudioChannelCount(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxVideoBitrate(int i) {
            this.F.setMaxVideoBitrate(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxVideoFrameRate(int i) {
            this.F.setMaxVideoFrameRate(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxVideoSize(int i, int i2) {
            this.F.setMaxVideoSize(i, i2);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMaxVideoSizeSd() {
            this.F.setMaxVideoSizeSd();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMinVideoBitrate(int i) {
            this.F.setMinVideoBitrate(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMinVideoFrameRate(int i) {
            this.F.setMinVideoFrameRate(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setMinVideoSize(int i, int i2) {
            this.F.setMinVideoSize(i, i2);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setOverrideForType(xgg xggVar) {
            this.F.setOverrideForType(xggVar);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredAudioLanguage(@l1b String str) {
            this.F.setPreferredAudioLanguage(str);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredAudioLanguages(String... strArr) {
            this.F.setPreferredAudioLanguages(strArr);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredAudioMimeType(@l1b String str) {
            this.F.setPreferredAudioMimeType(str);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredAudioMimeTypes(String... strArr) {
            this.F.setPreferredAudioMimeTypes(strArr);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredAudioRoleFlags(int i) {
            this.F.setPreferredAudioRoleFlags(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredTextLanguage(@l1b String str) {
            this.F.setPreferredTextLanguage(str);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredTextLanguages(String... strArr) {
            this.F.setPreferredTextLanguages(strArr);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredTextRoleFlags(int i) {
            this.F.setPreferredTextRoleFlags(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredVideoLanguage(@l1b String str) {
            super.setPreferredVideoLanguage(str);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredVideoLanguages(String... strArr) {
            super.setPreferredVideoLanguages(strArr);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredVideoMimeType(@l1b String str) {
            this.F.setPreferredVideoMimeType(str);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredVideoMimeTypes(String... strArr) {
            this.F.setPreferredVideoMimeTypes(strArr);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredVideoRoleFlags(int i) {
            this.F.setPreferredVideoRoleFlags(i);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPrioritizeImageOverVideoEnabled(boolean z) {
            this.F.setPrioritizeImageOverVideoEnabled(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setSelectUndeterminedTextLanguage(boolean z) {
            this.F.setSelectUndeterminedTextLanguage(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setTrackTypeDisabled(int i, boolean z) {
            this.F.setTrackTypeDisabled(i, z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setViewportSize(int i, int i2, boolean z) {
            this.F.setViewportSize(i, i2, z);
            return this;
        }

        public f(Context context) {
            this.F = new e.a(context);
        }

        @Override // zgg.c
        @vn1
        public f setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
            this.F.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setViewportSizeToPhysicalDisplaySize(boolean z) {
            this.F.setViewportSizeToPhysicalDisplaySize(z);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            this.F.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            return this;
        }

        @Override // zgg.c
        @vn1
        public f setViewportSizeToPhysicalDisplaySize(Context context, boolean z) {
            this.F.setViewportSizeToPhysicalDisplaySize(context, z);
            return this;
        }
    }

    public static final class g {
        public static final String e = x8h.intToStringMaxRadix(0);
        public static final String f = x8h.intToStringMaxRadix(1);
        public static final String g = x8h.intToStringMaxRadix(2);
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;

        public g(int i, int... iArr) {
            this(i, iArr, 0);
        }

        @f4h
        public static g fromBundle(Bundle bundle) {
            int i = bundle.getInt(e, -1);
            int[] intArray = bundle.getIntArray(f);
            int i2 = bundle.getInt(g, -1);
            r80.checkArgument(i >= 0 && i2 >= 0);
            r80.checkNotNull(intArray);
            return new g(i, intArray, i2);
        }

        public boolean containsTrack(int i) {
            for (int i2 : this.b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || g.class != obj.getClass()) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && Arrays.equals(this.b, gVar.b) && this.d == gVar.d;
        }

        public int hashCode() {
            return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d;
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(e, this.a);
            bundle.putIntArray(f, this.b);
            bundle.putInt(g, this.d);
            return bundle;
        }

        @f4h
        public g(int i, int[] iArr, int i2) {
            this.a = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.b = iArrCopyOf;
            this.c = iArr.length;
            this.d = i2;
            Arrays.sort(iArrCopyOf);
        }
    }

    @smd(32)
    public static class h {

        @l1b
        public final Spatializer a;
        public final boolean b;

        @l1b
        public final Handler c;

        @l1b
        public final Spatializer$OnSpatializerStateChangedListener d;

        public class a implements Spatializer$OnSpatializerStateChangedListener {
            public final /* synthetic */ xu3 a;

            public a(xu3 xu3Var) {
                this.a = xu3Var;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
                this.a.maybeInvalidateForAudioChannelCountConstraints();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
                this.a.maybeInvalidateForAudioChannelCountConstraints();
            }
        }

        public h(@l1b Context context, xu3 xu3Var, @l1b Boolean bool) {
            AudioManager audioManager = context == null ? null : kd0.getAudioManager(context);
            if (audioManager == null || (bool != null && bool.booleanValue())) {
                this.a = null;
                this.b = false;
                this.c = null;
                this.d = null;
                return;
            }
            Spatializer spatializer = audioManager.getSpatializer();
            this.a = spatializer;
            this.b = spatializer.getImmersiveAudioLevel() != 0;
            a aVar = new a(xu3Var);
            this.d = aVar;
            Handler handler = new Handler((Looper) r80.checkStateNotNull(Looper.myLooper()));
            this.c = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new ip2(handler), aVar);
        }

        public boolean canBeSpatialized(dc0 dc0Var, androidx.media3.common.a aVar) {
            int i;
            if (Objects.equals(aVar.o, hfa.U)) {
                i = aVar.G;
                if (i == 16) {
                    i = 12;
                }
            } else if (Objects.equals(aVar.o, hfa.m0)) {
                i = aVar.G;
                if (i == -1) {
                    i = 6;
                }
            } else if (Objects.equals(aVar.o, hfa.V)) {
                i = aVar.G;
                if (i == 18 || i == 21) {
                    i = 24;
                }
            } else {
                i = aVar.G;
            }
            int audioTrackChannelConfig = x8h.getAudioTrackChannelConfig(i);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(audioTrackChannelConfig);
            int i2 = aVar.H;
            if (i2 != -1) {
                channelMask.setSampleRate(i2);
            }
            return cv3.a(r80.checkNotNull(this.a)).canBeSpatialized(dc0Var.getAudioAttributesV21().a, channelMask.build());
        }

        public boolean isAvailable() {
            return cv3.a(r80.checkNotNull(this.a)).isAvailable();
        }

        public boolean isEnabled() {
            return cv3.a(r80.checkNotNull(this.a)).isEnabled();
        }

        public boolean isSpatializationSupported() {
            return this.b;
        }

        public void release() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
            Spatializer spatializer = this.a;
            if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.d) == null || this.c == null) {
                return;
            }
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            this.c.removeCallbacksAndMessages(null);
        }
    }

    public static final class i extends j<i> implements Comparable<i> {
        public final boolean C;
        public final int F;
        public final int H;
        public final int L;
        public final int M;
        public final boolean N;
        public final int e;
        public final boolean f;
        public final boolean m;

        public i(int i, lgg lggVar, int i2, e eVar, int i3, @l1b String str, @l1b String str2) {
            int iR;
            super(i, lggVar, i2);
            int i4 = 0;
            this.f = s.isFormatSupported(i3, false);
            int i5 = this.d.e & (~eVar.y);
            this.m = (i5 & 1) != 0;
            this.C = (i5 & 2) != 0;
            qk7<String> qk7VarOf = str2 != null ? qk7.of(str2) : eVar.v.isEmpty() ? qk7.of("") : eVar.v;
            int i6 = 0;
            while (true) {
                if (i6 >= qk7VarOf.size()) {
                    i6 = Integer.MAX_VALUE;
                    iR = 0;
                    break;
                } else {
                    iR = xu3.r(this.d, qk7VarOf.get(i6), eVar.z);
                    if (iR > 0) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.F = i6;
            this.H = iR;
            int roleFlagMatchScore = xu3.getRoleFlagMatchScore(this.d.f, str2 != null ? 1088 : eVar.w);
            this.L = roleFlagMatchScore;
            this.N = (1088 & this.d.f) != 0;
            int iR2 = xu3.r(this.d, str, xu3.t(str) == null);
            this.M = iR2;
            boolean z = iR > 0 || (eVar.v.isEmpty() && roleFlagMatchScore > 0) || this.m || (this.C && iR2 > 0);
            if (s.isFormatSupported(i3, eVar.B0) && z) {
                i4 = 1;
            }
            this.e = i4;
        }

        public static int compareSelections(List<i> list, List<i> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static qk7<i> createForTrackGroup(int i, lgg lggVar, e eVar, int[] iArr, @l1b String str, @l1b String str2) {
            qk7.a aVarBuilder = qk7.builder();
            for (int i2 = 0; i2 < lggVar.a; i2++) {
                aVarBuilder.add(new i(i, lggVar, i2, eVar, iArr[i2], str, str2));
            }
            return aVarBuilder.build();
        }

        @Override // xu3.j
        public int getSelectionEligibility() {
            return this.e;
        }

        @Override // java.lang.Comparable
        public int compareTo(i iVar) {
            ld2 ld2VarCompare = ld2.start().compareFalseFirst(this.f, iVar.f).compare(Integer.valueOf(this.F), Integer.valueOf(iVar.F), wqb.natural().reverse()).compare(this.H, iVar.H).compare(this.L, iVar.L).compareFalseFirst(this.m, iVar.m).compare(Boolean.valueOf(this.C), Boolean.valueOf(iVar.C), this.H == 0 ? wqb.natural() : wqb.natural().reverse()).compare(this.M, iVar.M);
            if (this.L == 0) {
                ld2VarCompare = ld2VarCompare.compareTrueFirst(this.N, iVar.N);
            }
            return ld2VarCompare.result();
        }

        @Override // xu3.j
        public boolean isCompatibleForAdaptationWith(i iVar) {
            return false;
        }
    }

    public static abstract class j<T extends j<T>> {
        public final int a;
        public final lgg b;
        public final int c;
        public final androidx.media3.common.a d;

        public interface a<T extends j<T>> {
            List<T> create(int i, lgg lggVar, int[] iArr);
        }

        public j(int i, lgg lggVar, int i2) {
            this.a = i;
            this.b = lggVar;
            this.c = i2;
            this.d = lggVar.getFormat(i2);
        }

        public abstract int getSelectionEligibility();

        public abstract boolean isCompatibleForAdaptationWith(T t);
    }

    public static final class k extends j<k> {
        public static final float l1 = 10.0f;
        public final boolean C;
        public final boolean F;
        public final int H;
        public final int L;
        public final int M;
        public final int N;
        public final int Q;
        public final int X;
        public final boolean Y;
        public final int Z;
        public final boolean e;
        public final e f;
        public final boolean g1;
        public final int h1;
        public final boolean i1;
        public final boolean j1;
        public final int k1;
        public final boolean m;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public k(int i, lgg lggVar, int i2, e eVar, int i3, @l1b String str, int i4, boolean z) {
            boolean z2;
            boolean z3;
            int i5;
            int iR;
            androidx.media3.common.a aVar;
            int i6;
            int i7;
            int i8;
            androidx.media3.common.a aVar2;
            int i9;
            int i10;
            int i11;
            super(i, lggVar, i2);
            this.f = eVar;
            int i12 = eVar.s0 ? 24 : 16;
            this.g1 = eVar.r0 && (i4 & i12) != 0;
            if (!z || (((i9 = (aVar2 = this.d).v) != -1 && i9 > eVar.a) || ((i10 = aVar2.w) != -1 && i10 > eVar.b))) {
                z2 = false;
            } else {
                float f = aVar2.z;
                if ((f == -1.0f || f <= eVar.c) && ((i11 = aVar2.j) == -1 || i11 <= eVar.d)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            this.e = z2;
            if (!z || (((i6 = (aVar = this.d).v) != -1 && i6 < eVar.e) || ((i7 = aVar.w) != -1 && i7 < eVar.f))) {
                z3 = false;
            } else {
                float f2 = aVar.z;
                if ((f2 == -1.0f || f2 >= eVar.g) && ((i8 = aVar.j) == -1 || i8 >= eVar.h)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.m = z3;
            this.C = s.isFormatSupported(i3, false);
            androidx.media3.common.a aVar3 = this.d;
            float f3 = aVar3.z;
            this.F = f3 != -1.0f && f3 >= 10.0f;
            this.H = aVar3.j;
            this.L = aVar3.getPixelCount();
            int i13 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i13 >= eVar.n.size()) {
                    i13 = Integer.MAX_VALUE;
                    iR = 0;
                    break;
                } else {
                    iR = xu3.r(this.d, eVar.n.get(i13), false);
                    if (iR > 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.N = i13;
            this.Q = iR;
            this.X = xu3.getRoleFlagMatchScore(this.d.f, eVar.o);
            int i14 = this.d.f;
            this.Y = i14 == 0 || (i14 & 1) != 0;
            this.Z = xu3.r(this.d, str, xu3.t(str) == null);
            for (int i15 = 0; i15 < eVar.m.size(); i15++) {
                String str2 = this.d.o;
                if (str2 != null && str2.equals(eVar.m.get(i15))) {
                    i5 = i15;
                    break;
                }
            }
            this.M = i5;
            this.i1 = s.getDecoderSupport(i3) == 128;
            this.j1 = s.getHardwareAccelerationSupport(i3) == 64;
            this.k1 = xu3.getVideoCodecPreferenceScore(this.d.o);
            this.h1 = evaluateSelectionEligibility(i3, i12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int compareNonQualityPreferences(k kVar, k kVar2) {
            ld2 ld2VarCompareFalseFirst = ld2.start().compareFalseFirst(kVar.C, kVar2.C).compare(Integer.valueOf(kVar.N), Integer.valueOf(kVar2.N), wqb.natural().reverse()).compare(kVar.Q, kVar2.Q).compare(kVar.X, kVar2.X).compareFalseFirst(kVar.Y, kVar2.Y).compare(kVar.Z, kVar2.Z).compareFalseFirst(kVar.F, kVar2.F).compareFalseFirst(kVar.e, kVar2.e).compareFalseFirst(kVar.m, kVar2.m).compare(Integer.valueOf(kVar.M), Integer.valueOf(kVar2.M), wqb.natural().reverse()).compareFalseFirst(kVar.i1, kVar2.i1).compareFalseFirst(kVar.j1, kVar2.j1);
            if (kVar.i1 && kVar.j1) {
                ld2VarCompareFalseFirst = ld2VarCompareFalseFirst.compare(kVar.k1, kVar2.k1);
            }
            return ld2VarCompareFalseFirst.result();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int compareQualityPreferences(k kVar, k kVar2) {
            wqb wqbVarReverse = (kVar.e && kVar.C) ? xu3.r : xu3.r.reverse();
            ld2 ld2VarStart = ld2.start();
            if (kVar.f.B) {
                ld2VarStart = ld2VarStart.compare(Integer.valueOf(kVar.H), Integer.valueOf(kVar2.H), xu3.r.reverse());
            }
            return ld2VarStart.compare(Integer.valueOf(kVar.L), Integer.valueOf(kVar2.L), wqbVarReverse).compare(Integer.valueOf(kVar.H), Integer.valueOf(kVar2.H), wqbVarReverse).result();
        }

        public static int compareSelections(List<k> list, List<k> list2) {
            return ld2.start().compare((k) Collections.max(list, new Comparator() { // from class: kv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareNonQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }), (k) Collections.max(list2, new Comparator() { // from class: kv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareNonQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }), new Comparator() { // from class: kv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareNonQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }).compare(list.size(), list2.size()).compare((k) Collections.max(list, new Comparator() { // from class: lv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }), (k) Collections.max(list2, new Comparator() { // from class: lv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }), new Comparator() { // from class: lv3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xu3.k.compareQualityPreferences((xu3.k) obj, (xu3.k) obj2);
                }
            }).result();
        }

        public static qk7<k> createForTrackGroup(int i, lgg lggVar, e eVar, int[] iArr, @l1b String str, int i2, @l1b Point point) {
            int maxVideoPixelsToRetainForViewport = xu3.getMaxVideoPixelsToRetainForViewport(lggVar, point != null ? point.x : eVar.i, point != null ? point.y : eVar.j, eVar.l);
            qk7.a aVarBuilder = qk7.builder();
            for (int i3 = 0; i3 < lggVar.a; i3++) {
                int pixelCount = lggVar.getFormat(i3).getPixelCount();
                aVarBuilder.add(new k(i, lggVar, i3, eVar, iArr[i3], str, i2, maxVideoPixelsToRetainForViewport == Integer.MAX_VALUE || (pixelCount != -1 && pixelCount <= maxVideoPixelsToRetainForViewport)));
            }
            return aVarBuilder.build();
        }

        private int evaluateSelectionEligibility(int i, int i2) {
            if ((this.d.f & 16384) != 0 || !s.isFormatSupported(i, this.f.B0)) {
                return 0;
            }
            if (!this.e && !this.f.q0) {
                return 0;
            }
            if (s.isFormatSupported(i, false) && this.m && this.e && this.d.j != -1) {
                e eVar = this.f;
                if (!eVar.C && !eVar.B && (i & i2) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // xu3.j
        public int getSelectionEligibility() {
            return this.h1;
        }

        @Override // xu3.j
        public boolean isCompatibleForAdaptationWith(k kVar) {
            return (this.g1 || Objects.equals(this.d.o, kVar.d.o)) && (this.f.t0 || (this.i1 == kVar.i1 && this.j1 == kVar.j1));
        }
    }

    public xu3(Context context) {
        this(context, new mh.b());
    }

    private static void applyLegacyRendererOverrides(kg9.a aVar, e eVar, l45.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        for (int i2 = 0; i2 < rendererCount; i2++) {
            pgg trackGroups = aVar.getTrackGroups(i2);
            if (eVar.hasSelectionOverride(i2, trackGroups)) {
                g selectionOverride = eVar.getSelectionOverride(i2, trackGroups);
                aVarArr[i2] = (selectionOverride == null || selectionOverride.b.length == 0) ? null : new l45.a(trackGroups.get(selectionOverride.a), selectionOverride.b, selectionOverride.d);
            }
        }
    }

    private static void applyTrackSelectionOverrides(kg9.a aVar, zgg zggVar, l45.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < rendererCount; i2++) {
            collectTrackSelectionOverrides(aVar.getTrackGroups(i2), zggVar, map);
        }
        collectTrackSelectionOverrides(aVar.getUnmappedTrackGroups(), zggVar, map);
        for (int i3 = 0; i3 < rendererCount; i3++) {
            xgg xggVar = (xgg) map.get(Integer.valueOf(aVar.getRendererType(i3)));
            if (xggVar != null) {
                aVarArr[i3] = (xggVar.b.isEmpty() || aVar.getTrackGroups(i3).indexOf(xggVar.a) == -1) ? null : new l45.a(xggVar.a, y08.toArray(xggVar.b));
            }
        }
    }

    private static void collectTrackSelectionOverrides(pgg pggVar, zgg zggVar, Map<Integer, xgg> map) {
        xgg xggVar;
        for (int i2 = 0; i2 < pggVar.a; i2++) {
            xgg xggVar2 = zggVar.D.get(pggVar.get(i2));
            if (xggVar2 != null && ((xggVar = map.get(Integer.valueOf(xggVar2.getType()))) == null || (xggVar.b.isEmpty() && !xggVar2.b.isEmpty()))) {
                map.put(Integer.valueOf(xggVar2.getType()), xggVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getMaxVideoPixelsToRetainForViewport(lgg lggVar, int i2, int i3, boolean z) {
        int i4;
        int i5 = Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
            for (int i6 = 0; i6 < lggVar.a; i6++) {
                androidx.media3.common.a format = lggVar.getFormat(i6);
                int i7 = format.v;
                if (i7 > 0 && (i4 = format.w) > 0) {
                    Point maxVideoSizeInViewport = bhg.getMaxVideoSizeInViewport(z, i2, i3, i7, i4);
                    int i8 = format.v;
                    int i9 = format.w;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (maxVideoSizeInViewport.x * 0.98f)) && i9 >= ((int) (maxVideoSizeInViewport.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
        }
        return i5;
    }

    @l1b
    private static String getPreferredLanguageFromCaptioningManager(@l1b Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return x8h.getLocaleLanguageTag(locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getRoleFlagMatchScore(int i2, int i3) {
        if (i2 == 0 || i2 != i3) {
            return Integer.bitCount(i2 & i3);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getVideoCodecPreferenceScore(@l1b String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isAudioFormatWithinAudioChannelCountConstraints, reason: merged with bridge method [inline-methods] */
    public boolean lambda$selectAudioTrack$2(androidx.media3.common.a aVar, e eVar) {
        Boolean bool;
        int i2;
        h hVar;
        h hVar2;
        return !eVar.A0 || ((bool = this.k) != null && bool.booleanValue()) || (i2 = aVar.G) == -1 || i2 <= 2 || ((isDolbyAudio(aVar) && (Build.VERSION.SDK_INT < 32 || (hVar2 = this.i) == null || !hVar2.isSpatializationSupported())) || (Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null && hVar.isSpatializationSupported() && this.i.isAvailable() && this.i.isEnabled() && this.i.canBeSpatialized(this.j, aVar)));
    }

    private static boolean isDolbyAudio(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isObjectBasedAudio(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac4":
            case "audio/iamf":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$selectAudioTrack$3(final e eVar, boolean z, int[] iArr, int i2, lgg lggVar, int[] iArr2) {
        return b.createForTrackGroup(i2, lggVar, eVar, iArr2, z, new rqc() { // from class: qu3
            @Override // defpackage.rqc
            public final boolean apply(Object obj) {
                return this.a.lambda$selectAudioTrack$2(eVar, (a) obj);
            }
        }, iArr[i2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$selectImageTrack$5(e eVar, int i2, lgg lggVar, int[] iArr) {
        return c.createForTrackGroup(i2, lggVar, eVar, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$selectTextTrack$4(e eVar, String str, String str2, int i2, lgg lggVar, int[] iArr) {
        return i.createForTrackGroup(i2, lggVar, eVar, iArr, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$selectVideoTrack$1(e eVar, String str, int[] iArr, Point point, int i2, lgg lggVar, int[] iArr2) {
        return k.createForTrackGroup(i2, lggVar, eVar, iArr2, str, iArr[i2], point);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    private static void maybeConfigureRendererForOffload(e eVar, kg9.a aVar, int[][][] iArr, njd[] njdVarArr, l45[] l45VarArr) {
        int i2 = -1;
        boolean z = false;
        int i3 = 0;
        for (int i4 = 0; i4 < aVar.getRendererCount(); i4++) {
            int rendererType = aVar.getRendererType(i4);
            l45 l45Var = l45VarArr[i4];
            if (rendererType != 1 && l45Var != null) {
                return;
            }
            if (rendererType == 1 && l45Var != null && l45Var.length() == 1) {
                if (rendererSupportsOffload(eVar, iArr[i4][aVar.getTrackGroups(i4).indexOf(l45Var.getTrackGroup())][l45Var.getIndexInTrackGroup(0)], l45Var.getSelectedFormat())) {
                    i3++;
                    i2 = i4;
                }
            }
        }
        if (i3 == 1) {
            int i5 = eVar.u.b ? 1 : 2;
            njd njdVar = njdVarArr[i2];
            if (njdVar != null && njdVar.b) {
                z = true;
            }
            njdVarArr[i2] = new njd(i5, z);
        }
    }

    private static void maybeConfigureRenderersForTunneling(kg9.a aVar, int[][][] iArr, njd[] njdVarArr, l45[] l45VarArr) {
        boolean z;
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            if (i4 >= aVar.getRendererCount()) {
                z = true;
                break;
            }
            int rendererType = aVar.getRendererType(i4);
            l45 l45Var = l45VarArr[i4];
            if ((rendererType == 1 || rendererType == 2) && l45Var != null && rendererSupportsTunneling(iArr[i4], aVar.getTrackGroups(i4), l45Var)) {
                if (rendererType == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
            i4++;
        }
        if (z && ((i3 == -1 || i2 == -1) ? false : true)) {
            njd njdVar = new njd(0, true);
            njdVarArr[i3] = njdVar;
            njdVarArr[i2] = njdVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeInvalidateForAudioChannelCountConstraints() {
        boolean z;
        h hVar;
        synchronized (this.d) {
            try {
                z = this.g.A0 && Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null && hVar.isSpatializationSupported();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            b();
        }
    }

    private void maybeInvalidateForRendererCapabilitiesChange(q qVar) {
        boolean z;
        synchronized (this.d) {
            z = this.g.E0;
        }
        if (z) {
            c(qVar);
        }
    }

    public static int r(androidx.media3.common.a aVar, @l1b String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(aVar.d)) {
            return 4;
        }
        String strT = t(str);
        String strT2 = t(aVar.d);
        if (strT2 == null || strT == null) {
            return (z && strT2 == null) ? 1 : 0;
        }
        if (strT2.startsWith(strT) || strT.startsWith(strT2)) {
            return 3;
        }
        return x8h.splitAtFirst(strT2, "-")[0].equals(x8h.splitAtFirst(strT, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean rendererSupportsOffload(e eVar, int i2, androidx.media3.common.a aVar) {
        if (s.getAudioOffloadSupport(i2) == 0) {
            return false;
        }
        if (eVar.u.c && (s.getAudioOffloadSupport(i2) & 2048) == 0) {
            return false;
        }
        if (eVar.u.b) {
            return !(aVar.J != 0 || aVar.K != 0) || ((s.getAudioOffloadSupport(i2) & 1024) != 0);
        }
        return true;
    }

    private static boolean rendererSupportsTunneling(int[][] iArr, pgg pggVar, l45 l45Var) {
        if (l45Var == null) {
            return false;
        }
        int iIndexOf = pggVar.indexOf(l45Var.getTrackGroup());
        for (int i2 = 0; i2 < l45Var.length(); i2++) {
            if (s.getTunnelingSupport(iArr[iIndexOf][l45Var.getIndexInTrackGroup(i2)]) != 32) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public static boolean s(int i2, boolean z) {
        return s.isFormatSupported(i2, z);
    }

    @l1b
    private <T extends j<T>> Pair<l45.a, Integer> selectTracksForType(int i2, kg9.a aVar, int[][][] iArr, j.a<T> aVar2, Comparator<List<T>> comparator) {
        int i3;
        RandomAccess randomAccessOf;
        ArrayList arrayList = new ArrayList();
        int rendererCount = aVar.getRendererCount();
        int i4 = 0;
        while (i4 < rendererCount) {
            if (i2 == aVar.getRendererType(i4)) {
                pgg trackGroups = aVar.getTrackGroups(i4);
                for (int i5 = 0; i5 < trackGroups.a; i5++) {
                    lgg lggVar = trackGroups.get(i5);
                    List<T> listCreate = aVar2.create(i4, lggVar, iArr[i4][i5]);
                    boolean[] zArr = new boolean[lggVar.a];
                    int i6 = 0;
                    while (i6 < lggVar.a) {
                        T t = listCreate.get(i6);
                        int selectionEligibility = t.getSelectionEligibility();
                        if (zArr[i6] || selectionEligibility == 0) {
                            i3 = rendererCount;
                        } else {
                            if (selectionEligibility == 1) {
                                randomAccessOf = qk7.of(t);
                                i3 = rendererCount;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t);
                                int i7 = i6 + 1;
                                while (i7 < lggVar.a) {
                                    T t2 = listCreate.get(i7);
                                    int i8 = rendererCount;
                                    if (t2.getSelectionEligibility() == 2 && t.isCompatibleForAdaptationWith(t2)) {
                                        arrayList2.add(t2);
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    rendererCount = i8;
                                }
                                i3 = rendererCount;
                                randomAccessOf = arrayList2;
                            }
                            arrayList.add(randomAccessOf);
                        }
                        i6++;
                        rendererCount = i3;
                    }
                }
            }
            i4++;
            rendererCount = rendererCount;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((j) list.get(i9)).c;
        }
        j jVar = (j) list.get(0);
        return Pair.create(new l45.a(jVar.b, iArr2), Integer.valueOf(jVar.a));
    }

    private void setParametersInternal(e eVar) {
        boolean zEquals;
        r80.checkNotNull(eVar);
        synchronized (this.d) {
            zEquals = this.g.equals(eVar);
            this.g = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.A0 && this.e == null) {
            q49.w(l, m);
        }
        b();
    }

    @l1b
    public static String t(@l1b String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, ij1.n1)) {
            return null;
        }
        return str;
    }

    public e.a buildUponParameters() {
        return getParameters().buildUpon();
    }

    @Override // defpackage.kg9
    public final Pair<njd[], l45[]> d(kg9.a aVar, int[][][] iArr, int[] iArr2, q8a.b bVar, gcg gcgVar) throws p15 {
        e eVar;
        Context context;
        synchronized (this.d) {
            this.h = Thread.currentThread();
            eVar = this.g;
        }
        if (this.k == null && (context = this.e) != null) {
            this.k = Boolean.valueOf(x8h.isTv(context));
        }
        if (eVar.A0 && Build.VERSION.SDK_INT >= 32 && this.i == null) {
            this.i = new h(this.e, this, this.k);
        }
        int rendererCount = aVar.getRendererCount();
        l45.a[] aVarArrU = u(aVar, iArr, iArr2, eVar);
        applyTrackSelectionOverrides(aVar, eVar, aVarArrU);
        applyLegacyRendererOverrides(aVar, eVar, aVarArrU);
        for (int i2 = 0; i2 < rendererCount; i2++) {
            int rendererType = aVar.getRendererType(i2);
            if (eVar.getRendererDisabled(i2) || eVar.E.contains(Integer.valueOf(rendererType))) {
                aVarArrU[i2] = null;
            }
        }
        l45[] l45VarArrCreateTrackSelections = this.f.createTrackSelections(aVarArrU, a(), bVar, gcgVar);
        njd[] njdVarArr = new njd[rendererCount];
        for (int i3 = 0; i3 < rendererCount; i3++) {
            njdVarArr[i3] = (eVar.getRendererDisabled(i3) || eVar.E.contains(Integer.valueOf(aVar.getRendererType(i3))) || (aVar.getRendererType(i3) != -2 && l45VarArrCreateTrackSelections[i3] == null)) ? null : njd.c;
        }
        if (eVar.C0) {
            maybeConfigureRenderersForTunneling(aVar, iArr, njdVarArr, l45VarArrCreateTrackSelections);
        }
        if (eVar.u.a != 0) {
            maybeConfigureRendererForOffload(eVar, aVar, iArr, njdVarArr, l45VarArrCreateTrackSelections);
        }
        return Pair.create(njdVarArr, l45VarArrCreateTrackSelections);
    }

    @Override // defpackage.dhg
    @l1b
    public s.f getRendererCapabilitiesListener() {
        return this;
    }

    @Override // defpackage.dhg
    public boolean isSetParametersSupported() {
        return true;
    }

    @Override // androidx.media3.exoplayer.s.f
    public void onRendererCapabilitiesChanged(q qVar) {
        maybeInvalidateForRendererCapabilitiesChange(qVar);
    }

    @Override // defpackage.dhg
    public void release() {
        h hVar;
        synchronized (this.d) {
            try {
                Thread thread = this.h;
                if (thread != null) {
                    r80.checkState(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (hVar = this.i) != null) {
            hVar.release();
            this.i = null;
        }
        super.release();
    }

    @Override // defpackage.dhg
    public void setAudioAttributes(dc0 dc0Var) {
        if (this.j.equals(dc0Var)) {
            return;
        }
        this.j = dc0Var;
        maybeInvalidateForAudioChannelCountConstraints();
    }

    @Override // defpackage.dhg
    public void setParameters(zgg zggVar) {
        if (zggVar instanceof e) {
            setParametersInternal((e) zggVar);
        }
        setParametersInternal(new e.a().F(zggVar).build());
    }

    public l45.a[] u(kg9.a aVar, int[][][] iArr, int[] iArr2, e eVar) throws p15 {
        String str;
        int rendererCount = aVar.getRendererCount();
        l45.a[] aVarArr = new l45.a[rendererCount];
        Pair<l45.a, Integer> pairV = v(aVar, iArr, iArr2, eVar);
        if (pairV != null) {
            aVarArr[((Integer) pairV.second).intValue()] = (l45.a) pairV.first;
        }
        if (pairV == null) {
            str = null;
        } else {
            Object obj = pairV.first;
            str = ((l45.a) obj).a.getFormat(((l45.a) obj).b[0]).d;
        }
        Pair<l45.a, Integer> pairZ = z(aVar, iArr, iArr2, eVar, str);
        Pair<l45.a, Integer> pairW = (eVar.A || pairZ == null) ? w(aVar, iArr, eVar) : null;
        if (pairW != null) {
            aVarArr[((Integer) pairW.second).intValue()] = (l45.a) pairW.first;
        } else if (pairZ != null) {
            aVarArr[((Integer) pairZ.second).intValue()] = (l45.a) pairZ.first;
        }
        Pair<l45.a, Integer> pairY = y(aVar, iArr, eVar, str);
        if (pairY != null) {
            aVarArr[((Integer) pairY.second).intValue()] = (l45.a) pairY.first;
        }
        for (int i2 = 0; i2 < rendererCount; i2++) {
            int rendererType = aVar.getRendererType(i2);
            if (rendererType != 2 && rendererType != 1 && rendererType != 3 && rendererType != 4) {
                aVarArr[i2] = x(rendererType, aVar.getTrackGroups(i2), iArr[i2], eVar);
            }
        }
        return aVarArr;
    }

    @l1b
    public Pair<l45.a, Integer> v(kg9.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws p15 {
        final boolean z = false;
        for (int i2 = 0; i2 < aVar.getRendererCount(); i2++) {
            if (2 == aVar.getRendererType(i2) && aVar.getTrackGroups(i2).a > 0) {
                z = true;
                break;
            }
        }
        return selectTracksForType(1, aVar, iArr, new j.a() { // from class: tu3
            @Override // xu3.j.a
            public final List create(int i3, lgg lggVar, int[] iArr3) {
                return this.a.lambda$selectAudioTrack$3(eVar, z, iArr2, i3, lggVar, iArr3);
            }
        }, new Comparator() { // from class: uu3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return xu3.b.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    @l1b
    public Pair<l45.a, Integer> w(kg9.a aVar, int[][][] iArr, final e eVar) throws p15 {
        if (eVar.u.a == 2) {
            return null;
        }
        return selectTracksForType(4, aVar, iArr, new j.a() { // from class: ou3
            @Override // xu3.j.a
            public final List create(int i2, lgg lggVar, int[] iArr2) {
                return xu3.lambda$selectImageTrack$5(eVar, i2, lggVar, iArr2);
            }
        }, new Comparator() { // from class: pu3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return xu3.c.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    @l1b
    public l45.a x(int i2, pgg pggVar, int[][] iArr, e eVar) throws p15 {
        if (eVar.u.a == 2) {
            return null;
        }
        int i3 = 0;
        lgg lggVar = null;
        d dVar = null;
        for (int i4 = 0; i4 < pggVar.a; i4++) {
            lgg lggVar2 = pggVar.get(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < lggVar2.a; i5++) {
                if (s.isFormatSupported(iArr2[i5], eVar.B0)) {
                    d dVar2 = new d(lggVar2.getFormat(i5), iArr2[i5]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        lggVar = lggVar2;
                        i3 = i5;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (lggVar == null) {
            return null;
        }
        return new l45.a(lggVar, i3);
    }

    @l1b
    public Pair<l45.a, Integer> y(kg9.a aVar, int[][][] iArr, final e eVar, @l1b final String str) throws p15 {
        if (eVar.u.a == 2) {
            return null;
        }
        final String preferredLanguageFromCaptioningManager = eVar.x ? getPreferredLanguageFromCaptioningManager(this.e) : null;
        return selectTracksForType(3, aVar, iArr, new j.a() { // from class: vu3
            @Override // xu3.j.a
            public final List create(int i2, lgg lggVar, int[] iArr2) {
                return xu3.lambda$selectTextTrack$4(eVar, str, preferredLanguageFromCaptioningManager, i2, lggVar, iArr2);
            }
        }, new Comparator() { // from class: wu3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return xu3.i.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    @l1b
    public Pair<l45.a, Integer> z(kg9.a aVar, int[][][] iArr, final int[] iArr2, final e eVar, @l1b final String str) throws p15 {
        Context context;
        final Point currentDisplayModeSize = null;
        if (eVar.u.a == 2) {
            return null;
        }
        if (eVar.k && (context = this.e) != null) {
            currentDisplayModeSize = x8h.getCurrentDisplayModeSize(context);
        }
        return selectTracksForType(2, aVar, iArr, new j.a() { // from class: ru3
            @Override // xu3.j.a
            public final List create(int i2, lgg lggVar, int[] iArr3) {
                return xu3.lambda$selectVideoTrack$1(eVar, str, iArr2, currentDisplayModeSize, i2, lggVar, iArr3);
            }
        }, new Comparator() { // from class: su3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return xu3.k.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    public xu3(Context context, l45.b bVar) {
        this(context, e.H0, bVar);
    }

    @Override // defpackage.dhg
    public e getParameters() {
        e eVar;
        synchronized (this.d) {
            eVar = this.g;
        }
        return eVar;
    }

    public xu3(Context context, zgg zggVar) {
        this(context, zggVar, new mh.b());
    }

    @Deprecated
    public xu3(zgg zggVar, l45.b bVar) {
        this(zggVar, bVar, (Context) null);
    }

    public xu3(Context context, zgg zggVar, l45.b bVar) {
        this(zggVar, bVar, context);
    }

    @Deprecated
    public void setParameters(f fVar) {
        setParametersInternal(fVar.build());
    }

    private xu3(zgg zggVar, l45.b bVar, @l1b Context context) {
        this.d = new Object();
        this.e = context != null ? context.getApplicationContext() : null;
        this.f = bVar;
        if (zggVar instanceof e) {
            this.g = (e) zggVar;
        } else {
            this.g = e.H0.buildUpon().F(zggVar).build();
        }
        this.j = dc0.h;
        if (this.g.A0 && context == null) {
            q49.w(l, m);
        }
    }

    public void setParameters(e.a aVar) {
        setParametersInternal(aVar.build());
    }
}
