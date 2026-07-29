package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import defpackage.qfh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w5d<T, VB extends qfh> extends lp0<T, a<VB>> {

    public static final class a<VB extends qfh> extends BaseViewHolder {

        @dza
        public final VB a;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@dza VB vb) {
            t08.checkParameterIsNotNull(vb, "viewBinding");
            View root = vb.getRoot();
            t08.checkExpressionValueIsNotNull(root, "viewBinding.root");
            super(root);
            this.a = vb;
        }

        @dza
        public final VB getViewBinding() {
            return this.a;
        }
    }

    @dza
    public abstract VB onCreateViewBinding(@dza LayoutInflater layoutInflater, @dza ViewGroup viewGroup, int i);

    @Override // defpackage.lp0
    @dza
    public a<VB> onCreateViewHolder(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        t08.checkExpressionValueIsNotNull(layoutInflaterFrom, "LayoutInflater.from(parent.context)");
        return new a<>(onCreateViewBinding(layoutInflaterFrom, viewGroup, i));
    }
}
