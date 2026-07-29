package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1062:1\n68#1,7:1063\n272#1,14:1070\n272#1,14:1084\n272#1,14:1098\n272#1,14:1112\n272#1,14:1126\n272#1,14:1140\n329#1,26:1154\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n112#1:1063,7\n151#1:1070,14\n168#1:1084,14\n189#1:1098,14\n206#1:1112,14\n232#1:1126,14\n248#1:1140,14\n298#1:1154,26\n*E\n"})
public final class xh4 {
    /* JADX INFO: renamed from: clipPath-KD09W0M, reason: not valid java name */
    public static final void m5211clipPathKD09W0M(@dza wh4 wh4Var, @dza w1c w1cVar, int i, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2188clipPathmtrdDE(w1cVar, i);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: clipPath-KD09W0M$default, reason: not valid java name */
    public static /* synthetic */ void m5212clipPathKD09W0M$default(wh4 wh4Var, w1c w1cVar, int i, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2188clipPathmtrdDE(w1cVar, i);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: clipRect-rOu3jXo, reason: not valid java name */
    public static final void m5213clipRectrOu3jXo(@dza wh4 wh4Var, float f, float f2, float f3, float f4, int i, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2189clipRectN_I0leg(f, f2, f3, f4, i);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: clipRect-rOu3jXo$default, reason: not valid java name */
    public static /* synthetic */ void m5214clipRectrOu3jXo$default(wh4 wh4Var, float f, float f2, float f3, float f4, int i, gm6 gm6Var, int i2, Object obj) {
        float f5 = (i2 & 1) != 0 ? 0.0f : f;
        float f6 = (i2 & 2) != 0 ? 0.0f : f2;
        if ((i2 & 4) != 0) {
            f3 = v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc());
        }
        float f7 = f3;
        if ((i2 & 8) != 0) {
            f4 = v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc());
        }
        float f8 = f4;
        if ((i2 & 16) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        int i3 = i;
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2189clipRectN_I0leg(f5, f6, f7, f8, i3);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Please use a new overload accepting nullable GraphicsLayer")
    /* JADX INFO: renamed from: draw-GRGpd60, reason: not valid java name */
    public static final /* synthetic */ void m5215drawGRGpd60(wh4 wh4Var, cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j, gm6<? super wh4, u1h> gm6Var) {
        cz3 density = wh4Var.getDrawContext().getDensity();
        ti8 layoutDirection = wh4Var.getDrawContext().getLayoutDirection();
        cp1 canvas = wh4Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = wh4Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = wh4Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = wh4Var.getDrawContext();
        drawContext.setDensity(cz3Var);
        drawContext.setLayoutDirection(ti8Var);
        drawContext.setCanvas(cp1Var);
        drawContext.mo3855setSizeuvyYCjk(j);
        drawContext.setGraphicsLayer(null);
        cp1Var.save();
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            cp1Var.restore();
            ph4 drawContext2 = wh4Var.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection);
            drawContext2.setCanvas(canvas);
            drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: draw-ymL40Pk, reason: not valid java name */
    public static final void m5216drawymL40Pk(@dza wh4 wh4Var, @dza cz3 cz3Var, @dza ti8 ti8Var, @dza cp1 cp1Var, long j, @k1b gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var) {
        cz3 density = wh4Var.getDrawContext().getDensity();
        ti8 layoutDirection = wh4Var.getDrawContext().getLayoutDirection();
        cp1 canvas = wh4Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = wh4Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = wh4Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = wh4Var.getDrawContext();
        drawContext.setDensity(cz3Var);
        drawContext.setLayoutDirection(ti8Var);
        drawContext.setCanvas(cp1Var);
        drawContext.mo3855setSizeuvyYCjk(j);
        drawContext.setGraphicsLayer(gx6Var);
        cp1Var.save();
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            cp1Var.restore();
            ph4 drawContext2 = wh4Var.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection);
            drawContext2.setCanvas(canvas);
            drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: draw-ymL40Pk$default, reason: not valid java name */
    public static /* synthetic */ void m5217drawymL40Pk$default(wh4 wh4Var, cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j, gx6 gx6Var, gm6 gm6Var, int i, Object obj) {
        if ((i & 16) != 0) {
            gx6Var = null;
        }
        cz3 density = wh4Var.getDrawContext().getDensity();
        ti8 layoutDirection = wh4Var.getDrawContext().getLayoutDirection();
        cp1 canvas = wh4Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = wh4Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = wh4Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = wh4Var.getDrawContext();
        drawContext.setDensity(cz3Var);
        drawContext.setLayoutDirection(ti8Var);
        drawContext.setCanvas(cp1Var);
        drawContext.mo3855setSizeuvyYCjk(j);
        drawContext.setGraphicsLayer(gx6Var);
        cp1Var.save();
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            cp1Var.restore();
            ph4 drawContext2 = wh4Var.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection);
            drawContext2.setCanvas(canvas);
            drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
            wp7.finallyEnd(1);
        }
    }

    public static final void drawIntoCanvas(@dza wh4 wh4Var, @dza gm6<? super cp1, u1h> gm6Var) {
        gm6Var.invoke(wh4Var.getDrawContext().getCanvas());
    }

    public static final void inset(@dza wh4 wh4Var, float f, float f2, float f3, float f4, @dza gm6<? super wh4, u1h> gm6Var) {
        wh4Var.getDrawContext().getTransform().inset(f, f2, f3, f4);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            wh4Var.getDrawContext().getTransform().inset(-f, -f2, -f3, -f4);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void inset$default(wh4 wh4Var, float f, float f2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        wh4Var.getDrawContext().getTransform().inset(f, f2, f, f2);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            float f3 = -f;
            float f4 = -f2;
            wh4Var.getDrawContext().getTransform().inset(f3, f4, f3, f4);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: rotate-Rg1IO4c, reason: not valid java name */
    public static final void m5218rotateRg1IO4c(@dza wh4 wh4Var, float f, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2192rotateUv8p0NA(f, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: rotate-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m5219rotateRg1IO4c$default(wh4 wh4Var, float f, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = wh4Var.mo4388getCenterF1C5BW0();
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2192rotateUv8p0NA(f, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: rotateRad-Rg1IO4c, reason: not valid java name */
    public static final void m5220rotateRadRg1IO4c(@dza wh4 wh4Var, float f, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2192rotateUv8p0NA(ow3.degrees(f), j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: rotateRad-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m5221rotateRadRg1IO4c$default(wh4 wh4Var, float f, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = wh4Var.mo4388getCenterF1C5BW0();
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2192rotateUv8p0NA(ow3.degrees(f), j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: scale-Fgt4K4Q, reason: not valid java name */
    public static final void m5222scaleFgt4K4Q(@dza wh4 wh4Var, float f, float f2, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2193scale0AR0LA0(f, f2, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: scale-Fgt4K4Q$default, reason: not valid java name */
    public static /* synthetic */ void m5223scaleFgt4K4Q$default(wh4 wh4Var, float f, float f2, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 4) != 0) {
            j = wh4Var.mo4388getCenterF1C5BW0();
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2193scale0AR0LA0(f, f2, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: scale-Rg1IO4c, reason: not valid java name */
    public static final void m5224scaleRg1IO4c(@dza wh4 wh4Var, float f, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2193scale0AR0LA0(f, f, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: scale-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m5225scaleRg1IO4c$default(wh4 wh4Var, float f, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = wh4Var.mo4388getCenterF1C5BW0();
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2193scale0AR0LA0(f, f, j);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    public static final void translate(@dza wh4 wh4Var, float f, float f2, @dza gm6<? super wh4, u1h> gm6Var) {
        wh4Var.getDrawContext().getTransform().translate(f, f2);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            wh4Var.getDrawContext().getTransform().translate(-f, -f2);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ void translate$default(wh4 wh4Var, float f, float f2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        wh4Var.getDrawContext().getTransform().translate(f, f2);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            wh4Var.getDrawContext().getTransform().translate(-f, -f2);
            wp7.finallyEnd(1);
        }
    }

    public static final void withTransform(@dza wh4 wh4Var, @dza gm6<? super hi4, u1h> gm6Var, @dza gm6<? super wh4, u1h> gm6Var2) {
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            gm6Var.invoke(drawContext.getTransform());
            gm6Var2.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    public static final void inset(@dza wh4 wh4Var, float f, @dza gm6<? super wh4, u1h> gm6Var) {
        wh4Var.getDrawContext().getTransform().inset(f, f, f, f);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            float f2 = -f;
            wh4Var.getDrawContext().getTransform().inset(f2, f2, f2, f2);
            wp7.finallyEnd(1);
        }
    }

    public static final void inset(@dza wh4 wh4Var, float f, float f2, @dza gm6<? super wh4, u1h> gm6Var) {
        wh4Var.getDrawContext().getTransform().inset(f, f2, f, f2);
        try {
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            float f3 = -f;
            float f4 = -f2;
            wh4Var.getDrawContext().getTransform().inset(f3, f4, f3, f4);
            wp7.finallyEnd(1);
        }
    }
}
