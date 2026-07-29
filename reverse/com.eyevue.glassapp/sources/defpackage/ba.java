package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.eyevue.common.widget.BvImageView;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ba implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ToolBar F;

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final AppCompatButton d;

    @kya
    public final MyEditText e;

    @kya
    public final BvImageView f;

    @kya
    public final RelativeLayout m;

    private ba(@kya FrameLayout rootView, @kya TextView bindDeviceMac, @kya TextView bindDeviceName, @kya AppCompatButton btnScanCode, @kya MyEditText editBingCode, @kya BvImageView ivBindDeviceIcon, @kya RelativeLayout qrCodeLayout, @kya ImageView scanCode, @kya ToolBar titleBar) {
        this.a = rootView;
        this.b = bindDeviceMac;
        this.c = bindDeviceName;
        this.d = btnScanCode;
        this.e = editBingCode;
        this.f = ivBindDeviceIcon;
        this.m = qrCodeLayout;
        this.C = scanCode;
        this.F = titleBar;
    }

    @kya
    public static ba bind(@kya View rootView) {
        int i = R.id.bind_device_mac;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.bind_device_name;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.btn_scan_code;
                AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
                if (appCompatButton != null) {
                    i = R.id.edit_bing_code;
                    MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                    if (myEditText != null) {
                        i = R.id.iv_bind_device_icon;
                        BvImageView bvImageView = (BvImageView) sfh.findChildViewById(rootView, i);
                        if (bvImageView != null) {
                            i = R.id.qr_code_layout;
                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout != null) {
                                i = R.id.scan_code;
                                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    i = R.id.title_bar;
                                    ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                    if (toolBar != null) {
                                        return new ba((FrameLayout) rootView, textView, textView2, appCompatButton, myEditText, bvImageView, relativeLayout, imageView, toolBar);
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
    public static ba inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ba inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_bind_device, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
