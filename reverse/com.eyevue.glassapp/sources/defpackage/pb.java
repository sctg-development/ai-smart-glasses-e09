package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class pb implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final LinearLayout e;

    private pb(@kya RelativeLayout rootView, @kya ImageView icMenu, @kya RelativeLayout llContent, @kya TextView title, @kya LinearLayout titleLayout) {
        this.a = rootView;
        this.b = icMenu;
        this.c = llContent;
        this.d = title;
        this.e = titleLayout;
    }

    @kya
    public static pb bind(@kya View rootView) {
        int i = R.id.ic_menu;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_content;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.title;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.title_layout;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        return new pb((RelativeLayout) rootView, imageView, relativeLayout, textView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static pb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static pb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_new_gudie, parent, false);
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
