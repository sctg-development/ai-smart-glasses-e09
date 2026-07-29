package defpackage;

import android.view.KeyEvent;
import androidx.compose.foundation.FocusableKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,1073:1\n81#2:1074\n107#2,2:1075\n81#2:1077\n107#2,2:1078\n81#2:1080\n107#2,2:1081\n81#2:1083\n107#2,2:1084\n81#2:1086\n107#2,2:1087\n81#2:1089\n107#2,2:1090\n81#2:1092\n107#2,2:1093\n1#3:1095\n1#3:1146\n256#4,3:1096\n33#4,4:1099\n259#4,2:1103\n38#4:1105\n261#4:1106\n86#4,2:1107\n33#4,6:1109\n88#4:1115\n33#4,6:1116\n101#4,2:1122\n33#4,6:1124\n103#4:1130\n33#4,6:1132\n416#4,3:1138\n33#4,4:1141\n419#4:1145\n420#4:1147\n38#4:1148\n421#4:1149\n69#4,6:1150\n33#4,6:1156\n101#4,2:1162\n33#4,6:1164\n103#4:1170\n1240#5:1131\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n143#1:1074\n143#1:1075,2\n193#1:1077\n193#1:1078,2\n200#1:1080\n200#1:1081,2\n209#1:1083\n209#1:1084,2\n218#1:1086\n218#1:1087,2\n225#1:1089\n225#1:1090,2\n232#1:1092\n232#1:1093,2\n612#1:1146\n419#1:1096,3\n419#1:1099,4\n419#1:1103,2\n419#1:1105\n419#1:1106\n441#1:1107,2\n441#1:1109,6\n441#1:1115\n469#1:1116,6\n528#1:1122,2\n528#1:1124,6\n528#1:1130\n541#1:1132,6\n612#1:1138,3\n612#1:1141,4\n612#1:1145\n612#1:1147\n612#1:1148\n612#1:1149\n862#1:1150,6\n879#1:1156,6\n896#1:1162,2\n896#1:1164,6\n896#1:1170\n540#1:1131\n*E\n"})
public final class yde {
    public static final int t = 8;

    @dza
    public final eee a;

    @k1b
    public d47 e;

    @k1b
    public p22 f;

    @k1b
    public u6g g;

    @k1b
    public kib j;

    @k1b
    public ri8 k;

    @dza
    public final jqa l;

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

    @k1b
    public ude r;
    public boolean s;

    @dza
    public final jqa<fde> b = o7f.mutableStateOf$default(null, null, 2, null);

    @dza
    public final jqa<Boolean> c = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    @dza
    public gm6<? super fde, u1h> d = new q();

    @dza
    public androidx.compose.ui.focus.l h = new androidx.compose.ui.focus.l();

