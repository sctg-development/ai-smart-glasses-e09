package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.eyevue.common.widget.LoadingView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class wa implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final LoadingView b;

    @kya
    public final ProgressBar c;

    @kya
    public final ToolBar d;

    @kya
    public final FrameLayout e;

    private wa(@kya RelativeLayout rootView, @kya LoadingView loadingView, @kya ProgressBar progressBar, @kya ToolBar titleBar, @kya FrameLayout webViewContainer) {
        this.a = rootView;
        this.b = loadingView;
        this.c = progressBar;
        this.d = titleBar;
        this.e = webViewContainer;
    }

    @kya
    public static wa bind(@kya View rootView) {
        int i = R.id.loadingView;
        LoadingView loadingView = (LoadingView) sfh.findChildViewById(rootView, i);
        if (loadingView != null) {
            i = R.id.progress_bar;
            ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
            if (progressBar != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    i = R.id.webViewContainer;
                    FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        return new wa((RelativeLayout) rootView, loadingView, progressBar, toolBar, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static wa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static wa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_statement, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
