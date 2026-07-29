package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public interface nmb {
    public static final int a = 0;
    public static final int b = 4;
    public static final int c = 1;
    public static final int d = 8;
    public static final int e = 2;

    int onDragFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

    int onSwipeFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);
}
