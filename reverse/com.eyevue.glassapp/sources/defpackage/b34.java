package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class b34 implements qfh {

    @kya
    public final ProgressBar C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final RelativeLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final View e;

    @kya
    public final View f;

    @kya
    public final LinearLayout m;

    private b34(@kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya RelativeLayout relativeLayout, @kya LinearLayout linearLayout3, @kya View view, @kya View view2, @kya LinearLayout linearLayout4, @kya ProgressBar progressBar, @kya TextView textView, @kya TextView textView2, @kya TextView textView3, @kya TextView textView4) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = relativeLayout;
        this.d = linearLayout3;
        this.e = view;
        this.f = view2;
        this.m = linearLayout4;
        this.C = progressBar;
        this.F = textView;
        this.H = textView2;
        this.L = textView3;
        this.M = textView4;
    }

    @kya
    public static b34 bind(@kya View view) {
        View viewFindViewById;
        View viewFindViewById2;
        int i = R.id.content_parent;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.dialog_content_container;
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
            if (relativeLayout != null) {
                i = R.id.dialog_notify_ll;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null && (viewFindViewById = view.findViewById((i = R.id.divider_id))) != null && (viewFindViewById2 = view.findViewById((i = R.id.line_id))) != null) {
                    i = R.id.ll_dialog_container;
                    LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                    if (linearLayout3 != null) {
                        i = R.id.progressBar;
                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                        if (progressBar != null) {
                            i = R.id.tv_content;
                            TextView textView = (TextView) view.findViewById(i);
                            if (textView != null) {
                                i = R.id.tv_left;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    i = R.id.tv_right;
                                    TextView textView3 = (TextView) view.findViewById(i);
                                    if (textView3 != null) {
                                        i = R.id.tv_title;
                                        TextView textView4 = (TextView) view.findViewById(i);
                                        if (textView4 != null) {
                                            return new b34((LinearLayout) view, linearLayout, relativeLayout, linearLayout2, viewFindViewById, viewFindViewById2, linearLayout3, progressBar, textView, textView2, textView3, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static b34 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static b34 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ai_voice_note_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
