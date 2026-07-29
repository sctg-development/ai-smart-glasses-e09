package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class lp0<T, VH extends BaseViewHolder> {
    public final kk8 a;
    public final kk8 b;

    @k1b
    public no0 c;

    @k1b
    public Context d;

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

    public lp0() {
        mq8 mq8Var = mq8.NONE;
        this.a = mm8.lazy(mq8Var, (dm6) a.a);
        this.b = mm8.lazy(mq8Var, (dm6) b.a);
    }

    private final ArrayList<Integer> getClickViewIds() {
        return (ArrayList) this.a.getValue();
    }

    private final ArrayList<Integer> getLongClickViewIds() {
        return (ArrayList) this.b.getValue();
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

    public abstract void convert(@dza VH vh, T t);

    public void convert(@dza VH vh, T t, @dza List<? extends Object> list) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(list, "payloads");
    }

    @dza
    public final no0 getAdapter() {
        no0 no0Var = this.c;
        if (no0Var != null) {
            if (no0Var == null) {
                t08.throwNpe();
            }
            return no0Var;
        }
        throw new IllegalStateException(("This " + this + " has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before addItemBinder().").toString());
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
        Context context = this.d;
        if (context != null) {
            if (context == null) {
                t08.throwNpe();
            }
            return context;
        }
        throw new IllegalStateException(("This " + this + " has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before onCreateViewHolder().").toString());
    }

    @dza
    public final List<Object> getData() {
        return getAdapter().getData();
    }

    @k1b
    public final no0 get_adapter$com_github_CymChad_brvah() {
        return this.c;
    }

    @k1b
    public final Context get_context$com_github_CymChad_brvah() {
        return this.d;
    }

    public void onChildClick(@dza VH vh, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(view, "view");
    }

    public boolean onChildLongClick(@dza VH vh, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(view, "view");
        return false;
    }

    public void onClick(@dza VH vh, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(view, "view");
    }

    @dza
    public abstract VH onCreateViewHolder(@dza ViewGroup viewGroup, int i);

    public boolean onFailedToRecycleView(@dza VH vh) {
        t08.checkParameterIsNotNull(vh, "holder");
        return false;
    }

    public boolean onLongClick(@dza VH vh, @dza View view, T t, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(view, "view");
        return false;
    }

    public void onViewAttachedToWindow(@dza VH vh) {
        t08.checkParameterIsNotNull(vh, "holder");
    }

    public void onViewDetachedFromWindow(@dza VH vh) {
        t08.checkParameterIsNotNull(vh, "holder");
    }

    public final void set_adapter$com_github_CymChad_brvah(@k1b no0 no0Var) {
        this.c = no0Var;
    }

    public final void set_context$com_github_CymChad_brvah(@k1b Context context) {
        this.d = context;
    }
}
