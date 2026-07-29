package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class si6 extends RecyclerView.Adapter<vi6> implements vff {
    public static final String i = "f#";
    public static final String j = "s#";
    public static final long k = 10000;
    public final j a;
    public final FragmentManager b;
    public final q89<Fragment> c;
    public final q89<Fragment.SavedState> d;
    public final q89<Integer> e;
    public g f;
    public boolean g;
    public boolean h;

    public class a implements View.OnLayoutChangeListener {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ vi6 b;

        public a(FrameLayout frameLayout, vi6 vi6Var) {
            this.a = frameLayout;
            this.b = vi6Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.a.getParent() != null) {
                this.a.removeOnLayoutChangeListener(this);
                si6.this.c(this.b);
            }
        }
    }

    public class b implements n {
        public final /* synthetic */ vi6 a;

        public b(vi6 vi6Var) {
            this.a = vi6Var;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
            if (si6.this.d()) {
                return;
            }
            js8Var.getLifecycle().removeObserver(this);
            if (vfh.isAttachedToWindow(this.a.b())) {
                si6.this.c(this.a);
            }
        }
    }

    public class c extends FragmentManager.FragmentLifecycleCallbacks {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ FrameLayout b;

        public c(Fragment fragment, FrameLayout frameLayout) {
            this.a = fragment;
            this.b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentViewCreated(@kya FragmentManager fragmentManager, @kya Fragment fragment, @kya View view, @l1b Bundle bundle) {
            if (fragment == this.a) {
                fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                si6.this.a(view, this.b);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            si6 si6Var = si6.this;
            si6Var.g = false;
            si6Var.b();
        }
    }

    public class e implements n {
        public final /* synthetic */ Handler a;
        public final /* synthetic */ Runnable b;

        public e(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
            if (aVar == j.a.ON_DESTROY) {
                this.a.removeCallbacks(this.b);
                js8Var.getLifecycle().removeObserver(this);
            }
        }
    }

    public static abstract class f extends RecyclerView.AdapterDataObserver {
        private f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, @l1b Object obj) {
            onChanged();
        }
    }

    public class g {
        public ViewPager2.OnPageChangeCallback a;
        public RecyclerView.AdapterDataObserver b;
        public n c;
        public ViewPager2 d;
        public long e = -1;

        public class a extends ViewPager2.OnPageChangeCallback {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                g.this.c(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                g.this.c(false);
            }
        }

        public class b extends f {
            public b() {
                super(null);
            }

            @Override // si6.f, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                g.this.c(true);
            }
        }

        public class c implements n {
            public c() {
            }

            @Override // androidx.lifecycle.n
            public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
                g.this.c(false);
            }
        }

        public g() {
        }

        @kya
        private ViewPager2 inferViewPager(@kya RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void a(@kya RecyclerView recyclerView) {
            this.d = inferViewPager(recyclerView);
            a aVar = new a();
            this.a = aVar;
            this.d.registerOnPageChangeCallback(aVar);
            b bVar = new b();
            this.b = bVar;
            si6.this.registerAdapterDataObserver(bVar);
            c cVar = new c();
            this.c = cVar;
            si6.this.a.addObserver(cVar);
        }

        public void b(@kya RecyclerView recyclerView) {
            inferViewPager(recyclerView).unregisterOnPageChangeCallback(this.a);
            si6.this.unregisterAdapterDataObserver(this.b);
            si6.this.a.removeObserver(this.c);
            this.d = null;
        }

        public void c(boolean z) {
            int currentItem;
            Fragment fragment;
            if (si6.this.d() || this.d.getScrollState() != 0 || si6.this.c.isEmpty() || si6.this.getItemCount() == 0 || (currentItem = this.d.getCurrentItem()) >= si6.this.getItemCount()) {
                return;
            }
            long itemId = si6.this.getItemId(currentItem);
            if ((itemId != this.e || z) && (fragment = si6.this.c.get(itemId)) != null && fragment.isAdded()) {
                this.e = itemId;
                FragmentTransaction fragmentTransactionBeginTransaction = si6.this.b.beginTransaction();
                Fragment fragment2 = null;
                for (int i = 0; i < si6.this.c.size(); i++) {
                    long jKeyAt = si6.this.c.keyAt(i);
                    Fragment fragmentValueAt = si6.this.c.valueAt(i);
                    if (fragmentValueAt.isAdded()) {
                        if (jKeyAt != this.e) {
                            fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentValueAt, j.b.STARTED);
                        } else {
                            fragment2 = fragmentValueAt;
                        }
                        fragmentValueAt.setMenuVisibility(jKeyAt == this.e);
                    }
                }
                if (fragment2 != null) {
                    fragmentTransactionBeginTransaction.setMaxLifecycle(fragment2, j.b.RESUMED);
                }
                if (fragmentTransactionBeginTransaction.isEmpty()) {
                    return;
                }
                fragmentTransactionBeginTransaction.commitNow();
            }
        }
    }

    public si6(@kya FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    @kya
    private static String createKey(@kya String str, long j2) {
        return str + j2;
    }

    private void ensureFragment(int i2) {
        long itemId = getItemId(i2);
        if (this.c.containsKey(itemId)) {
            return;
        }
        Fragment fragmentCreateFragment = createFragment(i2);
        fragmentCreateFragment.setInitialSavedState(this.d.get(itemId));
        this.c.put(itemId, fragmentCreateFragment);
    }

    private boolean isFragmentViewBound(long j2) {
        View view;
        if (this.e.containsKey(j2)) {
            return true;
        }
        Fragment fragment = this.c.get(j2);
        return (fragment == null || (view = fragment.getView()) == null || view.getParent() == null) ? false : true;
    }

    private static boolean isValidKey(@kya String str, @kya String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long itemForViewHolder(int i2) {
        Long lValueOf = null;
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            if (this.e.valueAt(i3).intValue() == i2) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.e.keyAt(i3));
            }
        }
        return lValueOf;
    }

    private static long parseIdFromKey(@kya String str, @kya String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void removeFragment(long j2) {
        ViewParent parent;
        Fragment fragment = this.c.get(j2);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!containsItem(j2)) {
            this.d.remove(j2);
        }
        if (!fragment.isAdded()) {
            this.c.remove(j2);
            return;
        }
        if (d()) {
            this.h = true;
            return;
        }
        if (fragment.isAdded() && containsItem(j2)) {
            this.d.put(j2, this.b.saveFragmentInstanceState(fragment));
        }
        this.b.beginTransaction().remove(fragment).commitNow();
        this.c.remove(j2);
    }

    private void scheduleGracePeriodEnd() {
        Handler handler = new Handler(Looper.getMainLooper());
        d dVar = new d();
        this.a.addObserver(new e(handler, dVar));
        handler.postDelayed(dVar, 10000L);
    }

    private void scheduleViewAttach(Fragment fragment, @kya FrameLayout frameLayout) {
        this.b.registerFragmentLifecycleCallbacks(new c(fragment, frameLayout), false);
    }

    public void a(@kya View view, @kya FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public void b() {
        if (!this.h || d()) {
            return;
        }
        c70 c70Var = new c70();
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            long jKeyAt = this.c.keyAt(i2);
            if (!containsItem(jKeyAt)) {
                c70Var.add(Long.valueOf(jKeyAt));
                this.e.remove(jKeyAt);
            }
        }
        if (!this.g) {
            this.h = false;
            for (int i3 = 0; i3 < this.c.size(); i3++) {
                long jKeyAt2 = this.c.keyAt(i3);
                if (!isFragmentViewBound(jKeyAt2)) {
                    c70Var.add(Long.valueOf(jKeyAt2));
                }
            }
        }
        Iterator<E> it = c70Var.iterator();
        while (it.hasNext()) {
            removeFragment(((Long) it.next()).longValue());
        }
    }

    public void c(@kya vi6 vi6Var) {
        Fragment fragment = this.c.get(vi6Var.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutB = vi6Var.b();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            scheduleViewAttach(fragment, frameLayoutB);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutB) {
                a(view, frameLayoutB);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            a(view, frameLayoutB);
            return;
        }
        if (d()) {
            if (this.b.isDestroyed()) {
                return;
            }
            this.a.addObserver(new b(vi6Var));
            return;
        }
        scheduleViewAttach(fragment, frameLayoutB);
        this.b.beginTransaction().add(fragment, "f" + vi6Var.getItemId()).setMaxLifecycle(fragment, j.b.STARTED).commitNow();
        this.f.c(false);
    }

    public boolean containsItem(long j2) {
        return j2 >= 0 && j2 < ((long) getItemCount());
    }

    @kya
    public abstract Fragment createFragment(int i2);

    public boolean d() {
        return this.b.isStateSaved();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @em1
    public void onAttachedToRecyclerView(@kya RecyclerView recyclerView) {
        fqc.checkArgument(this.f == null);
        g gVar = new g();
        this.f = gVar;
        gVar.a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @em1
    public void onDetachedFromRecyclerView(@kya RecyclerView recyclerView) {
        this.f.b(recyclerView);
        this.f = null;
    }

    @Override // defpackage.vff
    public final void restoreState(@kya Parcelable parcelable) {
        if (!this.d.isEmpty() || !this.c.isEmpty()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (isValidKey(str, i)) {
                this.c.put(parseIdFromKey(str, i), this.b.getFragment(bundle, str));
            } else {
                if (!isValidKey(str, j)) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long idFromKey = parseIdFromKey(str, j);
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (containsItem(idFromKey)) {
                    this.d.put(idFromKey, savedState);
                }
            }
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.h = true;
        this.g = true;
        b();
        scheduleGracePeriodEnd();
    }

    @Override // defpackage.vff
    @kya
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.c.size() + this.d.size());
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            long jKeyAt = this.c.keyAt(i2);
            Fragment fragment = this.c.get(jKeyAt);
            if (fragment != null && fragment.isAdded()) {
                this.b.putFragment(bundle, createKey(i, jKeyAt), fragment);
            }
        }
        for (int i3 = 0; i3 < this.d.size(); i3++) {
            long jKeyAt2 = this.d.keyAt(i3);
            if (containsItem(jKeyAt2)) {
                bundle.putParcelable(createKey(j, jKeyAt2), this.d.get(jKeyAt2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public si6(@kya Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@kya vi6 vi6Var, int i2) {
        long itemId = vi6Var.getItemId();
        int id = vi6Var.b().getId();
        Long lItemForViewHolder = itemForViewHolder(id);
        if (lItemForViewHolder != null && lItemForViewHolder.longValue() != itemId) {
            removeFragment(lItemForViewHolder.longValue());
            this.e.remove(lItemForViewHolder.longValue());
        }
        this.e.put(itemId, Integer.valueOf(id));
        ensureFragment(i2);
        FrameLayout frameLayoutB = vi6Var.b();
        if (vfh.isAttachedToWindow(frameLayoutB)) {
            if (frameLayoutB.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayoutB.addOnLayoutChangeListener(new a(frameLayoutB, vi6Var));
        }
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public final vi6 onCreateViewHolder(@kya ViewGroup viewGroup, int i2) {
        return vi6.a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(@kya vi6 vi6Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(@kya vi6 vi6Var) {
        c(vi6Var);
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@kya vi6 vi6Var) {
        Long lItemForViewHolder = itemForViewHolder(vi6Var.b().getId());
        if (lItemForViewHolder != null) {
            removeFragment(lItemForViewHolder.longValue());
            this.e.remove(lItemForViewHolder.longValue());
        }
    }

    public si6(@kya FragmentManager fragmentManager, @kya j jVar) {
        this.c = new q89<>();
        this.d = new q89<>();
        this.e = new q89<>();
        this.g = false;
        this.h = false;
        this.b = fragmentManager;
        this.a = jVar;
        super.setHasStableIds(true);
    }
}
