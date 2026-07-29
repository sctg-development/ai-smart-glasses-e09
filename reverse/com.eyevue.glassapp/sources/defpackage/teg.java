package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class teg implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final View e;

    private teg(@kya LinearLayout rootView, @kya ImageView ivBack, @kya RelativeLayout llContent, @kya TextView tvTitle, @kya View viewLine) {
        this.a = rootView;
        this.b = ivBack;
        this.c = llContent;
        this.d = tvTitle;
        this.e = viewLine;
    }

    @kya
    public static teg bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_content;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                    return new teg((LinearLayout) rootView, imageView, relativeLayout, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static teg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static teg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.toolbar_layout_voice_note, parent, false);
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
