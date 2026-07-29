package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,435:1\n38#2,5:436\n38#2,5:441\n33#3,6:446\n*S KotlinDebug\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n*L\n154#1:436,5\n242#1:441,5\n319#1:446,6\n*E\n"})
@o1d
public final class aq implements cp1 {

    @dza
    public Canvas a = bq.a;

    @k1b
    public Rect b;

    @k1b
    public Rect c;

    private final void drawLines(List<kib> list, pvb pvbVar, int i) {
        if (list.size() >= 2) {
            Paint paintAsFrameworkPaint = pvbVar.asFrameworkPaint();
            int i2 = 0;
            while (i2 < list.size() - 1) {
                long jM2909unboximpl = list.get(i2).m2909unboximpl();
                long jM2909unboximpl2 = list.get(i2 + 1).m2909unboximpl();
                this.a.drawLine(kib.m2899getXimpl(jM2909unboximpl), kib.m2900getYimpl(jM2909unboximpl), kib.m2899getXimpl(jM2909unboximpl2), kib.m2900getYimpl(jM2909unboximpl2), paintAsFrameworkPaint);
                i2 += i;
            }
        }
    }

    private final void drawPoints(List<kib> list, pvb pvbVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            long jM2909unboximpl = list.get(i).m2909unboximpl();
            this.a.drawPoint(kib.m2899getXimpl(jM2909unboximpl), kib.m2900getYimpl(jM2909unboximpl), pvbVar.asFrameworkPaint());
        }
    }

    private final void drawRawLines(float[] fArr, pvb pvbVar, int i) {
        if (fArr.length < 4 || fArr.length % 2 != 0) {
            return;
        }
        Paint paintAsFrameworkPaint = pvbVar.asFrameworkPaint();
        int i2 = 0;
        while (i2 < fArr.length - 3) {
            this.a.drawLine(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3], paintAsFrameworkPaint);
            i2 += i * 2;
        }
    }

    private final void drawRawPoints(float[] fArr, pvb pvbVar, int i) {
        if (fArr.length % 2 == 0) {
            Paint paintAsFrameworkPaint = pvbVar.asFrameworkPaint();
            int i2 = 0;
            while (i2 < fArr.length - 1) {
                this.a.drawPoint(fArr[i2], fArr[i2 + 1], paintAsFrameworkPaint);
                i2 += i;
            }
        }
    }

    @o1d
    public static /* synthetic */ void getInternalCanvas$annotations() {
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
    public void mo751clipPathmtrdDE(@dza w1c w1cVar, int i) {
        Canvas canvas = this.a;
        if (!(w1cVar instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((au) w1cVar).getInternalPath(), m761toRegionOp7u2Bmg(i));
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
    public void mo752clipRectN_I0leg(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, m761toRegionOp7u2Bmg(i));
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: concat-58bKbWc, reason: not valid java name */
    public void mo753concat58bKbWc(@dza float[] fArr) {
        if (qq9.m4004isIdentity58bKbWc(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        pt.m3873setFromEL8BTi8(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.cp1
    public void disableZ() {
        bq1.a.enableZ(this.a, false);
    }

    @Override // defpackage.cp1
    public void drawArc(float f, float f2, float f3, float f4, float f5, float f6, boolean z, @dza pvb pvbVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, z, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawCircle-9KIMszo, reason: not valid java name */
    public void mo754drawCircle9KIMszo(long j, float f, @dza pvb pvbVar) {
        this.a.drawCircle(kib.m2899getXimpl(j), kib.m2900getYimpl(j), f, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawImage-d-4ec7I, reason: not valid java name */
    public void mo755drawImaged4ec7I(@dza uf7 uf7Var, long j, @dza pvb pvbVar) {
        this.a.drawBitmap(bt.asAndroidBitmap(uf7Var), kib.m2899getXimpl(j), kib.m2900getYimpl(j), pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawImageRect-HPBpro0, reason: not valid java name */
    public void mo756drawImageRectHPBpro0(@dza uf7 uf7Var, long j, long j2, long j3, long j4, @dza pvb pvbVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapAsAndroidBitmap = bt.asAndroidBitmap(uf7Var);
        Rect rect = this.b;
        t08.checkNotNull(rect);
        rect.left = gu7.m2079getXimpl(j);
        rect.top = gu7.m2080getYimpl(j);
        rect.right = gu7.m2079getXimpl(j) + xu7.m5248getWidthimpl(j2);
        rect.bottom = gu7.m2080getYimpl(j) + xu7.m5247getHeightimpl(j2);
        u1h u1hVar = u1h.a;
        Rect rect2 = this.c;
        t08.checkNotNull(rect2);
        rect2.left = gu7.m2079getXimpl(j3);
        rect2.top = gu7.m2080getYimpl(j3);
        rect2.right = gu7.m2079getXimpl(j3) + xu7.m5248getWidthimpl(j4);
        rect2.bottom = gu7.m2080getYimpl(j3) + xu7.m5247getHeightimpl(j4);
        canvas.drawBitmap(bitmapAsAndroidBitmap, rect, rect2, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawLine-Wko1d7g, reason: not valid java name */
    public void mo757drawLineWko1d7g(long j, long j2, @dza pvb pvbVar) {
        this.a.drawLine(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    public void drawOval(float f, float f2, float f3, float f4, @dza pvb pvbVar) {
        this.a.drawOval(f, f2, f3, f4, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    public void drawPath(@dza w1c w1cVar, @dza pvb pvbVar) {
        Canvas canvas = this.a;
        if (!(w1cVar instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((au) w1cVar).getInternalPath(), pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawPoints-O7TthRY, reason: not valid java name */
    public void mo758drawPointsO7TthRY(int i, @dza List<kib> list, @dza pvb pvbVar) {
        wjc.a aVar = wjc.b;
        if (wjc.m5116equalsimpl0(i, aVar.m5120getLinesr_lszbg())) {
            drawLines(list, pvbVar, 2);
        } else if (wjc.m5116equalsimpl0(i, aVar.m5122getPolygonr_lszbg())) {
            drawLines(list, pvbVar, 1);
        } else if (wjc.m5116equalsimpl0(i, aVar.m5121getPointsr_lszbg())) {
            drawPoints(list, pvbVar);
        }
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawRawPoints-O7TthRY, reason: not valid java name */
    public void mo759drawRawPointsO7TthRY(int i, @dza float[] fArr, @dza pvb pvbVar) {
        if (fArr.length % 2 != 0) {
            throw new IllegalArgumentException("points must have an even number of values");
        }
        wjc.a aVar = wjc.b;
        if (wjc.m5116equalsimpl0(i, aVar.m5120getLinesr_lszbg())) {
            drawRawLines(fArr, pvbVar, 2);
        } else if (wjc.m5116equalsimpl0(i, aVar.m5122getPolygonr_lszbg())) {
            drawRawLines(fArr, pvbVar, 1);
        } else if (wjc.m5116equalsimpl0(i, aVar.m5121getPointsr_lszbg())) {
            drawRawPoints(fArr, pvbVar, 2);
        }
    }

    @Override // defpackage.cp1
    public void drawRect(float f, float f2, float f3, float f4, @dza pvb pvbVar) {
        this.a.drawRect(f, f2, f3, f4, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    public void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, @dza pvb pvbVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    /* JADX INFO: renamed from: drawVertices-TPEHhCM, reason: not valid java name */
    public void mo760drawVerticesTPEHhCM(@dza ndh ndhVar, int i, @dza pvb pvbVar) {
        this.a.drawVertices(cw.m1107toAndroidVertexModeJOOmi9M(ndhVar.m3404getVertexModec2xauaI()), ndhVar.getPositions().length, ndhVar.getPositions(), 0, ndhVar.getTextureCoordinates(), 0, ndhVar.getColors(), 0, ndhVar.getIndices(), 0, ndhVar.getIndices().length, pvbVar.asFrameworkPaint());
    }

    @Override // defpackage.cp1
    public void enableZ() {
        bq1.a.enableZ(this.a, true);
    }

    @dza
    public final Canvas getInternalCanvas() {
        return this.a;
    }

    @Override // defpackage.cp1
    public void restore() {
        this.a.restore();
    }

    @Override // defpackage.cp1
    public void rotate(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.cp1
    public void save() {
        this.a.save();
    }

    @Override // defpackage.cp1
    public void saveLayer(@dza ocd ocdVar, @dza pvb pvbVar) {
        this.a.saveLayer(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), pvbVar.asFrameworkPaint(), 31);
    }

    @Override // defpackage.cp1
    public void scale(float f, float f2) {
        this.a.scale(f, f2);
    }

    public final void setInternalCanvas(@dza Canvas canvas) {
        this.a = canvas;
    }

    @Override // defpackage.cp1
    public void skew(float f, float f2) {
        this.a.skew(f, f2);
    }

    @dza
    /* JADX INFO: renamed from: toRegionOp--7u2Bmg, reason: not valid java name */
    public final Region.Op m761toRegionOp7u2Bmg(int i) {
        return m22.m3206equalsimpl0(i, m22.b.m3210getDifferencertfAjoo()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // defpackage.cp1
    public void translate(float f, float f2) {
        this.a.translate(f, f2);
    }
}
