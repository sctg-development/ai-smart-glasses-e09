package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface l45 extends tgg {

    public static final class a {
        public static final String d = "ETSDefinition";
        public final lgg a;
        public final int[] b;
        public final int c;

        public a(lgg lggVar, int... iArr) {
            this(lggVar, iArr, 0);
        }

        public a(lgg lggVar, int[] iArr, int i) {
            if (iArr.length == 0) {
                q49.e(d, "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.a = lggVar;
            this.b = iArr;
            this.c = i;
        }
    }

    public interface b {
        l45[] createTrackSelections(a[] aVarArr, xn0 xn0Var, q8a.b bVar, gcg gcgVar);
    }

    void disable();

    void enable();

    int evaluateQueueSize(long j, List<? extends lz9> list);

    boolean excludeTrack(int i, long j);

    default long getLatestBitrateEstimate() {
        return -2147483647L;
    }

    androidx.media3.common.a getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @l1b
    Object getSelectionData();

    int getSelectionReason();

    boolean isTrackExcluded(int i, long j);

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z) {
    }

    void onPlaybackSpeed(float f);

    default void onRebuffer() {
    }

    default boolean shouldCancelChunkLoad(long j, bx1 bx1Var, List<? extends lz9> list) {
        return false;
    }

    void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr);
}
