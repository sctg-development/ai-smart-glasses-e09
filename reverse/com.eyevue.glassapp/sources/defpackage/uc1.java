package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class uc1<T> implements t54<T> {
    public final ListUpdateCallback a;
    public Executor b;
    public final Executor c;
    public final List<mv8<T>> d;
    public int e;
    public final nr0<T, ?> f;
    public final vc1<T> g;

    public static final class a implements Executor {

        @dza
        public final Handler a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@dza Runnable runnable) {
            t08.checkParameterIsNotNull(runnable, "command");
            this.a.post(runnable);
        }

        @dza
        public final Handler getMHandler() {
            return this.a;
        }
    }

    public static final class b implements Runnable {
        public final /* synthetic */ List b;
        public final /* synthetic */ List c;
        public final /* synthetic */ int d;
        public final /* synthetic */ Runnable e;

        public static final class a implements Runnable {
            public final /* synthetic */ DiffUtil.DiffResult b;

            public a(DiffUtil.DiffResult diffResult) {
                this.b = diffResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = uc1.this.e;
                b bVar = b.this;
                if (i == bVar.d) {
                    uc1.this.latchList(bVar.c, this.b, bVar.e);
                }
            }
        }

        /* JADX INFO: renamed from: uc1$b$b, reason: collision with other inner class name */
        public static final class C0710b extends DiffUtil.Callback {
            public C0710b() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int i, int i2) {
                Object obj = b.this.b.get(i);
                Object obj2 = b.this.c.get(i2);
                if (obj != null && obj2 != null) {
                    return uc1.this.g.getDiffCallback().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int i, int i2) {
                Object obj = b.this.b.get(i);
                Object obj2 = b.this.c.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return uc1.this.g.getDiffCallback().areItemsTheSame(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            @k1b
            public Object getChangePayload(int i, int i2) {
                Object obj = b.this.b.get(i);
                Object obj2 = b.this.c.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return uc1.this.g.getDiffCallback().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return b.this.c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return b.this.b.size();
            }
        }

        public b(List list, List list2, int i, Runnable runnable) {
            this.b = list;
            this.c = list2;
            this.d = i;
            this.e = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C0710b());
            t08.checkExpressionValueIsNotNull(diffResultCalculateDiff, "DiffUtil.calculateDiff(o…         }\n            })");
            uc1.this.b.execute(new a(diffResultCalculateDiff));
        }
    }

    public uc1(@dza nr0<T, ?> nr0Var, @dza vc1<T> vc1Var) {
        t08.checkParameterIsNotNull(nr0Var, "adapter");
        t08.checkParameterIsNotNull(vc1Var, "config");
        this.f = nr0Var;
        this.g = vc1Var;
        this.a = new wc1(nr0Var);
        Executor aVar = new a();
        this.c = aVar;
        Executor mainThreadExecutor = vc1Var.getMainThreadExecutor();
        this.b = mainThreadExecutor != null ? mainThreadExecutor : aVar;
        this.d = new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void latchList(List<T> list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List<? extends T> data = this.f.getData();
        this.f.setData$com_github_CymChad_brvah(list);
        diffResult.dispatchUpdatesTo(this.a);
        onCurrentListChanged(data, runnable);
    }

    private final void onCurrentListChanged(List<? extends T> list, Runnable runnable) {
        Iterator<mv8<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onCurrentListChanged(list, this.f.getData());
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void submitList$default(uc1 uc1Var, List list, Runnable runnable, int i, Object obj) {
        if ((i & 2) != 0) {
            runnable = null;
        }
        uc1Var.submitList(list, runnable);
    }

    public final void addData(int i, T t) {
        List<? extends T> data = this.f.getData();
        this.f.getData().add(i, t);
        this.a.onInserted(i, 1);
        onCurrentListChanged(data, null);
    }

    public final void addList(@k1b List<? extends T> list) {
        if (list == null) {
            return;
        }
        List<? extends T> data = this.f.getData();
        this.f.getData().addAll(list);
        this.a.onInserted(data.size(), list.size());
        onCurrentListChanged(data, null);
    }

    @Override // defpackage.t54
    public void addListListener(@dza mv8<T> mv8Var) {
        t08.checkParameterIsNotNull(mv8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d.add(mv8Var);
    }

    public final void changeData(int i, T t, @k1b T t2) {
        List<? extends T> data = this.f.getData();
        this.f.getData().set(i, t);
        this.a.onChanged(i, 1, t2);
        onCurrentListChanged(data, null);
    }

    public final void clearAllListListener() {
        this.d.clear();
    }

    public final void remove(T t) {
        List<? extends T> data = this.f.getData();
        int iIndexOf = this.f.getData().indexOf(t);
        if (iIndexOf == -1) {
            return;
        }
        this.f.getData().remove(iIndexOf);
        this.a.onRemoved(iIndexOf, 1);
        onCurrentListChanged(data, null);
    }

    public final void removeAt(int i) {
        List<? extends T> data = this.f.getData();
        this.f.getData().remove(i);
        this.a.onRemoved(i, 1);
        onCurrentListChanged(data, null);
    }

    public final void removeListListener(@dza mv8<T> mv8Var) {
        t08.checkParameterIsNotNull(mv8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d.remove(mv8Var);
    }

    @gb8
    public final void submitList(@k1b List<T> list) {
        submitList$default(this, list, null, 2, null);
    }

    @gb8
    public final void submitList(@k1b List<T> list, @k1b Runnable runnable) {
        int i = this.e + 1;
        this.e = i;
        if (list == this.f.getData()) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<? extends T> data = this.f.getData();
        if (list == null) {
            int size = this.f.getData().size();
            this.f.setData$com_github_CymChad_brvah(new ArrayList());
            this.a.onRemoved(0, size);
            onCurrentListChanged(data, runnable);
            return;
        }
        if (!this.f.getData().isEmpty()) {
            this.g.getBackgroundThreadExecutor().execute(new b(data, list, i, runnable));
            return;
        }
        this.f.setData$com_github_CymChad_brvah(list);
        this.a.onInserted(0, list.size());
        onCurrentListChanged(data, runnable);
    }

    public final void addData(T t) {
        List<? extends T> data = this.f.getData();
        this.f.getData().add(t);
        this.a.onInserted(data.size(), 1);
        onCurrentListChanged(data, null);
    }
}
