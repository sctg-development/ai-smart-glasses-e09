package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.transcommon.widget.BottomEditView;

/* JADX INFO: loaded from: classes6.dex */
public final class nb implements qfh {

    @kya
    public final Chronometer C;

    @kya
    public final LinearLayout F;

    @kya
    public final LinearLayout H;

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
    public final ImageView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final BottomEditView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final ImageView g1;

    @kya
    public final FrameLayout h1;

    @kya
    public final RelativeLayout i1;

    @kya
    public final RecyclerView j1;

    @kya
    public final RecyclerView k1;

    @kya
    public final RelativeLayout l1;

    @kya
    public final TextView m;

    @kya
    public final TextView m1;

    @kya
    public final TextView n1;

    @kya
    public final LinearLayout o1;

    private nb(@kya RelativeLayout rootView, @kya BottomEditView bottomEditView, @kya ImageView btnFlipRvSource, @kya TextView btnFromTrans, @kya LinearLayout btnStart, @kya LinearLayout btnStartLayout, @kya TextView btnToTrans, @kya Chronometer chronometer, @kya LinearLayout contentRoot, @kya LinearLayout emptyView, @kya ImageView icRecord, @kya ImageView imageViews, @kya ImageView imgExchange, @kya ImageView imgTransView, @kya ImageView imgVoice, @kya ImageView ivBackBtn, @kya ImageView ivControlRecord, @kya ImageView ivFinish, @kya FrameLayout layoutTranslated, @kya RelativeLayout rlBottom, @kya RecyclerView rvSource, @kya RecyclerView rvTranslated, @kya RelativeLayout titleLayout, @kya TextView tvButtonHint, @kya TextView txtVoiceValue, @kya LinearLayout voiceView) {
        this.a = rootView;
        this.b = bottomEditView;
        this.c = btnFlipRvSource;
        this.d = btnFromTrans;
        this.e = btnStart;
        this.f = btnStartLayout;
        this.m = btnToTrans;
        this.C = chronometer;
        this.F = contentRoot;
        this.H = emptyView;
        this.L = icRecord;
        this.M = imageViews;
        this.N = imgExchange;
        this.Q = imgTransView;
        this.X = imgVoice;
        this.Y = ivBackBtn;
        this.Z = ivControlRecord;
        this.g1 = ivFinish;
        this.h1 = layoutTranslated;
        this.i1 = rlBottom;
        this.j1 = rvSource;
        this.k1 = rvTranslated;
        this.l1 = titleLayout;
        this.m1 = tvButtonHint;
        this.n1 = txtVoiceValue;
        this.o1 = voiceView;
    }

    @kya
    public static nb bind(@kya View rootView) {
        int i = R.id.bottomEditView;
        BottomEditView bottomEditView = (BottomEditView) sfh.findChildViewById(rootView, i);
        if (bottomEditView != null) {
            i = R.id.btn_flip_rv_source;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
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
                                i = R.id.chronometer;
                                Chronometer chronometer = (Chronometer) sfh.findChildViewById(rootView, i);
                                if (chronometer != null) {
                                    i = R.id.content_root;
                                    LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.empty_view;
                                        LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout4 != null) {
                                            i = R.id.ic_record;
                                            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView2 != null) {
                                                i = R.id.imageViews;
                                                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView3 != null) {
                                                    i = R.id.img_exchange;
                                                    ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView4 != null) {
                                                        i = R.id.img_trans_view;
                                                        ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                        if (imageView5 != null) {
                                                            i = R.id.img_voice;
                                                            ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                            if (imageView6 != null) {
                                                                i = R.id.iv_back_btn;
                                                                ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                if (imageView7 != null) {
                                                                    i = R.id.iv_control_record;
                                                                    ImageView imageView8 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                    if (imageView8 != null) {
                                                                        i = R.id.iv_finish;
                                                                        ImageView imageView9 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                        if (imageView9 != null) {
                                                                            i = R.id.layout_translated;
                                                                            FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                                                                            if (frameLayout != null) {
                                                                                i = R.id.rl_bottom;
                                                                                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                if (relativeLayout != null) {
                                                                                    i = R.id.rv_source;
                                                                                    RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                    if (recyclerView != null) {
                                                                                        i = R.id.rv_translated;
                                                                                        RecyclerView recyclerView2 = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                        if (recyclerView2 != null) {
                                                                                            i = R.id.title_layout;
                                                                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                            if (relativeLayout2 != null) {
                                                                                                i = R.id.tv_button_hint;
                                                                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                if (textView3 != null) {
                                                                                                    i = R.id.txt_voice_value;
                                                                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                    if (textView4 != null) {
                                                                                                        i = R.id.voice_view;
                                                                                                        LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                        if (linearLayout5 != null) {
                                                                                                            return new nb((RelativeLayout) rootView, bottomEditView, imageView, textView, linearLayout, linearLayout2, textView2, chronometer, linearLayout3, linearLayout4, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, frameLayout, relativeLayout, recyclerView, recyclerView2, relativeLayout2, textView3, textView4, linearLayout5);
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
    public static nb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static nb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_lucky_translation_machine, parent, false);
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
