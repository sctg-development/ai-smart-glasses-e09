package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
public class npe {
    public final zpe[] a = new zpe[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final zpe g = new zpe();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    public static class a {
        public static final npe a = new npe();

        private a() {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public interface b {
        void onCornerPathCreated(zpe zpeVar, Matrix matrix, int i);

        void onEdgePathCreated(zpe zpeVar, Matrix matrix, int i);
    }

    public static final class c {

        @kya
        public final mpe a;

        @kya
        public final Path b;

        @kya
        public final RectF c;

        @l1b
        public final b d;
        public final float e;

        public c(@kya mpe mpeVar, float f, RectF rectF, @l1b b bVar, Path path) {
            this.d = bVar;
            this.a = mpeVar;
            this.e = f;
            this.c = rectF;
            this.b = path;
        }
    }

    public npe() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new zpe();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    private float angleOfEdge(int i) {
        return ((i + 1) % 4) * 90;
    }

    private void appendCornerPath(@kya c cVar, int i) {
        this.h[0] = this.a[i].e();
        this.h[1] = this.a[i].f();
        this.b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = cVar.b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].applyToPath(this.b[i], cVar.b);
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.onCornerPathCreated(this.a[i], this.b[i], i);
        }
    }

    private void appendEdgePath(@kya c cVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.a[i].c();
        this.h[1] = this.a[i].d();
        this.b[i].mapPoints(this.h);
        this.i[0] = this.a[i2].e();
        this.i[1] = this.a[i2].f();
        this.b[i2].mapPoints(this.i);
        float[] fArr = this.h;
        float f = fArr[0];
        float[] fArr2 = this.i;
        float fMax = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float edgeCenterForIndex = getEdgeCenterForIndex(cVar.c, i);
        this.g.reset(0.0f, 0.0f);
        eo4 edgeTreatmentForIndex = getEdgeTreatmentForIndex(i, cVar.a);
        edgeTreatmentForIndex.getEdgePath(fMax, edgeCenterForIndex, cVar.e, this.g);
        this.j.reset();
        this.g.applyToPath(this.c[i], this.j);
        if (this.l && (edgeTreatmentForIndex.a() || pathOverlapsCorner(this.j, i) || pathOverlapsCorner(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.e();
            this.h[1] = this.g.f();
            this.c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr3 = this.h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.g.applyToPath(this.c[i], this.e);
        } else {
            this.g.applyToPath(this.c[i], cVar.b);
        }
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.onEdgePathCreated(this.g, this.c[i], i);
        }
    }

    private void getCoordinatesOfCorner(int i, @kya RectF rectF, @kya PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private r03 getCornerSizeForIndex(int i, @kya mpe mpeVar) {
        if (i == 1) {
            return mpeVar.getBottomRightCornerSize();
        }
        if (i != 2) {
            return i != 3 ? mpeVar.getTopRightCornerSize() : mpeVar.getTopLeftCornerSize();
        }
        return mpeVar.getBottomLeftCornerSize();
    }

    private u03 getCornerTreatmentForIndex(int i, @kya mpe mpeVar) {
        if (i == 1) {
            return mpeVar.getBottomRightCorner();
        }
        if (i != 2) {
            return i != 3 ? mpeVar.getTopRightCorner() : mpeVar.getTopLeftCorner();
        }
        return mpeVar.getBottomLeftCorner();
    }

    private float getEdgeCenterForIndex(@kya RectF rectF, int i) {
        float[] fArr = this.h;
        zpe zpeVar = this.a[i];
        fArr[0] = zpeVar.c;
        fArr[1] = zpeVar.d;
        this.b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
    }

    private eo4 getEdgeTreatmentForIndex(int i, @kya mpe mpeVar) {
        if (i == 1) {
            return mpeVar.getBottomEdge();
        }
        if (i != 2) {
            return i != 3 ? mpeVar.getRightEdge() : mpeVar.getTopEdge();
        }
        return mpeVar.getLeftEdge();
    }

    @kya
    @xzg
    @fpd({fpd.a.LIBRARY_GROUP})
    public static npe getInstance() {
        return a.a;
    }

    @smd(19)
    private boolean pathOverlapsCorner(Path path, int i) {
        this.k.reset();
        this.a[i].applyToPath(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void setCornerPathAndTransform(@kya c cVar, int i) {
        getCornerTreatmentForIndex(i, cVar.a).getCornerPath(this.a[i], 90.0f, cVar.e, cVar.c, getCornerSizeForIndex(i, cVar.a));
        float fAngleOfEdge = angleOfEdge(i);
        this.b[i].reset();
        getCoordinatesOfCorner(i, cVar.c, this.d);
        Matrix matrix = this.b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i].preRotate(fAngleOfEdge);
    }

    private void setEdgePathAndTransform(int i) {
        this.h[0] = this.a[i].c();
        this.h[1] = this.a[i].d();
        this.b[i].mapPoints(this.h);
        float fAngleOfEdge = angleOfEdge(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(fAngleOfEdge);
    }

    public void a(boolean z) {
        this.l = z;
    }

    public void calculatePath(mpe mpeVar, float f, RectF rectF, @kya Path path) {
        calculatePath(mpeVar, f, rectF, null, path);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void calculatePath(mpe mpeVar, float f, RectF rectF, b bVar, @kya Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(mpeVar, f, rectF, bVar, path);
        for (int i = 0; i < 4; i++) {
            setCornerPathAndTransform(cVar, i);
            setEdgePathAndTransform(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            appendCornerPath(cVar, i2);
            appendEdgePath(cVar, i2);
        }
        path.close();
        this.e.close();
        if (this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path.Op.UNION);
    }
}
