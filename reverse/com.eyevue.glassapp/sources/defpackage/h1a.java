package defpackage;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class h1a {
    public static final String i = "";
    public static final h1a j = new c().build();
    public static final String k = x8h.intToStringMaxRadix(0);
    public static final String l = x8h.intToStringMaxRadix(1);
    public static final String m = x8h.intToStringMaxRadix(2);
    public static final String n = x8h.intToStringMaxRadix(3);
    public static final String o = x8h.intToStringMaxRadix(4);
    public static final String p = x8h.intToStringMaxRadix(5);
    public final String a;

    @l1b
    public final h b;

    @l1b
    @f4h
    @Deprecated
    public final h c;
    public final g d;
    public final q1a e;
    public final d f;

    @f4h
    @Deprecated
    public final e g;
    public final i h;

    public static final class b {
        public static final String c = x8h.intToStringMaxRadix(0);
        public final Uri a;

        @l1b
        public final Object b;

        public static final class a {
            public Uri a;

            @l1b
            public Object b;

            public a(Uri uri) {
                this.a = uri;
            }

            public b build() {
                return new b(this);
            }

            @vn1
            public a setAdTagUri(Uri uri) {
                this.a = uri;
                return this;
            }

            @vn1
            public a setAdsId(@l1b Object obj) {
                this.b = obj;
                return this;
            }
        }

        @f4h
        public static b fromBundle(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(c);
            r80.checkNotNull(uri);
            return new a(uri).build();
        }

        public a buildUpon() {
            return new a(this.a).setAdsId(this.b);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && Objects.equals(this.b, bVar.b);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Object obj = this.b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(c, this.a);
            return bundle;
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
        }
    }

    public static final class c {

        @l1b
        public String a;

        @l1b
        public Uri b;

        @l1b
        public String c;
        public d.a d;
        public f.a e;
        public List<StreamKey> f;

        @l1b
        public String g;
        public qk7<k> h;

        @l1b
        public b i;

        @l1b
        public Object j;
        public long k;

        @l1b
        public q1a l;
        public g.a m;
        public i n;

        public h1a build() {
            h hVar;
            r80.checkState(this.e.b == null || this.e.a != null);
            Uri uri = this.b;
            if (uri != null) {
                hVar = new h(uri, this.c, this.e.a != null ? this.e.build() : null, this.i, this.f, this.g, this.h, this.j, this.k);
            } else {
                hVar = null;
            }
            String str = this.a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarBuildClippingProperties = this.d.buildClippingProperties();
            g gVarBuild = this.m.build();
            q1a q1aVar = this.l;
            if (q1aVar == null) {
                q1aVar = q1a.X0;
            }
            return new h1a(str2, eVarBuildClippingProperties, hVar, gVarBuild, q1aVar, this.n);
        }

        @vn1
        @f4h
        @Deprecated
        public c setAdTagUri(@l1b String str) {
            return setAdTagUri(str != null ? Uri.parse(str) : null);
        }

        @vn1
        public c setAdsConfiguration(@l1b b bVar) {
            this.i = bVar;
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setClipEndPositionMs(long j) {
            this.d.setEndPositionMs(j);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setClipRelativeToDefaultPosition(boolean z) {
            this.d.setRelativeToDefaultPosition(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setClipRelativeToLiveWindow(boolean z) {
            this.d.setRelativeToLiveWindow(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setClipStartPositionMs(@nu7(from = 0) long j) {
            this.d.setStartPositionMs(j);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setClipStartsAtKeyFrame(boolean z) {
            this.d.setStartsAtKeyFrame(z);
            return this;
        }

        @vn1
        public c setClippingConfiguration(d dVar) {
            this.d = dVar.buildUpon();
            return this;
        }

        @vn1
        @f4h
        public c setCustomCacheKey(@l1b String str) {
            this.g = str;
            return this;
        }

        @vn1
        public c setDrmConfiguration(@l1b f fVar) {
            this.e = fVar != null ? fVar.buildUpon() : new f.a();
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmForceDefaultLicenseUri(boolean z) {
            this.e.setForceDefaultLicenseUri(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmKeySetId(@l1b byte[] bArr) {
            this.e.setKeySetId(bArr);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmLicenseRequestHeaders(@l1b Map<String, String> map) {
            f.a aVar = this.e;
            if (map == null) {
                map = uk7.of();
            }
            aVar.setLicenseRequestHeaders(map);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmLicenseUri(@l1b Uri uri) {
            this.e.setLicenseUri(uri);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmMultiSession(boolean z) {
            this.e.setMultiSession(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmPlayClearContentWithoutKey(boolean z) {
            this.e.setPlayClearContentWithoutKey(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmSessionForClearPeriods(boolean z) {
            this.e.setForceSessionsForAudioAndVideoTracks(z);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmSessionForClearTypes(@l1b List<Integer> list) {
            f.a aVar = this.e;
            if (list == null) {
                list = qk7.of();
            }
            aVar.setForcedSessionTrackTypes(list);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmUuid(@l1b UUID uuid) {
            this.e.setNullableScheme(uuid);
            return this;
        }

        @vn1
        @f4h
        public c setImageDurationMs(long j) {
            r80.checkArgument(j > 0 || j == ij1.b);
            this.k = j;
            return this;
        }

        @vn1
        public c setLiveConfiguration(g gVar) {
            this.m = gVar.buildUpon();
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setLiveMaxOffsetMs(long j) {
            this.m.setMaxOffsetMs(j);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setLiveMaxPlaybackSpeed(float f) {
            this.m.setMaxPlaybackSpeed(f);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setLiveMinOffsetMs(long j) {
            this.m.setMinOffsetMs(j);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setLiveMinPlaybackSpeed(float f) {
            this.m.setMinPlaybackSpeed(f);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setLiveTargetOffsetMs(long j) {
            this.m.setTargetOffsetMs(j);
            return this;
        }

        @vn1
        public c setMediaId(String str) {
            this.a = (String) r80.checkNotNull(str);
            return this;
        }

        @vn1
        public c setMediaMetadata(q1a q1aVar) {
            this.l = q1aVar;
            return this;
        }

        @vn1
        public c setMimeType(@l1b String str) {
            this.c = str;
            return this;
        }

        @vn1
        public c setRequestMetadata(i iVar) {
            this.n = iVar;
            return this;
        }

        @vn1
        @f4h
        public c setStreamKeys(@l1b List<StreamKey> list) {
            this.f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        @vn1
        public c setSubtitleConfigurations(List<k> list) {
            this.h = qk7.copyOf((Collection) list);
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setSubtitles(@l1b List<j> list) {
            this.h = list != null ? qk7.copyOf((Collection) list) : qk7.of();
            return this;
        }

        @vn1
        public c setTag(@l1b Object obj) {
            this.j = obj;
            return this;
        }

        @vn1
        public c setUri(@l1b String str) {
            return setUri(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.d = new d.a();
            this.e = new f.a();
            this.f = Collections.emptyList();
            this.h = qk7.of();
            this.m = new g.a();
            this.n = i.d;
            this.k = ij1.b;
        }

        @vn1
        @f4h
        @Deprecated
        public c setAdTagUri(@l1b Uri uri) {
            return setAdTagUri(uri, null);
        }

        @vn1
        @f4h
        @Deprecated
        public c setDrmLicenseUri(@l1b String str) {
            this.e.setLicenseUri(str);
            return this;
        }

        @vn1
        public c setUri(@l1b Uri uri) {
            this.b = uri;
            return this;
        }

        @vn1
        @f4h
        @Deprecated
        public c setAdTagUri(@l1b Uri uri, @l1b Object obj) {
            this.i = uri != null ? new b.a(uri).setAdsId(obj).build() : null;
            return this;
        }

        private c(h1a h1aVar) {
            f.a aVar;
            this();
            this.d = h1aVar.f.buildUpon();
            this.a = h1aVar.a;
            this.l = h1aVar.e;
            this.m = h1aVar.d.buildUpon();
            this.n = h1aVar.h;
            h hVar = h1aVar.b;
            if (hVar != null) {
                this.g = hVar.f;
                this.c = hVar.b;
                this.b = hVar.a;
                this.f = hVar.e;
                this.h = hVar.g;
                this.j = hVar.i;
                f fVar = hVar.c;
                if (fVar != null) {
                    aVar = fVar.buildUpon();
                } else {
                    aVar = new f.a();
                }
                this.e = aVar;
                this.i = hVar.d;
                this.k = hVar.j;
            }
        }
    }

    public static class d {
        public static final d i = new a().build();
        public static final String j = x8h.intToStringMaxRadix(0);
        public static final String k = x8h.intToStringMaxRadix(1);
        public static final String l = x8h.intToStringMaxRadix(2);
        public static final String m = x8h.intToStringMaxRadix(3);
        public static final String n = x8h.intToStringMaxRadix(4);

        @mkh
        public static final String o = x8h.intToStringMaxRadix(5);

        @mkh
        public static final String p = x8h.intToStringMaxRadix(6);
        public static final String q = x8h.intToStringMaxRadix(7);

        @nu7(from = 0)
        public final long a;

        @nu7(from = 0)
        @f4h
        public final long b;
        public final long c;

        @f4h
        public final long d;
        public final boolean e;
        public final boolean f;
        public final boolean g;

        @f4h
        public final boolean h;

        public static final class a {
            public long a;
            public long b;
            public boolean c;
            public boolean d;
            public boolean e;
            public boolean f;

            public d build() {
                return new d(this);
            }

            @f4h
            @Deprecated
            public e buildClippingProperties() {
                return new e(this);
            }

            @vn1
            @f4h
            public a setAllowUnseekableMedia(boolean z) {
                this.f = z;
                return this;
            }

            @vn1
            public a setEndPositionMs(long j) {
                return setEndPositionUs(x8h.msToUs(j));
            }

            @vn1
            @f4h
            public a setEndPositionUs(long j) {
                r80.checkArgument(j == Long.MIN_VALUE || j >= 0);
                this.b = j;
                return this;
            }

            @vn1
            public a setRelativeToDefaultPosition(boolean z) {
                this.d = z;
                return this;
            }

            @vn1
            public a setRelativeToLiveWindow(boolean z) {
                this.c = z;
                return this;
            }

            @vn1
            public a setStartPositionMs(@nu7(from = 0) long j) {
                return setStartPositionUs(x8h.msToUs(j));
            }

            @vn1
            @f4h
            public a setStartPositionUs(@nu7(from = 0) long j) {
                r80.checkArgument(j >= 0);
                this.a = j;
                return this;
            }

            @vn1
            public a setStartsAtKeyFrame(boolean z) {
                this.e = z;
                return this;
            }

            public a() {
                this.b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.a = dVar.b;
                this.b = dVar.d;
                this.c = dVar.e;
                this.d = dVar.f;
                this.e = dVar.g;
                this.f = dVar.h;
            }
        }

        @f4h
        public static e fromBundle(Bundle bundle) {
            a aVar = new a();
            String str = j;
            d dVar = i;
            a allowUnseekableMedia = aVar.setStartPositionMs(bundle.getLong(str, dVar.a)).setEndPositionMs(bundle.getLong(k, dVar.c)).setRelativeToLiveWindow(bundle.getBoolean(l, dVar.e)).setRelativeToDefaultPosition(bundle.getBoolean(m, dVar.f)).setStartsAtKeyFrame(bundle.getBoolean(n, dVar.g)).setAllowUnseekableMedia(bundle.getBoolean(q, dVar.h));
            long j2 = bundle.getLong(o, dVar.b);
            if (j2 != dVar.b) {
                allowUnseekableMedia.setStartPositionUs(j2);
            }
            long j3 = bundle.getLong(p, dVar.d);
            if (j3 != dVar.d) {
                allowUnseekableMedia.setEndPositionUs(j3);
            }
            return allowUnseekableMedia.buildClippingProperties();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.b == dVar.b && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h;
        }

        public int hashCode() {
            long j2 = this.b;
            int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
            long j3 = this.d;
            return ((((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j2 = this.a;
            d dVar = i;
            if (j2 != dVar.a) {
                bundle.putLong(j, j2);
            }
            long j3 = this.c;
            if (j3 != dVar.c) {
                bundle.putLong(k, j3);
            }
            long j4 = this.b;
            if (j4 != dVar.b) {
                bundle.putLong(o, j4);
            }
            long j5 = this.d;
            if (j5 != dVar.d) {
                bundle.putLong(p, j5);
            }
            boolean z = this.e;
            if (z != dVar.e) {
                bundle.putBoolean(l, z);
            }
            boolean z2 = this.f;
            if (z2 != dVar.f) {
                bundle.putBoolean(m, z2);
            }
            boolean z3 = this.g;
            if (z3 != dVar.g) {
                bundle.putBoolean(n, z3);
            }
            boolean z4 = this.h;
            if (z4 != dVar.h) {
                bundle.putBoolean(q, z4);
            }
            return bundle;
        }

        private d(a aVar) {
            this.a = x8h.usToMs(aVar.a);
            this.c = x8h.usToMs(aVar.b);
            this.b = aVar.a;
            this.d = aVar.b;
            this.e = aVar.c;
            this.f = aVar.d;
            this.g = aVar.e;
            this.h = aVar.f;
        }
    }

    @f4h
    @Deprecated
    public static final class e extends d {
        public static final e r = new d.a().buildClippingProperties();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {
        public static final String l = x8h.intToStringMaxRadix(0);
        public static final String m = x8h.intToStringMaxRadix(1);
        public static final String n = x8h.intToStringMaxRadix(2);
        public static final String o = x8h.intToStringMaxRadix(3);

        @mkh
        public static final String p = x8h.intToStringMaxRadix(4);
        public static final String q = x8h.intToStringMaxRadix(5);
        public static final String r = x8h.intToStringMaxRadix(6);
        public static final String s = x8h.intToStringMaxRadix(7);
        public final UUID a;

        @f4h
        @Deprecated
        public final UUID b;

        @l1b
        public final Uri c;

        @f4h
        @Deprecated
        public final uk7<String, String> d;
        public final uk7<String, String> e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        @f4h
        @Deprecated
        public final qk7<Integer> i;
        public final qk7<Integer> j;

        @l1b
        public final byte[] k;

        public static final class a {

            @l1b
            public UUID a;

            @l1b
            public Uri b;
            public uk7<String, String> c;
            public boolean d;
            public boolean e;
            public boolean f;
            public qk7<Integer> g;

            @l1b
            public byte[] h;

            /* JADX INFO: Access modifiers changed from: private */
            @vn1
            @Deprecated
            public a setNullableScheme(@l1b UUID uuid) {
                this.a = uuid;
                return this;
            }

            public f build() {
                return new f(this);
            }

            @vn1
            @f4h
            @Deprecated
            @xp7(replacement = "this.setForceSessionsForAudioAndVideoTracks(forceSessionsForAudioAndVideoTracks)")
            public a forceSessionsForAudioAndVideoTracks(boolean z) {
                return setForceSessionsForAudioAndVideoTracks(z);
            }

            @vn1
            public a setForceDefaultLicenseUri(boolean z) {
                this.f = z;
                return this;
            }

            @vn1
            public a setForceSessionsForAudioAndVideoTracks(boolean z) {
                setForcedSessionTrackTypes(z ? qk7.of(2, 1) : qk7.of());
                return this;
            }

            @vn1
            public a setForcedSessionTrackTypes(List<Integer> list) {
                this.g = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setKeySetId(@l1b byte[] bArr) {
                this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            @vn1
            public a setLicenseRequestHeaders(Map<String, String> map) {
                this.c = uk7.copyOf((Map) map);
                return this;
            }

            @vn1
            public a setLicenseUri(@l1b Uri uri) {
                this.b = uri;
                return this;
            }

            @vn1
            public a setMultiSession(boolean z) {
                this.d = z;
                return this;
            }

            @vn1
            public a setPlayClearContentWithoutKey(boolean z) {
                this.e = z;
                return this;
            }

            @vn1
            public a setScheme(UUID uuid) {
                this.a = uuid;
                return this;
            }

            @vn1
            public a setLicenseUri(@l1b String str) {
                this.b = str == null ? null : Uri.parse(str);
                return this;
            }

            public a(UUID uuid) {
                this();
                this.a = uuid;
            }

            @Deprecated
            private a() {
                this.c = uk7.of();
                this.e = true;
                this.g = qk7.of();
            }

            private a(f fVar) {
                this.a = fVar.a;
                this.b = fVar.c;
                this.c = fVar.e;
                this.d = fVar.f;
                this.e = fVar.g;
                this.f = fVar.h;
                this.g = fVar.j;
                this.h = fVar.k;
            }
        }

        @f4h
        public static f fromBundle(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) r80.checkNotNull(bundle.getString(l)));
            Uri uri = (Uri) bundle.getParcelable(m);
            uk7<String, String> uk7VarBundleToStringImmutableMap = xf1.bundleToStringImmutableMap(xf1.getBundleWithDefault(bundle, n, Bundle.EMPTY));
            boolean z = bundle.getBoolean(o, false);
            boolean z2 = bundle.getBoolean(p, false);
            boolean z3 = bundle.getBoolean(q, false);
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) xf1.getIntegerArrayListWithDefault(bundle, r, new ArrayList()));
            return new a(uuidFromString).setLicenseUri(uri).setLicenseRequestHeaders(uk7VarBundleToStringImmutableMap).setMultiSession(z).setForceDefaultLicenseUri(z3).setPlayClearContentWithoutKey(z2).setForcedSessionTrackTypes(qk7VarCopyOf).setKeySetId(bundle.getByteArray(s)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.a.equals(fVar.a) && Objects.equals(this.c, fVar.c) && Objects.equals(this.e, fVar.e) && this.f == fVar.f && this.h == fVar.h && this.g == fVar.g && this.j.equals(fVar.j) && Arrays.equals(this.k, fVar.k);
        }

        @l1b
        public byte[] getKeySetId() {
            byte[] bArr = this.k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Uri uri = this.c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + (this.f ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + this.j.hashCode()) * 31) + Arrays.hashCode(this.k);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(l, this.a.toString());
            Uri uri = this.c;
            if (uri != null) {
                bundle.putParcelable(m, uri);
            }
            if (!this.e.isEmpty()) {
                bundle.putBundle(n, xf1.stringMapToBundle(this.e));
            }
            boolean z = this.f;
            if (z) {
                bundle.putBoolean(o, z);
            }
            boolean z2 = this.g;
            if (z2) {
                bundle.putBoolean(p, z2);
            }
            boolean z3 = this.h;
            if (z3) {
                bundle.putBoolean(q, z3);
            }
            if (!this.j.isEmpty()) {
                bundle.putIntegerArrayList(r, new ArrayList<>(this.j));
            }
            byte[] bArr = this.k;
            if (bArr != null) {
                bundle.putByteArray(s, bArr);
            }
            return bundle;
        }

        private f(a aVar) {
            r80.checkState((aVar.f && aVar.b == null) ? false : true);
            UUID uuid = (UUID) r80.checkNotNull(aVar.a);
            this.a = uuid;
            this.b = uuid;
            this.c = aVar.b;
            this.d = aVar.c;
            this.e = aVar.c;
            this.f = aVar.d;
            this.h = aVar.f;
            this.g = aVar.e;
            this.i = aVar.g;
            this.j = aVar.g;
            this.k = aVar.h != null ? Arrays.copyOf(aVar.h, aVar.h.length) : null;
        }
    }

    public static final class g {
        public static final g f = new a().build();
        public static final String g = x8h.intToStringMaxRadix(0);
        public static final String h = x8h.intToStringMaxRadix(1);
        public static final String i = x8h.intToStringMaxRadix(2);
        public static final String j = x8h.intToStringMaxRadix(3);
        public static final String k = x8h.intToStringMaxRadix(4);
        public final long a;
        public final long b;
        public final long c;
        public final float d;
        public final float e;

        public static final class a {
            public long a;
            public long b;
            public long c;
            public float d;
            public float e;

            public g build() {
                return new g(this);
            }

            @vn1
            public a setMaxOffsetMs(long j) {
                this.c = j;
                return this;
            }

            @vn1
            public a setMaxPlaybackSpeed(float f) {
                this.e = f;
                return this;
            }

            @vn1
            public a setMinOffsetMs(long j) {
                this.b = j;
                return this;
            }

            @vn1
            public a setMinPlaybackSpeed(float f) {
                this.d = f;
                return this;
            }

            @vn1
            public a setTargetOffsetMs(long j) {
                this.a = j;
                return this;
            }

            public a() {
                this.a = ij1.b;
                this.b = ij1.b;
                this.c = ij1.b;
                this.d = -3.4028235E38f;
                this.e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.a = gVar.a;
                this.b = gVar.b;
                this.c = gVar.c;
                this.d = gVar.d;
                this.e = gVar.e;
            }
        }

        @f4h
        public static g fromBundle(Bundle bundle) {
            a aVar = new a();
            String str = g;
            g gVar = f;
            return aVar.setTargetOffsetMs(bundle.getLong(str, gVar.a)).setMinOffsetMs(bundle.getLong(h, gVar.b)).setMaxOffsetMs(bundle.getLong(i, gVar.c)).setMinPlaybackSpeed(bundle.getFloat(j, gVar.d)).setMaxPlaybackSpeed(bundle.getFloat(k, gVar.e)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e;
        }

        public int hashCode() {
            long j2 = this.a;
            long j3 = this.b;
            int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.c;
            int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
            float f2 = this.d;
            int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.e;
            return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j2 = this.a;
            g gVar = f;
            if (j2 != gVar.a) {
                bundle.putLong(g, j2);
            }
            long j3 = this.b;
            if (j3 != gVar.b) {
                bundle.putLong(h, j3);
            }
            long j4 = this.c;
            if (j4 != gVar.c) {
                bundle.putLong(i, j4);
            }
            float f2 = this.d;
            if (f2 != gVar.d) {
                bundle.putFloat(j, f2);
            }
            float f3 = this.e;
            if (f3 != gVar.e) {
                bundle.putFloat(k, f3);
            }
            return bundle;
        }

        private g(a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e);
        }

        @f4h
        @Deprecated
        public g(long j2, long j3, long j4, float f2, float f3) {
            this.a = j2;
            this.b = j3;
            this.c = j4;
            this.d = f2;
            this.e = f3;
        }
    }

    public static final class h {
        public static final String k = x8h.intToStringMaxRadix(0);
        public static final String l = x8h.intToStringMaxRadix(1);
        public static final String m = x8h.intToStringMaxRadix(2);
        public static final String n = x8h.intToStringMaxRadix(3);
        public static final String o = x8h.intToStringMaxRadix(4);
        public static final String p = x8h.intToStringMaxRadix(5);
        public static final String q = x8h.intToStringMaxRadix(6);
        public static final String r = x8h.intToStringMaxRadix(7);
        public final Uri a;

        @l1b
        public final String b;

        @l1b
        public final f c;

        @l1b
        public final b d;

        @f4h
        public final List<StreamKey> e;

        @l1b
        @f4h
        public final String f;
        public final qk7<k> g;

        @f4h
        @Deprecated
        public final List<j> h;

        @l1b
        public final Object i;

        @f4h
        public final long j;

        @f4h
        public static h fromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(m);
            f fVarFromBundle = bundle2 == null ? null : f.fromBundle(bundle2);
            Bundle bundle3 = bundle.getBundle(n);
            b bVarFromBundle = bundle3 != null ? b.fromBundle(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(o);
            qk7 qk7VarOf = parcelableArrayList == null ? qk7.of() : xf1.fromBundleList(new bn6() { // from class: k1a
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return StreamKey.fromBundle((Bundle) obj);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(q);
            return new h((Uri) r80.checkNotNull((Uri) bundle.getParcelable(k)), bundle.getString(l), fVarFromBundle, bVarFromBundle, qk7VarOf, bundle.getString(p), parcelableArrayList2 == null ? qk7.of() : xf1.fromBundleList(new bn6() { // from class: l1a
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return h1a.k.fromBundle((Bundle) obj);
                }
            }, parcelableArrayList2), null, bundle.getLong(r, ij1.b));
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.a.equals(hVar.a) && Objects.equals(this.b, hVar.b) && Objects.equals(this.c, hVar.c) && Objects.equals(this.d, hVar.d) && this.e.equals(hVar.e) && Objects.equals(this.f, hVar.f) && this.g.equals(hVar.g) && Objects.equals(this.i, hVar.i) && this.j == hVar.j;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.e.hashCode()) * 31;
            String str2 = this.f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.g.hashCode()) * 31;
            Object obj = this.i;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.j);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(k, this.a);
            String str = this.b;
            if (str != null) {
                bundle.putString(l, str);
            }
            f fVar = this.c;
            if (fVar != null) {
                bundle.putBundle(m, fVar.toBundle());
            }
            b bVar = this.d;
            if (bVar != null) {
                bundle.putBundle(n, bVar.toBundle());
            }
            if (!this.e.isEmpty()) {
                bundle.putParcelableArrayList(o, xf1.toBundleArrayList(this.e, new bn6() { // from class: i1a
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return ((StreamKey) obj).toBundle();
                    }
                }));
            }
            String str2 = this.f;
            if (str2 != null) {
                bundle.putString(p, str2);
            }
            if (!this.g.isEmpty()) {
                bundle.putParcelableArrayList(q, xf1.toBundleArrayList(this.g, new bn6() { // from class: j1a
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return ((h1a.k) obj).toBundle();
                    }
                }));
            }
            long j = this.j;
            if (j != ij1.b) {
                bundle.putLong(r, j);
            }
            return bundle;
        }

        private h(Uri uri, @l1b String str, @l1b f fVar, @l1b b bVar, List<StreamKey> list, @l1b String str2, qk7<k> qk7Var, @l1b Object obj, long j) {
            this.a = uri;
            this.b = hfa.normalizeMimeType(str);
            this.c = fVar;
            this.d = bVar;
            this.e = list;
            this.f = str2;
            this.g = qk7Var;
            qk7.a aVarBuilder = qk7.builder();
            for (int i = 0; i < qk7Var.size(); i++) {
                aVarBuilder.add(qk7Var.get(i).buildUpon().buildSubtitle());
            }
            this.h = aVarBuilder.build();
            this.i = obj;
            this.j = j;
        }
    }

    public static final class i {
        public static final i d = new a().build();
        public static final String e = x8h.intToStringMaxRadix(0);
        public static final String f = x8h.intToStringMaxRadix(1);
        public static final String g = x8h.intToStringMaxRadix(2);

        @l1b
        public final Uri a;

        @l1b
        public final String b;

        @l1b
        public final Bundle c;

        public static final class a {

            @l1b
            public Uri a;

            @l1b
            public String b;

            @l1b
            public Bundle c;

            public i build() {
                return new i(this);
            }

            @vn1
            public a setExtras(@l1b Bundle bundle) {
                this.c = bundle;
                return this;
            }

            @vn1
            public a setMediaUri(@l1b Uri uri) {
                this.a = uri;
                return this;
            }

            @vn1
            public a setSearchQuery(@l1b String str) {
                this.b = str;
                return this;
            }

            public a() {
            }

            private a(i iVar) {
                this.a = iVar.a;
                this.b = iVar.b;
                this.c = iVar.c;
            }
        }

        @f4h
        public static i fromBundle(Bundle bundle) {
            return new a().setMediaUri((Uri) bundle.getParcelable(e)).setSearchQuery(bundle.getString(f)).setExtras(bundle.getBundle(g)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.a, iVar.a) && Objects.equals(this.b, iVar.b)) {
                if ((this.c == null) == (iVar.c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            Uri uri = this.a;
            if (uri != null) {
                bundle.putParcelable(e, uri);
            }
            String str = this.b;
            if (str != null) {
                bundle.putString(f, str);
            }
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle.putBundle(g, bundle2);
            }
            return bundle;
        }

        private i(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    @f4h
    @Deprecated
    public static final class j extends k {
        @f4h
        @Deprecated
        public j(Uri uri, String str, @l1b String str2) {
            this(uri, str, str2, 0);
        }

        @f4h
        @Deprecated
        public j(Uri uri, String str, @l1b String str2, int i) {
            this(uri, str, str2, i, 0, null);
        }

        @f4h
        @Deprecated
        public j(Uri uri, String str, @l1b String str2, int i, int i2, @l1b String str3) {
            super(uri, str, str2, i, i2, str3, null);
        }

        private j(k.a aVar) {
            super(aVar);
        }
    }

    @f4h
    public static h1a fromBundle(Bundle bundle) {
        String str = (String) r80.checkNotNull(bundle.getString(k, ""));
        Bundle bundle2 = bundle.getBundle(l);
        g gVarFromBundle = bundle2 == null ? g.f : g.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(m);
        q1a q1aVarFromBundle = bundle3 == null ? q1a.X0 : q1a.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(n);
        e eVarFromBundle = bundle4 == null ? e.r : d.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(o);
        i iVarFromBundle = bundle5 == null ? i.d : i.fromBundle(bundle5);
        Bundle bundle6 = bundle.getBundle(p);
        return new h1a(str, eVarFromBundle, bundle6 == null ? null : h.fromBundle(bundle6), gVarFromBundle, q1aVarFromBundle, iVarFromBundle);
    }

    public static h1a fromUri(String str) {
        return new c().setUri(str).build();
    }

    @f4h
    private Bundle toBundle(boolean z) {
        h hVar;
        Bundle bundle = new Bundle();
        if (!this.a.equals("")) {
            bundle.putString(k, this.a);
        }
        if (!this.d.equals(g.f)) {
            bundle.putBundle(l, this.d.toBundle());
        }
        if (!this.e.equals(q1a.X0)) {
            bundle.putBundle(m, this.e.toBundle());
        }
        if (!this.f.equals(d.i)) {
            bundle.putBundle(n, this.f.toBundle());
        }
        if (!this.h.equals(i.d)) {
            bundle.putBundle(o, this.h.toBundle());
        }
        if (z && (hVar = this.b) != null) {
            bundle.putBundle(p, hVar.toBundle());
        }
        return bundle;
    }

    public c buildUpon() {
        return new c();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1a)) {
            return false;
        }
        h1a h1aVar = (h1a) obj;
        return Objects.equals(this.a, h1aVar.a) && this.f.equals(h1aVar.f) && Objects.equals(this.b, h1aVar.b) && Objects.equals(this.d, h1aVar.d) && Objects.equals(this.e, h1aVar.e) && Objects.equals(this.h, h1aVar.h);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        h hVar = this.b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31) + this.e.hashCode()) * 31) + this.h.hashCode();
    }

    @f4h
    public Bundle toBundleIncludeLocalConfiguration() {
        return toBundle(true);
    }

    public static class k {
        public static final String h = x8h.intToStringMaxRadix(0);
        public static final String i = x8h.intToStringMaxRadix(1);
        public static final String j = x8h.intToStringMaxRadix(2);
        public static final String k = x8h.intToStringMaxRadix(3);
        public static final String l = x8h.intToStringMaxRadix(4);
        public static final String m = x8h.intToStringMaxRadix(5);
        public static final String n = x8h.intToStringMaxRadix(6);
        public final Uri a;

        @l1b
        public final String b;

        @l1b
        public final String c;
        public final int d;
        public final int e;

        @l1b
        public final String f;

        @l1b
        public final String g;

        public static final class a {
            public Uri a;

            @l1b
            public String b;

            @l1b
            public String c;
            public int d;
            public int e;

            @l1b
            public String f;

            @l1b
            public String g;

            /* JADX INFO: Access modifiers changed from: private */
            public j buildSubtitle() {
                return new j(this);
            }

            public k build() {
                return new k(this);
            }

            @vn1
            public a setId(@l1b String str) {
                this.g = str;
                return this;
            }

            @vn1
            public a setLabel(@l1b String str) {
                this.f = str;
                return this;
            }

            @vn1
            public a setLanguage(@l1b String str) {
                this.c = str;
                return this;
            }

            @vn1
            public a setMimeType(@l1b String str) {
                this.b = hfa.normalizeMimeType(str);
                return this;
            }

            @vn1
            public a setRoleFlags(int i) {
                this.e = i;
                return this;
            }

            @vn1
            public a setSelectionFlags(int i) {
                this.d = i;
                return this;
            }

            @vn1
            public a setUri(Uri uri) {
                this.a = uri;
                return this;
            }

            public a(Uri uri) {
                this.a = uri;
            }

            private a(k kVar) {
                this.a = kVar.a;
                this.b = kVar.b;
                this.c = kVar.c;
                this.d = kVar.d;
                this.e = kVar.e;
                this.f = kVar.f;
                this.g = kVar.g;
            }
        }

        @f4h
        public static k fromBundle(Bundle bundle) {
            Uri uri = (Uri) r80.checkNotNull((Uri) bundle.getParcelable(h));
            String string = bundle.getString(i);
            String string2 = bundle.getString(j);
            int i2 = bundle.getInt(k, 0);
            int i3 = bundle.getInt(l, 0);
            String string3 = bundle.getString(m);
            return new a(uri).setMimeType(string).setLanguage(string2).setSelectionFlags(i2).setRoleFlags(i3).setLabel(string3).setId(bundle.getString(n)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.a.equals(kVar.a) && Objects.equals(this.b, kVar.b) && Objects.equals(this.c, kVar.c) && this.d == kVar.d && this.e == kVar.e && Objects.equals(this.f, kVar.f) && Objects.equals(this.g, kVar.g);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
            String str3 = this.f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(h, this.a);
            String str = this.b;
            if (str != null) {
                bundle.putString(i, str);
            }
            String str2 = this.c;
            if (str2 != null) {
                bundle.putString(j, str2);
            }
            int i2 = this.d;
            if (i2 != 0) {
                bundle.putInt(k, i2);
            }
            int i3 = this.e;
            if (i3 != 0) {
                bundle.putInt(l, i3);
            }
            String str3 = this.f;
            if (str3 != null) {
                bundle.putString(m, str3);
            }
            String str4 = this.g;
            if (str4 != null) {
                bundle.putString(n, str4);
            }
            return bundle;
        }

        private k(Uri uri, String str, @l1b String str2, int i2, int i3, @l1b String str3, @l1b String str4) {
            this.a = uri;
            this.b = hfa.normalizeMimeType(str);
            this.c = str2;
            this.d = i2;
            this.e = i3;
            this.f = str3;
            this.g = str4;
        }

        private k(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    private h1a(String str, e eVar, @l1b h hVar, g gVar, q1a q1aVar, i iVar) {
        this.a = str;
        this.b = hVar;
        this.c = hVar;
        this.d = gVar;
        this.e = q1aVar;
        this.f = eVar;
        this.g = eVar;
        this.h = iVar;
    }

    public static h1a fromUri(Uri uri) {
        return new c().setUri(uri).build();
    }

    @f4h
    public Bundle toBundle() {
        return toBundle(false);
    }
}
