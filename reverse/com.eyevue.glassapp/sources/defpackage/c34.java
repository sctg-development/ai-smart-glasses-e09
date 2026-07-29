package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class c34 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ProgressBar b;

    @kya
    public final TextView c;

    private c34(@kya RelativeLayout relativeLayout, @kya ProgressBar progressBar, @kya TextView textView) {
        this.a = relativeLayout;
        this.b = progressBar;
        this.c = textView;
    }

    @kya
    public static c34 bind(@kya View view) {
        int i = R.id.progressbar_loading;
        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
        if (progressBar != null) {
            i = R.id.tv_tips;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new c34((RelativeLayout) view, progressBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static c34 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static c34 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ai_voice_note_custom_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
