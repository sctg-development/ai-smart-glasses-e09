package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ca implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final LinearLayout F;

    @kya
    public final ToolBar H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final TextView g1;

    @kya
    public final LinearLayout m;

    private ca(@kya RelativeLayout rootView, @kya LinearLayout llBtVersion, @kya LinearLayout llCustomerVersion, @kya LinearLayout llDeviceModel, @kya LinearLayout llDeviceName, @kya LinearLayout llDeviceSd, @kya LinearLayout llDeviceVersion, @kya LinearLayout llIspVersion, @kya LinearLayout llMac, @kya ToolBar toolbar, @kya TextView tvBtVersion, @kya TextView tvCustomerVersion, @kya TextView tvDeviceModel, @kya TextView tvDeviceName, @kya TextView tvDeviceSd, @kya TextView tvDeviceVersion, @kya TextView tvIspVersion, @kya TextView tvMac) {
        this.a = rootView;
        this.b = llBtVersion;
        this.c = llCustomerVersion;
        this.d = llDeviceModel;
        this.e = llDeviceName;
        this.f = llDeviceSd;
        this.m = llDeviceVersion;
        this.C = llIspVersion;
        this.F = llMac;
        this.H = toolbar;
        this.L = tvBtVersion;
        this.M = tvCustomerVersion;
        this.N = tvDeviceModel;
        this.Q = tvDeviceName;
        this.X = tvDeviceSd;
        this.Y = tvDeviceVersion;
        this.Z = tvIspVersion;
        this.g1 = tvMac;
    }

    @kya
    public static ca bind(@kya View rootView) {
        int i = R.id.ll_bt_version;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.ll_customer_version;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.ll_device_model;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.ll_device_name;
                    LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout4 != null) {
                        i = R.id.ll_device_sd;
                        LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout5 != null) {
                            i = R.id.ll_device_version;
                            LinearLayout linearLayout6 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout6 != null) {
                                i = R.id.ll_isp_version;
                                LinearLayout linearLayout7 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout7 != null) {
                                    i = R.id.ll_mac;
                                    LinearLayout linearLayout8 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout8 != null) {
                                        i = R.id.toolbar;
                                        ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                        if (toolBar != null) {
                                            i = R.id.tv_bt_version;
                                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView != null) {
                                                i = R.id.tv_customer_version;
                                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_device_model;
                                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_device_name;
                                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_device_sd;
                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tv_device_version;
                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_isp_version;
                                                                    TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.tv_mac;
                                                                        TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView8 != null) {
                                                                            return new ca((RelativeLayout) rootView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, toolBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static ca inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ca inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_device_about, parent, false);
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
