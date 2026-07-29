package com.eyevue.glassapp.view.setting;

import android.app.Activity;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.watchfun.base.BaseActivity;
import defpackage.b15;
import defpackage.ca;
import defpackage.hv6;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueDeviceAboutActivity extends BaseActivity<ca> {

    public class a implements ModBleResponse.OnDeviceInfoListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDeviceInfo$0(String str, String str2, String str3) {
            ((ca) ((BaseActivity) EyevueDeviceAboutActivity.this).binding).L.setText(b15.X4 + str);
            ((ca) ((BaseActivity) EyevueDeviceAboutActivity.this).binding).Z.setText(b15.X4 + str2);
            ((ca) ((BaseActivity) EyevueDeviceAboutActivity.this).binding).Y.setText(b15.X4 + str3);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnDeviceInfoListener
        public void onDeviceInfo(final String btVersion, final String ispVersion, final String deviceVersion) {
            EyevueDeviceAboutActivity.this.runOnUiThread(new Runnable() { // from class: ba5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDeviceInfo$0(btVersion, ispVersion, deviceVersion);
                }
            });
        }
    }

    public class b implements ModBleResponse.OnCustomerListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCustomer$0(String str, String str2) {
            ((ca) ((BaseActivity) EyevueDeviceAboutActivity.this).binding).M.setText(str + str2 + "");
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnCustomerListener
        public void onCustomer(final String customer, final String project) {
            EyevueDeviceAboutActivity.this.runOnUiThread(new Runnable() { // from class: ca5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onCustomer$0(project, customer);
                }
            });
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ca getViewBinding() {
        return ca.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setStatusBarLightMode((Activity) this, false);
        ((ca) this.binding).H.setTitle(getString(R.string.eyevue_device_info));
        ((ca) this.binding).H.hideBottomLine();
        ((ca) this.binding).Q.setText(hv6.a + "");
        ((ca) this.binding).g1.setText(hv6.b + "");
        ModUtils.sendViaBle().appGetDevicdInfo();
        ModUtils.modBleResponse().setOnDeviceInfoListener(new a());
        ModUtils.sendViaBle().getCustomer();
        ModUtils.modBleResponse().setOnCustomerListener(new b());
    }
}
