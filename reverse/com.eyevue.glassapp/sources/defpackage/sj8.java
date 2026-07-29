package defpackage;

import androidx.compose.ui.e;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,133:1\n256#2:134\n329#2,26:225\n78#3:135\n78#3:179\n78#3:180\n78#3:181\n432#4,6:136\n442#4,2:143\n444#4,8:148\n452#4,9:159\n461#4,8:171\n432#4,6:182\n442#4,2:189\n444#4,8:194\n452#4,9:205\n461#4,8:217\n264#5:142\n264#5:188\n245#6,3:145\n248#6,3:168\n245#6,3:191\n248#6,3:214\n1208#7:156\n1187#7,2:157\n1208#7:202\n1187#7,2:203\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n48#1:134\n102#1:225,26\n56#1:135\n63#1:179\n75#1:180\n88#1:181\n56#1:136,6\n56#1:143,2\n56#1:148,8\n56#1:159,9\n56#1:171,8\n88#1:182,6\n88#1:189,2\n88#1:194,8\n88#1:205,9\n88#1:217,8\n56#1:142\n88#1:188\n56#1:145,3\n56#1:168,3\n88#1:191,3\n88#1:214,3\n56#1:156\n56#1:157,2\n88#1:202\n88#1:203,2\n*E\n"})
public final class sj8 implements wh4, lv2 {
    public static final int c = 0;

    @dza
    public final up1 a;

