package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class d54 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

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

    private d54(@kya LinearLayout rootView, @kya ImageView ivBar, @kya TextView tvCancel, @kya TextView tvDelete, @kya TextView tvRename, @kya TextView tvShareAudio, @kya TextView tvShareText) {
        this.a = rootView;
        this.b = ivBar;
        this.c = tvCancel;
        this.d = tvDelete;
        this.e = tvRename;
        this.f = tvShareAudio;
        this.m = tvShareText;
    }

    @kya
    public static d54 bind(@kya View rootView) {
        int i = R.id.iv_bar;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tv_cancel;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_delete;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_rename;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_share_audio;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_share_text;
                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new d54((LinearLayout) rootView, imageView, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static d54 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static d54 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_record_share, parent, false);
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
