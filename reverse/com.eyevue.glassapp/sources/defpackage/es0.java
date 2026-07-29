package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import defpackage.abe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class es0<T extends abe, VH extends BaseViewHolder> extends gq0<T, VH> {
    public final int I;

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public es0(@zj8 int i) {
        this(i, null, 2, 0 == true ? 1 : 0);
    }

    @Override // defpackage.nr0
    public boolean j(int i) {
        return super.j(i) || i == -99;
    }

    public abstract void t(@dza VH vh, @dza T t);

    public void u(@dza VH vh, @dza T t, @dza List<Object> list) {
        t08.checkParameterIsNotNull(vh, "helper");
        t08.checkParameterIsNotNull(t, "item");
        t08.checkParameterIsNotNull(list, "payloads");
    }

    public final void v(@zj8 int i) {
        s(-100, i);
    }

    public /* synthetic */ es0(int i, List list, int i2, oo3 oo3Var) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    @Override // defpackage.nr0, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((BaseViewHolder) viewHolder, i, (List<Object>) list);
    }

    @gb8
    public es0(@zj8 int i, @k1b List<T> list) {
        super(list);
        this.I = i;
        s(-99, i);
    }

    @Override // defpackage.nr0, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@dza VH vh, int i) {
        t08.checkParameterIsNotNull(vh, "holder");
        if (vh.getItemViewType() == -99) {
            t(vh, getItem(i - getHeaderLayoutCount()));
        } else {
            super.onBindViewHolder((BaseViewHolder) vh, i);
        }
    }

    public es0(@zj8 int i, @zj8 int i2, @k1b List<T> list) {
        this(i, list);
        v(i2);
    }

    @Override // defpackage.nr0
    public void onBindViewHolder(@dza VH vh, int i, @dza List<Object> list) {
        t08.checkParameterIsNotNull(vh, "holder");
        t08.checkParameterIsNotNull(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder((BaseViewHolder) vh, i);
        } else if (vh.getItemViewType() == -99) {
            u(vh, getItem(i - getHeaderLayoutCount()), list);
        } else {
            super.onBindViewHolder((BaseViewHolder) vh, i, list);
        }
    }

    public /* synthetic */ es0(int i, int i2, List list, int i3, oo3 oo3Var) {
        this(i, i2, (i3 & 4) != 0 ? null : list);
    }
}
