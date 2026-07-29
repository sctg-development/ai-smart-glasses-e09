package defpackage;

import android.graphics.Outline;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/OutlineVerificationHelper\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,1023:1\n38#2,5:1024\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/OutlineVerificationHelper\n*L\n1020#1:1024,5\n*E\n"})
@smd(30)
public final class asb {

    @dza
    public static final asb a = new asb();

    private asb() {
    }

    @la4
    public final void setPath(@dza Outline outline, @dza w1c w1cVar) {
        if (!(w1cVar instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((au) w1cVar).getInternalPath());
    }
}
