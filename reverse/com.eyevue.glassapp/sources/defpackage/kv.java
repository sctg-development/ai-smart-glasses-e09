package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidTextPaint.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,203:1\n1#2:204\n696#3:205\n198#4:206\n*S KotlinDebug\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n*L\n105#1:205\n131#1:206\n*E\n"})
public final class kv extends TextPaint {
    public static final int i = 8;

    @k1b
    public pvb a;

    @dza
    public o1g b;
    public int c;

    @dza
    public dpe d;

    @k1b
    public qc1 e;

    @k1b
    public bff<? extends Shader> f;

    @k1b
    public v3f g;

    @k1b
    public fi4 h;

    public static final class a extends ah8 implements dm6<Shader> {
        public final /* synthetic */ qc1 a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qc1 qc1Var, long j) {
            super(0);
            this.a = qc1Var;
            this.b = j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Shader invoke() {
            return ((zoe) this.a).mo1090createShaderuvyYCjk(this.b);
        }
    }

    public kv(int i2, float f) {
        super(i2);
        ((TextPaint) this).density = f;
        this.b = o1g.b.getNone();
        this.c = wh4.v.m5075getDefaultBlendMode0nO6VwU();
        this.d = dpe.d.getNone();
    }

    private final void clearShader() {
        this.f = null;
        this.e = null;
        this.g = null;
        setShader(null);
    }

    @mkh
    public static /* synthetic */ void getBrush$ui_text_release$annotations() {
    }

    @mkh
    /* JADX INFO: renamed from: getBrushSize-VsRJwc0$ui_text_release$annotations, reason: not valid java name */
    public static /* synthetic */ void m2977getBrushSizeVsRJwc0$ui_text_release$annotations() {
    }

    private final pvb getComposePaint() {
        pvb pvbVar = this.a;
        if (pvbVar != null) {
            return pvbVar;
        }
        pvb pvbVarAsComposePaint = tt.asComposePaint(this);
        this.a = pvbVarAsComposePaint;
        return pvbVarAsComposePaint;
    }

    @mkh
    public static /* synthetic */ void getShadow$ui_text_release$annotations() {
    }

    /* JADX INFO: renamed from: setBrush-12SF9DM$default, reason: not valid java name */
    public static /* synthetic */ void m2978setBrush12SF9DM$default(kv kvVar, qc1 qc1Var, long j, float f, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = Float.NaN;
        }
        kvVar.m2982setBrush12SF9DM(qc1Var, j, f);
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2979getBlendMode0nO6VwU() {
        return this.c;
    }

    @k1b
    public final qc1 getBrush$ui_text_release() {
        return this.e;
    }

    @k1b
    /* JADX INFO: renamed from: getBrushSize-VsRJwc0$ui_text_release, reason: not valid java name */
    public final v3f m2980getBrushSizeVsRJwc0$ui_text_release() {
        return this.g;
    }

    @k1b
    public final bff<Shader> getShaderState$ui_text_release() {
        return this.f;
    }

    @dza
    public final dpe getShadow$ui_text_release() {
        return this.d;
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m2981setBlendModes9anfk8(int i2) {
        if (u31.m4591equalsimpl0(i2, this.c)) {
            return;
        }
        getComposePaint().mo3887setBlendModes9anfk8(i2);
        this.c = i2;
    }

    public final void setBrush$ui_text_release(@k1b qc1 qc1Var) {
        this.e = qc1Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX INFO: renamed from: setBrush-12SF9DM, reason: not valid java name */
    public final void m2982setBrush12SF9DM(@k1b qc1 qc1Var, long j, float f) {
        if (qc1Var == null) {
            clearShader();
            return;
        }
        if (qc1Var instanceof p8f) {
            m2984setColor8_81llA(y1g.m5355modulateDxMtmZc(((p8f) qc1Var).m3828getValue0d7_KjU(), f));
            return;
        }
        if (qc1Var instanceof zoe) {
            if (t08.areEqual(this.e, qc1Var)) {
                v3f v3fVar = this.g;
                if (!(v3fVar == null ? false : v3f.m4814equalsimpl0(v3fVar.m4823unboximpl(), j))) {
                    if (j != rp7.d) {
                        this.e = qc1Var;
                        this.g = v3f.m4806boximpl(j);
                        this.f = j7f.derivedStateOf(new a(qc1Var, j));
                    }
                }
            } else {
                if (j != rp7.d) {
                    this.e = qc1Var;
                    this.g = v3f.m4806boximpl(j);
                    this.f = j7f.derivedStateOf(new a(qc1Var, j));
                }
            }
            pvb composePaint = getComposePaint();
            bff<? extends Shader> bffVar = this.f;
            composePaint.setShader(bffVar != null ? bffVar.getValue() : null);
            lv.setAlpha(this, f);
        }
    }

    /* JADX INFO: renamed from: setBrushSize-iaC8Vc4$ui_text_release, reason: not valid java name */
    public final void m2983setBrushSizeiaC8Vc4$ui_text_release(@k1b v3f v3fVar) {
        this.g = v3fVar;
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m2984setColor8_81llA(long j) {
        if (j != 16) {
            setColor(p92.m3839toArgb8_81llA(j));
            clearShader();
        }
    }

    public final void setDrawStyle(@k1b fi4 fi4Var) {
        if (fi4Var == null || t08.areEqual(this.h, fi4Var)) {
            return;
        }
        this.h = fi4Var;
        if (t08.areEqual(fi4Var, oj5.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (fi4Var instanceof rmf) {
            getComposePaint().mo3892setStylek9PVt8s(yvb.b.m5569getStrokeTiuSbCo());
            rmf rmfVar = (rmf) fi4Var;
            getComposePaint().setStrokeWidth(rmfVar.getWidth());
            getComposePaint().setStrokeMiterLimit(rmfVar.getMiter());
            getComposePaint().mo3891setStrokeJoinWw9F2mQ(rmfVar.m4184getJoinLxFBmk8());
            getComposePaint().mo3890setStrokeCapBeK7IIE(rmfVar.m4183getCapKaPHkGw());
            getComposePaint().setPathEffect(rmfVar.getPathEffect());
        }
    }

    public final void setShaderState$ui_text_release(@k1b bff<? extends Shader> bffVar) {
        this.f = bffVar;
    }

    public final void setShadow(@k1b dpe dpeVar) {
        if (dpeVar == null || t08.areEqual(this.d, dpeVar)) {
            return;
        }
        this.d = dpeVar;
        if (t08.areEqual(dpeVar, dpe.d.getNone())) {
            clearShadowLayer();
        } else {
            setShadowLayer(x5g.correctBlurRadius(this.d.getBlurRadius()), kib.m2899getXimpl(this.d.m1467getOffsetF1C5BW0()), kib.m2900getYimpl(this.d.m1467getOffsetF1C5BW0()), p92.m3839toArgb8_81llA(this.d.m1466getColor0d7_KjU()));
        }
    }

    public final void setShadow$ui_text_release(@dza dpe dpeVar) {
        this.d = dpeVar;
    }

    public final void setTextDecoration(@k1b o1g o1gVar) {
        if (o1gVar == null || t08.areEqual(this.b, o1gVar)) {
            return;
        }
        this.b = o1gVar;
        o1g.a aVar = o1g.b;
        setUnderlineText(o1gVar.contains(aVar.getUnderline()));
        setStrikeThruText(this.b.contains(aVar.getLineThrough()));
    }
}
