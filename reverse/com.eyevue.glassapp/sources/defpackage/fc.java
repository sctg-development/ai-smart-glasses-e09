package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.R;
import com.eyevue.common.widget.MyEditText;

/* JADX INFO: loaded from: classes4.dex */
public final class fc implements qfh {

    @kya
    public final EditText C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final ImageView L;

    @kya
    public final ImageView M;

    @kya
    public final LinearLayoutCompat N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final RelativeLayout X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final CheckBox c;

    @kya
    public final RelativeLayout d;

    @kya
    public final EditText e;

    @kya
    public final MyEditText f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final TextView j1;

    @kya
    public final TextView k1;

    @kya
    public final RelativeLayout l1;

    @kya
    public final EditText m;

    private fc(@kya RelativeLayout rootView, @kya AppCompatButton btnRegisterLogin, @kya CheckBox checkbox, @kya RelativeLayout contentLayout, @kya EditText etConfirmPassword, @kya MyEditText etEmail, @kya EditText etPassword, @kya EditText etVerification, @kya TextView goLogin, @kya TextView goLoginTip, @kya ImageView ivConfirmHidePassword, @kya ImageView ivHidePassword, @kya LinearLayoutCompat llUserService, @kya RelativeLayout passwordLayout, @kya RelativeLayout passwordOneLayout, @kya TextView sendSmsTitle, @kya TextView textEmail, @kya TextView textPassword, @kya TextView textPasswordConfirm, @kya TextView textVerification, @kya TextView tvContent, @kya TextView tvSendCode, @kya RelativeLayout verificationLayout) {
        this.a = rootView;
        this.b = btnRegisterLogin;
        this.c = checkbox;
        this.d = contentLayout;
        this.e = etConfirmPassword;
        this.f = etEmail;
        this.m = etPassword;
        this.C = etVerification;
        this.F = goLogin;
        this.H = goLoginTip;
        this.L = ivConfirmHidePassword;
        this.M = ivHidePassword;
        this.N = llUserService;
        this.Q = passwordLayout;
        this.X = passwordOneLayout;
        this.Y = sendSmsTitle;
        this.Z = textEmail;
        this.g1 = textPassword;
        this.h1 = textPasswordConfirm;
        this.i1 = textVerification;
        this.j1 = tvContent;
        this.k1 = tvSendCode;
        this.l1 = verificationLayout;
    }

    @kya
    public static fc bind(@kya View rootView) {
        int i = R.id.btn_register_login;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
            i = R.id.checkbox;
            CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
            if (checkBox != null) {
                i = R.id.content_layout;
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
                                    i = R.id.go_login;
                                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.go_login_tip;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.iv_confirm_hide_password;
                                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView != null) {
                                                i = R.id.iv_hide_password;
                                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView2 != null) {
                                                    i = R.id.ll_user_service;
                                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                                                    if (linearLayoutCompat != null) {
                                                        i = R.id.password_layout;
                                                        RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout2 != null) {
                                                            i = R.id.password_one_layout;
                                                            RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout3 != null) {
                                                                i = R.id.send_sms_title;
                                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.text_email;
                                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.text_password;
                                                                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.text_password_confirm;
                                                                            TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.text_verification;
                                                                                TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.tv_content;
                                                                                    TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                    if (textView8 != null) {
                                                                                        i = R.id.tv_send_code;
                                                                                        TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                        if (textView9 != null) {
                                                                                            i = R.id.verification_layout;
                                                                                            RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                            if (relativeLayout4 != null) {
                                                                                                return new fc((RelativeLayout) rootView, appCompatButton, checkBox, relativeLayout, editText, myEditText, editText2, editText3, textView, textView2, imageView, imageView2, linearLayoutCompat, relativeLayout2, relativeLayout3, textView3, textView4, textView5, textView6, textView7, textView8, textView9, relativeLayout4);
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
    public static fc inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static fc inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_register, parent, false);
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
