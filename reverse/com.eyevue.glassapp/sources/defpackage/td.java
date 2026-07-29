package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class td implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final ToolBar c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    private td(@kya LinearLayout rootView, @kya RecyclerView recyclerView, @kya ToolBar toolbar, @kya TextView tvDescription, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = recyclerView;
        this.c = toolbar;
        this.d = tvDescription;
        this.e = tvTitle;
    }

    @kya
    public static td bind(@kya View rootView) {
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.toolbar;
            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
            if (toolBar != null) {
                i = R.id.tv_description;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_title;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new td((LinearLayout) rootView, recyclerView, toolBar, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static td inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static td inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_voice_assistant, parent, false);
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
