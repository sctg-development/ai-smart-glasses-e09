package com.eyevue.glassapp.view.language;

import android.app.Activity;
import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.view.splash.EyevueSplashActivity;
import com.watchfun.base.BaseActivity;
import com.watchfun.theme.a;
import defpackage.ih8;
import defpackage.iv6;
import defpackage.ja;
import defpackage.lh8;
import defpackage.nh8;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueLanguageActivity extends BaseActivity<ja> {
    public boolean a;

    private static void killProcess() {
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(int[] iArr, int i) {
        updateLanguage(iArr[i]);
    }

    private void updateLanguage(int tag) {
        String code;
        ih8[] ih8VarArrValues = ih8.values();
        int length = ih8VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                code = null;
                break;
            }
            ih8 ih8Var = ih8VarArrValues[i];
            if (tag == ih8Var.getStringResId()) {
                code = ih8Var.getCode();
                break;
            }
            i++;
        }
        Log.e("ContentValues", "setLanguage: " + code + "," + code);
        nh8.changeLanguage(this, code, "");
        if (iv6.B && ModUtils.bleCore.isConnected() && !this.a) {
            this.a = true;
            String string = getResources().getConfiguration().locale.toString();
            if ((TextUtils.isEmpty(code) || !(code.contains("ch") || code.contains("zh"))) && !(!TextUtils.isEmpty(code) && code.contains("default") && string.contains("zh"))) {
                ModUtils.sendViaBle().setOfflineLanguage(Command.Param.OFFLINE_LANGUAGE_EN);
            } else {
                ModUtils.sendViaBle().setOfflineLanguage(Command.Param.OFFLINE_LANGUAGE_ZH);
            }
        }
        recreate();
        Intent intent = new Intent(this, (Class<?>) EyevueSplashActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
        finish();
        killProcess();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ja getViewBinding() {
        return ja.inflate(getLayoutInflater());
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
        nh8.setLanguage(this);
        ((ja) this.binding).c.setTitle(R.string.text_select_language, this);
        ((ja) this.binding).c.hideBottomLine();
        final int[] iArr = new int[ih8.values().length];
        for (int i = 0; i < ih8.values().length; i++) {
            iArr[i] = ih8.values()[i].getStringResId();
        }
        lh8 lh8Var = new lh8(this);
        lh8Var.setData(iArr);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        ((ja) this.binding).b.setLayoutManager(linearLayoutManager);
        ((ja) this.binding).b.setAdapter(lh8Var);
        lh8Var.setOnItemClickListener(new lh8.c() { // from class: nb5
            @Override // lh8.c
            public final void click(int i2) {
                this.a.lambda$initView$0(iArr, i2);
            }
        });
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
