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
public final class c38 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final LinearLayout m;

    private c38(@kya RelativeLayout rootView, @kya ImageView imgLoadPoint, @kya ImageView imgVoice, @kya ImageView imgVoiceBtn, @kya LinearLayout itemBottom, @kya LinearLayout itemOne, @kya LinearLayout itemTwo, @kya ImageView ivSelect, @kya TextView time, @kya TextView tvName) {
        this.a = rootView;
        this.b = imgLoadPoint;
        this.c = imgVoice;
        this.d = imgVoiceBtn;
        this.e = itemBottom;
        this.f = itemOne;
        this.m = itemTwo;
        this.C = ivSelect;
        this.F = time;
        this.H = tvName;
    }

    @kya
    public static c38 bind(@kya View rootView) {
        int i = R.id.img_load_point;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.img_voice;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.img_voice_btn;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.item_bottom;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.item_one;
                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.item_two;
                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout3 != null) {
                                i = R.id.iv_select;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.time;
                                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tv_name;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            return new c38((RelativeLayout) rootView, imageView, imageView2, imageView3, linearLayout, linearLayout2, linearLayout3, imageView4, textView, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static c38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static c38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_chat_user_content, parent, false);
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
