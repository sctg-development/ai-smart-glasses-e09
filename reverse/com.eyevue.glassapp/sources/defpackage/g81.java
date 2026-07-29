package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.b;
import androidx.compose.ui.graphics.c;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,154:1\n148#2:155\n*S KotlinDebug\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n*L\n112#1:155\n*E\n"})
public final class g81 {

    public static final class a extends ah8 implements gm6<c, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ int c;
        public final /* synthetic */ lpe d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, float f2, int i, lpe lpeVar, boolean z) {
            super(1);
            this.a = f;
            this.b = f2;
            this.c = i;
            this.d = lpeVar;
            this.e = z;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(c cVar) {
            invoke2(cVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza c cVar) {
            float fMo648toPx0680j_4 = cVar.mo648toPx0680j_4(this.a);
            float fMo648toPx0680j_5 = cVar.mo648toPx0680j_4(this.b);
            cVar.setRenderEffect((fMo648toPx0680j_4 <= 0.0f || fMo648toPx0680j_5 <= 0.0f) ? null : nhd.m3419BlurEffect3YTHUZs(fMo648toPx0680j_4, fMo648toPx0680j_5, this.c));
            lpe rectangleShape = this.d;
            if (rectangleShape == null) {
                rectangleShape = zcd.getRectangleShape();
            }
            cVar.setShape(rectangleShape);
            cVar.setClip(this.e);
        }
    }

    @dza
    @edf
    /* JADX INFO: renamed from: blur-1fqS-gw, reason: not valid java name */
    public static final e m1919blur1fqSgw(@dza e eVar, float f, float f2, @dza lpe lpeVar) {
        boolean z;
        int iM3262getDecal3opZhB0;
        if (lpeVar != null) {
            iM3262getDecal3opZhB0 = mag.b.m3261getClamp3opZhB0();
            z = true;
        } else {
            z = false;
            iM3262getDecal3opZhB0 = mag.b.m3262getDecal3opZhB0();
        }
        float f3 = 0;
        return ((yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl(f3)) <= 0 || yf4.m5425compareTo0680j_4(f2, yf4.m5426constructorimpl(f3)) <= 0) && !z) ? eVar : b.graphicsLayer(eVar, new a(f, f2, iM3262getDecal3opZhB0, lpeVar, z));
    }

    /* JADX INFO: renamed from: blur-1fqS-gw$default, reason: not valid java name */
    public static /* synthetic */ e m1920blur1fqSgw$default(e eVar, float f, float f2, i81 i81Var, int i, Object obj) {
        if ((i & 4) != 0) {
            i81Var = i81.m2261boximpl(i81.b.m2268getRectangleGoahg());
        }
        return m1919blur1fqSgw(eVar, f, f2, i81Var.m2267unboximpl());
    }

    @dza
    @edf
    /* JADX INFO: renamed from: blur-F8QBwvs, reason: not valid java name */
    public static final e m1921blurF8QBwvs(@dza e eVar, float f, @dza lpe lpeVar) {
        return m1919blur1fqSgw(eVar, f, f, lpeVar);
    }

    /* JADX INFO: renamed from: blur-F8QBwvs$default, reason: not valid java name */
    public static /* synthetic */ e m1922blurF8QBwvs$default(e eVar, float f, i81 i81Var, int i, Object obj) {
        if ((i & 2) != 0) {
            i81Var = i81.m2261boximpl(i81.b.m2268getRectangleGoahg());
        }
        return m1921blurF8QBwvs(eVar, f, i81Var.m2267unboximpl());
    }
}
