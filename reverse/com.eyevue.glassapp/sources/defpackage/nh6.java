package defpackage;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class nh6 extends hwe {
    public final yhc.g l1;
    public yhc m1;
    public b n1;
    public ada o1;
    public int p1;
    public int q1;
    public long r1;
    public boolean s1;

    public static final class b {
        public final hwe.b a;
        public final hwe.b b;
        public final hwe.b c;
        public final hwe.b d;
        public final hwe.b e;

        public b(final yhc yhcVar) {
            Objects.requireNonNull(yhcVar);
            this.a = new hwe.b(new hwe.g() { // from class: oh6
                @Override // hwe.g
                public final long get() {
                    return yhcVar.getCurrentPosition();
                }
            });
            this.b = new hwe.b(new hwe.g() { // from class: ph6
                @Override // hwe.g
                public final long get() {
                    return yhcVar.getBufferedPosition();
                }
            });
            this.c = new hwe.b(new hwe.g() { // from class: qh6
                @Override // hwe.g
                public final long get() {
                    return yhcVar.getContentPosition();
                }
            });
            this.d = new hwe.b(new hwe.g() { // from class: rh6
                @Override // hwe.g
                public final long get() {
                    return yhcVar.getContentBufferedPosition();
                }
            });
            this.e = new hwe.b(new hwe.g() { // from class: sh6
                @Override // hwe.g
                public final long get() {
                    return yhcVar.getTotalBufferedDuration();
                }
            });
        }

        public void disconnect(long j, long j2) {
            this.a.disconnect(j);
            this.b.disconnect(j);
            this.c.disconnect(j2);
            this.d.disconnect(j2);
            this.e.disconnect(0L);
        }
    }

    public class c implements yhc.g {
        private c() {
        }

        @Override // yhc.g
        public void onEvents(yhc yhcVar, yhc.f fVar) {
            nh6.this.Q0();
        }

        @Override // yhc.g
        public void onMetadata(ada adaVar) {
            nh6.this.o1 = adaVar;
        }

        @Override // yhc.g
        public void onPlayWhenReadyChanged(boolean z, int i) {
            nh6.this.p1 = i;
        }

        @Override // yhc.g
        public void onPositionDiscontinuity(yhc.k kVar, yhc.k kVar2, int i) {
            nh6.this.q1 = i;
            nh6.this.r1 = kVar2.g;
            nh6.this.n1.disconnect(kVar.g, kVar.h);
            nh6 nh6Var = nh6.this;
            nh6Var.n1 = new b(nh6Var.m1);
        }

        @Override // yhc.g
        public void onRenderedFirstFrame() {
            nh6.this.s1 = true;
        }
    }

    public nh6(yhc yhcVar) {
        super(yhcVar.getApplicationLooper());
        initializeForwardingState(yhcVar);
        c cVar = new c();
        this.l1 = cVar;
        yhcVar.addListener(cVar);
    }

    @su4({"player", "lastTimedMetadata", "playWhenReadyChangeReason", "pendingDiscontinuityReason", "livePositionSuppliers"})
    private void initializeForwardingState(yhc yhcVar) {
        this.m1 = yhcVar;
        this.o1 = new ada(ij1.b, new ada.a[0]);
        this.p1 = 1;
        this.q1 = 5;
        this.n1 = new b(yhcVar);
    }

    @Override // defpackage.hwe
    public lx8<?> A0(int i, int i2) {
        if (i2 == i + 1) {
            this.m1.removeMediaItem(i);
        } else {
            this.m1.removeMediaItems(i, i2);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> B0(int i, int i2, List<h1a> list) {
        if (i2 == i + 1 && list.size() == 1) {
            this.m1.replaceMediaItem(i, list.get(0));
        } else {
            this.m1.replaceMediaItems(i, i2, list);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> C0(int i, long j, int i2) {
        switch (i2) {
            case 4:
                this.m1.seekToDefaultPosition();
                break;
            case 5:
                this.m1.seekTo(j);
                break;
            case 6:
                this.m1.seekToPreviousMediaItem();
                break;
            case 7:
                this.m1.seekToPrevious();
                break;
            case 8:
                this.m1.seekToNextMediaItem();
                break;
            case 9:
                this.m1.seekToNext();
                break;
            case 10:
                if (i != -1) {
                    this.m1.seekTo(i, j);
                }
                break;
            case 11:
                this.m1.seekBack();
                break;
            case 12:
                this.m1.seekForward();
                break;
            default:
                throw new IllegalStateException();
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> D0(dc0 dc0Var, boolean z) {
        this.m1.setAudioAttributes(dc0Var, z);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> E0(boolean z, int i) {
        if (this.m1.isCommandAvailable(34)) {
            this.m1.setDeviceMuted(z, i);
        } else {
            this.m1.setDeviceMuted(z);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> F0(int i, int i2) {
        if (this.m1.isCommandAvailable(33)) {
            this.m1.setDeviceVolume(i, i2);
        } else {
            this.m1.setDeviceVolume(i);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> G0(List<h1a> list, int i, long j) {
        boolean z = list.size() == 1 && this.m1.isCommandAvailable(31);
        if (i == -1) {
            if (z) {
                this.m1.setMediaItem(list.get(0));
            } else {
                this.m1.setMediaItems(list);
            }
        } else if (z) {
            this.m1.setMediaItem(list.get(0), j);
        } else {
            this.m1.setMediaItems(list, i, j);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> H0(boolean z) {
        this.m1.setPlayWhenReady(z);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> I0(khc khcVar) {
        this.m1.setPlaybackParameters(khcVar);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> J0(q1a q1aVar) {
        this.m1.setPlaylistMetadata(q1aVar);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> K0(int i) {
        this.m1.setRepeatMode(i);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> L0(boolean z) {
        this.m1.setShuffleModeEnabled(z);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> M0(zgg zggVar) {
        this.m1.setTrackSelectionParameters(zggVar);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> N0(Object obj) {
        if (obj instanceof SurfaceView) {
            this.m1.setVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.m1.setVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.m1.setVideoSurfaceHolder((SurfaceHolder) obj);
        } else {
            if (!(obj instanceof Surface)) {
                throw new IllegalStateException();
            }
            this.m1.setVideoSurface((Surface) obj);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> O0(float f) {
        this.m1.setVolume(f);
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> P0() {
        this.m1.stop();
        return np6.immediateVoidFuture();
    }

    public final yhc Z0() {
        return this.m1;
    }

    public final void a1(yhc yhcVar) {
        yhc yhcVar2 = this.m1;
        if (yhcVar2 == yhcVar) {
            return;
        }
        if (yhcVar.getApplicationLooper() != yhcVar2.getApplicationLooper()) {
            throw new IllegalArgumentException("Trying to swap players with non-matching loopers.");
        }
        yhcVar2.removeListener(this.l1);
        yhcVar.addListener(this.l1);
        initializeForwardingState(yhcVar);
        this.r1 = yhcVar.getCurrentPosition();
        Q0();
    }

    @Override // defpackage.hwe
    public hwe.h s0() {
        hwe.h.a aVar = new hwe.h.a();
        b bVar = this.n1;
        if (this.m1.isCommandAvailable(16)) {
            aVar.setAdBufferedPositionMs(bVar.b);
            aVar.setAdPositionMs(bVar.a);
        }
        if (this.m1.isCommandAvailable(21)) {
            aVar.setAudioAttributes(this.m1.getAudioAttributes());
        }
        aVar.setAvailableCommands(this.m1.getAvailableCommands());
        if (this.m1.isCommandAvailable(16)) {
            aVar.setContentBufferedPositionMs(bVar.d);
            aVar.setContentPositionMs(bVar.c);
            if (this.m1.isCommandAvailable(17)) {
                aVar.setCurrentAd(this.m1.getCurrentAdGroupIndex(), this.m1.getCurrentAdIndexInAdGroup());
            }
        }
        if (this.m1.isCommandAvailable(28)) {
            aVar.setCurrentCues(this.m1.getCurrentCues());
        }
        if (this.m1.isCommandAvailable(17)) {
            aVar.setCurrentMediaItemIndex(this.m1.getCurrentMediaItemIndex());
        }
        aVar.setDeviceInfo(this.m1.getDeviceInfo());
        if (this.m1.isCommandAvailable(23)) {
            aVar.setDeviceVolume(this.m1.getDeviceVolume());
            aVar.setIsDeviceMuted(this.m1.isDeviceMuted());
        }
        aVar.setIsLoading(this.m1.isLoading());
        aVar.setMaxSeekToPreviousPositionMs(this.m1.getMaxSeekToPreviousPosition());
        if (this.s1) {
            aVar.setNewlyRenderedFirstFrame(true);
            this.s1 = false;
        }
        aVar.setPlaybackParameters(this.m1.getPlaybackParameters());
        aVar.setPlaybackState(this.m1.getPlaybackState());
        aVar.setPlaybackSuppressionReason(this.m1.getPlaybackSuppressionReason());
        aVar.setPlayerError(this.m1.getPlayerError());
        if (this.m1.isCommandAvailable(17)) {
            aVar.setPlaylist(this.m1.getCurrentTimeline(), this.m1.isCommandAvailable(30) ? this.m1.getCurrentTracks() : ihg.b, this.m1.isCommandAvailable(18) ? this.m1.getMediaMetadata() : null);
        }
        if (this.m1.isCommandAvailable(18)) {
            aVar.setPlaylistMetadata(this.m1.getPlaylistMetadata());
        }
        aVar.setPlayWhenReady(this.m1.getPlayWhenReady(), this.p1);
        long j = this.r1;
        if (j != ij1.b) {
            aVar.setPositionDiscontinuity(this.q1, j);
            this.r1 = ij1.b;
        }
        aVar.setRepeatMode(this.m1.getRepeatMode());
        aVar.setSeekBackIncrementMs(this.m1.getSeekBackIncrement());
        aVar.setSeekForwardIncrementMs(this.m1.getSeekForwardIncrement());
        aVar.setShuffleModeEnabled(this.m1.getShuffleModeEnabled());
        aVar.setSurfaceSize(this.m1.getSurfaceSize());
        aVar.setTimedMetadata(this.o1);
        if (this.m1.isCommandAvailable(16)) {
            aVar.setTotalBufferedDurationMs(bVar.e);
        }
        aVar.setTrackSelectionParameters(this.m1.getTrackSelectionParameters());
        aVar.setVideoSize(this.m1.getVideoSize());
        if (this.m1.isCommandAvailable(22)) {
            aVar.setVolume(this.m1.getVolume());
        }
        return aVar.build();
    }

    @Override // defpackage.hwe
    public lx8<?> t0(int i, List<h1a> list) {
        if (list.size() == 1) {
            this.m1.addMediaItem(i, list.get(0));
        } else {
            this.m1.addMediaItems(i, list);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> u0(@l1b Object obj) {
        if (obj instanceof SurfaceView) {
            this.m1.clearVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.m1.clearVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.m1.clearVideoSurfaceHolder((SurfaceHolder) obj);
        } else if (obj instanceof Surface) {
            this.m1.clearVideoSurface((Surface) obj);
        } else {
            if (obj != null) {
                throw new IllegalStateException();
            }
            this.m1.clearVideoSurface();
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> v0(int i) {
        if (this.m1.isCommandAvailable(34)) {
            this.m1.decreaseDeviceVolume(i);
        } else {
            this.m1.decreaseDeviceVolume();
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> w0(int i) {
        if (this.m1.isCommandAvailable(34)) {
            this.m1.increaseDeviceVolume(i);
        } else {
            this.m1.increaseDeviceVolume();
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> x0(int i, int i2, int i3) {
        if (i2 == i + 1) {
            this.m1.moveMediaItem(i, i3);
        } else {
            this.m1.moveMediaItems(i, i2, i3);
        }
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> y0() {
        this.m1.prepare();
        return np6.immediateVoidFuture();
    }

    @Override // defpackage.hwe
    public lx8<?> z0() {
        this.m1.release();
        return np6.immediateVoidFuture();
    }
}
