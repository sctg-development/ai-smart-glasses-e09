package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.mediarouter.media.j;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidExternalSurface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidExternalSurface_androidKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,480:1\n488#2:481\n487#2,4:482\n491#2,2:489\n495#2:495\n488#2:514\n487#2,4:515\n491#2,2:522\n495#2:528\n1223#3,3:486\n1226#3,3:492\n1223#3,6:496\n1223#3,6:502\n1223#3,6:508\n1223#3,3:519\n1226#3,3:525\n1223#3,6:529\n1223#3,6:535\n1223#3,6:541\n487#4:491\n487#4:524\n*S KotlinDebug\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidExternalSurface_androidKt\n*L\n191#1:481\n191#1:482,4\n191#1:489,2\n191#1:495\n385#1:514\n385#1:515,4\n385#1:522,2\n385#1:528\n191#1:486,3\n191#1:492,3\n192#1:496,6\n292#1:502,6\n300#1:508,6\n385#1:519,3\n385#1:525,3\n386#1:529,6\n459#1:535,6\n468#1:541,6\n191#1:491\n385#1:524\n*E\n"})
public final class hs {

    public static final class a extends ah8 implements gm6<Context, TextureView> {
        public final /* synthetic */ cs a;
        public final /* synthetic */ long b;
        public final /* synthetic */ gm6<es, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(cs csVar, long j, gm6<? super es, u1h> gm6Var) {
            super(1);
            this.a = csVar;
            this.b = j;
            this.c = gm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final TextureView invoke(@dza Context context) {
            TextureView textureView = new TextureView(context);
            cs csVar = this.a;
            long j = this.b;
            gm6<es, u1h> gm6Var = this.c;
            csVar.m1087setSurfaceSizeozmzZPI(j);
            gm6Var.invoke(csVar);
            textureView.setSurfaceTextureListener(csVar);
            return textureView;
        }
    }

    public static final class b extends ah8 implements gm6<TextureView, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(TextureView textureView) {
            invoke2(textureView);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza TextureView textureView) {
        }
    }

