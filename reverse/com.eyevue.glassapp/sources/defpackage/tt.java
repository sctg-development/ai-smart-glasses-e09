package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class tt {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
        }
    }

    @dza
    public static final pvb Paint() {
        return new st();
    }

    @dza
    public static final pvb asComposePaint(@dza Paint paint) {
        return new st(paint);
    }

    public static final float getNativeAlpha(@dza Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final boolean getNativeAntiAlias(@dza Paint paint) {
        return paint.isAntiAlias();
    }

    public static final long getNativeColor(@dza Paint paint) {
        return p92.Color(paint.getColor());
    }

    public static final int getNativeFilterQuality(@dza Paint paint) {
        return !paint.isFilterBitmap() ? yj5.b.m5459getNonefv9h1I() : yj5.b.m5457getLowfv9h1I();
    }

    public static final int getNativeStrokeCap(@dza Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i = strokeCap == null ? -1 : a.b[strokeCap.ordinal()];
        if (i == 1) {
            return smf.b.m4405getButtKaPHkGw();
        }
        if (i != 2) {
            return i != 3 ? smf.b.m4405getButtKaPHkGw() : smf.b.m4407getSquareKaPHkGw();
        }
        return smf.b.m4406getRoundKaPHkGw();
    }

    public static final int getNativeStrokeJoin(@dza Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i = strokeJoin == null ? -1 : a.c[strokeJoin.ordinal()];
        if (i == 1) {
            return umf.b.m4679getMiterLxFBmk8();
        }
        if (i != 2) {
            return i != 3 ? umf.b.m4679getMiterLxFBmk8() : umf.b.m4680getRoundLxFBmk8();
        }
        return umf.b.m4678getBevelLxFBmk8();
    }

    public static final float getNativeStrokeMiterLimit(@dza Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float getNativeStrokeWidth(@dza Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final int getNativeStyle(@dza Paint paint) {
        Paint.Style style = paint.getStyle();
        return (style == null ? -1 : a.a[style.ordinal()]) == 1 ? yvb.b.m5569getStrokeTiuSbCo() : yvb.b.m5568getFillTiuSbCo();
    }

    @dza
    public static final Paint makeNativePaint() {
        return new Paint(7);
    }

    public static final void setNativeAlpha(@dza Paint paint, float f) {
        paint.setAlpha((int) Math.rint(f * 255.0f));
    }

    public static final void setNativeAntiAlias(@dza Paint paint, boolean z) {
        paint.setAntiAlias(z);
    }

    /* JADX INFO: renamed from: setNativeBlendMode-GB0RdKg, reason: not valid java name */
    public static final void m4541setNativeBlendModeGB0RdKg(@dza Paint paint, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            nyh.a.m3524setBlendModeGB0RdKg(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(xp.m5232toPorterDuffModes9anfk8(i)));
        }
    }

    /* JADX INFO: renamed from: setNativeColor-4WTKRHQ, reason: not valid java name */
    public static final void m4542setNativeColor4WTKRHQ(@dza Paint paint, long j) {
        paint.setColor(p92.m3839toArgb8_81llA(j));
    }

    public static final void setNativeColorFilter(@dza Paint paint, @k1b j92 j92Var) {
        paint.setColorFilter(j92Var != null ? iq.asAndroidColorFilter(j92Var) : null);
    }

    /* JADX INFO: renamed from: setNativeFilterQuality-50PEsBU, reason: not valid java name */
    public static final void m4543setNativeFilterQuality50PEsBU(@dza Paint paint, int i) {
        paint.setFilterBitmap(!yj5.m5452equalsimpl0(i, yj5.b.m5459getNonefv9h1I()));
    }

    public static final void setNativePathEffect(@dza Paint paint, @k1b b2c b2cVar) {
        bu buVar = (bu) b2cVar;
        paint.setPathEffect(buVar != null ? buVar.getNativePathEffect() : null);
    }

    public static final void setNativeShader(@dza Paint paint, @k1b Shader shader) {
        paint.setShader(shader);
    }

    /* JADX INFO: renamed from: setNativeStrokeCap-CSYIeUk, reason: not valid java name */
    public static final void m4544setNativeStrokeCapCSYIeUk(@dza Paint paint, int i) {
        Paint.Cap cap;
        smf.a aVar = smf.b;
        if (smf.m4401equalsimpl0(i, aVar.m4407getSquareKaPHkGw())) {
            cap = Paint.Cap.SQUARE;
        } else if (smf.m4401equalsimpl0(i, aVar.m4406getRoundKaPHkGw())) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = smf.m4401equalsimpl0(i, aVar.m4405getButtKaPHkGw()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: setNativeStrokeJoin-kLtJ_vA, reason: not valid java name */
    public static final void m4545setNativeStrokeJoinkLtJ_vA(@dza Paint paint, int i) {
        Paint.Join join;
        umf.a aVar = umf.b;
        if (umf.m4674equalsimpl0(i, aVar.m4679getMiterLxFBmk8())) {
            join = Paint.Join.MITER;
        } else if (umf.m4674equalsimpl0(i, aVar.m4678getBevelLxFBmk8())) {
            join = Paint.Join.BEVEL;
        } else {
            join = umf.m4674equalsimpl0(i, aVar.m4680getRoundLxFBmk8()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public static final void setNativeStrokeMiterLimit(@dza Paint paint, float f) {
        paint.setStrokeMiter(f);
    }

    public static final void setNativeStrokeWidth(@dza Paint paint, float f) {
        paint.setStrokeWidth(f);
    }

    /* JADX INFO: renamed from: setNativeStyle--5YerkU, reason: not valid java name */
    public static final void m4546setNativeStyle5YerkU(@dza Paint paint, int i) {
        paint.setStyle(yvb.m5564equalsimpl0(i, yvb.b.m5569getStrokeTiuSbCo()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
