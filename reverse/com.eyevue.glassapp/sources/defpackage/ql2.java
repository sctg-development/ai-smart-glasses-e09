package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nComposeDragShadowBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeDragShadowBuilder.android.kt\nandroidx/compose/ui/draganddrop/ComposeDragShadowBuilder\n+ 2 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,63:1\n546#2,17:64\n*S KotlinDebug\n*F\n+ 1 ComposeDragShadowBuilder.android.kt\nandroidx/compose/ui/draganddrop/ComposeDragShadowBuilder\n*L\n54#1:64,17\n*E\n"})
public final class ql2 extends View.DragShadowBuilder {
    public static final int d = 0;

    @dza
    public final cz3 a;
    public final long b;

    @dza
    public final gm6<wh4, u1h> c;

    public /* synthetic */ ql2(cz3 cz3Var, long j, gm6 gm6Var, oo3 oo3Var) {
        this(cz3Var, j, gm6Var);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(@dza Canvas canvas) {
        up1 up1Var = new up1();
        cz3 cz3Var = this.a;
        long j = this.b;
        ti8 ti8Var = ti8.Ltr;
        cp1 cp1VarCanvas = bq.Canvas(canvas);
        gm6<wh4, u1h> gm6Var = this.c;
        up1.a drawParams = up1Var.getDrawParams();
        cz3 cz3VarComponent1 = drawParams.component1();
        ti8 ti8VarComponent2 = drawParams.component2();
        cp1 cp1VarComponent3 = drawParams.component3();
        long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
        up1.a drawParams2 = up1Var.getDrawParams();
        drawParams2.setDensity(cz3Var);
        drawParams2.setLayoutDirection(ti8Var);
        drawParams2.setCanvas(cp1VarCanvas);
        drawParams2.m4691setSizeuvyYCjk(j);
        cp1VarCanvas.save();
        gm6Var.invoke(up1Var);
        cp1VarCanvas.restore();
        up1.a drawParams3 = up1Var.getDrawParams();
        drawParams3.setDensity(cz3VarComponent1);
        drawParams3.setLayoutDirection(ti8VarComponent2);
        drawParams3.setCanvas(cp1VarComponent3);
        drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(@dza Point point, @dza Point point2) {
        cz3 cz3Var = this.a;
        point.set(cz3Var.mo642roundToPx0680j_4(cz3Var.mo644toDpu2uoSUM(v3f.m4818getWidthimpl(this.b))), cz3Var.mo642roundToPx0680j_4(cz3Var.mo644toDpu2uoSUM(v3f.m4815getHeightimpl(this.b))));
        point2.set(point.x / 2, point.y / 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ql2(cz3 cz3Var, long j, gm6<? super wh4, u1h> gm6Var) {
        this.a = cz3Var;
        this.b = j;
        this.c = gm6Var;
    }
}