    @k1b
    public th4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public sj8() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: draw-eZhPAX0$ui_release, reason: not valid java name */
    public final void m4367draweZhPAX0$ui_release(@dza cp1 cp1Var, long j, @dza nxa nxaVar, @dza e.d dVar, @k1b gx6 gx6Var) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(4);
        e.d dVarPop = dVar;
        pqa pqaVar = null;
        while (dVarPop != null) {
            if (dVarPop instanceof th4) {
                m4372drawDirecteZhPAX0$ui_release(cp1Var, j, nxaVar, (th4) dVarPop, gx6Var);
            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                int i = 0;
                for (e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        i++;
                        if (i == 1) {
                            dVarPop = delegate$ui_release;
                        } else {
                            if (pqaVar == null) {
                                pqaVar = new pqa(new e.d[16], 0);
                            }
                            if (dVarPop != null) {
                                pqaVar.add(dVarPop);
                                dVarPop = null;
                            }
                            pqaVar.add(delegate$ui_release);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            dVarPop = xw3.pop(pqaVar);
        }
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawArc-illE91I, reason: not valid java name */
    public void mo4368drawArcillE91I(@dza qc1 qc1Var, float f, float f2, boolean z, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f3, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4368drawArcillE91I(qc1Var, f, f2, z, j, j2, f3, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public void mo4369drawArcyD3GUKo(long j, float f, float f2, boolean z, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f3, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4369drawArcyD3GUKo(j, f, f2, z, j2, j3, f3, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawCircle-V9BoPsw, reason: not valid java name */
    public void mo4370drawCircleV9BoPsw(@dza qc1 qc1Var, float f, long j, @it5(from = 0.0d, to = 1.0d) float f2, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4370drawCircleV9BoPsw(qc1Var, f, j, f2, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public void mo4371drawCircleVaOC9Bg(long j, float f, long j2, @it5(from = 0.0d, to = 1.0d) float f2, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4371drawCircleVaOC9Bg(j, f, j2, f2, fi4Var, j92Var, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // defpackage.lv2
    public void drawContent() {
        cp1 canvas = getDrawContext().getCanvas();
        th4 th4Var = this.b;
        t08.checkNotNull(th4Var);
        e.d dVarNextDrawNode = tj8.nextDrawNode(th4Var);
        if (dVarNextDrawNode == 0) {
            nxa nxaVarM5280requireCoordinator64DMado = xw3.m5280requireCoordinator64DMado(th4Var, qxa.m4014constructorimpl(4));
            if (nxaVarM5280requireCoordinator64DMado.getTail() == th4Var.getNode()) {
                nxaVarM5280requireCoordinator64DMado = nxaVarM5280requireCoordinator64DMado.getWrapped$ui_release();
                t08.checkNotNull(nxaVarM5280requireCoordinator64DMado);
            }
            nxaVarM5280requireCoordinator64DMado.performDraw(canvas, getDrawContext().getGraphicsLayer());
            return;
        }
        int iM4014constructorimpl = qxa.m4014constructorimpl(4);
        pqa pqaVar = null;
        while (dVarNextDrawNode != 0) {
            if (dVarNextDrawNode instanceof th4) {
                performDraw((th4) dVarNextDrawNode, canvas, getDrawContext().getGraphicsLayer());
            } else if ((dVarNextDrawNode.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarNextDrawNode instanceof ex3)) {
                e.d delegate$ui_release = ((ex3) dVarNextDrawNode).getDelegate$ui_release();
                int i = 0;
                dVarNextDrawNode = dVarNextDrawNode;
                while (delegate$ui_release != null) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        i++;
                        if (i == 1) {
                            dVarNextDrawNode = delegate$ui_release;
                        } else {
                            if (pqaVar == null) {
                                pqaVar = new pqa(new e.d[16], 0);
                            }
                            if (dVarNextDrawNode != 0) {
                                pqaVar.add(dVarNextDrawNode);
                                dVarNextDrawNode = 0;
                            }
                            pqaVar.add(delegate$ui_release);
                        }
                    }
                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                    dVarNextDrawNode = dVarNextDrawNode;
                }
                if (i == 1) {
                }
            }
            dVarNextDrawNode = xw3.pop(pqaVar);
        }
    }

    /* JADX INFO: renamed from: drawDirect-eZhPAX0$ui_release, reason: not valid java name */
    public final void m4372drawDirecteZhPAX0$ui_release(@dza cp1 cp1Var, long j, @dza nxa nxaVar, @dza th4 th4Var, @k1b gx6 gx6Var) {
        th4 th4Var2 = this.b;
        this.b = th4Var;
        up1 up1Var = this.a;
        ti8 layoutDirection = nxaVar.getLayoutDirection();
        cz3 density = up1Var.getDrawContext().getDensity();
        ti8 layoutDirection2 = up1Var.getDrawContext().getLayoutDirection();
        cp1 canvas = up1Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = up1Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = up1Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = up1Var.getDrawContext();
        drawContext.setDensity(nxaVar);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(cp1Var);
        drawContext.mo3855setSizeuvyYCjk(j);
        drawContext.setGraphicsLayer(gx6Var);
        cp1Var.save();
        try {
            th4Var.draw(this);
            cp1Var.restore();
            ph4 drawContext2 = up1Var.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection2);
            drawContext2.setCanvas(canvas);
            drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
            this.b = th4Var2;
        } catch (Throwable th) {
            cp1Var.restore();
            ph4 drawContext3 = up1Var.getDrawContext();
            drawContext3.setDensity(density);
            drawContext3.setLayoutDirection(layoutDirection2);
            drawContext3.setCanvas(canvas);
            drawContext3.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext3.setGraphicsLayer(graphicsLayer);
            throw th;
        }
    }

    @Override // defpackage.wh4
    @qz3(level = uz3.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @bkd(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* JADX INFO: renamed from: drawImage-9jGpkUE, reason: not valid java name */
    public /* synthetic */ void mo4373drawImage9jGpkUE(uf7 uf7Var, long j, long j2, long j3, long j4, @it5(from = 0.0d, to = 1.0d) float f, fi4 fi4Var, j92 j92Var, int i) {
        this.a.mo4373drawImage9jGpkUE(uf7Var, j, j2, j3, j4, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public void mo4374drawImageAZ2fEMs(@dza uf7 uf7Var, long j, long j2, long j3, long j4, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i, int i2) {
        this.a.mo4374drawImageAZ2fEMs(uf7Var, j, j2, j3, j4, f, fi4Var, j92Var, i, i2);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawImage-gbVJVH8, reason: not valid java name */
    public void mo4375drawImagegbVJVH8(@dza uf7 uf7Var, long j, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4375drawImagegbVJVH8(uf7Var, j, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawLine-1RTmtNc, reason: not valid java name */
    public void mo4376drawLine1RTmtNc(@dza qc1 qc1Var, long j, long j2, float f, int i, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i2) {
        this.a.mo4376drawLine1RTmtNc(qc1Var, j, j2, f, i, b2cVar, f2, j92Var, i2);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public void mo4377drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i2) {
        this.a.mo4377drawLineNGM6Ib0(j, j2, j3, f, i, b2cVar, f2, j92Var, i2);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawOval-AsUm42w, reason: not valid java name */
    public void mo4378drawOvalAsUm42w(@dza qc1 qc1Var, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4378drawOvalAsUm42w(qc1Var, j, j2, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawOval-n-J9OG0, reason: not valid java name */
    public void mo4379drawOvalnJ9OG0(long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4379drawOvalnJ9OG0(j, j2, j3, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public void mo4380drawPathGBMwjPU(@dza w1c w1cVar, @dza qc1 qc1Var, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4380drawPathGBMwjPU(w1cVar, qc1Var, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPath-LG529CI, reason: not valid java name */
    public void mo4381drawPathLG529CI(@dza w1c w1cVar, long j, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4381drawPathLG529CI(w1cVar, j, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8, reason: not valid java name */
    public void mo4382drawPointsF8ZwMP8(@dza List<kib> list, int i, long j, float f, int i2, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i3) {
        this.a.mo4382drawPointsF8ZwMP8(list, i, j, f, i2, b2cVar, f2, j92Var, i3);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws, reason: not valid java name */
    public void mo4383drawPointsGsft0Ws(@dza List<kib> list, int i, @dza qc1 qc1Var, float f, int i2, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i3) {
        this.a.mo4383drawPointsGsft0Ws(list, i, qc1Var, f, i2, b2cVar, f2, j92Var, i3);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRect-AsUm42w, reason: not valid java name */
    public void mo4384drawRectAsUm42w(@dza qc1 qc1Var, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4384drawRectAsUm42w(qc1Var, j, j2, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public void mo4385drawRectnJ9OG0(long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4385drawRectnJ9OG0(j, j2, j3, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public void mo4386drawRoundRectZuiqVtQ(@dza qc1 qc1Var, long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.mo4386drawRoundRectZuiqVtQ(qc1Var, j, j2, j3, f, fi4Var, j92Var, i);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public void mo4387drawRoundRectuAw5IA(long j, long j2, long j3, long j4, @dza fi4 fi4Var, @it5(from = 0.0d, to = 1.0d) float f, @k1b j92 j92Var, int i) {
        this.a.mo4387drawRoundRectuAw5IA(j, j2, j3, j4, fi4Var, f, j92Var, i);
    }

    @dza
    public final up1 getCanvasDrawScope() {
        return this.a;
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    public long mo4388getCenterF1C5BW0() {
        return this.a.mo4388getCenterF1C5BW0();
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a.getDensity();
    }

    @Override // defpackage.wh4
    @dza
    public ph4 getDrawContext() {
        return this.a.getDrawContext();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.a.getFontScale();
    }

    @Override // defpackage.wh4
    @dza
    public ti8 getLayoutDirection() {
        return this.a.getLayoutDirection();
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public long mo4389getSizeNHjbRc() {
        return this.a.mo4389getSizeNHjbRc();
    }

    public final void performDraw(@dza th4 th4Var, @dza cp1 cp1Var, @k1b gx6 gx6Var) {
        nxa nxaVarM5280requireCoordinator64DMado = xw3.m5280requireCoordinator64DMado(th4Var, qxa.m4014constructorimpl(4));
        nxaVarM5280requireCoordinator64DMado.getLayoutNode().getMDrawScope$ui_release().m4372drawDirecteZhPAX0$ui_release(cp1Var, yu7.m5556toSizeozmzZPI(nxaVarM5280requireCoordinator64DMado.mo1626getSizeYbymL2g()), nxaVarM5280requireCoordinator64DMado, th4Var, gx6Var);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: record-JVtK1S4, reason: not valid java name */
    public void mo4390recordJVtK1S4(@dza gx6 gx6Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        this.a.mo4390recordJVtK1S4(gx6Var, j, gm6Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo641roundToPxR2X_6o(long j) {
        return this.a.mo641roundToPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo642roundToPx0680j_4(float f) {
        return this.a.mo642roundToPx0680j_4(f);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo643toDpGaN1DYA(long j) {
        return this.a.mo643toDpGaN1DYA(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo644toDpu2uoSUM(float f) {
        return this.a.mo644toDpu2uoSUM(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo646toDpSizekrfVVM(long j) {
        return this.a.mo646toDpSizekrfVVM(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo647toPxR2X_6o(long j) {
        return this.a.mo647toPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo648toPx0680j_4(float f) {
        return this.a.mo648toPx0680j_4(f);
    }

    @Override // defpackage.cz3
    @dza
    @edf
    public ocd toRect(@dza cg4 cg4Var) {
        return this.a.toRect(cg4Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo649toSizeXkaWNTQ(long j) {
        return this.a.mo649toSizeXkaWNTQ(j);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo650toSp0xMU5do(float f) {
        return this.a.mo650toSp0xMU5do(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo651toSpkPz2Gy4(float f) {
        return this.a.mo651toSpkPz2Gy4(f);
    }

    public sj8(@dza up1 up1Var) {
        this.a = up1Var;
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo645toDpu2uoSUM(int i) {
        return this.a.mo645toDpu2uoSUM(i);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo652toSpkPz2Gy4(int i) {
        return this.a.mo652toSpkPz2Gy4(i);
    }

    public /* synthetic */ sj8(up1 up1Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new up1() : up1Var);
    }
}
