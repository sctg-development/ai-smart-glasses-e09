package androidx.compose.ui.graphics.layer;

import android.graphics.Matrix;
import android.graphics.Outline;
import defpackage.ah8;
import defpackage.cp1;
import defpackage.cz3;
import defpackage.dza;
import defpackage.e92;
import defpackage.gm6;
import defpackage.gx6;
import defpackage.j92;
import defpackage.k1b;
import defpackage.mhd;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.wh4;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    @dza
    public static final C0100a a = C0100a.a;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.layer.a$a, reason: collision with other inner class name */
    public static final class C0100a {
        public static final /* synthetic */ C0100a a = new C0100a();

        @dza
        public static final gm6<wh4, u1h> b = C0101a.a;

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.layer.a$a$a, reason: collision with other inner class name */
        public static final class C0101a extends ah8 implements gm6<wh4, u1h> {
            public static final C0101a a = new C0101a();

            public C0101a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
                invoke2(wh4Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza wh4 wh4Var) {
                wh4.m5070drawRectnJ9OG0$default(wh4Var, e92.b.m1619getTransparent0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            }
        }

        private C0100a() {
        }

        @dza
        public final gm6<wh4, u1h> getDefaultDrawBlock() {
            return b;
        }
    }

    @dza
    Matrix calculateMatrix();

    void discardDisplayList();

    void draw(@dza cp1 cp1Var);

    float getAlpha();

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    long mo628getAmbientShadowColor0d7_KjU();

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    int mo629getBlendMode0nO6VwU();

    float getCameraDistance();

    boolean getClip();

    @k1b
    j92 getColorFilter();

    /* JADX INFO: renamed from: getCompositingStrategy-ke2Ky5w, reason: not valid java name */
    int mo630getCompositingStrategyke2Ky5w();

    default boolean getHasDisplayList() {
        return true;
    }

    long getLayerId();

    long getOwnerId();

    /* JADX INFO: renamed from: getPivotOffset-F1C5BW0, reason: not valid java name */
    long mo631getPivotOffsetF1C5BW0();

    @k1b
    mhd getRenderEffect();

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    long mo632getSpotShadowColor0d7_KjU();

    float getTranslationX();

    float getTranslationY();

    boolean isInvalidated();

    void record(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var);

    void setAlpha(float f);

    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    void mo633setAmbientShadowColor8_81llA(long j);

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    void mo634setBlendModes9anfk8(int i);

    void setCameraDistance(float f);

    void setClip(boolean z);

    void setColorFilter(@k1b j92 j92Var);

    /* JADX INFO: renamed from: setCompositingStrategy-Wpw9cng, reason: not valid java name */
    void mo635setCompositingStrategyWpw9cng(int i);

    void setInvalidated(boolean z);

    void setOutline(@k1b Outline outline);

    /* JADX INFO: renamed from: setPivotOffset-k-4lQ0M, reason: not valid java name */
    void mo636setPivotOffsetk4lQ0M(long j);

    /* JADX INFO: renamed from: setPosition-H0pRuoY, reason: not valid java name */
    void mo637setPositionH0pRuoY(int i, int i2, long j);

    void setRenderEffect(@k1b mhd mhdVar);

    void setRotationX(float f);

    void setRotationY(float f);

    void setRotationZ(float f);

    void setScaleX(float f);

    void setScaleY(float f);

    void setShadowElevation(float f);

    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    void mo638setSpotShadowColor8_81llA(long j);

    void setTranslationX(float f);

    void setTranslationY(float f);
}
