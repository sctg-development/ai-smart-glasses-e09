package defpackage;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class xp {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BlendMode.values().length];
            try {
                iArr[BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-s9anfk8, reason: not valid java name */
    public static final boolean m5230isSupporteds9anfk8(int i) {
        return Build.VERSION.SDK_INT >= 29 || u31.m4591equalsimpl0(i, u31.b.m4622getSrcOver0nO6VwU()) || m5232toPorterDuffModes9anfk8(i) != PorterDuff.Mode.SRC_OVER;
    }

    @smd(29)
    @dza
    /* JADX INFO: renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final BlendMode m5231toAndroidBlendModes9anfk8(int i) {
        u31.a aVar = u31.b;
        if (u31.m4591equalsimpl0(i, aVar.m4595getClear0nO6VwU())) {
            return BlendMode.CLEAR;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4618getSrc0nO6VwU())) {
            return BlendMode.SRC;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4601getDst0nO6VwU())) {
            return BlendMode.DST;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4622getSrcOver0nO6VwU())) {
            return BlendMode.SRC_OVER;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4605getDstOver0nO6VwU())) {
            return BlendMode.DST_OVER;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4620getSrcIn0nO6VwU())) {
            return BlendMode.SRC_IN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4603getDstIn0nO6VwU())) {
            return BlendMode.DST_IN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4621getSrcOut0nO6VwU())) {
            return BlendMode.SRC_OUT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4604getDstOut0nO6VwU())) {
            return BlendMode.DST_OUT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4619getSrcAtop0nO6VwU())) {
            return BlendMode.SRC_ATOP;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4602getDstAtop0nO6VwU())) {
            return BlendMode.DST_ATOP;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4623getXor0nO6VwU())) {
            return BlendMode.XOR;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4614getPlus0nO6VwU())) {
            return BlendMode.PLUS;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4611getModulate0nO6VwU())) {
            return BlendMode.MODULATE;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4616getScreen0nO6VwU())) {
            return BlendMode.SCREEN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4613getOverlay0nO6VwU())) {
            return BlendMode.OVERLAY;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4599getDarken0nO6VwU())) {
            return BlendMode.DARKEN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4609getLighten0nO6VwU())) {
            return BlendMode.LIGHTEN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4598getColorDodge0nO6VwU())) {
            return BlendMode.COLOR_DODGE;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4597getColorBurn0nO6VwU())) {
            return BlendMode.COLOR_BURN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4607getHardlight0nO6VwU())) {
            return BlendMode.HARD_LIGHT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4617getSoftlight0nO6VwU())) {
            return BlendMode.SOFT_LIGHT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4600getDifference0nO6VwU())) {
            return BlendMode.DIFFERENCE;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4606getExclusion0nO6VwU())) {
            return BlendMode.EXCLUSION;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4612getMultiply0nO6VwU())) {
            return BlendMode.MULTIPLY;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4608getHue0nO6VwU())) {
            return BlendMode.HUE;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4615getSaturation0nO6VwU())) {
            return BlendMode.SATURATION;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4596getColor0nO6VwU())) {
            return BlendMode.COLOR;
        }
        return u31.m4591equalsimpl0(i, aVar.m4610getLuminosity0nO6VwU()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    @smd(29)
    public static final int toComposeBlendMode(@dza BlendMode blendMode) {
        switch (a.a[blendMode.ordinal()]) {
            case 1:
                return u31.b.m4595getClear0nO6VwU();
            case 2:
                return u31.b.m4618getSrc0nO6VwU();
            case 3:
                return u31.b.m4601getDst0nO6VwU();
            case 4:
                return u31.b.m4622getSrcOver0nO6VwU();
            case 5:
                return u31.b.m4605getDstOver0nO6VwU();
            case 6:
                return u31.b.m4620getSrcIn0nO6VwU();
            case 7:
                return u31.b.m4603getDstIn0nO6VwU();
            case 8:
                return u31.b.m4621getSrcOut0nO6VwU();
            case 9:
                return u31.b.m4604getDstOut0nO6VwU();
            case 10:
                return u31.b.m4619getSrcAtop0nO6VwU();
            case 11:
                return u31.b.m4602getDstAtop0nO6VwU();
            case 12:
                return u31.b.m4623getXor0nO6VwU();
            case 13:
                return u31.b.m4614getPlus0nO6VwU();
            case 14:
                return u31.b.m4611getModulate0nO6VwU();
            case 15:
                return u31.b.m4616getScreen0nO6VwU();
            case 16:
                return u31.b.m4613getOverlay0nO6VwU();
            case 17:
                return u31.b.m4599getDarken0nO6VwU();
            case 18:
                return u31.b.m4609getLighten0nO6VwU();
            case 19:
                return u31.b.m4598getColorDodge0nO6VwU();
            case 20:
                return u31.b.m4597getColorBurn0nO6VwU();
            case 21:
                return u31.b.m4607getHardlight0nO6VwU();
            case 22:
                return u31.b.m4617getSoftlight0nO6VwU();
            case 23:
                return u31.b.m4600getDifference0nO6VwU();
            case 24:
                return u31.b.m4606getExclusion0nO6VwU();
            case 25:
                return u31.b.m4612getMultiply0nO6VwU();
            case 26:
                return u31.b.m4608getHue0nO6VwU();
            case 27:
                return u31.b.m4615getSaturation0nO6VwU();
            case 28:
                return u31.b.m4596getColor0nO6VwU();
            case 29:
                return u31.b.m4610getLuminosity0nO6VwU();
            default:
                return u31.b.m4622getSrcOver0nO6VwU();
        }
    }

    @dza
    /* JADX INFO: renamed from: toPorterDuffMode-s9anfk8, reason: not valid java name */
    public static final PorterDuff.Mode m5232toPorterDuffModes9anfk8(int i) {
        u31.a aVar = u31.b;
        if (u31.m4591equalsimpl0(i, aVar.m4595getClear0nO6VwU())) {
            return PorterDuff.Mode.CLEAR;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4618getSrc0nO6VwU())) {
            return PorterDuff.Mode.SRC;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4601getDst0nO6VwU())) {
            return PorterDuff.Mode.DST;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4622getSrcOver0nO6VwU())) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4605getDstOver0nO6VwU())) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4620getSrcIn0nO6VwU())) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4603getDstIn0nO6VwU())) {
            return PorterDuff.Mode.DST_IN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4621getSrcOut0nO6VwU())) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4604getDstOut0nO6VwU())) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4619getSrcAtop0nO6VwU())) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4602getDstAtop0nO6VwU())) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4623getXor0nO6VwU())) {
            return PorterDuff.Mode.XOR;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4614getPlus0nO6VwU())) {
            return PorterDuff.Mode.ADD;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4616getScreen0nO6VwU())) {
            return PorterDuff.Mode.SCREEN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4613getOverlay0nO6VwU())) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4599getDarken0nO6VwU())) {
            return PorterDuff.Mode.DARKEN;
        }
        if (u31.m4591equalsimpl0(i, aVar.m4609getLighten0nO6VwU())) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return u31.m4591equalsimpl0(i, aVar.m4611getModulate0nO6VwU()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
