package androidx.compose.ui.graphics;

import defpackage.bkd;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.js7;
import defpackage.k1b;
import defpackage.kx6;
import defpackage.lpe;
import defpackage.mhd;
import defpackage.qz3;
import defpackage.u1h;
import defpackage.uz3;
import defpackage.zcd;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    @dza
    @edf
    public static final androidx.compose.ui.e graphicsLayer(@dza androidx.compose.ui.e eVar, @dza gm6<? super c, u1h> gm6Var) {
        return eVar.then(new BlockGraphicsLayerElement(gm6Var));
    }

    @qz3(level = uz3.HIDDEN, message = "Replace with graphicsLayer that consumes shadow color parameters", replaceWith = @bkd(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    @edf
    /* JADX INFO: renamed from: graphicsLayer-2Xn7asI, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.e m550graphicsLayer2Xn7asI(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar) {
        return m552graphicsLayerAp8cVGQ(eVar, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, kx6.getDefaultShadowColor(), kx6.getDefaultShadowColor(), a.b.m547getAutoNrFUSI());
    }

    @dza
    @edf
    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ, reason: not valid java name */
    public static final androidx.compose.ui.e m552graphicsLayerAp8cVGQ(@dza androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, @dza lpe lpeVar, boolean z, @k1b mhd mhdVar, long j2, long j3, int i) {
        return eVar.then(new GraphicsLayerElement(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, i, null));
    }

    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m553graphicsLayerAp8cVGQ$default(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i, int i2, Object obj) {
        return m552graphicsLayerAp8cVGQ(eVar, (i2 & 1) != 0 ? 1.0f : f, (i2 & 2) != 0 ? 1.0f : f2, (i2 & 4) == 0 ? f3 : 1.0f, (i2 & 8) != 0 ? 0.0f : f4, (i2 & 16) != 0 ? 0.0f : f5, (i2 & 32) != 0 ? 0.0f : f6, (i2 & 64) != 0 ? 0.0f : f7, (i2 & 128) != 0 ? 0.0f : f8, (i2 & 256) == 0 ? f9 : 0.0f, (i2 & 512) != 0 ? 8.0f : f10, (i2 & 1024) != 0 ? f.b.m627getCenterSzJe1aQ() : j, (i2 & 2048) != 0 ? zcd.getRectangleShape() : lpeVar, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? null : mhdVar, (i2 & 16384) != 0 ? kx6.getDefaultShadowColor() : j2, (i2 & 32768) != 0 ? kx6.getDefaultShadowColor() : j3, (i2 & 65536) != 0 ? a.b.m547getAutoNrFUSI() : i);
    }

    @qz3(level = uz3.HIDDEN, message = "Replace with graphicsLayer that consumes a compositing strategy", replaceWith = @bkd(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor, CompositingStrategy.Auto)", imports = {"androidx.compose.ui.graphics"}))
    @edf
    /* JADX INFO: renamed from: graphicsLayer-pANQ8Wg, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.e m554graphicsLayerpANQ8Wg(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3) {
        return m552graphicsLayerAp8cVGQ(eVar, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, a.b.m547getAutoNrFUSI());
    }

    @qz3(level = uz3.HIDDEN, message = "Replace with graphicsLayer that consumes an optional RenderEffect parameter and shadow color parameters", replaceWith = @bkd(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    @edf
    /* JADX INFO: renamed from: graphicsLayer-sKFY_QE, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.e m556graphicsLayersKFY_QE(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z) {
        return m553graphicsLayerAp8cVGQ$default(eVar, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, null, 0L, 0L, 0, 114688, null);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e toolingGraphicsLayer(@dza androidx.compose.ui.e eVar) {
        return js7.isDebugInspectorInfoEnabled() ? eVar.then(m553graphicsLayerAp8cVGQ$default(androidx.compose.ui.e.m0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null)) : eVar;
    }
}
