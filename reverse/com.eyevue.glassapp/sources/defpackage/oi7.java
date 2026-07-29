package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,268:1\n1223#2,6:269\n1223#2,6:275\n124#3,6:281\n131#3,5:296\n136#3:307\n138#3:310\n289#4,9:287\n298#4,2:308\n4032#5,6:301\n*S KotlinDebug\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n*L\n154#1:269,6\n246#1:275,6\n256#1:281,6\n256#1:296,5\n256#1:307\n256#1:310\n256#1:287,9\n256#1:308,2\n256#1:301,6\n*E\n"})
public final class oi7 {

    public static final class a implements iy9 {
        public static final a a = new a();

        /* JADX INFO: renamed from: oi7$a$a, reason: collision with other inner class name */
        public static final class C0581a extends ah8 implements gm6<t.a, u1h> {
            public static final C0581a a = new C0581a();

            public C0581a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            return n.layout$default(nVar, ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j), null, C0581a.a, 4, null);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ vvb a;
        public final /* synthetic */ String b;
        public final /* synthetic */ e c;
        public final /* synthetic */ om d;
        public final /* synthetic */ rw2 e;
        public final /* synthetic */ float f;
        public final /* synthetic */ j92 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(vvb vvbVar, String str, e eVar, om omVar, rw2 rw2Var, float f, j92 j92Var, int i, int i2) {
            super(2);
            this.a = vvbVar;
            this.b = str;
            this.c = eVar;
            this.d = omVar;
            this.e = rw2Var;
            this.f = f;
            this.m = j92Var;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            oi7.Image(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class c extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.a = str;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.setContentDescription(dfeVar, this.a);
            afe.m127setRolekuIjeqM(dfeVar, asd.b.m774getImageo7Vup1c());
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @qz3(level = uz3.HIDDEN, message = "Consider usage of the Image composable that consumes an optional FilterQuality parameter", replaceWith = @bkd(expression = "Image(bitmap, contentDescription, modifier, alignment, contentScale, alpha, colorFilter, DefaultFilterQuality)", imports = {"androidx.compose.foundation", "androidx.compose.ui.graphics.DefaultAlpha", "androidx.compose.ui.Alignment", "androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality", "androidx.compose.ui.layout.ContentScale.Fit"}))
    @rk2
    public static final /* synthetic */ void Image(uf7 uf7Var, String str, e eVar, om omVar, rw2 rw2Var, float f, j92 j92Var, jm2 jm2Var, int i, int i2) {
        e eVar2 = (i2 & 4) != 0 ? e.m0 : eVar;
        om center = (i2 & 8) != 0 ? om.a.getCenter() : omVar;
        rw2 fit = (i2 & 16) != 0 ? rw2.a.getFit() : rw2Var;
        float f2 = (i2 & 32) != 0 ? 1.0f : f;
        j92 j92Var2 = (i2 & 64) != 0 ? null : j92Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-2123228673, i, -1, "androidx.compose.foundation.Image (Image.kt:95)");
        }
        m3583Image5hnEew(uf7Var, str, eVar2, center, fit, f2, j92Var2, yj5.b.m5457getLowfv9h1I(), jm2Var, i & 4194302, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: Image-5h-nEew, reason: not valid java name */
    public static final void m3583Image5hnEew(@dza uf7 uf7Var, @k1b String str, @k1b e eVar, @k1b om omVar, @k1b rw2 rw2Var, float f, @k1b j92 j92Var, int i, @k1b jm2 jm2Var, int i2, int i3) {
        e eVar2 = (i3 & 4) != 0 ? e.m0 : eVar;
        om center = (i3 & 8) != 0 ? om.a.getCenter() : omVar;
        rw2 fit = (i3 & 16) != 0 ? rw2.a.getFit() : rw2Var;
        float f2 = (i3 & 32) != 0 ? 1.0f : f;
        j92 j92Var2 = (i3 & 64) != 0 ? null : j92Var;
        int iM5076getDefaultFilterQualityfv9h1I = (i3 & 128) != 0 ? wh4.v.m5076getDefaultFilterQualityfv9h1I() : i;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1396260732, i2, -1, "androidx.compose.foundation.Image (Image.kt:152)");
        }
        boolean zChanged = jm2Var.changed(uf7Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = x11.m5160BitmapPainterQZhYCtY$default(uf7Var, 0L, 0L, iM5076getDefaultFilterQualityfv9h1I, 6, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        Image((w11) objRememberedValue, str, eVar2, center, fit, f2, j92Var2, jm2Var, 4194288 & i2, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Image(@dza jj7 jj7Var, @k1b String str, @k1b e eVar, @k1b om omVar, @k1b rw2 rw2Var, float f, @k1b j92 j92Var, @k1b jm2 jm2Var, int i, int i2) {
        e eVar2 = (i2 & 4) != 0 ? e.m0 : eVar;
        om center = (i2 & 8) != 0 ? om.a.getCenter() : omVar;
        rw2 fit = (i2 & 16) != 0 ? rw2.a.getFit() : rw2Var;
        float f2 = (i2 & 32) != 0 ? 1.0f : f;
        j92 j92Var2 = (i2 & 64) != 0 ? null : j92Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1595907091, i, -1, "androidx.compose.foundation.Image (Image.kt:197)");
        }
        Image(qbh.rememberVectorPainter(jj7Var, jm2Var, i & 14), str, eVar2, center, fit, f2, j92Var2, jm2Var, pbh.o | (i & 112) | (i & j.b) | (i & 7168) | (57344 & i) | (458752 & i) | (i & 3670016), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0197  */
    /* JADX WARN: Code duplicated, block: B:119:0x019b  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0110  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Image(@dza vvb vvbVar, @k1b String str, @k1b e eVar, @k1b om omVar, @k1b rw2 rw2Var, float f, @k1b j92 j92Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        e eVar2;
        int i4;
        om omVar2;
        int i5;
        int i6;
        rw2 rw2Var2;
        int i7;
        int i8;
        float f2;
        int i9;
        int i10;
        j92 j92Var2;
        int i11;
        om center;
        rw2 fit;
        float f3;
        e eVarSemantics$default;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        om omVar3;
        rw2 rw2Var3;
        e eVar3;
        j92 j92Var3;
        float f4;
        boolean z;
        Object objRememberedValue;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1142754848);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(vvbVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & gu1.l) == 0) {
                    omVar2 = omVar;
                    if (jm2VarStartRestartGroup.changed(omVar2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & CpioConstants.C_ISBLK) == 0) {
                        rw2Var2 = rw2Var;
                        if (jm2VarStartRestartGroup.changed(rw2Var2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            f2 = f;
                            if (jm2VarStartRestartGroup.changed(f2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 64;
                        if (i10 != 0) {
                            i3 |= 1572864;
                            j92Var2 = j92Var;
                        } else {
                            j92Var2 = j92Var;
                            if ((i & 1572864) == 0) {
                                if (jm2VarStartRestartGroup.changed(j92Var2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                                i3 |= i11;
                            }
                        }
                        if ((i3 & 599187) != 599186 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar3 = eVar2;
                            omVar3 = omVar2;
                            rw2Var3 = rw2Var2;
                            j92Var3 = j92Var2;
                            f4 = f2;
                        } else {
                            if (i12 != 0) {
                                eVar2 = e.m0;
                            }
                            if (i4 != 0) {
                                center = om.a.getCenter();
                            } else {
                                center = omVar2;
                            }
                            if (i6 != 0) {
                                fit = rw2.a.getFit();
                            } else {
                                fit = rw2Var2;
                            }
                            if (i8 != 0) {
                                f3 = 1.0f;
                            } else {
                                f3 = f2;
                            }
                            if (i10 != 0) {
                                j92Var2 = null;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                            }
                            if (str != null) {
                                jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                                e.a aVar = e.m0;
                                if ((i3 & 112) == 32) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                                if (!z || objRememberedValue == jm2.a.getEmpty()) {
                                    objRememberedValue = new c(str);
                                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                eVarSemantics$default = pee.semantics$default(aVar, false, (gm6) objRememberedValue, 1, null);
                                jm2VarStartRestartGroup.endReplaceGroup();
                            } else {
                                jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                                jm2VarStartRestartGroup.endReplaceGroup();
                                eVarSemantics$default = e.m0;
                            }
                            e eVarPaint$default = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                            a aVar2 = a.a;
                            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                            e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default);
                            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                            hm2.a aVar3 = hm2.p;
                            constructor = aVar3.getConstructor();
                            if (jm2VarStartRestartGroup.getApplier() == null) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(constructor);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar2, aVar3.getSetMeasurePolicy());
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar3.getSetResolvedCompositionLocals());
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar3.getSetModifier());
                            setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                            if (!jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            omVar3 = center;
                            float f5 = f3;
                            rw2Var3 = fit;
                            eVar3 = eVar2;
                            j92Var3 = j92Var2;
                            f4 = f5;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                        }
                    }
                    i3 |= d.c.k;
                    f2 = f;
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        j92Var2 = j92Var;
                    } else {
                        j92Var2 = j92Var;
                        if ((i & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(j92Var2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar4 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar4, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default2 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar5 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default2);
                        wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar6 = hm2.p;
                        constructor = aVar6.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar5, aVar6.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar6.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar6.getSetModifier());
                        setCompositeKeyHash = aVar6.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f6 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f6;
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar7 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar7, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default3 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar8 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default3);
                        wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar9 = hm2.p;
                        constructor = aVar9.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar8, aVar9.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar9.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar9.getSetModifier());
                        setCompositeKeyHash = aVar9.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f7 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f7;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                    }
                }
                i3 |= CpioConstants.C_ISBLK;
                rw2Var2 = rw2Var;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        j92Var2 = j92Var;
                    } else {
                        j92Var2 = j92Var;
                        if ((i & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(j92Var2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar10 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar10, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default4 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar11 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default4);
                        wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar12 = hm2.p;
                        constructor = aVar12.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11, aVar12.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar12.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier4, aVar12.getSetModifier());
                        setCompositeKeyHash = aVar12.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f8 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f8;
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar13 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar13, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default5 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar14 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default5);
                        wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar15 = hm2.p;
                        constructor = aVar15.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar14, aVar15.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar15.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar15.getSetModifier());
                        setCompositeKeyHash = aVar15.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f9 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f9;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                    }
                }
                i3 |= d.c.k;
                f2 = f;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar16 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar16, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default6 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar17 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default6);
                    wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar18 = hm2.p;
                    constructor = aVar18.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar17, aVar18.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar18.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier6, aVar18.getSetModifier());
                    setCompositeKeyHash = aVar18.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f10 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f10;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar19 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar19, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default7 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar110 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default7);
                    wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar111 = hm2.p;
                    constructor = aVar111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar110, aVar111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar111.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar111.getSetModifier());
                    setCompositeKeyHash = aVar111.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f11 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f11;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= gu1.l;
            omVar2 = omVar;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    rw2Var2 = rw2Var;
                    if (jm2VarStartRestartGroup.changed(rw2Var2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        j92Var2 = j92Var;
                    } else {
                        j92Var2 = j92Var;
                        if ((i & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(j92Var2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar112 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar112, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default8 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar113 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier8 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default8);
                        wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar114 = hm2.p;
                        constructor = aVar114.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar113, aVar114.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap8, aVar114.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier8, aVar114.getSetModifier());
                        setCompositeKeyHash = aVar114.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f12 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f12;
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar115 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar115, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default9 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar116 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier9 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default9);
                        wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar117 = hm2.p;
                        constructor = aVar117.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar116, aVar117.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar117.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier9, aVar117.getSetModifier());
                        setCompositeKeyHash = aVar117.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f13 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f13;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                    }
                }
                i3 |= d.c.k;
                f2 = f;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar118 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar118, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default10 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar119 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier10 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default10);
                    wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1110 = hm2.p;
                    constructor = aVar1110.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar119, aVar1110.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap10, aVar1110.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier10, aVar1110.getSetModifier());
                    setCompositeKeyHash = aVar1110.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f14 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f14;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar1111 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar1111, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default11 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar1112 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier11 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default11);
                    wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1113 = hm2.p;
                    constructor = aVar1113.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1112, aVar1113.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar1113.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier11, aVar1113.getSetModifier());
                    setCompositeKeyHash = aVar1113.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f15 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f15;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            rw2Var2 = rw2Var;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar1114 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar1114, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default12 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar1115 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier12 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default12);
                    wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1116 = hm2.p;
                    constructor = aVar1116.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1115, aVar1116.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap12, aVar1116.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier12, aVar1116.getSetModifier());
                    setCompositeKeyHash = aVar1116.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f16 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f16;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar1117 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar1117, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default13 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar1118 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier13 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default13);
                    wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1119 = hm2.p;
                    constructor = aVar1119.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1118, aVar1119.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar1119.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier13, aVar1119.getSetModifier());
                    setCompositeKeyHash = aVar1119.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f17 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f17;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= d.c.k;
            f2 = f;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                j92Var2 = j92Var;
            } else {
                j92Var2 = j92Var;
                if ((i & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(j92Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar11110 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar11110, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default14 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar11111 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier14 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default14);
                wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar11112 = hm2.p;
                constructor = aVar11112.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11111, aVar11112.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap14, aVar11112.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier14, aVar11112.getSetModifier());
                setCompositeKeyHash = aVar11112.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f18 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f18;
            } else {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar11113 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar11113, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default15 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar11114 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier15 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default15);
                wn2 currentCompositionLocalMap15 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar11115 = hm2.p;
                constructor = aVar11115.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11114, aVar11115.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap15, aVar11115.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier15, aVar11115.getSetModifier());
                setCompositeKeyHash = aVar11115.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f19 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f19;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & gu1.l) == 0) {
                omVar2 = omVar;
                if (jm2VarStartRestartGroup.changed(omVar2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    rw2Var2 = rw2Var;
                    if (jm2VarStartRestartGroup.changed(rw2Var2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        j92Var2 = j92Var;
                    } else {
                        j92Var2 = j92Var;
                        if ((i & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(j92Var2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar11116 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar11116, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default16 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar11117 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier16 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default16);
                        wn2 currentCompositionLocalMap16 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar11118 = hm2.p;
                        constructor = aVar11118.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11117, aVar11118.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap16, aVar11118.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier16, aVar11118.getSetModifier());
                        setCompositeKeyHash = aVar11118.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f110 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f110;
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.m0;
                        }
                        if (i4 != 0) {
                            center = om.a.getCenter();
                        } else {
                            center = omVar2;
                        }
                        if (i6 != 0) {
                            fit = rw2.a.getFit();
                        } else {
                            fit = rw2Var2;
                        }
                        if (i8 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i10 != 0) {
                            j92Var2 = null;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                        }
                        if (str != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                            e.a aVar11119 = e.m0;
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new c(str);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            eVarSemantics$default = pee.semantics$default(aVar11119, false, (gm6) objRememberedValue, 1, null);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                            jm2VarStartRestartGroup.endReplaceGroup();
                            eVarSemantics$default = e.m0;
                        }
                        e eVarPaint$default17 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                        a aVar111110 = a.a;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        e eVarMaterializeModifier17 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default17);
                        wn2 currentCompositionLocalMap17 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar111111 = hm2.p;
                        constructor = aVar111111.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111110, aVar111111.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap17, aVar111111.getSetResolvedCompositionLocals());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier17, aVar111111.getSetModifier());
                        setCompositeKeyHash = aVar111111.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        omVar3 = center;
                        float f111 = f3;
                        rw2Var3 = fit;
                        eVar3 = eVar2;
                        j92Var3 = j92Var2;
                        f4 = f111;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                    }
                }
                i3 |= d.c.k;
                f2 = f;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar111112 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar111112, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default18 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar111113 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier18 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default18);
                    wn2 currentCompositionLocalMap18 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar111114 = hm2.p;
                    constructor = aVar111114.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111113, aVar111114.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap18, aVar111114.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier18, aVar111114.getSetModifier());
                    setCompositeKeyHash = aVar111114.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f112 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f112;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar111115 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar111115, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default19 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar111116 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier19 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default19);
                    wn2 currentCompositionLocalMap19 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar111117 = hm2.p;
                    constructor = aVar111117.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111116, aVar111117.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap19, aVar111117.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier19, aVar111117.getSetModifier());
                    setCompositeKeyHash = aVar111117.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f113 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f113;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            rw2Var2 = rw2Var;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar111118 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar111118, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default110 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar111119 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default110);
                    wn2 currentCompositionLocalMap110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1111110 = hm2.p;
                    constructor = aVar1111110.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111119, aVar1111110.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap110, aVar1111110.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier110, aVar1111110.getSetModifier());
                    setCompositeKeyHash = aVar1111110.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f114 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f114;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar1111111 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar1111111, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default111 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar1111112 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default111);
                    wn2 currentCompositionLocalMap111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar1111113 = hm2.p;
                    constructor = aVar1111113.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1111112, aVar1111113.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap111, aVar1111113.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier111, aVar1111113.getSetModifier());
                    setCompositeKeyHash = aVar1111113.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f115 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f115;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= d.c.k;
            f2 = f;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                j92Var2 = j92Var;
            } else {
                j92Var2 = j92Var;
                if ((i & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(j92Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar1111114 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar1111114, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default112 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar1111115 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier112 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default112);
                wn2 currentCompositionLocalMap112 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar1111116 = hm2.p;
                constructor = aVar1111116.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1111115, aVar1111116.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap112, aVar1111116.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier112, aVar1111116.getSetModifier());
                setCompositeKeyHash = aVar1111116.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f116 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f116;
            } else {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar1111117 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar1111117, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default113 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar1111118 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier113 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default113);
                wn2 currentCompositionLocalMap113 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar1111119 = hm2.p;
                constructor = aVar1111119.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1111118, aVar1111119.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap113, aVar1111119.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier113, aVar1111119.getSetModifier());
                setCompositeKeyHash = aVar1111119.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f117 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f117;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
            }
        }
        i3 |= gu1.l;
        omVar2 = omVar;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                rw2Var2 = rw2Var;
                if (jm2VarStartRestartGroup.changed(rw2Var2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    j92Var2 = j92Var;
                } else {
                    j92Var2 = j92Var;
                    if ((i & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(j92Var2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar11111110 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar11111110, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default114 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar11111111 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier114 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default114);
                    wn2 currentCompositionLocalMap114 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar11111112 = hm2.p;
                    constructor = aVar11111112.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11111111, aVar11111112.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap114, aVar11111112.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier114, aVar11111112.getSetModifier());
                    setCompositeKeyHash = aVar11111112.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f118 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f118;
                } else {
                    if (i12 != 0) {
                        eVar2 = e.m0;
                    }
                    if (i4 != 0) {
                        center = om.a.getCenter();
                    } else {
                        center = omVar2;
                    }
                    if (i6 != 0) {
                        fit = rw2.a.getFit();
                    } else {
                        fit = rw2Var2;
                    }
                    if (i8 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i10 != 0) {
                        j92Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                    }
                    if (str != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                        e.a aVar11111113 = e.m0;
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new c(str);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        eVarSemantics$default = pee.semantics$default(aVar11111113, false, (gm6) objRememberedValue, 1, null);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                        jm2VarStartRestartGroup.endReplaceGroup();
                        eVarSemantics$default = e.m0;
                    }
                    e eVarPaint$default115 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                    a aVar11111114 = a.a;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    e eVarMaterializeModifier115 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default115);
                    wn2 currentCompositionLocalMap115 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar11111115 = hm2.p;
                    constructor = aVar11111115.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11111114, aVar11111115.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap115, aVar11111115.getSetResolvedCompositionLocals());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier115, aVar11111115.getSetModifier());
                    setCompositeKeyHash = aVar11111115.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    omVar3 = center;
                    float f119 = f3;
                    rw2Var3 = fit;
                    eVar3 = eVar2;
                    j92Var3 = j92Var2;
                    f4 = f119;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
                }
            }
            i3 |= d.c.k;
            f2 = f;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                j92Var2 = j92Var;
            } else {
                j92Var2 = j92Var;
                if ((i & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(j92Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar11111116 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar11111116, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default116 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar11111117 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier116 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default116);
                wn2 currentCompositionLocalMap116 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar11111118 = hm2.p;
                constructor = aVar11111118.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar11111117, aVar11111118.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap116, aVar11111118.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier116, aVar11111118.getSetModifier());
                setCompositeKeyHash = aVar11111118.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f1110 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f1110;
            } else {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar11111119 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar11111119, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default117 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar111111110 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier117 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default117);
                wn2 currentCompositionLocalMap117 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar111111111 = hm2.p;
                constructor = aVar111111111.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111111110, aVar111111111.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap117, aVar111111111.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier117, aVar111111111.getSetModifier());
                setCompositeKeyHash = aVar111111111.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f1111 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f1111;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        rw2Var2 = rw2Var;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                j92Var2 = j92Var;
            } else {
                j92Var2 = j92Var;
                if ((i & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(j92Var2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar111111112 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar111111112, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default118 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar111111113 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier118 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default118);
                wn2 currentCompositionLocalMap118 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar111111114 = hm2.p;
                constructor = aVar111111114.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111111113, aVar111111114.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap118, aVar111111114.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier118, aVar111111114.getSetModifier());
                setCompositeKeyHash = aVar111111114.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f1112 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f1112;
            } else {
                if (i12 != 0) {
                    eVar2 = e.m0;
                }
                if (i4 != 0) {
                    center = om.a.getCenter();
                } else {
                    center = omVar2;
                }
                if (i6 != 0) {
                    fit = rw2.a.getFit();
                } else {
                    fit = rw2Var2;
                }
                if (i8 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i10 != 0) {
                    j92Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
                }
                if (str != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                    e.a aVar111111115 = e.m0;
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new c(str);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    eVarSemantics$default = pee.semantics$default(aVar111111115, false, (gm6) objRememberedValue, 1, null);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                    jm2VarStartRestartGroup.endReplaceGroup();
                    eVarSemantics$default = e.m0;
                }
                e eVarPaint$default119 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
                a aVar111111116 = a.a;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                e eVarMaterializeModifier119 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default119);
                wn2 currentCompositionLocalMap119 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar111111117 = hm2.p;
                constructor = aVar111111117.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111111116, aVar111111117.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap119, aVar111111117.getSetResolvedCompositionLocals());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier119, aVar111111117.getSetModifier());
                setCompositeKeyHash = aVar111111117.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                omVar3 = center;
                float f1113 = f3;
                rw2Var3 = fit;
                eVar3 = eVar2;
                j92Var3 = j92Var2;
                f4 = f1113;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
            }
        }
        i3 |= d.c.k;
        f2 = f;
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
            j92Var2 = j92Var;
        } else {
            j92Var2 = j92Var;
            if ((i & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(j92Var2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
        }
        if ((i3 & 599187) != 599186) {
            if (i12 != 0) {
                eVar2 = e.m0;
            }
            if (i4 != 0) {
                center = om.a.getCenter();
            } else {
                center = omVar2;
            }
            if (i6 != 0) {
                fit = rw2.a.getFit();
            } else {
                fit = rw2Var2;
            }
            if (i8 != 0) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            if (i10 != 0) {
                j92Var2 = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
            }
            if (str != null) {
                jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                e.a aVar111111118 = e.m0;
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new c(str);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new c(str);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                eVarSemantics$default = pee.semantics$default(aVar111111118, false, (gm6) objRememberedValue, 1, null);
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                jm2VarStartRestartGroup.endReplaceGroup();
                eVarSemantics$default = e.m0;
            }
            e eVarPaint$default1110 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
            a aVar111111119 = a.a;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            e eVarMaterializeModifier1110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default1110);
            wn2 currentCompositionLocalMap1110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            hm2.a aVar1111111110 = hm2.p;
            constructor = aVar1111111110.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar111111119, aVar1111111110.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1110, aVar1111111110.getSetResolvedCompositionLocals());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1110, aVar1111111110.getSetModifier());
            setCompositeKeyHash = aVar1111111110.getSetCompositeKeyHash();
            if (!jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            omVar3 = center;
            float f1114 = f3;
            rw2Var3 = fit;
            eVar3 = eVar2;
            j92Var3 = j92Var2;
            f4 = f1114;
        } else {
            if (i12 != 0) {
                eVar2 = e.m0;
            }
            if (i4 != 0) {
                center = om.a.getCenter();
            } else {
                center = omVar2;
            }
            if (i6 != 0) {
                fit = rw2.a.getFit();
            } else {
                fit = rw2Var2;
            }
            if (i8 != 0) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            if (i10 != 0) {
                j92Var2 = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1142754848, i3, -1, "androidx.compose.foundation.Image (Image.kt:243)");
            }
            if (str != null) {
                jm2VarStartRestartGroup.startReplaceGroup(1040258775);
                e.a aVar1111111111 = e.m0;
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new c(str);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new c(str);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                eVarSemantics$default = pee.semantics$default(aVar1111111111, false, (gm6) objRememberedValue, 1, null);
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(1040398089);
                jm2VarStartRestartGroup.endReplaceGroup();
                eVarSemantics$default = e.m0;
            }
            e eVarPaint$default1111 = androidx.compose.ui.draw.b.paint$default(k22.clipToBounds(eVar2.then(eVarSemantics$default)), vvbVar, false, center, fit, f3, j92Var2, 2, null);
            a aVar1111111112 = a.a;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            e eVarMaterializeModifier1111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarPaint$default1111);
            wn2 currentCompositionLocalMap1111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            hm2.a aVar1111111113 = hm2.p;
            constructor = aVar1111111113.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar1111111112, aVar1111111113.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1111, aVar1111111113.getSetResolvedCompositionLocals());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1111, aVar1111111113.getSetModifier());
            setCompositeKeyHash = aVar1111111113.getSetCompositeKeyHash();
            if (!jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            omVar3 = center;
            float f1115 = f3;
            rw2Var3 = fit;
            eVar3 = eVar2;
            j92Var3 = j92Var2;
            f4 = f1115;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(vvbVar, str, eVar3, omVar3, rw2Var3, f4, j92Var3, i, i2));
        }
    }
}
