package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ujg implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final LinearLayout F;

    @kya
    public final RelativeLayout H;

    @kya
    public final TextView L;

    @kya
    public final View M;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final ImageView d;

    @kya
    public final LinearLayout e;

    @kya
    public final ImageView f;

    @kya
    public final ImageView m;

    private ujg(@kya RelativeLayout rootView, @kya TextView earTransValue, @kya TextView earValue, @kya ImageView imgPolygon, @kya LinearLayout itemEar, @kya ImageView ivSelect, @kya ImageView receiveImgVoice, @kya ImageView receiveImgVoiceBtn, @kya LinearLayout receiveItemBottom, @kya RelativeLayout rootLayout, @kya TextView translateText, @kya View viewLine) {
        this.a = rootView;
        this.b = earTransValue;
        this.c = earValue;
        this.d = imgPolygon;
        this.e = itemEar;
        this.f = ivSelect;
        this.m = receiveImgVoice;
        this.C = receiveImgVoiceBtn;
        this.F = receiveItemBottom;
        this.H = rootLayout;
        this.L = translateText;
        this.M = viewLine;
    }

    @kya
    public static ujg bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.ear_trans_value;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.ear_value;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.img_polygon;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.item_ear;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.iv_select;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.receive_img_voice;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.receive_img_voice_btn;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.receive_item_bottom;
                                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout2 != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                        i = R.id.translate_text;
                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                            return new ujg(relativeLayout, textView, textView2, imageView, linearLayout, imageView2, imageView3, imageView4, linearLayout2, relativeLayout, textView3, viewFindChildViewById);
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
    public static ujg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ujg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_item_facetoface_right, parent, false);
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
