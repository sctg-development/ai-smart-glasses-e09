package defpackage;

import androidx.media3.common.a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class bi6 implements l45 {
    public final l45 c;

    public bi6(l45 l45Var) {
        this.c = l45Var;
    }

    @Override // defpackage.l45
    public void disable() {
        this.c.disable();
    }

    @Override // defpackage.l45
    public void enable() {
        this.c.enable();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bi6) {
            return this.c.equals(((bi6) obj).c);
        }
        return false;
    }

    @Override // defpackage.l45
    public int evaluateQueueSize(long j, List<? extends lz9> list) {
        return this.c.evaluateQueueSize(j, list);
    }

    @Override // defpackage.l45
    public boolean excludeTrack(int i, long j) {
        return this.c.excludeTrack(i, j);
    }

    @Override // defpackage.tgg
    public a getFormat(int i) {
        return this.c.getFormat(i);
    }

    @Override // defpackage.tgg
    public int getIndexInTrackGroup(int i) {
        return this.c.getIndexInTrackGroup(i);
    }

    @Override // defpackage.l45
    public long getLatestBitrateEstimate() {
        return this.c.getLatestBitrateEstimate();
    }

    @Override // defpackage.l45
    public a getSelectedFormat() {
        return this.c.getSelectedFormat();
    }

    @Override // defpackage.l45
    public int getSelectedIndex() {
        return this.c.getSelectedIndex();
    }

    @Override // defpackage.l45
    public int getSelectedIndexInTrackGroup() {
        return this.c.getSelectedIndexInTrackGroup();
    }

    @Override // defpackage.l45
    @l1b
    public Object getSelectionData() {
        return this.c.getSelectionData();
    }

    @Override // defpackage.l45
    public int getSelectionReason() {
        return this.c.getSelectionReason();
    }

    @Override // defpackage.tgg
    public lgg getTrackGroup() {
        return this.c.getTrackGroup();
    }

    @Override // defpackage.tgg
    public int getType() {
        return this.c.getType();
    }

    public l45 getWrappedInstance() {
        return this.c;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.tgg
    public int indexOf(a aVar) {
        return this.c.indexOf(aVar);
    }

    @Override // defpackage.l45
    public boolean isTrackExcluded(int i, long j) {
        return this.c.isTrackExcluded(i, j);
    }

    @Override // defpackage.tgg
    public int length() {
        return this.c.length();
    }

    @Override // defpackage.l45
    public void onDiscontinuity() {
        this.c.onDiscontinuity();
    }

    @Override // defpackage.l45
    public void onPlayWhenReadyChanged(boolean z) {
        this.c.onPlayWhenReadyChanged(z);
    }

    @Override // defpackage.l45
    public void onPlaybackSpeed(float f) {
        this.c.onPlaybackSpeed(f);
    }

    @Override // defpackage.l45
    public void onRebuffer() {
        this.c.onRebuffer();
    }

    @Override // defpackage.l45
    public boolean shouldCancelChunkLoad(long j, bx1 bx1Var, List<? extends lz9> list) {
        return this.c.shouldCancelChunkLoad(j, bx1Var, list);
    }

    @Override // defpackage.l45
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr) {
        this.c.updateSelectedTrack(j, j2, j3, list, mz9VarArr);
    }

    @Override // defpackage.tgg
    public int indexOf(int i) {
        return this.c.indexOf(i);
    }
}
