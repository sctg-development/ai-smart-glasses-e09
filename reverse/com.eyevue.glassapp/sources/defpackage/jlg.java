package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class jlg implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private jlg(@kya LinearLayout rootView, @kya LinearLayout llLanguage, @kya TextView tvCurrentLanguage, @kya TextView tvSourceLanguage, @kya TextView tvSourceText, @kya TextView tvTransLanguage, @kya TextView tvTransText) {
        this.a = rootView;
        this.b = llLanguage;
        this.c = tvCurrentLanguage;
        this.d = tvSourceLanguage;
        this.e = tvSourceText;
        this.f = tvTransLanguage;
        this.m = tvTransText;
    }

    @kya
    public static jlg bind(@kya View rootView) {
        int i = R.id.ll_language;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.tv_current_language;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_source_language;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_source_text;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_trans_language;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_trans_text;
                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new jlg((LinearLayout) rootView, linearLayout, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static jlg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static jlg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_machine_record_detail_item, parent, false);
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
