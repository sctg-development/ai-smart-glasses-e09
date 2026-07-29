package defpackage;

import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.y;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,378:1\n148#2:379\n488#3:380\n487#3,4:381\n491#3,2:388\n495#3:394\n1223#4,3:385\n1226#4,3:391\n1223#4,6:397\n487#5:390\n77#6:395\n77#6:396\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n*L\n63#1:379\n83#1:380\n83#1:381,4\n83#1:388,2\n83#1:394\n83#1:385,3\n83#1:391,3\n162#1:397,6\n83#1:390\n84#1:395\n114#1:396\n*E\n"})
public final class jl8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ c.m F;
        public final /* synthetic */ c.e H;
        public final /* synthetic */ gm6<vl8, u1h> L;
        public final /* synthetic */ int M;
        public final /* synthetic */ int N;
        public final /* synthetic */ int Q;
        public final /* synthetic */ e a;
        public final /* synthetic */ fm8 b;
        public final /* synthetic */ am8 c;
        public final /* synthetic */ cub d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(e eVar, fm8 fm8Var, am8 am8Var, cub cubVar, boolean z, boolean z2, cs5 cs5Var, boolean z3, c.m mVar, c.e eVar2, gm6<? super vl8, u1h> gm6Var, int i, int i2, int i3) {
            super(2);
            this.a = eVar;
            this.b = fm8Var;
            this.c = am8Var;
            this.d = cubVar;
            this.e = z;
            this.f = z2;
            this.m = cs5Var;
            this.C = z3;
            this.F = mVar;
            this.H = eVar2;
            this.L = gm6Var;
            this.M = i;
            this.N = i2;
            this.Q = i3;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            jl8.LazyGrid(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, jm2Var, oad.updateChangedFlags(this.M | 1), oad.updateChangedFlags(this.N), this.Q);
        }
    }

    @p9f({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,378:1\n602#2,8:379\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n*L\n319#1:379,8\n*E\n"})
    public static final class b extends ah8 implements wm6<en8, ku2, ml8> {
        public final /* synthetic */ androidx.compose.foundation.layout.c.e C;
        public final /* synthetic */ r13 F;
        public final /* synthetic */ ex6 H;
        public final /* synthetic */ fm8 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ dm6<dl8> e;
        public final /* synthetic */ am8 f;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m m;

        public static final class a extends ah8 implements an6<Integer, Integer, gm6<? super t.a, ? extends u1h>, jy9> {
            public final /* synthetic */ en8 a;
            public final /* synthetic */ long b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(en8 en8Var, long j, int i, int i2) {
                super(3);
                this.a = en8Var;
                this.b = j;
                this.c = i;
                this.d = i2;
            }

            @Override // defpackage.an6
            public /* bridge */ /* synthetic */ jy9 invoke(Integer num, Integer num2, gm6<? super t.a, ? extends u1h> gm6Var) {
                return invoke(num.intValue(), num2.intValue(), (gm6<? super t.a, u1h>) gm6Var);
            }

            @dza
            public final jy9 invoke(int i, int i2, @dza gm6<? super t.a, u1h> gm6Var) {
                return this.a.layout(nu2.m3483constrainWidthK40F9xA(this.b, i + this.c), nu2.m3482constrainHeightK40F9xA(this.b, i2 + this.d), pg9.emptyMap(), gm6Var);
            }
        }

        /* JADX INFO: renamed from: jl8$b$b, reason: collision with other inner class name */
        public static final class C0450b extends pl8 {
            public final /* synthetic */ en8 e;
            public final /* synthetic */ fm8 f;
            public final /* synthetic */ boolean g;
            public final /* synthetic */ boolean h;
            public final /* synthetic */ int i;
            public final /* synthetic */ int j;
            public final /* synthetic */ long k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0450b(dl8 dl8Var, en8 en8Var, int i, fm8 fm8Var, boolean z, boolean z2, int i2, int i3, long j) {
                super(dl8Var, en8Var, i);
                this.e = en8Var;
                this.f = fm8Var;
                this.g = z;
                this.h = z2;
                this.i = i2;
                this.j = i3;
                this.k = j;
            }

            @Override // defpackage.pl8
            @dza
            /* JADX INFO: renamed from: createItem-O3s9Psw, reason: not valid java name */
            public nl8 mo2484createItemO3s9Psw(int i, @dza Object obj, @k1b Object obj2, int i2, int i3, @dza List<? extends t> list, long j, int i4, int i5) {
                return new nl8(i, obj, this.g, i2, i3, this.h, this.e.getLayoutDirection(), this.i, this.j, list, this.k, obj2, this.f.getItemAnimator$foundation_release(), j, i4, i5, null);
            }
        }

        public static final class c extends rl8 {
            public final /* synthetic */ boolean h;
            public final /* synthetic */ zl8 i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z, zl8 zl8Var, int i, int i2, C0450b c0450b, dm8 dm8Var) {
                super(z, zl8Var, i, i2, c0450b, dm8Var);
                this.h = z;
                this.i = zl8Var;
            }

            @Override // defpackage.rl8
            @dza
            public ql8 createLine(int i, @dza nl8[] nl8VarArr, @dza List<vy6> list, int i2) {
                return new ql8(i, nl8VarArr, this.i, list, this.h, i2);
            }
        }

        @p9f({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,378:1\n33#2,6:379\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1\n*L\n307#1:379,6\n*E\n"})
        public static final class d extends ah8 implements gm6<Integer, ArrayList<zvb<? extends Integer, ? extends ku2>>> {
            public final /* synthetic */ dm8 a;
            public final /* synthetic */ c b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(dm8 dm8Var, c cVar) {
                super(1);
                this.a = dm8Var;
                this.b = cVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ ArrayList<zvb<? extends Integer, ? extends ku2>> invoke(Integer num) {
                return invoke(num.intValue());
            }

            @dza
            public final ArrayList<zvb<Integer, ku2>> invoke(int i) {
                dm8.c lineConfiguration = this.a.getLineConfiguration(i);
                int firstItemIndex = lineConfiguration.getFirstItemIndex();
                ArrayList<zvb<Integer, ku2>> arrayList = new ArrayList<>(lineConfiguration.getSpans().size());
                List<vy6> spans = lineConfiguration.getSpans();
                c cVar = this.b;
                int size = spans.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int iM4979getCurrentLineSpanimpl = vy6.m4979getCurrentLineSpanimpl(spans.get(i3).m4982unboximpl());
                    arrayList.add(rtg.to(Integer.valueOf(firstItemIndex), ku2.m2950boximpl(cVar.m4172childConstraintsJhjzzOo$foundation_release(i2, iM4979getCurrentLineSpanimpl))));
                    firstItemIndex++;
                    i2 += iM4979getCurrentLineSpanimpl;
                }
                return arrayList;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(fm8 fm8Var, boolean z, cub cubVar, boolean z2, dm6<? extends dl8> dm6Var, am8 am8Var, androidx.compose.foundation.layout.c.m mVar, androidx.compose.foundation.layout.c.e eVar, r13 r13Var, ex6 ex6Var) {
            super(2);
            this.a = fm8Var;
            this.b = z;
            this.c = cubVar;
            this.d = z2;
            this.e = dm6Var;
            this.f = am8Var;
            this.m = mVar;
            this.C = eVar;
            this.F = r13Var;
            this.H = ex6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ ml8 invoke(en8 en8Var, ku2 ku2Var) {
            return m2483invoke0kLqBqw(en8Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final ml8 m2483invoke0kLqBqw(@dza en8 en8Var, long j) {
            int i;
            float fMo356getSpacingD9Ej5fM;
            long jIntOffset;
            int lineIndexOfItem;
            int firstVisibleItemScrollOffset;
            hdb.m2157attachToScopeimpl(this.a.m1844getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            cw1.m1108checkScrollableContainerConstraintsK40F9xA(j, this.b ? xqb.Vertical : xqb.Horizontal);
            int iMo642roundToPx0680j_4 = this.b ? en8Var.mo642roundToPx0680j_4(this.c.mo1096calculateLeftPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateStartPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_5 = this.b ? en8Var.mo642roundToPx0680j_4(this.c.mo1097calculateRightPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateEndPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_6 = en8Var.mo642roundToPx0680j_4(this.c.mo1098calculateTopPaddingD9Ej5fM());
            int iMo642roundToPx0680j_7 = en8Var.mo642roundToPx0680j_4(this.c.mo1095calculateBottomPaddingD9Ej5fM());
            int i2 = iMo642roundToPx0680j_6 + iMo642roundToPx0680j_7;
            int i3 = iMo642roundToPx0680j_4 + iMo642roundToPx0680j_5;
            boolean z = this.b;
            int i4 = z ? i2 : i3;
            if (z && !this.d) {
                i = iMo642roundToPx0680j_6;
            } else if (z && this.d) {
                i = iMo642roundToPx0680j_7;
            } else {
                i = (z || this.d) ? iMo642roundToPx0680j_5 : iMo642roundToPx0680j_4;
            }
            int i5 = i4 - i;
            long jM3485offsetNN6EwU = nu2.m3485offsetNN6EwU(j, -i3, -i2);
            dl8 dl8VarInvoke = this.e.invoke();
            dm8 spanLayoutProvider = dl8VarInvoke.getSpanLayoutProvider();
            zl8 zl8VarMo185invoke0kLqBqw = this.f.mo185invoke0kLqBqw(en8Var, j);
            int length = zl8VarMo185invoke0kLqBqw.getSizes().length;
            spanLayoutProvider.setSlotsPerLine(length);
            if (this.b) {
                androidx.compose.foundation.layout.c.m mVar = this.m;
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                fMo356getSpacingD9Ej5fM = mVar.mo356getSpacingD9Ej5fM();
            } else {
                androidx.compose.foundation.layout.c.e eVar = this.C;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                }
                fMo356getSpacingD9Ej5fM = eVar.mo356getSpacingD9Ej5fM();
            }
            int iMo642roundToPx0680j_8 = en8Var.mo642roundToPx0680j_4(fMo356getSpacingD9Ej5fM);
            int itemCount = dl8VarInvoke.getItemCount();
            int iM2961getMaxHeightimpl = this.b ? ku2.m2961getMaxHeightimpl(j) - i2 : ku2.m2962getMaxWidthimpl(j) - i3;
            if (!this.d || iM2961getMaxHeightimpl > 0) {
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            } else {
                boolean z2 = this.b;
                if (!z2) {
                    iMo642roundToPx0680j_4 += iM2961getMaxHeightimpl;
                }
                if (z2) {
                    iMo642roundToPx0680j_6 += iM2961getMaxHeightimpl;
                }
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            }
            C0450b c0450b = new C0450b(dl8VarInvoke, en8Var, iMo642roundToPx0680j_8, this.a, this.b, this.d, i, i5, jIntOffset);
            c cVar = new c(this.b, zl8VarMo185invoke0kLqBqw, itemCount, iMo642roundToPx0680j_8, c0450b, spanLayoutProvider);
            d dVar = new d(spanLayoutProvider, cVar);
            j6f.a aVar = j6f.e;
            fm8 fm8Var = this.a;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = fm8Var.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(dl8VarInvoke, fm8Var.getFirstVisibleItemIndex());
                if (iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release < itemCount || itemCount <= 0) {
                    lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release);
                    firstVisibleItemScrollOffset = fm8Var.getFirstVisibleItemScrollOffset();
                } else {
                    lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(itemCount - 1);
                    firstVisibleItemScrollOffset = 0;
                }
                u1h u1hVar = u1h.a;
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                ml8 ml8VarM3106measureLazyGridOZKpZRA = ll8.m3106measureLazyGridOZKpZRA(itemCount, cVar, c0450b, iM2961getMaxHeightimpl, i, i5, iMo642roundToPx0680j_8, lineIndexOfItem, firstVisibleItemScrollOffset, this.a.getScrollToBeConsumed$foundation_release(), jM3485offsetNN6EwU, this.b, this.m, this.C, this.d, en8Var, this.a.getItemAnimator$foundation_release(), length, um8.calculateLazyLayoutPinnedIndices(dl8VarInvoke, this.a.getPinnedItems$foundation_release(), this.a.getBeyondBoundsInfo$foundation_release()), this.F, this.a.m1845getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.H, dVar, new a(en8Var, j, i3, i2));
                fm8.applyMeasureResult$foundation_release$default(this.a, ml8VarM3106measureLazyGridOZKpZRA, false, 2, null);
                return ml8VarM3106measureLazyGridOZKpZRA;
            } catch (Throwable th) {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0122  */
    /* JADX WARN: Code duplicated, block: B:108:0x012a  */
    /* JADX WARN: Code duplicated, block: B:109:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x013c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0142  */
    /* JADX WARN: Code duplicated, block: B:119:0x0144  */
    /* JADX WARN: Code duplicated, block: B:121:0x0148  */
    /* JADX WARN: Code duplicated, block: B:124:0x0154  */
    /* JADX WARN: Code duplicated, block: B:130:0x016d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:139:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:161:0x025a  */
    /* JADX WARN: Code duplicated, block: B:163:0x025e  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:170:0x030e  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x010f  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyGrid(@k1b e eVar, @dza fm8 fm8Var, @dza am8 am8Var, @k1b cub cubVar, boolean z, boolean z2, @k1b cs5 cs5Var, boolean z3, @dza c.m mVar, @dza c.e eVar2, @dza gm6<? super vl8, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2, int i3) {
        e eVar3;
        int i4;
        cub cubVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        e eVar4;
        cub cubVarM420PaddingValues0680j_4;
        boolean z4;
        cs5 cs5VarFlingBehavior;
        int i13;
        Object objRememberedValue;
        xqb xqbVar;
        jm2 jm2Var2;
        e eVar5;
        cub cubVar3;
        cs5 cs5Var2;
        boolean z5;
        i8e i8eVarEndRestartGroup;
        int i14;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-649686062);
        int i15 = i3 & 1;
        if (i15 != 0) {
            i4 = i | 6;
            eVar3 = eVar;
        } else if ((i & 6) == 0) {
            eVar3 = eVar;
            i4 = (jm2VarStartRestartGroup.changed(eVar3) ? 4 : 2) | i;
        } else {
            eVar3 = eVar;
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(fm8Var) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? jm2VarStartRestartGroup.changed(am8Var) : jm2VarStartRestartGroup.changedInstance(am8Var) ? 256 : 128;
        }
        int i16 = i3 & 8;
        if (i16 == 0) {
            if ((i & gu1.l) == 0) {
                cubVar2 = cubVar;
                i4 |= jm2VarStartRestartGroup.changed(cubVar2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(z)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((i3 & 32) != 0) {
                    i4 |= d.c.k;
                } else if ((i & d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i4 |= i7;
                }
                if ((i & 1572864) != 0) {
                    if ((i3 & 64) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) {
                        i14 = 524288;
                    } else {
                        i14 = 1048576;
                    }
                    i4 |= i14;
                }
                if ((i3 & 128) != 0) {
                    if ((i & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 256) != 0) {
                        if ((i & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changed(mVar)) {
                                i9 = 67108864;
                            } else {
                                i9 = 33554432;
                            }
                            i4 |= i9;
                        }
                        if ((i3 & 512) != 0) {
                            if ((i & 805306368) == 0) {
                                if (jm2VarStartRestartGroup.changed(eVar2)) {
                                    i10 = 536870912;
                                } else {
                                    i10 = 268435456;
                                }
                                i4 |= i10;
                            }
                            if ((i3 & 1024) != 0) {
                                i11 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                    i12 = 4;
                                } else {
                                    i12 = 2;
                                }
                                i11 = i2 | i12;
                            } else {
                                i11 = i2;
                            }
                            if ((i4 & 306783379) != 306783378 && (i11 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                z5 = z;
                                eVar5 = eVar3;
                                cubVar3 = cubVar2;
                                jm2Var2 = jm2VarStartRestartGroup;
                                cs5Var2 = cs5Var;
                            } else {
                                jm2VarStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                    if (i15 != 0) {
                                        eVar4 = e.m0;
                                    } else {
                                        eVar4 = eVar3;
                                    }
                                    if (i16 != 0) {
                                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                    } else {
                                        cubVarM420PaddingValues0680j_4 = cubVar2;
                                    }
                                    if (i5 != 0) {
                                        z4 = false;
                                    } else {
                                        z4 = z;
                                    }
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    } else {
                                        cs5VarFlingBehavior = cs5Var;
                                    }
                                    i13 = i4;
                                } else {
                                    jm2VarStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                    }
                                    cs5VarFlingBehavior = cs5Var;
                                    eVar4 = eVar3;
                                    i13 = i4;
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                    z4 = z;
                                }
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                                }
                                int i17 = i13 >> 3;
                                int i18 = i17 & 14;
                                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i18);
                                int i19 = i13 >> 9;
                                on8 on8VarRememberLazyGridSemanticState = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i19 & 112) | i18);
                                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                                if (objRememberedValue == jm2.a.getEmpty()) {
                                    do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                    jm2VarStartRestartGroup.updateRememberedValue(do2Var);
                                    objRememberedValue = do2Var;
                                }
                                int i20 = i13 & 112;
                                int i21 = i13 & 57344;
                                int i22 = i13;
                                boolean z6 = z4;
                                e eVar6 = eVar4;
                                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i19 & 3670016) | (29360128 & i17));
                                if (z2) {
                                    xqbVar = xqb.Vertical;
                                } else {
                                    xqbVar = xqb.Horizontal;
                                }
                                xqb xqbVar2 = xqbVar;
                                jm2Var2 = jm2VarStartRestartGroup;
                                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar6.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda, on8VarRememberLazyGridSemanticState, xqbVar2, z3, z6, jm2VarStartRestartGroup, (i19 & 57344) | ((i22 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i18), fm8Var.getBeyondBoundsInfo$foundation_release(), z6, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar2, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i17 & 7168) | (3670016 & i17)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar2, z3, z6, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i20 | ((i22 >> 12) & 7168) | i21 | (458752 & i17), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy, jm2Var2, 0, 0);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                eVar5 = eVar6;
                                cubVar3 = cubVarM420PaddingValues0680j_4;
                                cs5Var2 = cs5VarFlingBehavior;
                                z5 = z6;
                            }
                            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                            }
                        }
                        i4 |= 805306368;
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i110 = i13 >> 3;
                            int i111 = i110 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda2 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111);
                            int i112 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState2 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i112 & 112) | i111);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var2 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var2);
                                objRememberedValue = do2Var2;
                            }
                            int i23 = i13 & 112;
                            int i24 = i13 & 57344;
                            int i25 = i13;
                            boolean z7 = z4;
                            e eVar7 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy2 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda2, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i112 & 3670016) | (29360128 & i110));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar3 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda2, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar7.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda2, on8VarRememberLazyGridSemanticState2, xqbVar3, z3, z7, jm2VarStartRestartGroup, (i112 & 57344) | ((i25 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111), fm8Var.getBeyondBoundsInfo$foundation_release(), z7, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar3, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i110 & 7168) | (3670016 & i110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar3, z3, z7, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i23 | ((i25 >> 12) & 7168) | i24 | (458752 & i110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy2, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar7;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z7;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i113 = i13 >> 3;
                            int i114 = i113 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda3 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i114);
                            int i115 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState3 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i115 & 112) | i114);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var3 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var3);
                                objRememberedValue = do2Var3;
                            }
                            int i26 = i13 & 112;
                            int i27 = i13 & 57344;
                            int i28 = i13;
                            boolean z8 = z4;
                            e eVar8 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy3 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda3, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i115 & 3670016) | (29360128 & i113));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar4 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda3, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar8.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda3, on8VarRememberLazyGridSemanticState3, xqbVar4, z3, z8, jm2VarStartRestartGroup, (i115 & 57344) | ((i28 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i114), fm8Var.getBeyondBoundsInfo$foundation_release(), z8, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar4, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i113 & 7168) | (3670016 & i113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar4, z3, z8, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i26 | ((i28 >> 12) & 7168) | i27 | (458752 & i113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy3, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar8;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z8;
                        }
                        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                        }
                    }
                    i4 |= 100663296;
                    if ((i3 & 512) != 0) {
                        if ((i & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar2)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i116 = i13 >> 3;
                            int i117 = i116 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda4 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i117);
                            int i118 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState4 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i118 & 112) | i117);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var4 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var4);
                                objRememberedValue = do2Var4;
                            }
                            int i29 = i13 & 112;
                            int i210 = i13 & 57344;
                            int i211 = i13;
                            boolean z9 = z4;
                            e eVar9 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy4 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda4, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i118 & 3670016) | (29360128 & i116));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar5 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda4, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar9.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda4, on8VarRememberLazyGridSemanticState4, xqbVar5, z3, z9, jm2VarStartRestartGroup, (i118 & 57344) | ((i211 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i117), fm8Var.getBeyondBoundsInfo$foundation_release(), z9, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar5, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i116 & 7168) | (3670016 & i116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar5, z3, z9, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i29 | ((i211 >> 12) & 7168) | i210 | (458752 & i116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy4, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar9;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z9;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i119 = i13 >> 3;
                            int i1110 = i119 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda5 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1110);
                            int i1111 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState5 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111 & 112) | i1110);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var5 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var5);
                                objRememberedValue = do2Var5;
                            }
                            int i212 = i13 & 112;
                            int i213 = i13 & 57344;
                            int i214 = i13;
                            boolean z10 = z4;
                            e eVar10 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy5 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda5, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111 & 3670016) | (29360128 & i119));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar6 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda5, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar10.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda5, on8VarRememberLazyGridSemanticState5, xqbVar6, z3, z10, jm2VarStartRestartGroup, (i1111 & 57344) | ((i214 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1110), fm8Var.getBeyondBoundsInfo$foundation_release(), z10, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar6, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i119 & 7168) | (3670016 & i119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar6, z3, z10, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i212 | ((i214 >> 12) & 7168) | i213 | (458752 & i119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy5, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar10;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z10;
                        }
                        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1112 = i13 >> 3;
                        int i1113 = i1112 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda6 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1113);
                        int i1114 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState6 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1114 & 112) | i1113);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var6 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var6);
                            objRememberedValue = do2Var6;
                        }
                        int i215 = i13 & 112;
                        int i216 = i13 & 57344;
                        int i217 = i13;
                        boolean z11 = z4;
                        e eVar11 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy6 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda6, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1114 & 3670016) | (29360128 & i1112));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar7 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda6, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda6, on8VarRememberLazyGridSemanticState6, xqbVar7, z3, z11, jm2VarStartRestartGroup, (i1114 & 57344) | ((i217 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1113), fm8Var.getBeyondBoundsInfo$foundation_release(), z11, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar7, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1112 & 7168) | (3670016 & i1112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar7, z3, z11, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i215 | ((i217 >> 12) & 7168) | i216 | (458752 & i1112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy6, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1115 = i13 >> 3;
                        int i1116 = i1115 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda7 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1116);
                        int i1117 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState7 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1117 & 112) | i1116);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var7 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var7);
                            objRememberedValue = do2Var7;
                        }
                        int i218 = i13 & 112;
                        int i219 = i13 & 57344;
                        int i2110 = i13;
                        boolean z12 = z4;
                        e eVar12 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy7 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda7, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1117 & 3670016) | (29360128 & i1115));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar8 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda7, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar12.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda7, on8VarRememberLazyGridSemanticState7, xqbVar8, z3, z12, jm2VarStartRestartGroup, (i1117 & 57344) | ((i2110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1116), fm8Var.getBeyondBoundsInfo$foundation_release(), z12, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar8, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1115 & 7168) | (3670016 & i1115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar8, z3, z12, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i218 | ((i2110 >> 12) & 7168) | i219 | (458752 & i1115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy7, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar12;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z12;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i3 & 256) != 0) {
                    if ((i & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar2)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i1118 = i13 >> 3;
                            int i1119 = i1118 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda8 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1119);
                            int i11110 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState8 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11110 & 112) | i1119);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var8 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var8);
                                objRememberedValue = do2Var8;
                            }
                            int i2111 = i13 & 112;
                            int i2112 = i13 & 57344;
                            int i2113 = i13;
                            boolean z13 = z4;
                            e eVar13 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy8 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda8, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11110 & 3670016) | (29360128 & i1118));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar9 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda8, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar13.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda8, on8VarRememberLazyGridSemanticState8, xqbVar9, z3, z13, jm2VarStartRestartGroup, (i11110 & 57344) | ((i2113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1119), fm8Var.getBeyondBoundsInfo$foundation_release(), z13, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar9, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1118 & 7168) | (3670016 & i1118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar9, z3, z13, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111 | ((i2113 >> 12) & 7168) | i2112 | (458752 & i1118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy8, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar13;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z13;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i11111 = i13 >> 3;
                            int i11112 = i11111 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda9 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11112);
                            int i11113 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState9 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11113 & 112) | i11112);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var9 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var9);
                                objRememberedValue = do2Var9;
                            }
                            int i2114 = i13 & 112;
                            int i2115 = i13 & 57344;
                            int i2116 = i13;
                            boolean z14 = z4;
                            e eVar14 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy9 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda9, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11113 & 3670016) | (29360128 & i11111));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar10 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda9, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar14.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda9, on8VarRememberLazyGridSemanticState9, xqbVar10, z3, z14, jm2VarStartRestartGroup, (i11113 & 57344) | ((i2116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11112), fm8Var.getBeyondBoundsInfo$foundation_release(), z14, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar10, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111 & 7168) | (3670016 & i11111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar10, z3, z14, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2114 | ((i2116 >> 12) & 7168) | i2115 | (458752 & i11111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy9, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar14;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z14;
                        }
                        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11114 = i13 >> 3;
                        int i11115 = i11114 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda10 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11115);
                        int i11116 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState10 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11116 & 112) | i11115);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var10 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var10);
                            objRememberedValue = do2Var10;
                        }
                        int i2117 = i13 & 112;
                        int i2118 = i13 & 57344;
                        int i2119 = i13;
                        boolean z15 = z4;
                        e eVar15 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy10 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda10, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11116 & 3670016) | (29360128 & i11114));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar11 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda10, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar15.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda10, on8VarRememberLazyGridSemanticState10, xqbVar11, z3, z15, jm2VarStartRestartGroup, (i11116 & 57344) | ((i2119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11115), fm8Var.getBeyondBoundsInfo$foundation_release(), z15, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11114 & 7168) | (3670016 & i11114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11, z3, z15, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2117 | ((i2119 >> 12) & 7168) | i2118 | (458752 & i11114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy10, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar15;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z15;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11117 = i13 >> 3;
                        int i11118 = i11117 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11118);
                        int i11119 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState11 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11119 & 112) | i11118);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var11 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var11);
                            objRememberedValue = do2Var11;
                        }
                        int i21110 = i13 & 112;
                        int i21111 = i13 & 57344;
                        int i21112 = i13;
                        boolean z16 = z4;
                        e eVar16 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11119 & 3670016) | (29360128 & i11117));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar12 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar16.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11, on8VarRememberLazyGridSemanticState11, xqbVar12, z3, z16, jm2VarStartRestartGroup, (i11119 & 57344) | ((i21112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11118), fm8Var.getBeyondBoundsInfo$foundation_release(), z16, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar12, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11117 & 7168) | (3670016 & i11117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar12, z3, z16, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21110 | ((i21112 >> 12) & 7168) | i21111 | (458752 & i11117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar16;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z16;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111110 = i13 >> 3;
                        int i111111 = i111110 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda12 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111);
                        int i111112 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState12 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111112 & 112) | i111111);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var12 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var12);
                            objRememberedValue = do2Var12;
                        }
                        int i21113 = i13 & 112;
                        int i21114 = i13 & 57344;
                        int i21115 = i13;
                        boolean z17 = z4;
                        e eVar17 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy12 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda12, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111112 & 3670016) | (29360128 & i111110));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar13 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda12, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar17.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda12, on8VarRememberLazyGridSemanticState12, xqbVar13, z3, z17, jm2VarStartRestartGroup, (i111112 & 57344) | ((i21115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z17, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar13, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111110 & 7168) | (3670016 & i111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar13, z3, z17, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21113 | ((i21115 >> 12) & 7168) | i21114 | (458752 & i111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy12, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar17;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z17;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111113 = i13 >> 3;
                        int i111114 = i111113 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda13 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111114);
                        int i111115 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState13 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111115 & 112) | i111114);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var13 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var13);
                            objRememberedValue = do2Var13;
                        }
                        int i21116 = i13 & 112;
                        int i21117 = i13 & 57344;
                        int i21118 = i13;
                        boolean z18 = z4;
                        e eVar18 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy13 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda13, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111115 & 3670016) | (29360128 & i111113));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar14 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda13, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar18.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda13, on8VarRememberLazyGridSemanticState13, xqbVar14, z3, z18, jm2VarStartRestartGroup, (i111115 & 57344) | ((i21118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z18, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar14, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111113 & 7168) | (3670016 & i111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar14, z3, z18, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21116 | ((i21118 >> 12) & 7168) | i21117 | (458752 & i111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy13, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar18;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z18;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111116 = i13 >> 3;
                    int i111117 = i111116 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda14 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111117);
                    int i111118 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState14 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111118 & 112) | i111117);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var14 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var14);
                        objRememberedValue = do2Var14;
                    }
                    int i21119 = i13 & 112;
                    int i211110 = i13 & 57344;
                    int i211111 = i13;
                    boolean z19 = z4;
                    e eVar19 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy14 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda14, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111118 & 3670016) | (29360128 & i111116));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar15 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda14, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar19.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda14, on8VarRememberLazyGridSemanticState14, xqbVar15, z3, z19, jm2VarStartRestartGroup, (i111118 & 57344) | ((i211111 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111117), fm8Var.getBeyondBoundsInfo$foundation_release(), z19, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar15, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111116 & 7168) | (3670016 & i111116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar15, z3, z19, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21119 | ((i211111 >> 12) & 7168) | i211110 | (458752 & i111116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy14, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar19;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z19;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111119 = i13 >> 3;
                    int i1111110 = i111119 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda15 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111110);
                    int i1111111 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState15 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111 & 112) | i1111110);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var15 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var15);
                        objRememberedValue = do2Var15;
                    }
                    int i211112 = i13 & 112;
                    int i211113 = i13 & 57344;
                    int i211114 = i13;
                    boolean z110 = z4;
                    e eVar110 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy15 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda15, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111 & 3670016) | (29360128 & i111119));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar16 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda15, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar110.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda15, on8VarRememberLazyGridSemanticState15, xqbVar16, z3, z110, jm2VarStartRestartGroup, (i1111111 & 57344) | ((i211114 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111110), fm8Var.getBeyondBoundsInfo$foundation_release(), z110, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar16, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111119 & 7168) | (3670016 & i111119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar16, z3, z110, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211112 | ((i211114 >> 12) & 7168) | i211113 | (458752 & i111119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy15, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar110;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z110;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i3 & 32) != 0) {
                i4 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i3 & 128) != 0) {
                if ((i & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i3 & 256) != 0) {
                    if ((i & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar2)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i1111112 = i13 >> 3;
                            int i1111113 = i1111112 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda16 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111113);
                            int i1111114 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState16 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111114 & 112) | i1111113);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var16 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var16);
                                objRememberedValue = do2Var16;
                            }
                            int i211115 = i13 & 112;
                            int i211116 = i13 & 57344;
                            int i211117 = i13;
                            boolean z111 = z4;
                            e eVar111 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy16 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda16, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111114 & 3670016) | (29360128 & i1111112));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar17 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda16, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda16, on8VarRememberLazyGridSemanticState16, xqbVar17, z3, z111, jm2VarStartRestartGroup, (i1111114 & 57344) | ((i211117 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111113), fm8Var.getBeyondBoundsInfo$foundation_release(), z111, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar17, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111112 & 7168) | (3670016 & i1111112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar17, z3, z111, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211115 | ((i211117 >> 12) & 7168) | i211116 | (458752 & i1111112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy16, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar111;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z111;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i1111115 = i13 >> 3;
                            int i1111116 = i1111115 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda17 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111116);
                            int i1111117 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState17 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111117 & 112) | i1111116);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var17 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var17);
                                objRememberedValue = do2Var17;
                            }
                            int i211118 = i13 & 112;
                            int i211119 = i13 & 57344;
                            int i2111110 = i13;
                            boolean z112 = z4;
                            e eVar112 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy17 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda17, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111117 & 3670016) | (29360128 & i1111115));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar18 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda17, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar112.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda17, on8VarRememberLazyGridSemanticState17, xqbVar18, z3, z112, jm2VarStartRestartGroup, (i1111117 & 57344) | ((i2111110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111116), fm8Var.getBeyondBoundsInfo$foundation_release(), z112, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar18, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111115 & 7168) | (3670016 & i1111115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar18, z3, z112, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211118 | ((i2111110 >> 12) & 7168) | i211119 | (458752 & i1111115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy17, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar112;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z112;
                        }
                        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111118 = i13 >> 3;
                        int i1111119 = i1111118 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda18 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111119);
                        int i11111110 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState18 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111110 & 112) | i1111119);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var18 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var18);
                            objRememberedValue = do2Var18;
                        }
                        int i2111111 = i13 & 112;
                        int i2111112 = i13 & 57344;
                        int i2111113 = i13;
                        boolean z113 = z4;
                        e eVar113 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy18 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda18, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111110 & 3670016) | (29360128 & i1111118));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar19 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda18, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar113.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda18, on8VarRememberLazyGridSemanticState18, xqbVar19, z3, z113, jm2VarStartRestartGroup, (i11111110 & 57344) | ((i2111113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111119), fm8Var.getBeyondBoundsInfo$foundation_release(), z113, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar19, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111118 & 7168) | (3670016 & i1111118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar19, z3, z113, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111 | ((i2111113 >> 12) & 7168) | i2111112 | (458752 & i1111118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy18, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar113;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z113;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111111 = i13 >> 3;
                        int i11111112 = i11111111 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda19 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111112);
                        int i11111113 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState19 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111113 & 112) | i11111112);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var19 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var19);
                            objRememberedValue = do2Var19;
                        }
                        int i2111114 = i13 & 112;
                        int i2111115 = i13 & 57344;
                        int i2111116 = i13;
                        boolean z114 = z4;
                        e eVar114 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy19 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda19, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111113 & 3670016) | (29360128 & i11111111));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar110 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda19, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar114.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda19, on8VarRememberLazyGridSemanticState19, xqbVar110, z3, z114, jm2VarStartRestartGroup, (i11111113 & 57344) | ((i2111116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111112), fm8Var.getBeyondBoundsInfo$foundation_release(), z114, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar110, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111 & 7168) | (3670016 & i11111111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar110, z3, z114, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111114 | ((i2111116 >> 12) & 7168) | i2111115 | (458752 & i11111111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy19, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar114;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z114;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111114 = i13 >> 3;
                        int i11111115 = i11111114 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda110 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111115);
                        int i11111116 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState110 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111116 & 112) | i11111115);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var110);
                            objRememberedValue = do2Var110;
                        }
                        int i2111117 = i13 & 112;
                        int i2111118 = i13 & 57344;
                        int i2111119 = i13;
                        boolean z115 = z4;
                        e eVar115 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy110 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda110, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111116 & 3670016) | (29360128 & i11111114));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar111 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda110, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar115.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda110, on8VarRememberLazyGridSemanticState110, xqbVar111, z3, z115, jm2VarStartRestartGroup, (i11111116 & 57344) | ((i2111119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111115), fm8Var.getBeyondBoundsInfo$foundation_release(), z115, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111114 & 7168) | (3670016 & i11111114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111, z3, z115, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111117 | ((i2111119 >> 12) & 7168) | i2111118 | (458752 & i11111114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy110, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar115;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z115;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111117 = i13 >> 3;
                        int i11111118 = i11111117 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111118);
                        int i11111119 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState111 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111119 & 112) | i11111118);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var111);
                            objRememberedValue = do2Var111;
                        }
                        int i21111110 = i13 & 112;
                        int i21111111 = i13 & 57344;
                        int i21111112 = i13;
                        boolean z116 = z4;
                        e eVar116 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111119 & 3670016) | (29360128 & i11111117));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar112 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar116.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111, on8VarRememberLazyGridSemanticState111, xqbVar112, z3, z116, jm2VarStartRestartGroup, (i11111119 & 57344) | ((i21111112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111118), fm8Var.getBeyondBoundsInfo$foundation_release(), z116, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar112, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111117 & 7168) | (3670016 & i11111117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar112, z3, z116, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111110 | ((i21111112 >> 12) & 7168) | i21111111 | (458752 & i11111117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar116;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z116;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111110 = i13 >> 3;
                    int i111111111 = i111111110 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda112 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111);
                    int i111111112 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState112 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111112 & 112) | i111111111);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var112);
                        objRememberedValue = do2Var112;
                    }
                    int i21111113 = i13 & 112;
                    int i21111114 = i13 & 57344;
                    int i21111115 = i13;
                    boolean z117 = z4;
                    e eVar117 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy112 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda112, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111112 & 3670016) | (29360128 & i111111110));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar113 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda112, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar117.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda112, on8VarRememberLazyGridSemanticState112, xqbVar113, z3, z117, jm2VarStartRestartGroup, (i111111112 & 57344) | ((i21111115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z117, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar113, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111110 & 7168) | (3670016 & i111111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar113, z3, z117, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111113 | ((i21111115 >> 12) & 7168) | i21111114 | (458752 & i111111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy112, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar117;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z117;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111113 = i13 >> 3;
                    int i111111114 = i111111113 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda113 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111114);
                    int i111111115 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState113 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111115 & 112) | i111111114);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var113);
                        objRememberedValue = do2Var113;
                    }
                    int i21111116 = i13 & 112;
                    int i21111117 = i13 & 57344;
                    int i21111118 = i13;
                    boolean z118 = z4;
                    e eVar118 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy113 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda113, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111115 & 3670016) | (29360128 & i111111113));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar114 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda113, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar118.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda113, on8VarRememberLazyGridSemanticState113, xqbVar114, z3, z118, jm2VarStartRestartGroup, (i111111115 & 57344) | ((i21111118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z118, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar114, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111113 & 7168) | (3670016 & i111111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar114, z3, z118, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111116 | ((i21111118 >> 12) & 7168) | i21111117 | (458752 & i111111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy113, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar118;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z118;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i3 & 256) != 0) {
                if ((i & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111111116 = i13 >> 3;
                        int i111111117 = i111111116 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda114 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111117);
                        int i111111118 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState114 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111118 & 112) | i111111117);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var114 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var114);
                            objRememberedValue = do2Var114;
                        }
                        int i21111119 = i13 & 112;
                        int i211111110 = i13 & 57344;
                        int i211111111 = i13;
                        boolean z119 = z4;
                        e eVar119 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy114 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda114, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111118 & 3670016) | (29360128 & i111111116));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar115 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda114, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar119.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda114, on8VarRememberLazyGridSemanticState114, xqbVar115, z3, z119, jm2VarStartRestartGroup, (i111111118 & 57344) | ((i211111111 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111117), fm8Var.getBeyondBoundsInfo$foundation_release(), z119, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar115, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111116 & 7168) | (3670016 & i111111116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar115, z3, z119, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111119 | ((i211111111 >> 12) & 7168) | i211111110 | (458752 & i111111116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy114, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar119;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z119;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111111119 = i13 >> 3;
                        int i1111111110 = i111111119 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda115 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111110);
                        int i1111111111 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState115 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111 & 112) | i1111111110);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var115 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var115);
                            objRememberedValue = do2Var115;
                        }
                        int i211111112 = i13 & 112;
                        int i211111113 = i13 & 57344;
                        int i211111114 = i13;
                        boolean z1110 = z4;
                        e eVar1110 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy115 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda115, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111 & 3670016) | (29360128 & i111111119));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar116 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda115, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1110.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda115, on8VarRememberLazyGridSemanticState115, xqbVar116, z3, z1110, jm2VarStartRestartGroup, (i1111111111 & 57344) | ((i211111114 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111110), fm8Var.getBeyondBoundsInfo$foundation_release(), z1110, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar116, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111119 & 7168) | (3670016 & i111111119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar116, z3, z1110, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111112 | ((i211111114 >> 12) & 7168) | i211111113 | (458752 & i111111119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy115, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar1110;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z1110;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111112 = i13 >> 3;
                    int i1111111113 = i1111111112 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda116 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111113);
                    int i1111111114 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState116 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111114 & 112) | i1111111113);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var116 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var116);
                        objRememberedValue = do2Var116;
                    }
                    int i211111115 = i13 & 112;
                    int i211111116 = i13 & 57344;
                    int i211111117 = i13;
                    boolean z1111 = z4;
                    e eVar1111 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy116 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda116, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111114 & 3670016) | (29360128 & i1111111112));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar117 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda116, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda116, on8VarRememberLazyGridSemanticState116, xqbVar117, z3, z1111, jm2VarStartRestartGroup, (i1111111114 & 57344) | ((i211111117 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111113), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar117, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111112 & 7168) | (3670016 & i1111111112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar117, z3, z1111, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111115 | ((i211111117 >> 12) & 7168) | i211111116 | (458752 & i1111111112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy116, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1111;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1111;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111115 = i13 >> 3;
                    int i1111111116 = i1111111115 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda117 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111116);
                    int i1111111117 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState117 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111117 & 112) | i1111111116);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var117 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var117);
                        objRememberedValue = do2Var117;
                    }
                    int i211111118 = i13 & 112;
                    int i211111119 = i13 & 57344;
                    int i2111111110 = i13;
                    boolean z1112 = z4;
                    e eVar1112 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy117 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda117, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111117 & 3670016) | (29360128 & i1111111115));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar118 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda117, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1112.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda117, on8VarRememberLazyGridSemanticState117, xqbVar118, z3, z1112, jm2VarStartRestartGroup, (i1111111117 & 57344) | ((i2111111110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111116), fm8Var.getBeyondBoundsInfo$foundation_release(), z1112, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar118, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111115 & 7168) | (3670016 & i1111111115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar118, z3, z1112, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111118 | ((i2111111110 >> 12) & 7168) | i211111119 | (458752 & i1111111115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy117, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1112;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1112;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111118 = i13 >> 3;
                    int i1111111119 = i1111111118 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda118 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111119);
                    int i11111111110 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState118 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111110 & 112) | i1111111119);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var118 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var118);
                        objRememberedValue = do2Var118;
                    }
                    int i2111111111 = i13 & 112;
                    int i2111111112 = i13 & 57344;
                    int i2111111113 = i13;
                    boolean z1113 = z4;
                    e eVar1113 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy118 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda118, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111110 & 3670016) | (29360128 & i1111111118));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar119 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda118, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1113.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda118, on8VarRememberLazyGridSemanticState118, xqbVar119, z3, z1113, jm2VarStartRestartGroup, (i11111111110 & 57344) | ((i2111111113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111119), fm8Var.getBeyondBoundsInfo$foundation_release(), z1113, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar119, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111118 & 7168) | (3670016 & i1111111118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar119, z3, z1113, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111 | ((i2111111113 >> 12) & 7168) | i2111111112 | (458752 & i1111111118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy118, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1113;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1113;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111111111 = i13 >> 3;
                    int i11111111112 = i11111111111 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda119 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111112);
                    int i11111111113 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState119 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111113 & 112) | i11111111112);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var119 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var119);
                        objRememberedValue = do2Var119;
                    }
                    int i2111111114 = i13 & 112;
                    int i2111111115 = i13 & 57344;
                    int i2111111116 = i13;
                    boolean z1114 = z4;
                    e eVar1114 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy119 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda119, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111113 & 3670016) | (29360128 & i11111111111));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar1110 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda119, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1114.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda119, on8VarRememberLazyGridSemanticState119, xqbVar1110, z3, z1114, jm2VarStartRestartGroup, (i11111111113 & 57344) | ((i2111111116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111112), fm8Var.getBeyondBoundsInfo$foundation_release(), z1114, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1110, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111 & 7168) | (3670016 & i11111111111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1110, z3, z1114, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111114 | ((i2111111116 >> 12) & 7168) | i2111111115 | (458752 & i11111111111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy119, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1114;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1114;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111111114 = i13 >> 3;
                int i11111111115 = i11111111114 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1110 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111115);
                int i11111111116 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState1110 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111116 & 112) | i11111111115);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var1110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var1110);
                    objRememberedValue = do2Var1110;
                }
                int i2111111117 = i13 & 112;
                int i2111111118 = i13 & 57344;
                int i2111111119 = i13;
                boolean z1115 = z4;
                e eVar1115 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1110 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1110, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111116 & 3670016) | (29360128 & i11111111114));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar1111 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1110, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1115.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1110, on8VarRememberLazyGridSemanticState1110, xqbVar1111, z3, z1115, jm2VarStartRestartGroup, (i11111111116 & 57344) | ((i2111111119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111115), fm8Var.getBeyondBoundsInfo$foundation_release(), z1115, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111114 & 7168) | (3670016 & i11111111114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111, z3, z1115, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111117 | ((i2111111119 >> 12) & 7168) | i2111111118 | (458752 & i11111111114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1110, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1115;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1115;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111111117 = i13 >> 3;
                int i11111111118 = i11111111117 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1111 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111118);
                int i11111111119 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState1111 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111119 & 112) | i11111111118);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var1111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var1111);
                    objRememberedValue = do2Var1111;
                }
                int i21111111110 = i13 & 112;
                int i21111111111 = i13 & 57344;
                int i21111111112 = i13;
                boolean z1116 = z4;
                e eVar1116 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1111 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1111, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111119 & 3670016) | (29360128 & i11111111117));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar1112 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1111, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1116.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1111, on8VarRememberLazyGridSemanticState1111, xqbVar1112, z3, z1116, jm2VarStartRestartGroup, (i11111111119 & 57344) | ((i21111111112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111118), fm8Var.getBeyondBoundsInfo$foundation_release(), z1116, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1112, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111117 & 7168) | (3670016 & i11111111117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1112, z3, z1116, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111110 | ((i21111111112 >> 12) & 7168) | i21111111111 | (458752 & i11111111117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1111, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1116;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1116;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
            }
        }
        i4 |= gu1.l;
        cubVar2 = cubVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(z)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i3 & 32) != 0) {
                i4 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i3 & 128) != 0) {
                if ((i & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i3 & 256) != 0) {
                    if ((i & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar2)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i111111111110 = i13 >> 3;
                            int i111111111111 = i111111111110 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1112 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111);
                            int i111111111112 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState1112 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111112 & 112) | i111111111111);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var1112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var1112);
                                objRememberedValue = do2Var1112;
                            }
                            int i21111111113 = i13 & 112;
                            int i21111111114 = i13 & 57344;
                            int i21111111115 = i13;
                            boolean z1117 = z4;
                            e eVar1117 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1112 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1112, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111112 & 3670016) | (29360128 & i111111111110));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar1113 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1112, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1117.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1112, on8VarRememberLazyGridSemanticState1112, xqbVar1113, z3, z1117, jm2VarStartRestartGroup, (i111111111112 & 57344) | ((i21111111115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z1117, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1113, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111110 & 7168) | (3670016 & i111111111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1113, z3, z1117, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111113 | ((i21111111115 >> 12) & 7168) | i21111111114 | (458752 & i111111111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1112, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar1117;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z1117;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    eVar4 = e.m0;
                                } else {
                                    eVar4 = eVar3;
                                }
                                if (i16 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i5 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                i13 = i4;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i111111111113 = i13 >> 3;
                            int i111111111114 = i111111111113 & 14;
                            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1113 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111114);
                            int i111111111115 = i13 >> 9;
                            on8 on8VarRememberLazyGridSemanticState1113 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111115 & 112) | i111111111114);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (objRememberedValue == jm2.a.getEmpty()) {
                                do2 do2Var1113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var1113);
                                objRememberedValue = do2Var1113;
                            }
                            int i21111111116 = i13 & 112;
                            int i21111111117 = i13 & 57344;
                            int i21111111118 = i13;
                            boolean z1118 = z4;
                            e eVar1118 = eVar4;
                            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1113 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1113, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111115 & 3670016) | (29360128 & i111111111113));
                            if (z2) {
                                xqbVar = xqb.Vertical;
                            } else {
                                xqbVar = xqb.Horizontal;
                            }
                            xqb xqbVar1114 = xqbVar;
                            jm2Var2 = jm2VarStartRestartGroup;
                            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1113, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1118.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1113, on8VarRememberLazyGridSemanticState1113, xqbVar1114, z3, z1118, jm2VarStartRestartGroup, (i111111111115 & 57344) | ((i21111111118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z1118, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1114, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111113 & 7168) | (3670016 & i111111111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1114, z3, z1118, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111116 | ((i21111111118 >> 12) & 7168) | i21111111117 | (458752 & i111111111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1113, jm2Var2, 0, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar1118;
                            cubVar3 = cubVarM420PaddingValues0680j_4;
                            cs5Var2 = cs5VarFlingBehavior;
                            z5 = z1118;
                        }
                        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111111111116 = i13 >> 3;
                        int i111111111117 = i111111111116 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1114 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111117);
                        int i111111111118 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState1114 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111118 & 112) | i111111111117);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var1114 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var1114);
                            objRememberedValue = do2Var1114;
                        }
                        int i21111111119 = i13 & 112;
                        int i211111111110 = i13 & 57344;
                        int i211111111111 = i13;
                        boolean z1119 = z4;
                        e eVar1119 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1114 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1114, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111118 & 3670016) | (29360128 & i111111111116));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar1115 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1114, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1119.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1114, on8VarRememberLazyGridSemanticState1114, xqbVar1115, z3, z1119, jm2VarStartRestartGroup, (i111111111118 & 57344) | ((i211111111111 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111117), fm8Var.getBeyondBoundsInfo$foundation_release(), z1119, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1115, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111116 & 7168) | (3670016 & i111111111116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1115, z3, z1119, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111119 | ((i211111111111 >> 12) & 7168) | i211111111110 | (458752 & i111111111116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1114, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar1119;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z1119;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111111111119 = i13 >> 3;
                        int i1111111111110 = i111111111119 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1115 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111110);
                        int i1111111111111 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState1115 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111 & 112) | i1111111111110);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var1115 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var1115);
                            objRememberedValue = do2Var1115;
                        }
                        int i211111111112 = i13 & 112;
                        int i211111111113 = i13 & 57344;
                        int i211111111114 = i13;
                        boolean z11110 = z4;
                        e eVar11110 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1115 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1115, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111 & 3670016) | (29360128 & i111111111119));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar1116 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1115, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11110.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1115, on8VarRememberLazyGridSemanticState1115, xqbVar1116, z3, z11110, jm2VarStartRestartGroup, (i1111111111111 & 57344) | ((i211111111114 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111110), fm8Var.getBeyondBoundsInfo$foundation_release(), z11110, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1116, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111119 & 7168) | (3670016 & i111111111119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1116, z3, z11110, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111112 | ((i211111111114 >> 12) & 7168) | i211111111113 | (458752 & i111111111119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1115, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11110;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11110;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111111111112 = i13 >> 3;
                        int i1111111111113 = i1111111111112 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1116 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111113);
                        int i1111111111114 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState1116 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111114 & 112) | i1111111111113);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var1116 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var1116);
                            objRememberedValue = do2Var1116;
                        }
                        int i211111111115 = i13 & 112;
                        int i211111111116 = i13 & 57344;
                        int i211111111117 = i13;
                        boolean z11111 = z4;
                        e eVar11111 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1116 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1116, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111114 & 3670016) | (29360128 & i1111111111112));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar1117 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1116, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11111.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1116, on8VarRememberLazyGridSemanticState1116, xqbVar1117, z3, z11111, jm2VarStartRestartGroup, (i1111111111114 & 57344) | ((i211111111117 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111113), fm8Var.getBeyondBoundsInfo$foundation_release(), z11111, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1117, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111112 & 7168) | (3670016 & i1111111111112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1117, z3, z11111, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111115 | ((i211111111117 >> 12) & 7168) | i211111111116 | (458752 & i1111111111112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1116, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11111;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11111;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111111111115 = i13 >> 3;
                        int i1111111111116 = i1111111111115 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1117 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111116);
                        int i1111111111117 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState1117 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111117 & 112) | i1111111111116);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var1117 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var1117);
                            objRememberedValue = do2Var1117;
                        }
                        int i211111111118 = i13 & 112;
                        int i211111111119 = i13 & 57344;
                        int i2111111111110 = i13;
                        boolean z11112 = z4;
                        e eVar11112 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1117 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1117, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111117 & 3670016) | (29360128 & i1111111111115));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar1118 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1117, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11112.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1117, on8VarRememberLazyGridSemanticState1117, xqbVar1118, z3, z11112, jm2VarStartRestartGroup, (i1111111111117 & 57344) | ((i2111111111110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111116), fm8Var.getBeyondBoundsInfo$foundation_release(), z11112, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1118, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111115 & 7168) | (3670016 & i1111111111115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1118, z3, z11112, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111118 | ((i2111111111110 >> 12) & 7168) | i211111111119 | (458752 & i1111111111115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1117, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11112;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11112;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111111118 = i13 >> 3;
                    int i1111111111119 = i1111111111118 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1118 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111119);
                    int i11111111111110 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState1118 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111110 & 112) | i1111111111119);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var1118 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var1118);
                        objRememberedValue = do2Var1118;
                    }
                    int i2111111111111 = i13 & 112;
                    int i2111111111112 = i13 & 57344;
                    int i2111111111113 = i13;
                    boolean z11113 = z4;
                    e eVar11113 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1118 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1118, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111110 & 3670016) | (29360128 & i1111111111118));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar1119 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1118, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11113.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1118, on8VarRememberLazyGridSemanticState1118, xqbVar1119, z3, z11113, jm2VarStartRestartGroup, (i11111111111110 & 57344) | ((i2111111111113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111119), fm8Var.getBeyondBoundsInfo$foundation_release(), z11113, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1119, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111118 & 7168) | (3670016 & i1111111111118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1119, z3, z11113, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111 | ((i2111111111113 >> 12) & 7168) | i2111111111112 | (458752 & i1111111111118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1118, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar11113;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z11113;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111111111111 = i13 >> 3;
                    int i11111111111112 = i11111111111111 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1119 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111112);
                    int i11111111111113 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState1119 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111113 & 112) | i11111111111112);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var1119 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var1119);
                        objRememberedValue = do2Var1119;
                    }
                    int i2111111111114 = i13 & 112;
                    int i2111111111115 = i13 & 57344;
                    int i2111111111116 = i13;
                    boolean z11114 = z4;
                    e eVar11114 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1119 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1119, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111113 & 3670016) | (29360128 & i11111111111111));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar11110 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1119, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11114.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1119, on8VarRememberLazyGridSemanticState1119, xqbVar11110, z3, z11114, jm2VarStartRestartGroup, (i11111111111113 & 57344) | ((i2111111111116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111112), fm8Var.getBeyondBoundsInfo$foundation_release(), z11114, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11110, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111 & 7168) | (3670016 & i11111111111111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11110, z3, z11114, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111114 | ((i2111111111116 >> 12) & 7168) | i2111111111115 | (458752 & i11111111111111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1119, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar11114;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z11114;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i3 & 256) != 0) {
                if ((i & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111111111114 = i13 >> 3;
                        int i11111111111115 = i11111111111114 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11110 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111115);
                        int i11111111111116 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState11110 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111116 & 112) | i11111111111115);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var11110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var11110);
                            objRememberedValue = do2Var11110;
                        }
                        int i2111111111117 = i13 & 112;
                        int i2111111111118 = i13 & 57344;
                        int i2111111111119 = i13;
                        boolean z11115 = z4;
                        e eVar11115 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11110 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11110, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111116 & 3670016) | (29360128 & i11111111111114));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar11111 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11110, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11115.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11110, on8VarRememberLazyGridSemanticState11110, xqbVar11111, z3, z11115, jm2VarStartRestartGroup, (i11111111111116 & 57344) | ((i2111111111119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111115), fm8Var.getBeyondBoundsInfo$foundation_release(), z11115, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11111, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111114 & 7168) | (3670016 & i11111111111114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11111, z3, z11115, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111117 | ((i2111111111119 >> 12) & 7168) | i2111111111118 | (458752 & i11111111111114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11110, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11115;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11115;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111111111117 = i13 >> 3;
                        int i11111111111118 = i11111111111117 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11111 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111118);
                        int i11111111111119 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState11111 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111119 & 112) | i11111111111118);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var11111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var11111);
                            objRememberedValue = do2Var11111;
                        }
                        int i21111111111110 = i13 & 112;
                        int i21111111111111 = i13 & 57344;
                        int i21111111111112 = i13;
                        boolean z11116 = z4;
                        e eVar11116 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11111 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11111, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111119 & 3670016) | (29360128 & i11111111111117));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar11112 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11111, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11116.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11111, on8VarRememberLazyGridSemanticState11111, xqbVar11112, z3, z11116, jm2VarStartRestartGroup, (i11111111111119 & 57344) | ((i21111111111112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111118), fm8Var.getBeyondBoundsInfo$foundation_release(), z11116, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11112, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111117 & 7168) | (3670016 & i11111111111117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11112, z3, z11116, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111110 | ((i21111111111112 >> 12) & 7168) | i21111111111111 | (458752 & i11111111111117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11111, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar11116;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z11116;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111110 = i13 >> 3;
                    int i111111111111111 = i111111111111110 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11112 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111);
                    int i111111111111112 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState11112 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111112 & 112) | i111111111111111);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var11112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var11112);
                        objRememberedValue = do2Var11112;
                    }
                    int i21111111111113 = i13 & 112;
                    int i21111111111114 = i13 & 57344;
                    int i21111111111115 = i13;
                    boolean z11117 = z4;
                    e eVar11117 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11112 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11112, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111112 & 3670016) | (29360128 & i111111111111110));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar11113 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11112, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11117.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11112, on8VarRememberLazyGridSemanticState11112, xqbVar11113, z3, z11117, jm2VarStartRestartGroup, (i111111111111112 & 57344) | ((i21111111111115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z11117, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11113, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111110 & 7168) | (3670016 & i111111111111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11113, z3, z11117, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111113 | ((i21111111111115 >> 12) & 7168) | i21111111111114 | (458752 & i111111111111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11112, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar11117;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z11117;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111113 = i13 >> 3;
                    int i111111111111114 = i111111111111113 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11113 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111114);
                    int i111111111111115 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState11113 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111115 & 112) | i111111111111114);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var11113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var11113);
                        objRememberedValue = do2Var11113;
                    }
                    int i21111111111116 = i13 & 112;
                    int i21111111111117 = i13 & 57344;
                    int i21111111111118 = i13;
                    boolean z11118 = z4;
                    e eVar11118 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11113 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11113, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111115 & 3670016) | (29360128 & i111111111111113));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar11114 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11113, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11118.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11113, on8VarRememberLazyGridSemanticState11113, xqbVar11114, z3, z11118, jm2VarStartRestartGroup, (i111111111111115 & 57344) | ((i21111111111118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z11118, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11114, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111113 & 7168) | (3670016 & i111111111111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11114, z3, z11118, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111116 | ((i21111111111118 >> 12) & 7168) | i21111111111117 | (458752 & i111111111111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11113, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar11118;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z11118;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111116 = i13 >> 3;
                    int i111111111111117 = i111111111111116 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11114 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111117);
                    int i111111111111118 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState11114 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111118 & 112) | i111111111111117);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var11114 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var11114);
                        objRememberedValue = do2Var11114;
                    }
                    int i21111111111119 = i13 & 112;
                    int i211111111111110 = i13 & 57344;
                    int i211111111111111 = i13;
                    boolean z11119 = z4;
                    e eVar11119 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11114 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11114, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111118 & 3670016) | (29360128 & i111111111111116));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar11115 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11114, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11119.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11114, on8VarRememberLazyGridSemanticState11114, xqbVar11115, z3, z11119, jm2VarStartRestartGroup, (i111111111111118 & 57344) | ((i211111111111111 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111117), fm8Var.getBeyondBoundsInfo$foundation_release(), z11119, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11115, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111116 & 7168) | (3670016 & i111111111111116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11115, z3, z11119, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111119 | ((i211111111111111 >> 12) & 7168) | i211111111111110 | (458752 & i111111111111116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11114, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar11119;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z11119;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111119 = i13 >> 3;
                    int i1111111111111110 = i111111111111119 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11115 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111110);
                    int i1111111111111111 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState11115 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111111 & 112) | i1111111111111110);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var11115 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var11115);
                        objRememberedValue = do2Var11115;
                    }
                    int i211111111111112 = i13 & 112;
                    int i211111111111113 = i13 & 57344;
                    int i211111111111114 = i13;
                    boolean z111110 = z4;
                    e eVar111110 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11115 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11115, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111111 & 3670016) | (29360128 & i111111111111119));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar11116 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11115, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111110.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11115, on8VarRememberLazyGridSemanticState11115, xqbVar11116, z3, z111110, jm2VarStartRestartGroup, (i1111111111111111 & 57344) | ((i211111111111114 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111110), fm8Var.getBeyondBoundsInfo$foundation_release(), z111110, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11116, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111119 & 7168) | (3670016 & i111111111111119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11116, z3, z111110, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111112 | ((i211111111111114 >> 12) & 7168) | i211111111111113 | (458752 & i111111111111119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11115, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar111110;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z111110;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i1111111111111112 = i13 >> 3;
                int i1111111111111113 = i1111111111111112 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11116 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111113);
                int i1111111111111114 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState11116 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111114 & 112) | i1111111111111113);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var11116 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var11116);
                    objRememberedValue = do2Var11116;
                }
                int i211111111111115 = i13 & 112;
                int i211111111111116 = i13 & 57344;
                int i211111111111117 = i13;
                boolean z111111 = z4;
                e eVar111111 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11116 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11116, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111114 & 3670016) | (29360128 & i1111111111111112));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar11117 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11116, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111111.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11116, on8VarRememberLazyGridSemanticState11116, xqbVar11117, z3, z111111, jm2VarStartRestartGroup, (i1111111111111114 & 57344) | ((i211111111111117 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111113), fm8Var.getBeyondBoundsInfo$foundation_release(), z111111, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11117, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111112 & 7168) | (3670016 & i1111111111111112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11117, z3, z111111, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111115 | ((i211111111111117 >> 12) & 7168) | i211111111111116 | (458752 & i1111111111111112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11116, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar111111;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z111111;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i1111111111111115 = i13 >> 3;
                int i1111111111111116 = i1111111111111115 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11117 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111116);
                int i1111111111111117 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState11117 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111117 & 112) | i1111111111111116);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var11117 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var11117);
                    objRememberedValue = do2Var11117;
                }
                int i211111111111118 = i13 & 112;
                int i211111111111119 = i13 & 57344;
                int i2111111111111110 = i13;
                boolean z111112 = z4;
                e eVar111112 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11117 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11117, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111117 & 3670016) | (29360128 & i1111111111111115));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar11118 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11117, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111112.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11117, on8VarRememberLazyGridSemanticState11117, xqbVar11118, z3, z111112, jm2VarStartRestartGroup, (i1111111111111117 & 57344) | ((i2111111111111110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111116), fm8Var.getBeyondBoundsInfo$foundation_release(), z111112, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11118, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111115 & 7168) | (3670016 & i1111111111111115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11118, z3, z111112, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111118 | ((i2111111111111110 >> 12) & 7168) | i211111111111119 | (458752 & i1111111111111115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11117, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar111112;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z111112;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        if ((i3 & 32) != 0) {
            i4 |= d.c.k;
        } else if ((i & d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i4 |= i7;
        }
        if ((i & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 524288;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        if ((i3 & 128) != 0) {
            if ((i & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((i3 & 256) != 0) {
                if ((i & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111111111111118 = i13 >> 3;
                        int i1111111111111119 = i1111111111111118 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11118 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111119);
                        int i11111111111111110 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState11118 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111110 & 112) | i1111111111111119);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var11118 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var11118);
                            objRememberedValue = do2Var11118;
                        }
                        int i2111111111111111 = i13 & 112;
                        int i2111111111111112 = i13 & 57344;
                        int i2111111111111113 = i13;
                        boolean z111113 = z4;
                        e eVar111113 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11118 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11118, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111110 & 3670016) | (29360128 & i1111111111111118));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar11119 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11118, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111113.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11118, on8VarRememberLazyGridSemanticState11118, xqbVar11119, z3, z111113, jm2VarStartRestartGroup, (i11111111111111110 & 57344) | ((i2111111111111113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111119), fm8Var.getBeyondBoundsInfo$foundation_release(), z111113, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar11119, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111118 & 7168) | (3670016 & i1111111111111118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar11119, z3, z111113, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111111 | ((i2111111111111113 >> 12) & 7168) | i2111111111111112 | (458752 & i1111111111111118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11118, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar111113;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z111113;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = e.m0;
                            } else {
                                eVar4 = eVar3;
                            }
                            if (i16 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            i13 = i4;
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11111111111111111 = i13 >> 3;
                        int i11111111111111112 = i11111111111111111 & 14;
                        dm6<dl8> dm6VarRememberLazyGridItemProviderLambda11119 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111112);
                        int i11111111111111113 = i13 >> 9;
                        on8 on8VarRememberLazyGridSemanticState11119 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111113 & 112) | i11111111111111112);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var11119 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var11119);
                            objRememberedValue = do2Var11119;
                        }
                        int i2111111111111114 = i13 & 112;
                        int i2111111111111115 = i13 & 57344;
                        int i2111111111111116 = i13;
                        boolean z111114 = z4;
                        e eVar111114 = eVar4;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy11119 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda11119, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111113 & 3670016) | (29360128 & i11111111111111111));
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar111110 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda11119, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111114.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda11119, on8VarRememberLazyGridSemanticState11119, xqbVar111110, z3, z111114, jm2VarStartRestartGroup, (i11111111111111113 & 57344) | ((i2111111111111116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111112), fm8Var.getBeyondBoundsInfo$foundation_release(), z111114, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111110, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111111 & 7168) | (3670016 & i11111111111111111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111110, z3, z111114, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111114 | ((i2111111111111116 >> 12) & 7168) | i2111111111111115 | (458752 & i11111111111111111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy11119, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar111114;
                        cubVar3 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        z5 = z111114;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111111111111114 = i13 >> 3;
                    int i11111111111111115 = i11111111111111114 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111110 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111115);
                    int i11111111111111116 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111110 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111116 & 112) | i11111111111111115);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111110);
                        objRememberedValue = do2Var111110;
                    }
                    int i2111111111111117 = i13 & 112;
                    int i2111111111111118 = i13 & 57344;
                    int i2111111111111119 = i13;
                    boolean z111115 = z4;
                    e eVar111115 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111110 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111110, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111116 & 3670016) | (29360128 & i11111111111111114));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111111 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111110, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111115.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111110, on8VarRememberLazyGridSemanticState111110, xqbVar111111, z3, z111115, jm2VarStartRestartGroup, (i11111111111111116 & 57344) | ((i2111111111111119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111115), fm8Var.getBeyondBoundsInfo$foundation_release(), z111115, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111111, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111114 & 7168) | (3670016 & i11111111111111114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111111, z3, z111115, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111117 | ((i2111111111111119 >> 12) & 7168) | i2111111111111118 | (458752 & i11111111111111114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111110, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar111115;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z111115;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111111111111117 = i13 >> 3;
                    int i11111111111111118 = i11111111111111117 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111111 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111118);
                    int i11111111111111119 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111111 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111119 & 112) | i11111111111111118);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111111);
                        objRememberedValue = do2Var111111;
                    }
                    int i21111111111111110 = i13 & 112;
                    int i21111111111111111 = i13 & 57344;
                    int i21111111111111112 = i13;
                    boolean z111116 = z4;
                    e eVar111116 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111111 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111111, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111119 & 3670016) | (29360128 & i11111111111111117));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111112 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111111, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111116.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111111, on8VarRememberLazyGridSemanticState111111, xqbVar111112, z3, z111116, jm2VarStartRestartGroup, (i11111111111111119 & 57344) | ((i21111111111111112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111118), fm8Var.getBeyondBoundsInfo$foundation_release(), z111116, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111112, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111117 & 7168) | (3670016 & i11111111111111117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111112, z3, z111116, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111110 | ((i21111111111111112 >> 12) & 7168) | i21111111111111111 | (458752 & i11111111111111117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111111, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar111116;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z111116;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111111110 = i13 >> 3;
                    int i111111111111111111 = i111111111111111110 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111112 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111);
                    int i111111111111111112 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111112 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111111112 & 112) | i111111111111111111);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111112);
                        objRememberedValue = do2Var111112;
                    }
                    int i21111111111111113 = i13 & 112;
                    int i21111111111111114 = i13 & 57344;
                    int i21111111111111115 = i13;
                    boolean z111117 = z4;
                    e eVar111117 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111112 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111112, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111111112 & 3670016) | (29360128 & i111111111111111110));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111113 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111112, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111117.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111112, on8VarRememberLazyGridSemanticState111112, xqbVar111113, z3, z111117, jm2VarStartRestartGroup, (i111111111111111112 & 57344) | ((i21111111111111115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z111117, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111113, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111110 & 7168) | (3670016 & i111111111111111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111113, z3, z111117, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111113 | ((i21111111111111115 >> 12) & 7168) | i21111111111111114 | (458752 & i111111111111111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111112, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar111117;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z111117;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111111111111111113 = i13 >> 3;
                    int i111111111111111114 = i111111111111111113 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111113 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111114);
                    int i111111111111111115 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111113 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111111115 & 112) | i111111111111111114);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111113);
                        objRememberedValue = do2Var111113;
                    }
                    int i21111111111111116 = i13 & 112;
                    int i21111111111111117 = i13 & 57344;
                    int i21111111111111118 = i13;
                    boolean z111118 = z4;
                    e eVar111118 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111113 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111113, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111111115 & 3670016) | (29360128 & i111111111111111113));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111114 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111113, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111118.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111113, on8VarRememberLazyGridSemanticState111113, xqbVar111114, z3, z111118, jm2VarStartRestartGroup, (i111111111111111115 & 57344) | ((i21111111111111118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z111118, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111114, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111113 & 7168) | (3670016 & i111111111111111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111114, z3, z111118, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111116 | ((i21111111111111118 >> 12) & 7168) | i21111111111111117 | (458752 & i111111111111111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111113, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar111118;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z111118;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i111111111111111116 = i13 >> 3;
                int i111111111111111117 = i111111111111111116 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111114 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111117);
                int i111111111111111118 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState111114 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111111118 & 112) | i111111111111111117);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var111114 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var111114);
                    objRememberedValue = do2Var111114;
                }
                int i21111111111111119 = i13 & 112;
                int i211111111111111110 = i13 & 57344;
                int i211111111111111111 = i13;
                boolean z111119 = z4;
                e eVar111119 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111114 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111114, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111111118 & 3670016) | (29360128 & i111111111111111116));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar111115 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111114, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar111119.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111114, on8VarRememberLazyGridSemanticState111114, xqbVar111115, z3, z111119, jm2VarStartRestartGroup, (i111111111111111118 & 57344) | ((i211111111111111111 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111117), fm8Var.getBeyondBoundsInfo$foundation_release(), z111119, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111115, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111116 & 7168) | (3670016 & i111111111111111116)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111115, z3, z111119, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111119 | ((i211111111111111111 >> 12) & 7168) | i211111111111111110 | (458752 & i111111111111111116), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111114, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar111119;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z111119;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i111111111111111119 = i13 >> 3;
                int i1111111111111111110 = i111111111111111119 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111115 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111110);
                int i1111111111111111111 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState111115 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111111111 & 112) | i1111111111111111110);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var111115 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var111115);
                    objRememberedValue = do2Var111115;
                }
                int i211111111111111112 = i13 & 112;
                int i211111111111111113 = i13 & 57344;
                int i211111111111111114 = i13;
                boolean z1111110 = z4;
                e eVar1111110 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111115 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111115, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111111111 & 3670016) | (29360128 & i111111111111111119));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar111116 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111115, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111110.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111115, on8VarRememberLazyGridSemanticState111115, xqbVar111116, z3, z1111110, jm2VarStartRestartGroup, (i1111111111111111111 & 57344) | ((i211111111111111114 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111111110), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111110, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111116, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111119 & 7168) | (3670016 & i111111111111111119)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111116, z3, z1111110, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111111112 | ((i211111111111111114 >> 12) & 7168) | i211111111111111113 | (458752 & i111111111111111119), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111115, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1111110;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1111110;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
            }
        }
        i4 |= RecordingService.f;
        if ((i3 & 256) != 0) {
            if ((i & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(mVar)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i4 |= i9;
            }
            if ((i3 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) != 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111111111111112 = i13 >> 3;
                    int i1111111111111111113 = i1111111111111111112 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111116 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111113);
                    int i1111111111111111114 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111116 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111111114 & 112) | i1111111111111111113);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111116 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111116);
                        objRememberedValue = do2Var111116;
                    }
                    int i211111111111111115 = i13 & 112;
                    int i211111111111111116 = i13 & 57344;
                    int i211111111111111117 = i13;
                    boolean z1111111 = z4;
                    e eVar1111111 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111116 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111116, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111111114 & 3670016) | (29360128 & i1111111111111111112));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111117 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111116, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111111.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111116, on8VarRememberLazyGridSemanticState111116, xqbVar111117, z3, z1111111, jm2VarStartRestartGroup, (i1111111111111111114 & 57344) | ((i211111111111111117 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111111113), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111111, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111117, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111111112 & 7168) | (3670016 & i1111111111111111112)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111117, z3, z1111111, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111111115 | ((i211111111111111117 >> 12) & 7168) | i211111111111111116 | (458752 & i1111111111111111112), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111116, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1111111;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1111111;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = e.m0;
                        } else {
                            eVar4 = eVar3;
                        }
                        if (i16 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        i13 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111111111111115 = i13 >> 3;
                    int i1111111111111111116 = i1111111111111111115 & 14;
                    dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111117 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111116);
                    int i1111111111111111117 = i13 >> 9;
                    on8 on8VarRememberLazyGridSemanticState111117 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i1111111111111111117 & 112) | i1111111111111111116);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var111117 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111117);
                        objRememberedValue = do2Var111117;
                    }
                    int i211111111111111118 = i13 & 112;
                    int i211111111111111119 = i13 & 57344;
                    int i2111111111111111110 = i13;
                    boolean z1111112 = z4;
                    e eVar1111112 = eVar4;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111117 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111117, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i1111111111111111117 & 3670016) | (29360128 & i1111111111111111115));
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar111118 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111117, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111112.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111117, on8VarRememberLazyGridSemanticState111117, xqbVar111118, z3, z1111112, jm2VarStartRestartGroup, (i1111111111111111117 & 57344) | ((i2111111111111111110 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111111116), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111112, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111118, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111111115 & 7168) | (3670016 & i1111111111111111115)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111118, z3, z1111112, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111111111111118 | ((i2111111111111111110 >> 12) & 7168) | i211111111111111119 | (458752 & i1111111111111111115), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111117, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar1111112;
                    cubVar3 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    z5 = z1111112;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i1111111111111111118 = i13 >> 3;
                int i1111111111111111119 = i1111111111111111118 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111118 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111119);
                int i11111111111111111110 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState111118 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111111110 & 112) | i1111111111111111119);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var111118 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var111118);
                    objRememberedValue = do2Var111118;
                }
                int i2111111111111111111 = i13 & 112;
                int i2111111111111111112 = i13 & 57344;
                int i2111111111111111113 = i13;
                boolean z1111113 = z4;
                e eVar1111113 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111118 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111118, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111111110 & 3670016) | (29360128 & i1111111111111111118));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar111119 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111118, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111113.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111118, on8VarRememberLazyGridSemanticState111118, xqbVar111119, z3, z1111113, jm2VarStartRestartGroup, (i11111111111111111110 & 57344) | ((i2111111111111111113 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i1111111111111111119), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111113, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar111119, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i1111111111111111118 & 7168) | (3670016 & i1111111111111111118)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar111119, z3, z1111113, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111111111 | ((i2111111111111111113 >> 12) & 7168) | i2111111111111111112 | (458752 & i1111111111111111118), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111118, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1111113;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1111113;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111111111111111111 = i13 >> 3;
                int i11111111111111111112 = i11111111111111111111 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda111119 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111112);
                int i11111111111111111113 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState111119 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111111113 & 112) | i11111111111111111112);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var111119 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var111119);
                    objRememberedValue = do2Var111119;
                }
                int i2111111111111111114 = i13 & 112;
                int i2111111111111111115 = i13 & 57344;
                int i2111111111111111116 = i13;
                boolean z1111114 = z4;
                e eVar1111114 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy111119 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda111119, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111111113 & 3670016) | (29360128 & i11111111111111111111));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar1111110 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda111119, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111114.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda111119, on8VarRememberLazyGridSemanticState111119, xqbVar1111110, z3, z1111114, jm2VarStartRestartGroup, (i11111111111111111113 & 57344) | ((i2111111111111111116 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111111112), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111114, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111110, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111111111 & 7168) | (3670016 & i11111111111111111111)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111110, z3, z1111114, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111111114 | ((i2111111111111111116 >> 12) & 7168) | i2111111111111111115 | (458752 & i11111111111111111111), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy111119, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1111114;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1111114;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
            }
        }
        i4 |= 100663296;
        if ((i3 & 512) != 0) {
            if ((i & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111111111111111114 = i13 >> 3;
                int i11111111111111111115 = i11111111111111111114 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1111110 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111115);
                int i11111111111111111116 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState1111110 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111111116 & 112) | i11111111111111111115);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var1111110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var1111110);
                    objRememberedValue = do2Var1111110;
                }
                int i2111111111111111117 = i13 & 112;
                int i2111111111111111118 = i13 & 57344;
                int i2111111111111111119 = i13;
                boolean z1111115 = z4;
                e eVar1111115 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1111110 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1111110, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111111116 & 3670016) | (29360128 & i11111111111111111114));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar1111111 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1111110, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111115.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1111110, on8VarRememberLazyGridSemanticState1111110, xqbVar1111111, z3, z1111115, jm2VarStartRestartGroup, (i11111111111111111116 & 57344) | ((i2111111111111111119 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111111115), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111115, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111111, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111111114 & 7168) | (3670016 & i11111111111111111114)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111111, z3, z1111115, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111111111111117 | ((i2111111111111111119 >> 12) & 7168) | i2111111111111111118 | (458752 & i11111111111111111114), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1111110, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1111115;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1111115;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        eVar4 = e.m0;
                    } else {
                        eVar4 = eVar3;
                    }
                    if (i16 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    i13 = i4;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111111111111111117 = i13 >> 3;
                int i11111111111111111118 = i11111111111111111117 & 14;
                dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1111111 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111118);
                int i11111111111111111119 = i13 >> 9;
                on8 on8VarRememberLazyGridSemanticState1111111 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i11111111111111111119 & 112) | i11111111111111111118);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var1111111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var1111111);
                    objRememberedValue = do2Var1111111;
                }
                int i21111111111111111110 = i13 & 112;
                int i21111111111111111111 = i13 & 57344;
                int i21111111111111111112 = i13;
                boolean z1111116 = z4;
                e eVar1111116 = eVar4;
                wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1111111 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1111111, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i11111111111111111119 & 3670016) | (29360128 & i11111111111111111117));
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar1111112 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1111111, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111116.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1111111, on8VarRememberLazyGridSemanticState1111111, xqbVar1111112, z3, z1111116, jm2VarStartRestartGroup, (i11111111111111111119 & 57344) | ((i21111111111111111112 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i11111111111111111118), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111116, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111112, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i11111111111111111117 & 7168) | (3670016 & i11111111111111111117)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111112, z3, z1111116, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111111110 | ((i21111111111111111112 >> 12) & 7168) | i21111111111111111111 | (458752 & i11111111111111111117), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1111111, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar1111116;
                cubVar3 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                z5 = z1111116;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
            }
        }
        i4 |= 805306368;
        if ((i3 & 1024) != 0) {
            i11 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i2 | i12;
        } else {
            i11 = i2;
        }
        if ((i4 & 306783379) != 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = e.m0;
                } else {
                    eVar4 = eVar3;
                }
                if (i16 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                i13 = i4;
            } else {
                if (i15 != 0) {
                    eVar4 = e.m0;
                } else {
                    eVar4 = eVar3;
                }
                if (i16 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                i13 = i4;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            int i111111111111111111110 = i13 >> 3;
            int i111111111111111111111 = i111111111111111111110 & 14;
            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1111112 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111111);
            int i111111111111111111112 = i13 >> 9;
            on8 on8VarRememberLazyGridSemanticState1111112 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111111111112 & 112) | i111111111111111111111);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var1111112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var1111112);
                objRememberedValue = do2Var1111112;
            }
            int i21111111111111111113 = i13 & 112;
            int i21111111111111111114 = i13 & 57344;
            int i21111111111111111115 = i13;
            boolean z1111117 = z4;
            e eVar1111117 = eVar4;
            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1111112 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1111112, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111111111112 & 3670016) | (29360128 & i111111111111111111110));
            if (z2) {
                xqbVar = xqb.Vertical;
            } else {
                xqbVar = xqb.Horizontal;
            }
            xqb xqbVar1111113 = xqbVar;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1111112, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111117.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1111112, on8VarRememberLazyGridSemanticState1111112, xqbVar1111113, z3, z1111117, jm2VarStartRestartGroup, (i111111111111111111112 & 57344) | ((i21111111111111111115 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111111111), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111117, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111113, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111111110 & 7168) | (3670016 & i111111111111111111110)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111113, z3, z1111117, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111111113 | ((i21111111111111111115 >> 12) & 7168) | i21111111111111111114 | (458752 & i111111111111111111110), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1111112, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar5 = eVar1111117;
            cubVar3 = cubVarM420PaddingValues0680j_4;
            cs5Var2 = cs5VarFlingBehavior;
            z5 = z1111117;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = e.m0;
                } else {
                    eVar4 = eVar3;
                }
                if (i16 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                i13 = i4;
            } else {
                if (i15 != 0) {
                    eVar4 = e.m0;
                } else {
                    eVar4 = eVar3;
                }
                if (i16 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                i13 = i4;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            int i111111111111111111113 = i13 >> 3;
            int i111111111111111111114 = i111111111111111111113 & 14;
            dm6<dl8> dm6VarRememberLazyGridItemProviderLambda1111113 = fl8.rememberLazyGridItemProviderLambda(fm8Var, gm6Var, jm2VarStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111114);
            int i111111111111111111115 = i13 >> 9;
            on8 on8VarRememberLazyGridSemanticState1111113 = yo8.rememberLazyGridSemanticState(fm8Var, z4, jm2VarStartRestartGroup, (i111111111111111111115 & 112) | i111111111111111111114);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var1111113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var1111113);
                objRememberedValue = do2Var1111113;
            }
            int i21111111111111111116 = i13 & 112;
            int i21111111111111111117 = i13 & 57344;
            int i21111111111111111118 = i13;
            boolean z1111118 = z4;
            e eVar1111118 = eVar4;
            wm6<en8, ku2, jy9> wm6VarRememberLazyGridMeasurePolicy1111113 = rememberLazyGridMeasurePolicy(dm6VarRememberLazyGridItemProviderLambda1111113, fm8Var, am8Var, cubVarM420PaddingValues0680j_4, z4, z2, eVar2, mVar, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (524272 & i13) | (i111111111111111111115 & 3670016) | (29360128 & i111111111111111111113));
            if (z2) {
                xqbVar = xqb.Vertical;
            } else {
                xqbVar = xqb.Horizontal;
            }
            xqb xqbVar1111114 = xqbVar;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberLazyGridItemProviderLambda1111113, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar1111118.then(fm8Var.getRemeasurementModifier$foundation_release()).then(fm8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyGridItemProviderLambda1111113, on8VarRememberLazyGridSemanticState1111113, xqbVar1111114, z3, z1111118, jm2VarStartRestartGroup, (i111111111111111111115 & 57344) | ((i21111111111111111118 << 3) & 458752)), xk8.rememberLazyGridBeyondBoundsState(fm8Var, jm2VarStartRestartGroup, i111111111111111111114), fm8Var.getBeyondBoundsInfo$foundation_release(), z1111118, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar1111114, z3, jm2VarStartRestartGroup, (pqa.d << 6) | (i111111111111111111113 & 7168) | (3670016 & i111111111111111111113)).then(fm8Var.getItemAnimator$foundation_release().getModifier()), fm8Var, xqbVar1111114, z3, z1111118, cs5VarFlingBehavior, fm8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111111111111116 | ((i21111111111111111118 >> 12) & 7168) | i21111111111111111117 | (458752 & i111111111111111111113), 64), fm8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyGridMeasurePolicy1111113, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar5 = eVar1111118;
            cubVar3 = cubVarM420PaddingValues0680j_4;
            cs5Var2 = cs5VarFlingBehavior;
            z5 = z1111118;
        }
        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar5, fm8Var, am8Var, cubVar3, z5, z2, cs5Var2, z3, mVar, eVar2, gm6Var, i, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @rk2
    private static final wm6<en8, ku2, jy9> rememberLazyGridMeasurePolicy(dm6<? extends dl8> dm6Var, fm8 fm8Var, am8 am8Var, cub cubVar, boolean z, boolean z2, c.e eVar, c.m mVar, r13 r13Var, ex6 ex6Var, jm2 jm2Var, int i) {
        boolean z3;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1585069765, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:161)");
        }
        if (((i & 112) ^ 48) > 32 && jm2Var.changed(fm8Var)) {
            z3 = true;
        } else if ((i & 48) == 32) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zChanged = z3 | ((((i & j.b) ^ 384) > 256 && jm2Var.changed(am8Var)) || (i & 384) == 256) | ((((i & 7168) ^ gu1.l) > 2048 && jm2Var.changed(cubVar)) || (i & gu1.l) == 2048) | ((((57344 & i) ^ CpioConstants.C_ISBLK) > 16384 && jm2Var.changed(z)) || (i & CpioConstants.C_ISBLK) == 16384) | ((((458752 & i) ^ d.c.k) > 131072 && jm2Var.changed(z2)) || (i & d.c.k) == 131072) | ((((3670016 & i) ^ 1572864) > 1048576 && jm2Var.changed(eVar)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ RecordingService.f) > 8388608 && jm2Var.changed(mVar)) || (i & RecordingService.f) == 8388608) | jm2Var.changed(ex6Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new b(fm8Var, z2, cubVar, z, dm6Var, am8Var, mVar, eVar, r13Var, ex6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        wm6<en8, ku2, jy9> wm6Var = (wm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return wm6Var;
    }
}
