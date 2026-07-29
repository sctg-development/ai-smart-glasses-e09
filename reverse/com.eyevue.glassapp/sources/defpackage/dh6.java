package defpackage;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class dh6 implements yhc {
    public final yhc c1;

    public static final class a implements yhc.g {
        public final dh6 a;
        public final yhc.g b;

        public a(dh6 dh6Var, yhc.g gVar) {
            this.a = dh6Var;
            this.b = gVar;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.equals(aVar.a)) {
                return this.b.equals(aVar.b);
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @Override // yhc.g
        public void onAudioAttributesChanged(dc0 dc0Var) {
            this.b.onAudioAttributesChanged(dc0Var);
        }

        @Override // yhc.g
        public void onAudioSessionIdChanged(int i) {
            this.b.onAudioSessionIdChanged(i);
        }

        @Override // yhc.g
        public void onAvailableCommandsChanged(yhc.c cVar) {
            this.b.onAvailableCommandsChanged(cVar);
        }

        @Override // yhc.g
        public void onCues(List<d93> list) {
            this.b.onCues(list);
        }

        @Override // yhc.g
        public void onDeviceInfoChanged(n14 n14Var) {
            this.b.onDeviceInfoChanged(n14Var);
        }

        @Override // yhc.g
        public void onDeviceVolumeChanged(int i, boolean z) {
            this.b.onDeviceVolumeChanged(i, z);
        }

        @Override // yhc.g
        public void onEvents(yhc yhcVar, yhc.f fVar) {
            this.b.onEvents(this.a, fVar);
        }

        @Override // yhc.g
        public void onIsLoadingChanged(boolean z) {
            this.b.onIsLoadingChanged(z);
        }

        @Override // yhc.g
        public void onIsPlayingChanged(boolean z) {
            this.b.onIsPlayingChanged(z);
        }

        @Override // yhc.g
        public void onLoadingChanged(boolean z) {
            this.b.onIsLoadingChanged(z);
        }

        @Override // yhc.g
        public void onMaxSeekToPreviousPositionChanged(long j) {
            this.b.onMaxSeekToPreviousPositionChanged(j);
        }

        @Override // yhc.g
        public void onMediaItemTransition(@l1b h1a h1aVar, int i) {
            this.b.onMediaItemTransition(h1aVar, i);
        }

        @Override // yhc.g
        public void onMediaMetadataChanged(q1a q1aVar) {
            this.b.onMediaMetadataChanged(q1aVar);
        }

        @Override // yhc.g
        public void onMetadata(ada adaVar) {
            this.b.onMetadata(adaVar);
        }

        @Override // yhc.g
        public void onPlayWhenReadyChanged(boolean z, int i) {
            this.b.onPlayWhenReadyChanged(z, i);
        }

        @Override // yhc.g
        public void onPlaybackParametersChanged(khc khcVar) {
            this.b.onPlaybackParametersChanged(khcVar);
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int i) {
            this.b.onPlaybackStateChanged(i);
        }

        @Override // yhc.g
        public void onPlaybackSuppressionReasonChanged(int i) {
            this.b.onPlaybackSuppressionReasonChanged(i);
        }

        @Override // yhc.g
        public void onPlayerError(hhc hhcVar) {
            this.b.onPlayerError(hhcVar);
        }

        @Override // yhc.g
        public void onPlayerErrorChanged(@l1b hhc hhcVar) {
            this.b.onPlayerErrorChanged(hhcVar);
        }

        @Override // yhc.g
        public void onPlayerStateChanged(boolean z, int i) {
            this.b.onPlayerStateChanged(z, i);
        }

        @Override // yhc.g
        public void onPlaylistMetadataChanged(q1a q1aVar) {
            this.b.onPlaylistMetadataChanged(q1aVar);
        }

        @Override // yhc.g
        public void onPositionDiscontinuity(int i) {
            this.b.onPositionDiscontinuity(i);
        }

        @Override // yhc.g
        public void onRenderedFirstFrame() {
            this.b.onRenderedFirstFrame();
        }

        @Override // yhc.g
        public void onRepeatModeChanged(int i) {
            this.b.onRepeatModeChanged(i);
        }

        @Override // yhc.g
        public void onSeekBackIncrementChanged(long j) {
            this.b.onSeekBackIncrementChanged(j);
        }

        @Override // yhc.g
        public void onSeekForwardIncrementChanged(long j) {
            this.b.onSeekForwardIncrementChanged(j);
        }

        @Override // yhc.g
        public void onShuffleModeEnabledChanged(boolean z) {
            this.b.onShuffleModeEnabledChanged(z);
        }

        @Override // yhc.g
        public void onSkipSilenceEnabledChanged(boolean z) {
            this.b.onSkipSilenceEnabledChanged(z);
        }

        @Override // yhc.g
        public void onSurfaceSizeChanged(int i, int i2) {
            this.b.onSurfaceSizeChanged(i, i2);
        }

        @Override // yhc.g
        public void onTimelineChanged(gcg gcgVar, int i) {
            this.b.onTimelineChanged(gcgVar, i);
        }

        @Override // yhc.g
        public void onTrackSelectionParametersChanged(zgg zggVar) {
            this.b.onTrackSelectionParametersChanged(zggVar);
        }

        @Override // yhc.g
        public void onTracksChanged(ihg ihgVar) {
            this.b.onTracksChanged(ihgVar);
        }

        @Override // yhc.g
        public void onVideoSizeChanged(ifh ifhVar) {
            this.b.onVideoSizeChanged(ifhVar);
        }

        @Override // yhc.g
        public void onVolumeChanged(float f) {
            this.b.onVolumeChanged(f);
        }

        @Override // yhc.g
        public void onCues(k93 k93Var) {
            this.b.onCues(k93Var);
        }

        @Override // yhc.g
        public void onPositionDiscontinuity(yhc.k kVar, yhc.k kVar2, int i) {
            this.b.onPositionDiscontinuity(kVar, kVar2, i);
        }
    }

    public dh6(yhc yhcVar) {
        this.c1 = yhcVar;
    }

    @Override // defpackage.yhc
    public void addListener(yhc.g gVar) {
        this.c1.addListener(new a(this, gVar));
    }

    @Override // defpackage.yhc
    public void addMediaItem(h1a h1aVar) {
        this.c1.addMediaItem(h1aVar);
    }

    @Override // defpackage.yhc
    public void addMediaItems(List<h1a> list) {
        this.c1.addMediaItems(list);
    }

    @Override // defpackage.yhc
    public boolean canAdvertiseSession() {
        return this.c1.canAdvertiseSession();
    }

    @Override // defpackage.yhc
    public void clearMediaItems() {
        this.c1.clearMediaItems();
    }

    @Override // defpackage.yhc
    public void clearVideoSurface() {
        this.c1.clearVideoSurface();
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        this.c1.clearVideoSurfaceHolder(surfaceHolder);
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceView(@l1b SurfaceView surfaceView) {
        this.c1.clearVideoSurfaceView(surfaceView);
    }

    @Override // defpackage.yhc
    public void clearVideoTextureView(@l1b TextureView textureView) {
        this.c1.clearVideoTextureView(textureView);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void decreaseDeviceVolume() {
        this.c1.decreaseDeviceVolume();
    }

    @Override // defpackage.yhc
    public Looper getApplicationLooper() {
        return this.c1.getApplicationLooper();
    }

    @Override // defpackage.yhc
    public dc0 getAudioAttributes() {
        return this.c1.getAudioAttributes();
    }

    @Override // defpackage.yhc
    public yhc.c getAvailableCommands() {
        return this.c1.getAvailableCommands();
    }

    @Override // defpackage.yhc
    public int getBufferedPercentage() {
        return this.c1.getBufferedPercentage();
    }

    @Override // defpackage.yhc
    public long getBufferedPosition() {
        return this.c1.getBufferedPosition();
    }

    @Override // defpackage.yhc
    public long getContentBufferedPosition() {
        return this.c1.getContentBufferedPosition();
    }

    @Override // defpackage.yhc
    public long getContentDuration() {
        return this.c1.getContentDuration();
    }

    @Override // defpackage.yhc
    public long getContentPosition() {
        return this.c1.getContentPosition();
    }

    @Override // defpackage.yhc
    public int getCurrentAdGroupIndex() {
        return this.c1.getCurrentAdGroupIndex();
    }

    @Override // defpackage.yhc
    public int getCurrentAdIndexInAdGroup() {
        return this.c1.getCurrentAdIndexInAdGroup();
    }

    @Override // defpackage.yhc
    public k93 getCurrentCues() {
        return this.c1.getCurrentCues();
    }

    @Override // defpackage.yhc
    public long getCurrentLiveOffset() {
        return this.c1.getCurrentLiveOffset();
    }

    @Override // defpackage.yhc
    @l1b
    public Object getCurrentManifest() {
        return this.c1.getCurrentManifest();
    }

    @Override // defpackage.yhc
    @l1b
    public h1a getCurrentMediaItem() {
        return this.c1.getCurrentMediaItem();
    }

    @Override // defpackage.yhc
    public int getCurrentMediaItemIndex() {
        return this.c1.getCurrentMediaItemIndex();
    }

    @Override // defpackage.yhc
    public int getCurrentPeriodIndex() {
        return this.c1.getCurrentPeriodIndex();
    }

    @Override // defpackage.yhc
    public long getCurrentPosition() {
        return this.c1.getCurrentPosition();
    }

    @Override // defpackage.yhc
    public gcg getCurrentTimeline() {
        return this.c1.getCurrentTimeline();
    }

    @Override // defpackage.yhc
    public ihg getCurrentTracks() {
        return this.c1.getCurrentTracks();
    }

    @Override // defpackage.yhc
    @Deprecated
    public int getCurrentWindowIndex() {
        return this.c1.getCurrentWindowIndex();
    }

    @Override // defpackage.yhc
    public n14 getDeviceInfo() {
        return this.c1.getDeviceInfo();
    }

    @Override // defpackage.yhc
    public int getDeviceVolume() {
        return this.c1.getDeviceVolume();
    }

    @Override // defpackage.yhc
    public long getDuration() {
        return this.c1.getDuration();
    }

    @Override // defpackage.yhc
    public long getMaxSeekToPreviousPosition() {
        return this.c1.getMaxSeekToPreviousPosition();
    }

    @Override // defpackage.yhc
    public h1a getMediaItemAt(int i) {
        return this.c1.getMediaItemAt(i);
    }

    @Override // defpackage.yhc
    public int getMediaItemCount() {
        return this.c1.getMediaItemCount();
    }

    @Override // defpackage.yhc
    public q1a getMediaMetadata() {
        return this.c1.getMediaMetadata();
    }

    @Override // defpackage.yhc
    public int getNextMediaItemIndex() {
        return this.c1.getNextMediaItemIndex();
    }

    @Override // defpackage.yhc
    @Deprecated
    public int getNextWindowIndex() {
        return this.c1.getNextWindowIndex();
    }

    @Override // defpackage.yhc
    public boolean getPlayWhenReady() {
        return this.c1.getPlayWhenReady();
    }

    @Override // defpackage.yhc
    public khc getPlaybackParameters() {
        return this.c1.getPlaybackParameters();
    }

    @Override // defpackage.yhc
    public int getPlaybackState() {
        return this.c1.getPlaybackState();
    }

    @Override // defpackage.yhc
    public int getPlaybackSuppressionReason() {
        return this.c1.getPlaybackSuppressionReason();
    }

    @Override // defpackage.yhc
    @l1b
    public hhc getPlayerError() {
        return this.c1.getPlayerError();
    }

    @Override // defpackage.yhc
    public q1a getPlaylistMetadata() {
        return this.c1.getPlaylistMetadata();
    }

    @Override // defpackage.yhc
    public int getPreviousMediaItemIndex() {
        return this.c1.getPreviousMediaItemIndex();
    }

    @Override // defpackage.yhc
    @Deprecated
    public int getPreviousWindowIndex() {
        return this.c1.getPreviousWindowIndex();
    }

    @Override // defpackage.yhc
    public int getRepeatMode() {
        return this.c1.getRepeatMode();
    }

    @Override // defpackage.yhc
    public long getSeekBackIncrement() {
        return this.c1.getSeekBackIncrement();
    }

    @Override // defpackage.yhc
    public long getSeekForwardIncrement() {
        return this.c1.getSeekForwardIncrement();
    }

    @Override // defpackage.yhc
    public boolean getShuffleModeEnabled() {
        return this.c1.getShuffleModeEnabled();
    }

    @Override // defpackage.yhc
    public w3f getSurfaceSize() {
        return this.c1.getSurfaceSize();
    }

    @Override // defpackage.yhc
    public long getTotalBufferedDuration() {
        return this.c1.getTotalBufferedDuration();
    }

    @Override // defpackage.yhc
    public zgg getTrackSelectionParameters() {
        return this.c1.getTrackSelectionParameters();
    }

    @Override // defpackage.yhc
    public ifh getVideoSize() {
        return this.c1.getVideoSize();
    }

    @Override // defpackage.yhc
    public float getVolume() {
        return this.c1.getVolume();
    }

    public yhc getWrappedPlayer() {
        return this.c1;
    }

    @Override // defpackage.yhc
    public boolean hasNextMediaItem() {
        return this.c1.hasNextMediaItem();
    }

    @Override // defpackage.yhc
    public boolean hasPreviousMediaItem() {
        return this.c1.hasPreviousMediaItem();
    }

    @Override // defpackage.yhc
    @Deprecated
    public void increaseDeviceVolume() {
        this.c1.increaseDeviceVolume();
    }

    @Override // defpackage.yhc
    public boolean isCommandAvailable(int i) {
        return this.c1.isCommandAvailable(i);
    }

    @Override // defpackage.yhc
    public boolean isCurrentMediaItemDynamic() {
        return this.c1.isCurrentMediaItemDynamic();
    }

    @Override // defpackage.yhc
    public boolean isCurrentMediaItemLive() {
        return this.c1.isCurrentMediaItemLive();
    }

    @Override // defpackage.yhc
    public boolean isCurrentMediaItemSeekable() {
        return this.c1.isCurrentMediaItemSeekable();
    }

    @Override // defpackage.yhc
    @Deprecated
    public boolean isCurrentWindowDynamic() {
        return this.c1.isCurrentWindowDynamic();
    }

    @Override // defpackage.yhc
    @Deprecated
    public boolean isCurrentWindowLive() {
        return this.c1.isCurrentWindowLive();
    }

    @Override // defpackage.yhc
    @Deprecated
    public boolean isCurrentWindowSeekable() {
        return this.c1.isCurrentWindowSeekable();
    }

    @Override // defpackage.yhc
    public boolean isDeviceMuted() {
        return this.c1.isDeviceMuted();
    }

    @Override // defpackage.yhc
    public boolean isLoading() {
        return this.c1.isLoading();
    }

    @Override // defpackage.yhc
    public boolean isPlaying() {
        return this.c1.isPlaying();
    }

    @Override // defpackage.yhc
    public boolean isPlayingAd() {
        return this.c1.isPlayingAd();
    }

    @Override // defpackage.yhc
    public void moveMediaItem(int i, int i2) {
        this.c1.moveMediaItem(i, i2);
    }

    @Override // defpackage.yhc
    public void moveMediaItems(int i, int i2, int i3) {
        this.c1.moveMediaItems(i, i2, i3);
    }

    @Override // defpackage.yhc
    public void pause() {
        this.c1.pause();
    }

    @Override // defpackage.yhc
    public void play() {
        this.c1.play();
    }

    @Override // defpackage.yhc
    public void prepare() {
        this.c1.prepare();
    }

    @Override // defpackage.yhc
    public void release() {
        this.c1.release();
    }

    @Override // defpackage.yhc
    public void removeListener(yhc.g gVar) {
        this.c1.removeListener(new a(this, gVar));
    }

    @Override // defpackage.yhc
    public void removeMediaItem(int i) {
        this.c1.removeMediaItem(i);
    }

    @Override // defpackage.yhc
    public void removeMediaItems(int i, int i2) {
        this.c1.removeMediaItems(i, i2);
    }

    @Override // defpackage.yhc
    public void replaceMediaItem(int i, h1a h1aVar) {
        this.c1.replaceMediaItem(i, h1aVar);
    }

    @Override // defpackage.yhc
    public void replaceMediaItems(int i, int i2, List<h1a> list) {
        this.c1.replaceMediaItems(i, i2, list);
    }

    @Override // defpackage.yhc
    public void seekBack() {
        this.c1.seekBack();
    }

    @Override // defpackage.yhc
    public void seekForward() {
        this.c1.seekForward();
    }

    @Override // defpackage.yhc
    public void seekTo(long j) {
        this.c1.seekTo(j);
    }

    @Override // defpackage.yhc
    public void seekToDefaultPosition() {
        this.c1.seekToDefaultPosition();
    }

    @Override // defpackage.yhc
    public void seekToNext() {
        this.c1.seekToNext();
    }

    @Override // defpackage.yhc
    public void seekToNextMediaItem() {
        this.c1.seekToNextMediaItem();
    }

    @Override // defpackage.yhc
    public void seekToPrevious() {
        this.c1.seekToPrevious();
    }

    @Override // defpackage.yhc
    public void seekToPreviousMediaItem() {
        this.c1.seekToPreviousMediaItem();
    }

    @Override // defpackage.yhc
    public void setAudioAttributes(dc0 dc0Var, boolean z) {
        this.c1.setAudioAttributes(dc0Var, z);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceMuted(boolean z) {
        this.c1.setDeviceMuted(z);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceVolume(int i) {
        this.c1.setDeviceVolume(i);
    }

    @Override // defpackage.yhc
    public void setMediaItem(h1a h1aVar) {
        this.c1.setMediaItem(h1aVar);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list) {
        this.c1.setMediaItems(list);
    }

    @Override // defpackage.yhc
    public void setPlayWhenReady(boolean z) {
        this.c1.setPlayWhenReady(z);
    }

    @Override // defpackage.yhc
    public void setPlaybackParameters(khc khcVar) {
        this.c1.setPlaybackParameters(khcVar);
    }

    @Override // defpackage.yhc
    public void setPlaybackSpeed(float f) {
        this.c1.setPlaybackSpeed(f);
    }

    @Override // defpackage.yhc
    public void setPlaylistMetadata(q1a q1aVar) {
        this.c1.setPlaylistMetadata(q1aVar);
    }

    @Override // defpackage.yhc
    public void setRepeatMode(int i) {
        this.c1.setRepeatMode(i);
    }

    @Override // defpackage.yhc
    public void setShuffleModeEnabled(boolean z) {
        this.c1.setShuffleModeEnabled(z);
    }

    @Override // defpackage.yhc
    public void setTrackSelectionParameters(zgg zggVar) {
        this.c1.setTrackSelectionParameters(zggVar);
    }

    @Override // defpackage.yhc
    public void setVideoSurface(@l1b Surface surface) {
        this.c1.setVideoSurface(surface);
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        this.c1.setVideoSurfaceHolder(surfaceHolder);
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceView(@l1b SurfaceView surfaceView) {
        this.c1.setVideoSurfaceView(surfaceView);
    }

    @Override // defpackage.yhc
    public void setVideoTextureView(@l1b TextureView textureView) {
        this.c1.setVideoTextureView(textureView);
    }

    @Override // defpackage.yhc
    public void setVolume(float f) {
        this.c1.setVolume(f);
    }

    @Override // defpackage.yhc
    public void stop() {
        this.c1.stop();
    }

    @Override // defpackage.yhc
    public void addMediaItem(int i, h1a h1aVar) {
        this.c1.addMediaItem(i, h1aVar);
    }

    @Override // defpackage.yhc
    public void addMediaItems(int i, List<h1a> list) {
        this.c1.addMediaItems(i, list);
    }

    @Override // defpackage.yhc
    public void clearVideoSurface(@l1b Surface surface) {
        this.c1.clearVideoSurface(surface);
    }

    @Override // defpackage.yhc
    public void decreaseDeviceVolume(int i) {
        this.c1.decreaseDeviceVolume(i);
    }

    @Override // defpackage.yhc
    public void increaseDeviceVolume(int i) {
        this.c1.increaseDeviceVolume(i);
    }

    @Override // defpackage.yhc
    public void seekTo(int i, long j) {
        this.c1.seekTo(i, j);
    }

    @Override // defpackage.yhc
    public void seekToDefaultPosition(int i) {
        this.c1.seekToDefaultPosition(i);
    }

    @Override // defpackage.yhc
    public void setDeviceMuted(boolean z, int i) {
        this.c1.setDeviceMuted(z, i);
    }

    @Override // defpackage.yhc
    public void setDeviceVolume(int i, int i2) {
        this.c1.setDeviceVolume(i, i2);
    }

    @Override // defpackage.yhc
    public void setMediaItem(h1a h1aVar, long j) {
        this.c1.setMediaItem(h1aVar, j);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, boolean z) {
        this.c1.setMediaItems(list, z);
    }

    @Override // defpackage.yhc
    public void setMediaItem(h1a h1aVar, boolean z) {
        this.c1.setMediaItem(h1aVar, z);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, int i, long j) {
        this.c1.setMediaItems(list, i, j);
    }
}