    @dza
    public final jqa i = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    public static final class a extends ah8 implements gm6<Long, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            if (yde.this.a.getSubselections().contains(j)) {
                yde.this.updateHandleOffsets();
                yde.this.updateSelectionToolbar();
            }
        }
    }

    public static final class b extends ah8 implements en6<Boolean, ri8, kib, lde, u1h> {
        public b() {
            super(4);
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, ri8 ri8Var, kib kibVar, lde ldeVar) {
            m5417invokeRg1IO4c(bool.booleanValue(), ri8Var, kibVar.m2909unboximpl(), ldeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Rg1IO4c, reason: not valid java name */
        public final void m5417invokeRg1IO4c(boolean z, @dza ri8 ri8Var, long j, @dza lde ldeVar) {
            long jMo1626getSizeYbymL2g = ri8Var.mo1626getSizeYbymL2g();
            ocd ocdVar = new ocd(0.0f, 0.0f, xu7.m5248getWidthimpl(jMo1626getSizeYbymL2g), xu7.m5247getHeightimpl(jMo1626getSizeYbymL2g));
            if (!zde.m5610containsInclusiveUv8p0NA(ocdVar, j)) {
                j = i5g.m2257coerceIn3MmeM6k(j, ocdVar);
            }
            long jM5401convertToContainerCoordinatesR5De75A = yde.this.m5401convertToContainerCoordinatesR5De75A(ri8Var, j);
            if (oib.m3586isSpecifiedk4lQ0M(jM5401convertToContainerCoordinatesR5De75A)) {
                yde.this.setInTouchMode(z);
                yde.this.m5408startSelection9KIMszo(jM5401convertToContainerCoordinatesR5De75A, false, ldeVar);
                yde.this.getFocusRequester().requestFocus();
                yde.this.setShowToolbar$foundation_release(false);
            }
        }
    }

    public static final class c extends ah8 implements wm6<Boolean, Long, u1h> {
        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, Long l) {
            invoke(bool.booleanValue(), l.longValue());
            return u1h.a;
        }

        public final void invoke(boolean z, long j) {
            yde ydeVar = yde.this;
            zvb<fde, f89<fde>> zvbVarSelectAllInSelectable$foundation_release = ydeVar.selectAllInSelectable$foundation_release(j, ydeVar.getSelection());
            fde fdeVarComponent1 = zvbVarSelectAllInSelectable$foundation_release.component1();
            f89<fde> f89VarComponent2 = zvbVarSelectAllInSelectable$foundation_release.component2();
            if (!t08.areEqual(fdeVarComponent1, yde.this.getSelection())) {
                yde.this.a.setSubselections(f89VarComponent2);
                yde.this.getOnSelectionChange().invoke(fdeVarComponent1);
            }
            yde.this.setInTouchMode(z);
            yde.this.getFocusRequester().requestFocus();
            yde.this.setShowToolbar$foundation_release(false);
        }
    }

    public static final class d extends ah8 implements kn6<Boolean, ri8, kib, kib, Boolean, lde, Boolean> {
        public d() {
            super(6);
        }

        @Override // defpackage.kn6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, ri8 ri8Var, kib kibVar, kib kibVar2, Boolean bool2, lde ldeVar) {
            return m5418invokepGV3PM0(bool.booleanValue(), ri8Var, kibVar.m2909unboximpl(), kibVar2.m2909unboximpl(), bool2.booleanValue(), ldeVar);
        }

        @dza
        /* JADX INFO: renamed from: invoke-pGV3PM0, reason: not valid java name */
        public final Boolean m5418invokepGV3PM0(boolean z, @dza ri8 ri8Var, long j, long j2, boolean z2, @dza lde ldeVar) {
            long jM5401convertToContainerCoordinatesR5De75A = yde.this.m5401convertToContainerCoordinatesR5De75A(ri8Var, j);
            long jM5401convertToContainerCoordinatesR5De75A2 = yde.this.m5401convertToContainerCoordinatesR5De75A(ri8Var, j2);
            yde.this.setInTouchMode(z);
            return Boolean.valueOf(yde.this.m5416updateSelectionqNKwrvQ$foundation_release(kib.m2888boximpl(jM5401convertToContainerCoordinatesR5De75A), jM5401convertToContainerCoordinatesR5De75A2, z2, ldeVar));
        }
    }

    public static final class e extends ah8 implements dm6<u1h> {
        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            yde.this.setShowToolbar$foundation_release(true);
            yde.this.setDraggingHandle(null);
            yde.this.m5403setCurrentDragPosition_kEHs6E(null);
        }
    }

    public static final class f extends ah8 implements gm6<Long, u1h> {
        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            if (yde.this.a.getSubselections().contains(j)) {
                yde.this.onRelease();
                yde.this.setSelection(null);
            }
        }
    }

    public static final class g extends ah8 implements gm6<Long, u1h> {
        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            fde.a end;
            fde.a start;
            fde selection = yde.this.getSelection();
            if (selection != null && (start = selection.getStart()) != null && j == start.getSelectableId()) {
                yde.this.m5407setStartHandlePosition_kEHs6E(null);
            }
            fde selection2 = yde.this.getSelection();
            if (selection2 != null && (end = selection2.getEnd()) != null && j == end.getSelectableId()) {
                yde.this.m5406setEndHandlePosition_kEHs6E(null);
            }
            if (yde.this.a.getSubselections().contains(j)) {
                yde.this.updateSelectionToolbar();
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionManager$detectNonConsumingTap$2", f = "SelectionManager.kt", i = {}, l = {739}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<kib, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(gm6<? super kib, u1h> gm6Var, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            h hVar = new h(this.c, uy2Var);
            hVar.b = obj;
            return hVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ll0 ll0Var = (ll0) this.b;
                this.a = 1;
                obj = exf.waitForUpOrCancellation$default(ll0Var, null, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            okc okcVar = (okc) obj;
            if (okcVar != null) {
                this.c.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
            }
            return u1h.a;
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n1#1,328:1\n866#2:329\n*E\n"})
    public static final class i<T> implements Comparator {
        public final /* synthetic */ bpa a;

        public i(bpa bpaVar) {
            this.a = bpaVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(this.a.get(((Number) t).longValue())), Integer.valueOf(this.a.get(((Number) t2).longValue())));
        }
    }

    public static final class j implements x1g {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ yde b;

        public j(boolean z, yde ydeVar) {
            this.a = z;
            this.b = ydeVar;
        }

        private final void done() {
            this.b.setShowToolbar$foundation_release(true);
            this.b.setDraggingHandle(null);
            this.b.m5403setCurrentDragPosition_kEHs6E(null);
        }

        @Override // defpackage.x1g
        public void onCancel() {
            done();
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo2554onDownk4lQ0M(long j) {
            ri8 layoutCoordinates;
            kib kibVarM5414getStartHandlePosition_m7T9E = this.a ? this.b.m5414getStartHandlePosition_m7T9E() : this.b.m5413getEndHandlePosition_m7T9E();
            if (kibVarM5414getStartHandlePosition_m7T9E != null) {
                kibVarM5414getStartHandlePosition_m7T9E.m2909unboximpl();
                fde selection = this.b.getSelection();
                if (selection == null) {
                    return;
                }
                bde anchorSelectable$foundation_release = this.b.getAnchorSelectable$foundation_release(this.a ? selection.getStart() : selection.getEnd());
                if (anchorSelectable$foundation_release == null || (layoutCoordinates = anchorSelectable$foundation_release.getLayoutCoordinates()) == null) {
                    return;
                }
                long jMo880getHandlePositiondBAh8RU = anchorSelectable$foundation_release.mo880getHandlePositiondBAh8RU(selection, this.a);
                if (oib.m3588isUnspecifiedk4lQ0M(jMo880getHandlePositiondBAh8RU)) {
                    return;
                }
                long jM4489getAdjustedCoordinatesk4lQ0M = tde.m4489getAdjustedCoordinatesk4lQ0M(jMo880getHandlePositiondBAh8RU);
                yde ydeVar = this.b;
                ydeVar.m5403setCurrentDragPosition_kEHs6E(kib.m2888boximpl(ydeVar.requireContainerCoordinates$foundation_release().mo1627localPositionOfR5De75A(layoutCoordinates, jM4489getAdjustedCoordinatesk4lQ0M)));
                this.b.setDraggingHandle(this.a ? s17.SelectionStart : s17.SelectionEnd);
                this.b.setShowToolbar$foundation_release(false);
            }
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo2555onDragk4lQ0M(long j) {
            if (this.b.getDraggingHandle() == null) {
                return;
            }
            yde ydeVar = this.b;
            ydeVar.m5405setDragTotalDistancek4lQ0M(kib.m2904plusMKHz9U(ydeVar.m5412getDragTotalDistanceF1C5BW0$foundation_release(), j));
            long jM2904plusMKHz9U = kib.m2904plusMKHz9U(this.b.m5411getDragBeginPositionF1C5BW0$foundation_release(), this.b.m5412getDragTotalDistanceF1C5BW0$foundation_release());
            if (this.b.m5416updateSelectionqNKwrvQ$foundation_release(kib.m2888boximpl(jM2904plusMKHz9U), this.b.m5411getDragBeginPositionF1C5BW0$foundation_release(), this.a, lde.a.getCharacterWithWordAccelerate())) {
                this.b.m5404setDragBeginPositionk4lQ0M(jM2904plusMKHz9U);
                this.b.m5405setDragTotalDistancek4lQ0M(kib.b.m2915getZeroF1C5BW0());
            }
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo2556onStartk4lQ0M(long j) {
            if (this.b.getDraggingHandle() == null) {
                return;
            }
            fde selection = this.b.getSelection();
            t08.checkNotNull(selection);
            bde bdeVar = this.b.a.getSelectableMap$foundation_release().get((this.a ? selection.getStart() : selection.getEnd()).getSelectableId());
            if (bdeVar == null) {
                throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
            }
            bde bdeVar2 = bdeVar;
            ri8 layoutCoordinates = bdeVar2.getLayoutCoordinates();
            if (layoutCoordinates == null) {
                throw new IllegalStateException("Current selectable should have layout coordinates.");
            }
            long jMo880getHandlePositiondBAh8RU = bdeVar2.mo880getHandlePositiondBAh8RU(selection, this.a);
            if (oib.m3588isUnspecifiedk4lQ0M(jMo880getHandlePositiondBAh8RU)) {
                return;
            }
            long jM4489getAdjustedCoordinatesk4lQ0M = tde.m4489getAdjustedCoordinatesk4lQ0M(jMo880getHandlePositiondBAh8RU);
            yde ydeVar = this.b;
            ydeVar.m5404setDragBeginPositionk4lQ0M(ydeVar.requireContainerCoordinates$foundation_release().mo1627localPositionOfR5De75A(layoutCoordinates, jM4489getAdjustedCoordinatesk4lQ0M));
            this.b.m5405setDragTotalDistancek4lQ0M(kib.b.m2915getZeroF1C5BW0());
        }

        @Override // defpackage.x1g
        public void onStop() {
            done();
        }

        @Override // defpackage.x1g
        public void onUp() {
            done();
        }
    }

    public static final class k extends ah8 implements dm6<u1h> {
        public k() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            yde.this.onRelease();
        }
    }

    public static final class l extends ah8 implements gm6<ri8, u1h> {
        public l() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ri8 ri8Var) {
            invoke2(ri8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ri8 ri8Var) {
            yde.this.setContainerLayoutCoordinates(ri8Var);
        }
    }

    public static final class m extends ah8 implements gm6<qb6, u1h> {
        public m() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qb6 qb6Var) {
            invoke2(qb6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qb6 qb6Var) {
            if (!qb6Var.isFocused() && yde.this.getHasFocus()) {
                yde.this.onRelease();
            }
            yde.this.setHasFocus(qb6Var.isFocused());
        }
    }

    public static final class n extends ah8 implements gm6<Boolean, u1h> {
        public n() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return u1h.a;
        }

        public final void invoke(boolean z) {
            yde.this.setInTouchMode(z);
        }
    }

    public static final class o extends ah8 implements gm6<sd8, Boolean> {
        public o() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
            return m5419invokeZmokQxo(sd8Var.m4330unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m5419invokeZmokQxo(@dza KeyEvent keyEvent) {
            boolean z;
            if (aee.m116isCopyKeyEventZmokQxo(keyEvent)) {
                yde.this.copy$foundation_release();
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1", f = "SelectionManager.kt", i = {}, l = {746}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ dm6<u1h> d;

        public static final class a extends ah8 implements gm6<kib, u1h> {
            public final /* synthetic */ dm6<u1h> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(dm6<u1h> dm6Var) {
                super(1);
                this.a = dm6Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
                m5420invokek4lQ0M(kibVar.m2909unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m5420invokek4lQ0M(long j) {
                this.a.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(dm6<u1h> dm6Var, uy2<? super p> uy2Var) {
            super(2, uy2Var);
            this.d = dm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            p pVar = yde.this.new p(this.d, uy2Var);
            pVar.b = obj;
            return pVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((p) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                yde ydeVar = yde.this;
                a aVar = new a(this.d);
                this.a = 1;
                if (ydeVar.detectNonConsumingTap(zkcVar, aVar, this) == coroutine_suspended) {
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

    public static final class q extends ah8 implements gm6<fde, u1h> {
        public q() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(fde fdeVar) {
            invoke2(fdeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b fde fdeVar) {
            yde.this.setSelection(fdeVar);
        }
    }

    public static final class r extends ah8 implements gm6<fde, u1h> {
        public final /* synthetic */ gm6<fde, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(gm6<? super fde, u1h> gm6Var) {
            super(1);
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(fde fdeVar) {
            invoke2(fdeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b fde fdeVar) {
            yde.this.setSelection(fdeVar);
            this.b.invoke(fdeVar);
        }
    }

    public /* synthetic */ class s extends eo6 implements dm6<u1h> {
        public s(Object obj) {
            super(0, obj, yde.class, "toolbarCopy", "toolbarCopy()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((yde) this.receiver).toolbarCopy();
        }
    }

    public /* synthetic */ class t extends eo6 implements dm6<u1h> {
        public t(Object obj) {
            super(0, obj, yde.class, "selectAll", "selectAll$foundation_release()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((yde) this.receiver).selectAll$foundation_release();
        }
    }

    public yde(@dza eee eeeVar) {
        this.a = eeeVar;
        kib.a aVar = kib.b;
        this.l = o7f.mutableStateOf$default(kib.m2888boximpl(aVar.m2915getZeroF1C5BW0()), null, 2, null);
        this.m = o7f.mutableStateOf$default(kib.m2888boximpl(aVar.m2915getZeroF1C5BW0()), null, 2, null);
        this.n = o7f.mutableStateOf$default(null, null, 2, null);
        this.o = o7f.mutableStateOf$default(null, null, 2, null);
        this.p = o7f.mutableStateOf$default(null, null, 2, null);
        this.q = o7f.mutableStateOf$default(null, null, 2, null);
        eeeVar.setOnPositionChangeCallback$foundation_release(new a());
        eeeVar.setOnSelectionUpdateStartCallback$foundation_release(new b());
        eeeVar.setOnSelectionUpdateSelectAll$foundation_release(new c());
        eeeVar.setOnSelectionUpdateCallback$foundation_release(new d());
        eeeVar.setOnSelectionUpdateEndCallback$foundation_release(new e());
        eeeVar.setOnSelectableChangeCallback$foundation_release(new f());
        eeeVar.setAfterSelectableUnsubscribe$foundation_release(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: convertToContainerCoordinates-R5De75A, reason: not valid java name */
    public final long m5401convertToContainerCoordinatesR5De75A(ri8 ri8Var, long j2) {
        ri8 ri8Var2 = this.k;
        return (ri8Var2 == null || !ri8Var2.isAttached()) ? kib.b.m2914getUnspecifiedF1C5BW0() : requireContainerCoordinates$foundation_release().mo1627localPositionOfR5De75A(ri8Var, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object detectNonConsumingTap(zkc zkcVar, gm6<? super kib, u1h> gm6Var, uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new h(gm6Var, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    private final ocd getContentRect() {
        ri8 ri8Var;
        if (getSelection() == null || (ri8Var = this.k) == null || !ri8Var.isAttached()) {
            return null;
        }
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        ArrayList arrayList = new ArrayList(listSort.size());
        int size = listSort.size();
        for (int i2 = 0; i2 < size; i2++) {
            bde bdeVar = listSort.get(i2);
            fde fdeVar = this.a.getSubselections().get(bdeVar.getSelectableId());
            zvb zvbVar = fdeVar != null ? rtg.to(bdeVar, fdeVar) : null;
            if (zvbVar != null) {
                arrayList.add(zvbVar);
            }
        }
        List listFirstAndLast = zde.firstAndLast(arrayList);
        if (listFirstAndLast.isEmpty()) {
            return null;
        }
        ocd selectedRegionRect = zde.getSelectedRegionRect(listFirstAndLast, ri8Var);
        if (t08.areEqual(selectedRegionRect, zde.a)) {
            return null;
        }
        ocd ocdVarIntersect = zde.visibleBounds(ri8Var).intersect(selectedRegionRect);
        if (ocdVarIntersect.getWidth() < 0.0f || ocdVarIntersect.getHeight() < 0.0f) {
            return null;
        }
        ocd ocdVarM3564translatek4lQ0M = ocdVarIntersect.m3564translatek4lQ0M(si8.positionInRoot(ri8Var));
        return ocd.copy$default(ocdVarM3564translatek4lQ0M, 0.0f, 0.0f, 0.0f, ocdVarM3564translatek4lQ0M.getBottom() + (tde.getHandleHeight() * 4), 7, null);
    }

    @mkh
    public static /* synthetic */ void getPreviousSelectionLayout$foundation_release$annotations() {
    }

    /* JADX INFO: renamed from: getSelectionLayout-Wko1d7g, reason: not valid java name */
    private final ude m5402getSelectionLayoutWko1d7g(long j2, long j3, boolean z) {
        ri8 ri8VarRequireContainerCoordinates$foundation_release = requireContainerCoordinates$foundation_release();
        List<bde> listSort = this.a.sort(ri8VarRequireContainerCoordinates$foundation_release);
        bpa bpaVarMutableLongIntMapOf = w79.mutableLongIntMapOf();
        int size = listSort.size();
        for (int i2 = 0; i2 < size; i2++) {
            bpaVarMutableLongIntMapOf.set(listSort.get(i2).getSelectableId(), i2);
        }
        vde vdeVar = new vde(j2, j3, ri8VarRequireContainerCoordinates$foundation_release, z, oib.m3588isUnspecifiedk4lQ0M(j3) ? null : getSelection(), new i(bpaVarMutableLongIntMapOf), null);
        int size2 = listSort.size();
        for (int i3 = 0; i3 < size2; i3++) {
            listSort.get(i3).appendSelectableInfoToBuilder(vdeVar);
        }
        return vdeVar.build();
    }

    private final boolean getShouldShowMagnifier() {
        return (getDraggingHandle() == null || !isInTouchMode() || isTriviallyCollapsedSelection$foundation_release()) ? false : true;
    }

    private final androidx.compose.ui.e onClearSelectionRequested(androidx.compose.ui.e eVar, dm6<u1h> dm6Var) {
        return getHasFocus() ? zrf.pointerInput(eVar, u1h.a, new p(dm6Var, null)) : eVar;
    }

    private final void selectionChanged(ude udeVar, fde fdeVar) {
        d47 d47Var;
        if (shouldPerformHaptics$foundation_release() && (d47Var = this.e) != null) {
            d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
        }
        this.a.setSubselections(udeVar.createSubSelections(fdeVar));
        this.d.invoke(fdeVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public final void m5403setCurrentDragPosition_kEHs6E(kib kibVar) {
        this.q.setValue(kibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setDragBeginPosition-k-4lQ0M, reason: not valid java name */
    public final void m5404setDragBeginPositionk4lQ0M(long j2) {
        this.l.setValue(kib.m2888boximpl(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setDragTotalDistance-k-4lQ0M, reason: not valid java name */
    public final void m5405setDragTotalDistancek4lQ0M(long j2) {
        this.m.setValue(kib.m2888boximpl(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingHandle(s17 s17Var) {
        this.p.setValue(s17Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setEndHandlePosition-_kEHs6E, reason: not valid java name */
    public final void m5406setEndHandlePosition_kEHs6E(kib kibVar) {
        this.o.setValue(kibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setStartHandlePosition-_kEHs6E, reason: not valid java name */
    public final void m5407setStartHandlePosition_kEHs6E(kib kibVar) {
        this.n.setValue(kibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startSelection-9KIMszo, reason: not valid java name */
    public final void m5408startSelection9KIMszo(long j2, boolean z, lde ldeVar) {
        this.r = null;
        m5415updateSelectionjyLRC_s$foundation_release(j2, kib.b.m2914getUnspecifiedF1C5BW0(), z, ldeVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toolbarCopy() {
        copy$foundation_release();
        onRelease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    public final void updateHandleOffsets() {
        kib kibVarM2888boximpl;
        fde.a end;
        fde.a start;
        fde selection = getSelection();
        ri8 ri8Var = this.k;
        kib kibVar = null;
        bde anchorSelectable$foundation_release = (selection == null || (start = selection.getStart()) == null) ? null : getAnchorSelectable$foundation_release(start);
        bde anchorSelectable$foundation_release2 = (selection == null || (end = selection.getEnd()) == null) ? null : getAnchorSelectable$foundation_release(end);
        ri8 layoutCoordinates = anchorSelectable$foundation_release != null ? anchorSelectable$foundation_release.getLayoutCoordinates() : null;
        ri8 layoutCoordinates2 = anchorSelectable$foundation_release2 != null ? anchorSelectable$foundation_release2.getLayoutCoordinates() : null;
        if (selection == null || ri8Var == null || !ri8Var.isAttached() || (layoutCoordinates == null && layoutCoordinates2 == null)) {
            m5407setStartHandlePosition_kEHs6E(null);
            m5406setEndHandlePosition_kEHs6E(null);
            return;
        }
        ocd ocdVarVisibleBounds = zde.visibleBounds(ri8Var);
        if (layoutCoordinates != null) {
            long jMo880getHandlePositiondBAh8RU = anchorSelectable$foundation_release.mo880getHandlePositiondBAh8RU(selection, true);
            if (oib.m3588isUnspecifiedk4lQ0M(jMo880getHandlePositiondBAh8RU)) {
                kibVarM2888boximpl = null;
            } else {
                kibVarM2888boximpl = kib.m2888boximpl(ri8Var.mo1627localPositionOfR5De75A(layoutCoordinates, jMo880getHandlePositiondBAh8RU));
                long jM2909unboximpl = kibVarM2888boximpl.m2909unboximpl();
                if (getDraggingHandle() != s17.SelectionStart && !zde.m5610containsInclusiveUv8p0NA(ocdVarVisibleBounds, jM2909unboximpl)) {
                    kibVarM2888boximpl = null;
                }
            }
        } else {
            kibVarM2888boximpl = null;
        }
        m5407setStartHandlePosition_kEHs6E(kibVarM2888boximpl);
        if (layoutCoordinates2 != null) {
            long jMo880getHandlePositiondBAh8RU2 = anchorSelectable$foundation_release2.mo880getHandlePositiondBAh8RU(selection, false);
            if (!oib.m3588isUnspecifiedk4lQ0M(jMo880getHandlePositiondBAh8RU2)) {
                kib kibVarM2888boximpl2 = kib.m2888boximpl(ri8Var.mo1627localPositionOfR5De75A(layoutCoordinates2, jMo880getHandlePositiondBAh8RU2));
                long jM2909unboximpl2 = kibVarM2888boximpl2.m2909unboximpl();
                if (getDraggingHandle() == s17.SelectionEnd || zde.m5610containsInclusiveUv8p0NA(ocdVarVisibleBounds, jM2909unboximpl2)) {
                    kibVar = kibVarM2888boximpl2;
                }
            }
        }
        m5406setEndHandlePosition_kEHs6E(kibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelectionToolbar() {
        u6g u6gVar;
        if (getHasFocus() && (u6gVar = this.g) != null) {
            if (!this.s || !isInTouchMode()) {
                if (u6gVar.getStatus() == x6g.Shown) {
                    u6gVar.hide();
                }
            } else {
                ocd contentRect = getContentRect();
                if (contentRect == null) {
                    return;
                }
                u6g.showMenu$default(u6gVar, contentRect, isNonEmptySelection$foundation_release() ? new s(this) : null, null, null, isEntireContainerSelected$foundation_release() ? null : new t(this), 12, null);
            }
        }
    }

    /* JADX INFO: renamed from: contextMenuOpenAdjustment-k-4lQ0M, reason: not valid java name */
    public final void m5409contextMenuOpenAdjustmentk4lQ0M(long j2) {
        fde selection = getSelection();
        if (selection != null ? e6g.m1547getCollapsedimpl(selection.m1791toTextRanged9O1mEE()) : true) {
            m5408startSelection9KIMszo(j2, true, lde.a.getWord());
        }
    }

    public final void copy$foundation_release() {
        p22 p22Var;
        iz selectedText$foundation_release = getSelectedText$foundation_release();
        if (selectedText$foundation_release != null) {
            if (selectedText$foundation_release.length() <= 0) {
                selectedText$foundation_release = null;
            }
            if (selectedText$foundation_release == null || (p22Var = this.f) == null) {
                return;
            }
            p22Var.setText(selectedText$foundation_release);
        }
    }

    @k1b
    public final bde getAnchorSelectable$foundation_release(@dza fde.a aVar) {
        return this.a.getSelectableMap$foundation_release().get(aVar.getSelectableId());
    }

    @k1b
    public final p22 getClipboardManager() {
        return this.f;
    }

    @k1b
    public final ri8 getContainerLayoutCoordinates() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final kib m5410getCurrentDragPosition_m7T9E() {
        return (kib) this.q.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getDragBeginPosition-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m5411getDragBeginPositionF1C5BW0$foundation_release() {
        return ((kib) this.l.getValue()).m2909unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getDragTotalDistance-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m5412getDragTotalDistanceF1C5BW0$foundation_release() {
        return ((kib) this.m.getValue()).m2909unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final s17 getDraggingHandle() {
        return (s17) this.p.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getEndHandlePosition-_m7T9-E, reason: not valid java name */
    public final kib m5413getEndHandlePosition_m7T9E() {
        return (kib) this.o.getValue();
    }

    @dza
    public final androidx.compose.ui.focus.l getFocusRequester() {
        return this.h;
    }

    @k1b
    public final d47 getHapticFeedBack() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getHasFocus() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @dza
    public final androidx.compose.ui.e getModifier() {
        androidx.compose.ui.e eVarSelectionMagnifier = androidx.compose.ui.e.m0;
        androidx.compose.ui.e eVarOnKeyEvent = androidx.compose.ui.input.key.a.onKeyEvent(qde.updateSelectionTouchMode(FocusableKt.focusable$default(androidx.compose.ui.focus.b.onFocusChanged(androidx.compose.ui.focus.m.focusRequester(androidx.compose.ui.layout.p.onGloballyPositioned(onClearSelectionRequested(eVarSelectionMagnifier, new k()), new l()), this.h), new m()), false, null, 3, null), new n()), new o());
        if (getShouldShowMagnifier()) {
            eVarSelectionMagnifier = aee.selectionMagnifier(eVarSelectionMagnifier, this);
        }
        return eVarOnKeyEvent.then(eVarSelectionMagnifier);
    }

    @dza
    public final gm6<fde, u1h> getOnSelectionChange() {
        return this.d;
    }

    @k1b
    public final ude getPreviousSelectionLayout$foundation_release() {
        return this.r;
    }

    @k1b
    public final iz getSelectedText$foundation_release() {
        if (getSelection() == null || this.a.getSubselections().isEmpty()) {
            return null;
        }
        iz.a aVar = new iz.a(0, 1, null);
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        int size = listSort.size();
        for (int i2 = 0; i2 < size; i2++) {
            bde bdeVar = listSort.get(i2);
            fde fdeVar = this.a.getSubselections().get(bdeVar.getSelectableId());
            if (fdeVar != null) {
                iz text = bdeVar.getText();
                aVar.append(fdeVar.getHandlesCrossed() ? text.subSequence(fdeVar.getEnd().getOffset(), fdeVar.getStart().getOffset()) : text.subSequence(fdeVar.getStart().getOffset(), fdeVar.getEnd().getOffset()));
            }
        }
        return aVar.toAnnotatedString();
    }

    @k1b
    public final fde getSelection() {
        return this.b.getValue();
    }

    public final boolean getShowToolbar$foundation_release() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getStartHandlePosition-_m7T9-E, reason: not valid java name */
    public final kib m5414getStartHandlePosition_m7T9E() {
        return (kib) this.n.getValue();
    }

    @k1b
    public final u6g getTextToolbar() {
        return this.g;
    }

    @dza
    public final x1g handleDragObserver(boolean z) {
        return new j(z, this);
    }

    public final boolean isEntireContainerSelected$foundation_release() {
        fde fdeVar;
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        if (listSort.isEmpty()) {
            return true;
        }
        int size = listSort.size();
        for (int i2 = 0; i2 < size; i2++) {
            bde bdeVar = listSort.get(i2);
            iz text = bdeVar.getText();
            if (text.length() != 0 && ((fdeVar = this.a.getSubselections().get(bdeVar.getSelectableId())) == null || Math.abs(fdeVar.getStart().getOffset() - fdeVar.getEnd().getOffset()) != text.length())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isInTouchMode() {
        return this.c.getValue().booleanValue();
    }

    public final boolean isNonEmptySelection$foundation_release() {
        fde selection = getSelection();
        if (selection == null || t08.areEqual(selection.getStart(), selection.getEnd())) {
            return false;
        }
        if (selection.getStart().getSelectableId() == selection.getEnd().getSelectableId()) {
            return true;
        }
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        int size = listSort.size();
        for (int i2 = 0; i2 < size; i2++) {
            fde fdeVar = this.a.getSubselections().get(listSort.get(i2).getSelectableId());
            if (fdeVar != null && fdeVar.getStart().getOffset() != fdeVar.getEnd().getOffset()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTriviallyCollapsedSelection$foundation_release() {
        fde selection = getSelection();
        if (selection == null) {
            return true;
        }
        return t08.areEqual(selection.getStart(), selection.getEnd());
    }

    public final void onRelease() {
        d47 d47Var;
        this.a.setSubselections(g89.emptyLongObjectMap());
        setShowToolbar$foundation_release(false);
        if (getSelection() != null) {
            this.d.invoke(null);
            if (!isInTouchMode() || (d47Var = this.e) == null) {
                return;
            }
            d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
        }
    }

    @dza
    public final ri8 requireContainerCoordinates$foundation_release() {
        ri8 ri8Var = this.k;
        if (ri8Var == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (ri8Var.isAttached()) {
            return ri8Var;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    public final void selectAll$foundation_release() {
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        if (listSort.isEmpty()) {
            return;
        }
        epa epaVarMutableLongObjectMapOf = g89.mutableLongObjectMapOf();
        int size = listSort.size();
        fde fdeVar = null;
        fde fdeVar2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            bde bdeVar = listSort.get(i2);
            fde selectAllSelection = bdeVar.getSelectAllSelection();
            if (selectAllSelection != null) {
                if (fdeVar == null) {
                    fdeVar = selectAllSelection;
                }
                epaVarMutableLongObjectMapOf.put(bdeVar.getSelectableId(), selectAllSelection);
                fdeVar2 = selectAllSelection;
            }
        }
        if (epaVarMutableLongObjectMapOf.isEmpty()) {
            return;
        }
        if (fdeVar != fdeVar2) {
            t08.checkNotNull(fdeVar);
            fde.a start = fdeVar.getStart();
            t08.checkNotNull(fdeVar2);
            fdeVar = new fde(start, fdeVar2.getEnd(), false);
        }
        this.a.setSubselections(epaVarMutableLongObjectMapOf);
        this.d.invoke(fdeVar);
        this.r = null;
    }

    @dza
    public final zvb<fde, f89<fde>> selectAllInSelectable$foundation_release(long j2, @k1b fde fdeVar) {
        d47 d47Var;
        epa epaVarMutableLongObjectMapOf = g89.mutableLongObjectMapOf();
        List<bde> listSort = this.a.sort(requireContainerCoordinates$foundation_release());
        int size = listSort.size();
        fde fdeVarMerge = null;
        for (int i2 = 0; i2 < size; i2++) {
            bde bdeVar = listSort.get(i2);
            fde selectAllSelection = bdeVar.getSelectableId() == j2 ? bdeVar.getSelectAllSelection() : null;
            if (selectAllSelection != null) {
                epaVarMutableLongObjectMapOf.set(bdeVar.getSelectableId(), selectAllSelection);
            }
            fdeVarMerge = zde.merge(fdeVarMerge, selectAllSelection);
        }
        if (isInTouchMode() && !t08.areEqual(fdeVarMerge, fdeVar) && (d47Var = this.e) != null) {
            d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
        }
        return new zvb<>(fdeVarMerge, epaVarMutableLongObjectMapOf);
    }

    public final void setClipboardManager(@k1b p22 p22Var) {
        this.f = p22Var;
    }

    public final void setContainerLayoutCoordinates(@k1b ri8 ri8Var) {
        this.k = ri8Var;
        if (!getHasFocus() || getSelection() == null) {
            return;
        }
        kib kibVarM2888boximpl = ri8Var != null ? kib.m2888boximpl(si8.positionInWindow(ri8Var)) : null;
        if (t08.areEqual(this.j, kibVarM2888boximpl)) {
            return;
        }
        this.j = kibVarM2888boximpl;
        updateHandleOffsets();
        updateSelectionToolbar();
    }

    public final void setFocusRequester(@dza androidx.compose.ui.focus.l lVar) {
        this.h = lVar;
    }

    public final void setHapticFeedBack(@k1b d47 d47Var) {
        this.e = d47Var;
    }

    public final void setHasFocus(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void setInTouchMode(boolean z) {
        if (this.c.getValue().booleanValue() != z) {
            this.c.setValue(Boolean.valueOf(z));
            updateSelectionToolbar();
        }
    }

    public final void setOnSelectionChange(@dza gm6<? super fde, u1h> gm6Var) {
        this.d = new r(gm6Var);
    }

    public final void setPreviousSelectionLayout$foundation_release(@k1b ude udeVar) {
        this.r = udeVar;
    }

    public final void setSelection(@k1b fde fdeVar) {
        this.b.setValue(fdeVar);
        if (fdeVar != null) {
            updateHandleOffsets();
        }
    }

    public final void setShowToolbar$foundation_release(boolean z) {
        this.s = z;
        updateSelectionToolbar();
    }

    public final void setTextToolbar(@k1b u6g u6gVar) {
        this.g = u6gVar;
    }

    @mkh
    public final boolean shouldPerformHaptics$foundation_release() {
        if (!isInTouchMode()) {
            return false;
        }
        List<bde> selectables$foundation_release = this.a.getSelectables$foundation_release();
        int size = selectables$foundation_release.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (selectables$foundation_release.get(i2).getText().length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: updateSelection-jyLRC_s$foundation_release, reason: not valid java name */
    public final boolean m5415updateSelectionjyLRC_s$foundation_release(long j2, long j3, boolean z, @dza lde ldeVar) {
        setDraggingHandle(z ? s17.SelectionStart : s17.SelectionEnd);
        m5403setCurrentDragPosition_kEHs6E(kib.m2888boximpl(j2));
        ude udeVarM5402getSelectionLayoutWko1d7g = m5402getSelectionLayoutWko1d7g(j2, j3, z);
        if (!udeVarM5402getSelectionLayoutWko1d7g.shouldRecomputeSelection(this.r)) {
            return false;
        }
        fde fdeVarAdjust = ldeVar.adjust(udeVarM5402getSelectionLayoutWko1d7g);
        if (!t08.areEqual(fdeVarAdjust, getSelection())) {
            selectionChanged(udeVarM5402getSelectionLayoutWko1d7g, fdeVarAdjust);
        }
        this.r = udeVarM5402getSelectionLayoutWko1d7g;
        return true;
    }

    /* JADX INFO: renamed from: updateSelection-qNKwrvQ$foundation_release, reason: not valid java name */
    public final boolean m5416updateSelectionqNKwrvQ$foundation_release(@k1b kib kibVar, long j2, boolean z, @dza lde ldeVar) {
        if (kibVar == null) {
            return false;
        }
        return m5415updateSelectionjyLRC_s$foundation_release(kibVar.m2909unboximpl(), j2, z, ldeVar);
    }
}
