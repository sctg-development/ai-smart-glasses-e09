package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class k34 implements qfh {

    @kya
    public final CardView a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private k34(@kya CardView rootView, @kya LinearLayout dialogInputTextContainerLayout, @kya LinearLayout dialogInputTextEditLayout, @kya LinearLayout dialogInputTextMainLayout, @kya TextView dialogInputTextTipTv, @kya TextView dialogInputTextTitleTv) {
        this.a = rootView;
        this.b = dialogInputTextContainerLayout;
        this.c = dialogInputTextEditLayout;
        this.d = dialogInputTextMainLayout;
        this.e = dialogInputTextTipTv;
        this.f = dialogInputTextTitleTv;
    }

    @kya
    public static k34 bind(@kya View rootView) {
        int i = R.id.dialog_input_text_container_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_input_text_edit_layout;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.dialog_input_text_main_layout;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.dialog_input_text_tip_tv;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.dialog_input_text_title_tv;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new k34((CardView) rootView, linearLayout, linearLayout2, linearLayout3, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static k34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static k34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_bluetooth_permission, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public CardView getRoot() {
        return this.a;
    }
}
