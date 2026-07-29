package defpackage;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n+ 2 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,2769:1\n42#2,2:2770\n42#2,2:2772\n42#2,2:2774\n42#2,2:2776\n42#2,2:2778\n42#2,2:2780\n42#2,2:2782\n42#2,2:2784\n42#2,2:2786\n42#2,2:2788\n42#2,2:2790\n42#2,2:2792\n42#2,2:2794\n42#2,2:2796\n42#2,2:2798\n42#2,2:2800\n39#2:2802\n39#2:2803\n39#2:2804\n39#2:2805\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n*L\n2527#1:2770,2\n2528#1:2772,2\n2529#1:2774,2\n2530#1:2776,2\n2531#1:2778,2\n2532#1:2780,2\n2533#1:2782,2\n2534#1:2784,2\n2535#1:2786,2\n2536#1:2788,2\n2537#1:2790,2\n2538#1:2792,2\n2539#1:2794,2\n2540#1:2796,2\n2541#1:2798,2\n2542#1:2800,2\n2556#1:2802\n2557#1:2803\n2558#1:2804\n2559#1:2805\n*E\n"})
public final class gr {

    @dza
    public static gm6<? super ugc, ? extends ugc> a = a.a;
    public static final long b = 8;

    public static final class a extends ah8 implements gm6<ugc, ugc> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final ugc invoke(@dza ugc ugcVar) {
            return ugcVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean containsDescendant(View view, View view2) {
        if (t08.areEqual(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dot-p89u6pk, reason: not valid java name */
    private static final float m1996dotp89u6pk(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3] * fArr2[i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 3] * fArr2[12 + i2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hv2 getContentCaptureSessionCompat(View view) {
        xfh.setImportantForContentCapture(view, 1);
        return xfh.getContentCaptureSession(view);
    }

    @dza
    public static final gm6<ugc, ugc> getPlatformTextInputServiceInterceptor() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preTransform-JiSxe2E, reason: not valid java name */
    public static final void m1997preTransformJiSxe2E(float[] fArr, float[] fArr2) {
        float fM1996dotp89u6pk = m1996dotp89u6pk(fArr2, 0, fArr, 0);
        float fM1996dotp89u6pk2 = m1996dotp89u6pk(fArr2, 0, fArr, 1);
        float fM1996dotp89u6pk3 = m1996dotp89u6pk(fArr2, 0, fArr, 2);
        float fM1996dotp89u6pk4 = m1996dotp89u6pk(fArr2, 0, fArr, 3);
        float fM1996dotp89u6pk5 = m1996dotp89u6pk(fArr2, 1, fArr, 0);
        float fM1996dotp89u6pk6 = m1996dotp89u6pk(fArr2, 1, fArr, 1);
        float fM1996dotp89u6pk7 = m1996dotp89u6pk(fArr2, 1, fArr, 2);
        float fM1996dotp89u6pk8 = m1996dotp89u6pk(fArr2, 1, fArr, 3);
        float fM1996dotp89u6pk9 = m1996dotp89u6pk(fArr2, 2, fArr, 0);
        float fM1996dotp89u6pk10 = m1996dotp89u6pk(fArr2, 2, fArr, 1);
        float fM1996dotp89u6pk11 = m1996dotp89u6pk(fArr2, 2, fArr, 2);
        float fM1996dotp89u6pk12 = m1996dotp89u6pk(fArr2, 2, fArr, 3);
        float fM1996dotp89u6pk13 = m1996dotp89u6pk(fArr2, 3, fArr, 0);
        float fM1996dotp89u6pk14 = m1996dotp89u6pk(fArr2, 3, fArr, 1);
        float fM1996dotp89u6pk15 = m1996dotp89u6pk(fArr2, 3, fArr, 2);
        float fM1996dotp89u6pk16 = m1996dotp89u6pk(fArr2, 3, fArr, 3);
        fArr[0] = fM1996dotp89u6pk;
        fArr[1] = fM1996dotp89u6pk2;
        fArr[2] = fM1996dotp89u6pk3;
        fArr[3] = fM1996dotp89u6pk4;
        fArr[4] = fM1996dotp89u6pk5;
        fArr[5] = fM1996dotp89u6pk6;
        fArr[6] = fM1996dotp89u6pk7;
        fArr[7] = fM1996dotp89u6pk8;
        fArr[8] = fM1996dotp89u6pk9;
        fArr[9] = fM1996dotp89u6pk10;
        fArr[10] = fM1996dotp89u6pk11;
        fArr[11] = fM1996dotp89u6pk12;
        fArr[12] = fM1996dotp89u6pk13;
        fArr[13] = fM1996dotp89u6pk14;
        fArr[14] = fM1996dotp89u6pk15;
        fArr[15] = fM1996dotp89u6pk16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preTranslate-cG2Xzmc, reason: not valid java name */
    public static final void m1998preTranslatecG2Xzmc(float[] fArr, float f, float f2, float[] fArr2) {
        nq9.m3448resetimpl(fArr2);
        nq9.m3459translateimpl$default(fArr2, f, f2, 0.0f, 4, null);
        m1997preTransformJiSxe2E(fArr, fArr2);
    }

    public static final void setPlatformTextInputServiceInterceptor(@dza gm6<? super ugc, ? extends ugc> gm6Var) {
        a = gm6Var;
    }
}
