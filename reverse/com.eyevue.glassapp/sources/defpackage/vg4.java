package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,957:1\n750#1,9:958\n759#1,4:976\n763#1,23:987\n706#1,4:1010\n710#1,2:1023\n712#1,8:1032\n750#1,9:1040\n759#1,4:1058\n763#1,23:1069\n750#1,9:1092\n759#1,4:1110\n763#1,23:1121\n664#1,6:1144\n706#1,4:1150\n710#1,2:1163\n712#1,7:1172\n670#1,7:1179\n719#1:1186\n677#1,12:1187\n706#1,4:1199\n710#1,2:1212\n712#1,8:1221\n750#1,9:1229\n759#1,4:1247\n763#1,23:1258\n750#1,9:1281\n759#1,4:1299\n763#1,23:1310\n664#1,6:1333\n706#1,4:1339\n710#1,2:1352\n712#1,7:1361\n670#1,7:1368\n719#1:1375\n677#1,12:1376\n706#1,4:1388\n710#1,2:1401\n712#1,8:1410\n706#1,4:1418\n710#1,2:1431\n712#1,8:1440\n706#1,4:1448\n710#1,2:1461\n712#1,8:1470\n116#2,2:967\n33#2,6:969\n118#2:975\n33#2,6:980\n118#2:986\n116#2,2:1014\n33#2,6:1016\n118#2:1022\n33#2,6:1025\n118#2:1031\n116#2,2:1049\n33#2,6:1051\n118#2:1057\n33#2,6:1062\n118#2:1068\n116#2,2:1101\n33#2,6:1103\n118#2:1109\n33#2,6:1114\n118#2:1120\n116#2,2:1154\n33#2,6:1156\n118#2:1162\n33#2,6:1165\n118#2:1171\n116#2,2:1203\n33#2,6:1205\n118#2:1211\n33#2,6:1214\n118#2:1220\n116#2,2:1238\n33#2,6:1240\n118#2:1246\n33#2,6:1251\n118#2:1257\n116#2,2:1290\n33#2,6:1292\n118#2:1298\n33#2,6:1303\n118#2:1309\n116#2,2:1343\n33#2,6:1345\n118#2:1351\n33#2,6:1354\n118#2:1360\n116#2,2:1392\n33#2,6:1394\n118#2:1400\n33#2,6:1403\n118#2:1409\n116#2,2:1422\n33#2,6:1424\n118#2:1430\n33#2,6:1433\n118#2:1439\n116#2,2:1452\n33#2,6:1454\n118#2:1460\n33#2,6:1463\n118#2:1469\n116#2,2:1478\n33#2,6:1480\n118#2:1486\n116#2,2:1487\n33#2,6:1489\n118#2:1495\n116#2,2:1496\n33#2,6:1498\n118#2:1504\n116#2,2:1505\n33#2,6:1507\n118#2:1513\n116#2,2:1514\n33#2,6:1516\n118#2:1522\n116#2,2:1523\n33#2,6:1525\n118#2:1531\n158#3:1532\n148#3:1533\n77#4:1534\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n*L\n78#1:958,9\n78#1:976,4\n78#1:987,23\n142#1:1010,4\n142#1:1023,2\n142#1:1032,8\n369#1:1040,9\n369#1:1058,4\n369#1:1069,23\n380#1:1092,9\n380#1:1110,4\n380#1:1121,23\n406#1:1144,6\n406#1:1150,4\n406#1:1163,2\n406#1:1172,7\n406#1:1179,7\n406#1:1186\n406#1:1187,12\n436#1:1199,4\n436#1:1212,2\n436#1:1221,8\n520#1:1229,9\n520#1:1247,4\n520#1:1258,23\n531#1:1281,9\n531#1:1299,4\n531#1:1310,23\n554#1:1333,6\n554#1:1339,4\n554#1:1352,2\n554#1:1361,7\n554#1:1368,7\n554#1:1375\n554#1:1376,12\n584#1:1388,4\n584#1:1401,2\n584#1:1410,8\n669#1:1418,4\n669#1:1431,2\n669#1:1440,8\n669#1:1448,4\n669#1:1461,2\n669#1:1470,8\n78#1:967,2\n78#1:969,6\n78#1:975\n78#1:980,6\n78#1:986\n142#1:1014,2\n142#1:1016,6\n142#1:1022\n142#1:1025,6\n142#1:1031\n369#1:1049,2\n369#1:1051,6\n369#1:1057\n369#1:1062,6\n369#1:1068\n380#1:1101,2\n380#1:1103,6\n380#1:1109\n380#1:1114,6\n380#1:1120\n406#1:1154,2\n406#1:1156,6\n406#1:1162\n406#1:1165,6\n406#1:1171\n436#1:1203,2\n436#1:1205,6\n436#1:1211\n436#1:1214,6\n436#1:1220\n520#1:1238,2\n520#1:1240,6\n520#1:1246\n520#1:1251,6\n520#1:1257\n531#1:1290,2\n531#1:1292,6\n531#1:1298\n531#1:1303,6\n531#1:1309\n554#1:1343,2\n554#1:1345,6\n554#1:1351\n554#1:1354,6\n554#1:1360\n584#1:1392,2\n584#1:1394,6\n584#1:1400\n584#1:1403,6\n584#1:1409\n669#1:1422,2\n669#1:1424,6\n669#1:1430\n669#1:1433,6\n669#1:1439\n669#1:1452,2\n669#1:1454,6\n669#1:1460\n669#1:1463,6\n669#1:1469\n709#1:1478,2\n709#1:1480,6\n709#1:1486\n711#1:1487,2\n711#1:1489,6\n711#1:1495\n758#1:1496,2\n758#1:1498,6\n758#1:1504\n762#1:1505,2\n762#1:1507,6\n762#1:1513\n884#1:1514,2\n884#1:1516,6\n884#1:1522\n937#1:1523,2\n937#1:1525,6\n937#1:1531\n943#1:1532\n944#1:1533\n945#1:1534\n*E\n"})
public final class vg4 {
    public static final float a;
    public static final float b;
    public static final float c;

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {960}, m = "awaitDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return vg4.m4862awaitDragOrCancellationrnUCldI(null, 0L, this);
        }
    }

    public static final class a0 extends ah8 implements dm6<u1h> {
        public static final a0 a = new a0();

        public a0() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {960}, m = "awaitHorizontalDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return vg4.m4864awaitHorizontalDragOrCancellationrnUCldI(null, 0L, this);
        }
    }

    public static final class b0 extends ah8 implements dm6<u1h> {
        public static final b0 a = new b0();

        public b0() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {965, 1007}, m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", n = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    public static final class c extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public float f;
        public /* synthetic */ Object m;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4865awaitHorizontalPointerSlopOrCancellationgDDlDlE(null, 0L, 0, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {472, 474, 482}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    public static final class c0 extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ gm6<kib, u1h> d;
        public final /* synthetic */ wm6<okc, Float, u1h> e;
        public final /* synthetic */ dm6<u1h> f;
        public final /* synthetic */ dm6<u1h> m;

        public static final class a extends ah8 implements gm6<okc, u1h> {
            public final /* synthetic */ wm6<okc, Float, u1h> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(wm6<? super okc, ? super Float, u1h> wm6Var) {
                super(1);
                this.a = wm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
                invoke2(okcVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza okc okcVar) {
                this.a.invoke(okcVar, Float.valueOf(kib.m2900getYimpl(bkc.positionChange(okcVar))));
                okcVar.consume();
            }
        }

        public static final class b extends ah8 implements wm6<okc, Float, u1h> {
            public final /* synthetic */ gdd.e a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(gdd.e eVar) {
                super(2);
                this.a = eVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, Float f) {
                invoke(okcVar, f.floatValue());
                return u1h.a;
            }

            public final void invoke(@dza okc okcVar, float f) {
                okcVar.consume();
                this.a.a = f;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c0(gm6<? super kib, u1h> gm6Var, wm6<? super okc, ? super Float, u1h> wm6Var, dm6<u1h> dm6Var, dm6<u1h> dm6Var2, uy2<? super c0> uy2Var) {
            super(2, uy2Var);
            this.d = gm6Var;
            this.e = wm6Var;
            this.f = dm6Var;
            this.m = dm6Var2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c0 c0Var = new c0(this.d, this.e, this.f, this.m, uy2Var);
            c0Var.c = obj;
            return c0Var;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c0) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0076  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00af  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ll0 ll0Var;
            ll0 ll0Var2;
            gdd.e eVar;
            okc okcVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    ll0Var = (ll0) this.c;
                    opd.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        eVar = (gdd.e) this.a;
                        ll0Var2 = (ll0) this.c;
                        opd.throwOnFailure(obj);
                        okcVar = (okc) obj;
                        if (okcVar != null) {
                            this.d.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                            this.e.invoke(okcVar, fb1.boxFloat(eVar.a));
                            long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
                            a aVar = new a(this.e);
                            this.c = null;
                            this.a = null;
                            this.b = 3;
                            obj = vg4.m4879verticalDragjO51t88(ll0Var2, jM3604getIdJ3iCeTQ, aVar, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return u1h.a;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    this.f.invoke();
                } else {
                    this.m.invoke();
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ll0 ll0Var3 = (ll0) this.c;
            this.c = ll0Var3;
            this.b = 1;
            Object objAwaitFirstDown$default = exf.awaitFirstDown$default(ll0Var3, false, null, this, 2, null);
            if (objAwaitFirstDown$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            ll0Var = ll0Var3;
            obj = objAwaitFirstDown$default;
            okc okcVar2 = (okc) obj;
            gdd.e eVar2 = new gdd.e();
            long jM3604getIdJ3iCeTQ2 = okcVar2.m3604getIdJ3iCeTQ();
            int iM3609getTypeT8wyACA = okcVar2.m3609getTypeT8wyACA();
            b bVar = new b(eVar2);
            this.c = ll0Var;
            this.a = eVar2;
            this.b = 2;
            obj = vg4.m4871awaitVerticalPointerSlopOrCancellationgDDlDlE(ll0Var, jM3604getIdJ3iCeTQ2, iM3609getTypeT8wyACA, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ll0Var2 = ll0Var;
            eVar = eVar2;
            okcVar = (okc) obj;
            if (okcVar != null) {
                this.d.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                this.e.invoke(okcVar, fb1.boxFloat(eVar.a));
                long jM3604getIdJ3iCeTQ3 = okcVar.m3604getIdJ3iCeTQ();
                a aVar2 = new a(this.e);
                this.c = null;
                this.a = null;
                this.b = 3;
                obj = vg4.m4879verticalDragjO51t88(ll0Var2, jM3604getIdJ3iCeTQ3, aVar2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) obj).booleanValue()) {
                    this.f.invoke();
                } else {
                    this.m.invoke();
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {965, 1007}, m = "awaitHorizontalTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    public static final class d extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public float f;
        public /* synthetic */ Object m;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4866awaitHorizontalTouchSlopOrCancellationjO51t88(null, 0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {108}, m = "drag-jO51t88", n = {"$this$drag_u2djO51t88", "onDrag"}, s = {"L$0", "L$1"})
    public static final class d0 extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public d0(uy2<? super d0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return vg4.m4875dragjO51t88(null, 0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {891}, m = "awaitLongPressOrCancellation-rnUCldI", n = {"initialDown", "longPress"}, s = {"L$0", "L$1"})
    public static final class e extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return vg4.m4867awaitLongPressOrCancellationrnUCldI(null, 0L, this);
        }
    }

    @p9f({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$drag$2\n*L\n1#1,957:1\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 0}, l = {960}, m = "drag-VnAYq1g", n = {"$this$drag_u2dVnAYq1g", "onDrag", "orientation", "motionConsumed", "$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    public static final class e0 extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public /* synthetic */ Object m;

        public e0(uy2<? super e0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4873dragVnAYq1g(null, 0L, null, null, null, this);
        }
    }

    @p9f({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,957:1\n86#2,2:958\n33#2,6:960\n88#2:966\n101#2,2:967\n33#2,6:969\n103#2:975\n101#2,2:976\n33#2,6:978\n103#2:984\n116#2,2:985\n33#2,6:987\n118#2:993\n116#2,2:994\n33#2,6:996\n118#2:1002\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n*L\n895#1:958,2\n895#1:960,6\n895#1:966\n901#1:967,2\n901#1:969,6\n901#1:975\n912#1:976,2\n912#1:978,6\n912#1:984\n916#1:985,2\n916#1:987,6\n916#1:993\n926#1:994,2\n926#1:996,6\n926#1:1002\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", i = {0, 0, 1, 1, 1}, l = {894, 911}, m = "invokeSuspend", n = {"$this$withTimeout", "finished", "$this$withTimeout", "event", "finished"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
    public static final class f extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ gdd.h<okc> e;
        public final /* synthetic */ gdd.h<okc> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(gdd.h<okc> hVar, gdd.h<okc> hVar2, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.e = hVar;
            this.f = hVar2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(this.e, this.f, uy2Var);
            fVar.d = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:20:0x006c A[LOOP:2: B:16:0x005d->B:20:0x006c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:69:0x006f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x0070 A[EDGE_INSN: B:70:0x0070->B:22:0x0070 BREAK  A[LOOP:2: B:16:0x005d->B:20:0x006c], SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7, types: [T, okc] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:35:0x00af). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 328
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vg4.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0}, l = {966}, m = "horizontalDrag-jO51t88", n = {"onDrag", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class f0 extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int m;

        public f0(uy2<? super f0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.m |= Integer.MIN_VALUE;
            return vg4.m4876horizontalDragjO51t88(null, 0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {965, 1007}, m = "awaitTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    public static final class g extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public float f;
        public /* synthetic */ Object m;

        public g(uy2<? super g> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4869awaitTouchSlopOrCancellationjO51t88(null, 0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0}, l = {966}, m = "verticalDrag-jO51t88", n = {"onDrag", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class g0 extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int m;

        public g0(uy2<? super g0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.m |= Integer.MIN_VALUE;
            return vg4.m4879verticalDragjO51t88(null, 0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {960}, m = "awaitVerticalDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"})
    public static final class h extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public h(uy2<? super h> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return vg4.m4870awaitVerticalDragOrCancellationrnUCldI(null, 0L, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {965, 1007}, m = "awaitVerticalPointerSlopOrCancellation-gDDlDlE", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    public static final class i extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public float f;
        public /* synthetic */ Object m;

        public i(uy2<? super i> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4871awaitVerticalPointerSlopOrCancellationgDDlDlE(null, 0L, 0, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {965, 1007}, m = "awaitVerticalTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    public static final class j extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public float f;
        public /* synthetic */ Object m;

        public j(uy2<? super j> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.C |= Integer.MIN_VALUE;
            return vg4.m4872awaitVerticalTouchSlopOrCancellationjO51t88(null, 0L, null, this);
        }
    }

    public static final class k extends ah8 implements gm6<kib, u1h> {
        public static final k a = new k();

        public k() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m4880invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m4880invokek4lQ0M(long j) {
        }
    }

    public static final class l extends ah8 implements dm6<u1h> {
        public static final l a = new l();

        public l() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public static final class m extends ah8 implements dm6<u1h> {
        public static final m a = new m();

        public m() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public static final class n extends ah8 implements wm6<okc, kib, u1h> {
        public final /* synthetic */ gm6<kib, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(gm6<? super kib, u1h> gm6Var) {
            super(2);
            this.a = gm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
            m4881invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m4881invokeUv8p0NA(@dza okc okcVar, long j) {
            this.a.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
        }
    }

    public static final class o extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ dm6<u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(dm6<u1h> dm6Var) {
            super(1);
            this.a = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            this.a.invoke();
        }
    }

    public static final class p extends ah8 implements dm6<Boolean> {
        public static final p a = new p();

        public p() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    @p9f({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9\n+ 2 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,957:1\n750#2,9:958\n759#2,4:976\n763#2,23:987\n664#2,6:1010\n706#2,4:1016\n710#2,2:1029\n712#2,7:1038\n670#2,7:1045\n719#2:1052\n677#2,12:1053\n116#3,2:967\n33#3,6:969\n118#3:975\n33#3,6:980\n118#3:986\n116#3,2:1020\n33#3,6:1022\n118#3:1028\n33#3,6:1031\n118#3:1037\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9\n*L\n251#1:958,9\n251#1:976,4\n251#1:987,23\n268#1:1010,6\n268#1:1016,4\n268#1:1029,2\n268#1:1038,7\n268#1:1045,7\n268#1:1052\n268#1:1053,12\n251#1:967,2\n251#1:969,6\n251#1:975\n251#1:980,6\n251#1:986\n268#1:1020,2\n268#1:1022,6\n268#1:1028\n268#1:1031,6\n268#1:1037\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9", f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {uq9.z1, 244, 965, 1007, 1018}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "initialDown", "awaitTouchSlop", "$this$awaitEachGesture", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "F$0", "L$0", "L$2", "L$3", "L$4"})
    public static final class q extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public float C;
        public int F;
        public /* synthetic */ Object H;
        public final /* synthetic */ dm6<Boolean> L;
        public final /* synthetic */ xqb M;
        public final /* synthetic */ wm6<okc, kib, u1h> N;
        public final /* synthetic */ wm6<okc, kib, u1h> Q;
        public final /* synthetic */ dm6<u1h> X;
        public final /* synthetic */ gm6<okc, u1h> Y;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(dm6<Boolean> dm6Var, xqb xqbVar, wm6<? super okc, ? super kib, u1h> wm6Var, wm6<? super okc, ? super kib, u1h> wm6Var2, dm6<u1h> dm6Var2, gm6<? super okc, u1h> gm6Var, uy2<? super q> uy2Var) {
            super(2, uy2Var);
            this.L = dm6Var;
            this.M = xqbVar;
            this.N = wm6Var;
            this.Q = wm6Var2;
            this.X = dm6Var2;
            this.Y = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            q qVar = new q(this.L, this.M, this.N, this.Q, this.X, this.Y, uy2Var);
            qVar.H = obj;
            return qVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((q) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:152:0x0185 A[EDGE_INSN: B:152:0x0185->B:43:0x0185 BREAK  A[LOOP:2: B:37:0x0160->B:41:0x0179], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x0162  */
        /* JADX WARN: Code duplicated, block: B:41:0x0179 A[LOOP:2: B:37:0x0160->B:41:0x0179, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0121 -> B:78:0x0218). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0207 -> B:75:0x020f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0280 -> B:93:0x0283). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 847
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vg4.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class r extends ah8 implements gm6<kib, u1h> {
        public static final r a = new r();

        public r() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m4882invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m4882invokek4lQ0M(long j) {
        }
    }

    public static final class s extends ah8 implements dm6<u1h> {
        public static final s a = new s();

        public s() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public static final class t extends ah8 implements dm6<u1h> {
        public static final t a = new t();

        public t() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    @p9f({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,957:1\n33#2,6:958\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n*L\n328#1:958,6\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", i = {0, 1, 2}, l = {svg.a.q, svg.a.r, 322}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "L$0"})
    public static final class u extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<kib, u1h> c;
        public final /* synthetic */ dm6<u1h> d;
        public final /* synthetic */ dm6<u1h> e;
        public final /* synthetic */ wm6<okc, kib, u1h> f;

        public static final class a extends ah8 implements gm6<okc, u1h> {
            public final /* synthetic */ wm6<okc, kib, u1h> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(wm6<? super okc, ? super kib, u1h> wm6Var) {
                super(1);
                this.a = wm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
                invoke2(okcVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza okc okcVar) {
                this.a.invoke(okcVar, kib.m2888boximpl(bkc.positionChange(okcVar)));
                okcVar.consume();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(gm6<? super kib, u1h> gm6Var, dm6<u1h> dm6Var, dm6<u1h> dm6Var2, wm6<? super okc, ? super kib, u1h> wm6Var, uy2<? super u> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
            this.d = dm6Var;
            this.e = dm6Var2;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            u uVar = new u(this.c, this.d, this.e, this.f, uy2Var);
            uVar.b = obj;
            return uVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((u) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0062 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0085  */
        /* JADX WARN: Code duplicated, block: B:35:0x008e A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x009d A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00ac A[SYNTHETIC] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ll0 ll0Var;
            okc okcVar;
            ll0 ll0Var2;
            List<okc> changes;
            int size;
            int i;
            okc okcVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        ll0Var = (ll0) this.b;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i2 == 2) {
                            ll0Var = (ll0) this.b;
                            opd.throwOnFailure(obj);
                            okcVar = (okc) obj;
                            if (okcVar != null) {
                                this.c.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                                long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
                                a aVar = new a(this.f);
                                this.b = ll0Var;
                                this.a = 3;
                                obj = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ, aVar, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ll0Var2 = ll0Var;
                            }
                            return u1h.a;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ll0Var2 = (ll0) this.b;
                        opd.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        changes = ll0Var2.getCurrentEvent().getChanges();
                        size = changes.size();
                        for (i = 0; i < size; i++) {
                            okcVar2 = changes.get(i);
                            if (bkc.changedToUp(okcVar2)) {
                                okcVar2.consume();
                            }
                        }
                        this.d.invoke();
                    } else {
                        this.e.invoke();
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                ll0Var = (ll0) this.b;
                this.b = ll0Var;
                this.a = 1;
                obj = exf.awaitFirstDown$default(ll0Var, false, null, this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long jM3604getIdJ3iCeTQ2 = ((okc) obj).m3604getIdJ3iCeTQ();
                this.b = ll0Var;
                this.a = 2;
                obj = vg4.m4867awaitLongPressOrCancellationrnUCldI(ll0Var, jM3604getIdJ3iCeTQ2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                okcVar = (okc) obj;
                if (okcVar != null) {
                    this.c.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                    long jM3604getIdJ3iCeTQ3 = okcVar.m3604getIdJ3iCeTQ();
                    a aVar2 = new a(this.f);
                    this.b = ll0Var;
                    this.a = 3;
                    obj = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ3, aVar2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ll0Var2 = ll0Var;
                    if (((Boolean) obj).booleanValue()) {
                        changes = ll0Var2.getCurrentEvent().getChanges();
                        size = changes.size();
                        while (i < size) {
                            okcVar2 = changes.get(i);
                            if (bkc.changedToUp(okcVar2)) {
                                okcVar2.consume();
                            }
                        }
                        this.d.invoke();
                    } else {
                        this.e.invoke();
                    }
                }
                return u1h.a;
            } catch (CancellationException e) {
                this.e.invoke();
                throw e;
            }
        }
    }

    public static final class v extends ah8 implements gm6<kib, u1h> {
        public static final v a = new v();

        public v() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m4883invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m4883invokek4lQ0M(long j) {
        }
    }

    public static final class w extends ah8 implements dm6<u1h> {
        public static final w a = new w();

        public w() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public static final class x extends ah8 implements dm6<u1h> {
        public static final x a = new x();

        public x() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {620, 622, 633}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    public static final class y extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ gm6<kib, u1h> d;
        public final /* synthetic */ wm6<okc, Float, u1h> e;
        public final /* synthetic */ dm6<u1h> f;
        public final /* synthetic */ dm6<u1h> m;

        public static final class a extends ah8 implements gm6<okc, u1h> {
            public final /* synthetic */ wm6<okc, Float, u1h> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(wm6<? super okc, ? super Float, u1h> wm6Var) {
                super(1);
                this.a = wm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
                invoke2(okcVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza okc okcVar) {
                this.a.invoke(okcVar, Float.valueOf(kib.m2899getXimpl(bkc.positionChange(okcVar))));
                okcVar.consume();
            }
        }

        public static final class b extends ah8 implements wm6<okc, Float, u1h> {
            public final /* synthetic */ gdd.e a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(gdd.e eVar) {
                super(2);
                this.a = eVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, Float f) {
                invoke(okcVar, f.floatValue());
                return u1h.a;
            }

            public final void invoke(@dza okc okcVar, float f) {
                okcVar.consume();
                this.a.a = f;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(gm6<? super kib, u1h> gm6Var, wm6<? super okc, ? super Float, u1h> wm6Var, dm6<u1h> dm6Var, dm6<u1h> dm6Var2, uy2<? super y> uy2Var) {
            super(2, uy2Var);
            this.d = gm6Var;
            this.e = wm6Var;
            this.f = dm6Var;
            this.m = dm6Var2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            y yVar = new y(this.d, this.e, this.f, this.m, uy2Var);
            yVar.c = obj;
            return yVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((y) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0076  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00af  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ll0 ll0Var;
            ll0 ll0Var2;
            gdd.e eVar;
            okc okcVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    ll0Var = (ll0) this.c;
                    opd.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        eVar = (gdd.e) this.a;
                        ll0Var2 = (ll0) this.c;
                        opd.throwOnFailure(obj);
                        okcVar = (okc) obj;
                        if (okcVar != null) {
                            this.d.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                            this.e.invoke(okcVar, fb1.boxFloat(eVar.a));
                            long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
                            a aVar = new a(this.e);
                            this.c = null;
                            this.a = null;
                            this.b = 3;
                            obj = vg4.m4876horizontalDragjO51t88(ll0Var2, jM3604getIdJ3iCeTQ, aVar, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return u1h.a;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    this.f.invoke();
                } else {
                    this.m.invoke();
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ll0 ll0Var3 = (ll0) this.c;
            this.c = ll0Var3;
            this.b = 1;
            Object objAwaitFirstDown$default = exf.awaitFirstDown$default(ll0Var3, false, null, this, 2, null);
            if (objAwaitFirstDown$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            ll0Var = ll0Var3;
            obj = objAwaitFirstDown$default;
            okc okcVar2 = (okc) obj;
            gdd.e eVar2 = new gdd.e();
            long jM3604getIdJ3iCeTQ2 = okcVar2.m3604getIdJ3iCeTQ();
            int iM3609getTypeT8wyACA = okcVar2.m3609getTypeT8wyACA();
            b bVar = new b(eVar2);
            this.c = ll0Var;
            this.a = eVar2;
            this.b = 2;
            obj = vg4.m4865awaitHorizontalPointerSlopOrCancellationgDDlDlE(ll0Var, jM3604getIdJ3iCeTQ2, iM3609getTypeT8wyACA, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ll0Var2 = ll0Var;
            eVar = eVar2;
            okcVar = (okc) obj;
            if (okcVar != null) {
                this.d.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                this.e.invoke(okcVar, fb1.boxFloat(eVar.a));
                long jM3604getIdJ3iCeTQ3 = okcVar.m3604getIdJ3iCeTQ();
                a aVar2 = new a(this.e);
                this.c = null;
                this.a = null;
                this.b = 3;
                obj = vg4.m4876horizontalDragjO51t88(ll0Var2, jM3604getIdJ3iCeTQ3, aVar2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) obj).booleanValue()) {
                    this.f.invoke();
                } else {
                    this.m.invoke();
                }
            }
            return u1h.a;
        }
    }

    public static final class z extends ah8 implements gm6<kib, u1h> {
        public static final z a = new z();

        public z() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m4884invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m4884invokek4lQ0M(long j) {
        }
    }

    static {
        float fM5426constructorimpl = yf4.m5426constructorimpl((float) 0.125d);
        a = fM5426constructorimpl;
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(18);
        b = fM5426constructorimpl2;
        c = fM5426constructorimpl / fM5426constructorimpl2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[LOOP:0: B:23:0x0078->B:27:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0092 A[EDGE_INSN: B:54:0x0092->B:29:0x0092 BREAK  A[LOOP:0: B:23:0x0078->B:27:0x008e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final java.lang.Object m4862awaitDragOrCancellationrnUCldI(@defpackage.dza defpackage.ll0 r17, long r18, @defpackage.dza defpackage.uy2<? super defpackage.okc> r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4862awaitDragOrCancellationrnUCldI(ll0, long, uy2):java.lang.Object");
    }

    /* JADX INFO: renamed from: awaitDragOrUp-jO51t88, reason: not valid java name */
    private static final Object m4863awaitDragOrUpjO51t88(ll0 ll0Var, long j2, gm6<? super okc, Boolean> gm6Var, uy2<? super okc> uy2Var) {
        okc okcVar;
        gdd.g gVar = new gdd.g();
        gVar.a = j2;
        while (true) {
            wp7.mark(0);
            okc okcVar2 = null;
            Object objAwaitPointerEvent$default = ll0.awaitPointerEvent$default(ll0Var, null, uy2Var, 1, null);
            wp7.mark(1);
            akc akcVar = (akc) objAwaitPointerEvent$default;
            List<okc> changes = akcVar.getChanges();
            int size = changes.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    okcVar = null;
                    break;
                }
                okcVar = changes.get(i2);
                if (Boolean.valueOf(mkc.m3288equalsimpl0(okcVar.m3604getIdJ3iCeTQ(), gVar.a)).booleanValue()) {
                    break;
                }
                i2++;
            }
            okc okcVar3 = okcVar;
            if (okcVar3 == null) {
                return null;
            }
            if (bkc.changedToUpIgnoreConsumed(okcVar3)) {
                List<okc> changes2 = akcVar.getChanges();
                int size2 = changes2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    okc okcVar4 = changes2.get(i3);
                    if (Boolean.valueOf(okcVar4.getPressed()).booleanValue()) {
                        okcVar2 = okcVar4;
                        break;
                    }
                }
                okc okcVar5 = okcVar2;
                if (okcVar5 == null) {
                    return okcVar3;
                }
                gVar.a = okcVar5.m3604getIdJ3iCeTQ();
            } else if (gm6Var.invoke(okcVar3).booleanValue()) {
                return okcVar3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[LOOP:0: B:23:0x0078->B:27:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[EDGE_INSN: B:56:0x0092->B:29:0x0092 BREAK  A[LOOP:0: B:23:0x0078->B:27:0x008e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitHorizontalDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final java.lang.Object m4864awaitHorizontalDragOrCancellationrnUCldI(@defpackage.dza defpackage.ll0 r17, long r18, @defpackage.dza defpackage.uy2<? super defpackage.okc> r20) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4864awaitHorizontalDragOrCancellationrnUCldI(ll0, long, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2 A[LOOP:0: B:25:0x00c9->B:29:0x00e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8 A[EDGE_INSN: B:69:0x00e8->B:31:0x00e8 BREAK  A[LOOP:0: B:25:0x00c9->B:29:0x00e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0165 -> B:62:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    public static final java.lang.Object m4865awaitHorizontalPointerSlopOrCancellationgDDlDlE(@defpackage.dza defpackage.ll0 r19, long r20, int r22, @defpackage.dza defpackage.wm6<? super defpackage.okc, ? super java.lang.Float, defpackage.u1h> r23, @defpackage.dza defpackage.uy2<? super defpackage.okc> r24) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4865awaitHorizontalPointerSlopOrCancellationgDDlDlE(ll0, long, int, wm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6 A[LOOP:0: B:25:0x00cd->B:29:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec A[EDGE_INSN: B:69:0x00ec->B:31:0x00ec BREAK  A[LOOP:0: B:25:0x00cd->B:29:0x00e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0169 -> B:62:0x016f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4866awaitHorizontalTouchSlopOrCancellationjO51t88(@defpackage.dza defpackage.ll0 r18, long r19, @defpackage.dza defpackage.wm6<? super defpackage.okc, ? super java.lang.Float, defpackage.u1h> r21, @defpackage.dza defpackage.uy2<? super defpackage.okc> r22) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4866awaitHorizontalTouchSlopOrCancellationjO51t88(ll0, long, wm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Object, okc] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6, types: [okc] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    @k1b
    /* JADX INFO: renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    public static final Object m4867awaitLongPressOrCancellationrnUCldI(@dza ll0 ll0Var, long j2, @dza uy2<? super okc> uy2Var) {
        e eVar;
        okc okcVar;
        ?? r10;
        gdd.h hVar;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i2 = eVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.d = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(uy2Var);
            }
        } else {
            eVar = new e(uy2Var);
        }
        Object obj = eVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = eVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            if (m4877isPointerUpDmW0f2w(ll0Var.getCurrentEvent(), j2)) {
                return null;
            }
            List<okc> changes = ll0Var.getCurrentEvent().getChanges();
            int size = changes.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    okcVar = null;
                    break;
                }
                okcVar = changes.get(i4);
                if (mkc.m3288equalsimpl0(okcVar.m3604getIdJ3iCeTQ(), j2)) {
                    break;
                }
                i4++;
            }
            r10 = okcVar;
            if (r10 == 0) {
                return null;
            }
            gdd.h hVar2 = new gdd.h();
            gdd.h hVar3 = new gdd.h();
            hVar3.a = r10;
            long longPressTimeoutMillis = ll0Var.getViewConfiguration().getLongPressTimeoutMillis();
            try {
                f fVar = new f(hVar3, hVar2, null);
                eVar.a = r10;
                eVar.b = hVar2;
                eVar.d = 1;
                if (ll0Var.withTimeout(longPressTimeoutMillis, fVar, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            } catch (dkc unused) {
                hVar = hVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) eVar.b;
            r10 = (okc) eVar.a;
            try {
                opd.throwOnFailure(obj);
                return null;
            } catch (dkc unused2) {
            }
        }
        okc okcVar2 = (okc) hVar.a;
        return okcVar2 == null ? r10 : okcVar2;
    }

    /* JADX INFO: renamed from: awaitPointerSlopOrCancellation-pn7EDYM, reason: not valid java name */
    private static final Object m4868awaitPointerSlopOrCancellationpn7EDYM(ll0 ll0Var, long j2, int i2, xqb xqbVar, wm6<? super okc, ? super kib, u1h> wm6Var, uy2<? super okc> uy2Var) {
        okc okcVar;
        uy2<? super okc> uy2Var2;
        okc okcVar2;
        uy2<? super okc> uy2Var3 = uy2Var;
        if (m4877isPointerUpDmW0f2w(ll0Var.getCurrentEvent(), j2)) {
            return null;
        }
        float fM4878pointerSlopE8SPZFQ = m4878pointerSlopE8SPZFQ(ll0Var.getViewConfiguration(), i2);
        gdd.g gVar = new gdd.g();
        gVar.a = j2;
        wfg wfgVar = new wfg(xqbVar);
        while (true) {
            wp7.mark(0);
            Object objAwaitPointerEvent$default = ll0.awaitPointerEvent$default(ll0Var, null, uy2Var3, 1, null);
            wp7.mark(1);
            akc akcVar = (akc) objAwaitPointerEvent$default;
            List<okc> changes = akcVar.getChanges();
            int size = changes.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    okcVar = null;
                    break;
                }
                okcVar = changes.get(i3);
                if (Boolean.valueOf(mkc.m3288equalsimpl0(okcVar.m3604getIdJ3iCeTQ(), gVar.a)).booleanValue()) {
                    break;
                }
                i3++;
            }
            okc okcVar3 = okcVar;
            if (okcVar3 == null || okcVar3.isConsumed()) {
                return null;
            }
            if (bkc.changedToUpIgnoreConsumed(okcVar3)) {
                List<okc> changes2 = akcVar.getChanges();
                int size2 = changes2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        okcVar2 = null;
                        break;
                    }
                    okcVar2 = changes2.get(i4);
                    if (Boolean.valueOf(okcVar2.getPressed()).booleanValue()) {
                        break;
                    }
                    i4++;
                }
                okc okcVar4 = okcVar2;
                if (okcVar4 == null) {
                    return null;
                }
                gVar.a = okcVar4.m3604getIdJ3iCeTQ();
            } else {
                kib kibVarM5035addPointerInputChangeGcwITfU = wfgVar.m5035addPointerInputChangeGcwITfU(okcVar3, fM4878pointerSlopE8SPZFQ);
                if (kibVarM5035addPointerInputChangeGcwITfU != null) {
                    wm6Var.invoke(okcVar3, kibVarM5035addPointerInputChangeGcwITfU);
                    if (okcVar3.isConsumed()) {
                        return okcVar3;
                    }
                    wfgVar.reset();
                } else {
                    ckc ckcVar = ckc.Final;
                    wp7.mark(0);
                    uy2Var2 = uy2Var;
                    ll0Var.awaitPointerEvent(ckcVar, uy2Var2);
                    wp7.mark(1);
                    if (okcVar3.isConsumed()) {
                        return null;
                    }
                }
                uy2Var3 = uy2Var2;
            }
            uy2Var2 = uy2Var;
            uy2Var3 = uy2Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5 A[LOOP:0: B:25:0x00cc->B:29:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb A[EDGE_INSN: B:69:0x00eb->B:31:0x00eb BREAK  A[LOOP:0: B:25:0x00cc->B:29:0x00e5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x015c -> B:62:0x0162). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4869awaitTouchSlopOrCancellationjO51t88(@defpackage.dza defpackage.ll0 r18, long r19, @defpackage.dza defpackage.wm6<? super defpackage.okc, ? super defpackage.kib, defpackage.u1h> r21, @defpackage.dza defpackage.uy2<? super defpackage.okc> r22) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4869awaitTouchSlopOrCancellationjO51t88(ll0, long, wm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[LOOP:0: B:23:0x0078->B:27:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[EDGE_INSN: B:56:0x0092->B:29:0x0092 BREAK  A[LOOP:0: B:23:0x0078->B:27:0x008e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitVerticalDragOrCancellation-rnUCldI, reason: not valid java name */
    public static final java.lang.Object m4870awaitVerticalDragOrCancellationrnUCldI(@defpackage.dza defpackage.ll0 r17, long r18, @defpackage.dza defpackage.uy2<? super defpackage.okc> r20) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4870awaitVerticalDragOrCancellationrnUCldI(ll0, long, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2 A[LOOP:0: B:25:0x00c9->B:29:0x00e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8 A[EDGE_INSN: B:69:0x00e8->B:31:0x00e8 BREAK  A[LOOP:0: B:25:0x00c9->B:29:0x00e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0165 -> B:62:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitVerticalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    public static final java.lang.Object m4871awaitVerticalPointerSlopOrCancellationgDDlDlE(@defpackage.dza defpackage.ll0 r19, long r20, int r22, @defpackage.dza defpackage.wm6<? super defpackage.okc, ? super java.lang.Float, defpackage.u1h> r23, @defpackage.dza defpackage.uy2<? super defpackage.okc> r24) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4871awaitVerticalPointerSlopOrCancellationgDDlDlE(ll0, long, int, wm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6 A[LOOP:0: B:25:0x00cd->B:29:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec A[EDGE_INSN: B:69:0x00ec->B:31:0x00ec BREAK  A[LOOP:0: B:25:0x00cd->B:29:0x00e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0169 -> B:62:0x016f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: awaitVerticalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4872awaitVerticalTouchSlopOrCancellationjO51t88(@defpackage.dza defpackage.ll0 r18, long r19, @defpackage.dza defpackage.wm6<? super defpackage.okc, ? super java.lang.Float, defpackage.u1h> r21, @defpackage.dza defpackage.uy2<? super defpackage.okc> r22) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4872awaitVerticalTouchSlopOrCancellationjO51t88(ll0, long, wm6, uy2):java.lang.Object");
    }

    @k1b
    public static final Object detectDragGestures(@dza zkc zkcVar, @dza gm6<? super kib, u1h> gm6Var, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2, @dza wm6<? super okc, ? super kib, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objDetectDragGestures = detectDragGestures(zkcVar, new n(gm6Var), new o(dm6Var), dm6Var2, p.a, null, wm6Var, uy2Var);
        return objDetectDragGestures == w08.getCOROUTINE_SUSPENDED() ? objDetectDragGestures : u1h.a;
    }

    public static /* synthetic */ Object detectDragGestures$default(zkc zkcVar, gm6 gm6Var, dm6 dm6Var, dm6 dm6Var2, wm6 wm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = k.a;
        }
        gm6 gm6Var2 = gm6Var;
        if ((i2 & 2) != 0) {
            dm6Var = l.a;
        }
        dm6 dm6Var3 = dm6Var;
        if ((i2 & 4) != 0) {
            dm6Var2 = m.a;
        }
        return detectDragGestures(zkcVar, gm6Var2, dm6Var3, dm6Var2, wm6Var, uy2Var);
    }

    @k1b
    public static final Object detectDragGesturesAfterLongPress(@dza zkc zkcVar, @dza gm6<? super kib, u1h> gm6Var, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2, @dza wm6<? super okc, ? super kib, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new u(gm6Var, dm6Var, dm6Var2, wm6Var, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    public static /* synthetic */ Object detectDragGesturesAfterLongPress$default(zkc zkcVar, gm6 gm6Var, dm6 dm6Var, dm6 dm6Var2, wm6 wm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = r.a;
        }
        gm6 gm6Var2 = gm6Var;
        if ((i2 & 2) != 0) {
            dm6Var = s.a;
        }
        dm6 dm6Var3 = dm6Var;
        if ((i2 & 4) != 0) {
            dm6Var2 = t.a;
        }
        return detectDragGesturesAfterLongPress(zkcVar, gm6Var2, dm6Var3, dm6Var2, wm6Var, uy2Var);
    }

    @k1b
    public static final Object detectHorizontalDragGestures(@dza zkc zkcVar, @dza gm6<? super kib, u1h> gm6Var, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2, @dza wm6<? super okc, ? super Float, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new y(gm6Var, wm6Var, dm6Var, dm6Var2, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    public static /* synthetic */ Object detectHorizontalDragGestures$default(zkc zkcVar, gm6 gm6Var, dm6 dm6Var, dm6 dm6Var2, wm6 wm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = v.a;
        }
        gm6 gm6Var2 = gm6Var;
        if ((i2 & 2) != 0) {
            dm6Var = w.a;
        }
        dm6 dm6Var3 = dm6Var;
        if ((i2 & 4) != 0) {
            dm6Var2 = x.a;
        }
        return detectHorizontalDragGestures(zkcVar, gm6Var2, dm6Var3, dm6Var2, wm6Var, uy2Var);
    }

    @k1b
    public static final Object detectVerticalDragGestures(@dza zkc zkcVar, @dza gm6<? super kib, u1h> gm6Var, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2, @dza wm6<? super okc, ? super Float, u1h> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new c0(gm6Var, wm6Var, dm6Var, dm6Var2, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    public static /* synthetic */ Object detectVerticalDragGestures$default(zkc zkcVar, gm6 gm6Var, dm6 dm6Var, dm6 dm6Var2, wm6 wm6Var, uy2 uy2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = z.a;
        }
        gm6 gm6Var2 = gm6Var;
        if ((i2 & 2) != 0) {
            dm6Var = a0.a;
        }
        dm6 dm6Var3 = dm6Var;
        if ((i2 & 4) != 0) {
            dm6Var2 = b0.a;
        }
        return detectVerticalDragGestures(zkcVar, gm6Var2, dm6Var3, dm6Var2, wm6Var, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7 A[LOOP:0: B:24:0x009e->B:28:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd A[EDGE_INSN: B:71:0x00bd->B:30:0x00bd BREAK  A[LOOP:0: B:24:0x009e->B:28:0x00b7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008d -> B:23:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: drag-VnAYq1g, reason: not valid java name */
    public static final java.lang.Object m4873dragVnAYq1g(@defpackage.dza defpackage.ll0 r19, long r20, @defpackage.dza defpackage.gm6<? super defpackage.okc, defpackage.u1h> r22, @defpackage.k1b defpackage.xqb r23, @defpackage.dza defpackage.gm6<? super defpackage.okc, java.lang.Boolean> r24, @defpackage.dza defpackage.uy2<? super defpackage.okc> r25) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4873dragVnAYq1g(ll0, long, gm6, xqb, gm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: drag-VnAYq1g$$forInline, reason: not valid java name */
    private static final Object m4874dragVnAYq1g$$forInline(ll0 ll0Var, long j2, gm6<? super okc, u1h> gm6Var, xqb xqbVar, gm6<? super okc, Boolean> gm6Var2, uy2<? super okc> uy2Var) {
        okc okcVar;
        okc okcVar2;
        okc okcVar3;
        float fM2900getYimpl;
        long jM3604getIdJ3iCeTQ = j2;
        if (m4877isPointerUpDmW0f2w(ll0Var.getCurrentEvent(), jM3604getIdJ3iCeTQ)) {
            return null;
        }
        while (true) {
            gdd.g gVar = new gdd.g();
            gVar.a = jM3604getIdJ3iCeTQ;
            while (true) {
                int i2 = 0;
                wp7.mark(0);
                Object objAwaitPointerEvent$default = ll0.awaitPointerEvent$default(ll0Var, null, uy2Var, 1, null);
                wp7.mark(1);
                akc akcVar = (akc) objAwaitPointerEvent$default;
                List<okc> changes = akcVar.getChanges();
                int size = changes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        okcVar = null;
                        break;
                    }
                    okcVar = changes.get(i3);
                    if (Boolean.valueOf(mkc.m3288equalsimpl0(okcVar.m3604getIdJ3iCeTQ(), gVar.a)).booleanValue()) {
                        break;
                    }
                    i3++;
                }
                okcVar2 = okcVar;
                if (okcVar2 == null) {
                    okcVar2 = null;
                    break;
                }
                if (bkc.changedToUpIgnoreConsumed(okcVar2)) {
                    List<okc> changes2 = akcVar.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i2 >= size2) {
                            okcVar3 = null;
                            break;
                        }
                        okcVar3 = changes2.get(i2);
                        if (Boolean.valueOf(okcVar3.getPressed()).booleanValue()) {
                            break;
                        }
                        i2++;
                    }
                    okc okcVar4 = okcVar3;
                    if (okcVar4 == null) {
                        break;
                    }
                    gVar.a = okcVar4.m3604getIdJ3iCeTQ();
                } else {
                    long jPositionChangeIgnoreConsumed = bkc.positionChangeIgnoreConsumed(okcVar2);
                    if (xqbVar == null) {
                        fM2900getYimpl = kib.m2897getDistanceimpl(jPositionChangeIgnoreConsumed);
                    } else {
                        fM2900getYimpl = xqbVar == xqb.Vertical ? kib.m2900getYimpl(jPositionChangeIgnoreConsumed) : kib.m2899getXimpl(jPositionChangeIgnoreConsumed);
                    }
                    if (Boolean.valueOf((fM2900getYimpl == 0.0f ? 1 : 0) ^ 1).booleanValue()) {
                        break;
                    }
                }
            }
            if (okcVar2 == null || gm6Var2.invoke(okcVar2).booleanValue()) {
                return null;
            }
            if (bkc.changedToUpIgnoreConsumed(okcVar2)) {
                return okcVar2;
            }
            gm6Var.invoke(okcVar2);
            jM3604getIdJ3iCeTQ = okcVar2.m3604getIdJ3iCeTQ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: drag-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4875dragjO51t88(@defpackage.dza defpackage.ll0 r4, long r5, @defpackage.dza defpackage.gm6<? super defpackage.okc, defpackage.u1h> r7, @defpackage.dza defpackage.uy2<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof vg4.d0
            if (r0 == 0) goto L13
            r0 = r8
            vg4$d0 r0 = (vg4.d0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            vg4$d0 r0 = new vg4$d0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.c
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.b
            gm6 r4 = (defpackage.gm6) r4
            java.lang.Object r5 = r0.a
            ll0 r5 = (defpackage.ll0) r5
            defpackage.opd.throwOnFailure(r8)
            r7 = r4
            r4 = r5
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            defpackage.opd.throwOnFailure(r8)
        L3e:
            r0.a = r4
            r0.b = r7
            r0.d = r3
            java.lang.Object r8 = m4862awaitDragOrCancellationrnUCldI(r4, r5, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            okc r8 = (defpackage.okc) r8
            if (r8 != 0) goto L55
            r4 = 0
            java.lang.Boolean r4 = defpackage.fb1.boxBoolean(r4)
            return r4
        L55:
            boolean r5 = defpackage.bkc.changedToUpIgnoreConsumed(r8)
            if (r5 == 0) goto L60
            java.lang.Boolean r4 = defpackage.fb1.boxBoolean(r3)
            return r4
        L60:
            r7.invoke(r8)
            long r5 = r8.m3604getIdJ3iCeTQ()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4875dragjO51t88(ll0, long, gm6, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[LOOP:0: B:24:0x0094->B:28:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6 A[EDGE_INSN: B:74:0x00b6->B:30:0x00b6 BREAK  A[LOOP:0: B:24:0x0094->B:28:0x00ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:23:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: horizontalDrag-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4876horizontalDragjO51t88(@defpackage.dza defpackage.ll0 r18, long r19, @defpackage.dza defpackage.gm6<? super defpackage.okc, defpackage.u1h> r21, @defpackage.dza defpackage.uy2<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4876horizontalDragjO51t88(ll0, long, gm6, uy2):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m4877isPointerUpDmW0f2w(akc akcVar, long j2) {
        okc okcVar;
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                okcVar = null;
                break;
            }
            okcVar = changes.get(i2);
            if (mkc.m3288equalsimpl0(okcVar.m3604getIdJ3iCeTQ(), j2)) {
                break;
            }
            i2++;
        }
        okc okcVar2 = okcVar;
        if (okcVar2 != null && okcVar2.getPressed()) {
            z2 = true;
        }
        return true ^ z2;
    }

    /* JADX INFO: renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m4878pointerSlopE8SPZFQ(@dza bgh bghVar, int i2) {
        return glc.m1969equalsimpl0(i2, glc.b.m1974getMouseT8wyACA()) ? bghVar.getTouchSlop() * c : bghVar.getTouchSlop();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[LOOP:0: B:24:0x0094->B:28:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6 A[EDGE_INSN: B:74:0x00b6->B:30:0x00b6 BREAK  A[LOOP:0: B:24:0x0094->B:28:0x00ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:23:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    /* JADX INFO: renamed from: verticalDrag-jO51t88, reason: not valid java name */
    public static final java.lang.Object m4879verticalDragjO51t88(@defpackage.dza defpackage.ll0 r18, long r19, @defpackage.dza defpackage.gm6<? super defpackage.okc, defpackage.u1h> r21, @defpackage.dza defpackage.uy2<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg4.m4879verticalDragjO51t88(ll0, long, gm6, uy2):java.lang.Object");
    }

    @k1b
    public static final Object detectDragGestures(@dza zkc zkcVar, @dza wm6<? super okc, ? super kib, u1h> wm6Var, @dza gm6<? super okc, u1h> gm6Var, @dza dm6<u1h> dm6Var, @dza dm6<Boolean> dm6Var2, @k1b xqb xqbVar, @dza wm6<? super okc, ? super kib, u1h> wm6Var2, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new q(dm6Var2, xqbVar, wm6Var, wm6Var2, dm6Var, gm6Var, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }
}
