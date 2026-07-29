package defpackage;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class erh<T> extends RecyclerView.Adapter<frh> {
    public static final int d = -234234;
    public static final int e = -23674632;
    public int a = 120;
    public int b = 2;
    public edd<T> c;

    public final int a(int position) {
        if (position < this.b) {
            return 0;
        }
        int iD = d();
        int i = this.b;
        return position >= iD + i ? d() - 1 : position - i;
    }

    public int b() {
        return this.a;
    }

    public abstract int c(T t);

    public abstract int d();

    public abstract T e(int position);

    public abstract void f(@kya frh holder, int position, T t);

    public abstract frh g(@kya ViewGroup parent, int viewType);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final int getItemCount() {
        return d() + (this.b * 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final int getItemViewType(int position) {
        if (position < this.b) {
            return d;
        }
        return position > (getItemCount() + (-1)) - this.b ? e : getWheelItemViewType(position - 1);
    }

    public edd<T> getPicker() {
        return this.c;
    }

    public int getWheelItemViewType(int position) {
        return 0;
    }

    public abstract void h(RecyclerView.ViewHolder holder, float progress);

    public abstract void i(RecyclerView.ViewHolder holder, int position, T t);

    public void j(edd<T> picker, int itemHeight, int itemMaxShowSize) {
        this.a = itemHeight;
        this.b = (itemMaxShowSize - 1) / 2;
        this.c = picker;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final void onBindViewHolder(@kya frh viewHolder, int position) {
        if (getItemViewType(position) == -23674632 || getItemViewType(position) == -234234) {
            return;
        }
        int iA = a(position);
        f(viewHolder, iA, e(iA));
        this.c.f(viewHolder.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    @Deprecated
    public final frh onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        if (viewType == -234234) {
            return new frh(new LinearLayout(parent.getContext())).a(this.a);
        }
        return viewType == -23674632 ? new frh(new LinearLayout(parent.getContext())).a(this.a) : g(parent, viewType).a(this.a);
    }
}
