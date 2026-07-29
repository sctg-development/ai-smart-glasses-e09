package defpackage;

import androidx.mediarouter.media.j;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,520:1\n77#2:521\n77#2:540\n1223#3,6:522\n1223#3,6:528\n1223#3,6:534\n1223#3,6:544\n63#4,3:541\n184#5,6:550\n272#5,14:556\n696#6:570\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n*L\n132#1:521\n173#1:540\n135#1:522,6\n138#1:528,6\n147#1:534,6\n175#1:544,6\n174#1:541,3\n270#1:550,6\n270#1:556,14\n330#1:570\n*E\n"})
public final class qbh {

    @dza
    public static final String a = "VectorRootGroup";

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ obh a;
        public final /* synthetic */ Map<String, hbh> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(obh obhVar, Map<String, ? extends hbh> map) {
            super(2);
            this.a = obhVar;
            this.b = map;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.graphics.vector.VectorComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1450046638, i, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup.<anonymous> (VectorPainter.kt:514)");
            }
            qbh.RenderVectorGroup((mbh) this.a, this.b, jm2Var, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ mbh a;
        public final /* synthetic */ Map<String, hbh> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(mbh mbhVar, Map<String, ? extends hbh> map, int i, int i2) {
            super(2);
            this.a = mbhVar;
            this.b = map;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            qbh.RenderVectorGroup(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    public static final class c implements hbh {
    }

    public static final class d implements hbh {
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ en6<Float, Float, jm2, Integer, u1h> a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(en6<? super Float, ? super Float, ? super jm2, ? super Integer, u1h> en6Var, long j) {
            super(2);
            this.a = en6Var;
            this.b = j;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-824421385, i, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter.<anonymous>.<anonymous>.<anonymous> (VectorPainter.kt:157)");
            }
            this.a.invoke(Float.valueOf(v3f.m4818getWidthimpl(this.b)), Float.valueOf(v3f.m4815getHeightimpl(this.b)), jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0173  */
    /* JADX WARN: Code duplicated, block: B:48:0x017c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:53:0x025d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0271  */
    /* JADX WARN: Code duplicated, block: B:59:0x027a  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @ll2(applier = "androidx.compose.ui.graphics.vector.VectorComposable")
    @rk2
    public static final void RenderVectorGroup(@dza mbh mbhVar, @k1b Map<String, ? extends hbh> map, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        Map<String, ? extends hbh> map2;
        Map<String, ? extends hbh> mapEmptyMap;
        Iterator<obh> it;
        Map<String, ? extends hbh> map3;
        jm2 jm2Var2;
        obh next;
        Map<String, ? extends hbh> map4;
        jm2 jm2Var3;
        Map<String, ? extends hbh> map5;
        hbh dVar;
        hbh cVar;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-446179233);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(mbhVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                map2 = map;
                i3 |= jm2VarStartRestartGroup.changedInstance(map2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !jm2VarStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    mapEmptyMap = pg9.emptyMap();
                } else {
                    mapEmptyMap = map2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-446179233, i3, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
                }
                it = mbhVar.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next instanceof rbh) {
                        jm2VarStartRestartGroup.startReplaceGroup(-23647808);
                        rbh rbhVar = (rbh) next;
                        cVar = mapEmptyMap.get(rbhVar.getName());
                        if (cVar == null) {
                            cVar = new c();
                        }
                        hbh hbhVar = cVar;
                        jm2 jm2Var4 = jm2VarStartRestartGroup;
                        gbh.m1925Path9cdaXJ4((List) hbhVar.getOrDefault(sbh.c.b, rbhVar.getPathData()), rbhVar.m4126getPathFillTypeRgk1Os(), rbhVar.getName(), (qc1) hbhVar.getOrDefault(sbh.a.b, rbhVar.getFill()), ((Number) hbhVar.getOrDefault(sbh.b.b, Float.valueOf(rbhVar.getFillAlpha()))).floatValue(), (qc1) hbhVar.getOrDefault(sbh.i.b, rbhVar.getStroke()), ((Number) hbhVar.getOrDefault(sbh.j.b, Float.valueOf(rbhVar.getStrokeAlpha()))).floatValue(), ((Number) hbhVar.getOrDefault(sbh.k.b, Float.valueOf(rbhVar.getStrokeLineWidth()))).floatValue(), rbhVar.m4127getStrokeLineCapKaPHkGw(), rbhVar.m4128getStrokeLineJoinLxFBmk8(), rbhVar.getStrokeLineMiter(), ((Number) hbhVar.getOrDefault(sbh.p.b, Float.valueOf(rbhVar.getTrimPathStart()))).floatValue(), ((Number) hbhVar.getOrDefault(sbh.n.b, Float.valueOf(rbhVar.getTrimPathEnd()))).floatValue(), ((Number) hbhVar.getOrDefault(sbh.o.b, Float.valueOf(rbhVar.getTrimPathOffset()))).floatValue(), jm2Var4, 0, 0, 0);
                        jm2Var4.endReplaceGroup();
                        it = it;
                        mapEmptyMap = mapEmptyMap;
                        jm2VarStartRestartGroup = jm2Var4;
                    } else {
                        Iterator<obh> it2 = it;
                        map4 = mapEmptyMap;
                        jm2Var3 = jm2VarStartRestartGroup;
                        if (next instanceof mbh) {
                            jm2Var3.startReplaceGroup(-21815553);
                            mbh mbhVar2 = (mbh) next;
                            map5 = map4;
                            dVar = map5.get(mbhVar2.getName());
                            if (dVar == null) {
                                dVar = new d();
                            }
                            gbh.Group(mbhVar2.getName(), ((Number) dVar.getOrDefault(sbh.f.b, Float.valueOf(mbhVar2.getRotation()))).floatValue(), ((Number) dVar.getOrDefault(sbh.d.b, Float.valueOf(mbhVar2.getPivotX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.e.b, Float.valueOf(mbhVar2.getPivotY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.g.b, Float.valueOf(mbhVar2.getScaleX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.h.b, Float.valueOf(mbhVar2.getScaleY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.l.b, Float.valueOf(mbhVar2.getTranslationX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.m.b, Float.valueOf(mbhVar2.getTranslationY()))).floatValue(), (List) dVar.getOrDefault(sbh.c.b, mbhVar2.getClipPathData()), wk2.rememberComposableLambda(1450046638, true, new a(next, map5), jm2Var3, 54), jm2Var3, 805306368, 0);
                            jm2Var3.endReplaceGroup();
                        } else {
                            map5 = map4;
                            jm2Var3.startReplaceGroup(-20402883);
                            jm2Var3.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup = jm2Var3;
                        mapEmptyMap = map5;
                        it = it2;
                    }
                }
                map3 = mapEmptyMap;
                jm2Var2 = jm2VarStartRestartGroup;
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                jm2VarStartRestartGroup.skipToGroupEnd();
                map3 = map2;
                jm2Var2 = jm2VarStartRestartGroup;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(mbhVar, map3, i, i2));
            }
        }
        i3 |= 48;
        map2 = map;
        if ((i3 & 19) == 18) {
            if (i4 != 0) {
                mapEmptyMap = pg9.emptyMap();
            } else {
                mapEmptyMap = map2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-446179233, i3, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
            }
            it = mbhVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next instanceof rbh) {
                    jm2VarStartRestartGroup.startReplaceGroup(-23647808);
                    rbh rbhVar2 = (rbh) next;
                    cVar = mapEmptyMap.get(rbhVar2.getName());
                    if (cVar == null) {
                        cVar = new c();
                    }
                    hbh hbhVar2 = cVar;
                    jm2 jm2Var5 = jm2VarStartRestartGroup;
                    gbh.m1925Path9cdaXJ4((List) hbhVar2.getOrDefault(sbh.c.b, rbhVar2.getPathData()), rbhVar2.m4126getPathFillTypeRgk1Os(), rbhVar2.getName(), (qc1) hbhVar2.getOrDefault(sbh.a.b, rbhVar2.getFill()), ((Number) hbhVar2.getOrDefault(sbh.b.b, Float.valueOf(rbhVar2.getFillAlpha()))).floatValue(), (qc1) hbhVar2.getOrDefault(sbh.i.b, rbhVar2.getStroke()), ((Number) hbhVar2.getOrDefault(sbh.j.b, Float.valueOf(rbhVar2.getStrokeAlpha()))).floatValue(), ((Number) hbhVar2.getOrDefault(sbh.k.b, Float.valueOf(rbhVar2.getStrokeLineWidth()))).floatValue(), rbhVar2.m4127getStrokeLineCapKaPHkGw(), rbhVar2.m4128getStrokeLineJoinLxFBmk8(), rbhVar2.getStrokeLineMiter(), ((Number) hbhVar2.getOrDefault(sbh.p.b, Float.valueOf(rbhVar2.getTrimPathStart()))).floatValue(), ((Number) hbhVar2.getOrDefault(sbh.n.b, Float.valueOf(rbhVar2.getTrimPathEnd()))).floatValue(), ((Number) hbhVar2.getOrDefault(sbh.o.b, Float.valueOf(rbhVar2.getTrimPathOffset()))).floatValue(), jm2Var5, 0, 0, 0);
                    jm2Var5.endReplaceGroup();
                    it = it;
                    mapEmptyMap = mapEmptyMap;
                    jm2VarStartRestartGroup = jm2Var5;
                } else {
                    Iterator<obh> it3 = it;
                    map4 = mapEmptyMap;
                    jm2Var3 = jm2VarStartRestartGroup;
                    if (next instanceof mbh) {
                        jm2Var3.startReplaceGroup(-21815553);
                        mbh mbhVar3 = (mbh) next;
                        map5 = map4;
                        dVar = map5.get(mbhVar3.getName());
                        if (dVar == null) {
                            dVar = new d();
                        }
                        gbh.Group(mbhVar3.getName(), ((Number) dVar.getOrDefault(sbh.f.b, Float.valueOf(mbhVar3.getRotation()))).floatValue(), ((Number) dVar.getOrDefault(sbh.d.b, Float.valueOf(mbhVar3.getPivotX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.e.b, Float.valueOf(mbhVar3.getPivotY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.g.b, Float.valueOf(mbhVar3.getScaleX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.h.b, Float.valueOf(mbhVar3.getScaleY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.l.b, Float.valueOf(mbhVar3.getTranslationX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.m.b, Float.valueOf(mbhVar3.getTranslationY()))).floatValue(), (List) dVar.getOrDefault(sbh.c.b, mbhVar3.getClipPathData()), wk2.rememberComposableLambda(1450046638, true, new a(next, map5), jm2Var3, 54), jm2Var3, 805306368, 0);
                        jm2Var3.endReplaceGroup();
                    } else {
                        map5 = map4;
                        jm2Var3.startReplaceGroup(-20402883);
                        jm2Var3.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup = jm2Var3;
                    mapEmptyMap = map5;
                    it = it3;
                }
            }
            map3 = mapEmptyMap;
            jm2Var2 = jm2VarStartRestartGroup;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        } else {
            if (i4 != 0) {
                mapEmptyMap = pg9.emptyMap();
            } else {
                mapEmptyMap = map2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-446179233, i3, -1, "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)");
            }
            it = mbhVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next instanceof rbh) {
                    jm2VarStartRestartGroup.startReplaceGroup(-23647808);
                    rbh rbhVar3 = (rbh) next;
                    cVar = mapEmptyMap.get(rbhVar3.getName());
                    if (cVar == null) {
                        cVar = new c();
                    }
                    hbh hbhVar3 = cVar;
                    jm2 jm2Var6 = jm2VarStartRestartGroup;
                    gbh.m1925Path9cdaXJ4((List) hbhVar3.getOrDefault(sbh.c.b, rbhVar3.getPathData()), rbhVar3.m4126getPathFillTypeRgk1Os(), rbhVar3.getName(), (qc1) hbhVar3.getOrDefault(sbh.a.b, rbhVar3.getFill()), ((Number) hbhVar3.getOrDefault(sbh.b.b, Float.valueOf(rbhVar3.getFillAlpha()))).floatValue(), (qc1) hbhVar3.getOrDefault(sbh.i.b, rbhVar3.getStroke()), ((Number) hbhVar3.getOrDefault(sbh.j.b, Float.valueOf(rbhVar3.getStrokeAlpha()))).floatValue(), ((Number) hbhVar3.getOrDefault(sbh.k.b, Float.valueOf(rbhVar3.getStrokeLineWidth()))).floatValue(), rbhVar3.m4127getStrokeLineCapKaPHkGw(), rbhVar3.m4128getStrokeLineJoinLxFBmk8(), rbhVar3.getStrokeLineMiter(), ((Number) hbhVar3.getOrDefault(sbh.p.b, Float.valueOf(rbhVar3.getTrimPathStart()))).floatValue(), ((Number) hbhVar3.getOrDefault(sbh.n.b, Float.valueOf(rbhVar3.getTrimPathEnd()))).floatValue(), ((Number) hbhVar3.getOrDefault(sbh.o.b, Float.valueOf(rbhVar3.getTrimPathOffset()))).floatValue(), jm2Var6, 0, 0, 0);
                    jm2Var6.endReplaceGroup();
                    it = it;
                    mapEmptyMap = mapEmptyMap;
                    jm2VarStartRestartGroup = jm2Var6;
                } else {
                    Iterator<obh> it4 = it;
                    map4 = mapEmptyMap;
                    jm2Var3 = jm2VarStartRestartGroup;
                    if (next instanceof mbh) {
                        jm2Var3.startReplaceGroup(-21815553);
                        mbh mbhVar4 = (mbh) next;
                        map5 = map4;
                        dVar = map5.get(mbhVar4.getName());
                        if (dVar == null) {
                            dVar = new d();
                        }
                        gbh.Group(mbhVar4.getName(), ((Number) dVar.getOrDefault(sbh.f.b, Float.valueOf(mbhVar4.getRotation()))).floatValue(), ((Number) dVar.getOrDefault(sbh.d.b, Float.valueOf(mbhVar4.getPivotX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.e.b, Float.valueOf(mbhVar4.getPivotY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.g.b, Float.valueOf(mbhVar4.getScaleX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.h.b, Float.valueOf(mbhVar4.getScaleY()))).floatValue(), ((Number) dVar.getOrDefault(sbh.l.b, Float.valueOf(mbhVar4.getTranslationX()))).floatValue(), ((Number) dVar.getOrDefault(sbh.m.b, Float.valueOf(mbhVar4.getTranslationY()))).floatValue(), (List) dVar.getOrDefault(sbh.c.b, mbhVar4.getClipPathData()), wk2.rememberComposableLambda(1450046638, true, new a(next, map5), jm2Var3, 54), jm2Var3, 805306368, 0);
                        jm2Var3.endReplaceGroup();
                    } else {
                        map5 = map4;
                        jm2Var3.startReplaceGroup(-20402883);
                        jm2Var3.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup = jm2Var3;
                    mapEmptyMap = map5;
                    it = it4;
                }
            }
            map3 = mapEmptyMap;
            jm2Var2 = jm2VarStartRestartGroup;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(mbhVar, map3, i, i2));
        }
    }

    @dza
    /* JADX INFO: renamed from: configureVectorPainter-T4PVSW8, reason: not valid java name */
    public static final pbh m3920configureVectorPainterT4PVSW8(@dza pbh pbhVar, long j, long j2, @dza String str, @k1b j92 j92Var, boolean z) {
        pbhVar.m3846setSizeuvyYCjk$ui_release(j);
        pbhVar.setAutoMirror$ui_release(z);
        pbhVar.setIntrinsicColorFilter$ui_release(j92Var);
        pbhVar.m3847setViewportSizeuvyYCjk$ui_release(j2);
        pbhVar.setName$ui_release(str);
        return pbhVar;
    }

    /* JADX INFO: renamed from: createColorFilter-xETnrds, reason: not valid java name */
    private static final j92 m3922createColorFilterxETnrds(long j, int i) {
        if (j != 16) {
            return j92.b.m2435tintxETnrds(j, i);
        }
        return null;
    }

    @dza
    public static final zy6 createGroupComponent(@dza zy6 zy6Var, @dza mbh mbhVar) {
        int size = mbhVar.getSize();
        for (int i = 0; i < size; i++) {
            obh obhVar = mbhVar.get(i);
            if (obhVar instanceof rbh) {
                y1c y1cVar = new y1c();
                rbh rbhVar = (rbh) obhVar;
                y1cVar.setPathData(rbhVar.getPathData());
                y1cVar.m5352setPathFillTypeoQ8Xj4U(rbhVar.m4126getPathFillTypeRgk1Os());
                y1cVar.setName(rbhVar.getName());
                y1cVar.setFill(rbhVar.getFill());
                y1cVar.setFillAlpha(rbhVar.getFillAlpha());
                y1cVar.setStroke(rbhVar.getStroke());
                y1cVar.setStrokeAlpha(rbhVar.getStrokeAlpha());
                y1cVar.setStrokeLineWidth(rbhVar.getStrokeLineWidth());
                y1cVar.m5353setStrokeLineCapBeK7IIE(rbhVar.m4127getStrokeLineCapKaPHkGw());
                y1cVar.m5354setStrokeLineJoinWw9F2mQ(rbhVar.m4128getStrokeLineJoinLxFBmk8());
                y1cVar.setStrokeLineMiter(rbhVar.getStrokeLineMiter());
                y1cVar.setTrimPathStart(rbhVar.getTrimPathStart());
                y1cVar.setTrimPathEnd(rbhVar.getTrimPathEnd());
                y1cVar.setTrimPathOffset(rbhVar.getTrimPathOffset());
                zy6Var.insertAt(i, y1cVar);
            } else if (obhVar instanceof mbh) {
                zy6 zy6Var2 = new zy6();
                mbh mbhVar2 = (mbh) obhVar;
                zy6Var2.setName(mbhVar2.getName());
                zy6Var2.setRotation(mbhVar2.getRotation());
                zy6Var2.setScaleX(mbhVar2.getScaleX());
                zy6Var2.setScaleY(mbhVar2.getScaleY());
                zy6Var2.setTranslationX(mbhVar2.getTranslationX());
                zy6Var2.setTranslationY(mbhVar2.getTranslationY());
                zy6Var2.setPivotX(mbhVar2.getPivotX());
                zy6Var2.setPivotY(mbhVar2.getPivotY());
                zy6Var2.setClipPathData(mbhVar2.getClipPathData());
                createGroupComponent(zy6Var2, mbhVar2);
                zy6Var.insertAt(i, zy6Var2);
            }
        }
        return zy6Var;
    }

    @dza
    public static final pbh createVectorPainterFromImageVector(@dza cz3 cz3Var, @dza jj7 jj7Var, @dza zy6 zy6Var) {
        long jM3923obtainSizePxVpY3zN4 = m3923obtainSizePxVpY3zN4(cz3Var, jj7Var.m2475getDefaultWidthD9Ej5fM(), jj7Var.m2474getDefaultHeightD9Ej5fM());
        return m3920configureVectorPainterT4PVSW8(new pbh(zy6Var), jM3923obtainSizePxVpY3zN4, m3924obtainViewportSizePq9zytI(jM3923obtainSizePxVpY3zN4, jj7Var.getViewportWidth(), jj7Var.getViewportHeight()), jj7Var.getName(), m3922createColorFilterxETnrds(jj7Var.m2477getTintColor0d7_KjU(), jj7Var.m2476getTintBlendMode0nO6VwU()), jj7Var.getAutoMirror());
    }

    private static final void mirror(wh4 wh4Var, gm6<? super wh4, u1h> gm6Var) {
        long jMo4388getCenterF1C5BW0 = wh4Var.mo4388getCenterF1C5BW0();
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2193scale0AR0LA0(-1.0f, 1.0f, jMo4388getCenterF1C5BW0);
            gm6Var.invoke(wh4Var);
        } finally {
            wp7.finallyStart(1);
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: obtainSizePx-VpY3zN4, reason: not valid java name */
    private static final long m3923obtainSizePxVpY3zN4(cz3 cz3Var, float f, float f2) {
        return c4f.Size(cz3Var.mo648toPx0680j_4(f), cz3Var.mo648toPx0680j_4(f2));
    }

    /* JADX INFO: renamed from: obtainViewportSize-Pq9zytI, reason: not valid java name */
    private static final long m3924obtainViewportSizePq9zytI(long j, float f, float f2) {
        if (Float.isNaN(f)) {
            f = v3f.m4818getWidthimpl(j);
        }
        if (Float.isNaN(f2)) {
            f2 = v3f.m4815getHeightimpl(j);
        }
        return c4f.Size(f, f2);
    }

    @dza
    @rk2
    public static final pbh rememberVectorPainter(@dza jj7 jj7Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1413834416, i, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:171)");
        }
        cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
        float genId$ui_release = jj7Var.getGenId$ui_release();
        boolean zChanged = jm2Var.changed((((long) Float.floatToRawIntBits(cz3Var.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(genId$ui_release) << 32));
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            zy6 zy6Var = new zy6();
            createGroupComponent(zy6Var, jj7Var.getRoot());
            u1h u1hVar = u1h.a;
            objRememberedValue = createVectorPainterFromImageVector(cz3Var, jj7Var, zy6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        pbh pbhVar = (pbh) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return pbhVar;
    }

    @qz3(message = "Replace rememberVectorPainter graphicsLayer that consumes the auto mirror flag", replaceWith = @bkd(expression = "rememberVectorPainter(defaultWidth, defaultHeight, viewportWidth, viewportHeight, name, tintColor, tintBlendMode, false, content)", imports = {"androidx.compose.ui.graphics.vector"}))
    @dza
    @rk2
    @cl2(index = -1)
    /* JADX INFO: renamed from: rememberVectorPainter-mlNsNFs, reason: not valid java name */
    public static final pbh m3925rememberVectorPaintermlNsNFs(float f, float f2, float f3, float f4, @k1b String str, long j, int i, @dza en6<? super Float, ? super Float, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i2, int i3) {
        float f5 = (i3 & 4) != 0 ? Float.NaN : f3;
        float f6 = (i3 & 8) != 0 ? Float.NaN : f4;
        String str2 = (i3 & 16) != 0 ? a : str;
        long jM1620getUnspecified0d7_KjU = (i3 & 32) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j;
        int iM4620getSrcIn0nO6VwU = (i3 & 64) != 0 ? u31.b.m4620getSrcIn0nO6VwU() : i;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-964365210, i2, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:86)");
        }
        pbh pbhVarM3926rememberVectorPaintervIP8VLU = m3926rememberVectorPaintervIP8VLU(f, f2, f5, f6, str2, jM1620getUnspecified0d7_KjU, iM4620getSrcIn0nO6VwU, false, en6Var, jm2Var, (i2 & 14) | RecordingService.f | (i2 & 112) | (i2 & j.b) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2) | ((i2 << 3) & 234881024), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return pbhVarM3926rememberVectorPaintervIP8VLU;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0129 A[PHI: r5
      0x0129: PHI (r5v11 en6<? super java.lang.Float, ? super java.lang.Float, ? super jm2, ? super java.lang.Integer, u1h>) = 
      (r5v9 en6<? super java.lang.Float, ? super java.lang.Float, ? super jm2, ? super java.lang.Integer, u1h>)
      (r5v12 en6<? super java.lang.Float, ? super java.lang.Float, ? super jm2, ? super java.lang.Integer, u1h>)
     binds: [B:77:0x0127, B:73:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    /* JADX WARN: Code duplicated, block: B:85:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0146  */
    /* JADX WARN: Code duplicated, block: B:93:0x0178  */
    @dza
    @rk2
    @cl2(index = -1)
    /* JADX INFO: renamed from: rememberVectorPainter-vIP8VLU, reason: not valid java name */
    public static final pbh m3926rememberVectorPaintervIP8VLU(float f, float f2, float f3, float f4, @k1b String str, long j, int i, boolean z, @dza en6<? super Float, ? super Float, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i2, int i3) {
        boolean z2;
        en6<? super Float, ? super Float, ? super jm2, ? super Integer, u1h> en6Var2;
        boolean z3;
        Object objRememberedValue;
        in2 composition$ui_release;
        Object obj;
        float f5 = (i3 & 4) != 0 ? Float.NaN : f3;
        float f6 = (i3 & 8) == 0 ? f4 : Float.NaN;
        String str2 = (i3 & 16) != 0 ? a : str;
        long jM1620getUnspecified0d7_KjU = (i3 & 32) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j;
        int iM4620getSrcIn0nO6VwU = (i3 & 64) != 0 ? u31.b.m4620getSrcIn0nO6VwU() : i;
        boolean z4 = (i3 & 128) != 0 ? false : z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1068590786, i2, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:130)");
        }
        long jM3923obtainSizePxVpY3zN4 = m3923obtainSizePxVpY3zN4((cz3) jm2Var.consume(yn2.getLocalDensity()), f, f2);
        long jM3924obtainViewportSizePq9zytI = m3924obtainViewportSizePq9zytI(jM3923obtainSizePxVpY3zN4, f5, f6);
        boolean z5 = ((((3670016 & i2) ^ 1572864) > 1048576 && jm2Var.changed(iM4620getSrcIn0nO6VwU)) || (i2 & 1572864) == 1048576) | ((((458752 & i2) ^ androidx.profileinstaller.d.c.k) > 131072 && jm2Var.changed(jM1620getUnspecified0d7_KjU)) || (i2 & androidx.profileinstaller.d.c.k) == 131072);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (z5 || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = m3922createColorFilterxETnrds(jM1620getUnspecified0d7_KjU, iM4620getSrcIn0nO6VwU);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        j92 j92Var = (j92) objRememberedValue2;
        jm2Var.startReplaceGroup(-1837510348);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue3 == aVar.getEmpty()) {
            z2 = true;
            objRememberedValue3 = new pbh(null, 1, null);
            jm2Var.updateRememberedValue(objRememberedValue3);
        } else {
            z2 = true;
        }
        pbh pbhVar = (pbh) objRememberedValue3;
        m3920configureVectorPainterT4PVSW8(pbhVar, jM3923obtainSizePxVpY3zN4, jM3924obtainViewportSizePq9zytI, str2, j92Var, z4);
        jn2 jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2Var, 0);
        boolean z6 = (((((i2 & j.b) ^ 384) <= 256 || !jm2Var.changed(f5)) && (i2 & 384) != 256) ? false : z2) | (((((i2 & 7168) ^ gu1.l) <= 2048 || !jm2Var.changed(f6)) && (i2 & gu1.l) != 2048) ? false : z2);
        if (((234881024 & i2) ^ 100663296) > 67108864) {
            en6Var2 = en6Var;
            if (!jm2Var.changed(en6Var2)) {
            }
            z3 = z | z6;
            objRememberedValue = jm2Var.rememberedValue();
            if (z3 || objRememberedValue == aVar.getEmpty()) {
                obj = objRememberedValue;
                composition$ui_release = pbhVar.getComposition$ui_release();
                if (composition$ui_release != null || composition$ui_release.isDisposed()) {
                    composition$ui_release = on2.Composition(new dbh(pbhVar.getVector$ui_release().getRoot()), jn2VarRememberCompositionContext);
                }
                in2 in2Var = composition$ui_release;
                in2Var.setContent(wk2.composableLambdaInstance(-824421385, z2, new e(en6Var2, jM3924obtainViewportSizePq9zytI)));
                jm2Var.updateRememberedValue(in2Var);
                obj = in2Var;
            }
            obj = objRememberedValue;
            pbhVar.setComposition$ui_release((in2) obj);
            jm2Var.endReplaceGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            return pbhVar;
        }
        en6Var2 = en6Var;
        boolean z7 = (i2 & 100663296) == 67108864 ? z2 : false;
        z3 = z7 | z6;
        objRememberedValue = jm2Var.rememberedValue();
        if (z3) {
            obj = objRememberedValue;
            composition$ui_release = pbhVar.getComposition$ui_release();
            if (composition$ui_release != null) {
                composition$ui_release = on2.Composition(new dbh(pbhVar.getVector$ui_release().getRoot()), jn2VarRememberCompositionContext);
            } else {
                composition$ui_release = on2.Composition(new dbh(pbhVar.getVector$ui_release().getRoot()), jn2VarRememberCompositionContext);
            }
            in2 in2Var2 = composition$ui_release;
            in2Var2.setContent(wk2.composableLambdaInstance(-824421385, z2, new e(en6Var2, jM3924obtainViewportSizePq9zytI)));
            jm2Var.updateRememberedValue(in2Var2);
            obj = in2Var2;
        } else {
            obj = objRememberedValue;
            composition$ui_release = pbhVar.getComposition$ui_release();
            if (composition$ui_release != null) {
                composition$ui_release = on2.Composition(new dbh(pbhVar.getVector$ui_release().getRoot()), jn2VarRememberCompositionContext);
            } else {
                composition$ui_release = on2.Composition(new dbh(pbhVar.getVector$ui_release().getRoot()), jn2VarRememberCompositionContext);
            }
            in2 in2Var3 = composition$ui_release;
            in2Var3.setContent(wk2.composableLambdaInstance(-824421385, z2, new e(en6Var2, jM3924obtainViewportSizePq9zytI)));
            jm2Var.updateRememberedValue(in2Var3);
            obj = in2Var3;
        }
        obj = objRememberedValue;
        pbhVar.setComposition$ui_release((in2) obj);
        jm2Var.endReplaceGroup();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return pbhVar;
    }
}
