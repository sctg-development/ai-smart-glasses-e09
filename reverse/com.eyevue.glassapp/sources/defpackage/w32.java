package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class w32 {
    public static final String f = "d";
    public static final String g = "h";
    public static final String h = "s";
    public static final String i = "v";
    public static final String j = "l";
    public static final String k = "i";
    public static final String l = "a";
    public static final String m = "v";
    public static final String n = "av";
    public static final String o = "m";
    public static final g78 p = g78.on(",");
    public final b a;
    public final c b;
    public final d c;
    public final e d;
    public final int e;

    public static final class b {
        public final int a;
        public final int b;
        public final long c;

        @l1b
        public final String d;
        public final qk7<String> e;

        public static final class a {

            @l1b
            public String d;
            public int a = ij1.f;
            public int b = ij1.f;
            public long c = ij1.b;
            public qk7<String> e = qk7.of();

            public b build() {
                return new b(this);
            }

            @vn1
            public a setBitrateKbps(int i) {
                r80.checkArgument(i >= 0 || i == -2147483647);
                this.a = i;
                return this;
            }

            @vn1
            public a setCustomDataList(List<String> list) {
                this.e = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setObjectDurationMs(long j) {
                r80.checkArgument(j >= 0 || j == ij1.b);
                this.c = j;
                return this;
            }

            @vn1
            public a setObjectType(@l1b String str) {
                this.d = str;
                return this;
            }

            @vn1
            public a setTopBitrateKbps(int i) {
                r80.checkArgument(i >= 0 || i == -2147483647);
                this.b = i;
                return this;
            }
        }

        public void populateCmcdDataMap(n60<String, String> n60Var) {
            ArrayList arrayList = new ArrayList();
            if (this.a != -2147483647) {
                arrayList.add("br=" + this.a);
            }
            if (this.b != -2147483647) {
                arrayList.add("tb=" + this.b);
            }
            if (this.c != ij1.b) {
                arrayList.add("d=" + this.c);
            }
            if (!TextUtils.isEmpty(this.d)) {
                arrayList.add("ot=" + this.d);
            }
            arrayList.addAll(this.e);
            if (arrayList.isEmpty()) {
                return;
            }
            n60Var.putAll(u32.f, arrayList);
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    public static final class c {
        public final long a;
        public final long b;
        public final long c;
        public final boolean d;

        @l1b
        public final String e;

        @l1b
        public final String f;
        public final qk7<String> g;

        public static final class a {
            public boolean d;

            @l1b
            public String e;

            @l1b
            public String f;
            public long a = ij1.b;
            public long b = -2147483647L;
            public long c = ij1.b;
            public qk7<String> g = qk7.of();

            public c build() {
                return new c(this);
            }

            @vn1
            public a setBufferLengthMs(long j) {
                if (j == ij1.b) {
                    this.a = j;
                } else {
                    if (j < 0) {
                        throw new IllegalArgumentException();
                    }
                    this.a = ((j + 50) / 100) * 100;
                }
                return this;
            }

            @vn1
            public a setCustomDataList(List<String> list) {
                this.g = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setDeadlineMs(long j) {
                if (j == ij1.b) {
                    this.c = j;
                } else {
                    if (j < 0) {
                        throw new IllegalArgumentException();
                    }
                    this.c = ((j + 50) / 100) * 100;
                }
                return this;
            }

            @vn1
            public a setMeasuredThroughputInKbps(long j) {
                if (j == -2147483647L) {
                    this.b = j;
                } else {
                    if (j < 0) {
                        throw new IllegalArgumentException();
                    }
                    this.b = ((j + 50) / 100) * 100;
                }
                return this;
            }

            @vn1
            public a setNextObjectRequest(@l1b String str) {
                this.e = str == null ? null : Uri.encode(str);
                return this;
            }

            @vn1
            public a setNextRangeRequest(@l1b String str) {
                this.f = str;
                return this;
            }

            @vn1
            public a setStartup(boolean z) {
                this.d = z;
                return this;
            }
        }

        public void populateCmcdDataMap(n60<String, String> n60Var) {
            ArrayList arrayList = new ArrayList();
            if (this.a != ij1.b) {
                arrayList.add("bl=" + this.a);
            }
            if (this.b != -2147483647L) {
                arrayList.add("mtp=" + this.b);
            }
            if (this.c != ij1.b) {
                arrayList.add("dl=" + this.c);
            }
            if (this.d) {
                arrayList.add(u32.z);
            }
            if (!TextUtils.isEmpty(this.e)) {
                arrayList.add(x8h.formatInvariant("%s=\"%s\"", u32.A, this.e));
            }
            if (!TextUtils.isEmpty(this.f)) {
                arrayList.add(x8h.formatInvariant("%s=\"%s\"", u32.B, this.f));
            }
            arrayList.addAll(this.g);
            if (arrayList.isEmpty()) {
                return;
            }
            n60Var.putAll(u32.g, arrayList);
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    public static final class d {
        public static final int g = 1;

        @l1b
        public final String a;

        @l1b
        public final String b;

        @l1b
        public final String c;

        @l1b
        public final String d;
        public final float e;
        public final qk7<String> f;

        public static final class a {

            @l1b
            public String a;

            @l1b
            public String b;

            @l1b
            public String c;

            @l1b
            public String d;
            public float e = -3.4028235E38f;
            public qk7<String> f = qk7.of();

            public d build() {
                return new d(this);
            }

            @vn1
            public a setContentId(@l1b String str) {
                r80.checkArgument(str == null || str.length() <= 64);
                this.a = str;
                return this;
            }

            @vn1
            public a setCustomDataList(List<String> list) {
                this.f = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setPlaybackRate(float f) {
                r80.checkArgument(f > 0.0f || f == -3.4028235E38f);
                this.e = f;
                return this;
            }

            @vn1
            public a setSessionId(@l1b String str) {
                r80.checkArgument(str == null || str.length() <= 64);
                this.b = str;
                return this;
            }

            @vn1
            public a setStreamType(@l1b String str) {
                this.d = str;
                return this;
            }

            @vn1
            public a setStreamingFormat(@l1b String str) {
                this.c = str;
                return this;
            }
        }

        public void populateCmcdDataMap(n60<String, String> n60Var) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.a)) {
                arrayList.add(x8h.formatInvariant("%s=\"%s\"", u32.m, this.a));
            }
            if (!TextUtils.isEmpty(this.b)) {
                arrayList.add(x8h.formatInvariant("%s=\"%s\"", u32.n, this.b));
            }
            if (!TextUtils.isEmpty(this.c)) {
                arrayList.add("sf=" + this.c);
            }
            if (!TextUtils.isEmpty(this.d)) {
                arrayList.add("st=" + this.d);
            }
            float f = this.e;
            if (f != -3.4028235E38f && f != 1.0f) {
                arrayList.add(x8h.formatInvariant("%s=%.2f", u32.y, Float.valueOf(f)));
            }
            arrayList.addAll(this.f);
            if (arrayList.isEmpty()) {
                return;
            }
            n60Var.putAll(u32.h, arrayList);
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
        }
    }

    public static final class e {
        public final int a;
        public final boolean b;
        public final qk7<String> c;

        public static final class a {
            public boolean b;
            public int a = ij1.f;
            public qk7<String> c = qk7.of();

            public e build() {
                return new e(this);
            }

            @vn1
            public a setBufferStarvation(boolean z) {
                this.b = z;
                return this;
            }

            @vn1
            public a setCustomDataList(List<String> list) {
                this.c = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setMaximumRequestedThroughputKbps(int i) {
                r80.checkArgument(i >= 0 || i == -2147483647);
                if (i != -2147483647) {
                    i = ((i + 50) / 100) * 100;
                }
                this.a = i;
                return this;
            }
        }

        public void populateCmcdDataMap(n60<String, String> n60Var) {
            ArrayList arrayList = new ArrayList();
            if (this.a != -2147483647) {
                arrayList.add("rtp=" + this.a);
            }
            if (this.b) {
                arrayList.add(u32.w);
            }
            arrayList.addAll(this.c);
            if (arrayList.isEmpty()) {
                return;
            }
            n60Var.putAll(u32.i, arrayList);
        }

        private e(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    public static final class f {
        public static final Pattern m = Pattern.compile(".*-.*");
        public final u32 a;
        public final String b;

        @l1b
        public l45 c;

        @l1b
        public Boolean f;
        public boolean g;
        public boolean h;

        @l1b
        public String j;

        @l1b
        public String k;

        @l1b
        public String l;
        public long d = ij1.b;
        public float e = -3.4028235E38f;
        public long i = ij1.b;

        public f(u32 u32Var, String str) {
            this.a = u32Var;
            this.b = str;
        }

        @l1b
        private static String getObjectTypeFromFormat(androidx.media3.common.a aVar) {
            String audioMediaMimeType = hfa.getAudioMediaMimeType(aVar.k);
            String videoMediaMimeType = hfa.getVideoMediaMimeType(aVar.k);
            if (audioMediaMimeType != null && videoMediaMimeType != null) {
                return w32.n;
            }
            int trackType = hfa.getTrackType(aVar.o);
            if (trackType == -1) {
                trackType = hfa.getTrackType(aVar.n);
            }
            if (trackType == 1) {
                return "a";
            }
            if (trackType == 2) {
                return "v";
            }
            return null;
        }

        private static boolean isManifestObjectType(@l1b String str) {
            return Objects.equals(str, "m");
        }

        private static boolean isMediaObjectType(@l1b String str) {
            return Objects.equals(str, "a") || Objects.equals(str, "v") || Objects.equals(str, w32.n);
        }

        private void validateCustomDataListFormat(List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                r80.checkState(m.matcher(x8h.split(it.next(), "=")[0]).matches());
            }
        }

        public w32 createCmcdData() {
            int iCeilDivide;
            int requestedMaximumThroughputKbps;
            int iCeilDivide2;
            boolean zIsManifestObjectType = isManifestObjectType(this.j);
            if (!zIsManifestObjectType) {
                r80.checkStateNotNull(this.c, "Track selection must be set");
            }
            if (this.j == null) {
                this.j = getObjectTypeFromFormat(((l45) r80.checkNotNull(this.c)).getSelectedFormat());
            }
            boolean zIsMediaObjectType = isMediaObjectType(this.j);
            if (zIsMediaObjectType) {
                r80.checkState(this.d != ij1.b, "Buffered duration must be set");
                r80.checkState(this.i != ij1.b, "Chunk duration must be set");
            }
            sk7<String, String> customData = this.a.c.getCustomData();
            i3h<String> it = customData.keySet().iterator();
            while (it.hasNext()) {
                validateCustomDataListFormat(customData.get(it.next()));
            }
            long jCeilDivide = -2147483647L;
            if (zIsManifestObjectType) {
                iCeilDivide = ij1.f;
                requestedMaximumThroughputKbps = -2147483647;
                iCeilDivide2 = -2147483647;
            } else {
                l45 l45Var = (l45) r80.checkNotNull(this.c);
                int iMax = l45Var.getSelectedFormat().j;
                iCeilDivide = x8h.ceilDivide(iMax, 1000);
                lgg trackGroup = l45Var.getTrackGroup();
                for (int i = 0; i < trackGroup.a; i++) {
                    iMax = Math.max(iMax, trackGroup.getFormat(i).j);
                }
                iCeilDivide2 = x8h.ceilDivide(iMax, 1000);
                jCeilDivide = l45Var.getLatestBitrateEstimate() != -2147483647L ? x8h.ceilDivide(l45Var.getLatestBitrateEstimate(), 1000L) : -2147483647L;
                requestedMaximumThroughputKbps = this.a.c.getRequestedMaximumThroughputKbps(iCeilDivide);
            }
            b.a aVar = new b.a();
            if (this.a.isBitrateLoggingAllowed()) {
                aVar.setBitrateKbps(iCeilDivide);
            }
            if (this.a.isTopBitrateLoggingAllowed()) {
                aVar.setTopBitrateKbps(iCeilDivide2);
            }
            if (zIsMediaObjectType && this.a.isObjectDurationLoggingAllowed()) {
                aVar.setObjectDurationMs(x8h.usToMs(this.i));
            }
            if (this.a.isObjectTypeLoggingAllowed()) {
                aVar.setObjectType(this.j);
            }
            if (customData.containsKey(u32.f)) {
                aVar.setCustomDataList(customData.get(u32.f));
            }
            c.a aVar2 = new c.a();
            if (zIsMediaObjectType) {
                if (this.a.isBufferLengthLoggingAllowed()) {
                    aVar2.setBufferLengthMs(x8h.usToMs(this.d));
                }
                if (this.a.isDeadlineLoggingAllowed()) {
                    aVar2.setDeadlineMs(x8h.usToMs((long) (this.d / this.e)));
                }
            }
            if (this.a.isMeasuredThroughputLoggingAllowed()) {
                aVar2.setMeasuredThroughputInKbps(jCeilDivide);
            }
            if (this.a.isStartupLoggingAllowed()) {
                aVar2.setStartup(this.g || this.h);
            }
            if (this.a.isNextObjectRequestLoggingAllowed()) {
                aVar2.setNextObjectRequest(this.k);
            }
            if (this.a.isNextRangeRequestLoggingAllowed()) {
                aVar2.setNextRangeRequest(this.l);
            }
            if (customData.containsKey(u32.g)) {
                aVar2.setCustomDataList(customData.get(u32.g));
            }
            d.a aVar3 = new d.a();
            if (this.a.isContentIdLoggingAllowed()) {
                aVar3.setContentId(this.a.b);
            }
            if (this.a.isSessionIdLoggingAllowed()) {
                aVar3.setSessionId(this.a.a);
            }
            if (this.a.isStreamingFormatLoggingAllowed()) {
                aVar3.setStreamingFormat(this.b);
            }
            if (this.f != null && this.a.isStreamTypeLoggingAllowed()) {
                aVar3.setStreamType(((Boolean) r80.checkNotNull(this.f)).booleanValue() ? w32.j : "v");
            }
            if (this.a.isPlaybackRateLoggingAllowed()) {
                aVar3.setPlaybackRate(this.e);
            }
            if (customData.containsKey(u32.h)) {
                aVar3.setCustomDataList(customData.get(u32.h));
            }
            e.a aVar4 = new e.a();
            if (this.a.isMaximumRequestThroughputLoggingAllowed()) {
                aVar4.setMaximumRequestedThroughputKbps(requestedMaximumThroughputKbps);
            }
            if (this.a.isBufferStarvationLoggingAllowed()) {
                aVar4.setBufferStarvation(this.g);
            }
            if (customData.containsKey(u32.i)) {
                aVar4.setCustomDataList(customData.get(u32.i));
            }
            return new w32(aVar.build(), aVar2.build(), aVar3.build(), aVar4.build(), this.a.d);
        }

        @vn1
        public f setBufferedDurationUs(long j) {
            r80.checkArgument(j >= 0);
            this.d = j;
            return this;
        }

        @vn1
        public f setChunkDurationUs(long j) {
            r80.checkArgument(j >= 0);
            this.i = j;
            return this;
        }

        @vn1
        public f setDidRebuffer(boolean z) {
            this.g = z;
            return this;
        }

        @vn1
        public f setIsBufferEmpty(boolean z) {
            this.h = z;
            return this;
        }

        @vn1
        public f setIsLive(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }

        @vn1
        public f setNextObjectRequest(@l1b String str) {
            this.k = str;
            return this;
        }

        @vn1
        public f setNextRangeRequest(@l1b String str) {
            this.l = str;
            return this;
        }

        @vn1
        public f setObjectType(@l1b String str) {
            this.j = str;
            return this;
        }

        @vn1
        public f setPlaybackRate(float f) {
            r80.checkArgument(f == -3.4028235E38f || f > 0.0f);
            this.e = f;
            return this;
        }

        @vn1
        public f setTrackSelection(l45 l45Var) {
            this.c = l45Var;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    @vv1
    public static qg3 removeFromDataSpec(qg3 qg3Var) {
        if (qg3Var.a.getQueryParameter(u32.j) != null) {
            qg3Var = qg3Var.withUri(removeFromUri(qg3Var.a));
        }
        if (!qg3Var.e.containsKey(u32.f) && !qg3Var.e.containsKey(u32.g) && !qg3Var.e.containsKey(u32.i) && !qg3Var.e.containsKey(u32.h)) {
            return qg3Var;
        }
        uk7.d dVarBuilder = uk7.builder();
        for (Map.Entry<String, String> entry : qg3Var.e.entrySet()) {
            if (!entry.getKey().equals(u32.f) && !entry.getKey().equals(u32.g) && !entry.getKey().equals(u32.i) && !entry.getKey().equals(u32.h)) {
                dVarBuilder.put(entry);
            }
        }
        return qg3Var.withRequestHeaders(dVarBuilder.buildOrThrow());
    }

    @vv1
    public static Uri removeFromUri(Uri uri) {
        return uri.getQueryParameter(u32.j) != null ? k6h.removeQueryParameter(uri, u32.j) : uri;
    }

    @vv1
    public qg3 addToDataSpec(qg3 qg3Var) {
        n60<String, String> n60VarCreate = n60.create();
        this.a.populateCmcdDataMap(n60VarCreate);
        this.b.populateCmcdDataMap(n60VarCreate);
        this.c.populateCmcdDataMap(n60VarCreate);
        this.d.populateCmcdDataMap(n60VarCreate);
        if (this.e != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = n60VarCreate.asMap().values().iterator();
            while (it.hasNext()) {
                arrayList.addAll((Collection) it.next());
            }
            Collections.sort(arrayList);
            return qg3Var.buildUpon().setUri(qg3Var.a.buildUpon().appendQueryParameter(u32.j, p.join(arrayList)).build()).build();
        }
        uk7.d dVarBuilder = uk7.builder();
        for (String str : n60VarCreate.keySet()) {
            List list = n60VarCreate.get((Object) str);
            Collections.sort(list);
            dVarBuilder.put(str, p.join(list));
        }
        return qg3Var.withAdditionalHeaders(dVarBuilder.buildOrThrow());
    }

    private w32(b bVar, c cVar, d dVar, e eVar, int i2) {
        this.a = bVar;
        this.b = cVar;
        this.c = dVar;
        this.d = eVar;
        this.e = i2;
    }
}
