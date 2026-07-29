package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.aichat.R;

/* JADX INFO: loaded from: classes5.dex */
public final class xmc implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final RecyclerView b;

    private xmc(@kya ConstraintLayout constraintLayout, @kya RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = recyclerView;
    }

    @kya
    public static xmc bind(@kya View view) {
        int i = R.id.rv_ai_model;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            return new xmc((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static xmc inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static xmc inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pop_window_ai_model, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
