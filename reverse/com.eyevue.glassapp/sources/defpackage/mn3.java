package defpackage;

import android.os.Looper;
import android.util.SparseArray;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class mn3 implements pn {
    public h27 C;
    public boolean F;
    public final v22 a;
    public final gcg.b b;
    public final gcg.d c;
    public final a d;
    public final SparseArray<zn.b> e;
    public yx8<zn> f;
    public yhc m;

    public static final class a {
        public final gcg.b a;
        public qk7<q8a.b> b = qk7.of();
        public uk7<q8a.b, gcg> c = uk7.of();

        @l1b
        public q8a.b d;
        public q8a.b e;
        public q8a.b f;

        public a(gcg.b bVar) {
            this.a = bVar;
        }

        private void addTimelineForMediaPeriodId(uk7.d<q8a.b, gcg> dVar, @l1b q8a.b bVar, gcg gcgVar) {
            if (bVar == null) {
                return;
            }
            if (gcgVar.getIndexOfPeriod(bVar.a) != -1) {
                dVar.put(bVar, gcgVar);
                return;
            }
            gcg gcgVar2 = this.c.get(bVar);
            if (gcgVar2 != null) {
                dVar.put(bVar, gcgVar2);
            }
        }

        @l1b
        private static q8a.b findCurrentPlayerMediaPeriodInQueue(yhc yhcVar, qk7<q8a.b> qk7Var, @l1b q8a.b bVar, gcg.b bVar2) {
            gcg currentTimeline = yhcVar.getCurrentTimeline();
            int currentPeriodIndex = yhcVar.getCurrentPeriodIndex();
            Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
            int adGroupIndexAfterPositionUs = (yhcVar.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, bVar2).getAdGroupIndexAfterPositionUs(x8h.msToUs(yhcVar.getCurrentPosition()) - bVar2.getPositionInWindowUs());
            for (int i = 0; i < qk7Var.size(); i++) {
                q8a.b bVar3 = qk7Var.get(i);
                if (isMatchingMediaPeriod(bVar3, uidOfPeriod, yhcVar.isPlayingAd(), yhcVar.getCurrentAdGroupIndex(), yhcVar.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar3;
                }
            }
            if (qk7Var.isEmpty() && bVar != null) {
                if (isMatchingMediaPeriod(bVar, uidOfPeriod, yhcVar.isPlayingAd(), yhcVar.getCurrentAdGroupIndex(), yhcVar.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean isMatchingMediaPeriod(q8a.b bVar, @l1b Object obj, boolean z, int i, int i2, int i3) {
            if (bVar.a.equals(obj)) {
                return (z && bVar.b == i && bVar.c == i2) || (!z && bVar.b == -1 && bVar.e == i3);
            }
            return false;
        }

        private void updateMediaPeriodTimelines(gcg gcgVar) {
            uk7.d<q8a.b, gcg> dVarBuilder = uk7.builder();
            if (this.b.isEmpty()) {
                addTimelineForMediaPeriodId(dVarBuilder, this.e, gcgVar);
                if (!Objects.equals(this.f, this.e)) {
                    addTimelineForMediaPeriodId(dVarBuilder, this.f, gcgVar);
                }
                if (!Objects.equals(this.d, this.e) && !Objects.equals(this.d, this.f)) {
                    addTimelineForMediaPeriodId(dVarBuilder, this.d, gcgVar);
                }
            } else {
                for (int i = 0; i < this.b.size(); i++) {
                    addTimelineForMediaPeriodId(dVarBuilder, this.b.get(i), gcgVar);
                }
                if (!this.b.contains(this.d)) {
                    addTimelineForMediaPeriodId(dVarBuilder, this.d, gcgVar);
                }
            }
            this.c = dVarBuilder.buildOrThrow();
        }

        @l1b
        public q8a.b getCurrentPlayerMediaPeriod() {
            return this.d;
        }

        @l1b
        public q8a.b getLoadingMediaPeriod() {
            if (this.b.isEmpty()) {
                return null;
            }
            return (q8a.b) e48.getLast(this.b);
        }

        @l1b
        public gcg getMediaPeriodIdTimeline(q8a.b bVar) {
            return this.c.get(bVar);
        }

        @l1b
        public q8a.b getPlayingMediaPeriod() {
            return this.e;
        }

        @l1b
        public q8a.b getReadingMediaPeriod() {
            return this.f;
        }

        public void onPositionDiscontinuity(yhc yhcVar) {
            this.d = findCurrentPlayerMediaPeriodInQueue(yhcVar, this.b, this.e, this.a);
        }

        public void onQueueUpdated(List<q8a.b> list, @l1b q8a.b bVar, yhc yhcVar) {
            this.b = qk7.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.e = list.get(0);
                this.f = (q8a.b) r80.checkNotNull(bVar);
            }
            if (this.d == null) {
                this.d = findCurrentPlayerMediaPeriodInQueue(yhcVar, this.b, this.e, this.a);
            }
            updateMediaPeriodTimelines(yhcVar.getCurrentTimeline());
        }

        public void onTimelineChanged(yhc yhcVar) {
            this.d = findCurrentPlayerMediaPeriodInQueue(yhcVar, this.b, this.e, this.a);
            updateMediaPeriodTimelines(yhcVar.getCurrentTimeline());
        }
    }

    public mn3(v22 v22Var) {
        this.a = (v22) r80.checkNotNull(v22Var);
        this.f = new yx8<>(x8h.getCurrentOrMainLooper(), v22Var, new yx8.b() { // from class: yl3
            @Override // yx8.b
            public final void invoke(Object obj, sr5 sr5Var) {
                mn3.lambda$new$0((zn) obj, sr5Var);
            }
        });
        gcg.b bVar = new gcg.b();
        this.b = bVar;
        this.c = new gcg.d();
        this.d = new a(bVar);
        this.e = new SparseArray<>();
    }

    private zn.b generateEventTime(@l1b q8a.b bVar) {
        r80.checkNotNull(this.m);
        gcg mediaPeriodIdTimeline = bVar == null ? null : this.d.getMediaPeriodIdTimeline(bVar);
        if (bVar != null && mediaPeriodIdTimeline != null) {
            return v0(mediaPeriodIdTimeline, mediaPeriodIdTimeline.getPeriodByUid(bVar.a, this.b).c, bVar);
        }
        int currentMediaItemIndex = this.m.getCurrentMediaItemIndex();
        gcg currentTimeline = this.m.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.getWindowCount()) {
            currentTimeline = gcg.a;
        }
        return v0(currentTimeline, currentMediaItemIndex, null);
    }

    private zn.b generateLoadingMediaPeriodEventTime() {
        return generateEventTime(this.d.getLoadingMediaPeriod());
    }

    private zn.b generateMediaPeriodEventTime(int i, @l1b q8a.b bVar) {
        r80.checkNotNull(this.m);
        if (bVar != null) {
            return this.d.getMediaPeriodIdTimeline(bVar) != null ? generateEventTime(bVar) : v0(gcg.a, i, bVar);
        }
        gcg currentTimeline = this.m.getCurrentTimeline();
        if (i >= currentTimeline.getWindowCount()) {
            currentTimeline = gcg.a;
        }
        return v0(currentTimeline, i, null);
    }

    private zn.b generatePlayingMediaPeriodEventTime() {
        return generateEventTime(this.d.getPlayingMediaPeriod());
    }

    private zn.b generateReadingMediaPeriodEventTime() {
        return generateEventTime(this.d.getReadingMediaPeriod());
    }

    private zn.b getEventTimeForErrorEvent(@l1b hhc hhcVar) {
        q8a.b bVar;
        return (!(hhcVar instanceof p15) || (bVar = ((p15) hhcVar).g2) == null) ? u0() : generateEventTime(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(zn znVar, sr5 sr5Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioDecoderInitialized$5(zn.b bVar, String str, long j, long j2, zn znVar) {
        znVar.onAudioDecoderInitialized(bVar, str, j);
        znVar.onAudioDecoderInitialized(bVar, str, j2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDrmSessionAcquired$64(zn.b bVar, int i, zn znVar) {
        znVar.onDrmSessionAcquired(bVar);
        znVar.onDrmSessionAcquired(bVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onIsLoadingChanged$35(zn.b bVar, boolean z, zn znVar) {
        znVar.onLoadingChanged(bVar, z);
        znVar.onIsLoadingChanged(bVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onLoadStarted$26(zn.b bVar, fz8 fz8Var, p1a p1aVar, int i, zn znVar) {
        znVar.onLoadStarted(bVar, fz8Var, p1aVar);
        znVar.onLoadStarted(bVar, fz8Var, p1aVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPositionDiscontinuity$46(zn.b bVar, int i, yhc.k kVar, yhc.k kVar2, zn znVar) {
        znVar.onPositionDiscontinuity(bVar, i);
        znVar.onPositionDiscontinuity(bVar, kVar, kVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoDecoderInitialized$17(zn.b bVar, String str, long j, long j2, zn znVar) {
        znVar.onVideoDecoderInitialized(bVar, str, j);
        znVar.onVideoDecoderInitialized(bVar, str, j2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoSizeChanged$59(zn.b bVar, ifh ifhVar, zn znVar) {
        znVar.onVideoSizeChanged(bVar, ifhVar);
        znVar.onVideoSizeChanged(bVar, ifhVar.a, ifhVar.b, 0, ifhVar.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPlayer$1(yhc yhcVar, zn znVar, sr5 sr5Var) {
        znVar.onEvents(yhcVar, new zn.c(sr5Var, this.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseInternal() {
        final zn.b bVarU0 = u0();
        w0(bVarU0, zn.h0, new yx8.a() { // from class: uk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlayerReleased(bVarU0);
            }
        });
        this.f.release();
    }

    @Override // defpackage.pn
    @em1
    public void addListener(zn znVar) {
        r80.checkNotNull(znVar);
        this.f.add(znVar);
    }

    @Override // defpackage.pn
    public final void notifySeekStarted() {
        if (this.F) {
            return;
        }
        final zn.b bVarU0 = u0();
        this.F = true;
        w0(bVarU0, -1, new yx8.a() { // from class: rm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onSeekStarted(bVarU0);
            }
        });
    }

    @Override // yhc.g
    public final void onAudioAttributesChanged(final dc0 dc0Var) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 20, new yx8.a() { // from class: kl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioAttributesChanged(bVarGenerateReadingMediaPeriodEventTime, dc0Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioCodecError(final Exception exc) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, zn.i0, new yx8.a() { // from class: an3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioCodecError(bVarGenerateReadingMediaPeriodEventTime, exc);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioDecoderInitialized(final String str, final long j, final long j2) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1008, new yx8.a() { // from class: pl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onAudioDecoderInitialized$5(bVarGenerateReadingMediaPeriodEventTime, str, j2, j, (zn) obj);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioDecoderReleased(final String str) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1012, new yx8.a() { // from class: yk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioDecoderReleased(bVarGenerateReadingMediaPeriodEventTime, str);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioDisabled(final yj3 yj3Var) {
        final zn.b bVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        w0(bVarGeneratePlayingMediaPeriodEventTime, 1013, new yx8.a() { // from class: dm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioDisabled(bVarGeneratePlayingMediaPeriodEventTime, yj3Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioEnabled(final yj3 yj3Var) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1007, new yx8.a() { // from class: vk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioEnabled(bVarGenerateReadingMediaPeriodEventTime, yj3Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioInputFormatChanged(final androidx.media3.common.a aVar, @l1b final ck3 ck3Var) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1009, new yx8.a() { // from class: sm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioInputFormatChanged(bVarGenerateReadingMediaPeriodEventTime, aVar, ck3Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioPositionAdvancing(final long j) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1010, new yx8.a() { // from class: ml3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioPositionAdvancing(bVarGenerateReadingMediaPeriodEventTime, j);
            }
        });
    }

    @Override // yhc.g
    public final void onAudioSessionIdChanged(final int i) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 21, new yx8.a() { // from class: om3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioSessionIdChanged(bVarGenerateReadingMediaPeriodEventTime, i);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioSinkError(final Exception exc) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1014, new yx8.a() { // from class: fn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioSinkError(bVarGenerateReadingMediaPeriodEventTime, exc);
            }
        });
    }

    @Override // defpackage.pn
    public void onAudioTrackInitialized(final pf0.a aVar) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, zn.k0, new yx8.a() { // from class: mm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioTrackInitialized(bVarGenerateReadingMediaPeriodEventTime, aVar);
            }
        });
    }

    @Override // defpackage.pn
    public void onAudioTrackReleased(final pf0.a aVar) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, zn.l0, new yx8.a() { // from class: dn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioTrackReleased(bVarGenerateReadingMediaPeriodEventTime, aVar);
            }
        });
    }

    @Override // defpackage.pn
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1011, new yx8.a() { // from class: gl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAudioUnderrun(bVarGenerateReadingMediaPeriodEventTime, i, j, j2);
            }
        });
    }

    @Override // yhc.g
    public void onAvailableCommandsChanged(final yhc.c cVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 13, new yx8.a() { // from class: zk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onAvailableCommandsChanged(bVarU0, cVar);
            }
        });
    }

    @Override // xn0.a
    public final void onBandwidthSample(final int i, final long j, final long j2) {
        final zn.b bVarGenerateLoadingMediaPeriodEventTime = generateLoadingMediaPeriodEventTime();
        w0(bVarGenerateLoadingMediaPeriodEventTime, 1006, new yx8.a() { // from class: dl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onBandwidthEstimate(bVarGenerateLoadingMediaPeriodEventTime, i, j, j2);
            }
        });
    }

    @Override // yhc.g
    public void onCues(final List<d93> list) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 27, new yx8.a() { // from class: xl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onCues(bVarU0, (List<d93>) list);
            }
        });
    }

    @Override // yhc.g
    public void onDeviceInfoChanged(final n14 n14Var) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 29, new yx8.a() { // from class: gm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDeviceInfoChanged(bVarU0, n14Var);
            }
        });
    }

    @Override // yhc.g
    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 30, new yx8.a() { // from class: ul3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDeviceVolumeChanged(bVarU0, i, z);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onDownstreamFormatChanged(int i, @l1b q8a.b bVar, final p1a p1aVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1004, new yx8.a() { // from class: zl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDownstreamFormatChanged(bVarGenerateMediaPeriodEventTime, p1aVar);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1023, new yx8.a() { // from class: cn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDrmKeysLoaded(bVarGenerateMediaPeriodEventTime);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, zn.f0, new yx8.a() { // from class: hm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDrmKeysRemoved(bVarGenerateMediaPeriodEventTime);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1025, new yx8.a() { // from class: nm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDrmKeysRestored(bVarGenerateMediaPeriodEventTime);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmSessionAcquired(int i, @l1b q8a.b bVar, final int i2) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, zn.b0, new yx8.a() { // from class: fm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onDrmSessionAcquired$64(bVarGenerateMediaPeriodEventTime, i2, (zn) obj);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmSessionManagerError(int i, @l1b q8a.b bVar, final Exception exc) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1024, new yx8.a() { // from class: im3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDrmSessionManagerError(bVarGenerateMediaPeriodEventTime, exc);
            }
        });
    }

    @Override // defpackage.vj4
    public final void onDrmSessionReleased(int i, @l1b q8a.b bVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, zn.g0, new yx8.a() { // from class: en3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDrmSessionReleased(bVarGenerateMediaPeriodEventTime);
            }
        });
    }

    @Override // defpackage.pn
    public final void onDroppedFrames(final int i, final long j) {
        final zn.b bVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        w0(bVarGeneratePlayingMediaPeriodEventTime, 1018, new yx8.a() { // from class: sl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onDroppedVideoFrames(bVarGeneratePlayingMediaPeriodEventTime, i, j);
            }
        });
    }

    @Override // yhc.g
    public void onEvents(yhc yhcVar, yhc.f fVar) {
    }

    @Override // yhc.g
    public final void onIsLoadingChanged(final boolean z) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 3, new yx8.a() { // from class: xk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onIsLoadingChanged$35(bVarU0, z, (zn) obj);
            }
        });
    }

    @Override // yhc.g
    public void onIsPlayingChanged(final boolean z) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 7, new yx8.a() { // from class: nl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onIsPlayingChanged(bVarU0, z);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onLoadCanceled(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1002, new yx8.a() { // from class: bm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onLoadCanceled(bVarGenerateMediaPeriodEventTime, fz8Var, p1aVar);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onLoadCompleted(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1001, new yx8.a() { // from class: jm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onLoadCompleted(bVarGenerateMediaPeriodEventTime, fz8Var, p1aVar);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onLoadError(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar, final IOException iOException, final boolean z) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1003, new yx8.a() { // from class: hl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onLoadError(bVarGenerateMediaPeriodEventTime, fz8Var, p1aVar, iOException, z);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onLoadStarted(int i, @l1b q8a.b bVar, final fz8 fz8Var, final p1a p1aVar, final int i2) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1000, new yx8.a() { // from class: kn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onLoadStarted$26(bVarGenerateMediaPeriodEventTime, fz8Var, p1aVar, i2, (zn) obj);
            }
        });
    }

    @Override // yhc.g
    public void onLoadingChanged(boolean z) {
    }

    @Override // yhc.g
    public void onMaxSeekToPreviousPositionChanged(final long j) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 18, new yx8.a() { // from class: ln3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onMaxSeekToPreviousPositionChanged(bVarU0, j);
            }
        });
    }

    @Override // yhc.g
    public final void onMediaItemTransition(@l1b final h1a h1aVar, final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 1, new yx8.a() { // from class: bl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onMediaItemTransition(bVarU0, h1aVar, i);
            }
        });
    }

    @Override // yhc.g
    public void onMediaMetadataChanged(final q1a q1aVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 14, new yx8.a() { // from class: gn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onMediaMetadataChanged(bVarU0, q1aVar);
            }
        });
    }

    @Override // yhc.g
    public final void onMetadata(final ada adaVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 28, new yx8.a() { // from class: ll3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onMetadata(bVarU0, adaVar);
            }
        });
    }

    @Override // yhc.g
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 5, new yx8.a() { // from class: vl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlayWhenReadyChanged(bVarU0, z, i);
            }
        });
    }

    @Override // yhc.g
    public final void onPlaybackParametersChanged(final khc khcVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 12, new yx8.a() { // from class: sk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlaybackParametersChanged(bVarU0, khcVar);
            }
        });
    }

    @Override // yhc.g
    public final void onPlaybackStateChanged(final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 4, new yx8.a() { // from class: em3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlaybackStateChanged(bVarU0, i);
            }
        });
    }

    @Override // yhc.g
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 6, new yx8.a() { // from class: ql3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlaybackSuppressionReasonChanged(bVarU0, i);
            }
        });
    }

    @Override // yhc.g
    public final void onPlayerError(final hhc hhcVar) {
        final zn.b eventTimeForErrorEvent = getEventTimeForErrorEvent(hhcVar);
        w0(eventTimeForErrorEvent, 10, new yx8.a() { // from class: cm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlayerError(eventTimeForErrorEvent, hhcVar);
            }
        });
    }

    @Override // yhc.g
    public void onPlayerErrorChanged(@l1b final hhc hhcVar) {
        final zn.b eventTimeForErrorEvent = getEventTimeForErrorEvent(hhcVar);
        w0(eventTimeForErrorEvent, 10, new yx8.a() { // from class: tl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlayerErrorChanged(eventTimeForErrorEvent, hhcVar);
            }
        });
    }

    @Override // yhc.g
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, -1, new yx8.a() { // from class: jl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlayerStateChanged(bVarU0, z, i);
            }
        });
    }

    @Override // yhc.g
    public void onPlaylistMetadataChanged(final q1a q1aVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 15, new yx8.a() { // from class: pm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onPlaylistMetadataChanged(bVarU0, q1aVar);
            }
        });
    }

    @Override // yhc.g
    public void onPositionDiscontinuity(int i) {
    }

    @Override // defpackage.pn
    public final void onRenderedFirstFrame(final Object obj, final long j) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 26, new yx8.a() { // from class: ym3
            @Override // yx8.a
            public final void invoke(Object obj2) {
                ((zn) obj2).onRenderedFirstFrame(bVarGenerateReadingMediaPeriodEventTime, obj, j);
            }
        });
    }

    @Override // defpackage.pn
    public void onRendererReadyChanged(final int i, final int i2, final boolean z) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, zn.m0, new yx8.a() { // from class: wl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onRendererReadyChanged(bVarGenerateReadingMediaPeriodEventTime, i, i2, z);
            }
        });
    }

    @Override // yhc.g
    public final void onRepeatModeChanged(final int i) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 8, new yx8.a() { // from class: xm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onRepeatModeChanged(bVarU0, i);
            }
        });
    }

    @Override // yhc.g
    public void onSeekBackIncrementChanged(final long j) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 16, new yx8.a() { // from class: jn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onSeekBackIncrementChanged(bVarU0, j);
            }
        });
    }

    @Override // yhc.g
    public void onSeekForwardIncrementChanged(final long j) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 17, new yx8.a() { // from class: wk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onSeekForwardIncrementChanged(bVarU0, j);
            }
        });
    }

    @Override // yhc.g
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 9, new yx8.a() { // from class: hn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onShuffleModeChanged(bVarU0, z);
            }
        });
    }

    @Override // yhc.g
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 23, new yx8.a() { // from class: cl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onSkipSilenceEnabledChanged(bVarGenerateReadingMediaPeriodEventTime, z);
            }
        });
    }

    @Override // yhc.g
    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 24, new yx8.a() { // from class: in3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onSurfaceSizeChanged(bVarGenerateReadingMediaPeriodEventTime, i, i2);
            }
        });
    }

    @Override // yhc.g
    public final void onTimelineChanged(gcg gcgVar, final int i) {
        this.d.onTimelineChanged((yhc) r80.checkNotNull(this.m));
        final zn.b bVarU0 = u0();
        w0(bVarU0, 0, new yx8.a() { // from class: al3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onTimelineChanged(bVarU0, i);
            }
        });
    }

    @Override // yhc.g
    public void onTrackSelectionParametersChanged(final zgg zggVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 19, new yx8.a() { // from class: tk3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onTrackSelectionParametersChanged(bVarU0, zggVar);
            }
        });
    }

    @Override // yhc.g
    public void onTracksChanged(final ihg ihgVar) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 2, new yx8.a() { // from class: ol3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onTracksChanged(bVarU0, ihgVar);
            }
        });
    }

    @Override // defpackage.y8a
    public final void onUpstreamDiscarded(int i, @l1b q8a.b bVar, final p1a p1aVar) {
        final zn.b bVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i, bVar);
        w0(bVarGenerateMediaPeriodEventTime, 1005, new yx8.a() { // from class: zm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onUpstreamDiscarded(bVarGenerateMediaPeriodEventTime, p1aVar);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoCodecError(final Exception exc) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, zn.j0, new yx8.a() { // from class: fl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoCodecError(bVarGenerateReadingMediaPeriodEventTime, exc);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoDecoderInitialized(final String str, final long j, final long j2) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1016, new yx8.a() { // from class: bn3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onVideoDecoderInitialized$17(bVarGenerateReadingMediaPeriodEventTime, str, j2, j, (zn) obj);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoDecoderReleased(final String str) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1019, new yx8.a() { // from class: rl3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoDecoderReleased(bVarGenerateReadingMediaPeriodEventTime, str);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoDisabled(final yj3 yj3Var) {
        final zn.b bVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        w0(bVarGeneratePlayingMediaPeriodEventTime, 1020, new yx8.a() { // from class: km3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoDisabled(bVarGeneratePlayingMediaPeriodEventTime, yj3Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoEnabled(final yj3 yj3Var) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1015, new yx8.a() { // from class: um3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoEnabled(bVarGenerateReadingMediaPeriodEventTime, yj3Var);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final zn.b bVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        w0(bVarGeneratePlayingMediaPeriodEventTime, 1021, new yx8.a() { // from class: am3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoFrameProcessingOffset(bVarGeneratePlayingMediaPeriodEventTime, j, i);
            }
        });
    }

    @Override // defpackage.pn
    public final void onVideoInputFormatChanged(final androidx.media3.common.a aVar, @l1b final ck3 ck3Var) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 1017, new yx8.a() { // from class: lm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVideoInputFormatChanged(bVarGenerateReadingMediaPeriodEventTime, aVar, ck3Var);
            }
        });
    }

    @Override // yhc.g
    public final void onVideoSizeChanged(final ifh ifhVar) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 25, new yx8.a() { // from class: qm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onVideoSizeChanged$59(bVarGenerateReadingMediaPeriodEventTime, ifhVar, (zn) obj);
            }
        });
    }

    @Override // yhc.g
    public final void onVolumeChanged(final float f) {
        final zn.b bVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        w0(bVarGenerateReadingMediaPeriodEventTime, 22, new yx8.a() { // from class: el3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onVolumeChanged(bVarGenerateReadingMediaPeriodEventTime, f);
            }
        });
    }

    @Override // defpackage.pn
    @em1
    public void release() {
        ((h27) r80.checkStateNotNull(this.C)).post(new Runnable() { // from class: wm3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.releaseInternal();
            }
        });
    }

    @Override // defpackage.pn
    @em1
    public void removeListener(zn znVar) {
        this.f.remove(znVar);
    }

    @Override // defpackage.pn
    @em1
    public void setPlayer(final yhc yhcVar, Looper looper) {
        r80.checkState(this.m == null || this.d.b.isEmpty());
        this.m = (yhc) r80.checkNotNull(yhcVar);
        this.C = this.a.createHandler(looper, null);
        this.f = this.f.copy(looper, new yx8.b() { // from class: il3
            @Override // yx8.b
            public final void invoke(Object obj, sr5 sr5Var) {
                this.a.lambda$setPlayer$1(yhcVar, (zn) obj, sr5Var);
            }
        });
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z) {
        this.f.setThrowsWhenUsingWrongThread(z);
    }

    public final zn.b u0() {
        return generateEventTime(this.d.getCurrentPlayerMediaPeriod());
    }

    @Override // defpackage.pn
    public final void updateMediaPeriodQueueInfo(List<q8a.b> list, @l1b q8a.b bVar) {
        this.d.onQueueUpdated(list, bVar, (yhc) r80.checkNotNull(this.m));
    }

    @wmd({"player"})
    public final zn.b v0(gcg gcgVar, int i, @l1b q8a.b bVar) {
        q8a.b bVar2 = gcgVar.isEmpty() ? null : bVar;
        long jElapsedRealtime = this.a.elapsedRealtime();
        boolean z = gcgVar.equals(this.m.getCurrentTimeline()) && i == this.m.getCurrentMediaItemIndex();
        long defaultPositionMs = 0;
        if (bVar2 == null || !bVar2.isAd()) {
            if (z) {
                defaultPositionMs = this.m.getContentPosition();
            } else if (!gcgVar.isEmpty()) {
                defaultPositionMs = gcgVar.getWindow(i, this.c).getDefaultPositionMs();
            }
        } else if (z && this.m.getCurrentAdGroupIndex() == bVar2.b && this.m.getCurrentAdIndexInAdGroup() == bVar2.c) {
            defaultPositionMs = this.m.getCurrentPosition();
        }
        return new zn.b(jElapsedRealtime, gcgVar, i, bVar2, defaultPositionMs, this.m.getCurrentTimeline(), this.m.getCurrentMediaItemIndex(), this.d.getCurrentPlayerMediaPeriod(), this.m.getCurrentPosition(), this.m.getTotalBufferedDuration());
    }

    public final void w0(zn.b bVar, int i, yx8.a<zn> aVar) {
        this.e.put(i, bVar);
        this.f.sendEvent(i, aVar);
    }

    @Override // yhc.g
    public final void onPositionDiscontinuity(final yhc.k kVar, final yhc.k kVar2, final int i) {
        if (i == 1) {
            this.F = false;
        }
        this.d.onPositionDiscontinuity((yhc) r80.checkNotNull(this.m));
        final zn.b bVarU0 = u0();
        w0(bVarU0, 11, new yx8.a() { // from class: tm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                mn3.lambda$onPositionDiscontinuity$46(bVarU0, i, kVar, kVar2, (zn) obj);
            }
        });
    }

    @Override // yhc.g
    public void onCues(final k93 k93Var) {
        final zn.b bVarU0 = u0();
        w0(bVarU0, 27, new yx8.a() { // from class: vm3
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((zn) obj).onCues(bVarU0, k93Var);
            }
        });
    }

    @Override // yhc.g
    public void onRenderedFirstFrame() {
    }
}
