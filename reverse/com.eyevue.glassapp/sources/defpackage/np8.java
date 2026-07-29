package defpackage;

import androidx.compose.foundation.layout.y;
import androidx.compose.ui.e;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGrid.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,118:1\n148#2:119\n148#2:120\n148#2:121\n488#3:122\n487#3,4:123\n491#3,2:130\n495#3:136\n1223#4,3:127\n1226#4,3:133\n487#5:132\n77#6:137\n77#6:138\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGrid.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt\n*L\n48#1:119\n56#1:120\n58#1:121\n63#1:122\n63#1:123,4\n63#1:130,2\n63#1:136\n63#1:127,3\n63#1:133,3\n63#1:132\n64#1:137\n94#1:138\n*E\n"})
public final class np8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ float F;
        public final /* synthetic */ float H;
        public final /* synthetic */ gm6<xp8, u1h> L;
        public final /* synthetic */ int M;
        public final /* synthetic */ int N;
        public final /* synthetic */ int Q;
        public final /* synthetic */ fq8 a;
        public final /* synthetic */ xqb b;
        public final /* synthetic */ em8 c;
        public final /* synthetic */ e d;
        public final /* synthetic */ cub e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(fq8 fq8Var, xqb xqbVar, em8 em8Var, e eVar, cub cubVar, boolean z, cs5 cs5Var, boolean z2, float f, float f2, gm6<? super xp8, u1h> gm6Var, int i, int i2, int i3) {
            super(2);
            this.a = fq8Var;
            this.b = xqbVar;
            this.c = em8Var;
            this.d = eVar;
            this.e = cubVar;
            this.f = z;
            this.m = cs5Var;
            this.C = z2;
            this.F = f;
            this.H = f2;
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
            np8.m3436LazyStaggeredGridLJWHXA8(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, jm2Var, oad.updateChangedFlags(this.M | 1), oad.updateChangedFlags(this.N), this.Q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0122  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:111:0x0136  */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:116:0x0142  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146  */
    /* JADX WARN: Code duplicated, block: B:121:0x0152  */
    /* JADX WARN: Code duplicated, block: B:127:0x0173  */
    /* JADX WARN: Code duplicated, block: B:129:0x017b  */
    /* JADX WARN: Code duplicated, block: B:136:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01be  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:165:0x021d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0333  */
    /* JADX WARN: Code duplicated, block: B:172:0x0348  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: LazyStaggeredGrid-LJWHXA8, reason: not valid java name */
    public static final void m3436LazyStaggeredGridLJWHXA8(@dza fq8 fq8Var, @dza xqb xqbVar, @dza em8 em8Var, @k1b e eVar, @k1b cub cubVar, boolean z, @k1b cs5 cs5Var, boolean z2, float f, float f2, @dza gm6<? super xp8, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2, int i3) {
        int i4;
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
        e eVar2;
        cub cubVarM420PaddingValues0680j_4;
        boolean z3;
        cs5 cs5VarFlingBehavior;
        boolean z4;
        int i17;
        float fM5426constructorimpl;
        float fM5426constructorimpl2;
        boolean z5;
        cub cubVar2;
        cs5 cs5Var2;
        float f3;
        int i18;
        e eVar3;
        Object objRememberedValue;
        jm2 jm2Var2;
        boolean z6;
        e eVar4;
        cub cubVar3;
        cs5 cs5Var3;
        boolean z7;
        float f4;
        float f5;
        i8e i8eVarEndRestartGroup;
        int i19;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(288295126);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(fq8Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(xqbVar) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? jm2VarStartRestartGroup.changed(em8Var) : jm2VarStartRestartGroup.changedInstance(em8Var) ? 256 : 128;
        }
        int i20 = i3 & 8;
        if (i20 == 0) {
            if ((i & gu1.l) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(eVar) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(cubVar)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= d.c.k;
                } else if ((i & d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(z)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((i & 1572864) != 0) {
                    if ((i3 & 64) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) {
                        i19 = 524288;
                    } else {
                        i19 = 1048576;
                    }
                    i4 |= i19;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(f)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 512;
                if (i13 != 0) {
                    i4 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i4 |= i14;
                }
                if ((i3 & 1024) != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                if ((i4 & 306783379) != 306783378 && (i15 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
                    jm2VarStartRestartGroup.skipToGroupEnd();
                    eVar4 = eVar;
                    cubVar3 = cubVar;
                    z6 = z;
                    cs5Var3 = cs5Var;
                    z7 = z2;
                    f4 = f;
                    jm2Var2 = jm2VarStartRestartGroup;
                    f5 = f2;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                        if (i20 != 0) {
                            eVar2 = e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        } else {
                            z3 = z;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i9 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i11 != 0) {
                            i17 = 0;
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            i17 = 0;
                            fM5426constructorimpl = f;
                        }
                        if (i13 != 0) {
                            fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                        } else {
                            fM5426constructorimpl2 = f2;
                        }
                        z5 = z4;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var2 = cs5VarFlingBehavior;
                        f3 = fM5426constructorimpl;
                        i18 = i4;
                        eVar3 = eVar2;
                    } else {
                        jm2VarStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                        }
                        eVar3 = eVar;
                        cubVar2 = cubVar;
                        z3 = z;
                        cs5Var2 = cs5Var;
                        z5 = z2;
                        f3 = f;
                        fM5426constructorimpl2 = f2;
                        i18 = i4;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                    }
                    int i21 = i18 & 14;
                    dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i21);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue == jm2.a.getEmpty()) {
                        do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var);
                        objRememberedValue = do2Var;
                    }
                    int i22 = i18 >> 6;
                    int i23 = i22 & 7168;
                    int i24 = i18 >> 9;
                    int i25 = i18;
                    boolean z8 = z3;
                    e eVar5 = eVar3;
                    wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i22 & j.b) | i21 | i23 | ((i18 << 9) & 57344) | (i24 & 458752) | (i24 & 3670016) | ((i18 << 18) & 234881024));
                    int i26 = i25 >> 12;
                    int i27 = i25 >> 3;
                    jm2Var2 = jm2VarStartRestartGroup;
                    dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar5.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z8, jm2VarStartRestartGroup, (i26 & 112) | i21), xqbVar, z5, z8, jm2VarStartRestartGroup, ((i25 << 6) & 7168) | (i24 & 57344) | (i25 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i21), fq8Var.getBeyondBoundsInfo$foundation_release(), z8, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i23 | ((i25 << 12) & 458752) | (3670016 & i27)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z8, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i26 & 7168) | ((i25 << 3) & 1008) | (i27 & 57344) | (i27 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE, jm2Var2, 0, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z8;
                    eVar4 = eVar5;
                    cubVar3 = cubVar2;
                    cs5Var3 = cs5Var2;
                    z7 = z5;
                    f4 = f3;
                    f5 = fM5426constructorimpl2;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(fq8Var, xqbVar, em8Var, eVar4, cubVar3, z6, cs5Var3, z7, f4, f5, gm6Var, i, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(z)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i4 |= i19;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(f)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            i13 = i3 & 512;
            if (i13 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            if ((i3 & 1024) != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                } else {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i28 = i18 & 14;
                dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda2 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i28);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var2 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var2);
                    objRememberedValue = do2Var2;
                }
                int i29 = i18 >> 6;
                int i210 = i29 & 7168;
                int i211 = i18 >> 9;
                int i212 = i18;
                boolean z9 = z3;
                e eVar6 = eVar3;
                wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE2 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda2, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i29 & j.b) | i28 | i210 | ((i18 << 9) & 57344) | (i211 & 458752) | (i211 & 3670016) | ((i18 << 18) & 234881024));
                int i213 = i212 >> 12;
                int i214 = i212 >> 3;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda2, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar6.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda2, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z9, jm2VarStartRestartGroup, (i213 & 112) | i28), xqbVar, z5, z9, jm2VarStartRestartGroup, ((i212 << 6) & 7168) | (i211 & 57344) | (i212 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i28), fq8Var.getBeyondBoundsInfo$foundation_release(), z9, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i210 | ((i212 << 12) & 458752) | (3670016 & i214)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z9, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i213 & 7168) | ((i212 << 3) & 1008) | (i214 & 57344) | (i214 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE2, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z9;
                eVar4 = eVar6;
                cubVar3 = cubVar2;
                cs5Var3 = cs5Var2;
                z7 = z5;
                f4 = f3;
                f5 = fM5426constructorimpl2;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                } else {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i215 = i18 & 14;
                dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda3 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i215);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var3 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var3);
                    objRememberedValue = do2Var3;
                }
                int i216 = i18 >> 6;
                int i217 = i216 & 7168;
                int i218 = i18 >> 9;
                int i219 = i18;
                boolean z10 = z3;
                e eVar7 = eVar3;
                wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE3 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda3, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i216 & j.b) | i215 | i217 | ((i18 << 9) & 57344) | (i218 & 458752) | (i218 & 3670016) | ((i18 << 18) & 234881024));
                int i2110 = i219 >> 12;
                int i2111 = i219 >> 3;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda3, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar7.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda3, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z10, jm2VarStartRestartGroup, (i2110 & 112) | i215), xqbVar, z5, z10, jm2VarStartRestartGroup, ((i219 << 6) & 7168) | (i218 & 57344) | (i219 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i215), fq8Var.getBeyondBoundsInfo$foundation_release(), z10, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i217 | ((i219 << 12) & 458752) | (3670016 & i2111)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z10, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i2110 & 7168) | ((i219 << 3) & 1008) | (i2111 & 57344) | (i2111 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE3, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z10;
                eVar4 = eVar7;
                cubVar3 = cubVar2;
                cs5Var3 = cs5Var2;
                z7 = z5;
                f4 = f3;
                f5 = fM5426constructorimpl2;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(fq8Var, xqbVar, em8Var, eVar4, cubVar3, z6, cs5Var3, z7, f4, f5, gm6Var, i, i2, i3));
            }
        }
        i4 |= gu1.l;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(cubVar)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= d.c.k;
            } else if ((i & d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(z)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i4 |= i19;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(f)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            i13 = i3 & 512;
            if (i13 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            if ((i3 & 1024) != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            if ((i4 & 306783379) != 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                } else {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i2112 = i18 & 14;
                dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda4 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i2112);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var4 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var4);
                    objRememberedValue = do2Var4;
                }
                int i2113 = i18 >> 6;
                int i2114 = i2113 & 7168;
                int i2115 = i18 >> 9;
                int i2116 = i18;
                boolean z11 = z3;
                e eVar8 = eVar3;
                wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE4 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda4, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i2113 & j.b) | i2112 | i2114 | ((i18 << 9) & 57344) | (i2115 & 458752) | (i2115 & 3670016) | ((i18 << 18) & 234881024));
                int i2117 = i2116 >> 12;
                int i2118 = i2116 >> 3;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda4, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar8.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda4, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z11, jm2VarStartRestartGroup, (i2117 & 112) | i2112), xqbVar, z5, z11, jm2VarStartRestartGroup, ((i2116 << 6) & 7168) | (i2115 & 57344) | (i2116 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i2112), fq8Var.getBeyondBoundsInfo$foundation_release(), z11, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i2114 | ((i2116 << 12) & 458752) | (3670016 & i2118)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z11, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i2117 & 7168) | ((i2116 << 3) & 1008) | (i2118 & 57344) | (i2118 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE4, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z11;
                eVar4 = eVar8;
                cubVar3 = cubVar2;
                cs5Var3 = cs5Var2;
                z7 = z5;
                f4 = f3;
                f5 = fM5426constructorimpl2;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                } else {
                    if (i20 != 0) {
                        eVar2 = e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    } else {
                        z3 = z;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i9 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i11 != 0) {
                        i17 = 0;
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        i17 = 0;
                        fM5426constructorimpl = f;
                    }
                    if (i13 != 0) {
                        fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                    } else {
                        fM5426constructorimpl2 = f2;
                    }
                    z5 = z4;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var2 = cs5VarFlingBehavior;
                    f3 = fM5426constructorimpl;
                    i18 = i4;
                    eVar3 = eVar2;
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i2119 = i18 & 14;
                dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda5 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i2119);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    do2 do2Var5 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var5);
                    objRememberedValue = do2Var5;
                }
                int i21110 = i18 >> 6;
                int i21111 = i21110 & 7168;
                int i21112 = i18 >> 9;
                int i21113 = i18;
                boolean z12 = z3;
                e eVar9 = eVar3;
                wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE5 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda5, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i21110 & j.b) | i2119 | i21111 | ((i18 << 9) & 57344) | (i21112 & 458752) | (i21112 & 3670016) | ((i18 << 18) & 234881024));
                int i21114 = i21113 >> 12;
                int i21115 = i21113 >> 3;
                jm2Var2 = jm2VarStartRestartGroup;
                dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda5, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar9.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda5, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z12, jm2VarStartRestartGroup, (i21114 & 112) | i2119), xqbVar, z5, z12, jm2VarStartRestartGroup, ((i21113 << 6) & 7168) | (i21112 & 57344) | (i21113 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i2119), fq8Var.getBeyondBoundsInfo$foundation_release(), z12, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i21111 | ((i21113 << 12) & 458752) | (3670016 & i21115)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z12, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i21114 & 7168) | ((i21113 << 3) & 1008) | (i21115 & 57344) | (i21115 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE5, jm2Var2, 0, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z12;
                eVar4 = eVar9;
                cubVar3 = cubVar2;
                cs5Var3 = cs5Var2;
                z7 = z5;
                f4 = f3;
                f5 = fM5426constructorimpl2;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(fq8Var, xqbVar, em8Var, eVar4, cubVar3, z6, cs5Var3, z7, f4, f5, gm6Var, i, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= d.c.k;
        } else if ((i & d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(z)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i4 |= i8;
        }
        if ((i & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i19 = 524288;
            } else {
                i19 = 524288;
            }
            i4 |= i19;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= RecordingService.f;
        } else if ((i & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(f)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i4 |= i12;
        }
        i13 = i3 & 512;
        if (i13 != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (jm2VarStartRestartGroup.changed(f2)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i4 |= i14;
        }
        if ((i3 & 1024) != 0) {
            i15 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i2 | i16;
        } else {
            i15 = i2;
        }
        if ((i4 & 306783379) != 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i20 != 0) {
                    eVar2 = e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar;
                }
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i9 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i11 != 0) {
                    i17 = 0;
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    i17 = 0;
                    fM5426constructorimpl = f;
                }
                if (i13 != 0) {
                    fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                } else {
                    fM5426constructorimpl2 = f2;
                }
                z5 = z4;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                f3 = fM5426constructorimpl;
                i18 = i4;
                eVar3 = eVar2;
            } else {
                if (i20 != 0) {
                    eVar2 = e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar;
                }
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i9 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i11 != 0) {
                    i17 = 0;
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    i17 = 0;
                    fM5426constructorimpl = f;
                }
                if (i13 != 0) {
                    fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                } else {
                    fM5426constructorimpl2 = f2;
                }
                z5 = z4;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                f3 = fM5426constructorimpl;
                i18 = i4;
                eVar3 = eVar2;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
            }
            int i21116 = i18 & 14;
            dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda6 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i21116);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var6 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var6);
                objRememberedValue = do2Var6;
            }
            int i21117 = i18 >> 6;
            int i21118 = i21117 & 7168;
            int i21119 = i18 >> 9;
            int i211110 = i18;
            boolean z13 = z3;
            e eVar10 = eVar3;
            wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE6 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda6, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i21117 & j.b) | i21116 | i21118 | ((i18 << 9) & 57344) | (i21119 & 458752) | (i21119 & 3670016) | ((i18 << 18) & 234881024));
            int i211111 = i211110 >> 12;
            int i211112 = i211110 >> 3;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda6, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar10.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda6, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z13, jm2VarStartRestartGroup, (i211111 & 112) | i21116), xqbVar, z5, z13, jm2VarStartRestartGroup, ((i211110 << 6) & 7168) | (i21119 & 57344) | (i211110 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i21116), fq8Var.getBeyondBoundsInfo$foundation_release(), z13, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i21118 | ((i211110 << 12) & 458752) | (3670016 & i211112)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z13, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i211111 & 7168) | ((i211110 << 3) & 1008) | (i211112 & 57344) | (i211112 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE6, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z13;
            eVar4 = eVar10;
            cubVar3 = cubVar2;
            cs5Var3 = cs5Var2;
            z7 = z5;
            f4 = f3;
            f5 = fM5426constructorimpl2;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i20 != 0) {
                    eVar2 = e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar;
                }
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i9 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i11 != 0) {
                    i17 = 0;
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    i17 = 0;
                    fM5426constructorimpl = f;
                }
                if (i13 != 0) {
                    fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                } else {
                    fM5426constructorimpl2 = f2;
                }
                z5 = z4;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                f3 = fM5426constructorimpl;
                i18 = i4;
                eVar3 = eVar2;
            } else {
                if (i20 != 0) {
                    eVar2 = e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar;
                }
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i9 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i11 != 0) {
                    i17 = 0;
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    i17 = 0;
                    fM5426constructorimpl = f;
                }
                if (i13 != 0) {
                    fM5426constructorimpl2 = yf4.m5426constructorimpl(i17);
                } else {
                    fM5426constructorimpl2 = f2;
                }
                z5 = z4;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var2 = cs5VarFlingBehavior;
                f3 = fM5426constructorimpl;
                i18 = i4;
                eVar3 = eVar2;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(288295126, i18, i15, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
            }
            int i211113 = i18 & 14;
            dm6<ip8> dm6VarRememberStaggeredGridItemProviderLambda7 = kp8.rememberStaggeredGridItemProviderLambda(fq8Var, gm6Var, jm2VarStartRestartGroup, ((i15 << 3) & 112) | i211113);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var7 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var7);
                objRememberedValue = do2Var7;
            }
            int i211114 = i18 >> 6;
            int i211115 = i211114 & 7168;
            int i211116 = i18 >> 9;
            int i211117 = i18;
            boolean z14 = z3;
            e eVar11 = eVar3;
            wm6<en8, ku2, up8> wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE7 = sp8.m4423rememberStaggeredGridMeasurePolicyqKj4JfE(fq8Var, dm6VarRememberStaggeredGridItemProviderLambda7, cubVar2, z3, xqbVar, f3, fM5426constructorimpl2, ((do2) objRememberedValue).getCoroutineScope(), em8Var, (ex6) jm2VarStartRestartGroup.consume(yn2.getLocalGraphicsContext()), jm2VarStartRestartGroup, (i211114 & j.b) | i211113 | i211115 | ((i18 << 9) & 57344) | (i211116 & 458752) | (i211116 & 3670016) | ((i18 << 18) & 234881024));
            int i211118 = i211117 >> 12;
            int i211119 = i211117 >> 3;
            jm2Var2 = jm2VarStartRestartGroup;
            dn8.LazyLayout(dm6VarRememberStaggeredGridItemProviderLambda7, k9e.scrollingContainer(sm8.lazyLayoutBeyondBoundsModifier(androidx.compose.foundation.lazy.layout.d.lazyLayoutSemantics(eVar11.then(fq8Var.getRemeasurementModifier$foundation_release()).then(fq8Var.getAwaitLayoutModifier$foundation_release()), dm6VarRememberStaggeredGridItemProviderLambda7, bq8.rememberLazyStaggeredGridSemanticState(fq8Var, z14, jm2VarStartRestartGroup, (i211118 & 112) | i211113), xqbVar, z5, z14, jm2VarStartRestartGroup, ((i211117 << 6) & 7168) | (i211116 & 57344) | (i211117 & 458752)), bp8.rememberLazyStaggeredGridBeyondBoundsState(fq8Var, jm2VarStartRestartGroup, i211113), fq8Var.getBeyondBoundsInfo$foundation_release(), z14, (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection()), xqbVar, z5, jm2VarStartRestartGroup, (pqa.d << 6) | i211115 | ((i211117 << 12) & 458752) | (3670016 & i211119)).then(fq8Var.getItemAnimator$foundation_release().getModifier()), fq8Var, xqbVar, z5, z14, cs5Var2, fq8Var.getMutableInteractionSource$foundation_release(), null, jm2VarStartRestartGroup, (i211118 & 7168) | ((i211117 << 3) & 1008) | (i211119 & 57344) | (i211119 & 458752), 64), fq8Var.getPrefetchState$foundation_release(), wm6VarM4423rememberStaggeredGridMeasurePolicyqKj4JfE7, jm2Var2, 0, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z14;
            eVar4 = eVar11;
            cubVar3 = cubVar2;
            cs5Var3 = cs5Var2;
            z7 = z5;
            f4 = f3;
            f5 = fM5426constructorimpl2;
        }
        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(fq8Var, xqbVar, em8Var, eVar4, cubVar3, z6, cs5Var3, z7, f4, f5, gm6Var, i, i2, i3));
        }
    }
}
