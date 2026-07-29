package defpackage;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zo0<T, VH extends BaseViewHolder> extends nr0<T, VH> {
    public hq0<T> H;

    /* JADX WARN: Multi-variable type inference failed */
    public zo0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @k1b
    public final hq0<T> getMultiTypeDelegate() {
        return this.H;
    }

    @Override // defpackage.nr0
    public int i(int i) {
        hq0<T> multiTypeDelegate = getMultiTypeDelegate();
        if (multiTypeDelegate != null) {
            return multiTypeDelegate.getItemType(getData(), i);
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!");
    }

    @Override // defpackage.nr0
    @dza
    public VH k(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        hq0<T> multiTypeDelegate = getMultiTypeDelegate();
        if (multiTypeDelegate != null) {
            return f(viewGroup, multiTypeDelegate.getLayoutId(i));
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!");
    }

    public final void setMultiTypeDelegate(@dza hq0<T> hq0Var) {
        t08.checkParameterIsNotNull(hq0Var, "multiTypeDelegate");
        this.H = hq0Var;
    }

    public /* synthetic */ zo0(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : list);
    }

    public zo0(@k1b List<T> list) {
        super(0, list);
    }
}
