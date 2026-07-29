package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class zgg {

    @f4h
    public static final zgg F;

    @f4h
    @Deprecated
    public static final zgg G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;

    @f4h
    public static final int p0 = 1000;

    @f4h
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final uk7<lgg, xgg> D;
    public final ml7<Integer> E;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final qk7<String> m;

    @f4h
    public final qk7<String> n;
    public final int o;
    public final qk7<String> p;
    public final int q;
    public final int r;
    public final int s;
    public final qk7<String> t;

    @f4h
    public final b u;
    public final qk7<String> v;
    public final int w;
    public final boolean x;
    public final int y;
    public final boolean z;

    @f4h
    public static final class b {
        public static final int d = 2;
        public static final int e = 1;
        public static final int f = 0;
        public static final b g = new C0820b().build();
        public static final String h = x8h.intToStringMaxRadix(1);
        public static final String i = x8h.intToStringMaxRadix(2);
        public static final String j = x8h.intToStringMaxRadix(3);
        public final int a;
        public final boolean b;
        public final boolean c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        /* JADX INFO: renamed from: zgg$b$b, reason: collision with other inner class name */
        public static final class C0820b {
            public int a = 0;
            public boolean b = false;
            public boolean c = false;

            public b build() {
                return new b(this);
            }

            @vn1
            public C0820b setAudioOffloadMode(int i) {
                this.a = i;
                return this;
            }

            @vn1
            public C0820b setIsGaplessSupportRequired(boolean z) {
                this.b = z;
                return this;
            }

            @vn1
            public C0820b setIsSpeedChangeSupportRequired(boolean z) {
                this.c = z;
                return this;
            }
        }

        public static b fromBundle(Bundle bundle) {
            C0820b c0820b = new C0820b();
            String str = h;
            b bVar = g;
            return c0820b.setAudioOffloadMode(bundle.getInt(str, bVar.a)).setIsGaplessSupportRequired(bundle.getBoolean(i, bVar.b)).setIsSpeedChangeSupportRequired(bundle.getBoolean(j, bVar.c)).build();
        }

        public C0820b buildUpon() {
            return new C0820b().setAudioOffloadMode(this.a).setIsGaplessSupportRequired(this.b).setIsSpeedChangeSupportRequired(this.c);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
        }

        public int hashCode() {
            return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(h, this.a);
            bundle.putBoolean(i, this.b);
            bundle.putBoolean(j, this.c);
            return bundle;
        }

        private b(C0820b c0820b) {
            this.a = c0820b.a;
            this.b = c0820b.b;
            this.c = c0820b.c;
        }
    }

    static {
        zgg zggVarBuild = new c().build();
        F = zggVarBuild;
        G = zggVarBuild;
        H = x8h.intToStringMaxRadix(1);
        I = x8h.intToStringMaxRadix(2);
        J = x8h.intToStringMaxRadix(3);
        K = x8h.intToStringMaxRadix(4);
        L = x8h.intToStringMaxRadix(5);
        M = x8h.intToStringMaxRadix(6);
        N = x8h.intToStringMaxRadix(7);
        O = x8h.intToStringMaxRadix(8);
        P = x8h.intToStringMaxRadix(9);
        Q = x8h.intToStringMaxRadix(10);
        R = x8h.intToStringMaxRadix(11);
        S = x8h.intToStringMaxRadix(12);
        T = x8h.intToStringMaxRadix(13);
        U = x8h.intToStringMaxRadix(14);
        V = x8h.intToStringMaxRadix(15);
        W = x8h.intToStringMaxRadix(16);
        X = x8h.intToStringMaxRadix(17);
        Y = x8h.intToStringMaxRadix(18);
        Z = x8h.intToStringMaxRadix(19);
        a0 = x8h.intToStringMaxRadix(20);
        b0 = x8h.intToStringMaxRadix(21);
        c0 = x8h.intToStringMaxRadix(22);
        d0 = x8h.intToStringMaxRadix(23);
        e0 = x8h.intToStringMaxRadix(24);
        f0 = x8h.intToStringMaxRadix(25);
        g0 = x8h.intToStringMaxRadix(26);
        h0 = x8h.intToStringMaxRadix(27);
        i0 = x8h.intToStringMaxRadix(28);
        j0 = x8h.intToStringMaxRadix(29);
        k0 = x8h.intToStringMaxRadix(30);
        l0 = x8h.intToStringMaxRadix(31);
        m0 = x8h.intToStringMaxRadix(32);
        n0 = x8h.intToStringMaxRadix(33);
        o0 = x8h.intToStringMaxRadix(34);
    }

    @f4h
    public zgg(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
        this.j = cVar.j;
        this.k = cVar.k;
        this.l = cVar.l;
        this.m = cVar.m;
        this.n = cVar.n;
        this.o = cVar.o;
        this.p = cVar.p;
        this.q = cVar.q;
        this.r = cVar.r;
        this.s = cVar.s;
        this.t = cVar.t;
        this.u = cVar.u;
        this.v = cVar.v;
        this.w = cVar.w;
        this.x = cVar.x;
        this.y = cVar.y;
        this.z = cVar.z;
        this.A = cVar.A;
        this.B = cVar.B;
        this.C = cVar.C;
        this.D = uk7.copyOf((Map) cVar.D);
        this.E = ml7.copyOf((Collection) cVar.E);
    }

    public static zgg fromBundle(Bundle bundle) {
        return new c(bundle).build();
    }

    @Deprecated
    public static zgg getDefaults(Context context) {
        return F;
    }

    public c buildUpon() {
        return new c(this);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zgg zggVar = (zgg) obj;
        return this.a == zggVar.a && this.b == zggVar.b && this.c == zggVar.c && this.d == zggVar.d && this.e == zggVar.e && this.f == zggVar.f && this.g == zggVar.g && this.h == zggVar.h && this.l == zggVar.l && this.i == zggVar.i && this.j == zggVar.j && this.k == zggVar.k && this.m.equals(zggVar.m) && this.n.equals(zggVar.n) && this.o == zggVar.o && this.p.equals(zggVar.p) && this.q == zggVar.q && this.r == zggVar.r && this.s == zggVar.s && this.t.equals(zggVar.t) && this.u.equals(zggVar.u) && this.v.equals(zggVar.v) && this.w == zggVar.w && this.x == zggVar.x && this.y == zggVar.y && this.z == zggVar.z && this.A == zggVar.A && this.B == zggVar.B && this.C == zggVar.C && this.D.equals(zggVar.D) && this.E.equals(zggVar.E);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o) * 31) + this.p.hashCode()) * 31) + this.q) * 31) + this.r) * 31) + this.s) * 31) + this.t.hashCode()) * 31) + this.u.hashCode()) * 31) + this.v.hashCode()) * 31) + this.w) * 31) + (this.x ? 1 : 0)) * 31) + this.y) * 31) + (this.z ? 1 : 0)) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode();
    }

    @em1
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(M, this.a);
        bundle.putInt(N, this.b);
        bundle.putInt(O, this.c);
        bundle.putInt(P, this.d);
        bundle.putInt(Q, this.e);
        bundle.putInt(R, this.f);
        bundle.putInt(S, this.g);
        bundle.putInt(T, this.h);
        bundle.putInt(U, this.i);
        bundle.putInt(V, this.j);
        bundle.putBoolean(n0, this.k);
        bundle.putBoolean(W, this.l);
        bundle.putStringArray(X, (String[]) this.m.toArray(new String[0]));
        bundle.putStringArray(m0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(f0, this.o);
        bundle.putStringArray(H, (String[]) this.p.toArray(new String[0]));
        bundle.putInt(I, this.q);
        bundle.putInt(Y, this.r);
        bundle.putInt(Z, this.s);
        bundle.putStringArray(a0, (String[]) this.t.toArray(new String[0]));
        bundle.putStringArray(J, (String[]) this.v.toArray(new String[0]));
        bundle.putInt(K, this.w);
        bundle.putBoolean(o0, this.x);
        bundle.putInt(g0, this.y);
        bundle.putBoolean(L, this.z);
        bundle.putInt(h0, this.u.a);
        bundle.putBoolean(i0, this.u.b);
        bundle.putBoolean(j0, this.u.c);
        bundle.putBundle(k0, this.u.toBundle());
        bundle.putBoolean(l0, this.A);
        bundle.putBoolean(b0, this.B);
        bundle.putBoolean(c0, this.C);
        bundle.putParcelableArrayList(d0, xf1.toBundleArrayList(this.D.values(), new bn6() { // from class: ygg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return ((xgg) obj).toBundle();
            }
        }));
        bundle.putIntArray(e0, y08.toArray(this.E));
        return bundle;
    }

    public static class c {
        public boolean A;
        public boolean B;
        public boolean C;
        public HashMap<lgg, xgg> D;
        public HashSet<Integer> E;
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public boolean k;
        public boolean l;
        public qk7<String> m;
        public qk7<String> n;
        public int o;
        public qk7<String> p;
        public int q;
        public int r;
        public int s;
        public qk7<String> t;
        public b u;
        public qk7<String> v;
        public int w;
        public boolean x;
        public int y;
        public boolean z;

        public c() {
            this.a = Integer.MAX_VALUE;
            this.b = Integer.MAX_VALUE;
            this.c = Integer.MAX_VALUE;
            this.d = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = Integer.MAX_VALUE;
            this.k = true;
            this.l = true;
            this.m = qk7.of();
            this.n = qk7.of();
            this.o = 0;
            this.p = qk7.of();
            this.q = 0;
            this.r = Integer.MAX_VALUE;
            this.s = Integer.MAX_VALUE;
            this.t = qk7.of();
            this.u = b.g;
            this.v = qk7.of();
            this.w = 0;
            this.x = true;
            this.y = 0;
            this.z = false;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = new HashMap<>();
            this.E = new HashSet<>();
        }

        private static b getAudioOffloadPreferencesFromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(zgg.k0);
            if (bundle2 != null) {
                return b.fromBundle(bundle2);
            }
            b.C0820b c0820b = new b.C0820b();
            String str = zgg.h0;
            b bVar = b.g;
            return c0820b.setAudioOffloadMode(bundle.getInt(str, bVar.a)).setIsGaplessSupportRequired(bundle.getBoolean(zgg.i0, bVar.b)).setIsSpeedChangeSupportRequired(bundle.getBoolean(zgg.j0, bVar.c)).build();
        }

        @su4({"preferredVideoMimeTypes", "preferredVideoLanguages", "preferredAudioLanguages", "preferredAudioMimeTypes", "audioOffloadPreferences", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
        private void init(zgg zggVar) {
            this.a = zggVar.a;
            this.b = zggVar.b;
            this.c = zggVar.c;
            this.d = zggVar.d;
            this.e = zggVar.e;
            this.f = zggVar.f;
            this.g = zggVar.g;
            this.h = zggVar.h;
            this.i = zggVar.i;
            this.j = zggVar.j;
            this.k = zggVar.k;
            this.l = zggVar.l;
            this.m = zggVar.m;
            this.n = zggVar.n;
            this.o = zggVar.o;
            this.p = zggVar.p;
            this.q = zggVar.q;
            this.r = zggVar.r;
            this.s = zggVar.s;
            this.t = zggVar.t;
            this.u = zggVar.u;
            this.v = zggVar.v;
            this.w = zggVar.w;
            this.x = zggVar.x;
            this.y = zggVar.y;
            this.z = zggVar.z;
            this.A = zggVar.A;
            this.B = zggVar.B;
            this.C = zggVar.C;
            this.E = new HashSet<>(zggVar.E);
            this.D = new HashMap<>(zggVar.D);
        }

        private static qk7<String> normalizeLanguageCodes(String[] strArr) {
            qk7.a aVarBuilder = qk7.builder();
            for (String str : (String[]) r80.checkNotNull(strArr)) {
                aVarBuilder.add(x8h.normalizeLanguageCode((String) r80.checkNotNull(str)));
            }
            return aVarBuilder.build();
        }

        @vn1
        @f4h
        public c F(zgg zggVar) {
            init(zggVar);
            return this;
        }

        @vn1
        public c addOverride(xgg xggVar) {
            this.D.put(xggVar.a, xggVar);
            return this;
        }

        public zgg build() {
            return new zgg(this);
        }

        @vn1
        public c clearOverride(lgg lggVar) {
            this.D.remove(lggVar);
            return this;
        }

        @vn1
        public c clearOverrides() {
            this.D.clear();
            return this;
        }

        @vn1
        public c clearOverridesOfType(int i) {
            Iterator<xgg> it = this.D.values().iterator();
            while (it.hasNext()) {
                if (it.next().getType() == i) {
                    it.remove();
                }
            }
            return this;
        }

        @vn1
        public c clearVideoSizeConstraints() {
            return setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        @vn1
        public c clearViewportSizeConstraints() {
            return setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        @vn1
        @f4h
        public c setAudioOffloadPreferences(b bVar) {
            this.u = bVar;
            return this;
        }

        @vn1
        @f4h
        public c setDisabledTrackTypes(Set<Integer> set) {
            this.E.clear();
            this.E.addAll(set);
            return this;
        }

        @vn1
        public c setForceHighestSupportedBitrate(boolean z) {
            this.C = z;
            return this;
        }

        @vn1
        public c setForceLowestBitrate(boolean z) {
            this.B = z;
            return this;
        }

        @vn1
        public c setIgnoredTextSelectionFlags(int i) {
            this.y = i;
            return this;
        }

        @vn1
        public c setMaxAudioBitrate(int i) {
            this.s = i;
            return this;
        }

        @vn1
        public c setMaxAudioChannelCount(int i) {
            this.r = i;
            return this;
        }

        @vn1
        public c setMaxVideoBitrate(int i) {
            this.d = i;
            return this;
        }

        @vn1
        public c setMaxVideoFrameRate(int i) {
            this.c = i;
            return this;
        }

        @vn1
        public c setMaxVideoSize(int i, int i2) {
            this.a = i;
            this.b = i2;
            return this;
        }

        @vn1
        public c setMaxVideoSizeSd() {
            return setMaxVideoSize(mh.E, mh.F);
        }

        @vn1
        public c setMinVideoBitrate(int i) {
            this.h = i;
            return this;
        }

        @vn1
        public c setMinVideoFrameRate(int i) {
            this.g = i;
            return this;
        }

        @vn1
        public c setMinVideoSize(int i, int i2) {
            this.e = i;
            this.f = i2;
            return this;
        }

        @vn1
        public c setOverrideForType(xgg xggVar) {
            clearOverridesOfType(xggVar.getType());
            this.D.put(xggVar.a, xggVar);
            return this;
        }

        public c setPreferredAudioLanguage(@l1b String str) {
            return str == null ? setPreferredAudioLanguages(new String[0]) : setPreferredAudioLanguages(str);
        }

        @vn1
        public c setPreferredAudioLanguages(String... strArr) {
            this.p = normalizeLanguageCodes(strArr);
            return this;
        }

        public c setPreferredAudioMimeType(@l1b String str) {
            return str == null ? setPreferredAudioMimeTypes(new String[0]) : setPreferredAudioMimeTypes(str);
        }

        @vn1
        public c setPreferredAudioMimeTypes(String... strArr) {
            this.t = qk7.copyOf(strArr);
            return this;
        }

        @vn1
        public c setPreferredAudioRoleFlags(int i) {
            this.q = i;
            return this;
        }

        public c setPreferredTextLanguage(@l1b String str) {
            return str == null ? setPreferredTextLanguages(new String[0]) : setPreferredTextLanguages(str);
        }

        @vn1
        public c setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
            this.x = true;
            this.v = qk7.of();
            this.w = 0;
            return this;
        }

        @vn1
        public c setPreferredTextLanguages(String... strArr) {
            this.v = normalizeLanguageCodes(strArr);
            this.x = false;
            return this;
        }

        @vn1
        public c setPreferredTextRoleFlags(int i) {
            this.w = i;
            this.x = false;
            return this;
        }

        @vn1
        @f4h
        public c setPreferredVideoLanguage(@l1b String str) {
            return str == null ? setPreferredVideoLanguages(new String[0]) : setPreferredVideoLanguages(str);
        }

        @vn1
        @f4h
        public c setPreferredVideoLanguages(String... strArr) {
            this.n = normalizeLanguageCodes(strArr);
            return this;
        }

        public c setPreferredVideoMimeType(@l1b String str) {
            return str == null ? setPreferredVideoMimeTypes(new String[0]) : setPreferredVideoMimeTypes(str);
        }

        @vn1
        public c setPreferredVideoMimeTypes(String... strArr) {
            this.m = qk7.copyOf(strArr);
            return this;
        }

        @vn1
        public c setPreferredVideoRoleFlags(int i) {
            this.o = i;
            return this;
        }

        @vn1
        @f4h
        public c setPrioritizeImageOverVideoEnabled(boolean z) {
            this.A = z;
            return this;
        }

        @vn1
        public c setSelectUndeterminedTextLanguage(boolean z) {
            this.z = z;
            return this;
        }

        @vn1
        public c setTrackTypeDisabled(int i, boolean z) {
            if (z) {
                this.E.add(Integer.valueOf(i));
            } else {
                this.E.remove(Integer.valueOf(i));
            }
            return this;
        }

        @vn1
        public c setViewportSize(int i, int i2, boolean z) {
            this.i = i;
            this.j = i2;
            this.l = z;
            this.k = false;
            return this;
        }

        @vn1
        public c setViewportSizeToPhysicalDisplaySize(boolean z) {
            this.k = true;
            this.l = z;
            this.j = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            return this;
        }

        @vn1
        @Deprecated
        public c setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            return setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
        }

        @vn1
        @Deprecated
        public c setViewportSizeToPhysicalDisplaySize(Context context, boolean z) {
            return setViewportSizeToPhysicalDisplaySize(z);
        }

        @Deprecated
        @xp7(replacement = "this()")
        public c(Context context) {
            this();
        }

        @f4h
        public c(zgg zggVar) {
            init(zggVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @f4h
        public c(Bundle bundle) {
            qk7 qk7VarFromBundleList;
            String str = zgg.M;
            zgg zggVar = zgg.F;
            this.a = bundle.getInt(str, zggVar.a);
            this.b = bundle.getInt(zgg.N, zggVar.b);
            this.c = bundle.getInt(zgg.O, zggVar.c);
            this.d = bundle.getInt(zgg.P, zggVar.d);
            this.e = bundle.getInt(zgg.Q, zggVar.e);
            this.f = bundle.getInt(zgg.R, zggVar.f);
            this.g = bundle.getInt(zgg.S, zggVar.g);
            this.h = bundle.getInt(zgg.T, zggVar.h);
            this.i = bundle.getInt(zgg.U, zggVar.i);
            int i = bundle.getInt(zgg.V, zggVar.j);
            this.j = i;
            this.k = this.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(zgg.n0, zggVar.k);
            this.l = bundle.getBoolean(zgg.W, zggVar.l);
            this.m = qk7.copyOf((String[]) tia.firstNonNull(bundle.getStringArray(zgg.X), new String[0]));
            this.n = qk7.copyOf((String[]) tia.firstNonNull(bundle.getStringArray(zgg.m0), new String[0]));
            this.o = bundle.getInt(zgg.f0, zggVar.o);
            this.p = normalizeLanguageCodes((String[]) tia.firstNonNull(bundle.getStringArray(zgg.H), new String[0]));
            this.q = bundle.getInt(zgg.I, zggVar.q);
            this.r = bundle.getInt(zgg.Y, zggVar.r);
            this.s = bundle.getInt(zgg.Z, zggVar.s);
            this.t = qk7.copyOf((String[]) tia.firstNonNull(bundle.getStringArray(zgg.a0), new String[0]));
            this.u = getAudioOffloadPreferencesFromBundle(bundle);
            this.v = normalizeLanguageCodes((String[]) tia.firstNonNull(bundle.getStringArray(zgg.J), new String[0]));
            this.w = bundle.getInt(zgg.K, zggVar.w);
            this.x = this.v.isEmpty() && this.w == 0 && bundle.getBoolean(zgg.o0, zggVar.x);
            this.y = bundle.getInt(zgg.g0, zggVar.y);
            this.z = bundle.getBoolean(zgg.L, zggVar.z);
            this.A = bundle.getBoolean(zgg.l0, zggVar.A);
            this.B = bundle.getBoolean(zgg.b0, zggVar.B);
            this.C = bundle.getBoolean(zgg.c0, zggVar.C);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(zgg.d0);
            if (parcelableArrayList == null) {
                qk7VarFromBundleList = qk7.of();
            } else {
                qk7VarFromBundleList = xf1.fromBundleList(new bn6() { // from class: ahg
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return xgg.fromBundle((Bundle) obj);
                    }
                }, parcelableArrayList);
            }
            this.D = new HashMap<>();
            for (int i2 = 0; i2 < qk7VarFromBundleList.size(); i2++) {
                xgg xggVar = (xgg) qk7VarFromBundleList.get(i2);
                this.D.put(xggVar.a, xggVar);
            }
            int[] iArr = (int[]) tia.firstNonNull(bundle.getIntArray(zgg.e0), new int[0]);
            this.E = new HashSet<>();
            for (int i3 : iArr) {
                this.E.add(Integer.valueOf(i3));
            }
        }
    }
}
