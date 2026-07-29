package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.transcommon.widget.BottomEditView;

/* JADX INFO: loaded from: classes6.dex */
public final class od implements qfh {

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
    public final ImageView Q;

    @kya
    public final ImageView X;

    @kya
    public final ImageView Y;

    @kya
    public final FrameLayout Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final BottomEditView b;

    @kya
    public final TextView c;

    @kya
    public final LinearLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final TextView f;

    @kya
    public final ImageView g1;

    @kya
    public final RelativeLayout h1;

    @kya
    public final RelativeLayout i1;

    @kya
    public final RelativeLayout j1;

    @kya
    public final RecyclerView k1;

    @kya
    public final RecyclerView l1;

    @kya
    public final LinearLayout m;

    @kya
    public final TextView m1;

    @kya
    public final TextView n1;

    @kya
    public final View o1;

    @kya
    public final LinearLayout p1;

    private od(@kya RelativeLayout rootView, @kya BottomEditView bottomEditView, @kya TextView btnFromTrans, @kya LinearLayout btnStart, @kya LinearLayout btnStartLayout, @kya TextView btnToTrans, @kya LinearLayout contentRoot, @kya LinearLayout emptyView, @kya ImageView imageViews, @kya ImageView imgExchange, @kya ImageView imgTransView, @kya ImageView imgVoice, @kya ImageView ivBack, @kya ImageView ivBroadcast, @kya ImageView ivMask, @kya ImageView ivStart, @kya FrameLayout layoutTranslated, @kya ImageView receiveImgVoiceBtn, @kya RelativeLayout rlBottom, @kya RelativeLayout rlOperator, @kya RelativeLayout rlTitle, @kya RecyclerView rvSource, @kya RecyclerView rvTranslated, @kya TextView tvSay, @kya TextView txtVoiceValue, @kya View viewBottom, @kya LinearLayout voiceView) {
        this.a = rootView;
        this.b = bottomEditView;
        this.c = btnFromTrans;
        this.d = btnStart;
        this.e = btnStartLayout;
        this.f = btnToTrans;
        this.m = contentRoot;
        this.C = emptyView;
        this.F = imageViews;
        this.H = imgExchange;
        this.L = imgTransView;
        this.M = imgVoice;
        this.N = ivBack;
        this.Q = ivBroadcast;
        this.X = ivMask;
        this.Y = ivStart;
        this.Z = layoutTranslated;
        this.g1 = receiveImgVoiceBtn;
        this.h1 = rlBottom;
        this.i1 = rlOperator;
        this.j1 = rlTitle;
        this.k1 = rvSource;
        this.l1 = rvTranslated;
        this.m1 = tvSay;
        this.n1 = txtVoiceValue;
        this.o1 = viewBottom;
        this.p1 = voiceView;
    }

    @kya
    public static od bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.bottomEditView;
        BottomEditView bottomEditView = (BottomEditView) sfh.findChildViewById(rootView, i);
        if (bottomEditView != null) {
            i = R.id.btn_from_trans;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.btn_start;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.btn_start_layout;
                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.btn_to_trans;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.content_root;
                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout3 != null) {
                                i = R.id.empty_view;
                                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout4 != null) {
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
                                                    i = R.id.iv_back;
                                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView5 != null) {
                                                        i = R.id.iv_broadcast;
                                                        ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                        if (imageView6 != null) {
                                                            i = R.id.iv_mask;
                                                            ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                            if (imageView7 != null) {
                                                                i = R.id.iv_start;
                                                                ImageView imageView8 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                if (imageView8 != null) {
                                                                    i = R.id.layout_translated;
                                                                    FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                                                                    if (frameLayout != null) {
                                                                        i = R.id.receive_img_voice_btn;
                                                                        ImageView imageView9 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                        if (imageView9 != null) {
                                                                            i = R.id.rl_bottom;
                                                                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                            if (relativeLayout != null) {
                                                                                i = R.id.rl_operator;
                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                if (relativeLayout2 != null) {
                                                                                    i = R.id.rl_title;
                                                                                    RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                    if (relativeLayout3 != null) {
                                                                                        i = R.id.rv_source;
                                                                                        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                        if (recyclerView != null) {
                                                                                            i = R.id.rv_translated;
                                                                                            RecyclerView recyclerView2 = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                            if (recyclerView2 != null) {
                                                                                                i = R.id.tv_say;
                                                                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                if (textView3 != null) {
                                                                                                    i = R.id.txt_voice_value;
                                                                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                    if (textView4 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_bottom))) != null) {
                                                                                                        i = R.id.voice_view;
                                                                                                        LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                        if (linearLayout5 != null) {
                                                                                                            return new od((RelativeLayout) rootView, bottomEditView, textView, linearLayout, linearLayout2, textView2, linearLayout3, linearLayout4, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, frameLayout, imageView9, relativeLayout, relativeLayout2, relativeLayout3, recyclerView, recyclerView2, textView3, textView4, viewFindChildViewById, linearLayout5);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static od inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static od inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_translation_machine_public, parent, false);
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
