package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class zd2 {
    public static final int a = 16;

    public static void postOnAnimation(View view, Runnable runnable) {
        postOnAnimationJellyBean(view, runnable);
    }

    @pxf(16)
    private static void postOnAnimationJellyBean(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
