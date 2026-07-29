package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.ItemsParams;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p81 extends RecyclerView implements b48 {
    public DialogParams a;
    public ItemsParams b;
    public RecyclerView.Adapter c;
    public RecyclerView.LayoutManager d;

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ GridLayoutManager a;

        public a(GridLayoutManager gridLayoutManager) {
            this.a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            int itemCount = p81.this.c.getItemCount();
            int spanCount = this.a.getSpanCount();
            int i2 = itemCount % spanCount;
            if (i2 == 0 || i < itemCount - 1) {
                return 1;
            }
            return (spanCount - i2) + 1;
        }
    }

    public static class b extends RecyclerView.ItemDecoration {
        public Drawable a;
        public int b;

        public b(Drawable drawable, int i) {
            this.a = drawable;
            this.b = i;
        }

        private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int i2 = this.b;
                this.a.setBounds(left, bottom, right + i2, i2 + bottom);
                this.a.draw(canvas);
            }
        }

        private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
            int childCount = recyclerView.getChildCount() - 1;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                this.a.setBounds(right, childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, this.b + right, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                this.a.draw(canvas);
            }
        }

        private static int getSpanCount(RecyclerView recyclerView) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return ((GridLayoutManager) layoutManager).getSpanCount();
            }
            return layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).getSpanCount() : layoutManager.getItemCount();
        }

        private static boolean isLastColumn(RecyclerView recyclerView, int i, int i2, int i3) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return (i + 1) % i2 == 0;
            }
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return false;
            }
            if (((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1) {
                return (i + 1) % i2 == 0;
            }
            return i >= i3 - (i3 % i2);
        }

        private static boolean isLastRaw(RecyclerView recyclerView, int i, int i2, int i3) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return i >= i3 - (i3 % i2);
            }
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return false;
            }
            if (((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1) {
                return i >= i3 - (i3 % i2);
            }
            return (i + 1) % i2 == 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            int spanCount = getSpanCount(recyclerView);
            int itemCount = recyclerView.getAdapter().getItemCount();
            if (isLastRaw(recyclerView, i, spanCount, itemCount)) {
                rect.set(0, 0, this.b, 0);
            } else if (isLastColumn(recyclerView, i, spanCount, itemCount)) {
                rect.set(0, 0, 0, this.b);
            } else {
                int i2 = this.b;
                rect.set(0, 0, i2, i2);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            drawHorizontal(canvas, recyclerView);
            drawVertical(canvas, recyclerView);
        }
    }

    public static class c extends GridLayoutManager {
        public c(Context context, GridLayoutManager gridLayoutManager) {
            super(context, gridLayoutManager.getSpanCount(), gridLayoutManager.getOrientation(), gridLayoutManager.getReverseLayout());
        }
    }

    public static class d<T> extends RecyclerView.Adapter<a> {
        public qnb a;
        public Context b;
        public List<T> c;
        public ItemsParams d;
        public int e;
        public RecyclerView.LayoutManager f;

        public static class a extends RecyclerView.ViewHolder implements View.OnClickListener {
            public qnb a;
            public TextView b;

            public a(TextView textView, qnb qnbVar) {
                super(textView);
                this.b = textView;
                this.a = qnbVar;
                textView.setOnClickListener(this);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                qnb qnbVar = this.a;
                if (qnbVar != null) {
                    qnbVar.onItemClick(view, getAdapterPosition());
                }
            }
        }

        public d(Context context, ItemsParams itemsParams, DialogParams dialogParams, RecyclerView.LayoutManager layoutManager) {
            this.b = context;
            this.d = itemsParams;
            this.f = layoutManager;
            int i = itemsParams.C;
            this.e = i == 0 ? dialogParams.Q : i;
            Object obj = itemsParams.a;
            if (obj != null && (obj instanceof Iterable)) {
                this.c = (List) obj;
            } else {
                if (obj == null || !obj.getClass().isArray()) {
                    throw new IllegalArgumentException("entity must be an Array or an Iterable.");
                }
                this.c = Arrays.asList((Object[]) obj);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<T> list = this.c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void setOnItemClickListener(qnb qnbVar) {
            this.a = qnbVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(a aVar, int i) {
            aVar.b.setBackground(new qx1(0, this.e));
            T t = this.c.get(i);
            aVar.b.setText(String.valueOf(t instanceof sx1 ? ((sx1) t).getItemLabel() : t.toString()));
            tx1 tx1Var = this.d.Y;
            if (tx1Var != null) {
                tx1Var.onBinder(aVar.b, t, i);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public a onCreateViewHolder(ViewGroup viewGroup, int i) {
            TextView textView = new TextView(this.b);
            textView.setGravity(17);
            RecyclerView.LayoutManager layoutManager = this.f;
            if (layoutManager instanceof LinearLayoutManager) {
                if (((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                    textView.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
                    int[] iArr = this.d.d;
                    if (iArr != null) {
                        textView.setPadding(com.mylhyl.circledialog.a.dp2px(this.b, iArr[0]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[1]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[2]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[3]));
                    } else {
                        textView.setPadding(10, 0, 10, 0);
                    }
                } else {
                    int[] iArr2 = this.d.d;
                    if (iArr2 != null) {
                        textView.setPadding(com.mylhyl.circledialog.a.dp2px(this.b, iArr2[0]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[1]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[2]), com.mylhyl.circledialog.a.dp2px(this.b, this.d.d[3]));
                    }
                    textView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
                }
            } else if ((layoutManager instanceof StaggeredGridLayoutManager) || (layoutManager instanceof GridLayoutManager)) {
                textView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                textView.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
            }
            textView.setTextSize(this.d.m);
            textView.setTextColor(this.d.f);
            int i2 = this.d.X;
            if (i2 != 0) {
                textView.setGravity(i2);
            }
            textView.setHeight(com.mylhyl.circledialog.a.dp2px(this.b, this.d.b));
            return new a(textView, this.a);
        }
    }

    public static class e extends RecyclerView.ItemDecoration {
        public Drawable a;
        public int b;
        public int c;

        public e(Drawable drawable, int i, int i2) {
            this.a = drawable;
            this.b = i;
            this.c = i2;
        }

        private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
            int paddingTop = recyclerView.getPaddingTop();
            int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                this.a.setBounds(right, paddingTop, this.b + right, height);
                this.a.draw(canvas);
            }
        }

        private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount() - 1;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.a.setBounds(paddingLeft, bottom, width, this.b + bottom);
                this.a.draw(canvas);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            if (this.c == 1) {
                rect.set(0, 0, 0, this.b);
            } else if (i != recyclerView.getAdapter().getItemCount() - 1) {
                rect.set(0, 0, this.b, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            if (this.c == 1) {
                drawVertical(canvas, recyclerView);
            } else {
                drawHorizontal(canvas, recyclerView);
            }
        }
    }

    public static class f extends LinearLayoutManager {
        public f(Context context, LinearLayoutManager linearLayoutManager) {
            super(context, linearLayoutManager.getOrientation(), linearLayoutManager.getReverseLayout());
        }
    }

    public static class g extends StaggeredGridLayoutManager {
        public g(StaggeredGridLayoutManager staggeredGridLayoutManager) {
            super(staggeredGridLayoutManager.getSpanCount(), staggeredGridLayoutManager.getOrientation());
        }
    }

    public p81(Context context) {
        super(context);
    }

    private void configBackground() {
        int i = this.b.e;
        if (i == 0) {
            i = this.a.H;
        }
        setBackgroundColor(i);
    }

    private void createAdapter() {
        RecyclerView.Adapter adapter = this.b.H;
        this.c = adapter;
        if (adapter == null) {
            this.c = new d(getContext(), this.b, this.a, this.d);
            RecyclerView.LayoutManager layoutManager = this.d;
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                if (gridLayoutManager.getSpanSizeLookup() instanceof GridLayoutManager.DefaultSpanSizeLookup) {
                    gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
                }
            }
        }
        setAdapter(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    private void createItemDecoration() {
        if (this.b.c <= 0 || this.d == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.d;
        if (layoutManager instanceof GridLayoutManager) {
            ItemsParams itemsParams = this.b;
            if (itemsParams.N == null) {
                itemsParams.N = new b(new ColorDrawable(lx1.k), com.mylhyl.circledialog.a.dp2px(getContext(), this.b.c));
            } else if ((layoutManager instanceof LinearLayoutManager) && this.b.N == null) {
                this.b.N = new e(new ColorDrawable(lx1.k), com.mylhyl.circledialog.a.dp2px(getContext(), this.b.c), ((LinearLayoutManager) layoutManager).getOrientation());
            }
        } else if (layoutManager instanceof LinearLayoutManager) {
            this.b.N = new e(new ColorDrawable(lx1.k), com.mylhyl.circledialog.a.dp2px(getContext(), this.b.c), ((LinearLayoutManager) layoutManager).getOrientation());
        }
        addItemDecoration(this.b.N);
    }

    private void createLayoutManager() {
        RecyclerView.LayoutManager layoutManager = this.b.L;
        if (layoutManager == null) {
            this.d = new LinearLayoutManager(getContext(), this.b.M, false);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            this.d = new g((StaggeredGridLayoutManager) layoutManager);
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager.getSpanCount() == 1) {
                this.d = new LinearLayoutManager(getContext(), this.b.M, false);
            } else {
                this.d = new c(getContext(), gridLayoutManager);
            }
        } else if (layoutManager instanceof LinearLayoutManager) {
            this.d = new f(getContext(), (LinearLayoutManager) layoutManager);
        } else {
            this.d = layoutManager;
        }
        setLayoutManager(this.d);
        setHasFixedSize(true);
    }

    private void init() {
        configBackground();
        createLayoutManager();
        createItemDecoration();
        createAdapter();
    }

    @Override // defpackage.b48
    public View getView() {
        return this;
    }

    @Override // defpackage.b48
    public void refreshItems() {
        this.c.notifyDataSetChanged();
    }

    @Override // defpackage.b48
    public void regOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
    }

    public p81(Context context, ItemsParams itemsParams, DialogParams dialogParams) {
        super(context);
        this.b = itemsParams;
        this.a = dialogParams;
        init();
    }

    @Override // defpackage.b48
    public void regOnItemClickListener(qnb qnbVar) {
        RecyclerView.Adapter adapter = this.c;
        if (adapter == null || !(adapter instanceof d)) {
            return;
        }
        ((d) adapter).setOnItemClickListener(qnbVar);
    }
}
