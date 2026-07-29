package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nMatrix.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,441:1\n39#1:442\n39#1:443\n39#1:444\n42#1,2:445\n42#1,2:447\n42#1,2:449\n42#1,2:451\n42#1,2:453\n42#1,2:455\n42#1,2:457\n42#1,2:459\n42#1,2:461\n42#1,2:463\n42#1,2:465\n42#1,2:467\n42#1,2:469\n42#1,2:471\n42#1,2:473\n42#1,2:475\n39#1:477\n39#1:478\n39#1:479\n39#1:480\n39#1:481\n39#1:482\n39#1:483\n39#1:484\n39#1:485\n39#1:486\n39#1:487\n39#1:488\n39#1:489\n39#1:490\n39#1:491\n39#1:492\n39#1:493\n39#1:494\n39#1:495\n39#1:496\n42#1,2:497\n42#1,2:499\n42#1,2:501\n42#1,2:503\n42#1,2:505\n42#1,2:507\n42#1,2:509\n42#1,2:511\n42#1,2:513\n42#1,2:515\n42#1,2:517\n42#1,2:519\n42#1,2:521\n42#1,2:523\n42#1,2:525\n42#1,2:527\n42#1,2:529\n39#1:531\n39#1:532\n39#1:533\n39#1:534\n39#1:535\n39#1:536\n39#1:537\n39#1:538\n42#1,2:539\n42#1,2:541\n42#1,2:543\n42#1,2:545\n42#1,2:547\n42#1,2:549\n42#1,2:551\n42#1,2:553\n39#1:555\n39#1:556\n39#1:557\n39#1:558\n39#1:559\n39#1:560\n39#1:561\n39#1:562\n42#1,2:563\n42#1,2:565\n42#1,2:567\n42#1,2:569\n42#1,2:571\n42#1,2:573\n42#1,2:575\n42#1,2:577\n39#1:579\n39#1:580\n39#1:581\n39#1:582\n39#1:583\n39#1:584\n39#1:585\n39#1:586\n42#1,2:587\n42#1,2:589\n42#1,2:591\n42#1,2:593\n42#1,2:595\n42#1,2:597\n42#1,2:599\n42#1,2:601\n39#1,5:603\n39#1,5:608\n39#1,5:613\n39#1,5:618\n39#1,5:623\n39#1,5:628\n39#1,5:633\n39#1,5:638\n39#1,5:643\n39#1,5:648\n39#1,5:653\n39#1,5:658\n39#1:663\n39#1:664\n39#1:665\n39#1:666\n39#1:667\n39#1:668\n39#1:669\n39#1:670\n39#1:671\n39#1:672\n39#1:673\n39#1:674\n39#1:675\n39#1:676\n39#1:677\n39#1:678\n42#1,2:679\n42#1,2:681\n42#1,2:683\n42#1,2:685\n*S KotlinDebug\n*F\n+ 1 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n51#1:442\n56#1:443\n57#1:444\n112#1:445,2\n113#1:447,2\n114#1:449,2\n115#1:451,2\n116#1:453,2\n117#1:455,2\n118#1:457,2\n119#1:459,2\n120#1:461,2\n121#1:463,2\n122#1:465,2\n123#1:467,2\n124#1:469,2\n125#1:471,2\n126#1:473,2\n127#1:475,2\n132#1:477\n133#1:478\n134#1:479\n135#1:480\n143#1:481\n144#1:482\n145#1:483\n146#1:484\n147#1:485\n148#1:486\n149#1:487\n150#1:488\n151#1:489\n152#1:490\n153#1:491\n154#1:492\n155#1:493\n156#1:494\n157#1:495\n158#1:496\n177#1:497,2\n178#1:499,2\n179#1:501,2\n180#1:503,2\n181#1:505,2\n182#1:507,2\n183#1:509,2\n184#1:511,2\n185#1:513,2\n186#1:515,2\n187#1:517,2\n188#1:519,2\n189#1:521,2\n190#1:523,2\n191#1:525,2\n192#1:527,2\n201#1:529,2\n220#1:531\n221#1:532\n225#1:533\n226#1:534\n230#1:535\n231#1:536\n235#1:537\n236#1:538\n240#1:539,2\n241#1:541,2\n242#1:543,2\n243#1:545,2\n244#1:547,2\n245#1:549,2\n246#1:551,2\n247#1:553,2\n257#1:555\n258#1:556\n262#1:557\n263#1:558\n267#1:559\n268#1:560\n272#1:561\n273#1:562\n277#1:563,2\n278#1:565,2\n279#1:567,2\n280#1:569,2\n281#1:571,2\n282#1:573,2\n283#1:575,2\n284#1:577,2\n294#1:579\n295#1:580\n299#1:581\n300#1:582\n304#1:583\n305#1:584\n309#1:585\n310#1:586\n314#1:587,2\n315#1:589,2\n316#1:591,2\n317#1:593,2\n318#1:595,2\n319#1:597,2\n320#1:599,2\n321#1:601,2\n326#1:603,5\n327#1:608,5\n328#1:613,5\n329#1:618,5\n330#1:623,5\n331#1:628,5\n332#1:633,5\n333#1:638,5\n334#1:643,5\n335#1:648,5\n336#1:653,5\n337#1:658,5\n342#1:663\n343#1:664\n344#1:665\n345#1:666\n346#1:667\n347#1:668\n348#1:669\n349#1:670\n350#1:671\n351#1:672\n352#1:673\n353#1:674\n354#1:675\n355#1:676\n356#1:677\n357#1:678\n358#1:679,2\n359#1:681,2\n360#1:683,2\n361#1:685,2\n*E\n"})
public final class nq9 {

