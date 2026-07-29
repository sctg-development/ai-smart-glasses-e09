package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.R;
import com.eyevue.common.widget.MyEditText;

/* JADX INFO: loaded from: classes4.dex */
public final class mb implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final RelativeLayout H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final FrameLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final CheckBox c;

    @kya
    public final MyEditText d;

    @kya
    public final EditText e;

    @kya
    public final ImageView f;

    @kya
    public final LinearLayoutCompat m;

    private mb(@kya FrameLayout rootView, @kya AppCompatButton btnLogin, @kya CheckBox checkbox, @kya MyEditText etPhoneNumber, @kya EditText etVerificationCode, @kya ImageView imgLogin, @kya LinearLayoutCompat llUserService, @kya TextView sendSmsTitle, @kya TextView skipLogin, @kya RelativeLayout smsLayout, @kya TextView textEmail, @kya TextView tvContent, @kya TextView tvSendSms) {
        this.a = rootView;
        this.b = btnLogin;
        this.c = checkbox;
        this.d = etPhoneNumber;
        this.e = etVerificationCode;
        this.f = imgLogin;
        this.m = llUserService;
        this.C = sendSmsTitle;
        this.F = skipLogin;
        this.H = smsLayout;
        this.L = textEmail;
        this.M = tvContent;
        this.N = tvSendSms;
    }

    @kya
    public static mb bind(@kya View rootView) {
        int i = R.id.btn_login;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
            i = R.id.checkbox;
            CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
            if (checkBox != null) {
                i = R.id.et_phone_number;
                MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                if (myEditText != null) {
                    i = R.id.et_verification_code;
                    EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                    if (editText != null) {
                        i = R.id.img_login;
                        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.ll_user_service;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                            if (linearLayoutCompat != null) {
                                i = R.id.send_sms_title;
                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.skip_login;
                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.sms_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.text_email;
                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_content;
                                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tv_send_sms;
                                                    TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        return new mb((FrameLayout) rootView, appCompatButton, checkBox, myEditText, editText, imageView, linearLayoutCompat, textView, textView2, relativeLayout, textView3, textView4, textView5);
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
    public static mb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static mb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_login_by_sms, parent, false);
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
