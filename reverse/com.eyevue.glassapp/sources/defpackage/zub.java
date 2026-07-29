package defpackage;

import androidx.compose.foundation.layout.y;
import androidx.compose.ui.layout.t;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,208:1\n1223#2,6:209\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n*L\n57#1:209,6\n*E\n"})
public final class zub {

    @p9f({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,208:1\n602#2,8:209\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n*L\n153#1:209,8\n*E\n"})
    public static final class a extends ah8 implements wm6<en8, ku2, avb> {
        public final /* synthetic */ dm6<Integer> C;
        public final /* synthetic */ om.c F;
        public final /* synthetic */ om.b H;
        public final /* synthetic */ int L;
        public final /* synthetic */ d6f M;
        public final /* synthetic */ r13 N;
        public final /* synthetic */ kvb a;
        public final /* synthetic */ xqb b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ float e;
        public final /* synthetic */ kub f;
        public final /* synthetic */ dm6<xub> m;

        /* JADX INFO: renamed from: zub$a$a, reason: collision with other inner class name */
        public static final class C0824a extends ah8 implements an6<Integer, Integer, gm6<? super t.a, ? extends u1h>, jy9> {
            public final /* synthetic */ en8 a;
            public final /* synthetic */ long b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0824a(en8 en8Var, long j, int i, int i2) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kvb kvbVar, xqb xqbVar, cub cubVar, boolean z, float f, kub kubVar, dm6<xub> dm6Var, dm6<Integer> dm6Var2, om.c cVar, om.b bVar, int i, d6f d6fVar, r13 r13Var) {
            super(2);
            this.a = kvbVar;
            this.b = xqbVar;
            this.c = cubVar;
            this.d = z;
            this.e = f;
            this.f = kubVar;
            this.m = dm6Var;
            this.C = dm6Var2;
            this.F = cVar;
            this.H = bVar;
            this.L = i;
            this.M = d6fVar;
            this.N = r13Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ avb invoke(en8 en8Var, ku2 ku2Var) {
            return m5683invoke0kLqBqw(en8Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final avb m5683invoke0kLqBqw(@dza en8 en8Var, long j) {
            int i;
            long jIntOffset;
            hdb.m2157attachToScopeimpl(this.a.m2999getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            xqb xqbVar = this.b;
            xqb xqbVar2 = xqb.Vertical;
            boolean z = xqbVar == xqbVar2;
            cw1.m1108checkScrollableContainerConstraintsK40F9xA(j, z ? xqbVar2 : xqb.Horizontal);
            int iMo642roundToPx0680j_4 = z ? en8Var.mo642roundToPx0680j_4(this.c.mo1096calculateLeftPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateStartPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_5 = z ? en8Var.mo642roundToPx0680j_4(this.c.mo1097calculateRightPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateEndPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_6 = en8Var.mo642roundToPx0680j_4(this.c.mo1098calculateTopPaddingD9Ej5fM());
            int iMo642roundToPx0680j_7 = en8Var.mo642roundToPx0680j_4(this.c.mo1095calculateBottomPaddingD9Ej5fM());
            int i2 = iMo642roundToPx0680j_6 + iMo642roundToPx0680j_7;
            int i3 = iMo642roundToPx0680j_4 + iMo642roundToPx0680j_5;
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
            this.a.setDensity$foundation_release(en8Var);
            int iMo642roundToPx0680j_8 = en8Var.mo642roundToPx0680j_4(this.e);
            int iM2961getMaxHeightimpl = z ? ku2.m2961getMaxHeightimpl(j) - i2 : ku2.m2962getMaxWidthimpl(j) - i3;
            if (!this.d || iM2961getMaxHeightimpl > 0) {
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            } else {
                if (!z) {
                    iMo642roundToPx0680j_4 += iM2961getMaxHeightimpl;
                }
                if (z) {
                    iMo642roundToPx0680j_6 += iM2961getMaxHeightimpl;
                }
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            }
            long j2 = jIntOffset;
            int iCoerceAtLeast = y6d.coerceAtLeast(this.f.calculateMainAxisPageSize(en8Var, iM2961getMaxHeightimpl, iMo642roundToPx0680j_8), 0);
            this.a.m3003setPremeasureConstraintsBRTryo0$foundation_release(nu2.Constraints$default(0, this.b == xqbVar2 ? ku2.m2962getMaxWidthimpl(jM3485offsetNN6EwU) : iCoerceAtLeast, 0, this.b != xqbVar2 ? ku2.m2961getMaxHeightimpl(jM3485offsetNN6EwU) : iCoerceAtLeast, 5, null));
            xub xubVarInvoke = this.m.invoke();
            j6f.a aVar = j6f.e;
            kvb kvbVar = this.a;
            d6f d6fVar = this.M;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                int iMatchScrollPositionWithKey$foundation_release = kvbVar.matchScrollPositionWithKey$foundation_release(xubVarInvoke, kvbVar.getCurrentPage());
                int iCurrentPageOffset = sub.currentPageOffset(d6fVar, iM2961getMaxHeightimpl, iCoerceAtLeast, iMo642roundToPx0680j_8, i, i5, kvbVar.getCurrentPage(), kvbVar.getCurrentPageOffsetFraction(), kvbVar.getPageCount());
                u1h u1hVar = u1h.a;
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                int i6 = iM2961getMaxHeightimpl;
                int i7 = i;
                avb avbVarM5559measurePagerbmk8ZPk = yub.m5559measurePagerbmk8ZPk(en8Var, this.C.invoke().intValue(), xubVarInvoke, i6, i7, i5, iMo642roundToPx0680j_8, iMatchScrollPositionWithKey$foundation_release, iCurrentPageOffset, jM3485offsetNN6EwU, this.b, this.F, this.H, this.d, j2, iCoerceAtLeast, this.L, um8.calculateLazyLayoutPinnedIndices(xubVarInvoke, this.a.getPinnedPages$foundation_release(), this.a.getBeyondBoundsInfo$foundation_release()), this.M, this.a.m3000getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.N, new C0824a(en8Var, j, i3, i2));
                kvb.applyMeasureResult$foundation_release$default(this.a, avbVarM5559measurePagerbmk8ZPk, false, 2, null);
                return avbVarM5559measurePagerbmk8ZPk;
            } catch (Throwable th) {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0131  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    @dza
    @rk2
    /* JADX INFO: renamed from: rememberPagerMeasurePolicy-8u0NR3k, reason: not valid java name */
    public static final wm6<en8, ku2, jy9> m5682rememberPagerMeasurePolicy8u0NR3k(@dza dm6<xub> dm6Var, @dza kvb kvbVar, @dza cub cubVar, boolean z, @dza xqb xqbVar, int i, float f, @dza kub kubVar, @k1b om.b bVar, @k1b om.c cVar, @dza d6f d6fVar, @dza r13 r13Var, @dza dm6<Integer> dm6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1391419623, i2, i3, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:56)");
        }
        if (((i2 & 112) ^ 48) > 32 && jm2Var.changed(kvbVar)) {
            z2 = true;
        } else if ((i2 & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z8 = z2 | ((((i2 & j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256) | ((((i2 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(z)) || (i2 & gu1.l) == 2048) | ((((57344 & i2) ^ CpioConstants.C_ISBLK) > 16384 && jm2Var.changed(xqbVar)) || (i2 & CpioConstants.C_ISBLK) == 16384) | ((((234881024 & i2) ^ 100663296) > 67108864 && jm2Var.changed(bVar)) || (i2 & 100663296) == 67108864) | ((((1879048192 & i2) ^ 805306368) > 536870912 && jm2Var.changed(cVar)) || (i2 & 805306368) == 536870912);
        if (((3670016 & i2) ^ 1572864) > 1048576 && jm2Var.changed(f)) {
            z3 = true;
        } else if ((1572864 & i2) == 1048576) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z9 = z8 | z3;
        if (((29360128 & i2) ^ RecordingService.f) > 8388608 && jm2Var.changed(kubVar)) {
            z4 = true;
        } else if ((12582912 & i2) == 8388608) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z10 = z9 | z4;
        if (((i3 & 14) ^ 6) > 4 && jm2Var.changed(d6fVar)) {
            z5 = true;
        } else if ((i3 & 6) == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z11 = z10 | z5;
        if (((i3 & j.b) ^ 384) > 256 && jm2Var.changed(dm6Var2)) {
            z6 = true;
        } else if ((i3 & 384) == 256) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z12 = z6 | z11;
        if (((458752 & i2) ^ d.c.k) > 131072 && jm2Var.changed(i)) {
            z7 = true;
        } else if ((i2 & d.c.k) == 131072) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean zChanged = z12 | z7 | jm2Var.changed(r13Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            a aVar = new a(kvbVar, xqbVar, cubVar, z, f, kubVar, dm6Var, dm6Var2, cVar, bVar, i, d6fVar, r13Var);
            jm2Var.updateRememberedValue(aVar);
            objRememberedValue = aVar;
        }
        wm6<en8, ku2, jy9> wm6Var = (wm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return wm6Var;
    }
}
