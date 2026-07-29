package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class d34 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ProgressBar b;

    @kya
    public final TextView c;

    private d34(@kya RelativeLayout rootView, @kya ProgressBar progressbarLoading, @kya TextView tvTips) {
        this.a = rootView;
        this.b = progressbarLoading;
        this.c = tvTips;
    }

    @kya
    public static d34 bind(@kya View rootView) {
        int i = R.id.progressbar_loading;
        ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
        if (progressBar != null) {
            i = R.id.tv_tips;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                return new d34((RelativeLayout) rootView, progressBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static d34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static d34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_ai_voice_note_custom_loading, parent, false);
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
