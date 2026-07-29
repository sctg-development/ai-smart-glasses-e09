package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ea implements qfh {

    @kya
    public final TextView A1;

    @kya
    public final TextView B1;

    @kya
    public final ImageView C;

    @kya
    public final View C1;

    @kya
    public final ImageView F;

    @kya
    public final View H;

    @kya
    public final View L;

    @kya
    public final View M;

    @kya
    public final View N;

    @kya
    public final View Q;

    @kya
    public final LinearLayout X;

    @kya
    public final LinearLayout Y;

    @kya
    public final LinearLayout Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final RelativeLayout g1;

    @kya
    public final RelativeLayout h1;

    @kya
    public final RelativeLayout i1;

    @kya
    public final RelativeLayout j1;

    @kya
    public final RelativeLayout k1;

    @kya
    public final RelativeLayout l1;

    @kya
    public final ImageView m;

    @kya
    public final RelativeLayout m1;

    @kya
    public final RelativeLayout n1;

    @kya
    public final RelativeLayout o1;

    @kya
    public final ToolBar p1;

    @kya
    public final TextView q1;

    @kya
    public final TextView r1;

    @kya
    public final TextView s1;

    @kya
    public final TextView t1;

    @kya
    public final TextView u1;

    @kya
    public final TextView v1;

    @kya
    public final TextView w1;

    @kya
    public final TextView x1;

    @kya
    public final TextView y1;

    @kya
    public final TextView z1;

    private ea(@kya ConstraintLayout rootView, @kya TextView btnRecovery, @kya TextView btnUnpair, @kya ImageView ivImageUpscaleSwitch, @kya ImageView ivOfflineSwitch, @kya ImageView ivVideoStabilizerSwitch, @kya ImageView ivWakeupSwitch, @kya ImageView ivWaterMaskSwitch, @kya ImageView ivWearSwitch, @kya View lineSystemVolume, @kya View lineVideoDirection, @kya View lineVideoDuration, @kya View lineWakeup, @kya View lineWearLayout, @kya LinearLayout llBottom, @kya LinearLayout llDisconnectState, @kya LinearLayout llSpeechLayout, @kya RelativeLayout rlImageUpscale, @kya RelativeLayout rlOfflineLayout, @kya RelativeLayout rlVersionLayout, @kya RelativeLayout rlVideoDirectionLayout, @kya RelativeLayout rlVideoDurationLayout, @kya RelativeLayout rlVideoStabilizer, @kya RelativeLayout rlWakeupLayout, @kya RelativeLayout rlWaterMask, @kya RelativeLayout rlWearLayout, @kya ToolBar toolbar, @kya TextView tvAiTitle, @kya TextView tvDeviceInfo, @kya TextView tvDirectionValue, @kya TextView tvDurationValue, @kya TextView tvGesture, @kya TextView tvSystemVolume, @kya TextView tvVersion, @kya TextView tvVideoDirection, @kya TextView tvVideoDuration, @kya TextView tvWaterMask, @kya TextView tvWear, @kya TextView tvWearTip, @kya View viewPoint) {
        this.a = rootView;
        this.b = btnRecovery;
        this.c = btnUnpair;
        this.d = ivImageUpscaleSwitch;
        this.e = ivOfflineSwitch;
        this.f = ivVideoStabilizerSwitch;
        this.m = ivWakeupSwitch;
        this.C = ivWaterMaskSwitch;
        this.F = ivWearSwitch;
        this.H = lineSystemVolume;
        this.L = lineVideoDirection;
        this.M = lineVideoDuration;
        this.N = lineWakeup;
        this.Q = lineWearLayout;
        this.X = llBottom;
        this.Y = llDisconnectState;
        this.Z = llSpeechLayout;
        this.g1 = rlImageUpscale;
        this.h1 = rlOfflineLayout;
        this.i1 = rlVersionLayout;
        this.j1 = rlVideoDirectionLayout;
        this.k1 = rlVideoDurationLayout;
        this.l1 = rlVideoStabilizer;
        this.m1 = rlWakeupLayout;
        this.n1 = rlWaterMask;
        this.o1 = rlWearLayout;
        this.p1 = toolbar;
        this.q1 = tvAiTitle;
        this.r1 = tvDeviceInfo;
        this.s1 = tvDirectionValue;
        this.t1 = tvDurationValue;
        this.u1 = tvGesture;
        this.v1 = tvSystemVolume;
        this.w1 = tvVersion;
        this.x1 = tvVideoDirection;
        this.y1 = tvVideoDuration;
        this.z1 = tvWaterMask;
        this.A1 = tvWear;
        this.B1 = tvWearTip;
        this.C1 = viewPoint;
    }

    @kya
    public static ea bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        int i = R.id.btn_recovery;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_unpair;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.iv_image_upscale_switch;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_offline_switch;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_video_stabilizer_switch;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.iv_wakeup_switch;
                            ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView4 != null) {
                                i = R.id.iv_water_mask_switch;
                                ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView5 != null) {
                                    i = R.id.iv_wear_switch;
                                    ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView6 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.line_system_volume))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.line_video_direction))) != null && (viewFindChildViewById3 = sfh.findChildViewById(rootView, (i = R.id.line_video_duration))) != null && (viewFindChildViewById4 = sfh.findChildViewById(rootView, (i = R.id.line_wakeup))) != null && (viewFindChildViewById5 = sfh.findChildViewById(rootView, (i = R.id.line_wear_layout))) != null) {
                                        i = R.id.ll_bottom;
                                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.ll_disconnect_state;
                                            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.ll_speech_layout;
                                                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.rl_image_upscale;
                                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout != null) {
                                                        i = R.id.rl_offline_layout;
                                                        RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout2 != null) {
                                                            i = R.id.rl_version_layout;
                                                            RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout3 != null) {
                                                                i = R.id.rl_video_direction_layout;
                                                                RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                if (relativeLayout4 != null) {
                                                                    i = R.id.rl_video_duration_layout;
                                                                    RelativeLayout relativeLayout5 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                    if (relativeLayout5 != null) {
                                                                        i = R.id.rl_video_stabilizer;
                                                                        RelativeLayout relativeLayout6 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                        if (relativeLayout6 != null) {
                                                                            i = R.id.rl_wakeup_layout;
                                                                            RelativeLayout relativeLayout7 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                            if (relativeLayout7 != null) {
                                                                                i = R.id.rl_water_mask;
                                                                                RelativeLayout relativeLayout8 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                if (relativeLayout8 != null) {
                                                                                    i = R.id.rl_wear_layout;
                                                                                    RelativeLayout relativeLayout9 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                    if (relativeLayout9 != null) {
                                                                                        i = R.id.toolbar;
                                                                                        ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                                                                        if (toolBar != null) {
                                                                                            i = R.id.tv_ai_title;
                                                                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                            if (textView3 != null) {
                                                                                                i = R.id.tv_device_info;
                                                                                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                if (textView4 != null) {
                                                                                                    i = R.id.tv_direction_value;
                                                                                                    TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                    if (textView5 != null) {
                                                                                                        i = R.id.tv_duration_value;
                                                                                                        TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                        if (textView6 != null) {
                                                                                                            i = R.id.tv_gesture;
                                                                                                            TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                            if (textView7 != null) {
                                                                                                                i = R.id.tv_system_volume;
                                                                                                                TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                if (textView8 != null) {
                                                                                                                    i = R.id.tv_version;
                                                                                                                    TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                    if (textView9 != null) {
                                                                                                                        i = R.id.tv_video_direction;
                                                                                                                        TextView textView10 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                        if (textView10 != null) {
                                                                                                                            i = R.id.tv_video_duration;
                                                                                                                            TextView textView11 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                            if (textView11 != null) {
                                                                                                                                i = R.id.tv_water_mask;
                                                                                                                                TextView textView12 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                if (textView12 != null) {
                                                                                                                                    i = R.id.tv_wear;
                                                                                                                                    TextView textView13 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                    if (textView13 != null) {
                                                                                                                                        i = R.id.tv_wear_tip;
                                                                                                                                        TextView textView14 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                        if (textView14 != null && (viewFindChildViewById6 = sfh.findChildViewById(rootView, (i = R.id.view_point))) != null) {
                                                                                                                                            return new ea((ConstraintLayout) rootView, textView, textView2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, linearLayout, linearLayout2, linearLayout3, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, relativeLayout5, relativeLayout6, relativeLayout7, relativeLayout8, relativeLayout9, toolBar, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, viewFindChildViewById6);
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
    public static ea inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ea inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_device_setting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
