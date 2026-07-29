package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.eyevue.common.R;
import com.eyevue.common.widget.MyEditText;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final RelativeLayout H;

    @kya
    public final RelativeLayout L;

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
    public final AppCompatButton b;

    @kya
    public final EditText c;

    @kya
    public final MyEditText d;

    @kya
    public final EditText e;

    @kya
    public final EditText f;

    @kya
    public final RelativeLayout g1;

    @kya
    public final ImageView m;

    private ab(@kya RelativeLayout rootView, @kya AppCompatButton btnModifyPassword, @kya EditText etConfirmPassword, @kya MyEditText etEmail, @kya EditText etPassword, @kya EditText etVerification, @kya ImageView ivBack, @kya ImageView ivConfirmHidePassword, @kya ImageView ivHidePassword, @kya RelativeLayout passwordLayout, @kya RelativeLayout passwordOneLayout, @kya TextView sendSmsTitle, @kya TextView textEmail, @kya TextView textPasswordLayout, @kya TextView textPasswordOne, @kya TextView textVerificationCode, @kya TextView tvSendCode, @kya RelativeLayout verificationLayout) {
        this.a = rootView;
        this.b = btnModifyPassword;
        this.c = etConfirmPassword;
        this.d = etEmail;
        this.e = etPassword;
        this.f = etVerification;
        this.m = ivBack;
        this.C = ivConfirmHidePassword;
        this.F = ivHidePassword;
        this.H = passwordLayout;
        this.L = passwordOneLayout;
        this.M = sendSmsTitle;
        this.N = textEmail;
        this.Q = textPasswordLayout;
        this.X = textPasswordOne;
        this.Y = textVerificationCode;
        this.Z = tvSendCode;
        this.g1 = verificationLayout;
    }

    @kya
    public static ab bind(@kya View rootView) {
        int i = R.id.btn_modify_password;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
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
                                i = R.id.iv_confirm_hide_password;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.iv_hide_password;
                                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView3 != null) {
                                        i = R.id.password_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.password_one_layout;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                            if (relativeLayout2 != null) {
                                                i = R.id.send_sms_title;
                                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView != null) {
                                                    i = R.id.text_email;
                                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView2 != null) {
                                                        i = R.id.text_password_layout;
                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView3 != null) {
                                                            i = R.id.text_password_one;
                                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView4 != null) {
                                                                i = R.id.text_verification_code;
                                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tv_send_code;
                                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.verification_layout;
                                                                        RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                        if (relativeLayout3 != null) {
                                                                            return new ab((RelativeLayout) rootView, appCompatButton, editText, myEditText, editText2, editText3, imageView, imageView2, imageView3, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout3);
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
    public static ab inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ab inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_forgot_password, parent, false);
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
