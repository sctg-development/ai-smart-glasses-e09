package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ta implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final EditText b;

    @kya
    public final RecyclerView c;

    @kya
    public final ToolBar d;

    @kya
    public final TextView e;

    private ta(@kya LinearLayout rootView, @kya EditText searchEdit, @kya RecyclerView selectTransRc, @kya ToolBar titleBar, @kya TextView tvNum) {
        this.a = rootView;
        this.b = searchEdit;
        this.c = selectTransRc;
        this.d = titleBar;
        this.e = tvNum;
    }

    @kya
    public static ta bind(@kya View rootView) {
        int i = R.id.search_edit;
        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
        if (editText != null) {
            i = R.id.select_trans_rc;
            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    i = R.id.tv_num;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new ta((LinearLayout) rootView, editText, recyclerView, toolBar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ta inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ta inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_select_tarns_language, parent, false);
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
