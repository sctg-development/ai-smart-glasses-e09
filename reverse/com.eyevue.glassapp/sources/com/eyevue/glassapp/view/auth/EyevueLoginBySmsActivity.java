package com.eyevue.glassapp.view.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.EditText;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.MainActivity;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.watchfun.base.BaseActivity;
import defpackage.kxd;
import defpackage.kya;
import defpackage.ld3;
import defpackage.ma;
import defpackage.st2;
import defpackage.w69;
import defpackage.wdg;
import defpackage.ye6;
import defpackage.ykf;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueLoginBySmsActivity extends BaseActivity<ma> {
    public int a;
    public int b;
    public final View.OnFocusChangeListener c = new f();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kxd.getInstance().putBoolean("SP_KEY_LOGIN_SKIP", true);
            kxd.getInstance().putString("KEY_LOGIN_MOBILE", "");
            if (EyevueLoginBySmsActivity.this.a == 1) {
                EyevueLoginBySmsActivity.this.toHomeActivity();
            } else if (EyevueLoginBySmsActivity.this.a != 2) {
                EyevueLoginBySmsActivity.this.finish();
            } else {
                kxd.getInstance().putBoolean("SP_KEY_TRANS_LOGIN_SKIP", true);
                EyevueLoginBySmsActivity.this.toAiTransActivity();
            }
        }
    }

    public class b extends ld3 {
        public b() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (count > 0) {
                ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).F.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).F.setTextColor(EyevueLoginBySmsActivity.this.getColor(R.color.black));
            } else {
                ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).F.setBackgroundResource(R.drawable.bg_btn_main);
                ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).F.setTextColor(EyevueLoginBySmsActivity.this.getColor(R.color.color_main_text));
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).c.isChecked()) {
                wdg.showToastLong(EyevueLoginBySmsActivity.this.getString(R.string.eyevue_check_user_privacy));
                return;
            }
            String strTrim = ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).d.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                wdg.showToastShort(EyevueLoginBySmsActivity.this.getString(R.string.eyevue_hint_input_phone_number));
            } else if (ye6.checkPhoneNumber(strTrim)) {
                EyevueLoginBySmsActivity.this.toVerification(strTrim);
            } else {
                EyevueLoginBySmsActivity eyevueLoginBySmsActivity = EyevueLoginBySmsActivity.this;
                eyevueLoginBySmsActivity.showEditError(((ma) ((BaseActivity) eyevueLoginBySmsActivity).binding).d, EyevueLoginBySmsActivity.this.getString(R.string.eyevue_phone_tips_format_err));
            }
        }
    }

    public class d extends ClickableSpan {
        public d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueLoginBySmsActivity.this.onUserService();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueLoginBySmsActivity.this.getResources().getColor(R.color.color_main_text));
            ds.setUnderlineText(false);
        }
    }

    public class e extends ClickableSpan {
        public e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueLoginBySmsActivity.this.onPrivacyPolicy();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueLoginBySmsActivity.this.getResources().getColor(R.color.color_main_text));
            ds.setUnderlineText(false);
        }
    }

    public class f implements View.OnFocusChangeListener {
        public f() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            if (hasFocus || v != ((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).d || ye6.checkPhoneNumber(((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).d.getText().toString().trim()) || ykf.isEmpty(((ma) ((BaseActivity) EyevueLoginBySmsActivity.this).binding).d.getText().toString().trim())) {
                return;
            }
            EyevueLoginBySmsActivity eyevueLoginBySmsActivity = EyevueLoginBySmsActivity.this;
            eyevueLoginBySmsActivity.showEditError(((ma) ((BaseActivity) eyevueLoginBySmsActivity).binding).d, EyevueLoginBySmsActivity.this.getString(R.string.eyevue_phone_tips_format_err));
        }
    }

    private void initUserServiceView() {
        String string = getString(R.string.eyevue_privacy_tip_content);
        String string2 = getString(R.string.eyevue_user_service_name);
        int iIndexOf = string.indexOf(string2);
        int length = string2.length() + iIndexOf;
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new d(), iIndexOf, length, 33);
        String string3 = getString(R.string.eyevue_privacy_policy_name);
        int iIndexOf2 = string.indexOf(string3);
        spannableString.setSpan(new e(), iIndexOf2, string3.length() + iIndexOf2, 33);
        ((ma) this.binding).C.append(spannableString);
        ((ma) this.binding).C.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        ((ma) this.binding).d.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPrivacyPolicy() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", false);
        bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUserService() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", true);
        bundle.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditError(EditText editText, String error) {
        if (editText == null) {
            return;
        }
        editText.setError(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toAiTransActivity() {
        startActivity(new Intent(this, w69.getActivityClassByCode(this.b)));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toHomeActivity() {
        kxd.getInstance().putBoolean("KEY_RETRY_CONNECT_FIRST", true);
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toVerification(String mobile) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) EyevueVerificationSmsActivity.class);
        bundle.putString("mobile", mobile);
        bundle.putInt(st2.a, this.a);
        bundle.putInt(st2.b, this.b);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
        } else {
            this.a = intent.getIntExtra(st2.a, 0);
            this.b = intent.getIntExtra(st2.b, 0);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        initUserServiceView();
        ((ma) this.binding).m.setOnClickListener(new a());
        ((ma) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: vb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((ma) this.binding).d.setOnFocusChangeListener(this.c);
        ((ma) this.binding).d.addTextChangedListener(new b());
        ((ma) this.binding).F.setOnClickListener(new c());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ma getViewBinding() {
        return ma.inflate(getLayoutInflater());
    }
}
