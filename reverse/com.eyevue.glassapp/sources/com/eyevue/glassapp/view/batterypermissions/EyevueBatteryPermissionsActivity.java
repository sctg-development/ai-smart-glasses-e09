package com.eyevue.glassapp.view.batterypermissions;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.glassapp.utils.BatteryOptimization.BatteryOptimizationCallback;
import com.eyevue.glassapp.utils.BatteryOptimization.BatteryOptimizationUtils;
import com.watchfun.base.BaseActivity;
import defpackage.aa;
import defpackage.l1b;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueBatteryPermissionsActivity extends BaseActivity<aa> {
    public BatteryOptimizationCallback a = new b();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EyevueBatteryPermissionsActivity.this.startActivity(new Intent(EyevueBatteryPermissionsActivity.this, (Class<?>) EyevuePhoneListActivity.class));
        }
    }

    public class b implements BatteryOptimizationCallback {
        public b() {
        }

        @Override // com.eyevue.glassapp.utils.BatteryOptimization.BatteryOptimizationCallback
        public void onResult(boolean isSuccess, int requestCode) {
            EyevueBatteryPermissionsActivity.this.updateBatteryOptimizationText(isSuccess);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListeners$0(View view) {
        BatteryOptimizationUtils.requestIgnoreBatteryOptimizations(this, this.a);
    }

    private void setOnClickListeners() {
        ((aa) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: w95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setOnClickListeners$0(view);
            }
        });
        ((aa) this.binding).b.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBatteryOptimizationText(boolean isSet) {
        ((aa) this.binding).f.setText(isSet ? R.string.already_set : R.string.to_setting);
        ((aa) this.binding).f.setBackgroundResource(isSet ? R.drawable.bg_btn_set_sure : R.drawable.bg_btn_set_nol);
        ((aa) this.binding).f.setTextColor(Color.parseColor(isSet ? "#576061" : "#000000"));
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public aa getViewBinding() {
        return aa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        ((aa) this.binding).d.setTitle(R.string.background_permission_settings, this);
        ((aa) this.binding).d.hideBottomLine();
        updateBatteryOptimizationText(BatteryOptimizationUtils.isIgnoringBatteryOptimizations(this));
        setOnClickListeners();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @l1b Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        BatteryOptimizationUtils.handleActivityResult(requestCode, resultCode, data, this);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }
}
