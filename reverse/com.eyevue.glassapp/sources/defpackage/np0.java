package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class np0<T> {

    @dza
    public Context a;
    public WeakReference<mr0<T>> b;
    public final kk8 c;
    public final kk8 d;

    public static final class a extends ah8 implements dm6<ArrayList<Integer>> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final ArrayList<Integer> invoke() {
            return new ArrayList<>();
        }
    }

    public static final class b extends ah8 implements dm6<ArrayList<Integer>> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final ArrayList<Integer> invoke() {
            return new ArrayList<>();
        }
    }

    public np0() {
        mq8 mq8Var = mq8.NONE;
        this.c = mm8.lazy(mq8Var, (dm6) a.a);
        this.d = mm8.lazy(mq8Var, (dm6) b.a);
    }

    private final ArrayList<Integer> getClickViewIds() {
        return (ArrayList) this.c.getValue();
    }

    private final ArrayList<Integer> getLongClickViewIds() {
        return (ArrayList) this.d.getValue();
    }

    public final void addChildClickViewIds(@dza @me7 int... iArr) {
        t08.checkParameterIsNotNull(iArr, "ids");
        for (int i : iArr) {
            getClickViewIds().add(Integer.valueOf(i));
        }
    }

    public final void addChildLongClickViewIds(@dza @me7 int... iArr) {
        t08.checkParameterIsNotNull(iArr, "ids");
        for (int i : iArr) {
            getLongClickViewIds().add(Integer.valueOf(i));
        }
    }

    public abstract void convert(@dza BaseViewHolder baseViewHolder, T t);

    public void convert(@dza BaseViewHolder baseViewHolder, T t, @dza List<? extends Object> list) {
        t08.checkParameterIsNotNull(baseViewHolder, "helper");
        t08.checkParameterIsNotNull(list, "payloads");
    }

    @k1b
    public mr0<T> getAdapter() {
        WeakReference<mr0<T>> weakReference = this.b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @dza
    public final ArrayList<Integer> getChildClickViewIds() {
        return getClickViewIds();
    }

    @dza
    public final ArrayList<Integer> getChildLongClickViewIds() {
        return getLongClickViewIds();
    }

    @dza
    public final Context getContext() {
        Context context = this.a;
        if (context == null) {
            t08.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    public abstract int getItemViewType();

    @zj8
    public abstract int getLayoutId();

    public void onChildClick(@dza BaseViewHolder baseViewHolder, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "helper");
        t08.checkParameterIsNotNull(view, "view");
    }

    public boolean onChildLongClick(@dza BaseViewHolder baseViewHolder, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "helper");
        t08.checkParameterIsNotNull(view, "view");
        return false;
    }

    public void onClick(@dza BaseViewHolder baseViewHolder, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "helper");
        t08.checkParameterIsNotNull(view, "view");
    }

    @dza
    public BaseViewHolder onCreateViewHolder(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        return new BaseViewHolder(jh.getItemView(viewGroup, getLayoutId()));
    }

    public boolean onLongClick(@dza BaseViewHolder baseViewHolder, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "helper");
        t08.checkParameterIsNotNull(view, "view");
        return false;
    }

    public void onViewAttachedToWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
    }

    public void onViewDetachedFromWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
    }

    public void onViewHolderCreated(@dza BaseViewHolder baseViewHolder, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
    }

    public final void setAdapter$com_github_CymChad_brvah(@dza mr0<T> mr0Var) {
        t08.checkParameterIsNotNull(mr0Var, "adapter");
        this.b = new WeakReference<>(mr0Var);
    }

    public final void setContext(@dza Context context) {
        t08.checkParameterIsNotNull(context, "<set-?>");
        this.a = context;
    }
}
