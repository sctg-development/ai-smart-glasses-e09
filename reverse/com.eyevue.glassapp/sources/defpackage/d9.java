package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class d9 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final EditText c;

    @kya
    public final RecyclerView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private d9(@kya LinearLayout rootView, @kya ImageView ivBack, @kya EditText searchEdit, @kya RecyclerView selectTransRc, @kya RelativeLayout title, @kya TextView tvNum, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = ivBack;
        this.c = searchEdit;
        this.d = selectTransRc;
        this.e = title;
        this.f = tvNum;
        this.m = tvTitle;
    }

    @kya
    public static d9 bind(@kya View rootView) {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.search_edit;
            EditText editText = (EditText) sfh.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.select_trans_rc;
                RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.title;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.tv_num;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_title;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new d9((LinearLayout) rootView, imageView, editText, recyclerView, relativeLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static d9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static d9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_ai_select_tarns, parent, false);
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
