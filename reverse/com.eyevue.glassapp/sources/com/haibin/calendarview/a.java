package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> extends RecyclerView.Adapter {
    public LayoutInflater a;
    public c c;
    public Context e;
    public List<T> b = new ArrayList();
    public b d = new C0266a();

    /* JADX INFO: renamed from: com.haibin.calendarview.a$a, reason: collision with other inner class name */
    public class C0266a extends b {
        public C0266a() {
        }

        @Override // com.haibin.calendarview.a.b
        public void onClick(int i, long j) {
            if (a.this.c != null) {
                a.this.c.onItemClick(i, j);
            }
        }
    }

    public static abstract class b implements View.OnClickListener {
        public abstract void onClick(int i, long j);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) view.getTag();
            onClick(viewHolder.getAdapterPosition(), viewHolder.getItemId());
        }
    }

    public interface c {
        void onItemClick(int i, long j);
    }

    public a(Context context) {
        this.e = context;
        this.a = LayoutInflater.from(context);
    }

    public void b(List<T> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.b.addAll(list);
        notifyItemRangeInserted(this.b.size(), list.size());
    }

    public final void c(T t) {
        if (t != null) {
            this.b.add(t);
            notifyItemChanged(this.b.size());
        }
    }

    public final List<T> d() {
        return this.b;
    }

    public abstract void e(RecyclerView.ViewHolder viewHolder, T t, int i);

    public abstract RecyclerView.ViewHolder f(ViewGroup viewGroup, int i);

    public final T getItem(int i) {
        if (i < 0 || i >= this.b.size()) {
            return null;
        }
        return this.b.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        e(viewHolder, this.b.get(i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolderF = f(viewGroup, i);
        if (viewHolderF != null) {
            viewHolderF.itemView.setTag(viewHolderF);
            viewHolderF.itemView.setOnClickListener(this.d);
        }
        return viewHolderF;
    }

    public void setOnItemClickListener(c cVar) {
        this.c = cVar;
    }
}
