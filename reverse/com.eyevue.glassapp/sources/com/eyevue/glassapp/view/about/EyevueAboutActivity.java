package com.eyevue.glassapp.view.about;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.setting.EyevueDeviceAboutActivity;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.watchfun.base.BaseActivity;
import com.watchfun.theme.a;
import defpackage.f9h;
import defpackage.v9;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueAboutActivity extends BaseActivity<v9> implements View.OnClickListener {
    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public v9 getViewBinding() {
        return v9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        ((v9) this.binding).d.setTitle(R.string.eyevue_mine_about, this);
        ((v9) this.binding).d.hideBottomLine();
        ((v9) this.binding).e.setText(getString(R.string.app_name));
        ((v9) this.binding).f.setText("V " + f9h.getVersion(this));
        ((v9) this.binding).m.setOnClickListener(this);
        ((v9) this.binding).c.setOnClickListener(this);
        ((v9) this.binding).b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.privacy_agreement) {
            Bundle bundle = new Bundle();
            Intent intent = new Intent(this, (Class<?>) EyevueStatementActivity.class);
            bundle.putBoolean("isUserAgreement", false);
            bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        if (view.getId() != R.id.tv_user_agreement) {
            if (view.getId() == com.eyevue.glassapp.R.id.about_device) {
                startActivity(new Intent(this, (Class<?>) EyevueDeviceAboutActivity.class));
            }
        } else {
            Bundle bundle2 = new Bundle();
            Intent intent2 = new Intent(this, (Class<?>) EyevueStatementActivity.class);
            bundle2.putBoolean("isUserAgreement", true);
            bundle2.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
            intent2.putExtras(bundle2);
            startActivity(intent2);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }
}
