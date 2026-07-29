package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class nr0<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> implements bs0, tp0 {
    public static final int C = 268435729;
    public static final int D = 268436002;
    public static final int E = 268436275;
    public static final int F = 268436821;
    public static final b G = new b(null);
    public final LinkedHashSet<Integer> A;
    public final int B;

    @dza
    public List<T> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    @k1b
    public io0 i;
    public uc1<T> j;
    public LinearLayout k;
    public LinearLayout l;
    public FrameLayout m;
    public int n;
    public yy6 o;
    public hmb p;
    public kmb q;
    public emb r;
    public fmb s;
    public os0 t;
    public cp0 u;

    @k1b
    public up0 v;

    @dza
    public Context w;

    @dza
    public WeakReference<RecyclerView> x;

    @k1b
    public RecyclerView y;
    public final LinkedHashSet<Integer> z;

    public enum a {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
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
            int headerLayoutCount = adapterPosition - nr0.this.getHeaderLayoutCount();
            nr0 nr0Var = nr0.this;
            t08.checkExpressionValueIsNotNull(view, "v");
            nr0Var.p(view, headerLayoutCount);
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
            int headerLayoutCount = adapterPosition - nr0.this.getHeaderLayoutCount();
            nr0 nr0Var = nr0.this;
            t08.checkExpressionValueIsNotNull(view, "v");
            return nr0Var.q(view, headerLayoutCount);
        }
    }

    public static final class e implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public e(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            int headerLayoutCount = adapterPosition - nr0.this.getHeaderLayoutCount();
            nr0 nr0Var = nr0.this;
            t08.checkExpressionValueIsNotNull(view, "v");
            nr0Var.n(view, headerLayoutCount);
        }
    }

    public static final class f implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder b;

        public f(BaseViewHolder baseViewHolder) {
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int headerLayoutCount = adapterPosition - nr0.this.getHeaderLayoutCount();
            nr0 nr0Var = nr0.this;
            t08.checkExpressionValueIsNotNull(view, "v");
            return nr0Var.o(view, headerLayoutCount);
        }
    }

    public static final class g extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ RecyclerView.LayoutManager b;
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup c;

        public g(RecyclerView.LayoutManager layoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.b = layoutManager;
            this.c = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            int itemViewType = nr0.this.getItemViewType(i);
            if (itemViewType == 268435729 && nr0.this.getHeaderViewAsFlow()) {
                return 1;
            }
            if (itemViewType == 268436275 && nr0.this.getFooterViewAsFlow()) {
                return 1;
            }
            if (nr0.this.o == null) {
                return nr0.this.j(itemViewType) ? ((GridLayoutManager) this.b).getSpanCount() : this.c.getSpanSize(i);
            }
            if (nr0.this.j(itemViewType)) {
                return ((GridLayoutManager) this.b).getSpanCount();
            }
            yy6 yy6Var = nr0.this.o;
            if (yy6Var == null) {
                t08.throwNpe();
            }
            return yy6Var.getSpanSize((GridLayoutManager) this.b, itemViewType, i - nr0.this.getHeaderLayoutCount());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public nr0(@zj8 int i) {
        this(i, null, 2, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ FrameLayout access$getMEmptyLayout$p(nr0 nr0Var) {
        FrameLayout frameLayout = nr0Var.m;
        if (frameLayout == null) {
            t08.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        return frameLayout;
    }

    public static final /* synthetic */ LinearLayout access$getMFooterLayout$p(nr0 nr0Var) {
        LinearLayout linearLayout = nr0Var.l;
        if (linearLayout == null) {
            t08.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        return linearLayout;
    }

    public static final /* synthetic */ LinearLayout access$getMHeaderLayout$p(nr0 nr0Var) {
        LinearLayout linearLayout = nr0Var.k;
        if (linearLayout == null) {
            t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        return linearLayout;
    }

    private final void addAnimation(RecyclerView.ViewHolder viewHolder) {
        if (this.g) {
            if (!this.h || viewHolder.getLayoutPosition() > this.n) {
                io0 inVar = this.i;
                if (inVar == null) {
                    inVar = new in(0.0f, 1, null);
                }
                View view = viewHolder.itemView;
                t08.checkExpressionValueIsNotNull(view, "holder.itemView");
                for (Animator animator : inVar.animators(view)) {
                    r(animator, viewHolder.getLayoutPosition());
                }
                this.n = viewHolder.getLayoutPosition();
            }
        }
    }

    public static /* synthetic */ int addFooterView$default(nr0 nr0Var, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooterView");
        }
        if ((i3 & 2) != 0) {
            i = -1;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return nr0Var.addFooterView(view, i, i2);
    }

    public static /* synthetic */ int addHeaderView$default(nr0 nr0Var, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeaderView");
        }
        if ((i3 & 2) != 0) {
            i = -1;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return nr0Var.addHeaderView(view, i, i2);
    }

    private final void checkModule() {
        if (this instanceof hz8) {
            this.v = addLoadMoreModule(this);
        }
        if (this instanceof r4h) {
            this.t = addUpFetchModule(this);
        }
        if (this instanceof jh4) {
            this.u = addDraggableModule(this);
        }
    }

    private final VH createBaseGenericKInstance(Class<?> cls, View view) {
        try {
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(View.class);
                t08.checkExpressionValueIsNotNull(declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(view);
                if (objNewInstance != null) {
                    return (VH) objNewInstance;
                }
                throw new gug("null cannot be cast to non-null type VH");
            }
            Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(getClass(), View.class);
            t08.checkExpressionValueIsNotNull(declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
            declaredConstructor2.setAccessible(true);
            Object objNewInstance2 = declaredConstructor2.newInstance(this, view);
            if (objNewInstance2 != null) {
                return (VH) objNewInstance2;
            }
            throw new gug("null cannot be cast to non-null type VH");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            return null;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    private final Class<?> getInstancedGenericKClass(Class<?> cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return null;
            }
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            t08.checkExpressionValueIsNotNull(actualTypeArguments, "type.actualTypeArguments");
            for (Type type : actualTypeArguments) {
                if (type instanceof Class) {
                    if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                        return (Class) type;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    t08.checkExpressionValueIsNotNull(rawType, "temp.rawType");
                    if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                        return (Class) rawType;
                    }
                } else {
                    continue;
                }
            }
            return null;
        } catch (TypeNotPresentException e2) {
            e2.printStackTrace();
            return null;
        } catch (GenericSignatureFormatError e3) {
            e3.printStackTrace();
            return null;
        } catch (MalformedParameterizedTypeException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static /* synthetic */ int setFooterView$default(nr0 nr0Var, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooterView");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return nr0Var.setFooterView(view, i, i2);
    }

    public static /* synthetic */ int setHeaderView$default(nr0 nr0Var, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderView");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return nr0Var.setHeaderView(view, i, i2);
    }

    @qz3(message = "Please use recyclerView", replaceWith = @bkd(expression = "recyclerView", imports = {}))
    public static /* synthetic */ void weakRecyclerView$annotations() {
    }

    public void a(@dza VH vh, int i) {
        t08.checkParameterIsNotNull(vh, "viewHolder");
        if (this.p != null) {
            vh.itemView.setOnClickListener(new c(vh));
        }
        if (this.q != null) {
            vh.itemView.setOnLongClickListener(new d(vh));
        }
        if (this.r != null) {
            for (Integer num : getChildClickViewIds()) {
                View view = vh.itemView;
                t08.checkExpressionValueIsNotNull(num, "id");
                View viewFindViewById = view.findViewById(num.intValue());
                if (viewFindViewById != null) {
                    if (!viewFindViewById.isClickable()) {
                        viewFindViewById.setClickable(true);
                    }
                    viewFindViewById.setOnClickListener(new e(vh));
                }
            }
        }
        if (this.s != null) {
            for (Integer num2 : getChildLongClickViewIds()) {
                View view2 = vh.itemView;
                t08.checkExpressionValueIsNotNull(num2, "id");
                View viewFindViewById2 = view2.findViewById(num2.intValue());
                if (viewFindViewById2 != null) {
                    if (!viewFindViewById2.isLongClickable()) {
                        viewFindViewById2.setLongClickable(true);
                    }
                    viewFindViewById2.setOnLongClickListener(new f(vh));
                }
            }
        }
    }

    public final void addChildClickViewIds(@dza @me7 int... iArr) {
        t08.checkParameterIsNotNull(iArr, "viewIds");
        for (int i : iArr) {
            this.z.add(Integer.valueOf(i));
        }
    }

    public final void addChildLongClickViewIds(@dza @me7 int... iArr) {
        t08.checkParameterIsNotNull(iArr, "viewIds");
        for (int i : iArr) {
            this.A.add(Integer.valueOf(i));
        }
    }

    public void addData(@nu7(from = 0) int i, T t) {
        this.a.add(i, t);
        notifyItemInserted(i + getHeaderLayoutCount());
        b(1);
    }

    @Override // defpackage.bs0
    @dza
    public cp0 addDraggableModule(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        return bs0.a.addDraggableModule(this, nr0Var);
    }

    @gb8
    public final int addFooterView(@dza View view) {
        return addFooterView$default(this, view, 0, 0, 6, null);
    }

    @gb8
    public final int addHeaderView(@dza View view) {
        return addHeaderView$default(this, view, 0, 0, 6, null);
    }

    @Override // defpackage.bs0
    @dza
    public up0 addLoadMoreModule(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        return bs0.a.addLoadMoreModule(this, nr0Var);
    }

    @Override // defpackage.bs0
    @dza
    public os0 addUpFetchModule(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        return bs0.a.addUpFetchModule(this, nr0Var);
    }

    public final void b(int i) {
        if (this.a.size() == i) {
            notifyDataSetChanged();
        }
    }

    public abstract void c(@dza VH vh, T t);

    public void d(@dza VH vh, T t, @dza List<? extends Object> list) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(list, "payloads");
    }

    @dza
    public VH e(@dza View view) {
        t08.checkParameterIsNotNull(view, "view");
        Class<?> instancedGenericKClass = null;
        for (Class<?> superclass = getClass(); instancedGenericKClass == null && superclass != null; superclass = superclass.getSuperclass()) {
            instancedGenericKClass = getInstancedGenericKClass(superclass);
        }
        VH vh = instancedGenericKClass == null ? (VH) new BaseViewHolder(view) : (VH) createBaseGenericKInstance(instancedGenericKClass, view);
        return vh != null ? vh : (VH) new BaseViewHolder(view);
    }

    @dza
    public VH f(@dza ViewGroup viewGroup, @zj8 int i) {
        t08.checkParameterIsNotNull(viewGroup, androidx.constraintlayout.widget.d.V1);
        return (VH) e(jh.getItemView(viewGroup, i));
    }

    @dza
    public final Context g() {
        Context context = this.w;
        if (context == null) {
            t08.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    @k1b
    public final io0 getAdapterAnimation() {
        return this.i;
    }

    public final boolean getAnimationEnable() {
        return this.g;
    }

    @dza
    public final LinkedHashSet<Integer> getChildClickViewIds() {
        return this.z;
    }

    @dza
    public final LinkedHashSet<Integer> getChildLongClickViewIds() {
        return this.A;
    }

    @dza
    public final List<T> getData() {
        return this.a;
    }

    @qz3(message = "User getDiffer()", replaceWith = @bkd(expression = "getDiffer()", imports = {}))
    @dza
    public final uc1<T> getDiffHelper() {
        return getDiffer();
    }

    @dza
    public final uc1<T> getDiffer() {
        uc1<T> uc1Var = this.j;
        if (uc1Var == null) {
            throw new IllegalStateException("Please use setDiffCallback() or setDiffConfig() first!");
        }
        if (uc1Var == null) {
            t08.throwNpe();
        }
        return uc1Var;
    }

    @dza
    public final cp0 getDraggableModule() {
        cp0 cp0Var = this.u;
        if (cp0Var == null) {
            throw new IllegalStateException("Please first implements DraggableModule");
        }
        if (cp0Var == null) {
            t08.throwNpe();
        }
        return cp0Var;
    }

    @k1b
    public final FrameLayout getEmptyLayout() {
        FrameLayout frameLayout = this.m;
        if (frameLayout == null) {
            return null;
        }
        if (frameLayout != null) {
            return frameLayout;
        }
        t08.throwUninitializedPropertyAccessException("mEmptyLayout");
        return frameLayout;
    }

    @k1b
    public final LinearLayout getFooterLayout() {
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            return null;
        }
        if (linearLayout != null) {
            return linearLayout;
        }
        t08.throwUninitializedPropertyAccessException("mFooterLayout");
        return linearLayout;
    }

    public final int getFooterLayoutCount() {
        return hasFooterLayout() ? 1 : 0;
    }

    public final boolean getFooterViewAsFlow() {
        return this.f;
    }

    public final int getFooterViewPosition() {
        if (!hasEmptyView()) {
            return getHeaderLayoutCount() + this.a.size();
        }
        int i = (this.b && hasHeaderLayout()) ? 2 : 1;
        if (this.c) {
            return i;
        }
        return -1;
    }

    public final boolean getFooterWithEmptyEnable() {
        return this.c;
    }

    @k1b
    public final LinearLayout getHeaderLayout() {
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            return null;
        }
        if (linearLayout != null) {
            return linearLayout;
        }
        t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        return linearLayout;
    }

    public final int getHeaderLayoutCount() {
        return hasHeaderLayout() ? 1 : 0;
    }

    public final boolean getHeaderViewAsFlow() {
        return this.e;
    }

    public final int getHeaderViewPosition() {
        return (!hasEmptyView() || this.b) ? 0 : -1;
    }

    public final boolean getHeaderWithEmptyEnable() {
        return this.b;
    }

    public T getItem(@nu7(from = 0) int i) {
        return this.a.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = 1;
        if (!hasEmptyView()) {
            up0 up0Var = this.v;
            return getHeaderLayoutCount() + h() + getFooterLayoutCount() + ((up0Var == null || !up0Var.hasLoadMoreView()) ? 0 : 1);
        }
        if (this.b && hasHeaderLayout()) {
            i = 2;
        }
        return (this.c && hasFooterLayout()) ? i + 1 : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @k1b
    public T getItemOrNull(@nu7(from = 0) int i) {
        return (T) d92.getOrNull(this.a, i);
    }

    public int getItemPosition(@k1b T t) {
        if (t == null || this.a.isEmpty()) {
            return -1;
        }
        return this.a.indexOf(t);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (hasEmptyView()) {
            boolean z = this.b && hasHeaderLayout();
            if (i != 0) {
                return i != 1 ? E : E;
            }
            if (z) {
                return C;
            }
            return F;
        }
        boolean zHasHeaderLayout = hasHeaderLayout();
        if (zHasHeaderLayout && i == 0) {
            return C;
        }
        if (zHasHeaderLayout) {
            i--;
        }
        int size = this.a.size();
        if (i < size) {
            return i(i);
        }
        return i - size < hasFooterLayout() ? E : D;
    }

    @dza
    public final up0 getLoadMoreModule() {
        up0 up0Var = this.v;
        if (up0Var == null) {
            throw new IllegalStateException("Please first implements LoadMoreModule");
        }
        if (up0Var == null) {
            t08.throwNpe();
        }
        return up0Var;
    }

    @k1b
    public final up0 getMLoadMoreModule$com_github_CymChad_brvah() {
        return this.v;
    }

    @k1b
    public final RecyclerView getMRecyclerView$com_github_CymChad_brvah() {
        return this.y;
    }

    @k1b
    public final emb getOnItemChildClickListener() {
        return this.r;
    }

    @k1b
    public final fmb getOnItemChildLongClickListener() {
        return this.s;
    }

    @k1b
    public final hmb getOnItemClickListener() {
        return this.p;
    }

    @k1b
    public final kmb getOnItemLongClickListener() {
        return this.q;
    }

    @dza
    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.y;
        if (recyclerView == null) {
            throw new IllegalStateException("Please get it after onAttachedToRecyclerView()");
        }
        if (recyclerView == null) {
            t08.throwNpe();
        }
        return recyclerView;
    }

    @dza
    public final os0 getUpFetchModule() {
        os0 os0Var = this.t;
        if (os0Var == null) {
            throw new IllegalStateException("Please first implements UpFetchModule");
        }
        if (os0Var == null) {
            t08.throwNpe();
        }
        return os0Var;
    }

    @k1b
    public final View getViewByPosition(int i, @me7 int i2) {
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView = this.y;
        if (recyclerView == null || (baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(i)) == null) {
            return null;
        }
        return baseViewHolder.getViewOrNull(i2);
    }

    @dza
    public final WeakReference<RecyclerView> getWeakRecyclerView() {
        WeakReference<RecyclerView> weakReference = this.x;
        if (weakReference == null) {
            t08.throwUninitializedPropertyAccessException("weakRecyclerView");
        }
        return weakReference;
    }

    public int h() {
        return this.a.size();
    }

    public final boolean hasEmptyView() {
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            if (frameLayout == null) {
                t08.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            if (frameLayout.getChildCount() != 0 && this.d) {
                return this.a.isEmpty();
            }
            return false;
        }
        return false;
    }

    public final boolean hasFooterLayout() {
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout == null) {
            t08.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        return linearLayout.getChildCount() > 0;
    }

    public final boolean hasHeaderLayout() {
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout == null) {
            t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        return linearLayout.getChildCount() > 0;
    }

    public int i(int i) {
        return super.getItemViewType(i);
    }

    public final boolean isAnimationFirstOnly() {
        return this.h;
    }

    public final boolean isUseEmpty() {
        return this.d;
    }

    public boolean j(int i) {
        return i == 268436821 || i == 268435729 || i == 268436275 || i == 268436002;
    }

    @dza
    public VH k(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, androidx.constraintlayout.widget.d.V1);
        return (VH) f(viewGroup, this.B);
    }

    public void l(@dza VH vh, int i) {
        t08.checkParameterIsNotNull(vh, "viewHolder");
    }

    public void m(@dza RecyclerView.ViewHolder viewHolder) {
        t08.checkParameterIsNotNull(viewHolder, "holder");
        View view = viewHolder.itemView;
        t08.checkExpressionValueIsNotNull(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public void n(@dza View view, int i) {
        t08.checkParameterIsNotNull(view, "v");
        emb embVar = this.r;
        if (embVar != null) {
            embVar.onItemChildClick(this, view, i);
        }
    }

    public boolean o(@dza View view, int i) {
        t08.checkParameterIsNotNull(view, "v");
        fmb fmbVar = this.s;
        if (fmbVar != null) {
            return fmbVar.onItemChildLongClick(this, view, i);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@dza RecyclerView recyclerView) {
        t08.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.x = new WeakReference<>(recyclerView);
        this.y = recyclerView;
        Context context = recyclerView.getContext();
        t08.checkExpressionValueIsNotNull(context, "recyclerView.context");
        this.w = context;
        cp0 cp0Var = this.u;
        if (cp0Var != null) {
            cp0Var.attachToRecyclerView(recyclerView);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new g(layoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@dza RecyclerView recyclerView) {
        t08.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.y = null;
    }

    public void p(@dza View view, int i) {
        t08.checkParameterIsNotNull(view, "v");
        hmb hmbVar = this.p;
        if (hmbVar != null) {
            hmbVar.onItemClick(this, view, i);
        }
    }

    public boolean q(@dza View view, int i) {
        t08.checkParameterIsNotNull(view, "v");
        kmb kmbVar = this.q;
        if (kmbVar != null) {
            return kmbVar.onItemLongClick(this, view, i);
        }
        return false;
    }

    public void r(@dza Animator animator, int i) {
        t08.checkParameterIsNotNull(animator, "anim");
        animator.start();
    }

    @qz3(message = "Please use removeAt()", replaceWith = @bkd(expression = "removeAt(position)", imports = {}))
    public void remove(@nu7(from = 0) int i) {
        removeAt(i);
    }

    public final void removeAllFooterView() {
        if (hasFooterLayout()) {
            LinearLayout linearLayout = this.l;
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            linearLayout.removeAllViews();
            int footerViewPosition = getFooterViewPosition();
            if (footerViewPosition != -1) {
                notifyItemRemoved(footerViewPosition);
            }
        }
    }

    public final void removeAllHeaderView() {
        if (hasHeaderLayout()) {
            LinearLayout linearLayout = this.k;
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            linearLayout.removeAllViews();
            int headerViewPosition = getHeaderViewPosition();
            if (headerViewPosition != -1) {
                notifyItemRemoved(headerViewPosition);
            }
        }
    }

    public void removeAt(@nu7(from = 0) int i) {
        if (i >= this.a.size()) {
            return;
        }
        this.a.remove(i);
        int headerLayoutCount = i + getHeaderLayoutCount();
        notifyItemRemoved(headerLayoutCount);
        b(0);
        notifyItemRangeChanged(headerLayoutCount, this.a.size() - headerLayoutCount);
    }

    public final void removeEmptyView() {
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            if (frameLayout == null) {
                t08.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            frameLayout.removeAllViews();
        }
    }

    public final void removeFooterView(@dza View view) {
        int footerViewPosition;
        t08.checkParameterIsNotNull(view, "footer");
        if (hasFooterLayout()) {
            LinearLayout linearLayout = this.l;
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            linearLayout.removeView(view);
            LinearLayout linearLayout2 = this.l;
            if (linearLayout2 == null) {
                t08.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (linearLayout2.getChildCount() != 0 || (footerViewPosition = getFooterViewPosition()) == -1) {
                return;
            }
            notifyItemRemoved(footerViewPosition);
        }
    }

    public final void removeHeaderView(@dza View view) {
        int headerViewPosition;
        t08.checkParameterIsNotNull(view, "header");
        if (hasHeaderLayout()) {
            LinearLayout linearLayout = this.k;
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            linearLayout.removeView(view);
            LinearLayout linearLayout2 = this.k;
            if (linearLayout2 == null) {
                t08.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (linearLayout2.getChildCount() != 0 || (headerViewPosition = getHeaderViewPosition()) == -1) {
                return;
            }
            notifyItemRemoved(headerViewPosition);
        }
    }

    @qz3(message = "Please use setData()", replaceWith = @bkd(expression = "setData(newData)", imports = {}))
    public void replaceData(@dza Collection<? extends T> collection) {
        t08.checkParameterIsNotNull(collection, "newData");
        setList(collection);
    }

    public final void setAdapterAnimation(@k1b io0 io0Var) {
        this.g = true;
        this.i = io0Var;
    }

    public final void setAnimationEnable(boolean z) {
        this.g = z;
    }

    public final void setAnimationFirstOnly(boolean z) {
        this.h = z;
    }

    public final void setAnimationWithDefault(@dza a aVar) {
        io0 inVar;
        t08.checkParameterIsNotNull(aVar, "animationType");
        int i = or0.a[aVar.ordinal()];
        if (i == 1) {
            inVar = new in(0.0f, 1, null);
        } else if (i == 2) {
            inVar = new d4e(0.0f, 1, null);
        } else if (i == 3) {
            inVar = new r4f();
        } else if (i == 4) {
            inVar = new s4f();
        } else {
            if (i != 5) {
                throw new ixa();
            }
            inVar = new t4f();
        }
        setAdapterAnimation(inVar);
    }

    public void setData(@nu7(from = 0) int i, T t) {
        if (i >= this.a.size()) {
            return;
        }
        this.a.set(i, t);
        notifyItemChanged(i + getHeaderLayoutCount());
    }

    public final void setData$com_github_CymChad_brvah(@dza List<T> list) {
        t08.checkParameterIsNotNull(list, "<set-?>");
        this.a = list;
    }

    public final void setDiffCallback(@dza DiffUtil.ItemCallback<T> itemCallback) {
        t08.checkParameterIsNotNull(itemCallback, "diffCallback");
        setDiffConfig(new vc1.a(itemCallback).build());
    }

    public final void setDiffConfig(@dza vc1<T> vc1Var) {
        t08.checkParameterIsNotNull(vc1Var, "config");
        this.j = new uc1<>(this, vc1Var);
    }

    public void setDiffNewData(@k1b List<T> list) {
        if (hasEmptyView()) {
            setNewInstance(list);
            return;
        }
        uc1<T> uc1Var = this.j;
        if (uc1Var != null) {
            uc1.submitList$default(uc1Var, list, null, 2, null);
        }
    }

    public final void setEmptyView(@dza View view) {
        boolean z;
        t08.checkParameterIsNotNull(view, "emptyView");
        int itemCount = getItemCount();
        if (this.m == null) {
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            this.m = frameLayout;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            frameLayout.setLayoutParams(layoutParams != null ? new ViewGroup.LayoutParams(layoutParams.width, layoutParams.height) : new ViewGroup.LayoutParams(-1, -1));
            z = true;
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                FrameLayout frameLayout2 = this.m;
                if (frameLayout2 == null) {
                    t08.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                layoutParams3.width = layoutParams2.width;
                layoutParams3.height = layoutParams2.height;
                FrameLayout frameLayout3 = this.m;
                if (frameLayout3 == null) {
                    t08.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                frameLayout3.setLayoutParams(layoutParams3);
            }
            z = false;
        }
        FrameLayout frameLayout4 = this.m;
        if (frameLayout4 == null) {
            t08.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        frameLayout4.removeAllViews();
        FrameLayout frameLayout5 = this.m;
        if (frameLayout5 == null) {
            t08.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        frameLayout5.addView(view);
        this.d = true;
        if (z && hasEmptyView()) {
            int i = (this.b && hasHeaderLayout()) ? 1 : 0;
            if (getItemCount() > itemCount) {
                notifyItemInserted(i);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    @gb8
    public final int setFooterView(@dza View view) {
        return setFooterView$default(this, view, 0, 0, 6, null);
    }

    public final void setFooterViewAsFlow(boolean z) {
        this.f = z;
    }

    public final void setFooterWithEmptyEnable(boolean z) {
        this.c = z;
    }

    @Override // defpackage.tp0
    public void setGridSpanSizeLookup(@k1b yy6 yy6Var) {
        this.o = yy6Var;
    }

    @gb8
    public final int setHeaderView(@dza View view) {
        return setHeaderView$default(this, view, 0, 0, 6, null);
    }

    public final void setHeaderViewAsFlow(boolean z) {
        this.e = z;
    }

    public final void setHeaderWithEmptyEnable(boolean z) {
        this.b = z;
    }

    public void setList(@k1b Collection<? extends T> collection) {
        List<T> list = this.a;
        if (collection != list) {
            list.clear();
            if (collection != null && !collection.isEmpty()) {
                this.a.addAll(collection);
            }
        } else if (collection == null || collection.isEmpty()) {
            this.a.clear();
        } else {
            ArrayList arrayList = new ArrayList(collection);
            this.a.clear();
            this.a.addAll(arrayList);
        }
        up0 up0Var = this.v;
        if (up0Var != null) {
            up0Var.reset$com_github_CymChad_brvah();
        }
        this.n = -1;
        notifyDataSetChanged();
        up0 up0Var2 = this.v;
        if (up0Var2 != null) {
            up0Var2.checkDisableLoadMoreIfNotFullPage();
        }
    }

    public final void setMLoadMoreModule$com_github_CymChad_brvah(@k1b up0 up0Var) {
        this.v = up0Var;
    }

    public final void setMRecyclerView$com_github_CymChad_brvah(@k1b RecyclerView recyclerView) {
        this.y = recyclerView;
    }

    @qz3(message = "Please use setNewInstance(), This method will be removed in the next version", replaceWith = @bkd(expression = "setNewInstance(data)", imports = {}))
    public void setNewData(@k1b List<T> list) {
        setNewInstance(list);
    }

    public void setNewInstance(@k1b List<T> list) {
        if (list == this.a) {
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        this.a = list;
        up0 up0Var = this.v;
        if (up0Var != null) {
            up0Var.reset$com_github_CymChad_brvah();
        }
        this.n = -1;
        notifyDataSetChanged();
        up0 up0Var2 = this.v;
        if (up0Var2 != null) {
            up0Var2.checkDisableLoadMoreIfNotFullPage();
        }
    }

    @Override // defpackage.tp0
    public void setOnItemChildClickListener(@k1b emb embVar) {
        this.r = embVar;
    }

    @Override // defpackage.tp0
    public void setOnItemChildLongClickListener(@k1b fmb fmbVar) {
        this.s = fmbVar;
    }

    @Override // defpackage.tp0
    public void setOnItemClickListener(@k1b hmb hmbVar) {
        this.p = hmbVar;
    }

    @Override // defpackage.tp0
    public void setOnItemLongClickListener(@k1b kmb kmbVar) {
        this.q = kmbVar;
    }

    public final void setRecyclerView(@dza RecyclerView recyclerView) {
        t08.checkParameterIsNotNull(recyclerView, "value");
        this.y = recyclerView;
    }

    public final void setUseEmpty(boolean z) {
        this.d = z;
    }

    public final void setWeakRecyclerView(@dza WeakReference<RecyclerView> weakReference) {
        t08.checkParameterIsNotNull(weakReference, "<set-?>");
        this.x = weakReference;
    }

    public /* synthetic */ nr0(int i, List list, int i2, oo3 oo3Var) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    @gb8
    public final int addFooterView(@dza View view, int i) {
        return addFooterView$default(this, view, i, 0, 4, null);
    }

    @gb8
    public final int addHeaderView(@dza View view, int i) {
        return addHeaderView$default(this, view, i, 0, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((BaseViewHolder) viewHolder, i, (List<Object>) list);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @dza
    public VH onCreateViewHolder(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, androidx.constraintlayout.widget.d.V1);
        switch (i) {
            case C /* 268435729 */:
                LinearLayout linearLayout = this.k;
                if (linearLayout == null) {
                    t08.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                ViewParent parent = linearLayout.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    LinearLayout linearLayout2 = this.k;
                    if (linearLayout2 == null) {
                        t08.throwUninitializedPropertyAccessException("mHeaderLayout");
                    }
                    viewGroup2.removeView(linearLayout2);
                }
                LinearLayout linearLayout3 = this.k;
                if (linearLayout3 == null) {
                    t08.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                return (VH) e(linearLayout3);
            case D /* 268436002 */:
                up0 up0Var = this.v;
                if (up0Var == null) {
                    t08.throwNpe();
                }
                VH vh = (VH) e(up0Var.getLoadMoreView().getRootView(viewGroup));
                up0 up0Var2 = this.v;
                if (up0Var2 == null) {
                    t08.throwNpe();
                }
                up0Var2.setupViewHolder$com_github_CymChad_brvah(vh);
                return vh;
            case E /* 268436275 */:
                LinearLayout linearLayout4 = this.l;
                if (linearLayout4 == null) {
                    t08.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                ViewParent parent2 = linearLayout4.getParent();
                if (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup3 = (ViewGroup) parent2;
                    LinearLayout linearLayout5 = this.l;
                    if (linearLayout5 == null) {
                        t08.throwUninitializedPropertyAccessException("mFooterLayout");
                    }
                    viewGroup3.removeView(linearLayout5);
                }
                LinearLayout linearLayout6 = this.l;
                if (linearLayout6 == null) {
                    t08.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                return (VH) e(linearLayout6);
            case F /* 268436821 */:
                FrameLayout frameLayout = this.m;
                if (frameLayout == null) {
                    t08.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                ViewParent parent3 = frameLayout.getParent();
                if (parent3 instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) parent3;
                    FrameLayout frameLayout2 = this.m;
                    if (frameLayout2 == null) {
                        t08.throwUninitializedPropertyAccessException("mEmptyLayout");
                    }
                    viewGroup4.removeView(frameLayout2);
                }
                FrameLayout frameLayout3 = this.m;
                if (frameLayout3 == null) {
                    t08.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                return (VH) e(frameLayout3);
            default:
                VH vh2 = (VH) k(viewGroup, i);
                a(vh2, i);
                cp0 cp0Var = this.u;
                if (cp0Var != null) {
                    cp0Var.initView$com_github_CymChad_brvah(vh2);
                }
                l(vh2, i);
                return vh2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@dza VH vh) {
        t08.checkParameterIsNotNull(vh, "holder");
        super.onViewAttachedToWindow(vh);
        if (j(vh.getItemViewType())) {
            m(vh);
        } else {
            addAnimation(vh);
        }
    }

    public void remove(T t) {
        int iIndexOf = this.a.indexOf(t);
        if (iIndexOf == -1) {
            return;
        }
        removeAt(iIndexOf);
    }

    @gb8
    public final int setFooterView(@dza View view, int i) {
        return setFooterView$default(this, view, i, 0, 4, null);
    }

    @gb8
    public final int setHeaderView(@dza View view, int i) {
        return setHeaderView$default(this, view, i, 0, 4, null);
    }

    @gb8
    public nr0(@zj8 int i, @k1b List<T> list) {
        this.B = i;
        this.a = list == null ? new ArrayList<>() : list;
        this.d = true;
        this.h = true;
        this.n = -1;
        checkModule();
        this.z = new LinkedHashSet<>();
        this.A = new LinkedHashSet<>();
    }

    @gb8
    public final int addFooterView(@dza View view, int i, int i2) {
        int footerViewPosition;
        RecyclerView.LayoutParams layoutParams;
        t08.checkParameterIsNotNull(view, "view");
        if (this.l == null) {
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            this.l = linearLayout;
            linearLayout.setOrientation(i2);
            LinearLayout linearLayout2 = this.l;
            if (linearLayout2 == null) {
                t08.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (i2 == 1) {
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout2.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout3 = this.l;
        if (linearLayout3 == null) {
            t08.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        int childCount = linearLayout3.getChildCount();
        if (i < 0 || i > childCount) {
            i = childCount;
        }
        LinearLayout linearLayout4 = this.l;
        if (linearLayout4 == null) {
            t08.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        linearLayout4.addView(view, i);
        LinearLayout linearLayout5 = this.l;
        if (linearLayout5 == null) {
            t08.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        if (linearLayout5.getChildCount() == 1 && (footerViewPosition = getFooterViewPosition()) != -1) {
            notifyItemInserted(footerViewPosition);
        }
        return i;
    }

    @gb8
    public final int addHeaderView(@dza View view, int i, int i2) {
        int headerViewPosition;
        RecyclerView.LayoutParams layoutParams;
        t08.checkParameterIsNotNull(view, "view");
        if (this.k == null) {
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            this.k = linearLayout;
            linearLayout.setOrientation(i2);
            LinearLayout linearLayout2 = this.k;
            if (linearLayout2 == null) {
                t08.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (i2 == 1) {
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout2.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout3 = this.k;
        if (linearLayout3 == null) {
            t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        int childCount = linearLayout3.getChildCount();
        if (i < 0 || i > childCount) {
            i = childCount;
        }
        LinearLayout linearLayout4 = this.k;
        if (linearLayout4 == null) {
            t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        linearLayout4.addView(view, i);
        LinearLayout linearLayout5 = this.k;
        if (linearLayout5 == null) {
            t08.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        if (linearLayout5.getChildCount() == 1 && (headerViewPosition = getHeaderViewPosition()) != -1) {
            notifyItemInserted(headerViewPosition);
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@dza VH vh, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        os0 os0Var = this.t;
        if (os0Var != null) {
            os0Var.autoUpFetch$com_github_CymChad_brvah(i);
        }
        up0 up0Var = this.v;
        if (up0Var != null) {
            up0Var.autoLoadMore$com_github_CymChad_brvah(i);
        }
        switch (vh.getItemViewType()) {
            case C /* 268435729 */:
            case E /* 268436275 */:
            case F /* 268436821 */:
                break;
            case D /* 268436002 */:
                up0 up0Var2 = this.v;
                if (up0Var2 != null) {
                    up0Var2.getLoadMoreView().convert(vh, i, up0Var2.getLoadMoreStatus());
                }
                break;
            default:
                c(vh, getItem(i - getHeaderLayoutCount()));
                break;
        }
    }

    @gb8
    public final int setFooterView(@dza View view, int i, int i2) {
        t08.checkParameterIsNotNull(view, "view");
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.l;
                if (linearLayout2 == null) {
                    t08.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                linearLayout2.removeViewAt(i);
                LinearLayout linearLayout3 = this.l;
                if (linearLayout3 == null) {
                    t08.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                linearLayout3.addView(view, i);
                return i;
            }
        }
        return addFooterView(view, i, i2);
    }

    @gb8
    public final int setHeaderView(@dza View view, int i, int i2) {
        t08.checkParameterIsNotNull(view, "view");
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            if (linearLayout == null) {
                t08.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.k;
                if (linearLayout2 == null) {
                    t08.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                linearLayout2.removeViewAt(i);
                LinearLayout linearLayout3 = this.k;
                if (linearLayout3 == null) {
                    t08.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                linearLayout3.addView(view, i);
                return i;
            }
        }
        return addHeaderView(view, i, i2);
    }

    public void addData(@kya T t) {
        this.a.add(t);
        notifyItemInserted(this.a.size() + getHeaderLayoutCount());
        b(1);
    }

    public void setDiffNewData(@kya @dza DiffUtil.DiffResult diffResult, @dza List<T> list) {
        t08.checkParameterIsNotNull(diffResult, "diffResult");
        t08.checkParameterIsNotNull(list, "list");
        if (hasEmptyView()) {
            setNewInstance(list);
        } else {
            diffResult.dispatchUpdatesTo(new wc1(this));
            this.a = list;
        }
    }

    public void addData(@nu7(from = 0) int i, @dza Collection<? extends T> collection) {
        t08.checkParameterIsNotNull(collection, "newData");
        this.a.addAll(i, collection);
        notifyItemRangeInserted(i + getHeaderLayoutCount(), collection.size());
        b(collection.size());
    }

    public void onBindViewHolder(@dza VH vh, int i, @dza List<Object> list) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder((BaseViewHolder) vh, i);
        }
        os0 os0Var = this.t;
        if (os0Var != null) {
            os0Var.autoUpFetch$com_github_CymChad_brvah(i);
        }
        up0 up0Var = this.v;
        if (up0Var != null) {
            up0Var.autoLoadMore$com_github_CymChad_brvah(i);
        }
        switch (vh.getItemViewType()) {
            case C /* 268435729 */:
            case E /* 268436275 */:
            case F /* 268436821 */:
                break;
            case D /* 268436002 */:
                up0 up0Var2 = this.v;
                if (up0Var2 != null) {
                    up0Var2.getLoadMoreView().convert(vh, i, up0Var2.getLoadMoreStatus());
                }
                break;
            default:
                d(vh, getItem(i - getHeaderLayoutCount()), list);
                break;
        }
    }

    public void addData(@kya @dza Collection<? extends T> collection) {
        t08.checkParameterIsNotNull(collection, "newData");
        this.a.addAll(collection);
        notifyItemRangeInserted((this.a.size() - collection.size()) + getHeaderLayoutCount(), collection.size());
        b(collection.size());
    }

    public final void setEmptyView(int i) {
        RecyclerView recyclerView = this.y;
        if (recyclerView != null) {
            View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(i, (ViewGroup) recyclerView, false);
            t08.checkExpressionValueIsNotNull(viewInflate, "view");
            setEmptyView(viewInflate);
        }
    }
}
