package defpackage;

import com.haibin.calendarview.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n*L\n1#1,1542:1\n1409#1,6:1597\n1409#1,6:1603\n1409#1,6:1609\n1409#1,6:1615\n81#2:1543\n107#2,2:1544\n81#2:1546\n107#2,2:1547\n81#2:1549\n107#2,2:1550\n81#2:1552\n107#2,2:1553\n81#2:1555\n107#2,2:1556\n81#2:1558\n107#2,2:1559\n81#2:1561\n107#2,2:1562\n1#3:1564\n602#4,8:1565\n653#5,24:1573\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1396#1:1597,6\n1397#1:1603,6\n1398#1:1609,6\n1399#1:1615,6\n130#1:1543\n130#1:1544,2\n146#1:1546\n146#1:1547,2\n166#1:1549\n166#1:1550,2\n199#1:1552\n199#1:1553,2\n208#1:1555\n208#1:1556,2\n213#1:1558\n213#1:1559,2\n219#1:1561\n219#1:1562,2\n299#1:1565,8\n545#1:1573,24\n*E\n"})
public final class n3g {
    public static final int v = 8;

    @dza
    public final sng a;

    @dza
    public final h5g b;

    @dza
    public cz3 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    @k1b
    public d47 h;

    @k1b
    public u6g i;

    @k1b
    public p22 j;

    @dza
    public final jqa k = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    @k1b
    public dm6<? extends cad> l;

    @dza
    public final jqa m;

    @dza
    public final jqa n;

    @dza
    public final jqa o;

    @dza
    public final jqa p;

    @dza
    public final jqa q;

    @dza
    public final jqa r;

    @k1b
    public ude s;
    public int t;

    @k1b
    public xsc.b u;

    public enum a {
        None,
        Touch,
        Mouse
    }

    public static final class a0<T> implements dv5 {
        public a0() {
        }

        @Override // defpackage.dv5
        public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
            return emit((ocd) obj, (uy2<? super u1h>) uy2Var);
        }

        @k1b
        public final Object emit(@dza ocd ocdVar, @dza uy2<? super u1h> uy2Var) {
            if (t08.areEqual(ocdVar, ocd.e.getZero())) {
                n3g.this.hideTextToolbar();
            } else {
                n3g.this.showTextToolbar(ocdVar);
            }
            return u1h.a;
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldMouseSelectionObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1542:1\n1#2:1543\n*E\n"})
    public final class b implements yja {

        @dza
        public final dm6<u1h> a;
        public int b = -1;
        public long c = kib.b.m2914getUnspecifiedF1C5BW0();

        public static final class a extends ah8 implements dm6<String> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.a = j;
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Mouse.onDrag " + ((Object) kib.m2907toStringimpl(this.a));
            }
        }

        /* JADX INFO: renamed from: n3g$b$b, reason: collision with other inner class name */
        public static final class C0550b extends ah8 implements dm6<String> {
            public static final C0550b a = new C0550b();

