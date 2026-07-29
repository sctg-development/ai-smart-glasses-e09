package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.widget.verification.VerificationCodeView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ya implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final VerificationCodeView f;

    private ya(@kya FrameLayout rootView, @kya ImageView ivBack, @kya RelativeLayout rlTitle, @kya TextView tvSendSms, @kya TextView tvVerificationsPhone, @kya VerificationCodeView verificationcodeview) {
        this.a = rootView;
        this.b = ivBack;
        this.c = rlTitle;
        this.d = tvSendSms;
        this.e = tvVerificationsPhone;
        this.f = verificationcodeview;
    }

    @kya
    public static ya bind(@kya View rootView) {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rl_title;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.tv_send_sms;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_verifications_phone;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.verificationcodeview;
                        VerificationCodeView verificationCodeView = (VerificationCodeView) sfh.findChildViewById(rootView, i);
                        if (verificationCodeView != null) {
                            return new ya((FrameLayout) rootView, imageView, relativeLayout, textView, textView2, verificationCodeView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ya inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ya inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_verification_sms, parent, false);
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
