package defpackage;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n1#2:436\n*E\n"})
public final class bq {

    @dza
    public static final Canvas a = new Canvas();

    @dza
    public static final cp1 ActualCanvas(@dza uf7 uf7Var) {
        aq aqVar = new aq();
        aqVar.setInternalCanvas(new Canvas(bt.asAndroidBitmap(uf7Var)));
        return aqVar;
    }

    @dza
    public static final cp1 Canvas(@dza Canvas canvas) {
        aq aqVar = new aq();
        aqVar.setInternalCanvas(canvas);
        return aqVar;
    }

    @dza
    public static final Canvas getNativeCanvas(@dza cp1 cp1Var) {
        t08.checkNotNull(cp1Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((aq) cp1Var).getInternalCanvas();
    }
}
