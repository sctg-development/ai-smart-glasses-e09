package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class r91 extends RecyclerView.ItemDecoration {
    public static final /* synthetic */ boolean d = false;
    public final int a;
    public final int b;
    public final kj4 c;

    public r91(@m92 int i) {
        this(i, 4, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@kya Rect rect, @kya View view, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
        int i = this.a;
        int i2 = this.b;
        rect.set(i, i2, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@kya Canvas canvas, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
        canvas.save();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManager.getChildAt(i);
            this.c.drawLeft(childAt, canvas);
            this.c.drawTop(childAt, canvas);
            this.c.drawRight(childAt, canvas);
            this.c.drawBottom(childAt, canvas);
        }
        canvas.restore();
    }

    public r91(@m92 int i, int i2, int i3) {
        int iRound = Math.round(i2 / 2.0f);
        this.a = iRound;
        int iRound2 = Math.round(i3 / 2.0f);
        this.b = iRound2;
        this.c = new i92(i, iRound, iRound2);
    }
}
