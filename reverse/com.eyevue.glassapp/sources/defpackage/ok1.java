package defpackage;

import android.graphics.Picture;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidDragAndDropSource.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,146:1\n256#2:147\n*S KotlinDebug\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback\n*L\n118#1:147\n*E\n"})
@u55
public final class ok1 {

    @k1b
    public Picture a;

    @p9f({"SMAP\nAndroidDragAndDropSource.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback$cachePicture$1$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,146:1\n317#2,38:147\n256#2:185\n*S KotlinDebug\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback$cachePicture$1$1\n*L\n132#1:147,38\n142#1:185\n*E\n"})
    public static final class a extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ Picture a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Picture picture, int i, int i2) {
            super(1);
            this.a = picture;
            this.b = i;
            this.c = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            cp1 cp1VarCanvas = bq.Canvas(this.a.beginRecording(this.b, this.c));
            ti8 layoutDirection = lv2Var.getLayoutDirection();
            long jMo4389getSizeNHjbRc = lv2Var.mo4389getSizeNHjbRc();
            cz3 density = lv2Var.getDrawContext().getDensity();
            ti8 layoutDirection2 = lv2Var.getDrawContext().getLayoutDirection();
            cp1 canvas = lv2Var.getDrawContext().getCanvas();
            long jMo3854getSizeNHjbRc = lv2Var.getDrawContext().mo3854getSizeNHjbRc();
            gx6 graphicsLayer = lv2Var.getDrawContext().getGraphicsLayer();
            ph4 drawContext = lv2Var.getDrawContext();
            drawContext.setDensity(lv2Var);
            drawContext.setLayoutDirection(layoutDirection);
            drawContext.setCanvas(cp1VarCanvas);
            drawContext.mo3855setSizeuvyYCjk(jMo4389getSizeNHjbRc);
            drawContext.setGraphicsLayer(null);
            cp1VarCanvas.save();
            try {
                lv2Var.drawContent();
                cp1VarCanvas.restore();
                ph4 drawContext2 = lv2Var.getDrawContext();
                drawContext2.setDensity(density);
                drawContext2.setLayoutDirection(layoutDirection2);
                drawContext2.setCanvas(canvas);
                drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext2.setGraphicsLayer(graphicsLayer);
                this.a.endRecording();
                bq.getNativeCanvas(lv2Var.getDrawContext().getCanvas()).drawPicture(this.a);
            } catch (Throwable th) {
                cp1VarCanvas.restore();
                ph4 drawContext3 = lv2Var.getDrawContext();
                drawContext3.setDensity(density);
                drawContext3.setLayoutDirection(layoutDirection2);
                drawContext3.setCanvas(canvas);
                drawContext3.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext3.setGraphicsLayer(graphicsLayer);
                throw th;
            }
        }
    }

    @dza
    public final vh4 cachePicture(@dza nk1 nk1Var) {
        Picture picture = new Picture();
        this.a = picture;
        return nk1Var.onDrawWithContent(new a(picture, (int) v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()), (int) v3f.m4815getHeightimpl(nk1Var.m3422getSizeNHjbRc())));
    }

    public final void drawDragShadow(@dza wh4 wh4Var) {
        Picture picture = this.a;
        if (picture == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called.");
        }
        bq.getNativeCanvas(wh4Var.getDrawContext().getCanvas()).drawPicture(picture);
    }
}
