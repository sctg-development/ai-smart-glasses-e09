package com.eyevue.glassapp.view.setting;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.watchfun.base.BaseActivity;
import defpackage.ax4;
import defpackage.d59;
import defpackage.kxd;
import defpackage.nrf;
import defpackage.u69;
import defpackage.ua;
import defpackage.z69;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueSettingActivity extends BaseActivity<ua> implements View.OnClickListener, u69.h {
    public z69 a;

    public class a implements d59.c {
        public a() {
        }

        @Override // d59.c
        public void onAgree() {
            EyevueSettingActivity.this.a.requestData();
        }

        @Override // d59.c
        public void onDisagree() {
        }
    }

    private void showDialog(String title, String content) {
        new d59(this, title, content, new a()).show();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ua getViewBinding() {
        return ua.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        ((ua) this.binding).e.setTitle(R.string.account_and_security, this);
        ((ua) this.binding).e.hideBottomLine();
        ((ua) this.binding).f.setOnClickListener(this);
        ((ua) this.binding).d.setOnClickListener(this);
        if (TextUtils.isEmpty(kxd.getInstance().getString("KEY_TOKEN"))) {
            ((ua) this.binding).c.setEnabled(false);
            ((ua) this.binding).c.setTextColor(getColor(R.color.gray_8B8B8B));
            ((ua) this.binding).b.setEnabled(false);
            ((ua) this.binding).b.setTextColor(getColor(R.color.gray_8B8B8B));
            return;
        }
        this.a = new z69(this);
        ((ua) this.binding).c.setOnClickListener(this);
        ((ua) this.binding).b.setOnClickListener(this);
        kxd.getInstance().putBoolean("SP_KEY_LOGIN_SKIP", false);
    }

    @Override // android.view.View.OnClickListener
    @nrf({"NonConstantResourceId"})
    public void onClick(View v) {
        if (v.getId() == R.id.privacy_agreement) {
            Bundle bundle = new Bundle();
            Intent intent = new Intent(this, (Class<?>) EyevueStatementActivity.class);
            bundle.putBoolean("isUserAgreement", false);
            bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        if (v.getId() == R.id.tv_user_agreement) {
            Bundle bundle2 = new Bundle();
            Intent intent2 = new Intent(this, (Class<?>) EyevueStatementActivity.class);
            bundle2.putBoolean("isUserAgreement", true);
            bundle2.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
            intent2.putExtras(bundle2);
            startActivity(intent2);
            return;
        }
        if (v.getId() == R.id.log_off) {
            showDialog(getString(R.string.eyevue_log_off), getString(R.string.eyevue_log_off_dialog));
        } else if (v.getId() == R.id.log_out) {
            showDialog(getString(R.string.eyevue_log_out), getString(R.string.eyevue_log_out_dialog));
        }
    }

    @Override // u69.h
    public void onGetDataFail(int code, String msg) {
        StringBuilder sb = new StringBuilder();
        sb.append(ax4.e);
        sb.append(code);
    }

    @Override // u69.h
    public void onGetDataSuccess(int code) {
        StringBuilder sb = new StringBuilder();
        sb.append("setDataSuccess code");
        sb.append(code);
        if (code == 200) {
            kxd.getInstance().putString("SP_KEY_REFRESH_TOKEN", "");
            kxd.getInstance().putString("KEY_TOKEN", "");
            kxd.getInstance().putString("KEY_LOGIN_EMAIL", "");
            if (TextUtils.isEmpty(kxd.getInstance().getString("KEY_TOKEN"))) {
                ((ua) this.binding).c.setEnabled(false);
                ((ua) this.binding).c.setTextColor(getColor(R.color.gray_8B8B8B));
                ((ua) this.binding).b.setEnabled(false);
                ((ua) this.binding).b.setTextColor(getColor(R.color.gray_8B8B8B));
            }
        }
    }
}
