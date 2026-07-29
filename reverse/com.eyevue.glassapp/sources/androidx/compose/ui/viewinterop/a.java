package androidx.compose.ui.viewinterop;

import android.view.View;
import defpackage.dza;
import defpackage.kib;
import defpackage.ota;
import defpackage.p9f;
import defpackage.qj8;
import defpackage.si8;
import defpackage.vta;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,622:1\n26#2:623\n26#2:624\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt\n*L\n601#1:623\n602#1:624\n*E\n"})
public final class a {
    public static final int a = Integer.MIN_VALUE;

    @dza
    public static final C0117a b = new C0117a();

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.a$a, reason: collision with other inner class name */
    public static final class C0117a implements ota {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void layoutAccordingTo(View view, qj8 qj8Var) {
        long jPositionInRoot = si8.positionInRoot(qj8Var.getCoordinates());
        int iRound = Math.round(kib.m2899getXimpl(jPositionInRoot));
        int iRound2 = Math.round(kib.m2900getYimpl(jPositionInRoot));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toComposeOffset(int i) {
        return i * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toComposeVelocity(float f) {
        return f * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toNestedScrollSource(int i) {
        return i == 0 ? vta.b.m4964getUserInputWNlRxjI() : vta.b.m4963getSideEffectWNlRxjI();
    }
}
