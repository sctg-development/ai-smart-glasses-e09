package com.eyevue.glassapp.view.setting;

import android.app.Activity;
import android.app.ComponentCaller;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.bean.DeviceSettingBean;
import com.eyevue.common.bean.ota.OtaBean;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.database.device.DeviceInfoBean;
import com.eyevue.glassapp.database.device.DeviceListDatabase;
import com.eyevue.glassapp.view.setting.EyevueDeviceSettingActivity;
import com.watchfun.base.BaseActivity;
import defpackage.b15;
import defpackage.dhd;
import defpackage.e0b;
import defpackage.ea;
import defpackage.frb;
import defpackage.hv6;
import defpackage.id9;
import defpackage.iv6;
import defpackage.j43;
import defpackage.jrb;
import defpackage.kxd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mrb;
import defpackage.nof;
import defpackage.o24;
import defpackage.q59;
import defpackage.r71;
import defpackage.zn0;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueDeviceSettingActivity extends BaseActivity<ea> implements frb.b {
    public static final String n1 = "EyevueDeviceSettingActivity";
    public byte C;
    public boolean F;
    public String H;
    public mrb L;
    public String M;
    public String N;
    public jrb X;
    public String Z;
    public List<DeviceSettingBean> b;
    public List<DeviceSettingBean> c;
    public int d;
    public dhd e;
    public boolean f;
    public boolean h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public dhd l1;
    public boolean m;
    public final String a = "customer_code";
    public String Q = "";
    public int Y = 0;
    public String g1 = "";
    public final nof<r71> m1 = new nof() { // from class: pa5
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$1((r71) obj);
        }
    };

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.F = !eyevueDeviceSettingActivity.F;
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).f.setImageResource(EyevueDeviceSettingActivity.this.F ? R.drawable.ic_select : R.drawable.ic_unselect);
            id9.a.putBoolean(id9.a.b, EyevueDeviceSettingActivity.this.F);
        }
    }

    public class a0 implements View.OnClickListener {
        public a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.showVideoDirectionDialog();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.k1 = !eyevueDeviceSettingActivity.k1;
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).d.setImageResource(EyevueDeviceSettingActivity.this.k1 ? R.drawable.ic_select : R.drawable.ic_unselect);
            id9.a.putBoolean(id9.a.c, EyevueDeviceSettingActivity.this.k1);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if ((TextUtils.isEmpty(EyevueDeviceSettingActivity.this.M) && TextUtils.isEmpty(EyevueDeviceSettingActivity.this.Z)) || TextUtils.isEmpty(EyevueDeviceSettingActivity.this.N)) {
                EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
                eyevueDeviceSettingActivity.showOtaTipDialog(eyevueDeviceSettingActivity.getString(R.string.string_system_update), EyevueDeviceSettingActivity.this.getString(R.string.string_glass_system_is_new));
                return;
            }
            if (TextUtils.isEmpty(hv6.b) || !ModUtils.bleCore.isConnected()) {
                ToastUtils.showShort(EyevueDeviceSettingActivity.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity2 = EyevueDeviceSettingActivity.this;
            if (eyevueDeviceSettingActivity2.Y >= 10) {
                eyevueDeviceSettingActivity2.M = "";
            }
            if (iv6.r) {
                EyevueDeviceSettingActivity eyevueDeviceSettingActivity3 = EyevueDeviceSettingActivity.this;
                EyevueTOtaActivity.startActivity(eyevueDeviceSettingActivity3, 100, eyevueDeviceSettingActivity3.Z, EyevueDeviceSettingActivity.this.M, EyevueDeviceSettingActivity.this.N, EyevueDeviceSettingActivity.this.Q);
            } else {
                EyevueDeviceSettingActivity eyevueDeviceSettingActivity4 = EyevueDeviceSettingActivity.this;
                EyevueOtaActivity.startActivity(eyevueDeviceSettingActivity4, 100, eyevueDeviceSettingActivity4.Z, EyevueDeviceSettingActivity.this.M, EyevueDeviceSettingActivity.this.N, EyevueDeviceSettingActivity.this.Q);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.h1 = !eyevueDeviceSettingActivity.h1;
            kxd.getInstance().putBoolean(iv6.q, EyevueDeviceSettingActivity.this.h1);
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).C.setImageResource(EyevueDeviceSettingActivity.this.h1 ? R.drawable.ic_select : R.drawable.ic_unselect);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.i1 = !eyevueDeviceSettingActivity.i1;
            ModUtils.sendViaBle().setVoiceAssistantStatus(EyevueDeviceSettingActivity.this.i1, EyevueDeviceSettingActivity.this.j1);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.j1 = !eyevueDeviceSettingActivity.j1;
            ModUtils.sendViaBle().setVoiceAssistantStatus(EyevueDeviceSettingActivity.this.i1, EyevueDeviceSettingActivity.this.j1);
        }
    }

    public class g implements ModBleResponse.OnVideoTimeListener {
        public g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVideoTime$0(int i) {
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).t1.setText(i + "min");
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnVideoTimeListener
        public void onVideoTime(int time) {
            EyevueDeviceSettingActivity.this.d = time;
            final int i = time / 60;
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: ra5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onVideoTime$0(i);
                }
            });
            EyevueDeviceSettingActivity.this.showSettingSuccess();
        }
    }

    public class h implements ModBleResponse.OnRecoverFactoryListener {
        public h() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnRecoverFactoryListener
        public void onRecoverFactory() {
            if (EyevueDeviceSettingActivity.this.isDestroyed()) {
                return;
            }
            EyevueDeviceSettingActivity.this.finish();
        }
    }

    public class i implements ModBleResponse.OnWearListener {
        public i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onWear$0() {
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).F.setImageResource(EyevueDeviceSettingActivity.this.f ? R.drawable.ic_select : R.drawable.ic_unselect);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWearListener
        public void onWear(boolean isWear) {
            EyevueDeviceSettingActivity.this.f = isWear;
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: sa5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onWear$0();
                }
            });
            EyevueDeviceSettingActivity.this.showSettingSuccess();
        }
    }

    public class j implements ModBleResponse.OnDirectionListener {
        public j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDirection$0(byte b) {
            EyevueDeviceSettingActivity.this.C = b;
            if (b == Command.Param.CAMERA_VERTICAL) {
                ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).s1.setText(EyevueDeviceSettingActivity.this.getString(R.string.string_video_vertical));
            } else if (b == Command.Param.CAMERA_HORIZONTAL) {
                ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).s1.setText(EyevueDeviceSettingActivity.this.getString(R.string.string_video_horizontal));
            }
            EyevueDeviceSettingActivity.this.showSettingSuccess();
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnDirectionListener
        public void onDirection(final byte direction) {
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: ta5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDirection$0(direction);
                }
            });
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            int i = eyevueDeviceSettingActivity.Y + 1;
            eyevueDeviceSettingActivity.Y = i;
            if (i >= 5 && i < 10) {
                ((ea) ((BaseActivity) eyevueDeviceSettingActivity).binding).i1.setVisibility(0);
                return;
            }
            if (i >= 10) {
                String string = kxd.getInstance().getString("customer_code", "");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ToastUtils.showShort("COMPULSORY OTA / 强制OTA");
                EyevueDeviceSettingActivity.this.H = "1.0.0";
                EyevueDeviceSettingActivity.this.L.requestData(EyevueDeviceSettingActivity.this.H, string);
            }
        }
    }

    public class l implements ModBleResponse.OnVoiceAssistantStatusListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVoiceAssistantDisable$0(boolean z, boolean z2) {
            EyevueDeviceSettingActivity.this.i1 = z;
            EyevueDeviceSettingActivity.this.j1 = z2;
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).e.setImageResource(z ? R.drawable.ic_select : R.drawable.ic_unselect);
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).m.setImageResource(z2 ? R.drawable.ic_select : R.drawable.ic_unselect);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnVoiceAssistantStatusListener
        public void onVoiceAssistantDisable(final boolean isLocalOfflineSpeech, final boolean isAiWakeUp) {
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: ua5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onVoiceAssistantDisable$0(isLocalOfflineSpeech, isAiWakeUp);
                }
            });
        }
    }

    public class m implements ModBleResponse.OnCustomerListener {
        public m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCustomer$0(String str) {
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains("DH")) {
                return;
            }
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).n1.setVisibility(0);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnCustomerListener
        public void onCustomer(final String customer, String project) {
            EyevueDeviceSettingActivity.this.g1 = project + customer;
            q59.e(EyevueDeviceSettingActivity.n1, "客户编码:" + EyevueDeviceSettingActivity.this.g1);
            kxd.getInstance().putString("customer_code", EyevueDeviceSettingActivity.this.g1);
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: va5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onCustomer$0(customer);
                }
            });
        }
    }

    public class n implements ModBleResponse.OnDeviceInfoListener {
        public n() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDeviceInfo$0(String str) {
            ((ea) ((BaseActivity) EyevueDeviceSettingActivity.this).binding).w1.setText(b15.X4 + str);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnDeviceInfoListener
        public void onDeviceInfo(final String btVersion, String ispVersion, String deviceVersion) {
            q59.e("onDeviceInfo", "btVersion:" + btVersion + " ispVersion:" + ispVersion + " deviceVersion:" + deviceVersion);
            EyevueDeviceSettingActivity.this.runOnUiThread(new Runnable() { // from class: wa5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDeviceInfo$0(btVersion);
                }
            });
            EyevueDeviceSettingActivity.this.H = btVersion;
            q59.e(EyevueDeviceSettingActivity.n1, "请求OTA数据:" + EyevueDeviceSettingActivity.this.H + "，编码" + EyevueDeviceSettingActivity.this.g1);
            if (TextUtils.isEmpty(EyevueDeviceSettingActivity.this.H) || TextUtils.isEmpty(EyevueDeviceSettingActivity.this.g1)) {
                return;
            }
            EyevueDeviceSettingActivity.this.L.requestData(EyevueDeviceSettingActivity.this.H, EyevueDeviceSettingActivity.this.g1);
        }
    }

    public class o implements o24.a {
        public o() {
        }

        @Override // o24.a
        public void onValue(int value) {
            ModUtils.sendViaBle().setCameraDirection(value);
            EyevueDeviceSettingActivity.this.m = true;
        }
    }

    public class p implements o24.a {
        public p() {
        }

        @Override // o24.a
        public void onValue(int value) {
            ModUtils.sendViaBle().setRecordDuration(value);
            EyevueDeviceSettingActivity.this.m = true;
        }
    }

    public class q implements dhd.c {
        public q() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onAgree$0() {
            ModUtils.bleCore.disconnect();
            BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(hv6.b);
            if (remoteDevice != null) {
                BluetoothUtil.removeBond(remoteDevice);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAgree$1() {
            EyevueDeviceSettingActivity.this.finish();
        }

        @Override // dhd.c
        public void onAgree() {
            if (TextUtils.isEmpty(hv6.b)) {
                DeviceInfoBean latestOne = DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().getLatestOne();
                if (latestOne != null) {
                    DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().deleteByMac(latestOne.getMac());
                    kxd.getInstance().remove(latestOne.getMac() + j43.m + iv6.s);
                }
            } else {
                DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().deleteByMac(hv6.b);
                kxd.getInstance().remove(hv6.b + j43.m + iv6.s);
            }
            if (iv6.A) {
                ModUtils.sendViaBle().clearDeviceConnectionRecord();
            } else {
                ModUtils.sendViaBle().resetFactory();
            }
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: xa5
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueDeviceSettingActivity.q.lambda$onAgree$0();
                }
            }, 500L);
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: ya5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAgree$1();
                }
            }, 1500L);
        }

        @Override // dhd.c
        public void onDisagree() {
        }
    }

    public class r implements dhd.c {
        public r() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onAgree$0() {
            ModUtils.bleCore.disconnect();
            BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(hv6.b);
            if (remoteDevice != null) {
                BluetoothUtil.removeBond(remoteDevice);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAgree$1() {
            EyevueDeviceSettingActivity.this.finish();
        }

        @Override // dhd.c
        public void onAgree() {
            if (TextUtils.isEmpty(hv6.b)) {
                DeviceInfoBean latestOne = DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().getLatestOne();
                if (latestOne != null) {
                    DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().deleteByMac(latestOne.getMac());
                    kxd.getInstance().remove(latestOne.getMac() + j43.m + iv6.s);
                }
            } else {
                DeviceListDatabase.getDatabase(EyevueDeviceSettingActivity.this).getDeviceListDao().deleteByMac(hv6.b);
                kxd.getInstance().remove(hv6.b + j43.m + iv6.s);
            }
            ModUtils.sendViaBle().resetFactory();
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: za5
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueDeviceSettingActivity.r.lambda$onAgree$0();
                }
            }, 500L);
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: ab5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAgree$1();
                }
            }, 1500L);
        }

        @Override // dhd.c
        public void onDisagree() {
        }
    }

    public class s implements jrb.b {
        public s() {
        }

        @Override // jrb.b
        public void onAgree() {
        }
    }

    public class t implements View.OnClickListener {
        public t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.showVideoDurationDialog();
        }
    }

    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.startActivity(new Intent(EyevueDeviceSettingActivity.this, (Class<?>) EyevueDeviceGestureActivity.class));
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ModUtils.sendViaBle().getDeviceCapacity();
        }
    }

    public class w implements View.OnClickListener {
        public w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity eyevueDeviceSettingActivity = EyevueDeviceSettingActivity.this;
            eyevueDeviceSettingActivity.f = !eyevueDeviceSettingActivity.f;
            EyevueDeviceSettingActivity.this.m = true;
            if (EyevueDeviceSettingActivity.this.f) {
                ModUtils.sendViaBle().setWearDetect(Command.Param.WEAR_DETECT_ON);
            } else {
                ModUtils.sendViaBle().setWearDetect(Command.Param.WEAR_DETECT_OFF);
            }
        }
    }

    public class x implements View.OnClickListener {
        public x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.showRemoveBondDialog();
        }
    }

    public class y implements View.OnClickListener {
        public y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.showRecoveryBondDialog();
        }
    }

    public class z implements View.OnClickListener {
        public z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueDeviceSettingActivity.this.startActivity(new Intent(EyevueDeviceSettingActivity.this, (Class<?>) EyevueDeviceAboutActivity.class));
        }
    }

    private void clearVersionData() {
        this.M = "";
        this.Z = "";
        this.N = "";
        this.Q = "";
        ((ea) this.binding).C1.setVisibility(8);
        ((ea) this.binding).w1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(r71 r71Var) {
        T t2;
        String str = r71Var.a;
        str.hashCode();
        if (str.equals(r71.f)) {
            T t3 = this.binding;
            if (t3 != 0) {
                ((ea) t3).Y.setVisibility(0);
                return;
            }
            return;
        }
        if (str.equals(r71.e) && (t2 = this.binding) != 0) {
            ((ea) t2).Y.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onActivityResult$0() {
        ModUtils.sendViaBle().appGetDevicdInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onGetDataSuccess$2(String str, OtaBean.WifiDTO.InternationalDataDTO internationalDataDTO) {
        return str.contains(internationalDataDTO.getLanguageCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onGetDataSuccess$3(String str, OtaBean.BleDTO.InternationalDataDTO internationalDataDTO) {
        return str.contains(internationalDataDTO.getLanguageCode());
    }

    private void setCustomerListener() {
        ModUtils.modBleResponse().setOnCustomerListener(new m());
        ModUtils.modBleResponse().setOnDeviceInfoListener(new n());
    }

    private void setListener() {
        e0b.defaultCenter().subscribeStrongly(r71.class, this.m1);
        ((ea) this.binding).p1.setOnClickListener(new k());
        ((ea) this.binding).k1.setOnClickListener(new t());
        ((ea) this.binding).u1.setOnClickListener(new u());
        ((ea) this.binding).r1.setOnClickListener(new v());
        ((ea) this.binding).F.setOnClickListener(new w());
        ((ea) this.binding).c.setOnClickListener(new x());
        ((ea) this.binding).b.setOnClickListener(new y());
        ((ea) this.binding).r1.setOnClickListener(new z());
        ((ea) this.binding).j1.setOnClickListener(new a0());
        ((ea) this.binding).f.setOnClickListener(new a());
        ((ea) this.binding).d.setOnClickListener(new b());
        ((ea) this.binding).i1.setOnClickListener(new c());
        boolean z2 = kxd.getInstance().getBoolean(iv6.q, false);
        this.h1 = z2;
        ((ea) this.binding).C.setImageResource(z2 ? R.drawable.ic_select : R.drawable.ic_unselect);
        ((ea) this.binding).C.setOnClickListener(new d());
        ((ea) this.binding).e.setOnClickListener(new e());
        ((ea) this.binding).m.setOnClickListener(new f());
        ModUtils.modBleResponse().setOnVideoTimeListener(new g());
        ModUtils.modBleResponse().setOnRecoverFactoryListener(new h());
        ModUtils.modBleResponse().setOnWearListener(new i());
        ModUtils.modBleResponse().setOnDirectionListener(new j());
        ModUtils.modBleResponse().setOnVoiceAssistantStatusListener(new l());
        setCustomerListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaTipDialog(String tip, String tipContent) {
        if (this.X == null) {
            this.X = new jrb(this, new s());
        }
        jrb jrbVar = this.X;
        if (jrbVar == null || jrbVar.isShowing()) {
            return;
        }
        this.X.setText(tip, tipContent);
        this.X.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRecoveryBondDialog() {
        if (this.l1 == null) {
            this.l1 = new dhd(this, new r());
        }
        dhd dhdVar = this.l1;
        if (dhdVar == null || dhdVar.isShowing()) {
            return;
        }
        this.l1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveBondDialog() {
        if (this.e == null) {
            this.e = new dhd(this, new q());
        }
        dhd dhdVar = this.e;
        if (dhdVar == null || dhdVar.isShowing()) {
            return;
        }
        if (iv6.A) {
            this.e.setContent(getString(R.string.string_remove_bond_tip));
        }
        this.e.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSettingSuccess() {
        if (this.m) {
            ToastUtils.showShort(getString(R.string.string_setting_success));
            this.m = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVideoDirectionDialog() {
        if (this.c == null) {
            this.c = Arrays.asList(new DeviceSettingBean(getString(R.string.string_video_horizontal), Command.Param.CAMERA_HORIZONTAL, 49), new DeviceSettingBean(getString(R.string.string_video_vertical), Command.Param.CAMERA_VERTICAL, 48));
        }
        new o24(this, getString(R.string.string_takepicture_mode), this.c, this.C, new o()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVideoDurationDialog() {
        if (this.b == null) {
            this.b = Arrays.asList(new DeviceSettingBean(getString(R.string.string_10min), Command.Param.RECORD_TIME_10MIN, 600), new DeviceSettingBean(getString(R.string.string_7min), Command.Param.RECORD_TIME_7MIN, 420), new DeviceSettingBean(getString(R.string.string_5min), Command.Param.RECORD_TIME_5MIN, 300), new DeviceSettingBean(getString(R.string.string_3min), Command.Param.RECORD_TIME_3MIN, 180), new DeviceSettingBean(getString(R.string.string_1min), Command.Param.RECORD_TIME_1MIN, 60));
        }
        new o24(this, getString(R.string.string_device_video_duration), this.b, this.d, new p()).show();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public ea getViewBinding() {
        return ea.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setStatusBarLightMode((Activity) this, false);
        this.L = new mrb(this);
        ((ea) this.binding).p1.hideBottomLine();
        ((ea) this.binding).p1.setTitle(getString(R.string.eyevue_mine_setting));
        setListener();
        if (!ModUtils.bleCore.isConnected()) {
            ((ea) this.binding).Y.setVisibility(0);
        }
        ModUtils.sendViaBle().appGetDeviceStatus();
        ModUtils.sendViaBle().getVoiceAssistantStatus();
        ModUtils.sendViaBle().getCustomer();
        id9 id9Var = id9.a;
        boolean z2 = id9Var.getBoolean(id9.a.b, false);
        this.F = z2;
        ((ea) this.binding).f.setImageResource(z2 ? R.drawable.ic_select : R.drawable.ic_unselect);
        boolean z3 = id9Var.getBoolean(id9.a.c, false);
        this.k1 = z3;
        ((ea) this.binding).d.setImageResource(z3 ? R.drawable.ic_select : R.drawable.ic_unselect);
        q59.e(n1, "supportPhotoWatermark:" + iv6.t);
        ((ea) this.binding).n1.setVisibility(iv6.t ? 0 : 8);
        if (!iv6.t) {
            kxd.getInstance().putBoolean(iv6.q, false);
        }
        q59.e("supportStabilizationDynamic", iv6.w + ":::" + iv6.x);
        if (iv6.w && !iv6.x) {
            ((ea) this.binding).l1.setVisibility(8);
            id9Var.putBoolean(id9.a.b, false);
        } else {
            ((ea) this.binding).l1.setVisibility(0);
        }
        q59.e("supportScreenOrientationDynamic", iv6.y + ":::" + iv6.z);
        if (iv6.y && !iv6.z) {
            ((ea) this.binding).j1.setVisibility(8);
            ((ea) this.binding).L.setVisibility(8);
        } else {
            ((ea) this.binding).j1.setVisibility(0);
        }
        q59.e("supportWearDetectionDynamic", iv6.u + ":::" + iv6.v);
        if (iv6.u && !iv6.v) {
            ((ea) this.binding).o1.setVisibility(8);
            ((ea) this.binding).Q.setVisibility(8);
        } else {
            ((ea) this.binding).o1.setVisibility(0);
        }
        q59.e("supportAiWakeWord", iv6.C + ":::" + iv6.D);
        if (iv6.C || iv6.D) {
            ((ea) this.binding).q1.setVisibility(0);
            ((ea) this.binding).Z.setVisibility(0);
            if (iv6.C) {
                ((ea) this.binding).m1.setVisibility(0);
            } else {
                ((ea) this.binding).m1.setVisibility(8);
                ((ea) this.binding).N.setVisibility(8);
            }
            if (iv6.D) {
                ((ea) this.binding).h1.setVisibility(0);
            } else {
                ((ea) this.binding).h1.setVisibility(8);
            }
        } else {
            ((ea) this.binding).q1.setVisibility(8);
            ((ea) this.binding).h1.setVisibility(8);
            ((ea) this.binding).m1.setVisibility(8);
            ((ea) this.binding).Z.setVisibility(8);
        }
        ((ea) this.binding).b.setVisibility(iv6.A ? 0 : 8);
    }

    public void onActivityResult(int requestCode, int resultCode, @l1b Intent data, @kya ComponentCaller caller) {
        super.onActivityResult(requestCode, resultCode, data, caller);
        if (requestCode == 100 && resultCode == -1 && data != null && data.getBooleanExtra(EyevueOtaActivity.y1, false)) {
            clearVersionData();
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: qa5
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueDeviceSettingActivity.lambda$onActivityResult$0();
                }
            }, 500L);
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(r71.class, this.m1);
    }

    @Override // frb.b
    public void onGetDataFail(int code, String msg) {
    }

    @Override // frb.b
    public void onGetDataSuccess(OtaBean otaBean, boolean isCache, boolean isRefresh) {
        if (otaBean.getBle() == null && otaBean.getWifi() == null) {
            this.M = "";
            this.Z = "";
            this.Q = "";
            return;
        }
        final String string = kxd.getInstance().getString(kxd.b.p);
        boolean z2 = kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true);
        if (TextUtils.isEmpty(string) || z2) {
            string = Locale.getDefault().toString();
        }
        OtaBean.WifiDTO wifi = otaBean.getWifi();
        if (wifi != null) {
            OtaBean.WifiDTO.OtaPackageDTO otaPackage = wifi.getOtaPackage();
            if (otaPackage != null) {
                this.M = otaPackage.getOtaArray();
                this.N = otaPackage.getDeviceVersion();
            }
            if (wifi.getInternationalData() != null && !wifi.getInternationalData().isEmpty()) {
                if (TextUtils.isEmpty(string)) {
                    this.Q = wifi.getInternationalData().get(0).getDetail();
                } else {
                    Optional<OtaBean.WifiDTO.InternationalDataDTO> optionalFindFirst = wifi.getInternationalData().stream().filter(new Predicate() { // from class: na5
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return EyevueDeviceSettingActivity.lambda$onGetDataSuccess$2(string, (OtaBean.WifiDTO.InternationalDataDTO) obj);
                        }
                    }).findFirst();
                    if (optionalFindFirst.isPresent()) {
                        this.Q = optionalFindFirst.get().getDetail();
                    } else {
                        this.Q = wifi.getInternationalData().get(0).getDetail();
                    }
                }
            }
        }
        OtaBean.BleDTO ble = otaBean.getBle();
        if (ble != null) {
            OtaBean.BleDTO.OtaPackageDTO otaPackage2 = ble.getOtaPackage();
            if (otaPackage2 != null) {
                this.Z = otaPackage2.getOtaArray();
                this.N = otaPackage2.getDeviceVersion();
            }
            if (ble.getInternationalData() != null && !ble.getInternationalData().isEmpty()) {
                if (TextUtils.isEmpty(string)) {
                    this.Q += "\n" + ble.getInternationalData().get(0).getDetail();
                } else {
                    Optional<OtaBean.BleDTO.InternationalDataDTO> optionalFindFirst2 = ble.getInternationalData().stream().filter(new Predicate() { // from class: oa5
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return EyevueDeviceSettingActivity.lambda$onGetDataSuccess$3(string, (OtaBean.BleDTO.InternationalDataDTO) obj);
                        }
                    }).findFirst();
                    if (optionalFindFirst2.isPresent()) {
                        this.Q += "\n" + optionalFindFirst2.get().getDetail();
                    } else {
                        this.Q += "\n" + ble.getInternationalData().get(0).getDetail();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.N)) {
            return;
        }
        ((ea) this.binding).C1.setVisibility(0);
        ((ea) this.binding).w1.setText(b15.X4 + this.N);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setCustomerListener();
        ModUtils.sendViaBle().getCustomer();
        ModUtils.sendViaBle().appGetDevicdInfo();
    }
}
