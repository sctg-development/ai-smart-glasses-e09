package defpackage;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class cw {
    @dza
    /* JADX INFO: renamed from: toAndroidVertexMode-JOOmi9M, reason: not valid java name */
    public static final Canvas.VertexMode m1107toAndroidVertexModeJOOmi9M(int i) {
        gdh.a aVar = gdh.b;
        if (gdh.m1949equalsimpl0(i, aVar.m1955getTrianglesc2xauaI())) {
            return Canvas.VertexMode.TRIANGLES;
        }
        if (gdh.m1949equalsimpl0(i, aVar.m1954getTriangleStripc2xauaI())) {
            return Canvas.VertexMode.TRIANGLE_STRIP;
        }
        return gdh.m1949equalsimpl0(i, aVar.m1953getTriangleFanc2xauaI()) ? Canvas.VertexMode.TRIANGLE_FAN : Canvas.VertexMode.TRIANGLES;
    }
}
