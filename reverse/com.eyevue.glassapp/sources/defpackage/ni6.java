package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.common.widget.BatteryView;
import com.eyevue.common.widget.BvImageView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ni6 implements qfh {

    @kya
    public final TextView A1;

    @kya
    public final TextView B1;

    @kya
    public final ImageView C;

    @kya
    public final TextView C1;

    @kya
    public final TextView D1;

    @kya
    public final ViewPager2 E1;

    @kya
    public final LinearLayout F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout M;

    @kya
    public final LinearLayout N;

    @kya
    public final LinearLayout Q;

    @kya
    public final LinearLayout X;

    @kya
    public final LinearLayout Y;

    @kya
    public final CardView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final BatteryView b;

    @kya
    public final CardView c;

    @kya
    public final ImageView d;

    @kya
    public final TextView e;

    @kya
    public final ImageView f;

    @kya
    public final ConstraintLayout g1;

    @kya
    public final ImageView h1;

    @kya
    public final BvImageView i1;

    @kya
    public final ImageView j1;

    @kya
    public final ImageView k1;

    @kya
    public final ImageView l1;

    @kya
    public final LinearLayout m;

    @kya
    public final ImageView m1;

    @kya
    public final ImageView n1;

    @kya
    public final LinearLayout o1;

    @kya
    public final LinearLayout p1;

    @kya
    public final LinearLayout q1;

    @kya
    public final RelativeLayout r1;

    @kya
    public final RecyclerView s1;

    @kya
    public final RelativeLayout t1;

    @kya
    public final RecyclerView u1;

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

    private ni6(@kya ConstraintLayout rootView, @kya BatteryView battery, @kya CardView btnAiSkill, @kya ImageView btnAlarm, @kya TextView btnConnectBt, @kya ImageView btnDeviceList, @kya LinearLayout btnDeviceName, @kya ImageView btnDeviceSetting, @kya LinearLayout btnFirstAddDevice, @kya ImageView btnGuide, @kya LinearLayout btnLive, @kya LinearLayout btnQuickVolume, @kya LinearLayout btnReconnect, @kya LinearLayout btnRecordAudio, @kya LinearLayout btnRecordVideo, @kya LinearLayout btnTakePhoto, @kya CardView btnUseSkill, @kya ConstraintLayout clMainLayout, @kya ImageView ivCharging, @kya BvImageView ivDeviceImg, @kya ImageView ivGreenPoint, @kya ImageView ivReconnectAnim, @kya ImageView ivRecordingAudio, @kya ImageView ivRecordingVideo, @kya ImageView ivRedPoint, @kya LinearLayout llCamera, @kya LinearLayout llConnectState, @kya LinearLayout llSoundLive, @kya RelativeLayout rlAdddeviceLayout, @kya RecyclerView rlFunctionList, @kya RelativeLayout rlTitleLayout, @kya RecyclerView rvPosition, @kya TextView tvBattery, @kya TextView tvConnectState, @kya TextView tvDeviceName, @kya TextView tvReconnect, @kya TextView tvRecordAudio, @kya TextView tvRecordVideo, @kya TextView tvTip2, @kya TextView tvTool, @kya TextView tvUseSkill, @kya ViewPager2 viewPager) {
        this.a = rootView;
        this.b = battery;
        this.c = btnAiSkill;
        this.d = btnAlarm;
        this.e = btnConnectBt;
        this.f = btnDeviceList;
        this.m = btnDeviceName;
        this.C = btnDeviceSetting;
        this.F = btnFirstAddDevice;
        this.H = btnGuide;
        this.L = btnLive;
        this.M = btnQuickVolume;
        this.N = btnReconnect;
        this.Q = btnRecordAudio;
        this.X = btnRecordVideo;
        this.Y = btnTakePhoto;
        this.Z = btnUseSkill;
        this.g1 = clMainLayout;
        this.h1 = ivCharging;
        this.i1 = ivDeviceImg;
        this.j1 = ivGreenPoint;
        this.k1 = ivReconnectAnim;
        this.l1 = ivRecordingAudio;
        this.m1 = ivRecordingVideo;
        this.n1 = ivRedPoint;
        this.o1 = llCamera;
        this.p1 = llConnectState;
        this.q1 = llSoundLive;
        this.r1 = rlAdddeviceLayout;
        this.s1 = rlFunctionList;
        this.t1 = rlTitleLayout;
        this.u1 = rvPosition;
        this.v1 = tvBattery;
        this.w1 = tvConnectState;
        this.x1 = tvDeviceName;
        this.y1 = tvReconnect;
        this.z1 = tvRecordAudio;
        this.A1 = tvRecordVideo;
        this.B1 = tvTip2;
        this.C1 = tvTool;
        this.D1 = tvUseSkill;
        this.E1 = viewPager;
    }

    @kya
    public static ni6 bind(@kya View rootView) {
        int i = R.id.battery;
        BatteryView batteryView = (BatteryView) sfh.findChildViewById(rootView, i);
        if (batteryView != null) {
            i = R.id.btn_ai_skill;
            CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
            if (cardView != null) {
                i = R.id.btn_alarm;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.btn_connect_bt;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.btn_device_list;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.btn_device_name;
                            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.btn_device_setting;
                                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView3 != null) {
                                    i = R.id.btn_first_add_device;
                                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.btn_guide;
                                        ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView4 != null) {
                                            i = R.id.btn_live;
                                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.btn_quick_volume;
                                                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                if (linearLayout4 != null) {
                                                    i = R.id.btn_reconnect;
                                                    LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                    if (linearLayout5 != null) {
                                                        i = R.id.btn_record_audio;
                                                        LinearLayout linearLayout6 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                        if (linearLayout6 != null) {
                                                            i = R.id.btn_record_video;
                                                            LinearLayout linearLayout7 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                            if (linearLayout7 != null) {
                                                                i = R.id.btn_take_photo;
                                                                LinearLayout linearLayout8 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                if (linearLayout8 != null) {
                                                                    i = R.id.btn_use_skill;
                                                                    CardView cardView2 = (CardView) sfh.findChildViewById(rootView, i);
                                                                    if (cardView2 != null) {
                                                                        i = R.id.cl_main_layout;
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                                                        if (constraintLayout != null) {
                                                                            i = R.id.iv_charging;
                                                                            ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                            if (imageView5 != null) {
                                                                                i = R.id.iv_device_img;
                                                                                BvImageView bvImageView = (BvImageView) sfh.findChildViewById(rootView, i);
                                                                                if (bvImageView != null) {
                                                                                    i = R.id.iv_green_point;
                                                                                    ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                    if (imageView6 != null) {
                                                                                        i = R.id.iv_reconnect_anim;
                                                                                        ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                        if (imageView7 != null) {
                                                                                            i = R.id.iv_recording_audio;
                                                                                            ImageView imageView8 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                            if (imageView8 != null) {
                                                                                                i = R.id.iv_recording_video;
                                                                                                ImageView imageView9 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                if (imageView9 != null) {
                                                                                                    i = R.id.iv_red_point;
                                                                                                    ImageView imageView10 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                    if (imageView10 != null) {
                                                                                                        i = R.id.ll_camera;
                                                                                                        LinearLayout linearLayout9 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                        if (linearLayout9 != null) {
                                                                                                            i = R.id.ll_connect_state;
                                                                                                            LinearLayout linearLayout10 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                            if (linearLayout10 != null) {
                                                                                                                i = R.id.ll_sound_live;
                                                                                                                LinearLayout linearLayout11 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                if (linearLayout11 != null) {
                                                                                                                    i = R.id.rl_adddevice_layout;
                                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                                                    if (relativeLayout != null) {
                                                                                                                        i = R.id.rl_function_list;
                                                                                                                        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                                                        if (recyclerView != null) {
                                                                                                                            i = R.id.rl_title_layout;
                                                                                                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                                                            if (relativeLayout2 != null) {
                                                                                                                                i = R.id.rv_position;
                                                                                                                                RecyclerView recyclerView2 = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                                                                                if (recyclerView2 != null) {
                                                                                                                                    i = R.id.tv_battery;
                                                                                                                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                    if (textView2 != null) {
                                                                                                                                        i = R.id.tv_connect_state;
                                                                                                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                        if (textView3 != null) {
                                                                                                                                            i = R.id.tv_device_name;
                                                                                                                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                            if (textView4 != null) {
                                                                                                                                                i = R.id.tv_reconnect;
                                                                                                                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                if (textView5 != null) {
                                                                                                                                                    i = R.id.tv_record_audio;
                                                                                                                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                        i = R.id.tv_record_video;
                                                                                                                                                        TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                            i = R.id.tv_tip2;
                                                                                                                                                            TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                i = R.id.tv_tool;
                                                                                                                                                                TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                    i = R.id.tv_use_skill;
                                                                                                                                                                    TextView textView10 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                        i = R.id.view_pager;
                                                                                                                                                                        ViewPager2 viewPager2 = (ViewPager2) sfh.findChildViewById(rootView, i);
                                                                                                                                                                        if (viewPager2 != null) {
                                                                                                                                                                            return new ni6((ConstraintLayout) rootView, batteryView, cardView, imageView, textView, imageView2, linearLayout, imageView3, linearLayout2, imageView4, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, cardView2, constraintLayout, imageView5, bvImageView, imageView6, imageView7, imageView8, imageView9, imageView10, linearLayout9, linearLayout10, linearLayout11, relativeLayout, recyclerView, relativeLayout2, recyclerView2, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, viewPager2);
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
    public static ni6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ni6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_eyevue_home, parent, false);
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
