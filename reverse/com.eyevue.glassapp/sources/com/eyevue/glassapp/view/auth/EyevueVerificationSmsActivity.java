package com.eyevue.glassapp.view.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.common.bean.SmsCounter;
import com.eyevue.common.bean.login.UserTokenBean;
import com.eyevue.common.widget.verification.VerificationCodeView;
import com.eyevue.glassapp.view.MainActivity;
import com.watchfun.base.BaseActivity;
import defpackage.eoh;
import defpackage.kxd;
import defpackage.s5f;
import defpackage.st2;
import defpackage.t69;
import defpackage.u69;
import defpackage.w32;
import defpackage.w69;
import defpackage.wdg;
import defpackage.ya;
import defpackage.ye6;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueVerificationSmsActivity extends BaseActivity<ya> implements u69.p, u69.f, VerificationCodeView.c {
    public String C;
    public t69 a;
    public s5f b;
    public CountDownTimer c;
    public eoh d;
    public SmsCounter e;
    public int f;
    public int m;

    public class a extends CountDownTimer {
        public a(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Log.i("sms", "-onFinish- ");
            SmsCounter smsCounter = new SmsCounter(0, 0);
            EyevueVerificationSmsActivity.this.c = null;
            EyevueVerificationSmsActivity.this.showSmsCounterUI(smsCounter);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            EyevueVerificationSmsActivity.this.showSmsCounterUI(new SmsCounter(1, (int) (millisUntilFinished / 1000)));
        }
    }

    private void handleSendSmsCodeClick() {
        if (!ye6.checkPhoneNumber(this.C) && !ye6.checkEmail(this.C)) {
            wdg.showToastShort(getString(R.string.eyevue_phone_tips_format_err));
            return;
        }
        SmsCounter smsCounter = this.e;
        if (smsCounter == null || smsCounter.getOp() == 0) {
            this.b.requestData(this.C);
            startCountDownActual();
        }
    }

    public static String hideMiddlePhone(String phone) {
        if (phone == null || phone.length() != 11) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        handleSendSmsCodeClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSmsCounterUI(SmsCounter counter) {
        this.e = counter;
        int op = counter.getOp();
        if (op == 0) {
            ((ya) this.binding).d.setText(getString(R.string.eyevue_send_sms_code));
            ((ya) this.binding).d.setEnabled(true);
            return;
        }
        if (op == 1) {
            ((ya) this.binding).d.setTextColor(getResources().getColor(R.color.base_purple));
            ((ya) this.binding).d.setEnabled(false);
            String str = Math.round(counter.getTime()) + w32.h;
            StringBuilder sb = new StringBuilder();
            sb.append("-onCountDown- timeFormat = ");
            sb.append(str);
            ((ya) this.binding).d.setText(getString(R.string.eyevue_resend_sms_code, str));
            return;
        }
        if (op == 2) {
            if (this.d == null) {
                this.d = new eoh(this);
            }
            this.d.show();
        } else if (op == 3 || op == 4) {
            eoh eohVar = this.d;
            if (eohVar != null) {
                eohVar.dismiss();
            }
            this.e = new SmsCounter(0, 0);
        }
    }

    private void startCountDownActual() {
        showSmsCounterUI(new SmsCounter(1, 60));
        a aVar = new a(60000, 1000L);
        this.c = aVar;
        aVar.start();
    }

    private void toAiTransActivity() {
        startActivity(new Intent(this, w69.getActivityClassByCode(this.m)));
        finish();
    }

    private void toHomeActivity() {
        kxd.getInstance().putBoolean("KEY_RETRY_CONNECT_FIRST", true);
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ya getViewBinding() {
        return ya.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        this.C = intent.getStringExtra("mobile");
        this.f = intent.getIntExtra(st2.a, 0);
        this.m = intent.getIntExtra(st2.b, 0);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        this.a = new t69(this);
        this.b = new s5f(this);
        ((ya) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: bd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((ya) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: cd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((ya) this.binding).e.setText(getString(R.string.verify_code_sent, hideMiddlePhone(this.C)));
        ((ya) this.binding).f.setOnCodeFinishListener(this);
        ((ya) this.binding).d.performClick();
    }

    @Override // com.eyevue.common.widget.verification.VerificationCodeView.c
    public void onComplete(View view, String content) {
        if (TextUtils.isEmpty(content)) {
            wdg.showToastShort(getString(R.string.eyevue_sms_code_tips_empty));
            return;
        }
        this.a.requestData(this.C, content);
        if (this.d == null) {
            this.d = new eoh(this);
        }
        this.d.show();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // u69.f
    public void onGetDataFail(int code, String msg) {
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        wdg.showToastLong(msg);
    }

    @Override // u69.p
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        showSmsCounterUI(new SmsCounter(3, 0));
    }

    @Override // com.eyevue.common.widget.verification.VerificationCodeView.c
    public void onTextChange(View view, String content) {
    }

    @Override // u69.f
    public void onGetDataSuccess(UserTokenBean userInfo, boolean isCache, boolean isRefresh) {
        if (userInfo != null) {
            eoh eohVar = this.d;
            if (eohVar != null) {
                eohVar.dismiss();
            }
            kxd.getInstance().putString("KEY_LOGIN_MOBILE", this.C);
            kxd.getInstance().putString("KEY_TOKEN", userInfo.getAccessToken());
            kxd.getInstance().putString("SP_KEY_REFRESH_TOKEN", userInfo.getRefreshToken());
            com.blankj.utilcode.util.a.finishActivity((Class<? extends Activity>) EyevueLoginBySmsActivity.class);
            int i = this.f;
            if (i == 1) {
                toHomeActivity();
            } else if (i == 2) {
                toAiTransActivity();
            } else {
                finish();
            }
        }
    }

    @Override // u69.p
    public void onGetDataFail() {
        showSmsCounterUI(new SmsCounter(4, 0));
    }
}
