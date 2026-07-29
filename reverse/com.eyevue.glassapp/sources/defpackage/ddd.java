package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.eyevue.common.R;
import com.eyevue.common.widget.loadmore.BaseRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class ddd implements qfh {

    @kya
    public final BaseRecyclerView a;

    @kya
    public final BaseRecyclerView b;

    private ddd(@kya BaseRecyclerView rootView, @kya BaseRecyclerView recyclerView) {
        this.a = rootView;
        this.b = recyclerView;
    }

    @kya
    public static ddd bind(@kya View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        BaseRecyclerView baseRecyclerView = (BaseRecyclerView) rootView;
        return new ddd(baseRecyclerView, baseRecyclerView);
    }

    @kya
    public static ddd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ddd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.recycler, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public BaseRecyclerView getRoot() {
        return this.a;
    }
}
