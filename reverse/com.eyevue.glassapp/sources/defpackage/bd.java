package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.eyevue.common.widget.toolbar.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public final class bd implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final RecyclerView c;

    @kya
    public final ToolBar d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private bd(@kya LinearLayout rootView, @kya LinearLayout noNetLayout, @kya RecyclerView rvProblemType, @kya ToolBar titleBar, @kya TextView tvAgain, @kya TextView tvNoNetHint) {
        this.a = rootView;
        this.b = noNetLayout;
        this.c = rvProblemType;
        this.d = titleBar;
        this.e = tvAgain;
        this.f = tvNoNetHint;
    }

    @kya
    public static bd bind(@kya View rootView) {
        int i = R.id.no_net_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.rv_problem_type;
            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    i = R.id.tv_again;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_no_net_hint;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new bd((LinearLayout) rootView, linearLayout, recyclerView, toolBar, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static bd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static bd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_select_feedback_type, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
