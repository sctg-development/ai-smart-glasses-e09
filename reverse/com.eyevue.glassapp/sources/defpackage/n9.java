package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;
import com.watchfun.transcommon.widget.BottomEditView;

/* JADX INFO: loaded from: classes4.dex */
public final class n9 implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final ImageView L;

    @kya
    public final ImageView M;

    @kya
    public final ImageView N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final RelativeLayout X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final TextView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final BottomEditView c;

    @kya
    public final TextView d;

    @kya
    public final LinearLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final LinearLayout i1;

    @kya
    public final LinearLayout m;

    private n9(@kya RelativeLayout rootView, @kya RecyclerView aiDemoRc, @kya BottomEditView bottomEditView, @kya TextView btnFromTrans, @kya LinearLayout btnStart, @kya TextView btnToTrans, @kya LinearLayout contentRoot, @kya LinearLayout emptyView, @kya ImageView imageViews, @kya ImageView imgExchange, @kya ImageView imgTransView, @kya ImageView imgVoice, @kya ImageView ivBackBtn, @kya RelativeLayout rlBottom, @kya RelativeLayout title, @kya RelativeLayout titleLayout, @kya TextView tvTip, @kya TextView tvTitle, @kya TextView txtVoiceValue, @kya LinearLayout voiceView) {
        this.a = rootView;
        this.b = aiDemoRc;
        this.c = bottomEditView;
        this.d = btnFromTrans;
        this.e = btnStart;
        this.f = btnToTrans;
        this.m = contentRoot;
        this.C = emptyView;
        this.F = imageViews;
        this.H = imgExchange;
        this.L = imgTransView;
        this.M = imgVoice;
        this.N = ivBackBtn;
        this.Q = rlBottom;
        this.X = title;
        this.Y = titleLayout;
        this.Z = tvTip;
        this.g1 = tvTitle;
        this.h1 = txtVoiceValue;
        this.i1 = voiceView;
    }

    @kya
    public static n9 bind(@kya View rootView) {
        int i = R.id.ai_demo_rc;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.bottomEditView;
            BottomEditView bottomEditView = (BottomEditView) sfh.findChildViewById(rootView, i);
            if (bottomEditView != null) {
                i = R.id.btn_from_trans;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.btn_start;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.btn_to_trans;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.content_root;
                            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.empty_view;
                                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout3 != null) {
                                    i = R.id.imageViews;
                                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView != null) {
                                        i = R.id.img_exchange;
                                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView2 != null) {
                                            i = R.id.img_trans_view;
                                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView3 != null) {
                                                i = R.id.img_voice;
                                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView4 != null) {
                                                    i = R.id.iv_back_btn;
                                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView5 != null) {
                                                        i = R.id.rl_bottom;
                                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout != null) {
                                                            i = R.id.title;
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout2 != null) {
                                                                i = R.id.title_layout;
                                                                RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                if (relativeLayout3 != null) {
                                                                    i = R.id.tv_tip;
                                                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tv_title;
                                                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.txt_voice_value;
                                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.voice_view;
                                                                                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                if (linearLayout4 != null) {
                                                                                    return new n9((RelativeLayout) rootView, recyclerView, bottomEditView, textView, linearLayout, textView2, linearLayout2, linearLayout3, imageView, imageView2, imageView3, imageView4, imageView5, relativeLayout, relativeLayout2, relativeLayout3, textView3, textView4, textView5, linearLayout4);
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
    public static n9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static n9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_chat_freedom, parent, false);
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
