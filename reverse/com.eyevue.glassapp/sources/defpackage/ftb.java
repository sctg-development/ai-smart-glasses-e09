package defpackage;

import androidx.compose.ui.graphics.d;

/* JADX INFO: loaded from: classes.dex */
public interface ftb {
    void destroy();

    void drawLayer(@dza cp1 cp1Var, @k1b gx6 gx6Var);

    void invalidate();

    /* JADX INFO: renamed from: inverseTransform-58bKbWc */
    void mo166inverseTransform58bKbWc(@dza float[] fArr);

    /* JADX INFO: renamed from: isInLayer-k-4lQ0M */
    boolean mo167isInLayerk4lQ0M(long j);

    void mapBounds(@dza aqa aqaVar, boolean z);

    /* JADX INFO: renamed from: mapOffset-8S9VItk */
    long mo168mapOffset8S9VItk(long j, boolean z);

    /* JADX INFO: renamed from: move--gyyYBs */
    void mo169movegyyYBs(long j);

    /* JADX INFO: renamed from: resize-ozmzZPI */
    void mo170resizeozmzZPI(long j);

    void reuseLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var);

    /* JADX INFO: renamed from: transform-58bKbWc */
    void mo171transform58bKbWc(@dza float[] fArr);

    void updateDisplayList();

    void updateLayerProperties(@dza d dVar);
}
