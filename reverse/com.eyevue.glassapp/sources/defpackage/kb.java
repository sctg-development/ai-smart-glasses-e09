package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class kb implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final RecyclerView d;

    @kya
    public final TextView e;

    private kb(@kya ConstraintLayout rootView, @kya ImageView ivBack, @kya LinearLayout llTitle, @kya RecyclerView rvLanguage, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = ivBack;
        this.c = llTitle;
        this.d = rvLanguage;
        this.e = tvTitle;
    }

    @kya
    public static kb bind(@kya View rootView) {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_title;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.rv_language;
                RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.tv_title;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new kb((ConstraintLayout) rootView, imageView, linearLayout, recyclerView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static kb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static kb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_language_download, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
