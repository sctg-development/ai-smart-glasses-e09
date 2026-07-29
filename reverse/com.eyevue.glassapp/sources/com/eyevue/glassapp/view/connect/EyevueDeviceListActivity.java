package com.eyevue.glassapp.view.connect;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.database.device.DeviceInfoBean;
import com.eyevue.glassapp.database.device.DeviceListDao;
import com.eyevue.glassapp.database.device.DeviceListDatabase;
import com.watchfun.base.BaseActivity;
import defpackage.da;
import defpackage.dhd;
import defpackage.e0b;
import defpackage.hv6;
import defpackage.iv6;
import defpackage.j43;
import defpackage.k14;
import defpackage.kxd;
import defpackage.nof;
import defpackage.r21;
import defpackage.r71;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueDeviceListActivity extends BaseActivity<da> {
    public DeviceListDao a;
    public k14 b;
    public boolean c;
    public dhd d;
    public final nof<r71> e = new nof() { // from class: ma5
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$0((r71) obj);
        }
    };

    public class a implements k14.d {
        public a() {
        }

        @Override // k14.d
        public void click(DeviceInfoBean deviceInfoBean) {
            if (hv6.b.equals(deviceInfoBean.getMac())) {
                return;
            }
            if (!BluetoothUtil.isBluetoothEnable()) {
                ToastUtils.showShort(EyevueDeviceListActivity.this.getString(R.string.eyevue_bluetooth_is_close));
                return;
            }
            EyevueDeviceListActivity.this.c = true;
            ModUtils.bleCore.disconnect();
            ModUtils.bleCore.connect(deviceInfoBean.getMac());
            DeviceListDatabase.getDatabase(EyevueDeviceListActivity.this).getDeviceListDao().updateTime(deviceInfoBean.getMac(), System.currentTimeMillis());
            EyevueDeviceListActivity.this.b.setConnectingAddress(deviceInfoBean.getMac());
            r21 r21Var = new r21();
            r21Var.a = deviceInfoBean.getMac();
            r21Var.b = deviceInfoBean.getName();
            e0b.defaultCenter().publish(r21Var);
        }

        @Override // k14.d
        public void onLongClick(DeviceInfoBean deviceInfoBean) {
            EyevueDeviceListActivity.this.showRemoveBondDialog(deviceInfoBean.getMac());
        }
    }

    public class b implements dhd.c {
        public final /* synthetic */ String a;

        public b(final String val$mac) {
            this.a = val$mac;
        }

        @Override // dhd.c
        public void onAgree() {
            DeviceListDatabase.getDatabase(EyevueDeviceListActivity.this).getDeviceListDao().deleteByMac(this.a);
            kxd.getInstance().remove(this.a + j43.m + iv6.s);
            BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
            if (hv6.b.equals(this.a) || (curBluetoothDevice != null && this.a.equals(curBluetoothDevice.getAddress()))) {
                if (iv6.A) {
                    ModUtils.sendViaBle().clearDeviceConnectionRecord();
                } else {
                    ModUtils.sendViaBle().resetFactory();
                }
                ModUtils.bleCore.disconnect();
            }
            BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(this.a);
            if (remoteDevice != null) {
                BluetoothUtil.removeBond(remoteDevice);
            }
            if (EyevueDeviceListActivity.this.b != null) {
                EyevueDeviceListActivity.this.b.setDeviceList(EyevueDeviceListActivity.this.a.getAll());
            }
        }

        @Override // dhd.c
        public void onDisagree() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(r71 r71Var) {
        String str = r71Var.a;
        str.hashCode();
        if (str.equals(r71.f) || str.equals(r71.e)) {
            if (this.c) {
                this.c = false;
                return;
            }
            k14 k14Var = this.b;
            if (k14Var != null) {
                k14Var.setConnectingAddress("");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveBondDialog(String mac) {
        dhd dhdVar = this.d;
        if (dhdVar != null) {
            dhdVar.dismiss();
            this.d = null;
        }
        if (TextUtils.isEmpty(mac)) {
            return;
        }
        if (this.d == null) {
            this.d = new dhd(this, new b(mac));
        }
        dhd dhdVar2 = this.d;
        if (dhdVar2 == null || dhdVar2.isShowing()) {
            return;
        }
        if (iv6.A) {
            this.d.setContent(getString(R.string.string_remove_bond_tip));
        } else {
            this.d.setContent(getString(R.string.string_removebond_tips));
        }
        this.d.show();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public da getViewBinding() {
        return da.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setStatusBarLightMode((Activity) this, false);
        e0b.defaultCenter().subscribeStrongly(r71.class, this.e);
        this.a = DeviceListDatabase.getDatabase(this).getDeviceListDao();
        ((da) this.binding).c.setTitle(getString(R.string.string_device_list));
        ((da) this.binding).c.hideBottomLine();
        this.b = new k14(this, this.a.getAll());
        ((da) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((da) this.binding).b.setAdapter(this.b);
        this.b.setOnItemClickListener(new a());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(r71.class, this.e);
    }
}
