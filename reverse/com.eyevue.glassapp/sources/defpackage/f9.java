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
public final class f9 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final LinearLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final LinearLayout L;

    @kya
    public final ImageView M;

    @kya
    public final ImageView N;

    @kya
    public final ImageView Q;

    @kya
    public final ImageView X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final RelativeLayout Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final BottomEditView c;

    @kya
    public final TextView d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final RelativeLayout g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final TextView j1;

    @kya
    public final LinearLayout k1;

    @kya
    public final TextView m;

    private f9(@kya RelativeLayout rootView, @kya RecyclerView aiDemoRc, @kya BottomEditView bottomEditView, @kya TextView btnEarSend, @kya ImageView btnEdit, @kya TextView btnFromTrans, @kya TextView btnPhoneVoice, @kya TextView btnToTrans, @kya LinearLayout buttomView, @kya LinearLayout contentRoot, @kya LinearLayout emptyView, @kya ImageView imgExchange, @kya ImageView imgTransView, @kya ImageView imgVoice, @kya ImageView ivBackBtn, @kya RelativeLayout rlBottom, @kya RelativeLayout title, @kya RelativeLayout titleLayout, @kya TextView tvTitle, @kya TextView txtEmptyTransTip, @kya TextView txtVoiceValue, @kya LinearLayout voiceView) {
        this.a = rootView;
        this.b = aiDemoRc;
        this.c = bottomEditView;
        this.d = btnEarSend;
        this.e = btnEdit;
        this.f = btnFromTrans;
        this.m = btnPhoneVoice;
        this.C = btnToTrans;
        this.F = buttomView;
        this.H = contentRoot;
        this.L = emptyView;
        this.M = imgExchange;
        this.N = imgTransView;
        this.Q = imgVoice;
        this.X = ivBackBtn;
        this.Y = rlBottom;
        this.Z = title;
        this.g1 = titleLayout;
        this.h1 = tvTitle;
        this.i1 = txtEmptyTransTip;
        this.j1 = txtVoiceValue;
        this.k1 = voiceView;
    }

    @kya
    public static f9 bind(@kya View rootView) {
        int i = R.id.ai_demo_rc;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.bottomEditView;
            BottomEditView bottomEditView = (BottomEditView) sfh.findChildViewById(rootView, i);
            if (bottomEditView != null) {
                i = R.id.btn_ear_send;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.btn_edit;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.btn_from_trans;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.btn_phone_voice;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.btn_to_trans;
                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.buttom_view;
                                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.content_root;
                                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.empty_view;
                                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout3 != null) {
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
                                                                            i = R.id.tv_title;
                                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.txt_empty_trans_tip;
                                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.txt_voice_value;
                                                                                    TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                    if (textView7 != null) {
                                                                                        i = R.id.voice_view;
                                                                                        LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                        if (linearLayout4 != null) {
                                                                                            return new f9((RelativeLayout) rootView, recyclerView, bottomEditView, textView, imageView, textView2, textView3, textView4, linearLayout, linearLayout2, linearLayout3, imageView2, imageView3, imageView4, imageView5, relativeLayout, relativeLayout2, relativeLayout3, textView5, textView6, textView7, linearLayout4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static f9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static f9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_ai_tarns_eyevue, parent, false);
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