            public C0550b() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Mouse.onDragDone";
            }
        }

        public static final class c extends ah8 implements dm6<String> {
            public static final c a = new c();

            public c() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Mouse.onExtend";
            }
        }

        public static final class d extends ah8 implements dm6<String> {
            public static final d a = new d();

            public d() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Mouse.onExtendDrag";
            }
        }

        public static final class e extends ah8 implements dm6<String> {
            public static final e a = new e();

            public e() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Mouse.onStart";
            }
        }

        public b(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        /* JADX INFO: renamed from: updateSelection-r1Wruf4, reason: not valid java name */
        private final long m3348updateSelectionr1Wruf4(long j, lde ldeVar, boolean z) {
            Integer numValueOf = Integer.valueOf(this.b);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : n3g.this.b.m2134getOffsetForPosition3MmeM6k(this.c, false);
            int iM2134getOffsetForPosition3MmeM6k = n3g.this.b.m2134getOffsetForPosition3MmeM6k(j, false);
            n3g n3gVar = n3g.this;
            long jM3345updateSelectionSsLRf8 = n3gVar.m3345updateSelectionSsLRf8(n3gVar.a.getVisualText(), iIntValue, iM2134getOffsetForPosition3MmeM6k, false, ldeVar, false, z);
            if (this.b == -1 && !e6g.m1547getCollapsedimpl(jM3345updateSelectionSsLRf8)) {
                this.b = e6g.m1553getStartimpl(jM3345updateSelectionSsLRf8);
            }
            if (e6g.m1552getReversedimpl(jM3345updateSelectionSsLRf8)) {
                jM3345updateSelectionSsLRf8 = o3g.m3548reverse5zctL8(jM3345updateSelectionSsLRf8);
            }
            n3g.this.a.m4417selectCharsIn5zctL8(jM3345updateSelectionSsLRf8);
            n3g.this.updateTextToolbarState(w6g.Selection);
            return jM3345updateSelectionSsLRf8;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onDrag-3MmeM6k */
        public boolean mo2557onDrag3MmeM6k(long j, @dza lde ldeVar) {
            if (!n3g.this.d || n3g.this.a.getVisualText().length() == 0) {
                return false;
            }
            o3g.logDebug(new a(j));
            m3348updateSelectionr1Wruf4(j, ldeVar, false);
            return true;
        }

        @Override // defpackage.yja
        public void onDragDone() {
            o3g.logDebug(C0550b.a);
            n3g.this.setDirectDragGestureInitiator(a.None);
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtend-k-4lQ0M */
        public boolean mo2558onExtendk4lQ0M(long j) {
            o3g.logDebug(c.a);
            return true;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
        public boolean mo2559onExtendDragk4lQ0M(long j) {
            o3g.logDebug(d.a);
            return true;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onStart-3MmeM6k */
        public boolean mo2560onStart3MmeM6k(long j, @dza lde ldeVar) {
            if (!n3g.this.d || n3g.this.a.getVisualText().length() == 0) {
                return false;
            }
            o3g.logDebug(e.a);
            n3g.this.setDirectDragGestureInitiator(a.Mouse);
            this.a.invoke();
            n3g.this.t = -1;
            this.b = -1;
            this.c = j;
            this.b = e6g.m1553getStartimpl(m3348updateSelectionr1Wruf4(j, ldeVar, true));
            return true;
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b0 extends yrf implements wm6<r13, uy2<? super s68>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zkc d;
        public final /* synthetic */ boolean e;

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;
            public final /* synthetic */ zkc c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(n3g n3gVar, zkc zkcVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
                this.c = zkcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    zkc zkcVar = this.c;
                    this.a = 1;
                    if (n3gVar.detectTouchMode(zkcVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ zkc b;
            public final /* synthetic */ n3g c;
            public final /* synthetic */ boolean d;

            public static final class a implements fxf {
                public final /* synthetic */ n3g a;
                public final /* synthetic */ boolean b;

                public a(n3g n3gVar, boolean z) {
                    this.a = n3gVar;
                    this.b = z;
                }

                @Override // defpackage.fxf
                /* JADX INFO: renamed from: onEvent-k-4lQ0M */
                public final void mo1910onEventk4lQ0M(long j) {
                    this.a.markStartContentVisibleOffset();
                    n3g n3gVar = this.a;
                    boolean z = this.b;
                    n3gVar.m3347updateHandleDraggingUv8p0NA(z ? s17.SelectionStart : s17.SelectionEnd, tde.m4489getAdjustedCoordinatesk4lQ0M(n3gVar.m3338getHandlePositiontuRUvjQ(z)));
                }
            }

            /* JADX INFO: renamed from: n3g$b0$b$b, reason: collision with other inner class name */
            public static final class C0551b extends ah8 implements dm6<u1h> {
                public final /* synthetic */ n3g a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0551b(n3g n3gVar) {
                    super(0);
                    this.a = n3gVar;
                }

                @Override // defpackage.dm6
                public /* bridge */ /* synthetic */ u1h invoke() {
                    invoke2();
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.a.clearHandleDragging();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(zkc zkcVar, n3g n3gVar, boolean z, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = zkcVar;
                this.c = n3gVar;
                this.d = z;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    zkc zkcVar = this.b;
                    a aVar = new a(this.c, this.d);
                    C0551b c0551b = new C0551b(this.c);
                    this.a = 1;
                    if (usc.detectPressDownGesture(zkcVar, aVar, c0551b, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {412}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;
            public final /* synthetic */ zkc c;
            public final /* synthetic */ boolean d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(n3g n3gVar, zkc zkcVar, boolean z, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
                this.c = zkcVar;
                this.d = z;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new c(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    zkc zkcVar = this.c;
                    boolean z = this.d;
                    this.a = 1;
                    if (n3gVar.detectSelectionHandleDragGestures(zkcVar, z, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(zkc zkcVar, boolean z, uy2<? super b0> uy2Var) {
            super(2, uy2Var);
            this.d = zkcVar;
            this.e = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b0 b0Var = n3g.this.new b0(this.d, this.e, uy2Var);
            b0Var.b = obj;
            return b0Var;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super s68> uy2Var) {
            return ((b0) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            v13 v13Var = v13.UNDISPATCHED;
            of1.launch$default(r13Var, null, v13Var, new a(n3g.this, this.d, null), 1, null);
            of1.launch$default(r13Var, null, v13Var, new b(this.d, n3g.this, this.e, null), 1, null);
            return of1.launch$default(r13Var, null, v13Var, new c(n3g.this, this.d, this.e, null), 1, null);
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldTextDragObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1542:1\n1#2:1543\n*E\n"})
    public final class c implements x1g {

        @dza
        public final dm6<u1h> a;
        public int b = -1;
        public long c;
        public long d;

        @dza
        public s17 e;

        public static final class a extends ah8 implements dm6<String> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.a = j;
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Touch.onDrag at " + ((Object) kib.m2907toStringimpl(this.a));
            }
        }

        public static final class b extends ah8 implements dm6<String> {
            public static final b a = new b();

            public b() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Touch.onDragStop";
            }
        }

        /* JADX INFO: renamed from: n3g$c$c, reason: collision with other inner class name */
        public static final class C0552c extends ah8 implements dm6<String> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0552c(long j) {
                super(0);
                this.a = j;
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "Touch.onDragStart after longPress at " + ((Object) kib.m2907toStringimpl(this.a));
            }
        }

        public c(dm6<u1h> dm6Var) {
            this.a = dm6Var;
            kib.a aVar = kib.b;
            this.c = aVar.m2914getUnspecifiedF1C5BW0();
            this.d = aVar.m2915getZeroF1C5BW0();
            this.e = s17.SelectionEnd;
        }

        private final void onDragStop() {
            if (oib.m3586isSpecifiedk4lQ0M(this.c)) {
                o3g.logDebug(b.a);
                n3g.this.clearHandleDragging();
                this.b = -1;
                kib.a aVar = kib.b;
                this.c = aVar.m2914getUnspecifiedF1C5BW0();
                this.d = aVar.m2915getZeroF1C5BW0();
                n3g.this.t = -1;
                n3g.this.setDirectDragGestureInitiator(a.None);
                this.a.invoke();
            }
        }

        @Override // defpackage.x1g
        public void onCancel() {
            onDragStop();
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo2554onDownk4lQ0M(long j) {
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo2555onDragk4lQ0M(long j) {
            int iIntValue;
            int iM2134getOffsetForPosition3MmeM6k;
            lde word;
            s17 s17Var;
            if (!n3g.this.d || n3g.this.a.getVisualText().length() == 0) {
                return;
            }
            long jM2904plusMKHz9U = kib.m2904plusMKHz9U(this.d, j);
            this.d = jM2904plusMKHz9U;
            long jM2904plusMKHz9U2 = kib.m2904plusMKHz9U(this.c, jM2904plusMKHz9U);
            o3g.logDebug(new a(jM2904plusMKHz9U2));
            if (this.b >= 0 || n3g.this.b.m2135isPositionOnTextk4lQ0M(jM2904plusMKHz9U2)) {
                Integer numValueOf = Integer.valueOf(this.b);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : n3g.this.b.m2134getOffsetForPosition3MmeM6k(this.c, false);
                iM2134getOffsetForPosition3MmeM6k = n3g.this.b.m2134getOffsetForPosition3MmeM6k(jM2904plusMKHz9U2, false);
                if (this.b < 0 && iIntValue == iM2134getOffsetForPosition3MmeM6k) {
                    return;
                }
                word = lde.a.getWord();
                n3g.this.updateTextToolbarState(w6g.Selection);
            } else {
                iIntValue = h5g.m2131getOffsetForPosition3MmeM6k$default(n3g.this.b, this.c, false, 2, null);
                iM2134getOffsetForPosition3MmeM6k = h5g.m2131getOffsetForPosition3MmeM6k$default(n3g.this.b, jM2904plusMKHz9U2, false, 2, null);
                word = iIntValue == iM2134getOffsetForPosition3MmeM6k ? lde.a.getNone() : lde.a.getWord();
            }
            int i = iIntValue;
            int i2 = iM2134getOffsetForPosition3MmeM6k;
            lde ldeVar = word;
            long jM1756getSelectiond9O1mEE = n3g.this.a.getVisualText().m1756getSelectiond9O1mEE();
            n3g n3gVar = n3g.this;
            long jA = n3g.a(n3gVar, n3gVar.a.getVisualText(), i, i2, false, ldeVar, false, false, 64, null);
            if (this.b == -1 && !e6g.m1547getCollapsedimpl(jA)) {
                this.b = e6g.m1553getStartimpl(jA);
            }
            if (e6g.m1552getReversedimpl(jA)) {
                jA = o3g.m3548reverse5zctL8(jA);
            }
            if (!e6g.m1546equalsimpl0(jA, jM1756getSelectiond9O1mEE)) {
                if (e6g.m1553getStartimpl(jA) == e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) || e6g.m1548getEndimpl(jA) != e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE)) {
                    s17Var = ((e6g.m1553getStartimpl(jA) != e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) || e6g.m1548getEndimpl(jA) == e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE)) && ((float) (e6g.m1553getStartimpl(jA) + e6g.m1548getEndimpl(jA))) / 2.0f <= ((float) (e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) + e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE))) / 2.0f) ? s17.SelectionStart : s17.SelectionEnd;
                } else {
                    s17Var = s17.SelectionStart;
                }
                this.e = s17Var;
            }
            if (e6g.m1547getCollapsedimpl(jM1756getSelectiond9O1mEE) || !e6g.m1547getCollapsedimpl(jA)) {
                n3g.this.a.m4417selectCharsIn5zctL8(jA);
            }
            n3g.this.m3347updateHandleDraggingUv8p0NA(this.e, jM2904plusMKHz9U2);
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo2556onStartk4lQ0M(long j) {
            if (n3g.this.d) {
                o3g.logDebug(new C0552c(j));
                n3g.this.m3347updateHandleDraggingUv8p0NA(this.e, j);
                n3g.this.setShowCursorHandle(false);
                n3g.this.setDirectDragGestureInitiator(a.Touch);
                this.c = j;
                this.d = kib.b.m2915getZeroF1C5BW0();
                n3g.this.t = -1;
                if (n3g.this.b.m2135isPositionOnTextk4lQ0M(j)) {
                    if (n3g.this.a.getVisualText().length() == 0) {
                        return;
                    }
                    int iM2131getOffsetForPosition3MmeM6k$default = h5g.m2131getOffsetForPosition3MmeM6k$default(n3g.this.b, j, false, 2, null);
                    long jA = n3g.a(n3g.this, new f2g(n3g.this.a.getVisualText(), e6g.b.m1558getZerod9O1mEE(), null, null, 12, null), iM2131getOffsetForPosition3MmeM6k$default, iM2131getOffsetForPosition3MmeM6k$default, false, lde.a.getWord(), false, false, 96, null);
                    n3g.this.a.m4417selectCharsIn5zctL8(jA);
                    n3g.this.updateTextToolbarState(w6g.Selection);
                    this.b = e6g.m1553getStartimpl(jA);
                    return;
                }
                int iM2131getOffsetForPosition3MmeM6k$default2 = h5g.m2131getOffsetForPosition3MmeM6k$default(n3g.this.b, j, false, 2, null);
                d47 d47Var = n3g.this.h;
                if (d47Var != null) {
                    d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
                }
                n3g.this.a.placeCursorBeforeCharAt(iM2131getOffsetForPosition3MmeM6k$default2);
                n3g.this.setShowCursorHandle(true);
                n3g.this.updateTextToolbarState(w6g.Cursor);
            }
        }

        @Override // defpackage.x1g
        public void onStop() {
            onDragStop();
        }

        @Override // defpackage.x1g
        public void onUp() {
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1#1,1542:1\n1396#2:1543\n*E\n"})
    public static final class c0 extends ah8 implements dm6<u1h> {
        public final /* synthetic */ w6g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(w6g w6gVar, n3g n3gVar) {
            super(0);
            this.b = w6gVar;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            n3g.copy$default(this.c, false, 1, null);
            n3g.this.updateTextToolbarState(this.b);
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[xn7.values().length];
            try {
                iArr[xn7.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xn7.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xn7.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xn7.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1#1,1542:1\n1397#2:1543\n*E\n"})
    public static final class d0 extends ah8 implements dm6<u1h> {
        public final /* synthetic */ w6g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(w6g w6gVar, n3g n3gVar) {
            super(0);
            this.b = w6gVar;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.paste();
            n3g.this.updateTextToolbarState(this.b);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super s68>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zkc d;

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;
            public final /* synthetic */ zkc c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(n3g n3gVar, zkc zkcVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
                this.c = zkcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    zkc zkcVar = this.c;
                    this.a = 1;
                    if (n3gVar.detectTouchMode(zkcVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;
            public final /* synthetic */ zkc c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(n3g n3gVar, zkc zkcVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
                this.c = zkcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    zkc zkcVar = this.c;
                    this.a = 1;
                    if (n3gVar.detectCursorHandleDragGestures(zkcVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ zkc b;
            public final /* synthetic */ n3g c;

            public static final class a extends ah8 implements gm6<kib, u1h> {
                public final /* synthetic */ n3g a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(n3g n3gVar) {
                    super(1);
                    this.a = n3gVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
                    m3349invokek4lQ0M(kibVar.m2909unboximpl());
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m3349invokek4lQ0M(long j) {
                    n3g n3gVar = this.a;
                    w6g textToolbarState = n3gVar.getTextToolbarState();
                    w6g w6gVar = w6g.Cursor;
                    if (textToolbarState == w6gVar) {
                        w6gVar = w6g.None;
                    }
                    n3gVar.setTextToolbarState(w6gVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(zkc zkcVar, n3g n3gVar, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.b = zkcVar;
                this.c = n3gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new c(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    zkc zkcVar = this.b;
                    a aVar = new a(this.c);
                    this.a = 1;
                    if (exf.detectTapGestures$default(zkcVar, null, null, null, aVar, this, 7, null) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(zkc zkcVar, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.d = zkcVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            e eVar = n3g.this.new e(this.d, uy2Var);
            eVar.b = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super s68> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            v13 v13Var = v13.UNDISPATCHED;
            of1.launch$default(r13Var, null, v13Var, new a(n3g.this, this.d, null), 1, null);
            of1.launch$default(r13Var, null, v13Var, new b(n3g.this, this.d, null), 1, null);
            return of1.launch$default(r13Var, null, v13Var, new c(this.d, n3g.this, null), 1, null);
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1#1,1542:1\n1398#2:1543\n*E\n"})
    public static final class e0 extends ah8 implements dm6<u1h> {
        public final /* synthetic */ w6g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(w6g w6gVar, n3g n3gVar) {
            super(0);
            this.b = w6gVar;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.cut();
            n3g.this.updateTextToolbarState(this.b);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0}, l = {614}, m = "detectCursorHandleDragGestures", n = {"this", "cursorDragStart", "cursorDragDelta"}, s = {"L$0", "L$1", "L$2"})
    public static final class f extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public f(uy2<? super f> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return n3g.this.detectCursorHandleDragGestures(null, this);
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1#1,1542:1\n1400#2,2:1543\n*E\n"})
    public static final class f0 extends ah8 implements dm6<u1h> {
        public final /* synthetic */ w6g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(w6g w6gVar, n3g n3gVar) {
            super(0);
            this.b = w6gVar;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.selectAll();
            n3g.this.updateTextToolbarState(this.b);
        }
    }

    public static final class g extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ gdd.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(gdd.g gVar, n3g n3gVar, gdd.g gVar2) {
            super(1);
            this.a = gVar;
            this.b = n3gVar;
            this.c = gVar2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3350invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3350invokek4lQ0M(long j) {
            this.a.a = tde.m4489getAdjustedCoordinatesk4lQ0M(this.b.getCursorRect().m3554getBottomCenterF1C5BW0());
            this.c.a = kib.b.m2915getZeroF1C5BW0();
            this.b.setInTouchMode(true);
            this.b.markStartContentVisibleOffset();
            this.b.m3347updateHandleDraggingUv8p0NA(s17.Cursor, this.a.a);
        }
    }

    public static final class h extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ gdd.g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(gdd.g gVar, gdd.g gVar2, n3g n3gVar) {
            super(0);
            this.a = gVar;
            this.b = gVar2;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            n3g.detectCursorHandleDragGestures$onDragStop(this.a, this.b, this.c);
        }
    }

    public static final class i extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ gdd.g b;
        public final /* synthetic */ n3g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(gdd.g gVar, gdd.g gVar2, n3g n3gVar) {
            super(0);
            this.a = gVar;
            this.b = gVar2;
            this.c = n3gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            n3g.detectCursorHandleDragGestures$onDragStop(this.a, this.b, this.c);
        }
    }

    public static final class j extends ah8 implements wm6<okc, kib, u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ gdd.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(gdd.g gVar, n3g n3gVar, gdd.g gVar2) {
            super(2);
            this.a = gVar;
            this.b = n3gVar;
            this.c = gVar2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
            m3351invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m3351invokeUv8p0NA(@dza okc okcVar, long j) {
            gdd.g gVar = this.a;
            gVar.a = kib.m2904plusMKHz9U(gVar.a, j);
            this.b.m3347updateHandleDraggingUv8p0NA(s17.Cursor, kib.m2904plusMKHz9U(this.c.a, this.a.a));
            n3g n3gVar = this.b;
            if (n3gVar.m3342placeCursorAtNearestOffsetk4lQ0M(n3gVar.m3346getHandleDragPositionF1C5BW0())) {
                okcVar.consume();
                d47 d47Var = this.b.h;
                if (d47Var != null) {
                    d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
                }
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0, 0}, l = {980}, m = "detectSelectionHandleDragGestures", n = {"this", "dragBeginPosition", "dragTotalDistance", "handle"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class k extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int m;

        public k(uy2<? super k> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return n3g.this.detectSelectionHandleDragGestures(null, false, this);
        }
    }

    public static final class l extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ s17 d;
        public final /* synthetic */ gdd.g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(gdd.g gVar, n3g n3gVar, boolean z, s17 s17Var, gdd.g gVar2) {
            super(1);
            this.a = gVar;
            this.b = n3gVar;
            this.c = z;
            this.d = s17Var;
            this.e = gVar2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3352invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3352invokek4lQ0M(long j) {
            this.a.a = tde.m4489getAdjustedCoordinatesk4lQ0M(this.b.m3338getHandlePositiontuRUvjQ(this.c));
            this.b.m3347updateHandleDraggingUv8p0NA(this.d, this.a.a);
            this.e.a = kib.b.m2915getZeroF1C5BW0();
            this.b.t = -1;
        }
    }

    public static final class m extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ gdd.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(gdd.g gVar, n3g n3gVar, gdd.g gVar2) {
            super(0);
            this.a = gVar;
            this.b = n3gVar;
            this.c = gVar2;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            n3g.detectSelectionHandleDragGestures$onDragStop$5(this.a, this.b, this.c);
        }
    }

    public static final class n extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ gdd.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(gdd.g gVar, n3g n3gVar, gdd.g gVar2) {
            super(0);
            this.a = gVar;
            this.b = n3gVar;
            this.c = gVar2;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            n3g.detectSelectionHandleDragGestures$onDragStop$5(this.a, this.b, this.c);
        }
    }

    public static final class o extends ah8 implements wm6<okc, kib, u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ s17 c;
        public final /* synthetic */ gdd.g d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(gdd.g gVar, n3g n3gVar, s17 s17Var, gdd.g gVar2, boolean z) {
            super(2);
            this.a = gVar;
            this.b = n3gVar;
            this.c = s17Var;
            this.d = gVar2;
            this.e = z;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
            m3353invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m3353invokeUv8p0NA(@dza okc okcVar, long j) {
            gdd.g gVar = this.a;
            gVar.a = kib.m2904plusMKHz9U(gVar.a, j);
            d5g layoutResult = this.b.b.getLayoutResult();
            if (layoutResult == null) {
                return;
            }
            this.b.m3347updateHandleDraggingUv8p0NA(this.c, kib.m2904plusMKHz9U(this.d.a, this.a.a));
            int iM1243getOffsetForPositionk4lQ0M = this.e ? layoutResult.m1243getOffsetForPositionk4lQ0M(this.b.m3346getHandleDragPositionF1C5BW0()) : e6g.m1553getStartimpl(this.b.a.getVisualText().m1756getSelectiond9O1mEE());
            int iM1548getEndimpl = this.e ? e6g.m1548getEndimpl(this.b.a.getVisualText().m1756getSelectiond9O1mEE()) : layoutResult.m1243getOffsetForPositionk4lQ0M(this.b.m3346getHandleDragPositionF1C5BW0());
            long jM1756getSelectiond9O1mEE = this.b.a.getVisualText().m1756getSelectiond9O1mEE();
            n3g n3gVar = this.b;
            long jA = n3g.a(n3gVar, n3gVar.a.getVisualText(), iM1243getOffsetForPositionk4lQ0M, iM1548getEndimpl, this.e, lde.a.getCharacterWithWordAccelerate(), false, false, 96, null);
            if (e6g.m1547getCollapsedimpl(jM1756getSelectiond9O1mEE) || !e6g.m1547getCollapsedimpl(jA)) {
                this.b.a.m4417selectCharsIn5zctL8(jA);
            }
        }
    }

    public static final class p extends ah8 implements dm6<String> {
        public final /* synthetic */ s17 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(s17 s17Var) {
            super(0);
            this.b = s17Var;
        }

        @Override // defpackage.dm6
        @dza
        public final String invoke() {
            return "Selection Handle drag cancelled for draggingHandle: " + n3g.this.getDraggingHandle() + " definedOn: " + this.b;
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends yrf implements an6<vsc, kib, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ long c;
        public final /* synthetic */ voa d;
        public final /* synthetic */ n3g e;

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1", f = "TextFieldSelectionState.kt", i = {}, l = {504, 511}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ vsc c;
            public final /* synthetic */ n3g d;
            public final /* synthetic */ long e;
            public final /* synthetic */ voa f;

            /* JADX INFO: renamed from: n3g$q$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1$1", f = "TextFieldSelectionState.kt", i = {1}, l = {496, svg.g.i}, m = "invokeSuspend", n = {"press"}, s = {"L$0"})
            public static final class C0553a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public Object a;
                public int b;
                public final /* synthetic */ n3g c;
                public final /* synthetic */ long d;
                public final /* synthetic */ voa e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0553a(n3g n3gVar, long j, voa voaVar, uy2<? super C0553a> uy2Var) {
                    super(2, uy2Var);
                    this.c = n3gVar;
                    this.d = j;
                    this.e = voaVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0553a(this.c, this.d, this.e, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0553a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                /* JADX WARN: Code duplicated, block: B:19:0x005d A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:20:0x005e  */
                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    n3g n3gVar;
                    xsc.b bVar;
                    voa voaVar;
                    xsc.b bVar2;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.b;
                    if (i != 0) {
                        if (i == 1) {
                            n3gVar = (n3g) this.a;
                            opd.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bVar2 = (xsc.b) this.a;
                            opd.throwOnFailure(obj);
                        }
                        this.c.u = bVar2;
                        return u1h.a;
                    }
                    opd.throwOnFailure(obj);
                    xsc.b bVar3 = this.c.u;
                    if (bVar3 != null) {
                        voa voaVar2 = this.e;
                        n3g n3gVar2 = this.c;
                        xsc.a aVar = new xsc.a(bVar3);
                        this.a = n3gVar2;
                        this.b = 1;
                        if (voaVar2.emit(aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        n3gVar = n3gVar2;
                    }
                    bVar = new xsc.b(this.d, null);
                    voaVar = this.e;
                    this.a = bVar;
                    this.b = 2;
                    if (voaVar.emit(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar2 = bVar;
                    this.c.u = bVar2;
                    return u1h.a;
                    n3gVar.u = null;
                    bVar = new xsc.b(this.d, null);
                    voaVar = this.e;
                    this.a = bVar;
                    this.b = 2;
                    if (voaVar.emit(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar2 = bVar;
                    this.c.u = bVar2;
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(vsc vscVar, n3g n3gVar, long j, voa voaVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = vscVar;
                this.d = n3gVar;
                this.e = j;
                this.f = voaVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    this.d.u = null;
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                of1.launch$default((r13) this.b, null, null, new C0553a(this.d, this.e, this.f, null), 3, null);
                vsc vscVar = this.c;
                this.a = 1;
                obj = vscVar.tryAwaitRelease(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                xsc.b bVar = this.d.u;
                if (bVar != null) {
                    voa voaVar = this.f;
                    vw7 cVar = zBooleanValue ? new xsc.c(bVar) : new xsc.a(bVar);
                    this.a = 2;
                    if (voaVar.emit(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.d.u = null;
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(voa voaVar, n3g n3gVar, uy2<? super q> uy2Var) {
            super(3, uy2Var);
            this.d = voaVar;
            this.e = n3gVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(vsc vscVar, kib kibVar, uy2<? super u1h> uy2Var) {
            return m3354invoked4ec7I(vscVar, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m3354invoked4ec7I(@dza vsc vscVar, long j, @k1b uy2<? super u1h> uy2Var) {
            q qVar = new q(this.d, this.e, uy2Var);
            qVar.b = vscVar;
            qVar.c = j;
            return qVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                vsc vscVar = (vsc) this.b;
                long j = this.c;
                voa voaVar = this.d;
                if (voaVar != null) {
                    a aVar = new a(vscVar, this.e, j, voaVar, null);
                    this.a = 1;
                    if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public static final class r extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ dm6<u1h> a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ dm6<u1h> c;

        public static final class a extends ah8 implements dm6<String> {
            public static final a a = new a();

            public a() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "onTapTextField";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(dm6<u1h> dm6Var, n3g n3gVar, dm6<u1h> dm6Var2) {
            super(1);
            this.a = dm6Var;
            this.b = n3gVar;
            this.c = dm6Var2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3355invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3355invokek4lQ0M(long j) {
            o3g.logDebug(a.a);
            this.a.invoke();
            if (this.b.d && this.b.isFocused()) {
                if (!this.b.e) {
                    this.c.invoke();
                    if (this.b.a.getVisualText().length() > 0) {
                        this.b.setShowCursorHandle(true);
                    }
                }
                this.b.updateTextToolbarState(w6g.None);
                long jM2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release = this.b.b.m2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(j);
                n3g n3gVar = this.b;
                n3gVar.m3342placeCursorAtNearestOffsetk4lQ0M(i5g.m2258fromDecorationToTextLayoutUv8p0NA(n3gVar.b, jM2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release));
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", i = {0}, l = {455}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
    public static final class s extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public s(uy2<? super s> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            s sVar = n3g.this.new s(uy2Var);
            sVar.b = obj;
            return sVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((s) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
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
                n3g r3 = defpackage.n3g.this
                boolean r5 = defpackage.qde.isPrecisePointer(r5)
                r5 = r5 ^ r2
                r3.setInTouchMode(r5)
                goto L23
            */
            throw new UnsupportedOperationException("Method not decompiled: n3g.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1\n*L\n1#1,1542:1\n*E\n"})
    public static final class t extends ah8 implements dm6<u1h> {
        public final /* synthetic */ dm6<u1h> a;
        public final /* synthetic */ n3g b;
        public final /* synthetic */ w6g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(dm6<u1h> dm6Var, n3g n3gVar, w6g w6gVar) {
            super(0);
            this.a = dm6Var;
            this.b = n3gVar;
            this.c = w6gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.invoke();
            this.b.updateTextToolbarState(this.c);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0}, l = {svg.c.u}, m = "observeChanges", n = {"this"}, s = {"L$0"})
    public static final class u extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public u(uy2<? super u> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return n3g.this.observeChanges(this);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class v extends yrf implements wm6<r13, uy2<? super s68>, Object> {
        public int a;
        public /* synthetic */ Object b;

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {svg.c.v}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(n3g n3gVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    this.a = 1;
                    if (n3gVar.observeTextChanges(this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {svg.c.w}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ n3g b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(n3g n3gVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = n3gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    n3g n3gVar = this.b;
                    this.a = 1;
                    if (n3gVar.observeTextToolbarVisibility(this) == coroutine_suspended) {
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

        public v(uy2<? super v> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            v vVar = n3g.this.new v(uy2Var);
            vVar.b = obj;
            return vVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super s68> uy2Var) {
            return ((v) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            of1.launch$default(r13Var, null, null, new a(n3g.this, null), 3, null);
            return of1.launch$default(r13Var, null, null, new b(n3g.this, null), 3, null);
        }
    }

    public static final class w extends ah8 implements dm6<f2g> {
        public w() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final f2g invoke() {
            return n3g.this.a.getVisualText();
        }
    }

    public /* synthetic */ class x extends eo6 implements wm6<f2g, CharSequence, Boolean> {
        public static final x a = new x();

        public x() {
            super(2, f2g.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
        }

        @Override // defpackage.wm6
        @dza
        public final Boolean invoke(@dza f2g f2gVar, @dza CharSequence charSequence) {
            return Boolean.valueOf(f2gVar.contentEquals(charSequence));
        }
    }

    public static final class y<T> implements dv5 {
        public y() {
        }

        @Override // defpackage.dv5
        public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
            return emit((f2g) obj, (uy2<? super u1h>) uy2Var);
        }

        @k1b
        public final Object emit(@dza f2g f2gVar, @dza uy2<? super u1h> uy2Var) {
            n3g.this.setShowCursorHandle(false);
            n3g.this.updateTextToolbarState(w6g.None);
            return u1h.a;
        }
    }

    @p9f({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$observeTextToolbarVisibility$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1542:1\n1#2:1543\n*E\n"})
    public static final class z extends ah8 implements dm6<ocd> {
        public z() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final ocd invoke() {
            ocd ocdVarIntersect;
            boolean zM1547getCollapsedimpl = e6g.m1547getCollapsedimpl(n3g.this.a.getVisualText().m1756getSelectiond9O1mEE());
            if (((!zM1547getCollapsedimpl || n3g.this.getTextToolbarState() != w6g.Cursor) && (zM1547getCollapsedimpl || n3g.this.getTextToolbarState() != w6g.Selection)) || n3g.this.getDraggingHandle() != null || !n3g.this.isInTouchMode()) {
                return ocd.e.getZero();
            }
            ri8 textLayoutCoordinates = n3g.this.getTextLayoutCoordinates();
            ocd ocdVarVisibleBounds = textLayoutCoordinates != null ? zde.visibleBounds(textLayoutCoordinates) : null;
            if (ocdVarVisibleBounds == null) {
                return ocd.e.getZero();
            }
            ri8 textLayoutCoordinates2 = n3g.this.getTextLayoutCoordinates();
            kib kibVarM2888boximpl = textLayoutCoordinates2 != null ? kib.m2888boximpl(textLayoutCoordinates2.mo1629localToRootMKHz9U(ocdVarVisibleBounds.m3562getTopLeftF1C5BW0())) : null;
            t08.checkNotNull(kibVarM2888boximpl);
            ocd ocdVarM4651Recttz77jQw = ucd.m4651Recttz77jQw(kibVarM2888boximpl.m2909unboximpl(), ocdVarVisibleBounds.m3560getSizeNHjbRc());
            ocd contentRect = n3g.this.getContentRect();
            ocd ocdVar = ocdVarM4651Recttz77jQw.overlaps(contentRect) ? contentRect : null;
            return (ocdVar == null || (ocdVarIntersect = ocdVar.intersect(ocdVarM4651Recttz77jQw)) == null) ? ocd.e.getZero() : ocdVarIntersect;
        }
    }

    public n3g(@dza sng sngVar, @dza h5g h5gVar, @dza cz3 cz3Var, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = sngVar;
        this.b = h5gVar;
        this.c = cz3Var;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        kib.a aVar = kib.b;
        this.m = o7f.mutableStateOf$default(kib.m2888boximpl(aVar.m2914getUnspecifiedF1C5BW0()), null, 2, null);
        this.n = o7f.mutableStateOf$default(kib.m2888boximpl(aVar.m2914getUnspecifiedF1C5BW0()), null, 2, null);
        this.o = o7f.mutableStateOf$default(null, null, 2, null);
        this.p = o7f.mutableStateOf$default(a.None, null, 2, null);
        this.q = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.r = o7f.mutableStateOf$default(w6g.None, null, 2, null);
        this.t = -1;
    }

    public static /* synthetic */ long a(n3g n3gVar, f2g f2gVar, int i2, int i3, boolean z2, lde ldeVar, boolean z3, boolean z4, int i4, Object obj) {
        return n3gVar.m3345updateSelectionSsLRf8(f2gVar, i2, i3, z2, ldeVar, (i4 & 32) != 0 ? false : z3, (i4 & 64) != 0 ? false : z4);
    }

    public static /* synthetic */ void copy$default(n3g n3gVar, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        n3gVar.copy(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object detectCursorHandleDragGestures(zkc zkcVar, uy2<? super u1h> uy2Var) throws Throwable {
        f fVar;
        n3g n3gVar;
        gdd.g gVar;
        Throwable th;
        gdd.g gVar2;
        if (uy2Var instanceof f) {
            fVar = (f) uy2Var;
            int i2 = fVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.f = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(uy2Var);
            }
        } else {
            fVar = new f(uy2Var);
        }
        f fVar2 = fVar;
        Object obj = fVar2.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = fVar2.f;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar2 = (gdd.g) fVar2.c;
            gVar = (gdd.g) fVar2.b;
            n3gVar = (n3g) fVar2.a;
            try {
                opd.throwOnFailure(obj);
                detectCursorHandleDragGestures$onDragStop(gVar, gVar2, n3gVar);
                return u1h.a;
            } catch (Throwable th2) {
                th = th2;
                detectCursorHandleDragGestures$onDragStop(gVar, gVar2, n3gVar);
                throw th;
            }
        }
        opd.throwOnFailure(obj);
        gdd.g gVar3 = new gdd.g();
        kib.a aVar = kib.b;
        gVar3.a = aVar.m2914getUnspecifiedF1C5BW0();
        gdd.g gVar4 = new gdd.g();
        gVar4.a = aVar.m2914getUnspecifiedF1C5BW0();
        try {
            g gVar5 = new g(gVar3, this, gVar4);
            h hVar = new h(gVar3, gVar4, this);
            i iVar = new i(gVar3, gVar4, this);
            j jVar = new j(gVar4, this, gVar3);
            fVar2.a = this;
            fVar2.b = gVar3;
            fVar2.c = gVar4;
            fVar2.f = 1;
            if (vg4.detectDragGestures(zkcVar, gVar5, hVar, iVar, jVar, fVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            n3gVar = this;
            gVar = gVar3;
            gVar2 = gVar4;
            detectCursorHandleDragGestures$onDragStop(gVar, gVar2, n3gVar);
            return u1h.a;
        } catch (Throwable th3) {
            n3gVar = this;
            gVar = gVar3;
            th = th3;
            gVar2 = gVar4;
            detectCursorHandleDragGestures$onDragStop(gVar, gVar2, n3gVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectCursorHandleDragGestures$onDragStop(gdd.g gVar, gdd.g gVar2, n3g n3gVar) {
        if (oib.m3586isSpecifiedk4lQ0M(gVar.a)) {
            kib.a aVar = kib.b;
            gVar.a = aVar.m2914getUnspecifiedF1C5BW0();
            gVar2.a = aVar.m2914getUnspecifiedF1C5BW0();
            n3gVar.clearHandleDragging();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object detectSelectionHandleDragGestures(zkc zkcVar, boolean z2, uy2<? super u1h> uy2Var) throws Throwable {
        k kVar;
        s17 s17Var;
        gdd.g gVar;
        n3g n3gVar;
        gdd.g gVar2;
        if (uy2Var instanceof k) {
            kVar = (k) uy2Var;
            int i2 = kVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.m = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(uy2Var);
            }
        } else {
            kVar = new k(uy2Var);
        }
        k kVar2 = kVar;
        Object obj = kVar2.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = kVar2.m;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s17Var = (s17) kVar2.d;
            gVar = (gdd.g) kVar2.c;
            gVar2 = (gdd.g) kVar2.b;
            n3gVar = (n3g) kVar2.a;
            try {
                opd.throwOnFailure(obj);
                o3g.logDebug(n3gVar.new p(s17Var));
                if (n3gVar.getDraggingHandle() == s17Var) {
                    detectSelectionHandleDragGestures$onDragStop$5(gVar2, n3gVar, gVar);
                }
                return u1h.a;
            } catch (Throwable th) {
                th = th;
                o3g.logDebug(n3gVar.new p(s17Var));
                if (n3gVar.getDraggingHandle() == s17Var) {
                    detectSelectionHandleDragGestures$onDragStop$5(gVar2, n3gVar, gVar);
                }
                throw th;
            }
        }
        opd.throwOnFailure(obj);
        gdd.g gVar3 = new gdd.g();
        kib.a aVar = kib.b;
        gVar3.a = aVar.m2914getUnspecifiedF1C5BW0();
        gdd.g gVar4 = new gdd.g();
        gVar4.a = aVar.m2915getZeroF1C5BW0();
        s17 s17Var2 = z2 ? s17.SelectionStart : s17.SelectionEnd;
        try {
            l lVar = new l(gVar3, this, z2, s17Var2, gVar4);
            m mVar = new m(gVar3, this, gVar4);
            n nVar = new n(gVar3, this, gVar4);
            o oVar = new o(gVar4, this, s17Var2, gVar3, z2);
            kVar2.a = this;
            kVar2.b = gVar3;
            kVar2.c = gVar4;
            kVar2.d = s17Var2;
            kVar2.m = 1;
            s17Var = s17Var2;
            gVar = gVar4;
            try {
                if (vg4.detectDragGestures(zkcVar, lVar, mVar, nVar, oVar, kVar2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                n3gVar = this;
                gVar2 = gVar3;
                o3g.logDebug(n3gVar.new p(s17Var));
                if (n3gVar.getDraggingHandle() == s17Var) {
                    detectSelectionHandleDragGestures$onDragStop$5(gVar2, n3gVar, gVar);
                }
                return u1h.a;
            } catch (Throwable th2) {
                th = th2;
                n3gVar = this;
                gVar2 = gVar3;
                o3g.logDebug(n3gVar.new p(s17Var));
                if (n3gVar.getDraggingHandle() == s17Var) {
                    detectSelectionHandleDragGestures$onDragStop$5(gVar2, n3gVar, gVar);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            s17Var = s17Var2;
            gVar = gVar4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectSelectionHandleDragGestures$onDragStop$5(gdd.g gVar, n3g n3gVar, gdd.g gVar2) {
        if (oib.m3586isSpecifiedk4lQ0M(gVar.a)) {
            n3gVar.clearHandleDragging();
            kib.a aVar = kib.b;
            gVar.a = aVar.m2914getUnspecifiedF1C5BW0();
            gVar2.a = aVar.m2915getZeroF1C5BW0();
            n3gVar.t = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ocd getContentRect() {
        float fM2900getYimpl;
        ocd cursorRect;
        ocd cursorRect2;
        f2g visualText = this.a.getVisualText();
        if (e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE())) {
            ocd cursorRect3 = getCursorRect();
            ri8 textLayoutCoordinates = getTextLayoutCoordinates();
            return ucd.m4651Recttz77jQw(textLayoutCoordinates != null ? textLayoutCoordinates.mo1629localToRootMKHz9U(cursorRect3.m3562getTopLeftF1C5BW0()) : kib.b.m2915getZeroF1C5BW0(), cursorRect3.m3560getSizeNHjbRc());
        }
        ri8 textLayoutCoordinates2 = getTextLayoutCoordinates();
        long jMo1629localToRootMKHz9U = textLayoutCoordinates2 != null ? textLayoutCoordinates2.mo1629localToRootMKHz9U(m3338getHandlePositiontuRUvjQ(true)) : kib.b.m2915getZeroF1C5BW0();
        ri8 textLayoutCoordinates3 = getTextLayoutCoordinates();
        long jMo1629localToRootMKHz9U2 = textLayoutCoordinates3 != null ? textLayoutCoordinates3.mo1629localToRootMKHz9U(m3338getHandlePositiontuRUvjQ(false)) : kib.b.m2915getZeroF1C5BW0();
        ri8 textLayoutCoordinates4 = getTextLayoutCoordinates();
        float fM2900getYimpl2 = 0.0f;
        if (textLayoutCoordinates4 != null) {
            d5g layoutResult = this.b.getLayoutResult();
            fM2900getYimpl = kib.m2900getYimpl(textLayoutCoordinates4.mo1629localToRootMKHz9U(oib.Offset(0.0f, (layoutResult == null || (cursorRect2 = layoutResult.getCursorRect(e6g.m1553getStartimpl(visualText.m1756getSelectiond9O1mEE()))) == null) ? 0.0f : cursorRect2.getTop())));
        } else {
            fM2900getYimpl = 0.0f;
        }
        ri8 textLayoutCoordinates5 = getTextLayoutCoordinates();
        if (textLayoutCoordinates5 != null) {
            d5g layoutResult2 = this.b.getLayoutResult();
            fM2900getYimpl2 = kib.m2900getYimpl(textLayoutCoordinates5.mo1629localToRootMKHz9U(oib.Offset(0.0f, (layoutResult2 == null || (cursorRect = layoutResult2.getCursorRect(e6g.m1548getEndimpl(visualText.m1756getSelectiond9O1mEE()))) == null) ? 0.0f : cursorRect.getTop())));
        }
        return new ocd(Math.min(kib.m2899getXimpl(jMo1629localToRootMKHz9U), kib.m2899getXimpl(jMo1629localToRootMKHz9U2)), Math.min(fM2900getYimpl, fM2900getYimpl2), Math.max(kib.m2899getXimpl(jMo1629localToRootMKHz9U), kib.m2899getXimpl(jMo1629localToRootMKHz9U2)), Math.max(kib.m2900getYimpl(jMo1629localToRootMKHz9U), kib.m2900getYimpl(jMo1629localToRootMKHz9U2)));
    }

    /* JADX INFO: renamed from: getCurrentTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m3337getCurrentTextLayoutPositionInWindowF1C5BW0() {
        ri8 textLayoutCoordinates = getTextLayoutCoordinates();
        return textLayoutCoordinates != null ? si8.positionInWindow(textLayoutCoordinates) : kib.b.m2914getUnspecifiedF1C5BW0();
    }

    private final boolean getEditable() {
        return this.d && !this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ, reason: not valid java name */
    public final long m3338getHandlePositiontuRUvjQ(boolean z2) {
        d5g layoutResult = this.b.getLayoutResult();
        if (layoutResult == null) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        long jM1756getSelectiond9O1mEE = this.a.getVisualText().m1756getSelectiond9O1mEE();
        return o6g.getSelectionHandleCoordinates(layoutResult, z2 ? e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) : e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE), z2, e6g.m1552getReversedimpl(jM1756getSelectiond9O1mEE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getRawHandleDragPosition-F1C5BW0, reason: not valid java name */
    private final long m3339getRawHandleDragPositionF1C5BW0() {
        return ((kib) this.n.getValue()).m2909unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getShowCursorHandle() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getStartTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m3340getStartTextLayoutPositionInWindowF1C5BW0() {
        return ((kib) this.m.getValue()).m2909unboximpl();
    }

    /* JADX INFO: renamed from: getTextFieldSelection-qeG_v_k, reason: not valid java name */
    private final long m3341getTextFieldSelectionqeG_v_k(int i2, int i3, e6g e6gVar, boolean z2, lde ldeVar) {
        d5g layoutResult = this.b.getLayoutResult();
        if (layoutResult == null) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        if (e6gVar == null && t08.areEqual(ldeVar, lde.a.getCharacter())) {
            return f6g.TextRange(i2, i3);
        }
        ude udeVarM5031getTextFieldSelectionLayoutRcvTLA = wde.m5031getTextFieldSelectionLayoutRcvTLA(layoutResult, i2, i3, this.t, e6gVar != null ? e6gVar.m1557unboximpl() : e6g.b.m1558getZerod9O1mEE(), e6gVar == null, z2);
        if (e6gVar != null && !udeVarM5031getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(this.s)) {
            return e6gVar.m1557unboximpl();
        }
        long jM1791toTextRanged9O1mEE = ldeVar.adjust(udeVarM5031getTextFieldSelectionLayoutRcvTLA).m1791toTextRanged9O1mEE();
        this.s = udeVarM5031getTextFieldSelectionLayoutRcvTLA;
        if (!z2) {
            i2 = i3;
        }
        this.t = i2;
        return jM1791toTextRanged9O1mEE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 getTextLayoutCoordinates() {
        ri8 textLayoutNodeCoordinates = this.b.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null || !textLayoutNodeCoordinates.isAttached()) {
            return null;
        }
        return textLayoutNodeCoordinates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final w6g getTextToolbarState() {
        return (w6g) this.r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideTextToolbar() {
        u6g u6gVar;
        u6g u6gVar2 = this.i;
        if ((u6gVar2 != null ? u6gVar2.getStatus() : null) != x6g.Shown || (u6gVar = this.i) == null) {
            return;
        }
        u6gVar.hide();
    }

    private final boolean isCursorHandleInVisibleBounds() {
        ocd ocdVarVisibleBounds;
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            long jM3554getBottomCenterF1C5BW0 = getCursorRect().m3554getBottomCenterF1C5BW0();
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            ri8 textLayoutCoordinates = getTextLayoutCoordinates();
            if (textLayoutCoordinates == null || (ocdVarVisibleBounds = zde.visibleBounds(textLayoutCoordinates)) == null) {
                return false;
            }
            return zde.m5610containsInclusiveUv8p0NA(ocdVarVisibleBounds, jM3554getBottomCenterF1C5BW0);
        } catch (Throwable th) {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markStartContentVisibleOffset() {
        m3344setStartTextLayoutPositionInWindowk4lQ0M(m3337getCurrentTextLayoutPositionInWindowF1C5BW0());
    }

    private final dm6<u1h> menuItem(boolean z2, w6g w6gVar, dm6<u1h> dm6Var) {
        if (z2) {
            return new t(dm6Var, this, w6gVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeTextChanges(uy2<? super u1h> uy2Var) {
        Object objCollect = mv5.drop(mv5.distinctUntilChanged(j7f.snapshotFlow(new w()), x.a), 1).collect(new y(), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeTextToolbarVisibility(uy2<? super u1h> uy2Var) {
        Object objCollect = j7f.snapshotFlow(new z()).collect(new a0(), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    private final void pasteAsPlainText() {
        iz text;
        String text2;
        p22 p22Var = this.j;
        if (p22Var == null || (text = p22Var.getText()) == null || (text2 = text.getText()) == null) {
            return;
        }
        sng.replaceSelectedText$default(this.a, text2, false, q2g.NeverMerge, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeCursorAtNearestOffset-k-4lQ0M, reason: not valid java name */
    public final boolean m3342placeCursorAtNearestOffsetk4lQ0M(long j2) {
        int iM1243getOffsetForPositionk4lQ0M;
        xn7 xn7Var;
        int iM1553getStartimpl;
        d5g layoutResult = this.b.getLayoutResult();
        if (layoutResult == null || (iM1243getOffsetForPositionk4lQ0M = layoutResult.m1243getOffsetForPositionk4lQ0M(j2)) == -1) {
            return false;
        }
        sng sngVar = this.a;
        long jM4412mapFromTransformedjx7JFs = sngVar.m4412mapFromTransformedjx7JFs(iM1243getOffsetForPositionk4lQ0M);
        long jM4415mapToTransformedGEjPoXI = sngVar.m4415mapToTransformedGEjPoXI(jM4412mapFromTransformedjx7JFs);
        if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) && e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = xn7.Untransformed;
        } else if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = (!e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) ? xn7.Deletion : xn7.Insertion;
        } else {
            xn7Var = xn7.Replacement;
        }
        int i2 = d.a[xn7Var.ordinal()];
        gee geeVar = null;
        if (i2 == 1 || i2 == 2) {
            iM1553getStartimpl = e6g.m1553getStartimpl(jM4412mapFromTransformedjx7JFs);
        } else if (i2 == 3) {
            geeVar = mq9.m3298findClosestRect9KIMszo(j2, layoutResult.getCursorRect(e6g.m1553getStartimpl(jM4415mapToTransformedGEjPoXI)), layoutResult.getCursorRect(e6g.m1548getEndimpl(jM4415mapToTransformedGEjPoXI))) < 0 ? new gee(zqh.Start) : new gee(zqh.End);
            iM1553getStartimpl = e6g.m1553getStartimpl(jM4412mapFromTransformedjx7JFs);
        } else {
            if (i2 != 4) {
                throw new ixa();
            }
            iM1553getStartimpl = mq9.m3298findClosestRect9KIMszo(j2, layoutResult.getCursorRect(e6g.m1553getStartimpl(jM4415mapToTransformedGEjPoXI)), layoutResult.getCursorRect(e6g.m1548getEndimpl(jM4415mapToTransformedGEjPoXI))) < 0 ? e6g.m1553getStartimpl(jM4412mapFromTransformedjx7JFs) : e6g.m1548getEndimpl(jM4412mapFromTransformedjx7JFs);
        }
        long jTextRange = f6g.TextRange(iM1553getStartimpl);
        if (e6g.m1546equalsimpl0(jTextRange, this.a.getUntransformedText().m1756getSelectiond9O1mEE()) && (geeVar == null || t08.areEqual(geeVar, this.a.getSelectionWedgeAffinity()))) {
            return false;
        }
        this.a.m4418selectUntransformedCharsIn5zctL8(jTextRange);
        if (geeVar != null) {
            this.a.setSelectionWedgeAffinity(geeVar);
        }
        return true;
    }

    /* JADX INFO: renamed from: setRawHandleDragPosition-k-4lQ0M, reason: not valid java name */
    private final void m3343setRawHandleDragPositionk4lQ0M(long j2) {
        this.n.setValue(kib.m2888boximpl(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowCursorHandle(boolean z2) {
        this.q.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: setStartTextLayoutPositionInWindow-k-4lQ0M, reason: not valid java name */
    private final void m3344setStartTextLayoutPositionInWindowk4lQ0M(long j2) {
        this.m.setValue(kib.m2888boximpl(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextToolbarState(w6g w6gVar) {
        this.r.setValue(w6gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTextToolbar(ocd ocdVar) {
        u6g u6gVar = this.i;
        if (u6gVar != null) {
            boolean zCanCopy = canCopy();
            w6g w6gVar = w6g.None;
            u6gVar.showMenu(ocdVar, !zCanCopy ? null : new c0(w6gVar, this), !canPaste() ? null : new d0(w6gVar, this), !canCut() ? null : new e0(w6gVar, this), !canSelectAll() ? null : new f0(w6g.Selection, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateSelection-SsL-Rf8, reason: not valid java name */
    public final long m3345updateSelectionSsLRf8(f2g f2gVar, int i2, int i3, boolean z2, lde ldeVar, boolean z3, boolean z4) {
        d47 d47Var;
        e6g e6gVarM1541boximpl = e6g.m1541boximpl(f2gVar.m1756getSelectiond9O1mEE());
        long jM1557unboximpl = e6gVarM1541boximpl.m1557unboximpl();
        if (z4 || (!z3 && e6g.m1547getCollapsedimpl(jM1557unboximpl))) {
            e6gVarM1541boximpl = null;
        }
        long jM3341getTextFieldSelectionqeG_v_k = m3341getTextFieldSelectionqeG_v_k(i2, i3, e6gVarM1541boximpl, z2, ldeVar);
        if (e6g.m1546equalsimpl0(jM3341getTextFieldSelectionqeG_v_k, f2gVar.m1756getSelectiond9O1mEE())) {
            return jM3341getTextFieldSelectionqeG_v_k;
        }
        boolean z5 = e6g.m1552getReversedimpl(jM3341getTextFieldSelectionqeG_v_k) != e6g.m1552getReversedimpl(f2gVar.m1756getSelectiond9O1mEE()) && e6g.m1546equalsimpl0(f6g.TextRange(e6g.m1548getEndimpl(jM3341getTextFieldSelectionqeG_v_k), e6g.m1553getStartimpl(jM3341getTextFieldSelectionqeG_v_k)), f2gVar.m1756getSelectiond9O1mEE());
        if (isInTouchMode() && !z5 && (d47Var = this.h) != null) {
            d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
        }
        return jM3341getTextFieldSelectionqeG_v_k;
    }

    public final boolean canCopy() {
        return (e6g.m1547getCollapsedimpl(this.a.getVisualText().m1756getSelectiond9O1mEE()) || this.g) ? false : true;
    }

    public final boolean canCut() {
        return (e6g.m1547getCollapsedimpl(this.a.getVisualText().m1756getSelectiond9O1mEE()) || !getEditable() || this.g) ? false : true;
    }

    public final boolean canPaste() {
        if (!getEditable()) {
            return false;
        }
        p22 p22Var = this.j;
        if (p22Var != null && p22Var.hasText()) {
            return true;
        }
        dm6<? extends cad> dm6Var = this.l;
        if ((dm6Var != null ? dm6Var.invoke() : null) == null) {
            return false;
        }
        p22 p22Var2 = this.j;
        return (p22Var2 != null ? p22Var2.getClip() : null) != null;
    }

    public final boolean canSelectAll() {
        return e6g.m1549getLengthimpl(this.a.getVisualText().m1756getSelectiond9O1mEE()) != this.a.getVisualText().length();
    }

    public final void clearHandleDragging() {
        setDraggingHandle(null);
        kib.a aVar = kib.b;
        m3343setRawHandleDragPositionk4lQ0M(aVar.m2914getUnspecifiedF1C5BW0());
        m3344setStartTextLayoutPositionInWindowk4lQ0M(aVar.m2914getUnspecifiedF1C5BW0());
    }

    public final void copy(boolean z2) {
        f2g visualText = this.a.getVisualText();
        if (e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE())) {
            return;
        }
        p22 p22Var = this.j;
        if (p22Var != null) {
            p22Var.setText(new iz(g2g.getSelectedText(visualText).toString(), null, null, 6, null));
        }
        if (z2) {
            this.a.collapseSelectionToMax();
        }
    }

    @k1b
    public final Object cursorHandleGestures(@dza zkc zkcVar, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new e(zkcVar, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    public final void cut() {
        f2g visualText = this.a.getVisualText();
        if (e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE())) {
            return;
        }
        p22 p22Var = this.j;
        if (p22Var != null) {
            p22Var.setText(new iz(g2g.getSelectedText(visualText).toString(), null, null, 6, null));
        }
        this.a.deleteSelectedText();
    }

    public final void deselect() {
        if (!e6g.m1547getCollapsedimpl(this.a.getVisualText().m1756getSelectiond9O1mEE())) {
            this.a.collapseSelectionToEnd();
        }
        setShowCursorHandle(false);
        updateTextToolbarState(w6g.None);
    }

    @k1b
    public final Object detectTextFieldTapGestures(@dza zkc zkcVar, @k1b voa voaVar, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2, @dza uy2<? super u1h> uy2Var) {
        Object objDetectTapAndPress = exf.detectTapAndPress(zkcVar, new q(voaVar, this, null), new r(dm6Var, this, dm6Var2), uy2Var);
        return objDetectTapAndPress == w08.getCOROUTINE_SUSPENDED() ? objDetectTapAndPress : u1h.a;
    }

    @k1b
    public final Object detectTouchMode(@dza zkc zkcVar, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitPointerEventScope = zkcVar.awaitPointerEventScope(new s(null), uy2Var);
        return objAwaitPointerEventScope == w08.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : u1h.a;
    }

    public final void dispose() {
        hideTextToolbar();
        this.i = null;
        this.j = null;
        this.h = null;
    }

    @dza
    public final t2g getCursorHandleState$foundation_release(boolean z2) {
        f2g visualText = this.a.getVisualText();
        boolean showCursorHandle = getShowCursorHandle();
        boolean z3 = getDirectDragGestureInitiator() == a.None;
        s17 draggingHandle = getDraggingHandle();
        if (showCursorHandle && z3 && e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE()) && visualText.shouldShowSelection() && visualText.length() > 0 && (draggingHandle == s17.Cursor || isCursorHandleInVisibleBounds())) {
            return new t2g(true, z2 ? getCursorRect().m3554getBottomCenterF1C5BW0() : kib.b.m2914getUnspecifiedF1C5BW0(), hnd.Ltr, false, null);
        }
        return t2g.e.getHidden();
    }

    @dza
    public final ocd getCursorRect() {
        d5g layoutResult = this.b.getLayoutResult();
        if (layoutResult == null) {
            return ocd.e.getZero();
        }
        f2g visualText = this.a.getVisualText();
        if (!e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE())) {
            return ocd.e.getZero();
        }
        ocd cursorRect = layoutResult.getCursorRect(e6g.m1553getStartimpl(visualText.m1756getSelectiond9O1mEE()));
        float fMo648toPx0680j_4 = this.c.mo648toPx0680j_4(j2g.getDefaultCursorThickness());
        float left = layoutResult.getLayoutInput().getLayoutDirection() == ti8.Ltr ? cursorRect.getLeft() + (fMo648toPx0680j_4 / 2) : cursorRect.getRight() - (fMo648toPx0680j_4 / 2);
        float f2 = fMo648toPx0680j_4 / 2;
        float fCoerceAtLeast = y6d.coerceAtLeast(y6d.coerceAtMost(left, xu7.m5248getWidthimpl(layoutResult.m1244getSizeYbymL2g()) - f2), f2);
        return new ocd(fCoerceAtLeast - f2, cursorRect.getTop(), fCoerceAtLeast + f2, cursorRect.getBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final a getDirectDragGestureInitiator() {
        return (a) this.p.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final s17 getDraggingHandle() {
        return (s17) this.o.getValue();
    }

    /* JADX INFO: renamed from: getHandleDragPosition-F1C5BW0, reason: not valid java name */
    public final long m3346getHandleDragPositionF1C5BW0() {
        if (oib.m3588isUnspecifiedk4lQ0M(m3339getRawHandleDragPositionF1C5BW0())) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        return oib.m3588isUnspecifiedk4lQ0M(m3340getStartTextLayoutPositionInWindowF1C5BW0()) ? i5g.m2258fromDecorationToTextLayoutUv8p0NA(this.b, m3339getRawHandleDragPositionF1C5BW0()) : kib.m2904plusMKHz9U(m3339getRawHandleDragPositionF1C5BW0(), kib.m2903minusMKHz9U(m3340getStartTextLayoutPositionInWindowF1C5BW0(), m3337getCurrentTextLayoutPositionInWindowF1C5BW0()));
    }

    @k1b
    public final dm6<cad> getReceiveContentConfiguration() {
        return this.l;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    @dza
    public final t2g getSelectionHandleState$foundation_release(boolean z2, boolean z3) {
        boolean z4;
        ocd ocdVarVisibleBounds;
        ocd ocdVarVisibleBounds2;
        s17 s17Var = z2 ? s17.SelectionStart : s17.SelectionEnd;
        d5g layoutResult = this.b.getLayoutResult();
        if (layoutResult == null) {
            return t2g.e.getHidden();
        }
        long jM1756getSelectiond9O1mEE = this.a.getVisualText().m1756getSelectiond9O1mEE();
        if (e6g.m1547getCollapsedimpl(jM1756getSelectiond9O1mEE)) {
            return t2g.e.getHidden();
        }
        long jM3338getHandlePositiontuRUvjQ = m3338getHandlePositiontuRUvjQ(z2);
        if (getDirectDragGestureInitiator() != a.None) {
            z4 = false;
        } else {
            if (getDraggingHandle() != s17Var) {
                ri8 textLayoutCoordinates = getTextLayoutCoordinates();
                if (!((textLayoutCoordinates == null || (ocdVarVisibleBounds2 = zde.visibleBounds(textLayoutCoordinates)) == null) ? false : zde.m5610containsInclusiveUv8p0NA(ocdVarVisibleBounds2, jM3338getHandlePositiontuRUvjQ))) {
                    z4 = false;
                }
            }
            z4 = true;
        }
        if (z4 && this.a.getVisualText().shouldShowSelection()) {
            hnd bidiRunDirection = layoutResult.getBidiRunDirection(z2 ? e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) : Math.max(e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE) - 1, 0));
            boolean zM1552getReversedimpl = e6g.m1552getReversedimpl(jM1756getSelectiond9O1mEE);
            if (z3) {
                ri8 textLayoutCoordinates2 = getTextLayoutCoordinates();
                if (textLayoutCoordinates2 != null && (ocdVarVisibleBounds = zde.visibleBounds(textLayoutCoordinates2)) != null) {
                    jM3338getHandlePositiontuRUvjQ = i5g.m2257coerceIn3MmeM6k(jM3338getHandlePositiontuRUvjQ, ocdVarVisibleBounds);
                }
            } else {
                jM3338getHandlePositiontuRUvjQ = kib.b.m2914getUnspecifiedF1C5BW0();
            }
            return new t2g(true, jM3338getHandlePositiontuRUvjQ, bidiRunDirection, zM1552getReversedimpl, null);
        }
        return t2g.e.getHidden();
    }

    public final boolean isFocused() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInTouchMode() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object observeChanges(@dza uy2<? super u1h> uy2Var) throws Throwable {
        u uVar;
        n3g n3gVar;
        if (uy2Var instanceof u) {
            uVar = (u) uy2Var;
            int i2 = uVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uVar.d = i2 - Integer.MIN_VALUE;
            } else {
                uVar = new u(uy2Var);
            }
        } else {
            uVar = new u(uy2Var);
        }
        Object obj = uVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = uVar.d;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n3gVar = (n3g) uVar.a;
            try {
                opd.throwOnFailure(obj);
                n3gVar.setShowCursorHandle(false);
                if (n3gVar.getTextToolbarState() != w6g.None) {
                    n3gVar.hideTextToolbar();
                }
                return u1h.a;
            } catch (Throwable th) {
                th = th;
                n3gVar.setShowCursorHandle(false);
                if (n3gVar.getTextToolbarState() != w6g.None) {
                    n3gVar.hideTextToolbar();
                }
                throw th;
            }
        }
        opd.throwOnFailure(obj);
        try {
            v vVar = new v(null);
            uVar.a = this;
            uVar.d = 1;
            if (s13.coroutineScope(vVar, uVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            n3gVar = this;
            n3gVar.setShowCursorHandle(false);
            if (n3gVar.getTextToolbarState() != w6g.None) {
                n3gVar.hideTextToolbar();
            }
            return u1h.a;
        } catch (Throwable th2) {
            th = th2;
            n3gVar = this;
            n3gVar.setShowCursorHandle(false);
            if (n3gVar.getTextToolbarState() != w6g.None) {
                n3gVar.hideTextToolbar();
            }
            throw th;
        }
    }

    public final void paste() {
        cad cadVarInvoke;
        j22 clip;
        j22 clipEntry;
        String plainText;
        dm6<? extends cad> dm6Var = this.l;
        if (dm6Var == null || (cadVarInvoke = dm6Var.invoke()) == null) {
            pasteAsPlainText();
            return;
        }
        p22 p22Var = this.j;
        if (p22Var == null || (clip = p22Var.getClip()) == null) {
            pasteAsPlainText();
            return;
        }
        bng bngVarOnReceive = cadVarInvoke.getReceiveContentListener().onReceive(new bng(clip, clip.getClipMetadata(), bng.a.b.m919getClipboardkB6V9T0(), null, 8, null));
        if (bngVarOnReceive == null || (clipEntry = bngVarOnReceive.getClipEntry()) == null || (plainText = cng.readPlainText(clipEntry)) == null) {
            return;
        }
        sng.replaceSelectedText$default(this.a, plainText, false, q2g.NeverMerge, 2, null);
    }

    public final void selectAll() {
        this.a.selectAll();
    }

    @k1b
    public final Object selectionHandleGestures(@dza zkc zkcVar, boolean z2, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new b0(zkcVar, z2, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    public final void setDirectDragGestureInitiator(@dza a aVar) {
        this.p.setValue(aVar);
    }

    public final void setDraggingHandle(@k1b s17 s17Var) {
        this.o.setValue(s17Var);
    }

    public final void setFocused(boolean z2) {
        this.f = z2;
    }

    public final void setInTouchMode(boolean z2) {
        this.k.setValue(Boolean.valueOf(z2));
    }

    public final void setReceiveContentConfiguration(@k1b dm6<? extends cad> dm6Var) {
        this.l = dm6Var;
    }

    @k1b
    public final Object textFieldSelectionGestures(@dza zkc zkcVar, @dza dm6<u1h> dm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objSelectionGesturePointerInputBtf2 = qde.selectionGesturePointerInputBtf2(zkcVar, new b(dm6Var), new c(dm6Var), uy2Var);
        return objSelectionGesturePointerInputBtf2 == w08.getCOROUTINE_SUSPENDED() ? objSelectionGesturePointerInputBtf2 : u1h.a;
    }

    public final void update(@dza d47 d47Var, @dza p22 p22Var, @dza u6g u6gVar, @dza cz3 cz3Var, boolean z2, boolean z3, boolean z4) {
        if (!z2) {
            hideTextToolbar();
        }
        this.h = d47Var;
        this.j = p22Var;
        this.i = u6gVar;
        this.c = cz3Var;
        this.d = z2;
        this.e = z3;
        this.g = z4;
    }

    /* JADX INFO: renamed from: updateHandleDragging-Uv8p0NA, reason: not valid java name */
    public final void m3347updateHandleDraggingUv8p0NA(@dza s17 s17Var, long j2) {
        setDraggingHandle(s17Var);
        m3343setRawHandleDragPositionk4lQ0M(j2);
    }

    public final void updateTextToolbarState(@dza w6g w6gVar) {
        setTextToolbarState(w6gVar);
    }
}
