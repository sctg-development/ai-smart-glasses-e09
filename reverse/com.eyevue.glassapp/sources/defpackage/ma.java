package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ma implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final CheckBox c;

    @kya
    public final MyEditText d;

    @kya
    public final ImageView e;

    @kya
    public final LinearLayoutCompat f;

    @kya
    public final TextView m;

    private ma(@kya FrameLayout rootView, @kya TextView addName, @kya CheckBox checkbox, @kya MyEditText etPhoneNumber, @kya ImageView ivPhoneClean, @kya LinearLayoutCompat llUserService, @kya TextView skipLogin, @kya TextView tvContent, @kya TextView tvSendSms) {
        this.a = rootView;
        this.b = addName;
        this.c = checkbox;
        this.d = etPhoneNumber;
        this.e = ivPhoneClean;
        this.f = llUserService;
        this.m = skipLogin;
        this.C = tvContent;
        this.F = tvSendSms;
    }

    @kya
    public static ma bind(@kya View rootView) {
        int i = R.id.add_name;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.checkbox;
            CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
            if (checkBox != null) {
                i = R.id.et_phone_number;
                MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                if (myEditText != null) {
                    i = R.id.iv_phone_clean;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.ll_user_service;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.skip_login;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_content;
                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_send_sms;
                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        return new ma((FrameLayout) rootView, textView, checkBox, myEditText, imageView, linearLayoutCompat, textView2, textView3, textView4);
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
    public static ma inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ma inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_login_by_sms, parent, false);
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
