package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,429:1\n256#2:430\n*S KotlinDebug\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n*L\n51#1:430\n*E\n"})
public final class ix6 {
    public static final float a = 8.0f;

    public static final void drawLayer(@dza wh4 wh4Var, @dza gx6 gx6Var) {
        gx6Var.draw$ui_graphics_release(wh4Var.getDrawContext().getCanvas(), wh4Var.getDrawContext().getGraphicsLayer());
    }

    public static final void setOutline(@dza gx6 gx6Var, @dza vrb vrbVar) {
        if (vrbVar instanceof vrb.b) {
            vrb.b bVar = (vrb.b) vrbVar;
            gx6Var.m2106setRectOutlinetz77jQw(oib.Offset(bVar.getRect().getLeft(), bVar.getRect().getTop()), c4f.Size(bVar.getRect().getWidth(), bVar.getRect().getHeight()));
            return;
        }
        if (vrbVar instanceof vrb.a) {
            gx6Var.setPathOutline(((vrb.a) vrbVar).getPath());
            return;
        }
        if (vrbVar instanceof vrb.c) {
            vrb.c cVar = (vrb.c) vrbVar;
            if (cVar.getRoundRectPath$ui_graphics_release() != null) {
                gx6Var.setPathOutline(cVar.getRoundRectPath$ui_graphics_release());
            } else {
                dtd roundRect = cVar.getRoundRect();
                gx6Var.m2107setRoundRectOutlineTNW_H78(oib.Offset(roundRect.getLeft(), roundRect.getTop()), c4f.Size(roundRect.getWidth(), roundRect.getHeight()), o03.m3534getXimpl(roundRect.m1494getBottomLeftCornerRadiuskKHJgLs()));
            }
        }
    }
}
