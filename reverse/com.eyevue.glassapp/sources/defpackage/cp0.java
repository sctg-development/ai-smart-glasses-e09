package defpackage;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class cp0 implements ih4 {
    public static final int l = 0;
    public static final a m = new a(null);
    public boolean a;
    public boolean b;
    public int c;

    @dza
    public ItemTouchHelper d;

    @dza
    public ug4 e;

    @k1b
    public View.OnTouchListener f;

    @k1b
    public View.OnLongClickListener g;

    @k1b
    public imb h;

    @k1b
    public pmb i;
    public boolean j;
    public final nr0<?, ?> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    public static final class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (!cp0.this.isDragEnabled()) {
                return true;
            }
            ItemTouchHelper itemTouchHelper = cp0.this.getItemTouchHelper();
            Object tag = view.getTag(R.id.BaseQuickAdapter_viewholder_support);
            if (tag == null) {
                throw new gug("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
            }
            itemTouchHelper.startDrag((RecyclerView.ViewHolder) tag);
            return true;
        }
    }

    public static final class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            t08.checkExpressionValueIsNotNull(motionEvent, "event");
            if (motionEvent.getAction() != 0 || cp0.this.isDragOnLongPressEnabled()) {
                return false;
            }
            if (cp0.this.isDragEnabled()) {
                ItemTouchHelper itemTouchHelper = cp0.this.getItemTouchHelper();
                Object tag = view.getTag(R.id.BaseQuickAdapter_viewholder_support);
                if (tag == null) {
                    throw new gug("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                }
                itemTouchHelper.startDrag((RecyclerView.ViewHolder) tag);
            }
            return true;
        }
    }

    public cp0(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        this.k = nr0Var;
        initItemTouch();
        this.j = true;
    }

    private final boolean inRange(int i) {
        return i >= 0 && i < this.k.getData().size();
    }

    private final void initItemTouch() {
        ug4 ug4Var = new ug4(this);
        this.e = ug4Var;
        this.d = new ItemTouchHelper(ug4Var);
    }

    @k1b
    public final imb a() {
        return this.h;
    }

    public final void attachToRecyclerView(@dza RecyclerView recyclerView) {
        t08.checkParameterIsNotNull(recyclerView, "recyclerView");
        ItemTouchHelper itemTouchHelper = this.d;
        if (itemTouchHelper == null) {
            t08.throwUninitializedPropertyAccessException("itemTouchHelper");
        }
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @k1b
    public final pmb b() {
        return this.i;
    }

    @k1b
    public final View.OnLongClickListener c() {
        return this.g;
    }

    @k1b
    public final View.OnTouchListener d() {
        return this.f;
    }

    public final int e(@dza RecyclerView.ViewHolder viewHolder) {
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        return viewHolder.getAdapterPosition() - this.k.getHeaderLayoutCount();
    }

    @dza
    public final ItemTouchHelper getItemTouchHelper() {
        ItemTouchHelper itemTouchHelper = this.d;
        if (itemTouchHelper == null) {
            t08.throwUninitializedPropertyAccessException("itemTouchHelper");
        }
        return itemTouchHelper;
    }

    @dza
    public final ug4 getItemTouchHelperCallback() {
        ug4 ug4Var = this.e;
        if (ug4Var == null) {
            t08.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
        }
        return ug4Var;
    }

    public final int getToggleViewId() {
        return this.c;
    }

    public boolean hasToggleView() {
        return this.c != 0;
    }

    public final void initView$com_github_CymChad_brvah(@dza BaseViewHolder baseViewHolder) {
        View viewFindViewById;
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        if (this.a && hasToggleView() && (viewFindViewById = baseViewHolder.itemView.findViewById(this.c)) != null) {
            viewFindViewById.setTag(R.id.BaseQuickAdapter_viewholder_support, baseViewHolder);
            if (isDragOnLongPressEnabled()) {
                viewFindViewById.setOnLongClickListener(this.g);
            } else {
                viewFindViewById.setOnTouchListener(this.f);
            }
        }
    }

    public final boolean isDragEnabled() {
        return this.a;
    }

    public boolean isDragOnLongPressEnabled() {
        return this.j;
    }

    public final boolean isSwipeEnabled() {
        return this.b;
    }

    public void onItemDragEnd(@dza RecyclerView.ViewHolder viewHolder) {
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        imb imbVar = this.h;
        if (imbVar != null) {
            imbVar.onItemDragEnd(viewHolder, e(viewHolder));
        }
    }

    public void onItemDragMoving(@dza RecyclerView.ViewHolder viewHolder, @dza RecyclerView.ViewHolder viewHolder2) {
        t08.checkParameterIsNotNull(viewHolder, "source");
        t08.checkParameterIsNotNull(viewHolder2, "target");
        int iE = e(viewHolder);
        int iE2 = e(viewHolder2);
        if (inRange(iE) && inRange(iE2)) {
            if (iE >= iE2) {
                int i = iE2 + 1;
                if (iE >= i) {
                    int i2 = iE;
                    while (true) {
                        Collections.swap(this.k.getData(), i2, i2 - 1);
                        if (i2 == i) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                }
            } else {
                int i3 = iE;
                while (i3 < iE2) {
                    int i4 = i3 + 1;
                    Collections.swap(this.k.getData(), i3, i4);
                    i3 = i4;
                }
            }
            this.k.notifyItemMoved(viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        }
        imb imbVar = this.h;
        if (imbVar != null) {
            imbVar.onItemDragMoving(viewHolder, iE, viewHolder2, iE2);
        }
    }

    public void onItemDragStart(@dza RecyclerView.ViewHolder viewHolder) {
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        imb imbVar = this.h;
        if (imbVar != null) {
            imbVar.onItemDragStart(viewHolder, e(viewHolder));
        }
    }

    public void onItemSwipeClear(@dza RecyclerView.ViewHolder viewHolder) {
        pmb pmbVar;
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (!this.b || (pmbVar = this.i) == null) {
            return;
        }
        pmbVar.clearView(viewHolder, e(viewHolder));
    }

    public void onItemSwipeStart(@dza RecyclerView.ViewHolder viewHolder) {
        pmb pmbVar;
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (!this.b || (pmbVar = this.i) == null) {
            return;
        }
        pmbVar.onItemSwipeStart(viewHolder, e(viewHolder));
    }

    public void onItemSwiped(@dza RecyclerView.ViewHolder viewHolder) {
        pmb pmbVar;
        t08.checkParameterIsNotNull(viewHolder, "viewHolder");
        int iE = e(viewHolder);
        if (inRange(iE)) {
            this.k.getData().remove(iE);
            this.k.notifyItemRemoved(viewHolder.getAdapterPosition());
            if (!this.b || (pmbVar = this.i) == null) {
                return;
            }
            pmbVar.onItemSwiped(viewHolder, iE);
        }
    }

    public void onItemSwiping(@k1b Canvas canvas, @k1b RecyclerView.ViewHolder viewHolder, float f, float f2, boolean z) {
        pmb pmbVar;
        if (!this.b || (pmbVar = this.i) == null) {
            return;
        }
        pmbVar.onItemSwipeMoving(canvas, viewHolder, f, f2, z);
    }

    public final void setDragEnabled(boolean z) {
        this.a = z;
    }

    public void setDragOnLongPressEnabled(boolean z) {
        this.j = z;
        if (z) {
            this.f = null;
            this.g = new b();
        } else {
            this.f = new c();
            this.g = null;
        }
    }

    public final void setItemTouchHelper(@dza ItemTouchHelper itemTouchHelper) {
        t08.checkParameterIsNotNull(itemTouchHelper, "<set-?>");
        this.d = itemTouchHelper;
    }

    public final void setItemTouchHelperCallback(@dza ug4 ug4Var) {
        t08.checkParameterIsNotNull(ug4Var, "<set-?>");
        this.e = ug4Var;
    }

    public final void setMOnItemDragListener(@k1b imb imbVar) {
        this.h = imbVar;
    }

    public final void setMOnItemSwipeListener(@k1b pmb pmbVar) {
        this.i = pmbVar;
    }

    public final void setMOnToggleViewLongClickListener(@k1b View.OnLongClickListener onLongClickListener) {
        this.g = onLongClickListener;
    }

    public final void setMOnToggleViewTouchListener(@k1b View.OnTouchListener onTouchListener) {
        this.f = onTouchListener;
    }

    @Override // defpackage.ih4
    public void setOnItemDragListener(@k1b imb imbVar) {
        this.h = imbVar;
    }

    @Override // defpackage.ih4
    public void setOnItemSwipeListener(@k1b pmb pmbVar) {
        this.i = pmbVar;
    }

    public final void setSwipeEnabled(boolean z) {
        this.b = z;
    }

    public final void setToggleViewId(int i) {
        this.c = i;
    }
}
