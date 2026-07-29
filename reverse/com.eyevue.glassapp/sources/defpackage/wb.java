package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: loaded from: classes4.dex */
public final class wb implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final DecoratedBarcodeView b;

    @kya
    public final ImageView c;

    @kya
    public final RelativeLayout d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private wb(@kya FrameLayout rootView, @kya DecoratedBarcodeView dbvCustom, @kya ImageView ivBack, @kya RelativeLayout llContent, @kya RelativeLayout titleLayout, @kya TextView tvTitle, @kya TextView zxingCapture) {
        this.a = rootView;
        this.b = dbvCustom;
        this.c = ivBack;
        this.d = llContent;
        this.e = titleLayout;
        this.f = tvTitle;
        this.m = zxingCapture;
    }

    @kya
    public static wb bind(@kya View rootView) {
        int i = R.id.dbv_custom;
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) sfh.findChildViewById(rootView, i);
        if (decoratedBarcodeView != null) {
            i = R.id.iv_back;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ll_content;
                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.title_layout;
                    RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout2 != null) {
                        i = R.id.tv_title;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.zxing_capture;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new wb((FrameLayout) rootView, decoratedBarcodeView, imageView, relativeLayout, relativeLayout2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static wb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static wb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_qr, parent, false);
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
