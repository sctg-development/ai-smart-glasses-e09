package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class mr0<T> extends nr0<T, BaseViewHolder> {
    public final kk8 H;

    public static final class a implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder b;
        public final /* synthetic */ np0 c;

        public a(BaseViewHolder baseViewHolder, np0 np0Var) {
            this.b = baseViewHolder;
            this.c = np0Var;
        }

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
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            int headerLayoutCount = adapterPosition - mr0.this.getHeaderLayoutCount();
            np0 np0Var = this.c;
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "v");
            np0Var.onChildClick(baseViewHolder, view, mr0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class b implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder b;
        public final /* synthetic */ np0 c;

        public b(BaseViewHolder baseViewHolder, np0 np0Var) {
            this.b = baseViewHolder;
            this.c = np0Var;
        }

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
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int headerLayoutCount = adapterPosition - mr0.this.getHeaderLayoutCount();
            np0 np0Var = this.c;
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "v");
            return np0Var.onChildLongClick(baseViewHolder, view, mr0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class c implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public c(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            int headerLayoutCount = adapterPosition - mr0.this.getHeaderLayoutCount();
            np0 np0Var = (np0) mr0.this.getMItemProviders().get(this.b.getItemViewType());
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "it");
            np0Var.onClick(baseViewHolder, view, mr0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class d implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public d(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int headerLayoutCount = adapterPosition - mr0.this.getHeaderLayoutCount();
            np0 np0Var = (np0) mr0.this.getMItemProviders().get(this.b.getItemViewType());
            BaseViewHolder baseViewHolder = this.b;
            t08.checkExpressionValueIsNotNull(view, "it");
            return np0Var.onLongClick(baseViewHolder, view, mr0.this.getData().get(headerLayoutCount), headerLayoutCount);
        }
    }

    public static final class e extends ah8 implements dm6<SparseArray<np0<T>>> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final SparseArray<np0<T>> invoke() {
            return new SparseArray<>();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mr0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SparseArray<np0<T>> getMItemProviders() {
        return (SparseArray) this.H.getValue();
    }

    @Override // defpackage.nr0
    public void a(@dza BaseViewHolder baseViewHolder, int i) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        super.a(baseViewHolder, i);
        t(baseViewHolder);
        s(baseViewHolder, i);
    }

    public void addItemProvider(@dza np0<T> np0Var) {
        t08.checkParameterIsNotNull(np0Var, "provider");
        np0Var.setAdapter$com_github_CymChad_brvah(this);
        getMItemProviders().put(np0Var.getItemViewType(), np0Var);
    }

    @Override // defpackage.nr0
    public void c(@dza BaseViewHolder baseViewHolder, T t) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        np0<T> np0VarU = u(baseViewHolder.getItemViewType());
        if (np0VarU == null) {
            t08.throwNpe();
        }
        np0VarU.convert(baseViewHolder, t);
    }

    @Override // defpackage.nr0
    public void d(@dza BaseViewHolder baseViewHolder, T t, @dza List<? extends Object> list) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        t08.checkParameterIsNotNull(list, "payloads");
        np0<T> np0VarU = u(baseViewHolder.getItemViewType());
        if (np0VarU == null) {
            t08.throwNpe();
        }
        np0VarU.convert(baseViewHolder, t, list);
    }

    @Override // defpackage.nr0
    public int i(int i) {
        return v(getData(), i);
    }

    @Override // defpackage.nr0
    @dza
    public BaseViewHolder k(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, androidx.constraintlayout.widget.d.V1);
        np0<T> np0VarU = u(i);
        if (np0VarU == null) {
            throw new IllegalStateException(("ViewType: " + i + " no such provider found，please use addItemProvider() first!").toString());
        }
        Context context = viewGroup.getContext();
        t08.checkExpressionValueIsNotNull(context, "parent.context");
        np0VarU.setContext(context);
        BaseViewHolder baseViewHolderOnCreateViewHolder = np0VarU.onCreateViewHolder(viewGroup, i);
        np0VarU.onViewHolderCreated(baseViewHolderOnCreateViewHolder, i);
        return baseViewHolderOnCreateViewHolder;
    }

    public void s(@dza BaseViewHolder baseViewHolder, int i) {
        np0<T> np0VarU;
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        if (getOnItemChildClickListener() == null) {
            np0<T> np0VarU2 = u(i);
            if (np0VarU2 == null) {
                return;
            }
            Iterator<T> it = np0VarU2.getChildClickViewIds().iterator();
            while (it.hasNext()) {
                View viewFindViewById = baseViewHolder.itemView.findViewById(((Number) it.next()).intValue());
                if (viewFindViewById != null) {
                    if (!viewFindViewById.isClickable()) {
                        viewFindViewById.setClickable(true);
                    }
                    viewFindViewById.setOnClickListener(new a(baseViewHolder, np0VarU2));
                }
            }
        }
        if (getOnItemChildLongClickListener() != null || (np0VarU = u(i)) == null) {
            return;
        }
        Iterator<T> it2 = np0VarU.getChildLongClickViewIds().iterator();
        while (it2.hasNext()) {
            View viewFindViewById2 = baseViewHolder.itemView.findViewById(((Number) it2.next()).intValue());
            if (viewFindViewById2 != null) {
                if (!viewFindViewById2.isLongClickable()) {
                    viewFindViewById2.setLongClickable(true);
                }
                viewFindViewById2.setOnLongClickListener(new b(baseViewHolder, np0VarU));
            }
        }
    }

    public void t(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        if (getOnItemClickListener() == null) {
            baseViewHolder.itemView.setOnClickListener(new c(baseViewHolder));
        }
        if (getOnItemLongClickListener() == null) {
            baseViewHolder.itemView.setOnLongClickListener(new d(baseViewHolder));
        }
    }

    @k1b
    public np0<T> u(int i) {
        return getMItemProviders().get(i);
    }

    public abstract int v(@dza List<? extends T> list, int i);

    public /* synthetic */ mr0(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // defpackage.nr0, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        np0<T> np0VarU = u(baseViewHolder.getItemViewType());
        if (np0VarU != null) {
            np0VarU.onViewAttachedToWindow(baseViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        super.onViewDetachedFromWindow(baseViewHolder);
        np0<T> np0VarU = u(baseViewHolder.getItemViewType());
        if (np0VarU != null) {
            np0VarU.onViewDetachedFromWindow(baseViewHolder);
        }
    }

    public mr0(@k1b List<T> list) {
        super(0, list);
        this.H = mm8.lazy(mq8.NONE, (dm6) e.a);
    }
}
