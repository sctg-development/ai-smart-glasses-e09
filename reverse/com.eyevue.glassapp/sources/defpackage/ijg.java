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
public final class ijg implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final RelativeLayout M;

    @kya
    public final TextView N;

    @kya
    public final View Q;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final LinearLayout f;

    @kya
    public final ImageView m;

    private ijg(@kya RelativeLayout rootView, @kya TextView earTransValue, @kya TextView earValue, @kya ImageView imgEar, @kya ImageView imgPolygon, @kya LinearLayout itemEar, @kya ImageView ivSelect, @kya LinearLayout layoutTest, @kya ImageView receiveImgVoice, @kya ImageView receiveImgVoiceBtn, @kya LinearLayout receiveItemBottom, @kya RelativeLayout rootLayout, @kya TextView translateText, @kya View viewLine) {
        this.a = rootView;
        this.b = earTransValue;
        this.c = earValue;
        this.d = imgEar;
        this.e = imgPolygon;
        this.f = itemEar;
        this.m = ivSelect;
        this.C = layoutTest;
        this.F = receiveImgVoice;
        this.H = receiveImgVoiceBtn;
        this.L = receiveItemBottom;
        this.M = rootLayout;
        this.N = translateText;
        this.Q = viewLine;
    }

    @kya
    public static ijg bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.ear_trans_value;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.ear_value;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.img_ear;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.img_polygon;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.item_ear;
                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.iv_select;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.layout_test;
                                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.receive_img_voice;
                                    ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView4 != null) {
                                        i = R.id.receive_img_voice_btn;
                                        ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView5 != null) {
                                            i = R.id.receive_item_bottom;
                                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout3 != null) {
                                                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                                i = R.id.translate_text;
                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                                    return new ijg(relativeLayout, textView, textView2, imageView, imageView2, linearLayout, imageView3, linearLayout2, imageView4, imageView5, linearLayout3, relativeLayout, textView3, viewFindChildViewById);
                                                }
                                            }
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
    public static ijg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ijg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_freely_item_right, parent, false);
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
