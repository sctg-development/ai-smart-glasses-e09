package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public interface pvb {
    @dza
    Paint asFrameworkPaint();

    float getAlpha();

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    int mo3881getBlendMode0nO6VwU();

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    long mo3882getColor0d7_KjU();

    @k1b
    j92 getColorFilter();

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I, reason: not valid java name */
    int mo3883getFilterQualityfv9h1I();

    @k1b
    b2c getPathEffect();

    @k1b
    Shader getShader();

    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw, reason: not valid java name */
    int mo3884getStrokeCapKaPHkGw();

    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8, reason: not valid java name */
    int mo3885getStrokeJoinLxFBmk8();

    float getStrokeMiterLimit();

    float getStrokeWidth();

    /* JADX INFO: renamed from: getStyle-TiuSbCo, reason: not valid java name */
    int mo3886getStyleTiuSbCo();

    boolean isAntiAlias();

    void setAlpha(float f);

    void setAntiAlias(boolean z);

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    void mo3887setBlendModes9anfk8(int i);

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    void mo3888setColor8_81llA(long j);

    void setColorFilter(@k1b j92 j92Var);

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo, reason: not valid java name */
    void mo3889setFilterQualityvDHp3xo(int i);

    void setPathEffect(@k1b b2c b2cVar);

    void setShader(@k1b Shader shader);

    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE, reason: not valid java name */
    void mo3890setStrokeCapBeK7IIE(int i);

    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ, reason: not valid java name */
    void mo3891setStrokeJoinWw9F2mQ(int i);

    void setStrokeMiterLimit(float f);

    void setStrokeWidth(float f);

    /* JADX INFO: renamed from: setStyle-k9PVt8s, reason: not valid java name */
    void mo3892setStylek9PVt8s(int i);
}
