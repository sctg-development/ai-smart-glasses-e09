package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import defpackage.br3;
import defpackage.cp4;
import defpackage.cr0;
import defpackage.dc0;
import defpackage.dhg;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.h1a;
import defpackage.ifh;
import defpackage.ihg;
import defpackage.k93;
import defpackage.khc;
import defpackage.l1b;
import defpackage.mbe;
import defpackage.mkh;
import defpackage.muc;
import defpackage.n14;
import defpackage.neh;
import defpackage.nu7;
import defpackage.o9e;
import defpackage.on1;
import defpackage.p15;
import defpackage.pgg;
import defpackage.pjd;
import defpackage.pn;
import defpackage.q1a;
import defpackage.q8a;
import defpackage.smd;
import defpackage.u85;
import defpackage.ugg;
import defpackage.use;
import defpackage.uy8;
import defpackage.v22;
import defpackage.vn1;
import defpackage.w3f;
import defpackage.xn0;
import defpackage.yhc;
import defpackage.yj3;
import defpackage.zgg;
import defpackage.zk0;
import defpackage.zn;
import defpackage.zp2;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public class t extends cr0 implements ExoPlayer {
    public final h d1;
    public final zp2 e1;

    @Deprecated
    public t(Context context, pjd pjdVar, dhg dhgVar, q8a.a aVar, j jVar, xn0 xn0Var, pn pnVar, boolean z, v22 v22Var, Looper looper) {
        this(new ExoPlayer.b(context, pjdVar, aVar, dhgVar, jVar, xn0Var, pnVar).setUseLazyPreparation(z).setClock(v22Var).setLooper(looper));
    }

    private void blockUntilConstructorFinished() {
        this.e1.blockUninterruptible();
    }

    @Override // defpackage.cr0
    public void a(int i, long j, int i2, boolean z) {
        blockUntilConstructorFinished();
        this.d1.a(i, j, i2, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAnalyticsListener(zn znVar) {
        blockUntilConstructorFinished();
        this.d1.addAnalyticsListener(znVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAudioOffloadListener(ExoPlayer.a aVar) {
        blockUntilConstructorFinished();
        this.d1.addAudioOffloadListener(aVar);
    }

    @Override // defpackage.yhc
    public void addListener(yhc.g gVar) {
        blockUntilConstructorFinished();
        this.d1.addListener(gVar);
    }

    @Override // defpackage.yhc
    public void addMediaItems(int i, List<h1a> list) {
        blockUntilConstructorFinished();
        this.d1.addMediaItems(i, list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(q8a q8aVar) {
        blockUntilConstructorFinished();
        this.d1.addMediaSource(q8aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(List<q8a> list) {
        blockUntilConstructorFinished();
        this.d1.addMediaSources(list);
    }

    public void b(boolean z) {
        blockUntilConstructorFinished();
        this.d1.j0(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearAuxEffectInfo() {
        blockUntilConstructorFinished();
        this.d1.clearAuxEffectInfo();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearCameraMotionListener(on1 on1Var) {
        blockUntilConstructorFinished();
        this.d1.clearCameraMotionListener(on1Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearVideoFrameMetadataListener(neh nehVar) {
        blockUntilConstructorFinished();
        this.d1.clearVideoFrameMetadataListener(nehVar);
    }

    @Override // defpackage.yhc
    public void clearVideoSurface() {
        blockUntilConstructorFinished();
        this.d1.clearVideoSurface();
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        blockUntilConstructorFinished();
        this.d1.clearVideoSurfaceHolder(surfaceHolder);
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceView(@l1b SurfaceView surfaceView) {
        blockUntilConstructorFinished();
        this.d1.clearVideoSurfaceView(surfaceView);
    }

    @Override // defpackage.yhc
    public void clearVideoTextureView(@l1b TextureView textureView) {
        blockUntilConstructorFinished();
        this.d1.clearVideoTextureView(textureView);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public p createMessage(p.b bVar) {
        blockUntilConstructorFinished();
        return this.d1.createMessage(bVar);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void decreaseDeviceVolume() {
        blockUntilConstructorFinished();
        this.d1.decreaseDeviceVolume();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public pn getAnalyticsCollector() {
        blockUntilConstructorFinished();
        return this.d1.getAnalyticsCollector();
    }

    @Override // defpackage.yhc
    public Looper getApplicationLooper() {
        blockUntilConstructorFinished();
        return this.d1.getApplicationLooper();
    }

    @Override // defpackage.yhc
    public dc0 getAudioAttributes() {
        blockUntilConstructorFinished();
        return this.d1.getAudioAttributes();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public yj3 getAudioDecoderCounters() {
        blockUntilConstructorFinished();
        return this.d1.getAudioDecoderCounters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public androidx.media3.common.a getAudioFormat() {
        blockUntilConstructorFinished();
        return this.d1.getAudioFormat();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getAudioSessionId() {
        blockUntilConstructorFinished();
        return this.d1.getAudioSessionId();
    }

    @Override // defpackage.yhc
    public yhc.c getAvailableCommands() {
        blockUntilConstructorFinished();
        return this.d1.getAvailableCommands();
    }

    @Override // defpackage.yhc
    public long getBufferedPosition() {
        blockUntilConstructorFinished();
        return this.d1.getBufferedPosition();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public v22 getClock() {
        blockUntilConstructorFinished();
        return this.d1.getClock();
    }

    @Override // defpackage.yhc
    public long getContentBufferedPosition() {
        blockUntilConstructorFinished();
        return this.d1.getContentBufferedPosition();
    }

    @Override // defpackage.yhc
    public long getContentPosition() {
        blockUntilConstructorFinished();
        return this.d1.getContentPosition();
    }

    @Override // defpackage.yhc
    public int getCurrentAdGroupIndex() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentAdGroupIndex();
    }

    @Override // defpackage.yhc
    public int getCurrentAdIndexInAdGroup() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentAdIndexInAdGroup();
    }

    @Override // defpackage.yhc
    public k93 getCurrentCues() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentCues();
    }

    @Override // defpackage.yhc
    public int getCurrentMediaItemIndex() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentMediaItemIndex();
    }

    @Override // defpackage.yhc
    public int getCurrentPeriodIndex() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentPeriodIndex();
    }

    @Override // defpackage.yhc
    public long getCurrentPosition() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentPosition();
    }

    @Override // defpackage.yhc
    public gcg getCurrentTimeline() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentTimeline();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public pgg getCurrentTrackGroups() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentTrackGroups();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public ugg getCurrentTrackSelections() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentTrackSelections();
    }

    @Override // defpackage.yhc
    public ihg getCurrentTracks() {
        blockUntilConstructorFinished();
        return this.d1.getCurrentTracks();
    }

    @Override // defpackage.yhc
    public n14 getDeviceInfo() {
        blockUntilConstructorFinished();
        return this.d1.getDeviceInfo();
    }

    @Override // defpackage.yhc
    public int getDeviceVolume() {
        blockUntilConstructorFinished();
        return this.d1.getDeviceVolume();
    }

    @Override // defpackage.yhc
    public long getDuration() {
        blockUntilConstructorFinished();
        return this.d1.getDuration();
    }

    @Override // defpackage.yhc
    public long getMaxSeekToPreviousPosition() {
        blockUntilConstructorFinished();
        return this.d1.getMaxSeekToPreviousPosition();
    }

    @Override // defpackage.yhc
    public q1a getMediaMetadata() {
        blockUntilConstructorFinished();
        return this.d1.getMediaMetadata();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean getPauseAtEndOfMediaItems() {
        blockUntilConstructorFinished();
        return this.d1.getPauseAtEndOfMediaItems();
    }

    @Override // defpackage.yhc
    public boolean getPlayWhenReady() {
        blockUntilConstructorFinished();
        return this.d1.getPlayWhenReady();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
        blockUntilConstructorFinished();
        return this.d1.getPlaybackLooper();
    }

    @Override // defpackage.yhc
    public khc getPlaybackParameters() {
        blockUntilConstructorFinished();
        return this.d1.getPlaybackParameters();
    }

    @Override // defpackage.yhc
    public int getPlaybackState() {
        blockUntilConstructorFinished();
        return this.d1.getPlaybackState();
    }

    @Override // defpackage.yhc
    public int getPlaybackSuppressionReason() {
        blockUntilConstructorFinished();
        return this.d1.getPlaybackSuppressionReason();
    }

    @Override // defpackage.yhc
    public q1a getPlaylistMetadata() {
        blockUntilConstructorFinished();
        return this.d1.getPlaylistMetadata();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ExoPlayer.c getPreloadConfiguration() {
        blockUntilConstructorFinished();
        return this.d1.getPreloadConfiguration();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public q getRenderer(int i) {
        blockUntilConstructorFinished();
        return this.d1.getRenderer(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererCount() {
        blockUntilConstructorFinished();
        return this.d1.getRendererCount();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererType(int i) {
        blockUntilConstructorFinished();
        return this.d1.getRendererType(i);
    }

    @Override // defpackage.yhc
    public int getRepeatMode() {
        blockUntilConstructorFinished();
        return this.d1.getRepeatMode();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public o9e getScrubbingModeParameters() {
        blockUntilConstructorFinished();
        return this.d1.getScrubbingModeParameters();
    }

    @Override // defpackage.yhc
    public long getSeekBackIncrement() {
        blockUntilConstructorFinished();
        return this.d1.getSeekBackIncrement();
    }

    @Override // defpackage.yhc
    public long getSeekForwardIncrement() {
        blockUntilConstructorFinished();
        return this.d1.getSeekForwardIncrement();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public mbe getSeekParameters() {
        blockUntilConstructorFinished();
        return this.d1.getSeekParameters();
    }

    @Override // defpackage.yhc
    public boolean getShuffleModeEnabled() {
        blockUntilConstructorFinished();
        return this.d1.getShuffleModeEnabled();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public use getShuffleOrder() {
        blockUntilConstructorFinished();
        return this.d1.getShuffleOrder();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean getSkipSilenceEnabled() {
        blockUntilConstructorFinished();
        return this.d1.getSkipSilenceEnabled();
    }

    @Override // defpackage.yhc
    public w3f getSurfaceSize() {
        blockUntilConstructorFinished();
        return this.d1.getSurfaceSize();
    }

    @Override // defpackage.yhc
    public long getTotalBufferedDuration() {
        blockUntilConstructorFinished();
        return this.d1.getTotalBufferedDuration();
    }

    @Override // defpackage.yhc
    public zgg getTrackSelectionParameters() {
        blockUntilConstructorFinished();
        return this.d1.getTrackSelectionParameters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public dhg getTrackSelector() {
        blockUntilConstructorFinished();
        return this.d1.getTrackSelector();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getVideoChangeFrameRateStrategy() {
        blockUntilConstructorFinished();
        return this.d1.getVideoChangeFrameRateStrategy();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public yj3 getVideoDecoderCounters() {
        blockUntilConstructorFinished();
        return this.d1.getVideoDecoderCounters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public androidx.media3.common.a getVideoFormat() {
        blockUntilConstructorFinished();
        return this.d1.getVideoFormat();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getVideoScalingMode() {
        blockUntilConstructorFinished();
        return this.d1.getVideoScalingMode();
    }

    @Override // defpackage.yhc
    public ifh getVideoSize() {
        blockUntilConstructorFinished();
        return this.d1.getVideoSize();
    }

    @Override // defpackage.yhc
    public float getVolume() {
        blockUntilConstructorFinished();
        return this.d1.getVolume();
    }

    @Override // defpackage.yhc
    @Deprecated
    public void increaseDeviceVolume() {
        blockUntilConstructorFinished();
        this.d1.increaseDeviceVolume();
    }

    @Override // defpackage.yhc
    public boolean isDeviceMuted() {
        blockUntilConstructorFinished();
        return this.d1.isDeviceMuted();
    }

    @Override // defpackage.yhc
    public boolean isLoading() {
        blockUntilConstructorFinished();
        return this.d1.isLoading();
    }

    @Override // defpackage.yhc
    public boolean isPlayingAd() {
        blockUntilConstructorFinished();
        return this.d1.isPlayingAd();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isReleased() {
        return this.d1.isReleased();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        blockUntilConstructorFinished();
        return this.d1.isScrubbingModeEnabled();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isSleepingForOffload() {
        blockUntilConstructorFinished();
        return this.d1.isSleepingForOffload();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isTunnelingEnabled() {
        blockUntilConstructorFinished();
        return this.d1.isTunnelingEnabled();
    }

    @Override // defpackage.yhc
    public void moveMediaItems(int i, int i2, int i3) {
        blockUntilConstructorFinished();
        this.d1.moveMediaItems(i, i2, i3);
    }

    @Override // defpackage.yhc
    public void prepare() {
        blockUntilConstructorFinished();
        this.d1.prepare();
    }

    @Override // defpackage.yhc
    public void release() {
        blockUntilConstructorFinished();
        this.d1.release();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAnalyticsListener(zn znVar) {
        blockUntilConstructorFinished();
        this.d1.removeAnalyticsListener(znVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAudioOffloadListener(ExoPlayer.a aVar) {
        blockUntilConstructorFinished();
        this.d1.removeAudioOffloadListener(aVar);
    }

    @Override // defpackage.yhc
    public void removeListener(yhc.g gVar) {
        blockUntilConstructorFinished();
        this.d1.removeListener(gVar);
    }

    @Override // defpackage.yhc
    public void removeMediaItems(int i, int i2) {
        blockUntilConstructorFinished();
        this.d1.removeMediaItems(i, i2);
    }

    @Override // defpackage.yhc
    public void replaceMediaItems(int i, int i2, List<h1a> list) {
        blockUntilConstructorFinished();
        this.d1.replaceMediaItems(i, i2, list);
    }

    @Override // defpackage.yhc
    public void setAudioAttributes(dc0 dc0Var, boolean z) {
        blockUntilConstructorFinished();
        this.d1.setAudioAttributes(dc0Var, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setAudioSessionId(int i) {
        blockUntilConstructorFinished();
        this.d1.setAudioSessionId(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setAuxEffectInfo(zk0 zk0Var) {
        blockUntilConstructorFinished();
        this.d1.setAuxEffectInfo(zk0Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setCameraMotionListener(on1 on1Var) {
        blockUntilConstructorFinished();
        this.d1.setCameraMotionListener(on1Var);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceMuted(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setDeviceMuted(z);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceVolume(int i) {
        blockUntilConstructorFinished();
        this.d1.setDeviceVolume(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setForegroundMode(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setForegroundMode(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setHandleAudioBecomingNoisy(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setHandleAudioBecomingNoisy(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(@l1b ImageOutput imageOutput) {
        blockUntilConstructorFinished();
        this.d1.setImageOutput(imageOutput);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, boolean z) {
        blockUntilConstructorFinished();
        this.d1.setMediaItems(list, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar) {
        blockUntilConstructorFinished();
        this.d1.setMediaSource(q8aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list) {
        blockUntilConstructorFinished();
        this.d1.setMediaSources(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPauseAtEndOfMediaItems(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setPauseAtEndOfMediaItems(z);
    }

    @Override // defpackage.yhc
    public void setPlayWhenReady(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setPlayWhenReady(z);
    }

    @Override // defpackage.yhc
    public void setPlaybackParameters(khc khcVar) {
        blockUntilConstructorFinished();
        this.d1.setPlaybackParameters(khcVar);
    }

    @Override // defpackage.yhc
    public void setPlaylistMetadata(q1a q1aVar) {
        blockUntilConstructorFinished();
        this.d1.setPlaylistMetadata(q1aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @smd(23)
    public void setPreferredAudioDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
        blockUntilConstructorFinished();
        this.d1.setPreferredAudioDevice(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPreloadConfiguration(ExoPlayer.c cVar) {
        blockUntilConstructorFinished();
        this.d1.setPreloadConfiguration(cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriority(int i) {
        blockUntilConstructorFinished();
        this.d1.setPriority(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriorityTaskManager(@l1b muc mucVar) {
        blockUntilConstructorFinished();
        this.d1.setPriorityTaskManager(mucVar);
    }

    @Override // defpackage.yhc
    public void setRepeatMode(int i) {
        blockUntilConstructorFinished();
        this.d1.setRepeatMode(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setScrubbingModeEnabled(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeParameters(o9e o9eVar) {
        blockUntilConstructorFinished();
        this.d1.setScrubbingModeParameters(o9eVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setSeekParameters(@l1b mbe mbeVar) {
        blockUntilConstructorFinished();
        this.d1.setSeekParameters(mbeVar);
    }

    @Override // defpackage.yhc
    public void setShuffleModeEnabled(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setShuffleModeEnabled(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setShuffleOrder(use useVar) {
        blockUntilConstructorFinished();
        this.d1.setShuffleOrder(useVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setSkipSilenceEnabled(boolean z) {
        blockUntilConstructorFinished();
        this.d1.setSkipSilenceEnabled(z);
    }

    @Override // defpackage.yhc
    public void setTrackSelectionParameters(zgg zggVar) {
        blockUntilConstructorFinished();
        this.d1.setTrackSelectionParameters(zggVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoChangeFrameRateStrategy(int i) {
        blockUntilConstructorFinished();
        this.d1.setVideoChangeFrameRateStrategy(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoEffects(List<cp4> list) {
        blockUntilConstructorFinished();
        this.d1.setVideoEffects(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoFrameMetadataListener(neh nehVar) {
        blockUntilConstructorFinished();
        this.d1.setVideoFrameMetadataListener(nehVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoScalingMode(int i) {
        blockUntilConstructorFinished();
        this.d1.setVideoScalingMode(i);
    }

    @Override // defpackage.yhc
    public void setVideoSurface(@l1b Surface surface) {
        blockUntilConstructorFinished();
        this.d1.setVideoSurface(surface);
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        blockUntilConstructorFinished();
        this.d1.setVideoSurfaceHolder(surfaceHolder);
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceView(@l1b SurfaceView surfaceView) {
        blockUntilConstructorFinished();
        this.d1.setVideoSurfaceView(surfaceView);
    }

    @Override // defpackage.yhc
    public void setVideoTextureView(@l1b TextureView textureView) {
        blockUntilConstructorFinished();
        this.d1.setVideoTextureView(textureView);
    }

    @Override // defpackage.yhc
    public void setVolume(float f) {
        blockUntilConstructorFinished();
        this.d1.setVolume(f);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setWakeMode(int i) {
        blockUntilConstructorFinished();
        this.d1.setWakeMode(i);
    }

    @Override // defpackage.yhc
    public void stop() {
        blockUntilConstructorFinished();
        this.d1.stop();
    }

    @Deprecated
    public static final class a {
        public final ExoPlayer.b a;

        @Deprecated
        public a(Context context) {
            this.a = new ExoPlayer.b(context);
        }

        @Deprecated
        public t build() {
            return this.a.w();
        }

        @vn1
        @Deprecated
        public a experimentalSetForegroundModeTimeoutMs(long j) {
            this.a.experimentalSetForegroundModeTimeoutMs(j);
            return this;
        }

        @vn1
        @Deprecated
        public a setAnalyticsCollector(pn pnVar) {
            this.a.setAnalyticsCollector(pnVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setAudioAttributes(dc0 dc0Var, boolean z) {
            this.a.setAudioAttributes(dc0Var, z);
            return this;
        }

        @vn1
        @Deprecated
        public a setBandwidthMeter(xn0 xn0Var) {
            this.a.setBandwidthMeter(xn0Var);
            return this;
        }

        @vn1
        @Deprecated
        @mkh
        public a setClock(v22 v22Var) {
            this.a.setClock(v22Var);
            return this;
        }

        @vn1
        @Deprecated
        public a setDetachSurfaceTimeoutMs(long j) {
            this.a.setDetachSurfaceTimeoutMs(j);
            return this;
        }

        @vn1
        @Deprecated
        public a setHandleAudioBecomingNoisy(boolean z) {
            this.a.setHandleAudioBecomingNoisy(z);
            return this;
        }

        @vn1
        @Deprecated
        public a setLivePlaybackSpeedControl(uy8 uy8Var) {
            this.a.setLivePlaybackSpeedControl(uy8Var);
            return this;
        }

        @vn1
        @Deprecated
        public a setLoadControl(j jVar) {
            this.a.setLoadControl(jVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setLooper(Looper looper) {
            this.a.setLooper(looper);
            return this;
        }

        @vn1
        @Deprecated
        public a setMediaSourceFactory(q8a.a aVar) {
            this.a.setMediaSourceFactory(aVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setPauseAtEndOfMediaItems(boolean z) {
            this.a.setPauseAtEndOfMediaItems(z);
            return this;
        }

        @vn1
        @Deprecated
        public a setPriorityTaskManager(@l1b muc mucVar) {
            this.a.setPriorityTaskManager(mucVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setReleaseTimeoutMs(long j) {
            this.a.setReleaseTimeoutMs(j);
            return this;
        }

        @vn1
        @Deprecated
        public a setSeekBackIncrementMs(@nu7(from = 1) long j) {
            this.a.setSeekBackIncrementMs(j);
            return this;
        }

        @vn1
        @Deprecated
        public a setSeekForwardIncrementMs(@nu7(from = 1) long j) {
            this.a.setSeekForwardIncrementMs(j);
            return this;
        }

        @vn1
        @Deprecated
        public a setSeekParameters(mbe mbeVar) {
            this.a.setSeekParameters(mbeVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setSkipSilenceEnabled(boolean z) {
            this.a.setSkipSilenceEnabled(z);
            return this;
        }

        @vn1
        @Deprecated
        public a setTrackSelector(dhg dhgVar) {
            this.a.setTrackSelector(dhgVar);
            return this;
        }

        @vn1
        @Deprecated
        public a setUseLazyPreparation(boolean z) {
            this.a.setUseLazyPreparation(z);
            return this;
        }

        @vn1
        @Deprecated
        public a setVideoChangeFrameRateStrategy(int i) {
            this.a.setVideoChangeFrameRateStrategy(i);
            return this;
        }

        @vn1
        @Deprecated
        public a setVideoScalingMode(int i) {
            this.a.setVideoScalingMode(i);
            return this;
        }

        @vn1
        @Deprecated
        public a setWakeMode(int i) {
            this.a.setWakeMode(i);
            return this;
        }

        @Deprecated
        public a(Context context, pjd pjdVar) {
            this.a = new ExoPlayer.b(context, pjdVar);
        }

        @Deprecated
        public a(Context context, u85 u85Var) {
            this.a = new ExoPlayer.b(context, new br3(context, u85Var));
        }

        @Deprecated
        public a(Context context, pjd pjdVar, u85 u85Var) {
            this.a = new ExoPlayer.b(context, pjdVar, new br3(context, u85Var));
        }

        @Deprecated
        public a(Context context, pjd pjdVar, dhg dhgVar, q8a.a aVar, j jVar, xn0 xn0Var, pn pnVar) {
            this.a = new ExoPlayer.b(context, pjdVar, aVar, dhgVar, jVar, xn0Var, pnVar);
        }
    }

    @Override // defpackage.yhc
    @l1b
    public p15 getPlayerError() {
        blockUntilConstructorFinished();
        return this.d1.getPlayerError();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(int i, q8a q8aVar) {
        blockUntilConstructorFinished();
        this.d1.addMediaSource(i, q8aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(int i, List<q8a> list) {
        blockUntilConstructorFinished();
        this.d1.addMediaSources(i, list);
    }

    @Override // defpackage.yhc
    public void clearVideoSurface(@l1b Surface surface) {
        blockUntilConstructorFinished();
        this.d1.clearVideoSurface(surface);
    }

    @Override // defpackage.yhc
    public void decreaseDeviceVolume(int i) {
        blockUntilConstructorFinished();
        this.d1.decreaseDeviceVolume(i);
    }

    @Override // defpackage.yhc
    public void increaseDeviceVolume(int i) {
        blockUntilConstructorFinished();
        this.d1.increaseDeviceVolume(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(q8a q8aVar) {
        blockUntilConstructorFinished();
        this.d1.prepare(q8aVar);
    }

    @Override // defpackage.yhc
    public void setDeviceMuted(boolean z, int i) {
        blockUntilConstructorFinished();
        this.d1.setDeviceMuted(z, i);
    }

    @Override // defpackage.yhc
    public void setDeviceVolume(int i, int i2) {
        blockUntilConstructorFinished();
        this.d1.setDeviceVolume(i, i2);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, int i, long j) {
        blockUntilConstructorFinished();
        this.d1.setMediaItems(list, i, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar, boolean z) {
        blockUntilConstructorFinished();
        this.d1.setMediaSource(q8aVar, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list, boolean z) {
        blockUntilConstructorFinished();
        this.d1.setMediaSources(list, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(q8a q8aVar, boolean z, boolean z2) {
        blockUntilConstructorFinished();
        this.d1.prepare(q8aVar, z, z2);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar, long j) {
        blockUntilConstructorFinished();
        this.d1.setMediaSource(q8aVar, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list, int i, long j) {
        blockUntilConstructorFinished();
        this.d1.setMediaSources(list, i, j);
    }

    public t(a aVar) {
        this(aVar.a);
    }

    public t(ExoPlayer.b bVar) {
        zp2 zp2Var = new zp2();
        this.e1 = zp2Var;
        try {
            this.d1 = new h(bVar, this);
            zp2Var.open();
        } catch (Throwable th) {
            this.e1.open();
            throw th;
        }
    }
}
