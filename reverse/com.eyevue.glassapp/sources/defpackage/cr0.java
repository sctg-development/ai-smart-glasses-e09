package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class cr0 implements yhc {
    public final gcg.d c1 = new gcg.d();

    private int getRepeatModeForNavigation() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void ignoreSeek(int i) {
        a(-1, ij1.b, i, false);
    }

    private void repeatCurrentMediaItem(int i) {
        a(getCurrentMediaItemIndex(), ij1.b, i, true);
    }

    private void seekToCurrentItem(long j, int i) {
        a(getCurrentMediaItemIndex(), j, i, false);
    }

    private void seekToDefaultPositionInternal(int i, int i2) {
        a(i, ij1.b, i2, false);
    }

    private void seekToNextMediaItemInternal(int i) {
        int nextMediaItemIndex = getNextMediaItemIndex();
        if (nextMediaItemIndex == -1) {
            ignoreSeek(i);
        } else if (nextMediaItemIndex == getCurrentMediaItemIndex()) {
            repeatCurrentMediaItem(i);
        } else {
            seekToDefaultPositionInternal(nextMediaItemIndex, i);
        }
    }

    private void seekToOffset(long j, int i) {
        long currentPosition = getCurrentPosition() + j;
        long duration = getDuration();
        if (duration != ij1.b) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekToCurrentItem(Math.max(currentPosition, 0L), i);
    }

    private void seekToPreviousMediaItemInternal(int i) {
        int previousMediaItemIndex = getPreviousMediaItemIndex();
        if (previousMediaItemIndex == -1) {
            ignoreSeek(i);
        } else if (previousMediaItemIndex == getCurrentMediaItemIndex()) {
            repeatCurrentMediaItem(i);
        } else {
            seekToDefaultPositionInternal(previousMediaItemIndex, i);
        }
    }

    @de6
    public abstract void a(int i, long j, int i2, boolean z);

    @Override // defpackage.yhc
    public final void addMediaItem(int i, h1a h1aVar) {
        addMediaItems(i, qk7.of(h1aVar));
    }

    @Override // defpackage.yhc
    public final void addMediaItems(List<h1a> list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    @Override // defpackage.yhc
    public final boolean canAdvertiseSession() {
        return true;
    }

    @Override // defpackage.yhc
    public final void clearMediaItems() {
        removeMediaItems(0, Integer.MAX_VALUE);
    }

    @Override // defpackage.yhc
    public final int getBufferedPercentage() {
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == ij1.b || duration == ij1.b) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return x8h.constrainValue(x8h.percentInt(bufferedPosition, duration), 0, 100);
    }

    @Override // defpackage.yhc
    public final long getContentDuration() {
        gcg currentTimeline = getCurrentTimeline();
        return currentTimeline.isEmpty() ? ij1.b : currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).getDurationMs();
    }

    @Override // defpackage.yhc
    public final long getCurrentLiveOffset() {
        gcg currentTimeline = getCurrentTimeline();
        return (currentTimeline.isEmpty() || currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).f == ij1.b) ? ij1.b : (this.c1.getCurrentUnixTimeMs() - this.c1.f) - getContentPosition();
    }

    @Override // defpackage.yhc
    @l1b
    public final Object getCurrentManifest() {
        gcg currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).d;
    }

    @Override // defpackage.yhc
    @l1b
    public final h1a getCurrentMediaItem() {
        gcg currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).c;
    }

    @Override // defpackage.yhc
    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // defpackage.yhc
    public final h1a getMediaItemAt(int i) {
        return getCurrentTimeline().getWindow(i, this.c1).c;
    }

    @Override // defpackage.yhc
    public final int getMediaItemCount() {
        return getCurrentTimeline().getWindowCount();
    }

    @Override // defpackage.yhc
    public final int getNextMediaItemIndex() {
        gcg currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getNextWindowIndex(getCurrentMediaItemIndex(), getRepeatModeForNavigation(), getShuffleModeEnabled());
    }

    @Override // defpackage.yhc
    @Deprecated
    public final int getNextWindowIndex() {
        return getNextMediaItemIndex();
    }

    @Override // defpackage.yhc
    public final int getPreviousMediaItemIndex() {
        gcg currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getPreviousWindowIndex(getCurrentMediaItemIndex(), getRepeatModeForNavigation(), getShuffleModeEnabled());
    }

    @Override // defpackage.yhc
    @Deprecated
    public final int getPreviousWindowIndex() {
        return getPreviousMediaItemIndex();
    }

    @Override // defpackage.yhc
    public final boolean hasNextMediaItem() {
        return getNextMediaItemIndex() != -1;
    }

    @Override // defpackage.yhc
    public final boolean hasPreviousMediaItem() {
        return getPreviousMediaItemIndex() != -1;
    }

    @Override // defpackage.yhc
    public final boolean isCommandAvailable(int i) {
        return getAvailableCommands().contains(i);
    }

    @Override // defpackage.yhc
    public final boolean isCurrentMediaItemDynamic() {
        gcg currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).i;
    }

    @Override // defpackage.yhc
    public final boolean isCurrentMediaItemLive() {
        gcg currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).isLive();
    }

    @Override // defpackage.yhc
    public final boolean isCurrentMediaItemSeekable() {
        gcg currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).h;
    }

    @Override // defpackage.yhc
    @Deprecated
    public final boolean isCurrentWindowDynamic() {
        return isCurrentMediaItemDynamic();
    }

    @Override // defpackage.yhc
    @Deprecated
    public final boolean isCurrentWindowLive() {
        return isCurrentMediaItemLive();
    }

    @Override // defpackage.yhc
    @Deprecated
    public final boolean isCurrentWindowSeekable() {
        return isCurrentMediaItemSeekable();
    }

    @Override // defpackage.yhc
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    @Override // defpackage.yhc
    public final void moveMediaItem(int i, int i2) {
        if (i != i2) {
            moveMediaItems(i, i + 1, i2);
        }
    }

    @Override // defpackage.yhc
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // defpackage.yhc
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // defpackage.yhc
    public final void removeMediaItem(int i) {
        removeMediaItems(i, i + 1);
    }

    @Override // defpackage.yhc
    public final void replaceMediaItem(int i, h1a h1aVar) {
        replaceMediaItems(i, i + 1, qk7.of(h1aVar));
    }

    @Override // defpackage.yhc
    public final void seekBack() {
        seekToOffset(-getSeekBackIncrement(), 11);
    }

    @Override // defpackage.yhc
    public final void seekForward() {
        seekToOffset(getSeekForwardIncrement(), 12);
    }

    @Override // defpackage.yhc
    public final void seekTo(long j) {
        seekToCurrentItem(j, 5);
    }

    @Override // defpackage.yhc
    public final void seekToDefaultPosition() {
        seekToDefaultPositionInternal(getCurrentMediaItemIndex(), 4);
    }

    @Override // defpackage.yhc
    public final void seekToNext() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            ignoreSeek(9);
            return;
        }
        if (hasNextMediaItem()) {
            seekToNextMediaItemInternal(9);
        } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
            seekToDefaultPositionInternal(getCurrentMediaItemIndex(), 9);
        } else {
            ignoreSeek(9);
        }
    }

    @Override // defpackage.yhc
    public final void seekToNextMediaItem() {
        seekToNextMediaItemInternal(8);
    }

    @Override // defpackage.yhc
    public final void seekToPrevious() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            ignoreSeek(7);
            return;
        }
        boolean zHasPreviousMediaItem = hasPreviousMediaItem();
        if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
            if (zHasPreviousMediaItem) {
                seekToPreviousMediaItemInternal(7);
                return;
            } else {
                ignoreSeek(7);
                return;
            }
        }
        if (!zHasPreviousMediaItem || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
            seekToCurrentItem(0L, 7);
        } else {
            seekToPreviousMediaItemInternal(7);
        }
    }

    @Override // defpackage.yhc
    public final void seekToPreviousMediaItem() {
        seekToPreviousMediaItemInternal(6);
    }

    @Override // defpackage.yhc
    public final void setMediaItem(h1a h1aVar) {
        setMediaItems(qk7.of(h1aVar));
    }

    @Override // defpackage.yhc
    public final void setMediaItems(List<h1a> list) {
        setMediaItems(list, true);
    }

    @Override // defpackage.yhc
    public final void setPlaybackSpeed(float f) {
        setPlaybackParameters(getPlaybackParameters().withSpeed(f));
    }

    @Override // defpackage.yhc
    public final void addMediaItem(h1a h1aVar) {
        addMediaItems(qk7.of(h1aVar));
    }

    @Override // defpackage.yhc
    public final void seekTo(int i, long j) {
        a(i, j, 10, false);
    }

    @Override // defpackage.yhc
    public final void setMediaItem(h1a h1aVar, long j) {
        setMediaItems(qk7.of(h1aVar), 0, j);
    }

    @Override // defpackage.yhc
    public final void seekToDefaultPosition(int i) {
        seekToDefaultPositionInternal(i, 10);
    }

    @Override // defpackage.yhc
    public final void setMediaItem(h1a h1aVar, boolean z) {
        setMediaItems(qk7.of(h1aVar), z);
    }
}
