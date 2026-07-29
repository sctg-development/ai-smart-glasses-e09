package defpackage;

import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes6.dex */
public class qq3 extends ItemTouchHelper {
    public w38 a;

    public qq3() {
        this(new w38());
    }

    public mmb getOnItemMoveListener() {
        return this.a.getOnItemMoveListener();
    }

    public nmb getOnItemMovementListener() {
        return this.a.getOnItemMovementListener();
    }

    public omb getOnItemStateChangedListener() {
        return this.a.getOnItemStateChangedListener();
    }

    public boolean isItemViewSwipeEnabled() {
        return this.a.isItemViewSwipeEnabled();
    }

    public boolean isLongPressDragEnabled() {
        return this.a.isLongPressDragEnabled();
    }

    public void setItemViewSwipeEnabled(boolean z) {
        this.a.setItemViewSwipeEnabled(z);
    }

    public void setLongPressDragEnabled(boolean z) {
        this.a.setLongPressDragEnabled(z);
    }

    public void setOnItemMoveListener(mmb mmbVar) {
        this.a.setOnItemMoveListener(mmbVar);
    }

    public void setOnItemMovementListener(nmb nmbVar) {
        this.a.setOnItemMovementListener(nmbVar);
    }

    public void setOnItemStateChangedListener(omb ombVar) {
        this.a.setOnItemStateChangedListener(ombVar);
    }

    private qq3(w38 w38Var) {
        super(w38Var);
        this.a = w38Var;
    }
}
