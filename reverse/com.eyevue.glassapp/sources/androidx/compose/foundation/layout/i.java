package androidx.compose.foundation.layout;

import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import defpackage.ah8;
import defpackage.b65;
import defpackage.dof;
import defpackage.dza;
import defpackage.en6;
import defpackage.gu1;
import defpackage.i8e;
import defpackage.jm2;
import defpackage.jy2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.kw5;
import defpackage.ky2;
import defpackage.ll2;
import defpackage.oad;
import defpackage.oy2;
import defpackage.p9f;
import defpackage.py2;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.u1h;
import defpackage.wk2;
import defpackage.wm6;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nContextualFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,564:1\n1223#2,6:565\n1223#2,6:571\n1223#2,6:577\n1223#2,6:583\n1223#2,6:589\n1223#2,6:595\n*S KotlinDebug\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowLayoutKt\n*L\n75#1:565,6\n78#1:571,6\n150#1:577,6\n153#1:583,6\n344#1:589,6\n384#1:595,6\n*E\n"})
public final class i {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ en6<jy2, Integer, jm2, Integer, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ int a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m c;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ h m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, androidx.compose.ui.e eVar, androidx.compose.foundation.layout.c.m mVar, androidx.compose.foundation.layout.c.e eVar2, int i2, int i3, h hVar, en6<? super jy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var, int i4, int i5) {
            super(2);
            this.a = i;
            this.b = eVar;
            this.c = mVar;
            this.d = eVar2;
            this.e = i2;
            this.f = i3;
            this.m = hVar;
            this.C = en6Var;
            this.F = i4;
            this.H = i5;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            i.ContextualFlowColumn(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, jm2Var, oad.updateChangedFlags(this.F | 1), this.H);
        }
    }

    public static final class b extends ah8 implements en6<Integer, kw5, jm2, Integer, u1h> {
        public final /* synthetic */ en6<jy2, Integer, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(en6<? super jy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
            super(4);
            this.a = en6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(Integer num, kw5 kw5Var, jm2 jm2Var, Integer num2) {
            invoke(num.intValue(), kw5Var, jm2Var, num2.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(int i, @dza kw5 kw5Var, @k1b jm2 jm2Var, int i2) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(302435318, i2, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
            }
            this.a.invoke(new ky2(kw5Var.getLineIndex$foundation_layout_release(), kw5Var.getPositionInLine$foundation_layout_release(), kw5Var.m3006getMaxCrossAxisSizeD9Ej5fM$foundation_layout_release(), kw5Var.m3007getMaxMainAxisSizeD9Ej5fM$foundation_layout_release(), null), Integer.valueOf(i), jm2Var, Integer.valueOf((i2 << 3) & 112));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ en6<oy2, Integer, jm2, Integer, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ int a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e c;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ j m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i, androidx.compose.ui.e eVar, androidx.compose.foundation.layout.c.e eVar2, androidx.compose.foundation.layout.c.m mVar, int i2, int i3, j jVar, en6<? super oy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var, int i4, int i5) {
            super(2);
            this.a = i;
            this.b = eVar;
            this.c = eVar2;
            this.d = mVar;
            this.e = i2;
            this.f = i3;
            this.m = jVar;
            this.C = en6Var;
            this.F = i4;
            this.H = i5;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            i.ContextualFlowRow(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, jm2Var, oad.updateChangedFlags(this.F | 1), this.H);
        }
    }

    public static final class d extends ah8 implements en6<Integer, kw5, jm2, Integer, u1h> {
        public final /* synthetic */ en6<oy2, Integer, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(en6<? super oy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
            super(4);
            this.a = en6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(Integer num, kw5 kw5Var, jm2 jm2Var, Integer num2) {
            invoke(num.intValue(), kw5Var, jm2Var, num2.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(int i, @dza kw5 kw5Var, @k1b jm2 jm2Var, int i2) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-8464804, i2, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
            }
            this.a.invoke(new py2(kw5Var.getLineIndex$foundation_layout_release(), kw5Var.getPositionInLine$foundation_layout_release(), kw5Var.m3007getMaxMainAxisSizeD9Ej5fM$foundation_layout_release(), kw5Var.m3006getMaxCrossAxisSizeD9Ej5fM$foundation_layout_release(), null), Integer.valueOf(i), jm2Var, Integer.valueOf((i2 << 3) & 112));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154  */
    /* JADX WARN: Code duplicated, block: B:119:0x015b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:125:0x0172  */
    /* JADX WARN: Code duplicated, block: B:128:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @b65
    @rk2
    public static final void ContextualFlowColumn(int i, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.foundation.layout.c.m mVar, @k1b androidx.compose.foundation.layout.c.e eVar2, int i2, int i3, @k1b h hVar, @dza en6<? super jy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i4, int i5) {
        int i6;
        androidx.compose.ui.e eVar3;
        int i7;
        androidx.compose.foundation.layout.c.m top;
        int i8;
        int i9;
        androidx.compose.foundation.layout.c.e eVar4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.foundation.layout.c.e start;
        int i19;
        h clip;
        int i20;
        boolean z;
        Object objRememberedValue;
        p pVar;
        boolean z2;
        Object objRememberedValue2;
        Object obj;
        androidx.compose.foundation.layout.c.m mVar2;
        h hVar2;
        int i21;
        androidx.compose.ui.e eVar5;
        int i22;
        androidx.compose.foundation.layout.c.e eVar6;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-588476895);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (jm2VarStartRestartGroup.changed(i) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i4 & 48) == 0) {
                eVar3 = eVar;
                i6 |= jm2VarStartRestartGroup.changed(eVar3) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    top = mVar;
                    if (jm2VarStartRestartGroup.changed(top)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & gu1.l) == 0) {
                        eVar4 = eVar2;
                        if (jm2VarStartRestartGroup.changed(eVar4)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i4 & CpioConstants.C_ISBLK) == 0) {
                            i12 = i2;
                            if (jm2VarStartRestartGroup.changed(i12)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i6 |= i13;
                        }
                        i14 = i5 & 32;
                        if (i14 != 0) {
                            i6 |= androidx.profileinstaller.d.c.k;
                        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(i3)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        if (i16 != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(hVar)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        if ((i5 & 128) != 0) {
                            i6 |= RecordingService.f;
                        } else if ((i4 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i6 |= i18;
                        }
                        if ((4793491 & i6) == 4793490 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i23 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            }
                            if (i7 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar4;
                            }
                            if (i11 != 0) {
                                i19 = Integer.MAX_VALUE;
                            } else {
                                i19 = i12;
                            }
                            int i24 = i14 == 0 ? i3 : Integer.MAX_VALUE;
                            if (i16 != 0) {
                                clip = h.g.getClip();
                            } else {
                                clip = hVar;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                            }
                            i20 = 3670016 & i6;
                            if (i20 == 1048576) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            pVar = (p) objRememberedValue;
                            if (i20 == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z2 || objRememberedValue2 == jm2.a.getEmpty()) {
                                obj = objRememberedValue2;
                                ArrayList arrayList = new ArrayList();
                                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList);
                                jm2VarStartRestartGroup.updateRememberedValue(arrayList);
                                obj = arrayList;
                            }
                            obj = objRememberedValue2;
                            int i25 = i6 >> 6;
                            androidx.compose.foundation.layout.c.e eVar7 = start;
                            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i25 & 7168) | (i25 & 14) | RecordingService.f | (i25 & 112) | (i25 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            mVar2 = top;
                            hVar2 = clip;
                            i21 = i24;
                            eVar5 = eVar3;
                            i22 = i19;
                            eVar6 = eVar7;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            i21 = i3;
                            eVar5 = eVar3;
                            mVar2 = top;
                            eVar6 = eVar4;
                            i22 = i12;
                            hVar2 = hVar;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                        }
                    }
                    i6 |= CpioConstants.C_ISBLK;
                    i12 = i2;
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(hVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList2 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList2);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList2);
                            obj = arrayList2;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList3 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList3);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList3);
                            obj = arrayList3;
                        }
                        obj = objRememberedValue2;
                        int i26 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar8 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i26 & 7168) | (i26 & 14) | RecordingService.f | (i26 & 112) | (i26 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar8;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList4 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList4);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList4);
                            obj = arrayList4;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList5 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList5);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList5);
                            obj = arrayList5;
                        }
                        obj = objRememberedValue2;
                        int i27 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar9 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i27 & 7168) | (i27 & 14) | RecordingService.f | (i27 & 112) | (i27 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar9;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                    }
                }
                i6 |= gu1.l;
                eVar4 = eVar2;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(hVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList6 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList6);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList6);
                            obj = arrayList6;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList7 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList7);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList7);
                            obj = arrayList7;
                        }
                        obj = objRememberedValue2;
                        int i28 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar10 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i28 & 7168) | (i28 & 14) | RecordingService.f | (i28 & 112) | (i28 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar10;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList8 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList8);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList8);
                            obj = arrayList8;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList9 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList9);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList9);
                            obj = arrayList9;
                        }
                        obj = objRememberedValue2;
                        int i29 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar11 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i29 & 7168) | (i29 & 14) | RecordingService.f | (i29 & 112) | (i29 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar11;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList10 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList10);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList10);
                        obj = arrayList10;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11);
                        obj = arrayList11;
                    }
                    obj = objRememberedValue2;
                    int i210 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar12 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i210 & 7168) | (i210 & 14) | RecordingService.f | (i210 & 112) | (i210 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar12;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList12 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList12);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList12);
                        obj = arrayList12;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList13 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList13);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList13);
                        obj = arrayList13;
                    }
                    obj = objRememberedValue2;
                    int i211 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar13 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i211 & 7168) | (i211 & 14) | RecordingService.f | (i211 & 112) | (i211 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar13;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= 384;
            top = mVar;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    eVar4 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar4)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(hVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList14 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList14);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList14);
                            obj = arrayList14;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList15 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList15);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList15);
                            obj = arrayList15;
                        }
                        obj = objRememberedValue2;
                        int i212 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar14 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i212 & 7168) | (i212 & 14) | RecordingService.f | (i212 & 112) | (i212 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar14;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList16 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList16);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList16);
                            obj = arrayList16;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList17 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList17);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList17);
                            obj = arrayList17;
                        }
                        obj = objRememberedValue2;
                        int i213 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar15 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i213 & 7168) | (i213 & 14) | RecordingService.f | (i213 & 112) | (i213 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar15;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList18 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList18);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList18);
                        obj = arrayList18;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList19 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList19);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList19);
                        obj = arrayList19;
                    }
                    obj = objRememberedValue2;
                    int i214 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar16 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i214 & 7168) | (i214 & 14) | RecordingService.f | (i214 & 112) | (i214 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar16;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList110 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList110);
                        obj = arrayList110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList111 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList111);
                        obj = arrayList111;
                    }
                    obj = objRememberedValue2;
                    int i215 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar17 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i215 & 7168) | (i215 & 14) | RecordingService.f | (i215 & 112) | (i215 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar17;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            eVar4 = eVar2;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList112 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList112);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList112);
                        obj = arrayList112;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList113 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList113);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList113);
                        obj = arrayList113;
                    }
                    obj = objRememberedValue2;
                    int i216 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar18 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i216 & 7168) | (i216 & 14) | RecordingService.f | (i216 & 112) | (i216 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar18;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList114 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList114);
                        obj = arrayList114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList115 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList115);
                        obj = arrayList115;
                    }
                    obj = objRememberedValue2;
                    int i217 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar19 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i217 & 7168) | (i217 & 14) | RecordingService.f | (i217 & 112) | (i217 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar19;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList116 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList116);
                    obj = arrayList116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList117 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList117);
                    obj = arrayList117;
                }
                obj = objRememberedValue2;
                int i218 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar110 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i218 & 7168) | (i218 & 14) | RecordingService.f | (i218 & 112) | (i218 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar110;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList118 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList118);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList118);
                    obj = arrayList118;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList119 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList119);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList119);
                    obj = arrayList119;
                }
                obj = objRememberedValue2;
                int i219 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar111 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i219 & 7168) | (i219 & 14) | RecordingService.f | (i219 & 112) | (i219 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar111;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
            }
        }
        i6 |= 48;
        eVar3 = eVar;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                top = mVar;
                if (jm2VarStartRestartGroup.changed(top)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    eVar4 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar4)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(hVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1110 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1110);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1110);
                            obj = arrayList1110;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1111 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1111);
                            obj = arrayList1111;
                        }
                        obj = objRememberedValue2;
                        int i2110 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar112 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2110 & 7168) | (i2110 & 14) | RecordingService.f | (i2110 & 112) | (i2110 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar112;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar4;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = h.g.getClip();
                        } else {
                            clip = hVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1112 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1112);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1112);
                            obj = arrayList1112;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1113 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1113);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1113);
                            obj = arrayList1113;
                        }
                        obj = objRememberedValue2;
                        int i2111 = i6 >> 6;
                        androidx.compose.foundation.layout.c.e eVar113 = start;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2111 & 7168) | (i2111 & 14) | RecordingService.f | (i2111 & 112) | (i2111 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = top;
                        hVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        eVar6 = eVar113;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1114 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1114);
                        obj = arrayList1114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1115 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1115);
                        obj = arrayList1115;
                    }
                    obj = objRememberedValue2;
                    int i2112 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar114 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2112 & 7168) | (i2112 & 14) | RecordingService.f | (i2112 & 112) | (i2112 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar114;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1116 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1116);
                        obj = arrayList1116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1117 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1117);
                        obj = arrayList1117;
                    }
                    obj = objRememberedValue2;
                    int i2113 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar115 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2113 & 7168) | (i2113 & 14) | RecordingService.f | (i2113 & 112) | (i2113 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar115;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            eVar4 = eVar2;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1118 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1118);
                        obj = arrayList1118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1119 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1119);
                        obj = arrayList1119;
                    }
                    obj = objRememberedValue2;
                    int i2114 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar116 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2114 & 7168) | (i2114 & 14) | RecordingService.f | (i2114 & 112) | (i2114 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar116;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11110 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11110);
                        obj = arrayList11110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11111 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11111);
                        obj = arrayList11111;
                    }
                    obj = objRememberedValue2;
                    int i2115 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar117 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2115 & 7168) | (i2115 & 14) | RecordingService.f | (i2115 & 112) | (i2115 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar117;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11112 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11112);
                    obj = arrayList11112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11113 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11113);
                    obj = arrayList11113;
                }
                obj = objRememberedValue2;
                int i2116 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar118 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2116 & 7168) | (i2116 & 14) | RecordingService.f | (i2116 & 112) | (i2116 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar118;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11114 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11114);
                    obj = arrayList11114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11115 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11115);
                    obj = arrayList11115;
                }
                obj = objRememberedValue2;
                int i2117 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar119 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2117 & 7168) | (i2117 & 14) | RecordingService.f | (i2117 & 112) | (i2117 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar119;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
            }
        }
        i6 |= 384;
        top = mVar;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & gu1.l) == 0) {
                eVar4 = eVar2;
                if (jm2VarStartRestartGroup.changed(eVar4)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(hVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11116 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11116);
                        obj = arrayList11116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11117 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11117);
                        obj = arrayList11117;
                    }
                    obj = objRememberedValue2;
                    int i2118 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar1110 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2118 & 7168) | (i2118 & 14) | RecordingService.f | (i2118 & 112) | (i2118 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar1110;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar4;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = h.g.getClip();
                    } else {
                        clip = hVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11118 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11118);
                        obj = arrayList11118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11119 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11119);
                        obj = arrayList11119;
                    }
                    obj = objRememberedValue2;
                    int i2119 = i6 >> 6;
                    androidx.compose.foundation.layout.c.e eVar1111 = start;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2119 & 7168) | (i2119 & 14) | RecordingService.f | (i2119 & 112) | (i2119 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = top;
                    hVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    eVar6 = eVar1111;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111110 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111110);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111110);
                    obj = arrayList111110;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111111 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111111);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111111);
                    obj = arrayList111111;
                }
                obj = objRememberedValue2;
                int i21110 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar1112 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21110 & 7168) | (i21110 & 14) | RecordingService.f | (i21110 & 112) | (i21110 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar1112;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111112 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111112);
                    obj = arrayList111112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111113 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111113);
                    obj = arrayList111113;
                }
                obj = objRememberedValue2;
                int i21111 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar1113 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21111 & 7168) | (i21111 & 14) | RecordingService.f | (i21111 & 112) | (i21111 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar1113;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
            }
        }
        i6 |= gu1.l;
        eVar4 = eVar2;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i4 & CpioConstants.C_ISBLK) == 0) {
                i12 = i2;
                if (jm2VarStartRestartGroup.changed(i12)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i6 |= i13;
            }
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(hVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111114 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111114);
                    obj = arrayList111114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111115 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111115);
                    obj = arrayList111115;
                }
                obj = objRememberedValue2;
                int i21112 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar1114 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21112 & 7168) | (i21112 & 14) | RecordingService.f | (i21112 & 112) | (i21112 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar1114;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar4;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = h.g.getClip();
                } else {
                    clip = hVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111116 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111116);
                    obj = arrayList111116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111117 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111117);
                    obj = arrayList111117;
                }
                obj = objRememberedValue2;
                int i21113 = i6 >> 6;
                androidx.compose.foundation.layout.c.e eVar1115 = start;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21113 & 7168) | (i21113 & 14) | RecordingService.f | (i21113 & 112) | (i21113 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = top;
                hVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                eVar6 = eVar1115;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
            }
        }
        i6 |= CpioConstants.C_ISBLK;
        i12 = i2;
        i14 = i5 & 32;
        if (i14 != 0) {
            i6 |= androidx.profileinstaller.d.c.k;
        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(i3)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i6 |= i15;
        }
        i16 = i5 & 64;
        if (i16 != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(hVar)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        if ((i5 & 128) != 0) {
            i6 |= RecordingService.f;
        } else if ((i4 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i6 |= i18;
        }
        if ((4793491 & i6) == 4793490) {
            if (i23 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            }
            if (i7 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            }
            if (i9 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            } else {
                start = eVar4;
            }
            if (i11 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i12;
            }
            if (i14 == 0) {
            }
            if (i16 != 0) {
                clip = h.g.getClip();
            } else {
                clip = hVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
            }
            i20 = 3670016 & i6;
            if (i20 == 1048576) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            if (i20 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                obj = objRememberedValue2;
                ArrayList arrayList111118 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111118);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111118);
                obj = arrayList111118;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList111119 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111119);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111119);
                obj = arrayList111119;
            }
            obj = objRememberedValue2;
            int i21114 = i6 >> 6;
            androidx.compose.foundation.layout.c.e eVar1116 = start;
            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21114 & 7168) | (i21114 & 14) | RecordingService.f | (i21114 & 112) | (i21114 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            mVar2 = top;
            hVar2 = clip;
            i21 = i24;
            eVar5 = eVar3;
            i22 = i19;
            eVar6 = eVar1116;
        } else {
            if (i23 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            }
            if (i7 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            }
            if (i9 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            } else {
                start = eVar4;
            }
            if (i11 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i12;
            }
            if (i14 == 0) {
            }
            if (i16 != 0) {
                clip = h.g.getClip();
            } else {
                clip = hVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-588476895, i6, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
            }
            i20 = 3670016 & i6;
            if (i20 == 1048576) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            if (i20 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                obj = objRememberedValue2;
                ArrayList arrayList1111110 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111110);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111110);
                obj = arrayList1111110;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList1111111 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111111);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111111);
                obj = arrayList1111111;
            }
            obj = objRememberedValue2;
            int i21115 = i6 >> 6;
            androidx.compose.foundation.layout.c.e eVar1117 = start;
            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualColumnMeasureHelper(top, start, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(302435318, true, new b(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21115 & 7168) | (i21115 & 14) | RecordingService.f | (i21115 & 112) | (i21115 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            mVar2 = top;
            hVar2 = clip;
            i21 = i24;
            eVar5 = eVar3;
            i22 = i19;
            eVar6 = eVar1117;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(i, eVar5, mVar2, eVar6, i22, i21, hVar2, en6Var, i4, i5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154  */
    /* JADX WARN: Code duplicated, block: B:119:0x015b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:125:0x0172  */
    /* JADX WARN: Code duplicated, block: B:128:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @b65
    @rk2
    public static final void ContextualFlowRow(int i, @k1b androidx.compose.ui.e eVar, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b androidx.compose.foundation.layout.c.m mVar, int i2, int i3, @k1b j jVar, @dza en6<? super oy2, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i4, int i5) {
        int i6;
        androidx.compose.ui.e eVar3;
        int i7;
        androidx.compose.foundation.layout.c.e start;
        int i8;
        int i9;
        androidx.compose.foundation.layout.c.m mVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.foundation.layout.c.m top;
        int i19;
        j clip;
        int i20;
        boolean z;
        Object objRememberedValue;
        p pVar;
        boolean z2;
        Object objRememberedValue2;
        Object obj;
        androidx.compose.foundation.layout.c.e eVar4;
        j jVar2;
        int i21;
        androidx.compose.ui.e eVar5;
        int i22;
        androidx.compose.foundation.layout.c.m mVar3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-341770689);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (jm2VarStartRestartGroup.changed(i) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i4 & 48) == 0) {
                eVar3 = eVar;
                i6 |= jm2VarStartRestartGroup.changed(eVar3) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    start = eVar2;
                    if (jm2VarStartRestartGroup.changed(start)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & gu1.l) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i4 & CpioConstants.C_ISBLK) == 0) {
                            i12 = i2;
                            if (jm2VarStartRestartGroup.changed(i12)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i6 |= i13;
                        }
                        i14 = i5 & 32;
                        if (i14 != 0) {
                            i6 |= androidx.profileinstaller.d.c.k;
                        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(i3)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        if (i16 != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(jVar)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        if ((i5 & 128) != 0) {
                            i6 |= RecordingService.f;
                        } else if ((i4 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i6 |= i18;
                        }
                        if ((4793491 & i6) == 4793490 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i23 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            }
                            if (i7 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if (i11 != 0) {
                                i19 = Integer.MAX_VALUE;
                            } else {
                                i19 = i12;
                            }
                            int i24 = i14 == 0 ? i3 : Integer.MAX_VALUE;
                            if (i16 != 0) {
                                clip = j.g.getClip();
                            } else {
                                clip = jVar;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                            }
                            i20 = 3670016 & i6;
                            if (i20 == 1048576) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            pVar = (p) objRememberedValue;
                            if (i20 == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z2 || objRememberedValue2 == jm2.a.getEmpty()) {
                                obj = objRememberedValue2;
                                ArrayList arrayList = new ArrayList();
                                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList);
                                jm2VarStartRestartGroup.updateRememberedValue(arrayList);
                                obj = arrayList;
                            }
                            obj = objRememberedValue2;
                            int i25 = i6 >> 6;
                            androidx.compose.foundation.layout.c.m mVar4 = top;
                            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i25 & 7168) | (i25 & 14) | RecordingService.f | (i25 & 112) | (i25 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = start;
                            jVar2 = clip;
                            i21 = i24;
                            eVar5 = eVar3;
                            i22 = i19;
                            mVar3 = mVar4;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            i21 = i3;
                            eVar5 = eVar3;
                            eVar4 = start;
                            mVar3 = mVar2;
                            i22 = i12;
                            jVar2 = jVar;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                        }
                    }
                    i6 |= CpioConstants.C_ISBLK;
                    i12 = i2;
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(jVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList2 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList2);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList2);
                            obj = arrayList2;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList3 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList3);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList3);
                            obj = arrayList3;
                        }
                        obj = objRememberedValue2;
                        int i26 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar5 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i26 & 7168) | (i26 & 14) | RecordingService.f | (i26 & 112) | (i26 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar5;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList4 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList4);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList4);
                            obj = arrayList4;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList5 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList5);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList5);
                            obj = arrayList5;
                        }
                        obj = objRememberedValue2;
                        int i27 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar6 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i27 & 7168) | (i27 & 14) | RecordingService.f | (i27 & 112) | (i27 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar6;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                    }
                }
                i6 |= gu1.l;
                mVar2 = mVar;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(jVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList6 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList6);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList6);
                            obj = arrayList6;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList7 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList7);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList7);
                            obj = arrayList7;
                        }
                        obj = objRememberedValue2;
                        int i28 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar7 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i28 & 7168) | (i28 & 14) | RecordingService.f | (i28 & 112) | (i28 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar7;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList8 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList8);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList8);
                            obj = arrayList8;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList9 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList9);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList9);
                            obj = arrayList9;
                        }
                        obj = objRememberedValue2;
                        int i29 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar8 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i29 & 7168) | (i29 & 14) | RecordingService.f | (i29 & 112) | (i29 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar8;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList10 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList10);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList10);
                        obj = arrayList10;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11);
                        obj = arrayList11;
                    }
                    obj = objRememberedValue2;
                    int i210 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar9 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i210 & 7168) | (i210 & 14) | RecordingService.f | (i210 & 112) | (i210 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar9;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList12 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList12);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList12);
                        obj = arrayList12;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList13 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList13);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList13);
                        obj = arrayList13;
                    }
                    obj = objRememberedValue2;
                    int i211 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar10 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i211 & 7168) | (i211 & 14) | RecordingService.f | (i211 & 112) | (i211 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar10;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= 384;
            start = eVar2;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(jVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList14 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList14);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList14);
                            obj = arrayList14;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList15 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList15);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList15);
                            obj = arrayList15;
                        }
                        obj = objRememberedValue2;
                        int i212 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar11 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i212 & 7168) | (i212 & 14) | RecordingService.f | (i212 & 112) | (i212 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar11;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList16 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList16);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList16);
                            obj = arrayList16;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList17 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList17);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList17);
                            obj = arrayList17;
                        }
                        obj = objRememberedValue2;
                        int i213 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar12 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i213 & 7168) | (i213 & 14) | RecordingService.f | (i213 & 112) | (i213 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar12;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList18 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList18);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList18);
                        obj = arrayList18;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList19 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList19);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList19);
                        obj = arrayList19;
                    }
                    obj = objRememberedValue2;
                    int i214 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar13 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i214 & 7168) | (i214 & 14) | RecordingService.f | (i214 & 112) | (i214 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar13;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList110 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList110);
                        obj = arrayList110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList111 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList111);
                        obj = arrayList111;
                    }
                    obj = objRememberedValue2;
                    int i215 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar14 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i215 & 7168) | (i215 & 14) | RecordingService.f | (i215 & 112) | (i215 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar14;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            mVar2 = mVar;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList112 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList112);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList112);
                        obj = arrayList112;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList113 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList113);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList113);
                        obj = arrayList113;
                    }
                    obj = objRememberedValue2;
                    int i216 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar15 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i216 & 7168) | (i216 & 14) | RecordingService.f | (i216 & 112) | (i216 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar15;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList114 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList114);
                        obj = arrayList114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList115 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList115);
                        obj = arrayList115;
                    }
                    obj = objRememberedValue2;
                    int i217 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar16 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i217 & 7168) | (i217 & 14) | RecordingService.f | (i217 & 112) | (i217 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar16;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(jVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList116 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList116);
                    obj = arrayList116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList117 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList117);
                    obj = arrayList117;
                }
                obj = objRememberedValue2;
                int i218 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar17 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i218 & 7168) | (i218 & 14) | RecordingService.f | (i218 & 112) | (i218 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar17;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList118 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList118);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList118);
                    obj = arrayList118;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList119 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList119);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList119);
                    obj = arrayList119;
                }
                obj = objRememberedValue2;
                int i219 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar18 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i219 & 7168) | (i219 & 14) | RecordingService.f | (i219 & 112) | (i219 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar18;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
            }
        }
        i6 |= 48;
        eVar3 = eVar;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                start = eVar2;
                if (jm2VarStartRestartGroup.changed(start)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i12 = i2;
                        if (jm2VarStartRestartGroup.changed(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    if (i16 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(jVar)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i5 & 128) != 0) {
                        i6 |= RecordingService.f;
                    } else if ((i4 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i6 |= i18;
                    }
                    if ((4793491 & i6) == 4793490) {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1110 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1110);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1110);
                            obj = arrayList1110;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1111 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1111);
                            obj = arrayList1111;
                        }
                        obj = objRememberedValue2;
                        int i2110 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar19 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2110 & 7168) | (i2110 & 14) | RecordingService.f | (i2110 & 112) | (i2110 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar19;
                    } else {
                        if (i23 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i11 != 0) {
                            i19 = Integer.MAX_VALUE;
                        } else {
                            i19 = i12;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            clip = j.g.getClip();
                        } else {
                            clip = jVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i20 = 3670016 & i6;
                        if (i20 == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        if (i20 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1112 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1112);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1112);
                            obj = arrayList1112;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1113 = new ArrayList();
                            clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1113);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1113);
                            obj = arrayList1113;
                        }
                        obj = objRememberedValue2;
                        int i2111 = i6 >> 6;
                        androidx.compose.foundation.layout.c.m mVar110 = top;
                        androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2111 & 7168) | (i2111 & 14) | RecordingService.f | (i2111 & 112) | (i2111 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = start;
                        jVar2 = clip;
                        i21 = i24;
                        eVar5 = eVar3;
                        i22 = i19;
                        mVar3 = mVar110;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i12 = i2;
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1114 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1114);
                        obj = arrayList1114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1115 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1115);
                        obj = arrayList1115;
                    }
                    obj = objRememberedValue2;
                    int i2112 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar111 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2112 & 7168) | (i2112 & 14) | RecordingService.f | (i2112 & 112) | (i2112 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar111;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1116 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1116);
                        obj = arrayList1116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1117 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1117);
                        obj = arrayList1117;
                    }
                    obj = objRememberedValue2;
                    int i2113 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar112 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2113 & 7168) | (i2113 & 14) | RecordingService.f | (i2113 & 112) | (i2113 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar112;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            mVar2 = mVar;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1118 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1118);
                        obj = arrayList1118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1119 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1119);
                        obj = arrayList1119;
                    }
                    obj = objRememberedValue2;
                    int i2114 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar113 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2114 & 7168) | (i2114 & 14) | RecordingService.f | (i2114 & 112) | (i2114 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar113;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11110 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11110);
                        obj = arrayList11110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11111 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11111);
                        obj = arrayList11111;
                    }
                    obj = objRememberedValue2;
                    int i2115 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar114 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2115 & 7168) | (i2115 & 14) | RecordingService.f | (i2115 & 112) | (i2115 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar114;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(jVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11112 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11112);
                    obj = arrayList11112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11113 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11113);
                    obj = arrayList11113;
                }
                obj = objRememberedValue2;
                int i2116 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar115 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2116 & 7168) | (i2116 & 14) | RecordingService.f | (i2116 & 112) | (i2116 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar115;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11114 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11114);
                    obj = arrayList11114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11115 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11115);
                    obj = arrayList11115;
                }
                obj = objRememberedValue2;
                int i2117 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar116 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2117 & 7168) | (i2117 & 14) | RecordingService.f | (i2117 & 112) | (i2117 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar116;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
            }
        }
        i6 |= 384;
        start = eVar2;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & gu1.l) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i12 = i2;
                    if (jm2VarStartRestartGroup.changed(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                if (i16 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(jVar)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i5 & 128) != 0) {
                    i6 |= RecordingService.f;
                } else if ((i4 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i6 |= i18;
                }
                if ((4793491 & i6) == 4793490) {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11116 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11116);
                        obj = arrayList11116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11117 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11117);
                        obj = arrayList11117;
                    }
                    obj = objRememberedValue2;
                    int i2118 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar117 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2118 & 7168) | (i2118 & 14) | RecordingService.f | (i2118 & 112) | (i2118 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar117;
                } else {
                    if (i23 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i11 != 0) {
                        i19 = Integer.MAX_VALUE;
                    } else {
                        i19 = i12;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        clip = j.g.getClip();
                    } else {
                        clip = jVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i20 = 3670016 & i6;
                    if (i20 == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    if (i20 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11118 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11118);
                        obj = arrayList11118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11119 = new ArrayList();
                        clip.addOverflowComposables$foundation_layout_release(pVar, arrayList11119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11119);
                        obj = arrayList11119;
                    }
                    obj = objRememberedValue2;
                    int i2119 = i6 >> 6;
                    androidx.compose.foundation.layout.c.m mVar118 = top;
                    androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i2119 & 7168) | (i2119 & 14) | RecordingService.f | (i2119 & 112) | (i2119 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = start;
                    jVar2 = clip;
                    i21 = i24;
                    eVar5 = eVar3;
                    i22 = i19;
                    mVar3 = mVar118;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i12 = i2;
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(jVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111110 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111110);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111110);
                    obj = arrayList111110;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111111 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111111);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111111);
                    obj = arrayList111111;
                }
                obj = objRememberedValue2;
                int i21110 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar119 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21110 & 7168) | (i21110 & 14) | RecordingService.f | (i21110 & 112) | (i21110 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar119;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111112 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111112);
                    obj = arrayList111112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111113 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111113);
                    obj = arrayList111113;
                }
                obj = objRememberedValue2;
                int i21111 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar1110 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21111 & 7168) | (i21111 & 14) | RecordingService.f | (i21111 & 112) | (i21111 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar1110;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
            }
        }
        i6 |= gu1.l;
        mVar2 = mVar;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i4 & CpioConstants.C_ISBLK) == 0) {
                i12 = i2;
                if (jm2VarStartRestartGroup.changed(i12)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i6 |= i13;
            }
            i14 = i5 & 32;
            if (i14 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            if (i16 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(jVar)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i5 & 128) != 0) {
                i6 |= RecordingService.f;
            } else if ((i4 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i6 |= i18;
            }
            if ((4793491 & i6) == 4793490) {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111114 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111114);
                    obj = arrayList111114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111115 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111115);
                    obj = arrayList111115;
                }
                obj = objRememberedValue2;
                int i21112 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar1111 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21112 & 7168) | (i21112 & 14) | RecordingService.f | (i21112 & 112) | (i21112 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar1111;
            } else {
                if (i23 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i11 != 0) {
                    i19 = Integer.MAX_VALUE;
                } else {
                    i19 = i12;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    clip = j.g.getClip();
                } else {
                    clip = jVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i20 = 3670016 & i6;
                if (i20 == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                if (i20 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111116 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111116);
                    obj = arrayList111116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111117 = new ArrayList();
                    clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111117);
                    obj = arrayList111117;
                }
                obj = objRememberedValue2;
                int i21113 = i6 >> 6;
                androidx.compose.foundation.layout.c.m mVar1112 = top;
                androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21113 & 7168) | (i21113 & 14) | RecordingService.f | (i21113 & 112) | (i21113 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = start;
                jVar2 = clip;
                i21 = i24;
                eVar5 = eVar3;
                i22 = i19;
                mVar3 = mVar1112;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
            }
        }
        i6 |= CpioConstants.C_ISBLK;
        i12 = i2;
        i14 = i5 & 32;
        if (i14 != 0) {
            i6 |= androidx.profileinstaller.d.c.k;
        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(i3)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i6 |= i15;
        }
        i16 = i5 & 64;
        if (i16 != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(jVar)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        if ((i5 & 128) != 0) {
            i6 |= RecordingService.f;
        } else if ((i4 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(en6Var)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i6 |= i18;
        }
        if ((4793491 & i6) == 4793490) {
            if (i23 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            }
            if (i7 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            }
            if (i9 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            } else {
                top = mVar2;
            }
            if (i11 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i12;
            }
            if (i14 == 0) {
            }
            if (i16 != 0) {
                clip = j.g.getClip();
            } else {
                clip = jVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
            }
            i20 = 3670016 & i6;
            if (i20 == 1048576) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            if (i20 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                obj = objRememberedValue2;
                ArrayList arrayList111118 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111118);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111118);
                obj = arrayList111118;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList111119 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList111119);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111119);
                obj = arrayList111119;
            }
            obj = objRememberedValue2;
            int i21114 = i6 >> 6;
            androidx.compose.foundation.layout.c.m mVar1113 = top;
            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21114 & 7168) | (i21114 & 14) | RecordingService.f | (i21114 & 112) | (i21114 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = start;
            jVar2 = clip;
            i21 = i24;
            eVar5 = eVar3;
            i22 = i19;
            mVar3 = mVar1113;
        } else {
            if (i23 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            }
            if (i7 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            }
            if (i9 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            } else {
                top = mVar2;
            }
            if (i11 != 0) {
                i19 = Integer.MAX_VALUE;
            } else {
                i19 = i12;
            }
            if (i14 == 0) {
            }
            if (i16 != 0) {
                clip = j.g.getClip();
            } else {
                clip = jVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-341770689, i6, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
            }
            i20 = 3670016 & i6;
            if (i20 == 1048576) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            if (i20 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                obj = objRememberedValue2;
                ArrayList arrayList1111110 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111110);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111110);
                obj = arrayList1111110;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList1111111 = new ArrayList();
                clip.addOverflowComposables$foundation_layout_release(pVar, arrayList1111111);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111111);
                obj = arrayList1111111;
            }
            obj = objRememberedValue2;
            int i21115 = i6 >> 6;
            androidx.compose.foundation.layout.c.m mVar1114 = top;
            androidx.compose.ui.layout.x.SubcomposeLayout(eVar3, contextualRowMeasurementHelper(start, top, i19, i24, pVar, i, (List) obj, wk2.rememberComposableLambda(-8464804, true, new d(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i21115 & 7168) | (i21115 & 14) | RecordingService.f | (i21115 & 112) | (i21115 & androidx.mediarouter.media.j.b) | ((i6 << 15) & 458752)), jm2VarStartRestartGroup, (i6 >> 3) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = start;
            jVar2 = clip;
            i21 = i24;
            eVar5 = eVar3;
            i22 = i19;
            mVar3 = mVar1114;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(i, eVar5, eVar4, mVar3, i22, i21, jVar2, en6Var, i4, i5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    public static final wm6<dof, ku2, jy9> contextualColumnMeasureHelper(@dza androidx.compose.foundation.layout.c.m mVar, @dza androidx.compose.foundation.layout.c.e eVar, int i, int i2, @dza p pVar, int i3, @dza List<? extends wm6<? super jm2, ? super Integer, u1h>> list, @dza en6<? super Integer, ? super kw5, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i4) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1009762916, i4, -1, "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:382)");
        }
        if (((i4 & 14) ^ 6) > 4 && jm2Var.changed(mVar)) {
            z = true;
        } else if ((i4 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean zChanged = z | ((((i4 & 112) ^ 48) > 32 && jm2Var.changed(eVar)) || (i4 & 48) == 32) | ((((i4 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(i2)) || (i4 & gu1.l) == 2048) | jm2Var.changed(pVar) | ((((458752 & i4) ^ androidx.profileinstaller.d.c.k) > 131072 && jm2Var.changed(i3)) || (i4 & androidx.profileinstaller.d.c.k) == 131072) | ((((29360128 & i4) ^ RecordingService.f) > 8388608 && jm2Var.changed(en6Var)) || (i4 & RecordingService.f) == 8388608);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new s(false, eVar, mVar, mVar.mo356getSpacingD9Ej5fM(), n.getCROSS_AXIS_ALIGNMENT_START(), eVar.mo356getSpacingD9Ej5fM(), i3, i2, i, pVar, list, en6Var, null).getMeasurePolicy();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        wm6<dof, ku2, jy9> wm6Var = (wm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return wm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    public static final wm6<dof, ku2, jy9> contextualRowMeasurementHelper(@dza androidx.compose.foundation.layout.c.e eVar, @dza androidx.compose.foundation.layout.c.m mVar, int i, int i2, @dza p pVar, int i3, @dza List<? extends wm6<? super jm2, ? super Integer, u1h>> list, @dza en6<? super Integer, ? super kw5, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i4) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-43351224, i4, -1, "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:342)");
        }
        if (((i4 & 14) ^ 6) > 4 && jm2Var.changed(eVar)) {
            z = true;
        } else if ((i4 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean zChanged = z | ((((i4 & 112) ^ 48) > 32 && jm2Var.changed(mVar)) || (i4 & 48) == 32) | ((((i4 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(i2)) || (i4 & gu1.l) == 2048) | jm2Var.changed(pVar) | ((((458752 & i4) ^ androidx.profileinstaller.d.c.k) > 131072 && jm2Var.changed(i3)) || (i4 & androidx.profileinstaller.d.c.k) == 131072) | ((((29360128 & i4) ^ RecordingService.f) > 8388608 && jm2Var.changed(en6Var)) || (i4 & RecordingService.f) == 8388608);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new s(true, eVar, mVar, eVar.mo356getSpacingD9Ej5fM(), n.getCROSS_AXIS_ALIGNMENT_TOP(), mVar.mo356getSpacingD9Ej5fM(), i3, i2, i, pVar, list, en6Var, null).getMeasurePolicy();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        wm6<dof, ku2, jy9> wm6Var = (wm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return wm6Var;
    }
}
