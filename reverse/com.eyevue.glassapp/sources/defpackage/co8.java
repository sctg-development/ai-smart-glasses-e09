package defpackage;

import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.y;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,365:1\n488#2:366\n487#2,4:367\n491#2,2:374\n495#2:380\n1223#3,3:371\n1226#3,3:377\n1223#3,6:384\n487#4:376\n77#5:381\n77#5:382\n77#5:383\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n85#1:366\n85#1:367,4\n85#1:374,2\n85#1:380\n85#1:371,3\n85#1:377,3\n171#1:384,6\n85#1:376\n86#1:381\n87#1:382\n124#1:383\n*E\n"})
public final class co8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ om.b F;
        public final /* synthetic */ c.m H;
        public final /* synthetic */ om.c L;
        public final /* synthetic */ c.e M;
        public final /* synthetic */ gm6<mo8, u1h> N;
        public final /* synthetic */ int Q;
        public final /* synthetic */ int X;
        public final /* synthetic */ int Y;
        public final /* synthetic */ e a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ cs5 f;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(e eVar, ro8 ro8Var, cub cubVar, boolean z, boolean z2, cs5 cs5Var, boolean z3, int i, om.b bVar, c.m mVar, om.c cVar, c.e eVar2, gm6<? super mo8, u1h> gm6Var, int i2, int i3, int i4) {
            super(2);
            this.a = eVar;
            this.b = ro8Var;
            this.c = cubVar;
            this.d = z;
            this.e = z2;
            this.f = cs5Var;
            this.m = z3;
            this.C = i;
            this.F = bVar;
            this.H = mVar;
            this.L = cVar;
            this.M = eVar2;
            this.N = gm6Var;
            this.Q = i2;
            this.X = i3;
            this.Y = i4;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            co8.LazyList(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, jm2Var, oad.updateChangedFlags(this.Q | 1), oad.updateChangedFlags(this.X), this.Y);
        }
    }

    @p9f({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,365:1\n602#2,8:366\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n*L\n299#1:366,8\n*E\n"})
    public static final class b extends ah8 implements wm6<en8, ku2, fo8> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ int F;
        public final /* synthetic */ r13 H;
        public final /* synthetic */ ex6 L;
        public final /* synthetic */ om.b M;
        public final /* synthetic */ om.c N;
        public final /* synthetic */ ro8 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ dm6<zn8> e;
        public final /* synthetic */ c.m f;
        public final /* synthetic */ c.e m;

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

        /* JADX INFO: renamed from: co8$b$b, reason: collision with other inner class name */
        public static final class C0224b extends io8 {
            public final /* synthetic */ boolean e;
            public final /* synthetic */ en8 f;
            public final /* synthetic */ int g;
            public final /* synthetic */ int h;
            public final /* synthetic */ om.b i;
            public final /* synthetic */ om.c j;
            public final /* synthetic */ boolean k;
            public final /* synthetic */ int l;
            public final /* synthetic */ int m;
            public final /* synthetic */ long n;
            public final /* synthetic */ ro8 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0224b(long j, boolean z, zn8 zn8Var, en8 en8Var, int i, int i2, om.b bVar, om.c cVar, boolean z2, int i3, int i4, long j2, ro8 ro8Var) {
                super(j, z, zn8Var, en8Var, null);
                this.e = z;
                this.f = en8Var;
                this.g = i;
                this.h = i2;
                this.i = bVar;
                this.j = cVar;
                this.k = z2;
                this.l = i3;
                this.m = i4;
                this.n = j2;
                this.o = ro8Var;
            }

            @Override // defpackage.io8
            @dza
            /* JADX INFO: renamed from: createItem-X9ElhV4, reason: not valid java name */
            public go8 mo1046createItemX9ElhV4(int i, @dza Object obj, @k1b Object obj2, @dza List<? extends t> list, long j) {
                return new go8(i, list, this.e, this.i, this.j, this.f.getLayoutDirection(), this.k, this.l, this.m, i == this.g + (-1) ? 0 : this.h, this.n, obj, obj2, this.o.getItemAnimator$foundation_release(), j, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ro8 ro8Var, boolean z, cub cubVar, boolean z2, dm6<? extends zn8> dm6Var, c.m mVar, c.e eVar, boolean z3, int i, r13 r13Var, ex6 ex6Var, om.b bVar, om.c cVar) {
            super(2);
            this.a = ro8Var;
            this.b = z;
            this.c = cubVar;
            this.d = z2;
            this.e = dm6Var;
            this.f = mVar;
            this.m = eVar;
            this.C = z3;
            this.F = i;
            this.H = r13Var;
            this.L = ex6Var;
            this.M = bVar;
            this.N = cVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ fo8 invoke(en8 en8Var, ku2 ku2Var) {
            return m1045invoke0kLqBqw(en8Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final fo8 m1045invoke0kLqBqw(@dza en8 en8Var, long j) {
            int i;
            float fMo356getSpacingD9Ej5fM;
            long jIntOffset;
            hdb.m2157attachToScopeimpl(this.a.m4187getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            boolean z = this.a.getHasLookaheadPassOccurred$foundation_release() || en8Var.isLookingAhead();
            cw1.m1108checkScrollableContainerConstraintsK40F9xA(j, this.b ? xqb.Vertical : xqb.Horizontal);
            int iMo642roundToPx0680j_4 = this.b ? en8Var.mo642roundToPx0680j_4(this.c.mo1096calculateLeftPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateStartPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_5 = this.b ? en8Var.mo642roundToPx0680j_4(this.c.mo1097calculateRightPaddingu2uoSUM(en8Var.getLayoutDirection())) : en8Var.mo642roundToPx0680j_4(y.calculateEndPadding(this.c, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_6 = en8Var.mo642roundToPx0680j_4(this.c.mo1098calculateTopPaddingD9Ej5fM());
            int iMo642roundToPx0680j_7 = en8Var.mo642roundToPx0680j_4(this.c.mo1095calculateBottomPaddingD9Ej5fM());
            int i2 = iMo642roundToPx0680j_6 + iMo642roundToPx0680j_7;
            int i3 = iMo642roundToPx0680j_4 + iMo642roundToPx0680j_5;
            boolean z2 = this.b;
            int i4 = z2 ? i2 : i3;
            if (z2 && !this.d) {
                i = iMo642roundToPx0680j_6;
            } else if (z2 && this.d) {
                i = iMo642roundToPx0680j_7;
            } else {
                i = (z2 || this.d) ? iMo642roundToPx0680j_5 : iMo642roundToPx0680j_4;
            }
            int i5 = i4 - i;
            long jM3485offsetNN6EwU = nu2.m3485offsetNN6EwU(j, -i3, -i2);
            zn8 zn8VarInvoke = this.e.invoke();
            zn8VarInvoke.getItemScope().setMaxSize(ku2.m2962getMaxWidthimpl(jM3485offsetNN6EwU), ku2.m2961getMaxHeightimpl(jM3485offsetNN6EwU));
            if (this.b) {
                c.m mVar = this.f;
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                fMo356getSpacingD9Ej5fM = mVar.mo356getSpacingD9Ej5fM();
            } else {
                c.e eVar = this.m;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                }
                fMo356getSpacingD9Ej5fM = eVar.mo356getSpacingD9Ej5fM();
            }
            int iMo642roundToPx0680j_8 = en8Var.mo642roundToPx0680j_4(fMo356getSpacingD9Ej5fM);
            int itemCount = zn8VarInvoke.getItemCount();
            int iM2961getMaxHeightimpl = this.b ? ku2.m2961getMaxHeightimpl(j) - i2 : ku2.m2962getMaxWidthimpl(j) - i3;
            if (!this.d || iM2961getMaxHeightimpl > 0) {
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            } else {
                boolean z3 = this.b;
                if (!z3) {
                    iMo642roundToPx0680j_4 += iM2961getMaxHeightimpl;
                }
                if (z3) {
                    iMo642roundToPx0680j_6 += iM2961getMaxHeightimpl;
                }
                jIntOffset = hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            }
            C0224b c0224b = new C0224b(jM3485offsetNN6EwU, this.b, zn8VarInvoke, en8Var, itemCount, iMo642roundToPx0680j_8, this.M, this.N, this.d, i, i5, jIntOffset, this.a);
            j6f.a aVar = j6f.e;
            ro8 ro8Var = this.a;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = ro8Var.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(zn8VarInvoke, ro8Var.getFirstVisibleItemIndex());
                int firstVisibleItemScrollOffset = ro8Var.getFirstVisibleItemScrollOffset();
                u1h u1hVar = u1h.a;
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                List<Integer> listCalculateLazyLayoutPinnedIndices = um8.calculateLazyLayoutPinnedIndices(zn8VarInvoke, this.a.getPinnedItems$foundation_release(), this.a.getBeyondBoundsInfo$foundation_release());
                fo8 fo8VarM1720measureLazyListx0Ok8Vo = eo8.m1720measureLazyListx0Ok8Vo(itemCount, c0224b, iM2961getMaxHeightimpl, i, i5, iMo642roundToPx0680j_8, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, firstVisibleItemScrollOffset, (en8Var.isLookingAhead() || !z) ? this.a.getScrollToBeConsumed$foundation_release() : this.a.getScrollDeltaBetweenPasses$foundation_release(), jM3485offsetNN6EwU, this.b, this.C ? zn8VarInvoke.getHeaderIndexes() : t82.emptyList(), this.f, this.m, this.d, en8Var, this.a.getItemAnimator$foundation_release(), this.F, listCalculateLazyLayoutPinnedIndices, z, en8Var.isLookingAhead(), this.a.getPostLookaheadLayoutInfo$foundation_release(), this.H, this.a.m4188getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.L, new a(en8Var, j, i3, i2));
                ro8.applyMeasureResult$foundation_release$default(this.a, fo8VarM1720measureLazyListx0Ok8Vo, en8Var.isLookingAhead(), false, 4, null);
                return fo8VarM1720measureLazyListx0Ok8Vo;
            } catch (Throwable th) {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x0128  */
    /* JADX WARN: Code duplicated, block: B:108:0x0130  */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:111:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0154  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0160  */
    /* JADX WARN: Code duplicated, block: B:126:0x0163  */
    /* JADX WARN: Code duplicated, block: B:130:0x016c  */
    /* JADX WARN: Code duplicated, block: B:131:0x016f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0173  */
    /* JADX WARN: Code duplicated, block: B:136:0x017a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0187  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:158:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x027f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0283  */
    /* JADX WARN: Code duplicated, block: B:175:0x0327  */
    /* JADX WARN: Code duplicated, block: B:179:0x0339  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyList(@dza e eVar, @dza ro8 ro8Var, @dza cub cubVar, boolean z, boolean z2, @dza cs5 cs5Var, boolean z3, int i, @k1b om.b bVar, @k1b c.m mVar, @k1b om.c cVar, @k1b c.e eVar2, @dza gm6<? super mo8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        om.b bVar2;
        c.m mVar2;
        om.c cVar2;
        c.e eVar3;
        Object objRememberedValue;
        xqb xqbVar;
        jm2 jm2Var2;
        int i23;
        om.b bVar3;
        c.m mVar3;
        om.c cVar3;
        c.e eVar4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(620764179);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= jm2VarStartRestartGroup.changed(ro8Var) ? 32 : 16;
        }
        if ((i4 & 4) == 0) {
            if ((i2 & 384) == 0) {
                i5 |= jm2VarStartRestartGroup.changed(cubVar) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                if ((i2 & gu1.l) == 0) {
                    if (jm2VarStartRestartGroup.changed(z)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i5 |= i6;
                }
                if ((i4 & 16) != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i5 |= i7;
                }
                if ((i4 & 32) != 0) {
                    if ((i2 & d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(cs5Var)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i5 |= i8;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 128;
                    if (i10 != 0) {
                        i5 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(i)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(bVar)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    i14 = i4 & 512;
                    if (i14 != 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 1024;
                    if (i16 != 0) {
                        i17 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changed(cVar)) {
                            i18 = 4;
                        } else {
                            i18 = 2;
                        }
                        i17 = i3 | i18;
                    } else {
                        i17 = i3;
                    }
                    i19 = i4 & 2048;
                    if (i19 != 0) {
                        i17 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i17 |= i20;
                    }
                    i21 = i17;
                    if ((i4 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((i3 & 384) == 0) {
                        i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
                    }
                    if ((306783379 & i5) != 306783378 && (i21 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
                        jm2VarStartRestartGroup.skipToGroupEnd();
                        i23 = i;
                        bVar3 = bVar;
                        cVar3 = cVar;
                        eVar4 = eVar2;
                        jm2Var2 = jm2VarStartRestartGroup;
                        mVar3 = mVar;
                    } else {
                        if (i10 != 0) {
                            i22 = 0;
                        } else {
                            i22 = i;
                        }
                        if (i12 != 0) {
                            bVar2 = null;
                        } else {
                            bVar2 = bVar;
                        }
                        if (i14 != 0) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar;
                        }
                        if (i16 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i19 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                        }
                        int i24 = (i5 >> 3) & 14;
                        dm6<zn8> dm6VarRememberLazyListItemProviderLambda = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i24 | ((i21 >> 3) & 112));
                        int i25 = i5 >> 9;
                        on8 on8VarRememberLazyListSemanticState = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i24 | (i25 & 112));
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue == jm2.a.getEmpty()) {
                            do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var);
                            objRememberedValue = do2Var;
                        }
                        int i26 = i5 & 112;
                        int i27 = i5 & 7168;
                        int i28 = i5 >> 6;
                        int i29 = i21 << 21;
                        int i30 = i5;
                        int i31 = i22;
                        wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i28 & 458752) | (i28 & 3670016) | (29360128 & i29) | (i29 & 234881024) | (1879048192 & i5), 0);
                        if (z2) {
                            xqbVar = xqb.Vertical;
                        } else {
                            xqbVar = xqb.Horizontal;
                        }
                        xqb xqbVar2 = xqbVar;
                        jm2Var2 = jm2VarStartRestartGroup;
                        dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda, on8VarRememberLazyListSemanticState, xqbVar2, z3, z, jm2VarStartRestartGroup, (i28 & 57344) | ((i30 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i31, jm2Var2, i24 | ((i30 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar2, z3, jm2Var2, (pqa.d << 6) | i27 | (i30 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar2, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i26 | (i25 & 7168) | (57344 & (i30 << 3)) | (i30 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy, jm2Var2, 0, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        i23 = i31;
                        bVar3 = bVar2;
                        mVar3 = mVar2;
                        cVar3 = cVar2;
                        eVar4 = eVar3;
                    }
                    i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
                    }
                }
                i5 |= d.c.k;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(bVar)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    i17 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(cVar)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i3 | i18;
                } else {
                    i17 = i3;
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                if ((i4 & 4096) != 0) {
                    i21 |= 384;
                } else if ((i3 & 384) == 0) {
                    i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
                }
                if ((306783379 & i5) != 306783378) {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i210 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda2 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i210 | ((i21 >> 3) & 112));
                    int i211 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState2 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i210 | (i211 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var2 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var2);
                        objRememberedValue = do2Var2;
                    }
                    int i212 = i5 & 112;
                    int i213 = i5 & 7168;
                    int i214 = i5 >> 6;
                    int i215 = i21 << 21;
                    int i32 = i5;
                    int i33 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy2 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda2, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i214 & 458752) | (i214 & 3670016) | (29360128 & i215) | (i215 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar3 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda2, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda2, on8VarRememberLazyListSemanticState2, xqbVar3, z3, z, jm2VarStartRestartGroup, (i214 & 57344) | ((i32 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i33, jm2Var2, i210 | ((i32 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar3, z3, jm2Var2, (pqa.d << 6) | i213 | (i32 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar3, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i212 | (i211 & 7168) | (57344 & (i32 << 3)) | (i32 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy2, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i33;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                } else {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i216 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda3 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i216 | ((i21 >> 3) & 112));
                    int i217 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState3 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i216 | (i217 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var3 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var3);
                        objRememberedValue = do2Var3;
                    }
                    int i218 = i5 & 112;
                    int i219 = i5 & 7168;
                    int i2110 = i5 >> 6;
                    int i2111 = i21 << 21;
                    int i34 = i5;
                    int i35 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy3 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda3, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2110 & 458752) | (i2110 & 3670016) | (29360128 & i2111) | (i2111 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar4 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda3, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda3, on8VarRememberLazyListSemanticState3, xqbVar4, z3, z, jm2VarStartRestartGroup, (i2110 & 57344) | ((i34 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i35, jm2Var2, i216 | ((i34 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar4, z3, jm2Var2, (pqa.d << 6) | i219 | (i34 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar4, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i218 | (i217 & 7168) | (57344 & (i34 << 3)) | (i34 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy3, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i35;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
                }
            }
            i5 |= gu1.l;
            if ((i4 & 16) != 0) {
                i5 |= CpioConstants.C_ISBLK;
            } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                if ((i2 & d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(cs5Var)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(bVar)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    i17 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(cVar)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i3 | i18;
                } else {
                    i17 = i3;
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                if ((i4 & 4096) != 0) {
                    i21 |= 384;
                } else if ((i3 & 384) == 0) {
                    i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
                }
                if ((306783379 & i5) != 306783378) {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i2112 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda4 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2112 | ((i21 >> 3) & 112));
                    int i2113 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState4 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2112 | (i2113 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var4 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var4);
                        objRememberedValue = do2Var4;
                    }
                    int i2114 = i5 & 112;
                    int i2115 = i5 & 7168;
                    int i2116 = i5 >> 6;
                    int i2117 = i21 << 21;
                    int i36 = i5;
                    int i37 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy4 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda4, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2116 & 458752) | (i2116 & 3670016) | (29360128 & i2117) | (i2117 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar5 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda4, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda4, on8VarRememberLazyListSemanticState4, xqbVar5, z3, z, jm2VarStartRestartGroup, (i2116 & 57344) | ((i36 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i37, jm2Var2, i2112 | ((i36 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar5, z3, jm2Var2, (pqa.d << 6) | i2115 | (i36 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar5, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2114 | (i2113 & 7168) | (57344 & (i36 << 3)) | (i36 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy4, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i37;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                } else {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i2118 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda5 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2118 | ((i21 >> 3) & 112));
                    int i2119 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState5 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2118 | (i2119 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var5 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var5);
                        objRememberedValue = do2Var5;
                    }
                    int i21110 = i5 & 112;
                    int i21111 = i5 & 7168;
                    int i21112 = i5 >> 6;
                    int i21113 = i21 << 21;
                    int i38 = i5;
                    int i39 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy5 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda5, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i21112 & 458752) | (i21112 & 3670016) | (29360128 & i21113) | (i21113 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar6 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda5, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda5, on8VarRememberLazyListSemanticState5, xqbVar6, z3, z, jm2VarStartRestartGroup, (i21112 & 57344) | ((i38 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i39, jm2Var2, i2118 | ((i38 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar6, z3, jm2Var2, (pqa.d << 6) | i21111 | (i38 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar6, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21110 | (i2119 & 7168) | (57344 & (i38 << 3)) | (i38 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy5, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i39;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
                }
            }
            i5 |= d.c.k;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(bVar)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(mVar)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(cVar)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            if ((i4 & 4096) != 0) {
                i21 |= 384;
            } else if ((i3 & 384) == 0) {
                i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
            }
            if ((306783379 & i5) != 306783378) {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i21114 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda6 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i21114 | ((i21 >> 3) & 112));
                int i21115 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState6 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i21114 | (i21115 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var6 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var6);
                    objRememberedValue = do2Var6;
                }
                int i21116 = i5 & 112;
                int i21117 = i5 & 7168;
                int i21118 = i5 >> 6;
                int i21119 = i21 << 21;
                int i310 = i5;
                int i311 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy6 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda6, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i21118 & 458752) | (i21118 & 3670016) | (29360128 & i21119) | (i21119 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar7 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda6, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda6, on8VarRememberLazyListSemanticState6, xqbVar7, z3, z, jm2VarStartRestartGroup, (i21118 & 57344) | ((i310 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i311, jm2Var2, i21114 | ((i310 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar7, z3, jm2Var2, (pqa.d << 6) | i21117 | (i310 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar7, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21116 | (i21115 & 7168) | (57344 & (i310 << 3)) | (i310 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy6, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i311;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            } else {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i211110 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda7 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i211110 | ((i21 >> 3) & 112));
                int i211111 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState7 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i211110 | (i211111 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var7 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var7);
                    objRememberedValue = do2Var7;
                }
                int i211112 = i5 & 112;
                int i211113 = i5 & 7168;
                int i211114 = i5 >> 6;
                int i211115 = i21 << 21;
                int i312 = i5;
                int i313 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy7 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda7, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i211114 & 458752) | (i211114 & 3670016) | (29360128 & i211115) | (i211115 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar8 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda7, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda7, on8VarRememberLazyListSemanticState7, xqbVar8, z3, z, jm2VarStartRestartGroup, (i211114 & 57344) | ((i312 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i313, jm2Var2, i211110 | ((i312 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar8, z3, jm2Var2, (pqa.d << 6) | i211113 | (i312 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar8, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211112 | (i211111 & 7168) | (57344 & (i312 << 3)) | (i312 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy7, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i313;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
            }
        }
        i5 |= 384;
        if ((i4 & 8) != 0) {
            if ((i2 & gu1.l) == 0) {
                if (jm2VarStartRestartGroup.changed(z)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i4 & 16) != 0) {
                i5 |= CpioConstants.C_ISBLK;
            } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                if ((i2 & d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(cs5Var)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(bVar)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    i17 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(cVar)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i3 | i18;
                } else {
                    i17 = i3;
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                if ((i4 & 4096) != 0) {
                    i21 |= 384;
                } else if ((i3 & 384) == 0) {
                    i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
                }
                if ((306783379 & i5) != 306783378) {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i211116 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda8 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i211116 | ((i21 >> 3) & 112));
                    int i211117 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState8 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i211116 | (i211117 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var8 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var8);
                        objRememberedValue = do2Var8;
                    }
                    int i211118 = i5 & 112;
                    int i211119 = i5 & 7168;
                    int i2111110 = i5 >> 6;
                    int i2111111 = i21 << 21;
                    int i314 = i5;
                    int i315 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy8 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda8, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2111110 & 458752) | (i2111110 & 3670016) | (29360128 & i2111111) | (i2111111 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar9 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda8, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda8, on8VarRememberLazyListSemanticState8, xqbVar9, z3, z, jm2VarStartRestartGroup, (i2111110 & 57344) | ((i314 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i315, jm2Var2, i211116 | ((i314 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar9, z3, jm2Var2, (pqa.d << 6) | i211119 | (i314 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar9, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211118 | (i211117 & 7168) | (57344 & (i314 << 3)) | (i314 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy8, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i315;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                } else {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        bVar2 = null;
                    } else {
                        bVar2 = bVar;
                    }
                    if (i14 != 0) {
                        mVar2 = null;
                    } else {
                        mVar2 = mVar;
                    }
                    if (i16 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i19 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i2111112 = (i5 >> 3) & 14;
                    dm6<zn8> dm6VarRememberLazyListItemProviderLambda9 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2111112 | ((i21 >> 3) & 112));
                    int i2111113 = i5 >> 9;
                    on8 on8VarRememberLazyListSemanticState9 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2111112 | (i2111113 & 112));
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var9 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var9);
                        objRememberedValue = do2Var9;
                    }
                    int i2111114 = i5 & 112;
                    int i2111115 = i5 & 7168;
                    int i2111116 = i5 >> 6;
                    int i2111117 = i21 << 21;
                    int i316 = i5;
                    int i317 = i22;
                    wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy9 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda9, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2111116 & 458752) | (i2111116 & 3670016) | (29360128 & i2111117) | (i2111117 & 234881024) | (1879048192 & i5), 0);
                    if (z2) {
                        xqbVar = xqb.Vertical;
                    } else {
                        xqbVar = xqb.Horizontal;
                    }
                    xqb xqbVar10 = xqbVar;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda9, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda9, on8VarRememberLazyListSemanticState9, xqbVar10, z3, z, jm2VarStartRestartGroup, (i2111116 & 57344) | ((i316 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i317, jm2Var2, i2111112 | ((i316 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar10, z3, jm2Var2, (pqa.d << 6) | i2111115 | (i316 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar10, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111114 | (i2111113 & 7168) | (57344 & (i316 << 3)) | (i316 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy9, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    i23 = i317;
                    bVar3 = bVar2;
                    mVar3 = mVar2;
                    cVar3 = cVar2;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
                }
            }
            i5 |= d.c.k;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(bVar)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(mVar)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(cVar)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            if ((i4 & 4096) != 0) {
                i21 |= 384;
            } else if ((i3 & 384) == 0) {
                i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
            }
            if ((306783379 & i5) != 306783378) {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i2111118 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda10 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2111118 | ((i21 >> 3) & 112));
                int i2111119 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState10 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2111118 | (i2111119 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var10 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var10);
                    objRememberedValue = do2Var10;
                }
                int i21111110 = i5 & 112;
                int i21111111 = i5 & 7168;
                int i21111112 = i5 >> 6;
                int i21111113 = i21 << 21;
                int i318 = i5;
                int i319 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy10 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda10, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i21111112 & 458752) | (i21111112 & 3670016) | (29360128 & i21111113) | (i21111113 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar11 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda10, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda10, on8VarRememberLazyListSemanticState10, xqbVar11, z3, z, jm2VarStartRestartGroup, (i21111112 & 57344) | ((i318 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i319, jm2Var2, i2111118 | ((i318 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar11, z3, jm2Var2, (pqa.d << 6) | i21111111 | (i318 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar11, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111110 | (i2111119 & 7168) | (57344 & (i318 << 3)) | (i318 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy10, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i319;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            } else {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i21111114 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda11 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i21111114 | ((i21 >> 3) & 112));
                int i21111115 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState11 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i21111114 | (i21111115 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var11 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var11);
                    objRememberedValue = do2Var11;
                }
                int i21111116 = i5 & 112;
                int i21111117 = i5 & 7168;
                int i21111118 = i5 >> 6;
                int i21111119 = i21 << 21;
                int i3110 = i5;
                int i3111 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy11 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda11, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i21111118 & 458752) | (i21111118 & 3670016) | (29360128 & i21111119) | (i21111119 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar12 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda11, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda11, on8VarRememberLazyListSemanticState11, xqbVar12, z3, z, jm2VarStartRestartGroup, (i21111118 & 57344) | ((i3110 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i3111, jm2Var2, i21111114 | ((i3110 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar12, z3, jm2Var2, (pqa.d << 6) | i21111117 | (i3110 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar12, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111116 | (i21111115 & 7168) | (57344 & (i3110 << 3)) | (i3110 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy11, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i3111;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
            }
        }
        i5 |= gu1.l;
        if ((i4 & 16) != 0) {
            i5 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i5 |= i7;
        }
        if ((i4 & 32) != 0) {
            if ((i2 & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(cs5Var)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(bVar)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(mVar)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(cVar)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            if ((i4 & 4096) != 0) {
                i21 |= 384;
            } else if ((i3 & 384) == 0) {
                i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
            }
            if ((306783379 & i5) != 306783378) {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i211111110 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda12 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i211111110 | ((i21 >> 3) & 112));
                int i211111111 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState12 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i211111110 | (i211111111 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var12 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var12);
                    objRememberedValue = do2Var12;
                }
                int i211111112 = i5 & 112;
                int i211111113 = i5 & 7168;
                int i211111114 = i5 >> 6;
                int i211111115 = i21 << 21;
                int i3112 = i5;
                int i3113 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy12 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda12, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i211111114 & 458752) | (i211111114 & 3670016) | (29360128 & i211111115) | (i211111115 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar13 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda12, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda12, on8VarRememberLazyListSemanticState12, xqbVar13, z3, z, jm2VarStartRestartGroup, (i211111114 & 57344) | ((i3112 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i3113, jm2Var2, i211111110 | ((i3112 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar13, z3, jm2Var2, (pqa.d << 6) | i211111113 | (i3112 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar13, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111112 | (i211111111 & 7168) | (57344 & (i3112 << 3)) | (i3112 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy12, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i3113;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            } else {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    bVar2 = null;
                } else {
                    bVar2 = bVar;
                }
                if (i14 != 0) {
                    mVar2 = null;
                } else {
                    mVar2 = mVar;
                }
                if (i16 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i19 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i211111116 = (i5 >> 3) & 14;
                dm6<zn8> dm6VarRememberLazyListItemProviderLambda13 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i211111116 | ((i21 >> 3) & 112));
                int i211111117 = i5 >> 9;
                on8 on8VarRememberLazyListSemanticState13 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i211111116 | (i211111117 & 112));
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var13 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var13);
                    objRememberedValue = do2Var13;
                }
                int i211111118 = i5 & 112;
                int i211111119 = i5 & 7168;
                int i2111111110 = i5 >> 6;
                int i2111111111 = i21 << 21;
                int i3114 = i5;
                int i3115 = i22;
                wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy13 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda13, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2111111110 & 458752) | (i2111111110 & 3670016) | (29360128 & i2111111111) | (i2111111111 & 234881024) | (1879048192 & i5), 0);
                if (z2) {
                    xqbVar = xqb.Vertical;
                } else {
                    xqbVar = xqb.Horizontal;
                }
                xqb xqbVar14 = xqbVar;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda13, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda13, on8VarRememberLazyListSemanticState13, xqbVar14, z3, z, jm2VarStartRestartGroup, (i2111111110 & 57344) | ((i3114 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i3115, jm2Var2, i211111116 | ((i3114 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar14, z3, jm2Var2, (pqa.d << 6) | i211111119 | (i3114 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar14, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i211111118 | (i211111117 & 7168) | (57344 & (i3114 << 3)) | (i3114 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy13, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                i23 = i3115;
                bVar3 = bVar2;
                mVar3 = mVar2;
                cVar3 = cVar2;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
            }
        }
        i5 |= d.c.k;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(z3)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(i)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(bVar)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        i14 = i4 & 512;
        if (i14 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (jm2VarStartRestartGroup.changed(mVar)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i5 |= i15;
        }
        i16 = i4 & 1024;
        if (i16 != 0) {
            i17 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (jm2VarStartRestartGroup.changed(cVar)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i3 | i18;
        } else {
            i17 = i3;
        }
        i19 = i4 & 2048;
        if (i19 != 0) {
            i17 |= 48;
        } else if ((i3 & 48) == 0) {
            if (jm2VarStartRestartGroup.changed(eVar2)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i17 |= i20;
        }
        i21 = i17;
        if ((i4 & 4096) != 0) {
            i21 |= 384;
        } else if ((i3 & 384) == 0) {
            i21 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((306783379 & i5) != 306783378) {
            if (i10 != 0) {
                i22 = 0;
            } else {
                i22 = i;
            }
            if (i12 != 0) {
                bVar2 = null;
            } else {
                bVar2 = bVar;
            }
            if (i14 != 0) {
                mVar2 = null;
            } else {
                mVar2 = mVar;
            }
            if (i16 != 0) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            if (i19 != 0) {
                eVar3 = null;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
            }
            int i2111111112 = (i5 >> 3) & 14;
            dm6<zn8> dm6VarRememberLazyListItemProviderLambda14 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2111111112 | ((i21 >> 3) & 112));
            int i2111111113 = i5 >> 9;
            on8 on8VarRememberLazyListSemanticState14 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2111111112 | (i2111111113 & 112));
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var14 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var14);
                objRememberedValue = do2Var14;
            }
            int i2111111114 = i5 & 112;
            int i2111111115 = i5 & 7168;
            int i2111111116 = i5 >> 6;
            int i2111111117 = i21 << 21;
            int i3116 = i5;
            int i3117 = i22;
            wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy14 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda14, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i2111111116 & 458752) | (i2111111116 & 3670016) | (29360128 & i2111111117) | (i2111111117 & 234881024) | (1879048192 & i5), 0);
            if (z2) {
                xqbVar = xqb.Vertical;
            } else {
                xqbVar = xqb.Horizontal;
            }
            xqb xqbVar15 = xqbVar;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda14, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda14, on8VarRememberLazyListSemanticState14, xqbVar15, z3, z, jm2VarStartRestartGroup, (i2111111116 & 57344) | ((i3116 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i3117, jm2Var2, i2111111112 | ((i3116 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar15, z3, jm2Var2, (pqa.d << 6) | i2111111115 | (i3116 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar15, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i2111111114 | (i2111111113 & 7168) | (57344 & (i3116 << 3)) | (i3116 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy14, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            i23 = i3117;
            bVar3 = bVar2;
            mVar3 = mVar2;
            cVar3 = cVar2;
            eVar4 = eVar3;
        } else {
            if (i10 != 0) {
                i22 = 0;
            } else {
                i22 = i;
            }
            if (i12 != 0) {
                bVar2 = null;
            } else {
                bVar2 = bVar;
            }
            if (i14 != 0) {
                mVar2 = null;
            } else {
                mVar2 = mVar;
            }
            if (i16 != 0) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            if (i19 != 0) {
                eVar3 = null;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
            }
            int i2111111118 = (i5 >> 3) & 14;
            dm6<zn8> dm6VarRememberLazyListItemProviderLambda15 = bo8.rememberLazyListItemProviderLambda(ro8Var, gm6Var, jm2VarStartRestartGroup, i2111111118 | ((i21 >> 3) & 112));
            int i2111111119 = i5 >> 9;
            on8 on8VarRememberLazyListSemanticState15 = po8.rememberLazyListSemanticState(ro8Var, z2, jm2VarStartRestartGroup, i2111111118 | (i2111111119 & 112));
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var15 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var15);
                objRememberedValue = do2Var15;
            }
            int i21111111110 = i5 & 112;
            int i21111111111 = i5 & 7168;
            int i21111111112 = i5 >> 6;
            int i21111111113 = i21 << 21;
            int i3118 = i5;
            int i3119 = i22;
            wm6<en8, ku2, jy9> wm6VarRememberLazyListMeasurePolicy15 = rememberLazyListMeasurePolicy(dm6VarRememberLazyListItemProviderLambda15, ro8Var, cubVar, z, z2, i22, bVar2, cVar2, eVar3, mVar2, ((do2) objRememberedValue).getCoroutineScope(), (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), !((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue(), jm2VarStartRestartGroup, (65520 & i5) | (i21111111112 & 458752) | (i21111111112 & 3670016) | (29360128 & i21111111113) | (i21111111113 & 234881024) | (1879048192 & i5), 0);
            if (z2) {
                xqbVar = xqb.Vertical;
            } else {
                xqbVar = xqb.Horizontal;
            }
            xqb xqbVar16 = xqbVar;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberLazyListItemProviderLambda15, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar.then(ro8Var.getRemeasurementModifier$foundation_release()).then(ro8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberLazyListItemProviderLambda15, on8VarRememberLazyListSemanticState15, xqbVar16, z3, z, jm2VarStartRestartGroup, (i21111111112 & 57344) | ((i3118 << 6) & 458752)), tn8.rememberLazyListBeyondBoundsState(ro8Var, i3119, jm2Var2, i2111111118 | ((i3118 >> 18) & 112)), ro8Var.getBeyondBoundsInfo$foundation_release(), z, (ti8) jm2Var2.consume(yn2.getLocalLayoutDirection()), xqbVar16, z3, jm2Var2, (pqa.d << 6) | i21111111111 | (i3118 & 3670016)).then(ro8Var.getItemAnimator$foundation_release().getModifier()), ro8Var, xqbVar16, z3, z, cs5Var, ro8Var.getInternalInteractionSource$foundation_release(), null, jm2Var2, i21111111110 | (i2111111119 & 7168) | (57344 & (i3118 << 3)) | (i3118 & 458752), 64), ro8Var.getPrefetchState$foundation_release(), wm6VarRememberLazyListMeasurePolicy15, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            i23 = i3119;
            bVar3 = bVar2;
            mVar3 = mVar2;
            cVar3 = cVar2;
            eVar4 = eVar3;
        }
        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar, ro8Var, cubVar, z, z2, cs5Var, z3, i23, bVar3, mVar3, cVar3, eVar4, gm6Var, i2, i3, i4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    @rk2
    @u55
    private static final wm6<en8, ku2, jy9> rememberLazyListMeasurePolicy(dm6<? extends zn8> dm6Var, ro8 ro8Var, cub cubVar, boolean z, boolean z2, int i, om.b bVar, om.c cVar, c.e eVar, c.m mVar, r13 r13Var, ex6 ex6Var, boolean z3, jm2 jm2Var, int i2, int i3) {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1972347046, i2, i3, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:170)");
        }
        if (((i2 & 112) ^ 48) > 32 && jm2Var.changed(ro8Var)) {
            z4 = true;
        } else if ((i2 & 48) == 32) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z8 = z4 | ((((i2 & j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256) | ((((i2 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(z)) || (i2 & gu1.l) == 2048) | ((((57344 & i2) ^ CpioConstants.C_ISBLK) > 16384 && jm2Var.changed(z2)) || (i2 & CpioConstants.C_ISBLK) == 16384) | ((((3670016 & i2) ^ 1572864) > 1048576 && jm2Var.changed(bVar)) || (i2 & 1572864) == 1048576) | ((((29360128 & i2) ^ RecordingService.f) > 8388608 && jm2Var.changed(cVar)) || (i2 & RecordingService.f) == 8388608);
        if (((234881024 & i2) ^ 100663296) > 67108864 && jm2Var.changed(eVar)) {
            z5 = true;
        } else if ((100663296 & i2) == 67108864) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z9 = z8 | z5;
        if (((1879048192 & i2) ^ 805306368) > 536870912 && jm2Var.changed(mVar)) {
            z6 = true;
        } else if ((i2 & 805306368) == 536870912) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean zChanged = z6 | z9 | jm2Var.changed(ex6Var);
        if (((i3 & j.b) ^ 384) > 256 && jm2Var.changed(z3)) {
            z7 = true;
        } else if ((i3 & 384) == 256) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z10 = zChanged | z7;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z10 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new b(ro8Var, z2, cubVar, z, dm6Var, mVar, eVar, z3, i, r13Var, ex6Var, bVar, cVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        wm6<en8, ku2, jy9> wm6Var = (wm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return wm6Var;
    }
}
