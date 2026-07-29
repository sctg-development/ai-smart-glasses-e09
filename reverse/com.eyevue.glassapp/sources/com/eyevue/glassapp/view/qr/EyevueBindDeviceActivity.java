package com.eyevue.glassapp.view.qr;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.eyevue.common.R;
import com.eyevue.common.bean.ProjectInfoBean;
import com.eyevue.common.bean.authcode.CheckDeviceNameBean;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.database.device.DeviceInfoBean;
import com.eyevue.glassapp.database.device.DeviceListDatabase;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.watchfun.base.BaseActivity;
import defpackage.b24;
import defpackage.ba;
import defpackage.c2d;
import defpackage.e07;
import defpackage.e0b;
import defpackage.e2d;
import defpackage.eoh;
import defpackage.gx2;
import defpackage.hv6;
import defpackage.hvf;
import defpackage.iv6;
import defpackage.ixc;
import defpackage.kxc;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l67;
import defpackage.ld3;
import defpackage.nof;
import defpackage.pv1;
import defpackage.r71;
import defpackage.sn1;
import defpackage.sv1;
import defpackage.wdg;
import defpackage.y6c;
import defpackage.zn0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueBindDeviceActivity extends BaseActivity<ba> implements c2d.b, c2d.d, ixc.b {
    public static final int L = 100;
    public e2d a;
    public sv1 b;
    public kxc c;
    public eoh d;
    public String f;
    public boolean e = false;
    public final BroadcastReceiver m = new a();
    public final nof<r71> C = new nof() { // from class: z95
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$2((r71) obj);
        }
    };
    public TextWatcher F = new b();
    public final nof<b24> H = new nof() { // from class: aa5
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$3((b24) obj);
        }
    };

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            StringBuilder sb = new StringBuilder();
            sb.append("配对成功: action名称 = ");
            sb.append(action);
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction()) && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 10) {
                EyevueBindDeviceActivity.this.getDeviceFail();
            }
        }
    }

    public class b extends ld3 {
        public b() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            super.afterTextChanged(s);
            ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).d.setEnabled(!TextUtils.isEmpty(((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).e.getText().toString().trim()));
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (s.length() > 0) {
                ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).d.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).d.setTextColor(EyevueBindDeviceActivity.this.getColor(R.color.black));
            } else {
                ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).d.setBackgroundResource(R.drawable.bg_btn_main);
                ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).d.setTextColor(EyevueBindDeviceActivity.this.getColor(R.color.color_voice_notes_text));
            }
        }
    }

    public class c implements sn1.a {
        public c() {
        }

        @Override // sn1.a
        public void onOk() {
            EyevueBindDeviceActivity.this.checkAndRequestCameraPermission();
        }
    }

    public class d implements ModBleResponse.OnCustomerListener {
        public d() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnCustomerListener
        public void onCustomer(String customer, String project) {
            EyevueBindDeviceActivity.this.c.requestData(project + customer);
        }
    }

    public class e implements pv1.a {
        public e() {
        }

        @Override // pv1.a
        public void onSettingChanged() {
            EyevueBindDeviceActivity.this.startReceiver();
            EyevueBindDeviceActivity.this.openBluetoothSettings();
            EyevueBindDeviceActivity.this.finish();
        }

        @Override // pv1.a
        public void onSubmit() {
            String strTrim = ((ba) ((BaseActivity) EyevueBindDeviceActivity.this).binding).e.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            EyevueBindDeviceActivity.this.a.requestData(strTrim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndRequestCameraPermission() {
        if (gx2.checkSelfPermission(this, y6c.F) != 0) {
            ActivityCompat.requestPermissions(this, new String[]{y6c.F}, 100);
        } else {
            startScanner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDeviceFail() {
        ((ba) this.binding).f.setImageResource(R.drawable.ic_default_icon);
        ((ba) this.binding).c.setText("");
        ((ba) this.binding).b.setText("");
    }

    private void getDeviceSuccess(BluetoothDevice device) {
        String deviceName = l67.getDeviceName(device);
        hv6.b = device.getAddress();
        hv6.a = deviceName;
        showView();
    }

    private void handleSubmitCodeClick() {
        String strTrim = ((ba) this.binding).e.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        String string = ((ba) this.binding).b.getText().toString();
        this.f = string;
        if (TextUtils.isEmpty(string)) {
            wdg.showToastShort(getString(R.string.eyevue_add_device_dialog_tip));
            return;
        }
        this.a.requestData(strTrim);
        if (this.d == null) {
            this.d = new eoh(this);
        }
        this.d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        toCustomCaptureActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        handleSubmitCodeClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(r71 r71Var) {
        String str = r71Var.a;
        str.hashCode();
        if (str.equals(r71.f)) {
            AiWebSocketManager.getInstance().stopAi();
            getDeviceFail();
        } else if (str.equals(r71.e)) {
            getDeviceSuccess(r71Var.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(b24 b24Var) {
        int i = b24Var.a;
        if (i == 3 || i == 1) {
            showView();
        }
    }

    private void saveProjectInfoToDb(ProjectInfoBean projectInfo) {
        String string = hv6.a;
        String str = hv6.b;
        if (TextUtils.isEmpty(string)) {
            string = ((ba) this.binding).c.getText().toString();
        }
        String str2 = string;
        if (TextUtils.isEmpty(str)) {
            str = this.f;
        }
        String string2 = TextUtils.isEmpty(str) ? ((ba) this.binding).b.getText().toString() : str;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(string2) || !BluetoothUtil.isValidBluetoothAddress(string2)) {
            return;
        }
        DeviceListDatabase.getDatabase(this).getDeviceListDao().insert(new DeviceInfoBean(str2, string2, projectInfo.getProjectFunctionType(), projectInfo.getProjectCompatibleSdk(), projectInfo.getSpeechProvider(), projectInfo.getTranslationProvider(), projectInfo.getTtsProvider(), iv6.l, projectInfo.isSupportLimitChinaModel(), e07.toJson(projectInfo)));
    }

    private void showCameraPermissionDialog() {
        if (this.e) {
            wdg.showToastShort(getString(R.string.eyevue_permission_system_set));
        } else {
            new sn1(this, new c()).show();
        }
    }

    private void showCheckDeviceNameDialog(List<String> deviceNames) {
        new pv1(this, (deviceNames == null || deviceNames.isEmpty()) ? "" : TextUtils.join("，", deviceNames), new e()).show();
    }

    private void showView() {
        String str = hv6.a;
        this.f = hv6.b;
        String str2 = hv6.c;
        if (TextUtils.isEmpty(str2)) {
            ((ba) this.binding).f.setImageResource(R.drawable.ic_default_icon);
        } else {
            ((ba) this.binding).f.showHomeImg(str2);
        }
        if (TextUtils.isEmpty(str)) {
            ((ba) this.binding).c.setText("");
        } else {
            ((ba) this.binding).c.setText(str);
        }
        if (TextUtils.isEmpty(this.f)) {
            ((ba) this.binding).b.setText("");
        } else {
            ((ba) this.binding).b.setText(this.f);
        }
    }

    private void startScanner() {
        new IntentIntegrator(this).setDesiredBarcodeFormats("QR_CODE").setCameraId(0).setBeepEnabled(true).setBarcodeImageEnabled(false).setCaptureActivity(EyevueQrCaptureActivity.class).initiateScan();
    }

    private void toCustomCaptureActivity() {
        if (gx2.checkSelfPermission(this, y6c.F) == 0) {
            startScanner();
        } else {
            showCameraPermissionDialog();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        e0b.defaultCenter().subscribeStrongly(r71.class, this.C);
        this.b = new sv1(this);
        this.c = new kxc(this);
        this.a = new e2d(this);
        ((ba) this.binding).F.setTitle(R.string.eyevue_binding_device, this);
        ((ba) this.binding).F.hideBottomLine();
        ((ba) this.binding).e.addTextChangedListener(this.F);
        ((ba) this.binding).C.setOnClickListener(new View.OnClickListener() { // from class: x95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((ba) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: y95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        showView();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @l1b Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        IntentResult activityResult = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (activityResult == null) {
            super.onActivityResult(requestCode, resultCode, data);
        } else if (activityResult.getContents() == null) {
            wdg.showToastShort(getString(R.string.eyevue_scan_qr_code_error));
        } else {
            ((ba) this.binding).e.setText(activityResult.getContents());
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(r71.class, this.C);
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
    }

    @Override // c2d.b, c2d.d
    public void onGetDataFail(int code, String msg) {
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        wdg.showToastShort(msg);
    }

    @Override // c2d.d
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        StringBuilder sb = new StringBuilder();
        sb.append("status =");
        sb.append(status);
        ModUtils.sendViaBle().getCustomer();
        ModUtils.modBleResponse().setOnCustomerListener(new d());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == 0) {
                startScanner();
                return;
            }
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this, y6c.F)) {
                this.e = true;
            }
            wdg.showToastShort(getString(R.string.eyevue_permission_system_set));
        }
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

    public void openBluetoothSettings() {
        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        intent.addFlags(268435456);
        startActivity(intent);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ba getViewBinding() {
        return ba.inflate(getLayoutInflater());
    }

    public void startReceiver() {
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        registerReceiver(this.m, intentFilter);
    }

    @Override // c2d.b
    public void onGetDataSuccess(CheckDeviceNameBean deviceNameVO, boolean isCache, boolean isRefresh) {
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        boolean zIsPassed = deviceNameVO.isPassed();
        List<String> deviceNames = deviceNameVO.getDeviceNames();
        if (zIsPassed) {
            String strTrim = ((ba) this.binding).e.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            this.a.requestData(strTrim);
            return;
        }
        showCheckDeviceNameDialog(deviceNames);
    }

    @Override // ixc.b
    public void onGetDataFail() {
        finish();
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
    }

    @Override // ixc.b
    public void onGetDataSuccess(ProjectInfoBean projectInfo, boolean isCache, boolean isRefresh) {
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (projectInfo != null) {
            hv6.e = projectInfo.isSupportAi();
            hv6.g = projectInfo.isSupportDoubleHeadset();
            hv6.h = projectInfo.isSupportSimultaneousInterpretation();
            hv6.d = projectInfo.isSupportTranslation();
            hv6.f = projectInfo.isSupportHeadsetMobile();
            hv6.o = projectInfo.isExceptionCode();
            hv6.q = projectInfo.getExceptionMsg();
            hv6.p = projectInfo.getProjectType();
            hv6.i = projectInfo.isSupportFreeTalk();
            hv6.j = projectInfo.isSupportVoiceNote();
            hv6.k = projectInfo.isSupportPhotoTranslation();
            hv6.l = projectInfo.isSupportVideoTranslation();
            hv6.r = projectInfo.getAuthCode();
            hv6.y = projectInfo.getSpeechProvider();
            hv6.z = projectInfo.getTranslationProvider();
            hv6.A = projectInfo.getTtsProvider();
            iv6.g = projectInfo.isSupportTextTranslation();
            iv6.b = projectInfo.getProjectFunctionType();
            iv6.c = projectInfo.getProjectCompatibleSdk();
            iv6.d = projectInfo.getAiModelAwakening();
            iv6.f = true;
            iv6.j = projectInfo.isSupportVoiceNotesV1();
            iv6.E = projectInfo.getOfflineCommands();
            iv6.F = projectInfo.getAiModelAwakening();
            if (!TextUtils.isEmpty(projectInfo.getAiModelRoleId())) {
                iv6.o = Integer.parseInt(projectInfo.getAiModelRoleId());
            }
            iv6.p = projectInfo.getAiModelRoleName();
            iv6.e = projectInfo.getUseInstructionCode();
            if (hv6.o == 0 && !TextUtils.isEmpty(hv6.r)) {
                iv6.k = projectInfo.isSupportLimitChinaModel();
            }
            iv6.J = projectInfo.getSupportCloseLive();
            iv6.K = projectInfo.getSupportLiveHorizontal();
            if (!TextUtils.isEmpty(projectInfo.getRealtimeProvider())) {
                iv6.l = Integer.parseInt(projectInfo.getRealtimeProvider());
            }
            String imageUrl = projectInfo.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                hv6.c = imageUrl;
            }
            saveProjectInfoToDb(projectInfo);
            hvf hvfVar = new hvf();
            hvfVar.a = 1;
            e0b.defaultCenter().publish(hvfVar);
            b24 b24Var = new b24();
            b24Var.a = 2;
            e0b.defaultCenter().publish(b24Var);
            wdg.showToastShort(getString(R.string.eyevue_binding_device_success));
            finish();
        }
    }
}