    @p9f({"SMAP\nAndroidExternalSurface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1#2:481\n*E\n"})
    public static final class c extends ah8 implements gm6<TextureView, u1h> {
        public final /* synthetic */ long a;
        public final /* synthetic */ cs b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ float[] d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, cs csVar, boolean z, float[] fArr) {
            super(1);
            this.a = j;
            this.b = csVar;
            this.c = z;
            this.d = fArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(TextureView textureView) {
            invoke2(textureView);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza TextureView textureView) {
            Matrix matrix;
            SurfaceTexture surfaceTexture;
            if (!xu7.m5246equalsimpl0(this.a, xu7.b.m5253getZeroYbymL2g()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                surfaceTexture.setDefaultBufferSize(xu7.m5248getWidthimpl(this.a), xu7.m5247getHeightimpl(this.a));
            }
            this.b.m1087setSurfaceSizeozmzZPI(this.a);
            textureView.setOpaque(this.c);
            float[] fArr = this.d;
            if (fArr != null) {
                matrix = this.b.getMatrix();
                pt.m3873setFromEL8BTi8(matrix, fArr);
            } else {
                matrix = null;
            }
            textureView.setTransform(matrix);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ long c;
        public final /* synthetic */ float[] d;
        public final /* synthetic */ gm6<es, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(androidx.compose.ui.e eVar, boolean z, long j, float[] fArr, gm6<? super es, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = z;
            this.c = j;
            this.d = fArr;
            this.e = gm6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            hs.m2230AndroidEmbeddedExternalSurfacesv6N_fY(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    public static final class e extends ah8 implements gm6<Context, SurfaceView> {
        public final /* synthetic */ gm6<es, u1h> a;
        public final /* synthetic */ fs b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super es, u1h> gm6Var, fs fsVar) {
            super(1);
            this.a = gm6Var;
            this.b = fsVar;
        }

        @Override // defpackage.gm6
        @dza
        public final SurfaceView invoke(@dza Context context) {
            SurfaceView surfaceView = new SurfaceView(context);
            gm6<es, u1h> gm6Var = this.a;
            fs fsVar = this.b;
            gm6Var.invoke(fsVar);
            surfaceView.getHolder().addCallback(fsVar);
            return surfaceView;
        }
    }

    public static final class f extends ah8 implements gm6<SurfaceView, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(SurfaceView surfaceView) {
            invoke2(surfaceView);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza SurfaceView surfaceView) {
        }
    }

    public static final class g extends ah8 implements gm6<SurfaceView, u1h> {
        public final /* synthetic */ long a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j, boolean z, int i, boolean z2) {
            super(1);
            this.a = j;
            this.b = z;
            this.c = i;
            this.d = z2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(SurfaceView surfaceView) {
            invoke2(surfaceView);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza SurfaceView surfaceView) {
            if (xu7.m5246equalsimpl0(this.a, xu7.b.m5253getZeroYbymL2g())) {
                surfaceView.getHolder().setSizeFromLayout();
            } else {
                surfaceView.getHolder().setFixedSize(xu7.m5248getWidthimpl(this.a), xu7.m5247getHeightimpl(this.a));
            }
            surfaceView.getHolder().setFormat(this.b ? -1 : -3);
            int i = this.c;
            gs.a aVar = gs.b;
            if (gs.m2002equalsimpl0(i, aVar.m2006getBehindB_4ceCc())) {
                surfaceView.setZOrderOnTop(false);
            } else if (gs.m2002equalsimpl0(i, aVar.m2007getMediaOverlayB_4ceCc())) {
                surfaceView.setZOrderMediaOverlay(true);
            } else if (gs.m2002equalsimpl0(i, aVar.m2008getOnTopB_4ceCc())) {
                surfaceView.setZOrderOnTop(true);
            }
            surfaceView.setSecure(this.d);
        }
    }

    public static final class h extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ gm6<es, u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(androidx.compose.ui.e eVar, boolean z, long j, int i, boolean z2, gm6<? super es, u1h> gm6Var, int i2, int i3) {
            super(2);
            this.a = eVar;
            this.b = z;
            this.c = j;
            this.d = i;
            this.e = z2;
            this.f = gm6Var;
            this.m = i2;
            this.C = i3;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            hs.m2231AndroidExternalSurface58FFMhA(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x016e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0176  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00ad, please report this as an issue */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: AndroidEmbeddedExternalSurface-sv6N_fY, reason: not valid java name */
    public static final void m2230AndroidEmbeddedExternalSurfacesv6N_fY(@k1b androidx.compose.ui.e eVar, boolean z, long j, @k1b float[] fArr, @dza gm6<? super es, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        long jM5253getZeroYbymL2g;
        int i4;
        nq9 nq9VarM3437boximpl;
        int i5;
        int i6;
        androidx.compose.ui.e eVar3;
        int i7;
        boolean z3;
        long j2;
        cs csVarRememberAndroidEmbeddedExternalSurfaceState;
        boolean z4;
        boolean z5;
        Object objRememberedValue;
        nq9 nq9VarM3437boximpl2;
        boolean zChangedInstance;
        Object objRememberedValue2;
        long j3;
        float[] fArr2;
        i8e i8eVarEndRestartGroup;
        int i8;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(217541314);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (jm2VarStartRestartGroup.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= jm2VarStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                jM5253getZeroYbymL2g = j;
                if ((i2 & 4) == 0 || !jm2VarStartRestartGroup.changed(jM5253getZeroYbymL2g)) {
                    i8 = 128;
                } else {
                    i8 = 256;
                }
                i3 |= i8;
            } else {
                jM5253getZeroYbymL2g = j;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= gu1.l;
            } else if ((i & gu1.l) == 0) {
                if (fArr != null) {
                    nq9VarM3437boximpl = nq9.m3437boximpl(fArr);
                } else {
                    nq9VarM3437boximpl = null;
                }
                if (jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362 || !jm2VarStartRestartGroup.getSkipping()) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 4) != 0) {
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        i7 = i3;
                        z3 = z2;
                        j2 = jM5253getZeroYbymL2g;
                        fArr = null;
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(217541314, i7, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
                    }
                    csVarRememberAndroidEmbeddedExternalSurfaceState = rememberAndroidEmbeddedExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    boolean zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState);
                    int i11 = (i7 & j.b) ^ 384;
                    boolean z6 = zChangedInstance2 | ((i11 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256);
                    if ((57344 & i7) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z6 | z4;
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z5 || objRememberedValue == jm2.a.getEmpty()) {
                        objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var2 = (gm6) objRememberedValue;
                    b bVar = b.a;
                    boolean zChangedInstance3 = ((i11 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256) | jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState) | ((i7 & 112) == 32);
                    if (fArr != null) {
                        nq9VarM3437boximpl2 = nq9.m3437boximpl(fArr);
                    } else {
                        nq9VarM3437boximpl2 = null;
                    }
                    zChangedInstance = zChangedInstance3 | jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl2);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == jm2.a.getEmpty()) {
                        objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var2, eVar3, bVar, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i7 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z2 = z3;
                    j3 = j2;
                    fArr2 = fArr;
                } else {
                    jm2VarStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    eVar3 = eVar2;
                }
                i7 = i3;
                z3 = z2;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(217541314, i7, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
                }
                csVarRememberAndroidEmbeddedExternalSurfaceState = rememberAndroidEmbeddedExternalSurfaceState(jm2VarStartRestartGroup, 0);
                boolean zChangedInstance4 = jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState);
                int i12 = (i7 & j.b) ^ 384;
                boolean z7 = zChangedInstance4 | ((i12 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256);
                if ((57344 & i7) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z7 | z4;
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var3 = (gm6) objRememberedValue;
                b bVar2 = b.a;
                boolean zChangedInstance5 = ((i12 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256) | jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState) | ((i7 & 112) == 32);
                if (fArr != null) {
                    nq9VarM3437boximpl2 = nq9.m3437boximpl(fArr);
                } else {
                    nq9VarM3437boximpl2 = null;
                }
                zChangedInstance = zChangedInstance5 | jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl2);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var3, eVar3, bVar2, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i7 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z2 = z3;
                j3 = j2;
                fArr2 = fArr;
            } else {
                jm2VarStartRestartGroup.skipToGroupEnd();
                fArr2 = fArr;
                eVar3 = eVar2;
                j3 = jM5253getZeroYbymL2g;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(eVar3, z2, j3, fArr2, gm6Var, i, i2));
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
            jM5253getZeroYbymL2g = j;
            if ((i2 & 4) == 0) {
                i8 = 128;
            } else {
                i8 = 128;
            }
            i3 |= i8;
        } else {
            jM5253getZeroYbymL2g = j;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            if (fArr != null) {
                nq9VarM3437boximpl = nq9.m3437boximpl(fArr);
            } else {
                nq9VarM3437boximpl = null;
            }
            if (jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) == 9362) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                    fArr = null;
                } else {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                }
            } else {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                    fArr = null;
                } else {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(217541314, i7, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            csVarRememberAndroidEmbeddedExternalSurfaceState = rememberAndroidEmbeddedExternalSurfaceState(jm2VarStartRestartGroup, 0);
            boolean zChangedInstance6 = jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState);
            int i13 = (i7 & j.b) ^ 384;
            boolean z8 = zChangedInstance6 | ((i13 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256);
            if ((57344 & i7) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z8 | z4;
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            gm6 gm6Var4 = (gm6) objRememberedValue;
            b bVar3 = b.a;
            boolean zChangedInstance7 = ((i13 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256) | jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState) | ((i7 & 112) == 32);
            if (fArr != null) {
                nq9VarM3437boximpl2 = nq9.m3437boximpl(fArr);
            } else {
                nq9VarM3437boximpl2 = null;
            }
            zChangedInstance = zChangedInstance7 | jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl2);
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            kw.AndroidView(gm6Var4, eVar3, bVar3, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i7 << 3) & 112) | 384, 8);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z2 = z3;
            j3 = j2;
            fArr2 = fArr;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                    fArr = null;
                } else {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                }
            } else {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                    fArr = null;
                } else {
                    i7 = i3;
                    z3 = z2;
                    j2 = jM5253getZeroYbymL2g;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(217541314, i7, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            csVarRememberAndroidEmbeddedExternalSurfaceState = rememberAndroidEmbeddedExternalSurfaceState(jm2VarStartRestartGroup, 0);
            boolean zChangedInstance8 = jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState);
            int i14 = (i7 & j.b) ^ 384;
            boolean z9 = zChangedInstance8 | ((i14 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256);
            if ((57344 & i7) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z9 | z4;
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new a(csVarRememberAndroidEmbeddedExternalSurfaceState, j2, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            gm6 gm6Var5 = (gm6) objRememberedValue;
            b bVar4 = b.a;
            boolean zChangedInstance9 = ((i14 <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i7 & 384) == 256) | jm2VarStartRestartGroup.changedInstance(csVarRememberAndroidEmbeddedExternalSurfaceState) | ((i7 & 112) == 32);
            if (fArr != null) {
                nq9VarM3437boximpl2 = nq9.m3437boximpl(fArr);
            } else {
                nq9VarM3437boximpl2 = null;
            }
            zChangedInstance = zChangedInstance9 | jm2VarStartRestartGroup.changedInstance(nq9VarM3437boximpl2);
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new c(j2, csVarRememberAndroidEmbeddedExternalSurfaceState, z3, fArr);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            kw.AndroidView(gm6Var5, eVar3, bVar4, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i7 << 3) & 112) | 384, 8);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z2 = z3;
            j3 = j2;
            fArr2 = fArr;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(eVar3, z2, j3, fArr2, gm6Var, i, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:110:0x0159  */
    /* JADX WARN: Code duplicated, block: B:112:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x016d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0185  */
    /* JADX WARN: Code duplicated, block: B:129:0x018e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7 A[PHI: r2 r3 r4 r12 r15
      0x00e7: PHI (r2v5 androidx.compose.ui.e) = (r2v2 androidx.compose.ui.e), (r2v7 androidx.compose.ui.e) binds: [B:94:0x010e, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r3v11 boolean) = (r3v5 boolean), (r3v12 boolean) binds: [B:94:0x010e, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r4v20 int) = (r4v16 int), (r4v21 int) binds: [B:94:0x010e, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r12v13 long) = (r12v2 long), (r12v1 long) binds: [B:94:0x010e, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r15v7 int) = (r15v3 int), (r15v2 int) binds: [B:94:0x010e, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x00cb, please report this as an issue */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: AndroidExternalSurface-58FFMhA, reason: not valid java name */
    public static final void m2231AndroidExternalSurface58FFMhA(@k1b androidx.compose.ui.e eVar, boolean z, long j, int i, boolean z2, @dza gm6<? super es, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z3;
        long jM5253getZeroYbymL2g;
        int i5;
        int iM2006getBehindB_4ceCc;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        androidx.compose.ui.e eVar3;
        boolean z5;
        boolean z6;
        int i10;
        int i11;
        long j2;
        fs fsVarRememberAndroidExternalSurfaceState;
        boolean z7;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objRememberedValue2;
        long j3;
        int i12;
        boolean z11;
        i8e i8eVarEndRestartGroup;
        int i13;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(640888974);
        int i14 = i3 & 1;
        if (i14 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (jm2VarStartRestartGroup.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        int i15 = i3 & 2;
        if (i15 == 0) {
            if ((i2 & 48) == 0) {
                z3 = z;
                i4 |= jm2VarStartRestartGroup.changed(z3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                jM5253getZeroYbymL2g = j;
                if ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changed(jM5253getZeroYbymL2g)) {
                    i13 = 128;
                } else {
                    i13 = 256;
                }
                i4 |= i13;
            } else {
                jM5253getZeroYbymL2g = j;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    iM2006getBehindB_4ceCc = i;
                    if (jm2VarStartRestartGroup.changed(iM2006getBehindB_4ceCc)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        z4 = z2;
                        if (jm2VarStartRestartGroup.changed(z4)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 74899) == 74898 || !jm2VarStartRestartGroup.getSkipping()) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                            if (i14 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i15 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                            }
                            z5 = z3;
                            if (i7 != 0) {
                                z6 = false;
                            }
                            i10 = iM2006getBehindB_4ceCc;
                            i11 = i4;
                            j2 = jM5253getZeroYbymL2g;
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                            }
                            fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                            if ((458752 & i11) == 131072) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            gm6 gm6Var2 = (gm6) objRememberedValue;
                            f fVar = f.a;
                            boolean z12 = (((i11 & j.b) ^ 384) <= 256 && jm2VarStartRestartGroup.changed(j2)) || (i11 & 384) == 256;
                            if ((i11 & 112) == 32) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            boolean z13 = z12 | z8;
                            if ((i11 & 7168) == 2048) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z13 | z9 | ((57344 & i11) == 16384);
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z10 || objRememberedValue2 == jm2.a.getEmpty()) {
                                objRememberedValue2 = new g(j2, z5, i10, z6);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            kw.AndroidView(gm6Var2, eVar3, fVar, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            z3 = z5;
                            j3 = j2;
                            i12 = i10;
                            z11 = z6;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            eVar3 = eVar2;
                            z5 = z3;
                        }
                        z6 = z4;
                        i10 = iM2006getBehindB_4ceCc;
                        i11 = i4;
                        j2 = jM5253getZeroYbymL2g;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                        if ((458752 & i11) == 131072) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        gm6 gm6Var3 = (gm6) objRememberedValue;
                        f fVar2 = f.a;
                        if (((i11 & j.b) ^ 384) <= 256) {
                        }
                        if ((i11 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z14 = z12 | z8;
                        if ((i11 & 7168) == 2048) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z14 | z9 | ((57344 & i11) == 16384);
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z10) {
                            objRememberedValue2 = new g(j2, z5, i10, z6);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new g(j2, z5, i10, z6);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        kw.AndroidView(gm6Var3, eVar3, fVar2, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z3 = z5;
                        j3 = j2;
                        i12 = i10;
                        z11 = z6;
                    } else {
                        jm2VarStartRestartGroup.skipToGroupEnd();
                        eVar3 = eVar2;
                        j3 = jM5253getZeroYbymL2g;
                        z11 = z4;
                        i12 = iM2006getBehindB_4ceCc;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                z4 = z2;
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((i4 & 74899) == 74898) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var4 = (gm6) objRememberedValue;
                    f fVar3 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z15 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z15 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var4, eVar3, fVar3, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var5 = (gm6) objRememberedValue;
                    f fVar4 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z16 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z16 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var5, eVar3, fVar4, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            iM2006getBehindB_4ceCc = i;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z4 = z2;
                    if (jm2VarStartRestartGroup.changed(z4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((i4 & 74899) == 74898) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var6 = (gm6) objRememberedValue;
                    f fVar5 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z17 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z17 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var6, eVar3, fVar5, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var7 = (gm6) objRememberedValue;
                    f fVar6 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z18 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z18 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var7, eVar3, fVar6, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z4 = z2;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((i4 & 74899) == 74898) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var8 = (gm6) objRememberedValue;
                f fVar7 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z19 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z19 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var8, eVar3, fVar7, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var9 = (gm6) objRememberedValue;
                f fVar8 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z110 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z110 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var9, eVar3, fVar8, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
            }
        }
        i4 |= 48;
        z3 = z;
        if ((i2 & 384) == 0) {
            jM5253getZeroYbymL2g = j;
            if ((i3 & 4) == 0) {
                i13 = 128;
            } else {
                i13 = 128;
            }
            i4 |= i13;
        } else {
            jM5253getZeroYbymL2g = j;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                iM2006getBehindB_4ceCc = i;
                if (jm2VarStartRestartGroup.changed(iM2006getBehindB_4ceCc)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z4 = z2;
                    if (jm2VarStartRestartGroup.changed(z4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((i4 & 74899) == 74898) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var10 = (gm6) objRememberedValue;
                    f fVar9 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z111 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z111 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var10, eVar3, fVar9, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                        }
                        z5 = z3;
                        if (i7 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                    }
                    i10 = iM2006getBehindB_4ceCc;
                    i11 = i4;
                    j2 = jM5253getZeroYbymL2g;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                    if ((458752 & i11) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    gm6 gm6Var11 = (gm6) objRememberedValue;
                    f fVar10 = f.a;
                    if (((i11 & j.b) ^ 384) <= 256) {
                    }
                    if ((i11 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z112 = z12 | z8;
                    if ((i11 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z112 | z9 | ((57344 & i11) == 16384);
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new g(j2, z5, i10, z6);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    kw.AndroidView(gm6Var11, eVar3, fVar10, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z3 = z5;
                    j3 = j2;
                    i12 = i10;
                    z11 = z6;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z4 = z2;
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((i4 & 74899) == 74898) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var12 = (gm6) objRememberedValue;
                f fVar11 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z113 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z113 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var12, eVar3, fVar11, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var13 = (gm6) objRememberedValue;
                f fVar12 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z114 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z114 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var13, eVar3, fVar12, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        iM2006getBehindB_4ceCc = i;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z4 = z2;
                if (jm2VarStartRestartGroup.changed(z4)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((i4 & 74899) == 74898) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var14 = (gm6) objRememberedValue;
                f fVar13 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z115 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z115 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var14, eVar3, fVar13, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i15 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                    }
                    z5 = z3;
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                i10 = iM2006getBehindB_4ceCc;
                i11 = i4;
                j2 = jM5253getZeroYbymL2g;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
                if ((458752 & i11) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                gm6 gm6Var15 = (gm6) objRememberedValue;
                f fVar14 = f.a;
                if (((i11 & j.b) ^ 384) <= 256) {
                }
                if ((i11 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z116 = z12 | z8;
                if ((i11 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z116 | z9 | ((57344 & i11) == 16384);
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new g(j2, z5, i10, z6);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                kw.AndroidView(gm6Var15, eVar3, fVar14, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z3 = z5;
                j3 = j2;
                i12 = i10;
                z11 = z6;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z4 = z2;
        if ((i3 & 32) != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i4 |= i9;
        }
        if ((i4 & 74899) == 74898) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i15 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                }
                z5 = z3;
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            } else {
                if (i14 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i15 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                }
                z5 = z3;
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            }
            i10 = iM2006getBehindB_4ceCc;
            i11 = i4;
            j2 = jM5253getZeroYbymL2g;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
            if ((458752 & i11) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            gm6 gm6Var16 = (gm6) objRememberedValue;
            f fVar15 = f.a;
            if (((i11 & j.b) ^ 384) <= 256) {
            }
            if ((i11 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z117 = z12 | z8;
            if ((i11 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z117 | z9 | ((57344 & i11) == 16384);
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z10) {
                objRememberedValue2 = new g(j2, z5, i10, z6);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new g(j2, z5, i10, z6);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            kw.AndroidView(gm6Var16, eVar3, fVar15, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z3 = z5;
            j3 = j2;
            i12 = i10;
            z11 = z6;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i15 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                }
                z5 = z3;
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            } else {
                if (i14 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i15 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM2006getBehindB_4ceCc = gs.b.m2006getBehindB_4ceCc();
                }
                z5 = z3;
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            }
            i10 = iM2006getBehindB_4ceCc;
            i11 = i4;
            j2 = jM5253getZeroYbymL2g;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(640888974, i11, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            fsVarRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(jm2VarStartRestartGroup, 0);
            if ((458752 & i11) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            zChangedInstance = z7 | jm2VarStartRestartGroup.changedInstance(fsVarRememberAndroidExternalSurfaceState);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new e(gm6Var, fsVarRememberAndroidExternalSurfaceState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            gm6 gm6Var17 = (gm6) objRememberedValue;
            f fVar16 = f.a;
            if (((i11 & j.b) ^ 384) <= 256) {
            }
            if ((i11 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z118 = z12 | z8;
            if ((i11 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z118 | z9 | ((57344 & i11) == 16384);
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z10) {
                objRememberedValue2 = new g(j2, z5, i10, z6);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new g(j2, z5, i10, z6);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            kw.AndroidView(gm6Var17, eVar3, fVar16, null, (gm6) objRememberedValue2, jm2VarStartRestartGroup, ((i11 << 3) & 112) | 384, 8);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z3 = z5;
            j3 = j2;
            i12 = i10;
            z11 = z6;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new h(eVar3, z3, j3, i12, z11, gm6Var, i2, i3));
        }
    }

    @rk2
    private static final cs rememberAndroidEmbeddedExternalSurfaceState(jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1057437053, i, -1, "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:383)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2Var));
            jm2Var.updateRememberedValue(do2Var);
            objRememberedValue = do2Var;
        }
        r13 coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new cs(coroutineScope);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        cs csVar = (cs) objRememberedValue2;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return csVar;
    }

    @rk2
    private static final fs rememberAndroidExternalSurfaceState(jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-873615933, i, -1, "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:189)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2Var));
            jm2Var.updateRememberedValue(do2Var);
            objRememberedValue = do2Var;
        }
        r13 coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new fs(coroutineScope);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        fs fsVar = (fs) objRememberedValue2;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return fsVar;
    }
}
