package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.view.View;
import defpackage.rw;
import defpackage.zia;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface a extends rw, MotionLayout.l {
    boolean isDecorator();

    boolean isUseOnHide();

    boolean isUsedOnShow();

    void onFinishedMotionScene(MotionLayout motionLayout);

    void onPostDraw(Canvas canvas);

    void onPreDraw(Canvas canvas);

    void onPreSetup(MotionLayout motionLayout, HashMap<View, zia> controllerMap);
}