    @dza
    public static final a b = new a(null);
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 7;
    public static final int i = 10;
    public static final int j = 12;
    public static final int k = 13;
    public static final int l = 14;
    public static final int m = 15;

    @dza
    public final float[] a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ nq9(float[] fArr) {
        this.a = fArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ nq9 m3437boximpl(float[] fArr) {
        return new nq9(fArr);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m3438constructorimpl(@dza float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m3439constructorimpl$default(float[] fArr, int i2, oo3 oo3Var) {
        if ((i2 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return m3438constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3440equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof nq9) && t08.areEqual(fArr, ((nq9) obj).m3460unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3441equalsimpl0(float[] fArr, float[] fArr2) {
        return t08.areEqual(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m3442getimpl(float[] fArr, int i2, int i3) {
        return fArr[(i2 * 4) + i3];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3443hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: invert-impl, reason: not valid java name */
    public static final void m3444invertimpl(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (((((f18 * f29) - (f19 * f28)) + (f20 * f27)) + (f21 * f26)) - (f22 * f25)) + (f23 * f24);
        if (f30 == 0.0f) {
            return;
        }
        float f31 = 1.0f / f30;
        fArr[0] = (((f7 * f29) - (f8 * f28)) + (f9 * f27)) * f31;
        fArr[1] = ((((-f3) * f29) + (f4 * f28)) - (f5 * f27)) * f31;
        fArr[2] = (((f15 * f23) - (f16 * f22)) + (f17 * f21)) * f31;
        fArr[3] = ((((-f11) * f23) + (f12 * f22)) - (f13 * f21)) * f31;
        float f32 = -f6;
        fArr[4] = (((f32 * f29) + (f8 * f26)) - (f9 * f25)) * f31;
        fArr[5] = (((f29 * f2) - (f4 * f26)) + (f5 * f25)) * f31;
        float f33 = -f14;
        fArr[6] = (((f33 * f23) + (f16 * f20)) - (f17 * f19)) * f31;
        fArr[7] = (((f23 * f10) - (f12 * f20)) + (f13 * f19)) * f31;
        fArr[8] = (((f6 * f28) - (f7 * f26)) + (f9 * f24)) * f31;
        fArr[9] = ((((-f2) * f28) + (f26 * f3)) - (f5 * f24)) * f31;
        fArr[10] = (((f14 * f22) - (f15 * f20)) + (f17 * f18)) * f31;
        fArr[11] = ((((-f10) * f22) + (f20 * f11)) - (f13 * f18)) * f31;
        fArr[12] = (((f32 * f27) + (f7 * f25)) - (f8 * f24)) * f31;
        fArr[13] = (((f2 * f27) - (f3 * f25)) + (f4 * f24)) * f31;
        fArr[14] = (((f33 * f21) + (f15 * f19)) - (f16 * f18)) * f31;
        fArr[15] = (((f10 * f21) - (f11 * f19)) + (f12 * f18)) * f31;
    }

    /* JADX INFO: renamed from: map-MK-Hz9U, reason: not valid java name */
    public static final long m3445mapMKHz9U(float[] fArr, long j2) {
        float fM2899getXimpl = kib.m2899getXimpl(j2);
        float fM2900getYimpl = kib.m2900getYimpl(j2);
        float f2 = 1 / (((fArr[3] * fM2899getXimpl) + (fArr[7] * fM2900getYimpl)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return oib.Offset(((fArr[0] * fM2899getXimpl) + (fArr[4] * fM2900getYimpl) + fArr[12]) * f2, f2 * ((fArr[1] * fM2899getXimpl) + (fArr[5] * fM2900getYimpl) + fArr[13]));
    }

    @dza
    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final ocd m3446mapimpl(float[] fArr, @dza ocd ocdVar) {
        long jM3445mapMKHz9U = m3445mapMKHz9U(fArr, oib.Offset(ocdVar.getLeft(), ocdVar.getTop()));
        long jM3445mapMKHz9U2 = m3445mapMKHz9U(fArr, oib.Offset(ocdVar.getLeft(), ocdVar.getBottom()));
        long jM3445mapMKHz9U3 = m3445mapMKHz9U(fArr, oib.Offset(ocdVar.getRight(), ocdVar.getTop()));
        long jM3445mapMKHz9U4 = m3445mapMKHz9U(fArr, oib.Offset(ocdVar.getRight(), ocdVar.getBottom()));
        return new ocd(Math.min(Math.min(kib.m2899getXimpl(jM3445mapMKHz9U), kib.m2899getXimpl(jM3445mapMKHz9U2)), Math.min(kib.m2899getXimpl(jM3445mapMKHz9U3), kib.m2899getXimpl(jM3445mapMKHz9U4))), Math.min(Math.min(kib.m2900getYimpl(jM3445mapMKHz9U), kib.m2900getYimpl(jM3445mapMKHz9U2)), Math.min(kib.m2900getYimpl(jM3445mapMKHz9U3), kib.m2900getYimpl(jM3445mapMKHz9U4))), Math.max(Math.max(kib.m2899getXimpl(jM3445mapMKHz9U), kib.m2899getXimpl(jM3445mapMKHz9U2)), Math.max(kib.m2899getXimpl(jM3445mapMKHz9U3), kib.m2899getXimpl(jM3445mapMKHz9U4))), Math.max(Math.max(kib.m2900getYimpl(jM3445mapMKHz9U), kib.m2900getYimpl(jM3445mapMKHz9U2)), Math.max(kib.m2900getYimpl(jM3445mapMKHz9U3), kib.m2900getYimpl(jM3445mapMKHz9U4))));
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m3448resetimpl(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                fArr[(i3 * 4) + i2] = i2 == i3 ? 1.0f : 0.0f;
                i3++;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: rotateX-impl, reason: not valid java name */
    public static final void m3449rotateXimpl(float[] fArr, float f2) {
        double d2 = (((double) f2) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[5];
        float f6 = fArr[6];
        float f7 = fArr[9];
        float f8 = fArr[10];
        float f9 = fArr[13];
        float f10 = fArr[14];
        fArr[1] = (f3 * fCos) - (f4 * fSin);
        fArr[2] = (f3 * fSin) + (f4 * fCos);
        fArr[5] = (f5 * fCos) - (f6 * fSin);
        fArr[6] = (f5 * fSin) + (f6 * fCos);
        fArr[9] = (f7 * fCos) - (f8 * fSin);
        fArr[10] = (f7 * fSin) + (f8 * fCos);
        fArr[13] = (f9 * fCos) - (f10 * fSin);
        fArr[14] = (f9 * fSin) + (f10 * fCos);
    }

    /* JADX INFO: renamed from: rotateY-impl, reason: not valid java name */
    public static final void m3450rotateYimpl(float[] fArr, float f2) {
        double d2 = (((double) f2) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f3 = fArr[0];
        float f4 = fArr[2];
        float f5 = fArr[4];
        float f6 = fArr[6];
        float f7 = fArr[8];
        float f8 = fArr[10];
        float f9 = fArr[12];
        float f10 = fArr[14];
        fArr[0] = (f3 * fCos) + (f4 * fSin);
        fArr[2] = ((-f3) * fSin) + (f4 * fCos);
        fArr[4] = (f5 * fCos) + (f6 * fSin);
        fArr[6] = ((-f5) * fSin) + (f6 * fCos);
        fArr[8] = (f7 * fCos) + (f8 * fSin);
        fArr[10] = ((-f7) * fSin) + (f8 * fCos);
        fArr[12] = (f9 * fCos) + (f10 * fSin);
        fArr[14] = ((-f9) * fSin) + (f10 * fCos);
    }

    /* JADX INFO: renamed from: rotateZ-impl, reason: not valid java name */
    public static final void m3451rotateZimpl(float[] fArr, float f2) {
        double d2 = (((double) f2) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f3 = fArr[0];
        float f4 = fArr[4];
        float f5 = (fCos * f3) + (fSin * f4);
        float f6 = -fSin;
        float f7 = fArr[1];
        float f8 = fArr[5];
        float f9 = (fCos * f7) + (fSin * f8);
        float f10 = fArr[2];
        float f11 = fArr[6];
        float f12 = (fCos * f10) + (fSin * f11);
        float f13 = fArr[3];
        float f14 = fArr[7];
        fArr[0] = f5;
        fArr[1] = f9;
        fArr[2] = f12;
        fArr[3] = (fCos * f13) + (fSin * f14);
        fArr[4] = (f3 * f6) + (f4 * fCos);
        fArr[5] = (f7 * f6) + (f8 * fCos);
        fArr[6] = (f10 * f6) + (f11 * fCos);
        fArr[7] = (f6 * f13) + (fCos * f14);
    }

    /* JADX INFO: renamed from: scale-impl, reason: not valid java name */
    public static final void m3452scaleimpl(float[] fArr, float f2, float f3, float f4) {
        fArr[0] = fArr[0] * f2;
        fArr[1] = fArr[1] * f2;
        fArr[2] = fArr[2] * f2;
        fArr[3] = fArr[3] * f2;
        fArr[4] = fArr[4] * f3;
        fArr[5] = fArr[5] * f3;
        fArr[6] = fArr[6] * f3;
        fArr[7] = fArr[7] * f3;
        fArr[8] = fArr[8] * f4;
        fArr[9] = fArr[9] * f4;
        fArr[10] = fArr[10] * f4;
        fArr[11] = fArr[11] * f4;
    }

    /* JADX INFO: renamed from: scale-impl$default, reason: not valid java name */
    public static /* synthetic */ void m3453scaleimpl$default(float[] fArr, float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 1.0f;
        }
        m3452scaleimpl(fArr, f2, f3, f4);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m3454setimpl(float[] fArr, int i2, int i3, float f2) {
        fArr[(i2 * 4) + i3] = f2;
    }

    /* JADX INFO: renamed from: setFrom-58bKbWc, reason: not valid java name */
    public static final void m3455setFrom58bKbWc(float[] fArr, @dza float[] fArr2) {
        for (int i2 = 0; i2 < 16; i2++) {
            fArr[i2] = fArr2[i2];
        }
    }

    /* JADX INFO: renamed from: timesAssign-58bKbWc, reason: not valid java name */
    public static final void m3456timesAssign58bKbWc(float[] fArr, @dza float[] fArr2) {
        float fM4003dotp89u6pk = qq9.m4003dotp89u6pk(fArr, 0, fArr2, 0);
        float fM4003dotp89u6pk2 = qq9.m4003dotp89u6pk(fArr, 0, fArr2, 1);
        float fM4003dotp89u6pk3 = qq9.m4003dotp89u6pk(fArr, 0, fArr2, 2);
        float fM4003dotp89u6pk4 = qq9.m4003dotp89u6pk(fArr, 0, fArr2, 3);
        float fM4003dotp89u6pk5 = qq9.m4003dotp89u6pk(fArr, 1, fArr2, 0);
        float fM4003dotp89u6pk6 = qq9.m4003dotp89u6pk(fArr, 1, fArr2, 1);
        float fM4003dotp89u6pk7 = qq9.m4003dotp89u6pk(fArr, 1, fArr2, 2);
        float fM4003dotp89u6pk8 = qq9.m4003dotp89u6pk(fArr, 1, fArr2, 3);
        float fM4003dotp89u6pk9 = qq9.m4003dotp89u6pk(fArr, 2, fArr2, 0);
        float fM4003dotp89u6pk10 = qq9.m4003dotp89u6pk(fArr, 2, fArr2, 1);
        float fM4003dotp89u6pk11 = qq9.m4003dotp89u6pk(fArr, 2, fArr2, 2);
        float fM4003dotp89u6pk12 = qq9.m4003dotp89u6pk(fArr, 2, fArr2, 3);
        float fM4003dotp89u6pk13 = qq9.m4003dotp89u6pk(fArr, 3, fArr2, 0);
        float fM4003dotp89u6pk14 = qq9.m4003dotp89u6pk(fArr, 3, fArr2, 1);
        float fM4003dotp89u6pk15 = qq9.m4003dotp89u6pk(fArr, 3, fArr2, 2);
        float fM4003dotp89u6pk16 = qq9.m4003dotp89u6pk(fArr, 3, fArr2, 3);
        fArr[0] = fM4003dotp89u6pk;
        fArr[1] = fM4003dotp89u6pk2;
        fArr[2] = fM4003dotp89u6pk3;
        fArr[3] = fM4003dotp89u6pk4;
        fArr[4] = fM4003dotp89u6pk5;
        fArr[5] = fM4003dotp89u6pk6;
        fArr[6] = fM4003dotp89u6pk7;
        fArr[7] = fM4003dotp89u6pk8;
        fArr[8] = fM4003dotp89u6pk9;
        fArr[9] = fM4003dotp89u6pk10;
        fArr[10] = fM4003dotp89u6pk11;
        fArr[11] = fM4003dotp89u6pk12;
        fArr[12] = fM4003dotp89u6pk13;
        fArr[13] = fM4003dotp89u6pk14;
        fArr[14] = fM4003dotp89u6pk15;
        fArr[15] = fM4003dotp89u6pk16;
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3457toStringimpl(float[] fArr) {
        return nlf.trimIndent("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    /* JADX INFO: renamed from: translate-impl, reason: not valid java name */
    public static final void m3458translateimpl(float[] fArr, float f2, float f3, float f4) {
        float f5 = (fArr[0] * f2) + (fArr[4] * f3) + (fArr[8] * f4) + fArr[12];
        float f6 = (fArr[1] * f2) + (fArr[5] * f3) + (fArr[9] * f4) + fArr[13];
        float f7 = (fArr[2] * f2) + (fArr[6] * f3) + (fArr[10] * f4) + fArr[14];
        float f8 = (fArr[3] * f2) + (fArr[7] * f3) + (fArr[11] * f4) + fArr[15];
        fArr[12] = f5;
        fArr[13] = f6;
        fArr[14] = f7;
        fArr[15] = f8;
    }

    /* JADX INFO: renamed from: translate-impl$default, reason: not valid java name */
    public static /* synthetic */ void m3459translateimpl$default(float[] fArr, float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        m3458translateimpl(fArr, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        return m3440equalsimpl(this.a, obj);
    }

    @dza
    public final float[] getValues() {
        return this.a;
    }

    public int hashCode() {
        return m3443hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3457toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m3460unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final void m3447mapimpl(float[] fArr, @dza aqa aqaVar) {
        long jM3445mapMKHz9U = m3445mapMKHz9U(fArr, oib.Offset(aqaVar.getLeft(), aqaVar.getTop()));
        long jM3445mapMKHz9U2 = m3445mapMKHz9U(fArr, oib.Offset(aqaVar.getLeft(), aqaVar.getBottom()));
        long jM3445mapMKHz9U3 = m3445mapMKHz9U(fArr, oib.Offset(aqaVar.getRight(), aqaVar.getTop()));
        long jM3445mapMKHz9U4 = m3445mapMKHz9U(fArr, oib.Offset(aqaVar.getRight(), aqaVar.getBottom()));
        aqaVar.setLeft(Math.min(Math.min(kib.m2899getXimpl(jM3445mapMKHz9U), kib.m2899getXimpl(jM3445mapMKHz9U2)), Math.min(kib.m2899getXimpl(jM3445mapMKHz9U3), kib.m2899getXimpl(jM3445mapMKHz9U4))));
        aqaVar.setTop(Math.min(Math.min(kib.m2900getYimpl(jM3445mapMKHz9U), kib.m2900getYimpl(jM3445mapMKHz9U2)), Math.min(kib.m2900getYimpl(jM3445mapMKHz9U3), kib.m2900getYimpl(jM3445mapMKHz9U4))));
        aqaVar.setRight(Math.max(Math.max(kib.m2899getXimpl(jM3445mapMKHz9U), kib.m2899getXimpl(jM3445mapMKHz9U2)), Math.max(kib.m2899getXimpl(jM3445mapMKHz9U3), kib.m2899getXimpl(jM3445mapMKHz9U4))));
        aqaVar.setBottom(Math.max(Math.max(kib.m2900getYimpl(jM3445mapMKHz9U), kib.m2900getYimpl(jM3445mapMKHz9U2)), Math.max(kib.m2900getYimpl(jM3445mapMKHz9U3), kib.m2900getYimpl(jM3445mapMKHz9U4))));
    }
}
