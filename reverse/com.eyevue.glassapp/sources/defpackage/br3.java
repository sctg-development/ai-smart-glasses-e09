package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class br3 implements z8a {
    public static final String q = "DMediaSourceFactory";
    public final b c;
    public hg3.a d;
    public xpf.a e;

    @l1b
    public q8a.a f;

    @l1b
    public b85 g;

    @l1b
    public qh.b h;

    @l1b
    public eh i;

    @l1b
    public ez8 j;
    public long k;
    public long l;
    public long m;
    public float n;
    public float o;
    public boolean p;

    @f4h
    @Deprecated
    public interface a extends qh.b {
    }

    public static final class b {
        public final u85 a;
        public hg3.a d;
        public xpf.a f;
        public int g;

        @l1b
        public u32.c h;

        @l1b
        public yj4 i;

        @l1b
        public ez8 j;
        public final Map<Integer, qqf<q8a.a>> b = new HashMap();
        public final Map<Integer, q8a.a> c = new HashMap();
        public boolean e = true;

        public b(u85 u85Var, xpf.a aVar) {
            this.a = u85Var;
            this.f = aVar;
        }

        private void ensureAllSuppliersAreLoaded() {
            maybeLoadSupplier(0);
            maybeLoadSupplier(1);
            maybeLoadSupplier(2);
            maybeLoadSupplier(3);
            maybeLoadSupplier(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q8a.a lambda$loadSupplier$4(hg3.a aVar) {
            return new dxc.b(aVar, this.a);
        }

        private qqf<q8a.a> loadSupplier(int i) throws ClassNotFoundException {
            qqf<q8a.a> qqfVar;
            qqf<q8a.a> qqfVar2;
            qqf<q8a.a> qqfVar3 = this.b.get(Integer.valueOf(i));
            if (qqfVar3 != null) {
                return qqfVar3;
            }
            final hg3.a aVar = (hg3.a) r80.checkNotNull(this.d);
            if (i == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(q8a.a.class);
                qqfVar = new qqf() { // from class: cr3
                    @Override // defpackage.qqf
                    public final Object get() {
                        return br3.c(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i != 1) {
                    if (i == 2) {
                        final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(q8a.a.class);
                        qqfVar = new qqf() { // from class: er3
                            @Override // defpackage.qqf
                            public final Object get() {
                                return br3.c(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(q8a.a.class);
                        qqfVar2 = new qqf() { // from class: fr3
                            @Override // defpackage.qqf
                            public final Object get() {
                                return br3.b(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i);
                        }
                        qqfVar2 = new qqf() { // from class: gr3
                            @Override // defpackage.qqf
                            public final Object get() {
                                return this.a.lambda$loadSupplier$4(aVar);
                            }
                        };
                    }
                    this.b.put(Integer.valueOf(i), qqfVar2);
                    return qqfVar2;
                }
                final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(q8a.a.class);
                qqfVar = new qqf() { // from class: dr3
                    @Override // defpackage.qqf
                    public final Object get() {
                        return br3.c(clsAsSubclass4, aVar);
                    }
                };
            }
            qqfVar2 = qqfVar;
            this.b.put(Integer.valueOf(i), qqfVar2);
            return qqfVar2;
        }

        @vn1
        @l1b
        private qqf<q8a.a> maybeLoadSupplier(int i) {
            try {
                return loadSupplier(i);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        public q8a.a getMediaSourceFactory(int i) throws ClassNotFoundException {
            q8a.a aVar = this.c.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar;
            }
            q8a.a aVar2 = loadSupplier(i).get();
            u32.c cVar = this.h;
            if (cVar != null) {
                aVar2.setCmcdConfigurationFactory(cVar);
            }
            yj4 yj4Var = this.i;
            if (yj4Var != null) {
                aVar2.setDrmSessionManagerProvider(yj4Var);
            }
            ez8 ez8Var = this.j;
            if (ez8Var != null) {
                aVar2.setLoadErrorHandlingPolicy(ez8Var);
            }
            aVar2.setSubtitleParserFactory(this.f);
            aVar2.experimentalParseSubtitlesDuringExtraction(this.e);
            aVar2.experimentalSetCodecsToParseWithinGopSampleDependencies(this.g);
            this.c.put(Integer.valueOf(i), aVar2);
            return aVar2;
        }

        public int[] getSupportedTypes() {
            ensureAllSuppliersAreLoaded();
            return y08.toArray(this.b.keySet());
        }

        public void setCmcdConfigurationFactory(u32.c cVar) {
            this.h = cVar;
            Iterator<q8a.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().setCmcdConfigurationFactory(cVar);
            }
        }

        public void setCodecsToParseWithinGopSampleDependencies(int i) {
            this.g = i;
            this.a.experimentalSetCodecsToParseWithinGopSampleDependencies(i);
        }

        public void setDataSourceFactory(hg3.a aVar) {
            if (aVar != this.d) {
                this.d = aVar;
                this.b.clear();
                this.c.clear();
            }
        }

        public void setDrmSessionManagerProvider(yj4 yj4Var) {
            this.i = yj4Var;
            Iterator<q8a.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().setDrmSessionManagerProvider(yj4Var);
            }
        }

        public void setJpegExtractorFlags(int i) {
            u85 u85Var = this.a;
            if (u85Var instanceof qp3) {
                ((qp3) u85Var).setJpegExtractorFlags(i);
            }
        }

        public void setLoadErrorHandlingPolicy(ez8 ez8Var) {
            this.j = ez8Var;
            Iterator<q8a.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().setLoadErrorHandlingPolicy(ez8Var);
            }
        }

        public void setParseSubtitlesDuringExtraction(boolean z) {
            this.e = z;
            this.a.experimentalSetTextTrackTranscodingEnabled(z);
            Iterator<q8a.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().experimentalParseSubtitlesDuringExtraction(z);
            }
        }

        public void setSubtitleParserFactory(xpf.a aVar) {
            this.f = aVar;
            this.a.setSubtitleParserFactory(aVar);
            Iterator<q8a.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().setSubtitleParserFactory(aVar);
            }
        }
    }

    public static final class c implements p85 {
        public final androidx.media3.common.a d;

        public c(androidx.media3.common.a aVar) {
            this.d = aVar;
        }

        @Override // defpackage.p85
        public void init(r85 r85Var) {
            rgg rggVarTrack = r85Var.track(0, 3);
            r85Var.seekMap(new lbe.b(ij1.b));
            r85Var.endTracks();
            rggVarTrack.format(this.d.buildUpon().setSampleMimeType(hfa.r0).setCodecs(this.d.o).build());
        }

        @Override // defpackage.p85
        public int read(q85 q85Var, jnc jncVar) throws IOException {
            return q85Var.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // defpackage.p85
        public void release() {
        }

        @Override // defpackage.p85
        public void seek(long j, long j2) {
        }

        @Override // defpackage.p85
        public boolean sniff(q85 q85Var) {
            return true;
        }
    }

    public br3(Context context) {
        this(new ro3.a(context));
    }

    public static /* synthetic */ q8a.a b(Class cls) {
        return newInstance(cls);
    }

    public static /* synthetic */ q8a.a c(Class cls, hg3.a aVar) {
        return newInstance(cls, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p85[] lambda$createMediaSource$0(androidx.media3.common.a aVar) {
        return new p85[]{this.e.supportsFormat(aVar) ? new spf(this.e.create(aVar), null) : new c(aVar)};
    }

    private static q8a maybeClipMediaSource(h1a h1aVar, q8a q8aVar) {
        h1a.d dVar = h1aVar.f;
        return (dVar.b == 0 && dVar.d == Long.MIN_VALUE && !dVar.f) ? q8aVar : new s22.b(q8aVar).setStartPositionUs(h1aVar.f.b).setEndPositionUs(h1aVar.f.d).setEnableInitialDiscontinuity(!h1aVar.f.g).setAllowDynamicClippingUpdates(h1aVar.f.e).setRelativeToDefaultPosition(h1aVar.f.f).setAllowUnseekableMedia(h1aVar.f.h).build();
    }

    private q8a maybeWrapWithAdsMediaSource(h1a h1aVar, q8a q8aVar) {
        r80.checkNotNull(h1aVar.b);
        h1a.b bVar = h1aVar.b.d;
        if (bVar == null) {
            return q8aVar;
        }
        qh.b bVar2 = this.h;
        eh ehVar = this.i;
        if (bVar2 == null || ehVar == null) {
            q49.w(q, "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return q8aVar;
        }
        qh adsLoader = bVar2.getAdsLoader(bVar);
        if (adsLoader == null) {
            q49.w(q, "Playing media without ads, as no AdsLoader was provided.");
            return q8aVar;
        }
        qg3 qg3Var = new qg3(bVar.a);
        Object obj = bVar.b;
        return new vh(q8aVar, qg3Var, obj != null ? obj : qk7.of((Uri) h1aVar.a, h1aVar.b.a, bVar.a), this, adsLoader, ehVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q8a.a newInstance(Class<? extends q8a.a> cls, hg3.a aVar) {
        try {
            return cls.getConstructor(hg3.a.class).newInstance(aVar);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @vn1
    public br3 clearLocalAdInsertionComponents() {
        this.h = null;
        this.i = null;
        return this;
    }

    @Override // q8a.a
    @f4h
    public q8a createMediaSource(h1a h1aVar) {
        r80.checkNotNull(h1aVar.b);
        String scheme = h1aVar.b.a.getScheme();
        if (scheme != null && scheme.equals(ij1.p)) {
            return ((q8a.a) r80.checkNotNull(this.f)).createMediaSource(h1aVar);
        }
        if (Objects.equals(h1aVar.b.b, hfa.U0)) {
            return new j85.b(x8h.msToUs(h1aVar.b.j), (b85) r80.checkNotNull(this.g)).createMediaSource(h1aVar);
        }
        h1a.h hVar = h1aVar.b;
        int iInferContentTypeForUriAndMimeType = x8h.inferContentTypeForUriAndMimeType(hVar.a, hVar.b);
        if (h1aVar.b.j != ij1.b) {
            this.c.setJpegExtractorFlags(1);
        }
        try {
            q8a.a mediaSourceFactory = this.c.getMediaSourceFactory(iInferContentTypeForUriAndMimeType);
            h1a.g.a aVarBuildUpon = h1aVar.d.buildUpon();
            if (h1aVar.d.a == ij1.b) {
                aVarBuildUpon.setTargetOffsetMs(this.k);
            }
            if (h1aVar.d.d == -3.4028235E38f) {
                aVarBuildUpon.setMinPlaybackSpeed(this.n);
            }
            if (h1aVar.d.e == -3.4028235E38f) {
                aVarBuildUpon.setMaxPlaybackSpeed(this.o);
            }
            if (h1aVar.d.b == ij1.b) {
                aVarBuildUpon.setMinOffsetMs(this.l);
            }
            if (h1aVar.d.c == ij1.b) {
                aVarBuildUpon.setMaxOffsetMs(this.m);
            }
            h1a.g gVarBuild = aVarBuildUpon.build();
            if (!gVarBuild.equals(h1aVar.d)) {
                h1aVar = h1aVar.buildUpon().setLiveConfiguration(gVarBuild).build();
            }
            q8a q8aVarCreateMediaSource = mediaSourceFactory.createMediaSource(h1aVar);
            qk7<h1a.k> qk7Var = ((h1a.h) x8h.castNonNull(h1aVar.b)).g;
            if (!qk7Var.isEmpty()) {
                q8a[] q8aVarArr = new q8a[qk7Var.size() + 1];
                q8aVarArr[0] = q8aVarCreateMediaSource;
                for (int i = 0; i < qk7Var.size(); i++) {
                    if (this.p) {
                        final androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setSampleMimeType(qk7Var.get(i).b).setLanguage(qk7Var.get(i).c).setSelectionFlags(qk7Var.get(i).d).setRoleFlags(qk7Var.get(i).e).setLabel(qk7Var.get(i).f).setId(qk7Var.get(i).g).build();
                        dxc.b bVar = new dxc.b(this.d, new u85() { // from class: ar3
                            @Override // defpackage.u85
                            public final p85[] createExtractors() {
                                return this.b.lambda$createMediaSource$0(aVarBuild);
                            }
                        });
                        if (this.e.supportsFormat(aVarBuild)) {
                            aVarBuild = aVarBuild.buildUpon().setSampleMimeType(hfa.T0).setCodecs(aVarBuild.o).setCueReplacementBehavior(this.e.getCueReplacementBehavior(aVarBuild)).build();
                        }
                        dxc.b bVarC = bVar.c(0, aVarBuild);
                        ez8 ez8Var = this.j;
                        if (ez8Var != null) {
                            bVarC.setLoadErrorHandlingPolicy(ez8Var);
                        }
                        q8aVarArr[i + 1] = bVarC.createMediaSource(h1a.fromUri(qk7Var.get(i).a.toString()));
                    } else {
                        g2f.b bVar2 = new g2f.b(this.d);
                        ez8 ez8Var2 = this.j;
                        if (ez8Var2 != null) {
                            bVar2.setLoadErrorHandlingPolicy(ez8Var2);
                        }
                        q8aVarArr[i + 1] = bVar2.createMediaSource(qk7Var.get(i), ij1.b);
                    }
                }
                q8aVarCreateMediaSource = new wba(q8aVarArr);
            }
            return maybeWrapWithAdsMediaSource(h1aVar, maybeClipMediaSource(h1aVar, q8aVarCreateMediaSource));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // q8a.a
    @f4h
    public int[] getSupportedTypes() {
        return this.c.getSupportedTypes();
    }

    @vn1
    @f4h
    @Deprecated
    public br3 setAdViewProvider(@l1b eh ehVar) {
        this.i = ehVar;
        return this;
    }

    @vn1
    @f4h
    @Deprecated
    public br3 setAdsLoaderProvider(@l1b qh.b bVar) {
        this.h = bVar;
        return this;
    }

    @vn1
    public br3 setDataSourceFactory(hg3.a aVar) {
        this.d = aVar;
        this.c.setDataSourceFactory(aVar);
        return this;
    }

    @vn1
    @f4h
    public br3 setExternalImageLoader(@l1b b85 b85Var) {
        this.g = b85Var;
        return this;
    }

    @vn1
    @f4h
    public br3 setLiveMaxOffsetMs(long j) {
        this.m = j;
        return this;
    }

    @vn1
    @f4h
    public br3 setLiveMaxSpeed(float f) {
        this.o = f;
        return this;
    }

    @vn1
    @f4h
    public br3 setLiveMinOffsetMs(long j) {
        this.l = j;
        return this;
    }

    @vn1
    @f4h
    public br3 setLiveMinSpeed(float f) {
        this.n = f;
        return this;
    }

    @vn1
    @f4h
    public br3 setLiveTargetOffsetMs(long j) {
        this.k = j;
        return this;
    }

    @vn1
    public br3 setLocalAdInsertionComponents(qh.b bVar, eh ehVar) {
        this.h = (qh.b) r80.checkNotNull(bVar);
        this.i = (eh) r80.checkNotNull(ehVar);
        return this;
    }

    @vn1
    public br3 setServerSideAdInsertionMediaSourceFactory(@l1b q8a.a aVar) {
        this.f = aVar;
        return this;
    }

    @f4h
    public br3(Context context, u85 u85Var) {
        this(new ro3.a(context), u85Var);
    }

    @Override // q8a.a
    @vn1
    @f4h
    @Deprecated
    public br3 experimentalParseSubtitlesDuringExtraction(boolean z) {
        this.p = z;
        this.c.setParseSubtitlesDuringExtraction(z);
        return this;
    }

    @Override // q8a.a
    @vn1
    @f4h
    public br3 experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        this.c.setCodecsToParseWithinGopSampleDependencies(i);
        return this;
    }

    @Override // q8a.a
    @vn1
    @f4h
    public br3 setCmcdConfigurationFactory(u32.c cVar) {
        this.c.setCmcdConfigurationFactory((u32.c) r80.checkNotNull(cVar));
        return this;
    }

    @Override // q8a.a
    @vn1
    @f4h
    public br3 setDrmSessionManagerProvider(yj4 yj4Var) {
        this.c.setDrmSessionManagerProvider((yj4) r80.checkNotNull(yj4Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // q8a.a
    @vn1
    @f4h
    public br3 setLoadErrorHandlingPolicy(ez8 ez8Var) {
        this.j = (ez8) r80.checkNotNull(ez8Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.c.setLoadErrorHandlingPolicy(ez8Var);
        return this;
    }

    @Override // q8a.a
    @vn1
    @f4h
    public br3 setSubtitleParserFactory(xpf.a aVar) {
        this.e = (xpf.a) r80.checkNotNull(aVar);
        this.c.setSubtitleParserFactory(aVar);
        return this;
    }

    @f4h
    public br3(hg3.a aVar) {
        this(aVar, new qp3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q8a.a newInstance(Class<? extends q8a.a> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @f4h
    public br3(hg3.a aVar, u85 u85Var) {
        this.d = aVar;
        ht3 ht3Var = new ht3();
        this.e = ht3Var;
        b bVar = new b(u85Var, ht3Var);
        this.c = bVar;
        bVar.setDataSourceFactory(aVar);
        this.k = ij1.b;
        this.l = ij1.b;
        this.m = ij1.b;
        this.n = -3.4028235E38f;
        this.o = -3.4028235E38f;
        this.p = true;
    }
}
