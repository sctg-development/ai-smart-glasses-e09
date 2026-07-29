package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ga implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final ImageView L;

    @kya
    public final RelativeLayout M;

    @kya
    public final RelativeLayout N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final RelativeLayout Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final RelativeLayout c;

    @kya
    public final EditText d;

    @kya
    public final MyEditText e;

    @kya
    public final EditText f;

    @kya
    public final EditText m;

    private ga(@kya RelativeLayout rootView, @kya AppCompatButton btnModifyPassword, @kya RelativeLayout emailLayout, @kya EditText etConfirmPassword, @kya MyEditText etEmail, @kya EditText etPassword, @kya EditText etVerification, @kya ImageView ivBack, @kya ImageView ivClearEmail, @kya ImageView ivConfirmHidePassword, @kya ImageView ivHidePassword, @kya RelativeLayout passwordLayout, @kya RelativeLayout passwordOneLayout, @kya RelativeLayout rlTitle, @kya TextView tvSendCode, @kya TextView tvTitle, @kya RelativeLayout verificationLayout) {
        this.a = rootView;
        this.b = btnModifyPassword;
        this.c = emailLayout;
        this.d = etConfirmPassword;
        this.e = etEmail;
        this.f = etPassword;
        this.m = etVerification;
        this.C = ivBack;
        this.F = ivClearEmail;
        this.H = ivConfirmHidePassword;
        this.L = ivHidePassword;
        this.M = passwordLayout;
        this.N = passwordOneLayout;
        this.Q = rlTitle;
        this.X = tvSendCode;
        this.Y = tvTitle;
        this.Z = verificationLayout;
    }

    @kya
    public static ga bind(@kya View rootView) {
        int i = R.id.btn_modify_password;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
            i = R.id.email_layout;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.et_confirm_password;
                EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                if (editText != null) {
                    i = R.id.et_email;
                    MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                    if (myEditText != null) {
                        i = R.id.et_password;
                        EditText editText2 = (EditText) sfh.findChildViewById(rootView, i);
                        if (editText2 != null) {
                            i = R.id.et_verification;
                            EditText editText3 = (EditText) sfh.findChildViewById(rootView, i);
                            if (editText3 != null) {
                                i = R.id.iv_back;
                                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    i = R.id.iv_clear_email;
                                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView2 != null) {
                                        i = R.id.iv_confirm_hide_password;
                                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView3 != null) {
                                            i = R.id.iv_hide_password;
                                            ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView4 != null) {
                                                i = R.id.password_layout;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                if (relativeLayout2 != null) {
                                                    i = R.id.password_one_layout;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout3 != null) {
                                                        i = R.id.rl_title;
                                                        RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout4 != null) {
                                                            i = R.id.tv_send_code;
                                                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.tv_title;
                                                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.verification_layout;
                                                                    RelativeLayout relativeLayout5 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                    if (relativeLayout5 != null) {
                                                                        return new ga((RelativeLayout) rootView, appCompatButton, relativeLayout, editText, myEditText, editText2, editText3, imageView, imageView2, imageView3, imageView4, relativeLayout2, relativeLayout3, relativeLayout4, textView, textView2, relativeLayout5);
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
    public static ga inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ga inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_forgot_password, parent, false);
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
