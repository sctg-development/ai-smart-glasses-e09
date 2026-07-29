package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n33#2,6:445\n33#2,6:451\n33#2,6:457\n33#2,6:463\n33#2,6:469\n33#2,6:475\n33#2,6:481\n86#2,2:487\n33#2,6:489\n88#2:495\n86#2,2:496\n33#2,6:498\n88#2:504\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n*L\n134#1:445,6\n165#1:451,6\n188#1:457,6\n247#1:463,6\n322#1:469,6\n358#1:475,6\n384#1:481,6\n426#1:487,2\n426#1:489,6\n426#1:495\n443#1:496,2\n443#1:498,6\n443#1:504\n*E\n"})
public final class qde {
    public static final int a = 8675309;

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0}, l = {svg.c.w}, m = "awaitDown", n = {"$this$awaitDown"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return qde.awaitDown(null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1}, l = {158, 181}, m = "mouseSelection", n = {"$this$mouseSelection", "observer", "$this$mouseSelection", "observer"}, s = {"L$0", "L$1", "L$0", "L$1"})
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
            return qde.mouseSelection(null, null, null, null, this);
        }
    }

    public static final class c extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ yja a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(yja yjaVar) {
            super(1);
            this.a = yjaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            if (this.a.mo2559onExtendDragk4lQ0M(okcVar.m3606getPositionF1C5BW0())) {
                okcVar.consume();
            }
        }
    }

    public static final class d extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ yja a;
        public final /* synthetic */ lde b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(yja yjaVar, lde ldeVar) {
            super(1);
            this.a = yjaVar;
            this.b = ldeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            if (this.a.mo2557onDrag3MmeM6k(okcVar.m3606getPositionF1C5BW0(), this.b)) {
                okcVar.consume();
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1}, l = {351, 377}, m = "mouseSelectionBtf2", n = {"$this$mouseSelectionBtf2", "observer", "$this$mouseSelectionBtf2", "observer"}, s = {"L$0", "L$1", "L$0", "L$1"})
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
            return qde.mouseSelectionBtf2(null, null, null, null, this);
        }
    }

    public static final class f extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ yja a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(yja yjaVar) {
            super(1);
            this.a = yjaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            if (this.a.mo2559onExtendDragk4lQ0M(okcVar.m3606getPositionF1C5BW0())) {
                okcVar.consume();
            }
        }
    }

    public static final class g extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ yja a;
        public final /* synthetic */ lde b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(yja yjaVar, lde ldeVar) {
            super(1);
            this.a = yjaVar;
            this.b = ldeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            if (this.a.mo2557onDrag3MmeM6k(okcVar.m3606getPositionF1C5BW0(), this.b)) {
                okcVar.consume();
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", f = "SelectionGestures.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ yja c;
        public final /* synthetic */ x1g d;

        @p9f({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGestureInput$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n86#2,2:445\n33#2,6:447\n88#2:453\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGestureInput$1$1\n*L\n109#1:445,2\n109#1:447,6\n109#1:453\n*E\n"})
        @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", i = {0}, l = {105, 111, 113}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ yja c;
            public final /* synthetic */ k02 d;
            public final /* synthetic */ x1g e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(yja yjaVar, k02 k02Var, x1g x1gVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = yjaVar;
                this.d = k02Var;
                this.e = x1gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:30:0x007c  */
            /* JADX WARN: Code duplicated, block: B:32:0x0088 A[RETURN] */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                ll0 ll0Var;
                x1g x1gVar;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        ll0Var = (ll0) this.b;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                ll0Var = (ll0) this.b;
                this.b = ll0Var;
                this.a = 1;
                obj = qde.awaitDown(ll0Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                akc akcVar = (akc) obj;
                if (qde.isPrecisePointer(akcVar) && fkc.m1833isPrimaryPressedaHzCxE(akcVar.m173getButtonsry648PA())) {
                    List<okc> changes = akcVar.getChanges();
                    int size = changes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            yja yjaVar = this.c;
                            k02 k02Var = this.d;
                            this.b = null;
                            this.a = 2;
                            if (qde.mouseSelection(ll0Var, yjaVar, k02Var, akcVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (changes.get(i2).isConsumed()) {
                                break;
                            }
                            i2++;
                        }
                    }
                    if (!qde.isPrecisePointer(akcVar)) {
                        x1gVar = this.e;
                        this.b = null;
                        this.a = 3;
                        if (qde.touchSelection(ll0Var, x1gVar, akcVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (!qde.isPrecisePointer(akcVar)) {
                    x1gVar = this.e;
                    this.b = null;
                    this.a = 3;
                    if (qde.touchSelection(ll0Var, x1gVar, akcVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(yja yjaVar, x1g x1gVar, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.c = yjaVar;
            this.d = x1gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            h hVar = new h(this.c, this.d, uy2Var);
            hVar.b = obj;
            return hVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                a aVar = new a(this.c, new k02(zkcVar.getViewConfiguration()), this.d, null);
                this.a = 1;
                if (wd6.awaitEachGesture(zkcVar, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @p9f({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGesturePointerInputBtf2$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n86#2,2:445\n33#2,6:447\n88#2:453\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGesturePointerInputBtf2$2\n*L\n215#1:445,2\n215#1:447,6\n215#1:453\n*E\n"})
    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2", f = "SelectionGestures.kt", i = {0}, l = {209, 217, 220, 221}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
    public static final class i extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ k02 c;
        public final /* synthetic */ yja d;
        public final /* synthetic */ x1g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k02 k02Var, yja yjaVar, x1g x1gVar, uy2<? super i> uy2Var) {
            super(2, uy2Var);
            this.c = k02Var;
            this.d = yjaVar;
            this.e = x1gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            i iVar = new i(this.c, this.d, this.e, uy2Var);
            iVar.b = obj;
            return iVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0081  */
        /* JADX WARN: Code duplicated, block: B:32:0x0089  */
        /* JADX WARN: Code duplicated, block: B:34:0x0095 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0096  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[RETURN] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ll0 ll0Var;
            x1g x1gVar;
            x1g x1gVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    ll0Var = (ll0) this.b;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2 && i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ll0Var = (ll0) this.b;
            this.b = ll0Var;
            this.a = 1;
            obj = qde.awaitDown(ll0Var, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            akc akcVar = (akc) obj;
            this.c.update(akcVar);
            boolean zIsPrecisePointer = qde.isPrecisePointer(akcVar);
            if (zIsPrecisePointer && fkc.m1833isPrimaryPressedaHzCxE(akcVar.m173getButtonsry648PA())) {
                List<okc> changes = akcVar.getChanges();
                int size = changes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        yja yjaVar = this.d;
                        k02 k02Var = this.c;
                        this.b = null;
                        this.a = 2;
                        if (qde.mouseSelectionBtf2(ll0Var, yjaVar, k02Var, akcVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (changes.get(i2).isConsumed()) {
                            break;
                        }
                        i2++;
                    }
                }
                if (!zIsPrecisePointer) {
                    if (this.c.getClicks() == 1) {
                        x1gVar2 = this.e;
                        this.b = null;
                        this.a = 3;
                        if (qde.touchSelectionFirstPress(ll0Var, x1gVar2, akcVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        x1gVar = this.e;
                        this.b = null;
                        this.a = 4;
                        if (qde.touchSelectionSubsequentPress(ll0Var, x1gVar, akcVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else if (!zIsPrecisePointer) {
                if (this.c.getClicks() == 1) {
                    x1gVar2 = this.e;
                    this.b = null;
                    this.a = 3;
                    if (qde.touchSelectionFirstPress(ll0Var, x1gVar2, akcVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    x1gVar = this.e;
                    this.b = null;
                    this.a = 4;
                    if (qde.touchSelectionSubsequentPress(ll0Var, x1gVar, akcVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {124, 128}, m = "touchSelection", n = {"$this$touchSelection", "observer", "firstDown", "$this$touchSelection", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class j extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public j(uy2<? super j> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return qde.touchSelection(null, null, null, this);
        }
    }

    public static final class k extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(x1g x1gVar) {
            super(1);
            this.a = x1gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            this.a.mo2555onDragk4lQ0M(bkc.positionChange(okcVar));
            okcVar.consume();
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {uq9.z1, uq9.t2}, m = "touchSelectionFirstPress", n = {"$this$touchSelectionFirstPress", "observer", "firstDown", "$this$touchSelectionFirstPress", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class l extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public l(uy2<? super l> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return qde.touchSelectionFirstPress(null, null, null, this);
        }
    }

    public static final class m extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(x1g x1gVar) {
            super(1);
            this.a = x1gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            this.a.mo2555onDragk4lQ0M(bkc.positionChange(okcVar));
            okcVar.consume();
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {MediaPlayer.Event.ESAdded, 315}, m = "touchSelectionSubsequentPress", n = {"$this$touchSelectionSubsequentPress", "observer", "firstDown", "overSlop", "pointerId", "$this$touchSelectionSubsequentPress", "observer"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1"})
    public static final class n extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public long e;
        public /* synthetic */ Object f;
        public int m;

        public n(uy2<? super n> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.m |= Integer.MIN_VALUE;
            return qde.touchSelectionSubsequentPress(null, null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", i = {0}, l = {MediaPlayer.Event.ESDeleted}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    public static final class o extends jpd implements wm6<ll0, uy2<? super ae4>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ long c;
        public final /* synthetic */ gdd.g d;

        public static final class a extends ah8 implements wm6<okc, kib, u1h> {
            public final /* synthetic */ gdd.g a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.g gVar) {
                super(2);
                this.a = gVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
                m3950invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final void m3950invokeUv8p0NA(@dza okc okcVar, long j) {
                okcVar.consume();
                this.a.a = j;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j, gdd.g gVar, uy2<? super o> uy2Var) {
            super(2, uy2Var);
            this.c = j;
            this.d = gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            o oVar = new o(this.c, this.d, uy2Var);
            oVar.b = obj;
            return oVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super ae4> uy2Var) {
            return ((o) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ll0 ll0Var;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ll0 ll0Var2 = (ll0) this.b;
                long j = this.c;
                a aVar = new a(this.d);
                this.b = ll0Var2;
                this.a = 1;
                Object objM4869awaitTouchSlopOrCancellationjO51t88 = vg4.m4869awaitTouchSlopOrCancellationjO51t88(ll0Var2, j, aVar, this);
                if (objM4869awaitTouchSlopOrCancellationjO51t88 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ll0Var = ll0Var2;
                obj = objM4869awaitTouchSlopOrCancellationjO51t88;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ll0Var = (ll0) this.b;
                opd.throwOnFailure(obj);
            }
            if (((okc) obj) != null && oib.m3586isSpecifiedk4lQ0M(this.d.a)) {
                return ae4.Drag;
            }
            okc okcVar = (okc) d92.first((List) ll0Var.getCurrentEvent().getChanges());
            if (!bkc.changedToUpIgnoreConsumed(okcVar)) {
                return ae4.Cancel;
            }
            okcVar.consume();
            return ae4.Up;
        }
    }

    public static final class p extends ah8 implements gm6<okc, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(x1g x1gVar) {
            super(1);
            this.a = x1gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar) {
            invoke2(okcVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza okc okcVar) {
            this.a.mo2555onDragk4lQ0M(bkc.positionChange(okcVar));
            okcVar.consume();
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1", f = "SelectionGestures.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<Boolean, u1h> c;

        @si3(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ gm6<Boolean, u1h> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(gm6<? super Boolean, u1h> gm6Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = gm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.b
                    ll0 r1 = (defpackage.ll0) r1
                    defpackage.opd.throwOnFailure(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1b:
                    defpackage.opd.throwOnFailure(r5)
                    java.lang.Object r5 = r4.b
                    ll0 r5 = (defpackage.ll0) r5
                    r1 = r5
                L23:
                    ckc r5 = defpackage.ckc.Initial
                    r4.b = r1
                    r4.a = r2
                    java.lang.Object r5 = r1.awaitPointerEvent(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    akc r5 = (defpackage.akc) r5
                    gm6<java.lang.Boolean, u1h> r3 = r4.c
                    boolean r5 = defpackage.qde.isPrecisePointer(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = defpackage.fb1.boxBoolean(r5)
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: qde.q.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(gm6<? super Boolean, u1h> gm6Var, uy2<? super q> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            q qVar = new q(this.c, uy2Var);
            qVar.b = obj;
            return qVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((q) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                a aVar = new a(this.c, null);
                this.a = 1;
                if (zkcVar.awaitPointerEventScope(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[LOOP:0: B:19:0x0050->B:23:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object awaitDown(defpackage.ll0 r7, defpackage.uy2<? super defpackage.akc> r8) {
        /*
            boolean r0 = r8 instanceof qde.a
            if (r0 == 0) goto L13
            r0 = r8
            qde$a r0 = (qde.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            qde$a r0 = new qde$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.b
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.a
            ll0 r7 = (defpackage.ll0) r7
            defpackage.opd.throwOnFailure(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            defpackage.opd.throwOnFailure(r8)
        L38:
            ckc r8 = defpackage.ckc.Main
            r0.a = r7
            r0.c = r3
            java.lang.Object r8 = r7.awaitPointerEvent(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            akc r8 = (defpackage.akc) r8
            java.util.List r2 = r8.getChanges()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            okc r6 = (defpackage.okc) r6
            boolean r6 = defpackage.bkc.changedToDownIgnoreConsumed(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qde.awaitDown(ll0, uy2):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean distanceIsTolerable(bgh bghVar, okc okcVar, okc okcVar2) {
        return kib.m2897getDistanceimpl(kib.m2903minusMKHz9U(okcVar.m3606getPositionF1C5BW0(), okcVar2.m3606getPositionF1C5BW0())) < vg4.m4878pointerSlopE8SPZFQ(bghVar, okcVar.m3609getTypeT8wyACA());
    }

    public static final boolean isPrecisePointer(@dza akc akcVar) {
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!glc.m1969equalsimpl0(changes.get(i2).m3609getTypeT8wyACA(), glc.b.m1974getMouseT8wyACA())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object mouseSelection(ll0 ll0Var, yja yjaVar, k02 k02Var, akc akcVar, uy2<? super u1h> uy2Var) {
        b bVar;
        lde none;
        List<okc> changes;
        int size;
        okc okcVar;
        List<okc> changes2;
        int size2;
        okc okcVar2;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object objM4875dragjO51t88 = bVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        int i4 = 0;
        if (i3 == 0) {
            opd.throwOnFailure(objM4875dragjO51t88);
            k02Var.update(akcVar);
            okc okcVar3 = akcVar.getChanges().get(0);
            if (!m3g.isShiftPressed(akcVar)) {
                int clicks = k02Var.getClicks();
                if (clicks != 1) {
                    none = clicks != 2 ? lde.a.getParagraph() : lde.a.getWord();
                } else {
                    none = lde.a.getNone();
                }
                if (yjaVar.mo2560onStart3MmeM6k(okcVar3.m3606getPositionF1C5BW0(), none)) {
                    long jM3604getIdJ3iCeTQ = okcVar3.m3604getIdJ3iCeTQ();
                    d dVar = new d(yjaVar, none);
                    bVar.a = ll0Var;
                    bVar.b = yjaVar;
                    bVar.d = 2;
                    objM4875dragjO51t88 = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ, dVar, bVar);
                    if (objM4875dragjO51t88 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                        changes2 = ll0Var.getCurrentEvent().getChanges();
                        size2 = changes2.size();
                        while (i4 < size2) {
                            okcVar2 = changes2.get(i4);
                            if (bkc.changedToUp(okcVar2)) {
                                okcVar2.consume();
                            }
                            i4++;
                        }
                    }
                    yjaVar.onDragDone();
                }
            } else if (yjaVar.mo2558onExtendk4lQ0M(okcVar3.m3606getPositionF1C5BW0())) {
                long jM3604getIdJ3iCeTQ2 = okcVar3.m3604getIdJ3iCeTQ();
                c cVar = new c(yjaVar);
                bVar.a = ll0Var;
                bVar.b = yjaVar;
                bVar.d = 1;
                objM4875dragjO51t88 = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ2, cVar, bVar);
                if (objM4875dragjO51t88 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    while (i4 < size) {
                        okcVar = changes.get(i4);
                        if (bkc.changedToUp(okcVar)) {
                            okcVar.consume();
                        }
                        i4++;
                    }
                }
                yjaVar.onDragDone();
            }
        } else if (i3 == 1) {
            yjaVar = (yja) bVar.b;
            ll0Var = (ll0) bVar.a;
            opd.throwOnFailure(objM4875dragjO51t88);
            if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                changes = ll0Var.getCurrentEvent().getChanges();
                size = changes.size();
                while (i4 < size) {
                    okcVar = changes.get(i4);
                    if (bkc.changedToUp(okcVar)) {
                        okcVar.consume();
                    }
                    i4++;
                }
            }
            yjaVar.onDragDone();
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yjaVar = (yja) bVar.b;
            ll0Var = (ll0) bVar.a;
            opd.throwOnFailure(objM4875dragjO51t88);
            if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                changes2 = ll0Var.getCurrentEvent().getChanges();
                size2 = changes2.size();
                while (i4 < size2) {
                    okcVar2 = changes2.get(i4);
                    if (bkc.changedToUp(okcVar2)) {
                        okcVar2.consume();
                    }
                    i4++;
                }
            }
            yjaVar.onDragDone();
        }
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009d A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010d A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object mouseSelectionBtf2(ll0 ll0Var, yja yjaVar, k02 k02Var, akc akcVar, uy2<? super u1h> uy2Var) {
        e eVar;
        lde none;
        List<okc> changes;
        int size;
        okc okcVar;
        List<okc> changes2;
        int size2;
        okc okcVar2;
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
        Object objM4875dragjO51t88 = eVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = eVar.d;
        int i4 = 0;
        try {
            try {
                if (i3 == 0) {
                    opd.throwOnFailure(objM4875dragjO51t88);
                    okc okcVar3 = akcVar.getChanges().get(0);
                    if (!m3g.isShiftPressed(akcVar)) {
                        int clicks = k02Var.getClicks();
                        if (clicks != 1) {
                            none = clicks != 2 ? lde.a.getParagraph() : lde.a.getWord();
                        } else {
                            none = lde.a.getNone();
                        }
                        if (yjaVar.mo2560onStart3MmeM6k(okcVar3.m3606getPositionF1C5BW0(), none)) {
                            okcVar3.consume();
                            long jM3604getIdJ3iCeTQ = okcVar3.m3604getIdJ3iCeTQ();
                            g gVar = new g(yjaVar, none);
                            eVar.a = ll0Var;
                            eVar.b = yjaVar;
                            eVar.d = 2;
                            objM4875dragjO51t88 = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ, gVar, eVar);
                            if (objM4875dragjO51t88 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                                changes2 = ll0Var.getCurrentEvent().getChanges();
                                size2 = changes2.size();
                                while (i4 < size2) {
                                    okcVar2 = changes2.get(i4);
                                    if (bkc.changedToUp(okcVar2)) {
                                        okcVar2.consume();
                                    }
                                    i4++;
                                }
                            }
                            yjaVar.onDragDone();
                        }
                    } else if (yjaVar.mo2558onExtendk4lQ0M(okcVar3.m3606getPositionF1C5BW0())) {
                        okcVar3.consume();
                        long jM3604getIdJ3iCeTQ2 = okcVar3.m3604getIdJ3iCeTQ();
                        f fVar = new f(yjaVar);
                        eVar.a = ll0Var;
                        eVar.b = yjaVar;
                        eVar.d = 1;
                        objM4875dragjO51t88 = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ2, fVar, eVar);
                        if (objM4875dragjO51t88 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                            changes = ll0Var.getCurrentEvent().getChanges();
                            size = changes.size();
                            while (i4 < size) {
                                okcVar = changes.get(i4);
                                if (bkc.changedToUp(okcVar)) {
                                    okcVar.consume();
                                }
                                i4++;
                            }
                        }
                        yjaVar.onDragDone();
                    }
                } else if (i3 == 1) {
                    yjaVar = (yja) eVar.b;
                    ll0Var = (ll0) eVar.a;
                    opd.throwOnFailure(objM4875dragjO51t88);
                    if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                        changes = ll0Var.getCurrentEvent().getChanges();
                        size = changes.size();
                        while (i4 < size) {
                            okcVar = changes.get(i4);
                            if (bkc.changedToUp(okcVar)) {
                                okcVar.consume();
                            }
                            i4++;
                        }
                    }
                    yjaVar.onDragDone();
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    yjaVar = (yja) eVar.b;
                    ll0Var = (ll0) eVar.a;
                    opd.throwOnFailure(objM4875dragjO51t88);
                    if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                        changes2 = ll0Var.getCurrentEvent().getChanges();
                        size2 = changes2.size();
                        while (i4 < size2) {
                            okcVar2 = changes2.get(i4);
                            if (bkc.changedToUp(okcVar2)) {
                                okcVar2.consume();
                            }
                            i4++;
                        }
                    }
                    yjaVar.onDragDone();
                }
                return u1h.a;
            } catch (Throwable th) {
                yjaVar.onDragDone();
                throw th;
            }
        } catch (Throwable th2) {
            yjaVar.onDragDone();
            throw th2;
        }
    }

    @dza
    public static final androidx.compose.ui.e selectionGestureInput(@dza androidx.compose.ui.e eVar, @dza yja yjaVar, @dza x1g x1gVar) {
        return zrf.pointerInput(eVar, yjaVar, x1gVar, new h(yjaVar, x1gVar, null));
    }

    @k1b
    public static final Object selectionGesturePointerInputBtf2(@dza zkc zkcVar, @dza yja yjaVar, @dza x1g x1gVar, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new i(new k02(zkcVar.getViewConfiguration()), yjaVar, x1gVar, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: CancellationException -> 0x0035, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object touchSelection(ll0 ll0Var, x1g x1gVar, akc akcVar, uy2<? super u1h> uy2Var) {
        j jVar;
        okc okcVar;
        List<okc> changes;
        int size;
        int i2;
        okc okcVar2;
        if (uy2Var instanceof j) {
            jVar = (j) uy2Var;
            int i3 = jVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jVar.e = i3 - Integer.MIN_VALUE;
            } else {
                jVar = new j(uy2Var);
            }
        } else {
            jVar = new j(uy2Var);
        }
        Object objM4867awaitLongPressOrCancellationrnUCldI = jVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = jVar.e;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    okc okcVar3 = (okc) jVar.c;
                    x1gVar = (x1g) jVar.b;
                    ll0 ll0Var2 = (ll0) jVar.a;
                    opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
                    okcVar = okcVar3;
                    ll0Var = ll0Var2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    x1gVar = (x1g) jVar.b;
                    ll0Var = (ll0) jVar.a;
                    opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
                }
                if (((Boolean) objM4867awaitLongPressOrCancellationrnUCldI).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    for (i2 = 0; i2 < size; i2++) {
                        okcVar2 = changes.get(i2);
                        if (bkc.changedToUp(okcVar2)) {
                            okcVar2.consume();
                        }
                    }
                    x1gVar.onStop();
                } else {
                    x1gVar.onCancel();
                }
                return u1h.a;
            }
            opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
            okcVar = (okc) d92.first((List) akcVar.getChanges());
            long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
            jVar.a = ll0Var;
            jVar.b = x1gVar;
            jVar.c = okcVar;
            jVar.e = 1;
            objM4867awaitLongPressOrCancellationrnUCldI = vg4.m4867awaitLongPressOrCancellationrnUCldI(ll0Var, jM3604getIdJ3iCeTQ, jVar);
            if (objM4867awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                return coroutine_suspended;
            }
            okc okcVar4 = (okc) objM4867awaitLongPressOrCancellationrnUCldI;
            if (okcVar4 != null && distanceIsTolerable(ll0Var.getViewConfiguration(), okcVar, okcVar4)) {
                x1gVar.mo2556onStartk4lQ0M(okcVar4.m3606getPositionF1C5BW0());
                long jM3604getIdJ3iCeTQ2 = okcVar4.m3604getIdJ3iCeTQ();
                k kVar = new k(x1gVar);
                jVar.a = ll0Var;
                jVar.b = x1gVar;
                jVar.c = null;
                jVar.e = 2;
                objM4867awaitLongPressOrCancellationrnUCldI = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ2, kVar, jVar);
                if (objM4867awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objM4867awaitLongPressOrCancellationrnUCldI).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    while (i2 < size) {
                        okcVar2 = changes.get(i2);
                        if (bkc.changedToUp(okcVar2)) {
                            okcVar2.consume();
                        }
                    }
                    x1gVar.onStop();
                } else {
                    x1gVar.onCancel();
                }
            }
            return u1h.a;
        } catch (CancellationException e2) {
            x1gVar.onCancel();
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: CancellationException -> 0x0035, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object touchSelectionFirstPress(ll0 ll0Var, x1g x1gVar, akc akcVar, uy2<? super u1h> uy2Var) {
        l lVar;
        okc okcVar;
        List<okc> changes;
        int size;
        int i2;
        okc okcVar2;
        if (uy2Var instanceof l) {
            lVar = (l) uy2Var;
            int i3 = lVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lVar.e = i3 - Integer.MIN_VALUE;
            } else {
                lVar = new l(uy2Var);
            }
        } else {
            lVar = new l(uy2Var);
        }
        Object objM4867awaitLongPressOrCancellationrnUCldI = lVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = lVar.e;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    okc okcVar3 = (okc) lVar.c;
                    x1gVar = (x1g) lVar.b;
                    ll0 ll0Var2 = (ll0) lVar.a;
                    opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
                    okcVar = okcVar3;
                    ll0Var = ll0Var2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    x1gVar = (x1g) lVar.b;
                    ll0Var = (ll0) lVar.a;
                    opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
                }
                if (((Boolean) objM4867awaitLongPressOrCancellationrnUCldI).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    for (i2 = 0; i2 < size; i2++) {
                        okcVar2 = changes.get(i2);
                        if (bkc.changedToUp(okcVar2)) {
                            okcVar2.consume();
                        }
                    }
                    x1gVar.onStop();
                } else {
                    x1gVar.onCancel();
                }
                return u1h.a;
            }
            opd.throwOnFailure(objM4867awaitLongPressOrCancellationrnUCldI);
            okcVar = (okc) d92.first((List) akcVar.getChanges());
            long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
            lVar.a = ll0Var;
            lVar.b = x1gVar;
            lVar.c = okcVar;
            lVar.e = 1;
            objM4867awaitLongPressOrCancellationrnUCldI = vg4.m4867awaitLongPressOrCancellationrnUCldI(ll0Var, jM3604getIdJ3iCeTQ, lVar);
            if (objM4867awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                return coroutine_suspended;
            }
            okc okcVar4 = (okc) objM4867awaitLongPressOrCancellationrnUCldI;
            if (okcVar4 != null && distanceIsTolerable(ll0Var.getViewConfiguration(), okcVar, okcVar4)) {
                x1gVar.mo2556onStartk4lQ0M(okcVar4.m3606getPositionF1C5BW0());
                long jM3604getIdJ3iCeTQ2 = okcVar4.m3604getIdJ3iCeTQ();
                m mVar = new m(x1gVar);
                lVar.a = ll0Var;
                lVar.b = x1gVar;
                lVar.c = null;
                lVar.e = 2;
                objM4867awaitLongPressOrCancellationrnUCldI = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ2, mVar, lVar);
                if (objM4867awaitLongPressOrCancellationrnUCldI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objM4867awaitLongPressOrCancellationrnUCldI).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    while (i2 < size) {
                        okcVar2 = changes.get(i2);
                        if (bkc.changedToUp(okcVar2)) {
                            okcVar2.consume();
                        }
                    }
                    x1gVar.onStop();
                } else {
                    x1gVar.onCancel();
                }
            }
            return u1h.a;
        } catch (CancellationException e2) {
            x1gVar.onCancel();
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0102 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010c A[Catch: CancellationException -> 0x0037, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object touchSelectionSubsequentPress(ll0 ll0Var, x1g x1gVar, akc akcVar, uy2<? super u1h> uy2Var) {
        n nVar;
        okc okcVar;
        long jM3604getIdJ3iCeTQ;
        gdd.g gVar;
        Object objWithTimeoutOrNull;
        List<okc> changes;
        int size;
        int i2;
        okc okcVar2;
        if (uy2Var instanceof n) {
            nVar = (n) uy2Var;
            int i3 = nVar.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nVar.m = i3 - Integer.MIN_VALUE;
            } else {
                nVar = new n(uy2Var);
            }
        } else {
            nVar = new n(uy2Var);
        }
        Object objM4875dragjO51t88 = nVar.f;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = nVar.m;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    long j2 = nVar.e;
                    gdd.g gVar2 = (gdd.g) nVar.d;
                    okcVar = (okc) nVar.c;
                    x1g x1gVar2 = (x1g) nVar.b;
                    ll0 ll0Var2 = (ll0) nVar.a;
                    try {
                        opd.throwOnFailure(objM4875dragjO51t88);
                        gVar = gVar2;
                        objWithTimeoutOrNull = objM4875dragjO51t88;
                        jM3604getIdJ3iCeTQ = j2;
                        x1gVar = x1gVar2;
                        ll0Var = ll0Var2;
                    } catch (CancellationException e2) {
                        e = e2;
                        x1gVar = x1gVar2;
                        x1gVar.onCancel();
                        throw e;
                    }
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    x1gVar = (x1g) nVar.b;
                    ll0Var = (ll0) nVar.a;
                    opd.throwOnFailure(objM4875dragjO51t88);
                }
                if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                    changes = ll0Var.getCurrentEvent().getChanges();
                    size = changes.size();
                    for (i2 = 0; i2 < size; i2++) {
                        okcVar2 = changes.get(i2);
                        if (bkc.changedToUp(okcVar2)) {
                            okcVar2.consume();
                        }
                    }
                    x1gVar.onStop();
                } else {
                    x1gVar.onCancel();
                }
                return u1h.a;
            }
            opd.throwOnFailure(objM4875dragjO51t88);
            okcVar = (okc) d92.first((List) akcVar.getChanges());
            jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
            gVar = new gdd.g();
            gVar.a = kib.b.m2914getUnspecifiedF1C5BW0();
            long longPressTimeoutMillis = ll0Var.getViewConfiguration().getLongPressTimeoutMillis();
            o oVar = new o(jM3604getIdJ3iCeTQ, gVar, null);
            nVar.a = ll0Var;
            nVar.b = x1gVar;
            nVar.c = okcVar;
            nVar.d = gVar;
            nVar.e = jM3604getIdJ3iCeTQ;
            nVar.m = 1;
            objWithTimeoutOrNull = ll0Var.withTimeoutOrNull(longPressTimeoutMillis, oVar, nVar);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            ae4 ae4Var = (ae4) objWithTimeoutOrNull;
            if (ae4Var == null) {
                ae4Var = ae4.Timeout;
            }
            if (ae4Var == ae4.Cancel) {
                return u1h.a;
            }
            x1gVar.mo2556onStartk4lQ0M(okcVar.m3606getPositionF1C5BW0());
            if (ae4Var == ae4.Up) {
                x1gVar.onStop();
                return u1h.a;
            }
            if (ae4Var == ae4.Drag) {
                x1gVar.mo2555onDragk4lQ0M(gVar.a);
            }
            p pVar = new p(x1gVar);
            nVar.a = ll0Var;
            nVar.b = x1gVar;
            nVar.c = null;
            nVar.d = null;
            nVar.m = 2;
            objM4875dragjO51t88 = vg4.m4875dragjO51t88(ll0Var, jM3604getIdJ3iCeTQ, pVar, nVar);
            if (objM4875dragjO51t88 == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objM4875dragjO51t88).booleanValue()) {
                changes = ll0Var.getCurrentEvent().getChanges();
                size = changes.size();
                while (i2 < size) {
                    okcVar2 = changes.get(i2);
                    if (bkc.changedToUp(okcVar2)) {
                        okcVar2.consume();
                    }
                }
                x1gVar.onStop();
            } else {
                x1gVar.onCancel();
            }
            return u1h.a;
        } catch (CancellationException e3) {
            e = e3;
        }
    }

    @dza
    public static final androidx.compose.ui.e updateSelectionTouchMode(@dza androidx.compose.ui.e eVar, @dza gm6<? super Boolean, u1h> gm6Var) {
        return zrf.pointerInput(eVar, Integer.valueOf(a), new q(gm6Var, null));
    }
}
