package defpackage;

import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,145:1\n148#2:146\n148#2:147\n148#2:148\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n*L\n66#1:146\n108#1:147\n105#1:148\n*E\n"})
public final class gpe {
    @dza
    @edf
    /* JADX INFO: renamed from: shadow-s4CzXII, reason: not valid java name */
    public static final e m1990shadows4CzXII(@dza e eVar, float f, @dza lpe lpeVar, boolean z, long j, long j2) {
        return (yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl((float) 0)) > 0 || z) ? eVar.then(new ShadowGraphicsLayerElement(f, lpeVar, z, j, j2, null)) : eVar;
    }

    /* JADX INFO: renamed from: shadow-s4CzXII$default, reason: not valid java name */
    public static /* synthetic */ e m1991shadows4CzXII$default(e eVar, float f, lpe lpeVar, boolean z, long j, long j2, int i, Object obj) {
        boolean z2;
        lpe rectangleShape = (i & 2) != 0 ? zcd.getRectangleShape() : lpeVar;
        if ((i & 4) != 0) {
            z2 = false;
            if (yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl(0)) > 0) {
                z2 = true;
            }
        } else {
            z2 = z;
        }
        return m1990shadows4CzXII(eVar, f, rectangleShape, z2, (i & 8) != 0 ? kx6.getDefaultShadowColor() : j, (i & 16) != 0 ? kx6.getDefaultShadowColor() : j2);
    }

    @qz3(level = uz3.HIDDEN, message = "Replace with shadow which accepts ambientColor and spotColor parameters", replaceWith = @bkd(expression = "Modifier.shadow(elevation, shape, clip, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.draw"}))
    @edf
    /* JADX INFO: renamed from: shadow-ziNgDLE, reason: not valid java name */
    public static final /* synthetic */ e m1992shadowziNgDLE(e eVar, float f, lpe lpeVar, boolean z) {
        return m1990shadows4CzXII(eVar, f, lpeVar, z, kx6.getDefaultShadowColor(), kx6.getDefaultShadowColor());
    }

    /* JADX INFO: renamed from: shadow-ziNgDLE$default, reason: not valid java name */
    public static /* synthetic */ e m1993shadowziNgDLE$default(e eVar, float f, lpe lpeVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            lpeVar = zcd.getRectangleShape();
        }
        if ((i & 4) != 0) {
            z = false;
            if (yf4.m5425compareTo0680j_4(f, yf4.m5426constructorimpl(0)) > 0) {
                z = true;
            }
        }
        return m1992shadowziNgDLE(eVar, f, lpeVar, z);
    }
}
