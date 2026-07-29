package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import defpackage.nrf;

/* JADX INFO: loaded from: classes3.dex */
public interface ItemTouchUIUtil {
    @nrf({"UnknownNullness"})
    void clearView(View view);

    @nrf({"UnknownNullness"})
    void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z);

    @nrf({"UnknownNullness"})
    void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z);

    @nrf({"UnknownNullness"})
    void onSelected(View view);
}
