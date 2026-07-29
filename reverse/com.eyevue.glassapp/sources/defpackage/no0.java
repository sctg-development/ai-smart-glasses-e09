package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class no0 extends nr0<Object, BaseViewHolder> {
    public final HashMap<Class<?>, DiffUtil.ItemCallback<Object>> H;
    public final HashMap<Class<?>, Integer> I;
    public final SparseArray<lp0<Object, ?>> J;

    public final class a extends DiffUtil.ItemCallback<Object> {
        public a() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @nrf({"DiffUtilEquals"})
        public boolean areContentsTheSame(@dza Object obj, @dza Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            t08.checkParameterIsNotNull(obj, "oldItem");
            t08.checkParameterIsNotNull(obj2, "newItem");
            if (!t08.areEqual(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) no0.this.H.get(obj.getClass())) == null) {
                return true;
            }
            return itemCallback.areContentsTheSame(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(@dza Object obj, @dza Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            t08.checkParameterIsNotNull(obj, "oldItem");
            t08.checkParameterIsNotNull(obj2, "newItem");
            return (!t08.areEqual(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) no0.this.H.get(obj.getClass())) == null) ? t08.areEqual(obj, obj2) : itemCallback.areItemsTheSame(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @k1b
        public Object getChangePayload(@dza Object obj, @dza Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            t08.checkParameterIsNotNull(obj, "oldItem");
            t08.checkParameterIsNotNull(obj2, "newItem");
            if (!t08.areEqual(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) no0.this.H.get(obj.getClass())) == null) {
                return null;
            }
            return itemCallback.getChangePayload(obj, obj2);
        }
    }

    public static final class b implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder b;
        public final /* synthetic */ lp0 c;

        public b(BaseViewHolder baseViewHolder, lp0 lp0Var) {
            this.b = baseViewHolder;
            this.c = lp0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            int headerLayoutCount = adapterPosition - no0.this.getHeaderLayoutCount();
            lp0 lp0Var = this.c;
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "v");
            lp0Var.onChildClick(baseViewHolder, view, no0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class c implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder b;
        public final /* synthetic */ lp0 c;

        public c(BaseViewHolder baseViewHolder, lp0 lp0Var) {
            this.b = baseViewHolder;
            this.c = lp0Var;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int headerLayoutCount = adapterPosition - no0.this.getHeaderLayoutCount();
            lp0 lp0Var = this.c;
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "v");
            return lp0Var.onChildLongClick(baseViewHolder, view, no0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class d implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public d(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            int headerLayoutCount = adapterPosition - no0.this.getHeaderLayoutCount();
            lp0<Object, BaseViewHolder> itemBinder = no0.this.getItemBinder(this.b.getItemViewType());
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "it");
            itemBinder.onClick(baseViewHolder, view, no0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class e implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public e(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int headerLayoutCount = adapterPosition - no0.this.getHeaderLayoutCount();
            lp0<Object, BaseViewHolder> itemBinder = no0.this.getItemBinder(this.b.getItemViewType());
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "it");
            return itemBinder.onLongClick(baseViewHolder, view, no0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public no0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ no0 addItemBinder$default(no0 no0Var, Class cls, lp0 lp0Var, DiffUtil.ItemCallback itemCallback, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
        }
        if ((i & 4) != 0) {
            itemCallback = null;
        }
        return no0Var.addItemBinder(cls, lp0Var, itemCallback);
    }

    @Override // defpackage.nr0
    public void a(@dza BaseViewHolder baseViewHolder, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        super.a(baseViewHolder, i);
        t(baseViewHolder);
        s(baseViewHolder, i);
    }

    @gb8
    @dza
    public final <T> no0 addItemBinder(@dza Class<? extends T> cls, @dza lp0<T, ?> lp0Var) {
        return addItemBinder$default(this, cls, lp0Var, null, 4, null);
    }

    @Override // defpackage.nr0
    public void c(@dza BaseViewHolder baseViewHolder, @dza Object obj) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        t08.checkParameterIsNotNull(obj, "item");
        getItemBinder(baseViewHolder.getItemViewType()).convert(baseViewHolder, obj);
    }

    @Override // defpackage.nr0
    public void d(@dza BaseViewHolder baseViewHolder, @dza Object obj, @dza List<? extends Object> list) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        t08.checkParameterIsNotNull(obj, "item");
        t08.checkParameterIsNotNull(list, "payloads");
        getItemBinder(baseViewHolder.getItemViewType()).convert(baseViewHolder, obj, list);
    }

    @dza
    public lp0<Object, BaseViewHolder> getItemBinder(int i) {
        lp0<Object, BaseViewHolder> lp0Var = (lp0) this.J.get(i);
        if (lp0Var != null) {
            return lp0Var;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @k1b
    public lp0<Object, BaseViewHolder> getItemBinderOrNull(int i) {
        lp0<Object, BaseViewHolder> lp0Var = (lp0) this.J.get(i);
        if (lp0Var == null) {
            return null;
        }
        return lp0Var;
    }

    @Override // defpackage.nr0
    public int i(int i) {
        return u(getData().get(i).getClass());
    }

    @Override // defpackage.nr0
    @dza
    public BaseViewHolder k(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, androidx.constraintlayout.widget.d.V1);
        lp0<Object, BaseViewHolder> itemBinder = getItemBinder(i);
        itemBinder.set_context$com_github_CymChad_brvah(g());
        return itemBinder.onCreateViewHolder(viewGroup, i);
    }

    public void s(@dza BaseViewHolder baseViewHolder, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        if (getOnItemChildClickListener() == null) {
            lp0<Object, BaseViewHolder> itemBinder = getItemBinder(i);
            Iterator<T> it = itemBinder.getChildClickViewIds().iterator();
            while (it.hasNext()) {
                View viewFindViewById = baseViewHolder.itemView.findViewById(((Number) it.next()).intValue());
                if (viewFindViewById != null) {
                    if (!viewFindViewById.isClickable()) {
                        viewFindViewById.setClickable(true);
                    }
                    viewFindViewById.setOnClickListener(new b(baseViewHolder, itemBinder));
                }
            }
        }
        if (getOnItemChildLongClickListener() == null) {
            lp0<Object, BaseViewHolder> itemBinder2 = getItemBinder(i);
            Iterator<T> it2 = itemBinder2.getChildLongClickViewIds().iterator();
            while (it2.hasNext()) {
                View viewFindViewById2 = baseViewHolder.itemView.findViewById(((Number) it2.next()).intValue());
                if (viewFindViewById2 != null) {
                    if (!viewFindViewById2.isLongClickable()) {
                        viewFindViewById2.setLongClickable(true);
                    }
                    viewFindViewById2.setOnLongClickListener(new c(baseViewHolder, itemBinder2));
                }
            }
        }
    }

    public void t(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        if (getOnItemClickListener() == null) {
            baseViewHolder.itemView.setOnClickListener(new d(baseViewHolder));
        }
        if (getOnItemLongClickListener() == null) {
            baseViewHolder.itemView.setOnLongClickListener(new e(baseViewHolder));
        }
    }

    public final int u(@dza Class<?> cls) {
        t08.checkParameterIsNotNull(cls, "clazz");
        Integer num = this.I.get(cls);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + cls + " Not Find!").toString());
    }

    public no0(@k1b List<Object> list) {
        super(0, list);
        this.H = new HashMap<>();
        this.I = new HashMap<>();
        this.J = new SparseArray<>();
        setDiffCallback(new a());
    }

    @gb8
    @dza
    public final <T> no0 addItemBinder(@dza Class<? extends T> cls, @dza lp0<T, ?> lp0Var, @k1b DiffUtil.ItemCallback<T> itemCallback) {
        t08.checkParameterIsNotNull(cls, "clazz");
        t08.checkParameterIsNotNull(lp0Var, "baseItemBinder");
        int size = this.I.size() + 1;
        this.I.put(cls, Integer.valueOf(size));
        this.J.append(size, lp0Var);
        lp0Var.set_adapter$com_github_CymChad_brvah(this);
        if (itemCallback != null) {
            this.H.put(cls, itemCallback);
        }
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        lp0<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            return itemBinderOrNull.onFailedToRecycleView(baseViewHolder);
        }
        return false;
    }

    @Override // defpackage.nr0, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        lp0<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            itemBinderOrNull.onViewAttachedToWindow(baseViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        super.onViewDetachedFromWindow(baseViewHolder);
        lp0<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            itemBinderOrNull.onViewDetachedFromWindow(baseViewHolder);
        }
    }

    public static /* synthetic */ no0 addItemBinder$default(no0 no0Var, lp0 lp0Var, DiffUtil.ItemCallback itemCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                itemCallback = null;
            }
            t08.checkParameterIsNotNull(lp0Var, "baseItemBinder");
            t08.reifiedOperationMarker(4, "T");
            no0Var.addItemBinder(Object.class, lp0Var, itemCallback);
            return no0Var;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    public /* synthetic */ no0(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : list);
    }

    @dza
    public final /* synthetic */ <T> no0 addItemBinder(@dza lp0<T, ?> lp0Var, @k1b DiffUtil.ItemCallback<T> itemCallback) {
        t08.checkParameterIsNotNull(lp0Var, "baseItemBinder");
        t08.reifiedOperationMarker(4, "T");
        addItemBinder(Object.class, lp0Var, itemCallback);
        return this;
    }
}
