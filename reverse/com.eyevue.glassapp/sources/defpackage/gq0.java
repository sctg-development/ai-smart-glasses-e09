package defpackage;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import defpackage.ama;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gq0<T extends ama, VH extends BaseViewHolder> extends nr0<T, VH> {
    public final kk8 H;

    public static final class a extends ah8 implements dm6<SparseIntArray> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final SparseIntArray invoke() {
            return new SparseIntArray();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gq0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final SparseIntArray getLayouts() {
        return (SparseIntArray) this.H.getValue();
    }

    @Override // defpackage.nr0
    public int i(int i) {
        return getData().get(i).getItemType();
    }

    @Override // defpackage.nr0
    @dza
    public VH k(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        int i2 = getLayouts().get(i);
        if (i2 != 0) {
            return f(viewGroup, i2);
        }
        throw new IllegalArgumentException(("ViewType: " + i + " found layoutResId，please use addItemType() first!").toString());
    }

    public final void s(int i, @zj8 int i2) {
        getLayouts().put(i, i2);
    }

    public /* synthetic */ gq0(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : list);
    }

    public gq0(@k1b List<T> list) {
        super(0, list);
        this.H = mm8.lazy(mq8.NONE, (dm6) a.a);
    }
}
