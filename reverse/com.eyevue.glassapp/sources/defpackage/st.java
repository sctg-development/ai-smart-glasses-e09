package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class st implements pvb {

    @dza
    public Paint a;
    public int b;

    @k1b
    public Shader c;

    @k1b
    public j92 d;

    @k1b
    public b2c e;

    public st(@dza Paint paint) {
        this.a = paint;
        this.b = u31.b.m4622getSrcOver0nO6VwU();
    }

    @Override // defpackage.pvb
    @dza
    public Paint asFrameworkPaint() {
        return this.a;
    }

    @Override // defpackage.pvb
    public float getAlpha() {
        return tt.getNativeAlpha(this.a);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU */
    public int mo3881getBlendMode0nO6VwU() {
        return this.b;
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public long mo3882getColor0d7_KjU() {
        return tt.getNativeColor(this.a);
    }

    @Override // defpackage.pvb
    @k1b
    public j92 getColorFilter() {
        return this.d;
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I */
    public int mo3883getFilterQualityfv9h1I() {
        return tt.getNativeFilterQuality(this.a);
    }

    @Override // defpackage.pvb
    @k1b
    public b2c getPathEffect() {
        return this.e;
    }

    @Override // defpackage.pvb
    @k1b
    public Shader getShader() {
        return this.c;
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw */
    public int mo3884getStrokeCapKaPHkGw() {
        return tt.getNativeStrokeCap(this.a);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8 */
    public int mo3885getStrokeJoinLxFBmk8() {
        return tt.getNativeStrokeJoin(this.a);
    }

    @Override // defpackage.pvb
    public float getStrokeMiterLimit() {
        return tt.getNativeStrokeMiterLimit(this.a);
    }

    @Override // defpackage.pvb
    public float getStrokeWidth() {
        return tt.getNativeStrokeWidth(this.a);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: getStyle-TiuSbCo */
    public int mo3886getStyleTiuSbCo() {
        return tt.getNativeStyle(this.a);
    }

    @Override // defpackage.pvb
    public boolean isAntiAlias() {
        return tt.getNativeAntiAlias(this.a);
    }

    @Override // defpackage.pvb
    public void setAlpha(float f) {
        tt.setNativeAlpha(this.a, f);
    }

    @Override // defpackage.pvb
    public void setAntiAlias(boolean z) {
        tt.setNativeAntiAlias(this.a, z);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setBlendMode-s9anfk8 */
    public void mo3887setBlendModes9anfk8(int i) {
        if (u31.m4591equalsimpl0(this.b, i)) {
            return;
        }
        this.b = i;
        tt.m4541setNativeBlendModeGB0RdKg(this.a, i);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setColor-8_81llA */
    public void mo3888setColor8_81llA(long j) {
        tt.m4542setNativeColor4WTKRHQ(this.a, j);
    }

    @Override // defpackage.pvb
    public void setColorFilter(@k1b j92 j92Var) {
        this.d = j92Var;
        tt.setNativeColorFilter(this.a, j92Var);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo */
    public void mo3889setFilterQualityvDHp3xo(int i) {
        tt.m4543setNativeFilterQuality50PEsBU(this.a, i);
    }

    @Override // defpackage.pvb
    public void setPathEffect(@k1b b2c b2cVar) {
        tt.setNativePathEffect(this.a, b2cVar);
        this.e = b2cVar;
    }

    @Override // defpackage.pvb
    public void setShader(@k1b Shader shader) {
        this.c = shader;
        tt.setNativeShader(this.a, shader);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE */
    public void mo3890setStrokeCapBeK7IIE(int i) {
        tt.m4544setNativeStrokeCapCSYIeUk(this.a, i);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ */
    public void mo3891setStrokeJoinWw9F2mQ(int i) {
        tt.m4545setNativeStrokeJoinkLtJ_vA(this.a, i);
    }

    @Override // defpackage.pvb
    public void setStrokeMiterLimit(float f) {
        tt.setNativeStrokeMiterLimit(this.a, f);
    }

    @Override // defpackage.pvb
    public void setStrokeWidth(float f) {
        tt.setNativeStrokeWidth(this.a, f);
    }

    @Override // defpackage.pvb
    /* JADX INFO: renamed from: setStyle-k9PVt8s */
    public void mo3892setStylek9PVt8s(int i) {
        tt.m4546setNativeStyle5YerkU(this.a, i);
    }

    public st() {
        this(tt.makeNativePaint());
    }
}
