package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class edd<T> extends RecyclerView {
    public d50 C;
    public int F;
    public int H;
    public int L;
    public ValueAnimator M;
    public erh<T> a;
    public LinearLayoutManager b;
    public int c;
    public int d;
    public d50 e;
    public d50 f;
    public d50 m;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;

        public a(final int val$index) {
            this.a = val$index;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            edd.this.b.scrollToPositionWithOffset(this.a, ((Integer) animation.getAnimatedValue()).intValue());
            edd.this.refreshScrollTranslate();
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;
        public final /* synthetic */ RecyclerView.ViewHolder b;

        public b(final int val$index, final RecyclerView.ViewHolder val$viewHolder) {
            this.a = val$index;
            this.b = val$viewHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            edd.this.L = this.a;
            int selectedIndex = edd.this.getSelectedIndex();
            if (edd.this.L < 0 || selectedIndex < 0) {
                return;
            }
            edd eddVar = edd.this;
            eddVar.a.i(this.b, selectedIndex, eddVar.getSelected());
        }
    }

    public class c implements d50 {
        public Paint a;

        public c() {
        }

        @Override // defpackage.d50
        public void onDraw(Context context, Canvas canvas, Rect rect) {
            if (this.a == null) {
                Paint paint = new Paint();
                this.a = paint;
                paint.setAntiAlias(true);
                this.a.setStrokeWidth(fz3.dip2px(context, 1.0f));
                this.a.setColor(Color.parseColor("#cdced3"));
            }
            int i = rect.top;
            canvas.drawLine(0.0f, i, rect.right, i, this.a);
            int i2 = rect.bottom;
            canvas.drawLine(0.0f, i2, rect.right, i2, this.a);
        }
    }

    public class d extends LinearLayoutManager {
        public d(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
            edd.this.refreshScrollTranslate();
            return super.scrollVerticallyBy(dy, recycler, state);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public int a;

        public e() {
            this.a = edd.this.L - edd.this.a.b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            edd.this.b.scrollToPositionWithOffset(this.a, ((Integer) animation.getAnimatedValue()).intValue());
        }
    }

    public edd(Context context) {
        super(context);
        this.c = 120;
        this.d = 5;
        c cVar = new c();
        this.e = cVar;
        this.f = cVar;
        this.m = null;
        this.C = null;
        this.L = 0;
        init();
    }

    private final void init() {
        d dVar = new d(getContext());
        this.b = dVar;
        setLayoutManager(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshScrollTranslate() {
        for (int i = 0; i < getChildCount(); i++) {
            f(getChildAt(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Rect rect = new Rect(0, 0, this.F, (this.H / 2) - (this.c / 2));
        Rect rect2 = new Rect(0, new Rect(0, rect.bottom, this.F, (this.H / 2) + (this.c / 2)).bottom, this.F, this.H);
        d50 d50Var = this.m;
        if (d50Var != null) {
            d50Var.onDraw(getContext(), canvas, rect);
        }
        d50 d50Var2 = this.C;
        if (d50Var2 != null) {
            d50Var2.onDraw(getContext(), canvas, rect2);
        }
    }

    public final void e(final View v) {
        RecyclerView.ViewHolder childViewHolder = getChildViewHolder(v);
        if (childViewHolder != null) {
            int adapterPosition = childViewHolder.getAdapterPosition();
            int top = (this.c * this.a.b) - v.getTop();
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.M = ValueAnimator.ofInt(v.getTop(), this.a.b * this.c);
            if (this.c > Math.abs(top)) {
                this.M.setDuration(120L);
            } else {
                this.M.setDuration((long) (((Math.abs(top) / this.c) * 90.0f) + 30.0f));
            }
            this.M.addUpdateListener(new a(adapterPosition));
            this.M.addListener(new b(adapterPosition, childViewHolder));
            this.M.start();
        }
    }

    public final void f(View v) {
        v.getLayoutParams().width = this.F;
        int top = v.getTop();
        int i = this.c;
        int i2 = (this.d * i) / 2;
        float fAbs = Math.abs((i2 - (top + (i / 2))) / (i2 + (i / 2)));
        float f = fAbs > 0.0f ? 1.0f - fAbs : (fAbs + 1.0f) * (-1.0f);
        RecyclerView.ViewHolder childViewHolder = getChildViewHolder(v);
        if (childViewHolder == null || childViewHolder.getItemViewType() == -234234 || childViewHolder.getItemViewType() == -23674632) {
            return;
        }
        this.a.h(childViewHolder, f);
    }

    public T getSelected() {
        return this.a.e(getSelectedIndex());
    }

    public int getSelectedIndex() {
        return this.a.a(this.L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean isAttachedToWindow() {
        boolean zIsAttachedToWindow = super.isAttachedToWindow();
        refreshScrollTranslate();
        return zIsAttachedToWindow;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        if (this.F == 0) {
            this.F = View.MeasureSpec.getSize(widthSpec);
        }
        int i = this.c * this.d;
        this.H = i;
        super.onMeasure(widthSpec, View.MeasureSpec.makeMeasureSpec(i, View.MeasureSpec.getMode(heightSpec)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        View viewFindChildViewUnder;
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (state == 0 && (viewFindChildViewUnder = findChildViewUnder(getMeasuredWidth() / 2, getMeasuredHeight() / 2)) != null) {
            int adapterPosition = getChildViewHolder(viewFindChildViewUnder).getAdapterPosition();
            this.L = adapterPosition;
            int iComputeVerticalScrollOffset = ((adapterPosition - this.a.b) * this.c) - computeVerticalScrollOffset();
            if (iComputeVerticalScrollOffset != 0) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iComputeVerticalScrollOffset, 0);
                this.M = valueAnimatorOfInt;
                valueAnimatorOfInt.setDuration(100L);
                this.M.addUpdateListener(new e());
                this.M.start();
            }
            if (this.a != null) {
                int selectedIndex = getSelectedIndex();
                int i = this.L;
                if (i >= 0 && selectedIndex >= 0) {
                    this.a.i(getChildViewHolder(this.b.findViewByPosition(i)), selectedIndex, getSelected());
                }
            }
        }
        super.onScrollStateChanged(state);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        super.onViewAdded(child);
        refreshScrollTranslate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int position) {
        this.b.scrollToPositionWithOffset(position, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof erh) {
            setAdapter((erh) adapter);
        } else {
            super.setAdapter(adapter);
        }
    }

    public void setDefaultValue(T t) {
        int iC = this.a.c(t);
        if (iC < 0) {
            return;
        }
        this.b.scrollToPositionWithOffset(iC, 0);
        this.L = iC + this.a.b;
        refreshScrollTranslate();
    }

    public void setMaxShowSize(int maxShowSize) {
        if (maxShowSize < 1) {
            maxShowSize = 1;
        }
        if (maxShowSize % 2 == 0) {
            maxShowSize++;
        }
        this.d = maxShowSize;
        erh<T> erhVar = this.a;
        if (erhVar != null) {
            erhVar.j(this, this.c, maxShowSize);
            this.a.notifyDataSetChanged();
        }
        if (getLayoutParams() == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, maxShowSize * this.c));
        } else {
            getLayoutParams().height = maxShowSize * this.c;
        }
    }

    public void setSelectedAreaDrawer(d50 selectedAreaDrawer) {
        this.f = selectedAreaDrawer;
    }

    public void setSelectedAreaHeight(int selectedAreaHeight) {
        this.c = selectedAreaHeight;
        erh<T> erhVar = this.a;
        if (erhVar != null) {
            erhVar.j(this, selectedAreaHeight, this.d);
            this.a.notifyDataSetChanged();
        }
        if (getLayoutParams() == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, this.d * selectedAreaHeight));
        } else {
            getLayoutParams().height = this.d * selectedAreaHeight;
        }
    }

    public void setSelectedBottomAreaDrawer(d50 selectedBottomAreaDrawer) {
        this.C = selectedBottomAreaDrawer;
    }

    public void setSelectedTopAreaDrawer(d50 selectedTopAreaDrawer) {
        this.m = selectedTopAreaDrawer;
    }

    public void setAdapter(erh<T> adapter) {
        this.a = adapter;
        if (adapter != null) {
            adapter.j(this, this.c, this.d);
        }
        super.setAdapter((RecyclerView.Adapter) adapter);
        refreshScrollTranslate();
    }
}
