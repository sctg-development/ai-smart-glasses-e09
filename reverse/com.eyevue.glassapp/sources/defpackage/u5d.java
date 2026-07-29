package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import defpackage.fgh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u5d<T, DB extends fgh> extends lp0<T, a<DB>> {

    public static final class a<DB extends fgh> extends BaseViewHolder {

        @dza
        public final DB a;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@dza DB db) {
            t08.checkParameterIsNotNull(db, "dataBinding");
            View root = db.getRoot();
            t08.checkExpressionValueIsNotNull(root, "dataBinding.root");
            super(root);
            this.a = db;
        }

        @dza
        public final DB getDataBinding() {
            return this.a;
        }
    }

    @dza
    public abstract DB onCreateDataBinding(@dza LayoutInflater layoutInflater, @dza ViewGroup viewGroup, int i);

    @Override // defpackage.lp0
    @dza
    public a<DB> onCreateViewHolder(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        t08.checkExpressionValueIsNotNull(layoutInflaterFrom, "LayoutInflater.from(parent.context)");
        return new a<>(onCreateDataBinding(layoutInflaterFrom, viewGroup, i));
    }
}
