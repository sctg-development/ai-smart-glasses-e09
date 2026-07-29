package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.eyevue.common.widget.toolbar.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public final class jb implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final ToolBar c;

    private jb(@kya LinearLayout rootView, @kya RecyclerView rvSelectLanguage, @kya ToolBar titleBar) {
        this.a = rootView;
        this.b = rvSelectLanguage;
        this.c = titleBar;
    }

    @kya
    public static jb bind(@kya View rootView) {
        int i = R.id.rv_select_language;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.title_bar;
            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
            if (toolBar != null) {
                return new jb((LinearLayout) rootView, recyclerView, toolBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static jb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static jb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_language, parent, false);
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
