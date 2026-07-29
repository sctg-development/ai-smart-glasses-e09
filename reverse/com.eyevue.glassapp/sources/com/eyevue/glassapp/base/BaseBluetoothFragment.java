package com.eyevue.glassapp.base;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.j;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.view.auth.EyevueLoginActivity;
import com.eyevue.glassapp.view.guidance.EyevueGuideActivity;
import com.eyevue.glassapp.view.qr.EyevueBindDeviceActivity;
import com.watchfun.base.BaseActivity;
import com.watchfun.base.BaseApplication;
import com.watchfun.base.BaseFragment;
import defpackage.doh;
import defpackage.dza;
import defpackage.f00;
import defpackage.gc;
import defpackage.hv6;
import defpackage.iv6;
import defpackage.iwh;
import defpackage.j43;
import defpackage.kxd;
import defpackage.me7;
import defpackage.nc;
import defpackage.o59;
import defpackage.p84;
import defpackage.pv6;
import defpackage.q01;
import defpackage.qc2;
import defpackage.qfh;
import defpackage.r59;
import defpackage.rc;
import defpackage.st2;
import defpackage.vdg;
import defpackage.w69;
import defpackage.wdg;
import defpackage.xm2;
import defpackage.y6c;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseBluetoothFragment<T extends qfh> extends BaseFragment {
    private static final String TAG = "BaseBluetoothFragment";
    protected T binding;
    private doh customLoadingDialog;
    public boolean isCheckAuthing;
    private boolean isRegisterReceiver;
    protected BaseActivity mActivity;
    private q01 mBindingDeviceDialog;
    private f mBluetoothSettingsListener;
    protected xm2 mDisposables;
    private pv6 mGoSettingSetTipDialog;
    public boolean isConnectBt = false;
    private final rc<String[]> mBtPermissionLauncher = registerForActivityResult(new nc.k(), new gc() { // from class: oo0
        @Override // defpackage.gc
        public final void onActivityResult(Object obj) {
            this.a.lambda$new$0((Map) obj);
        }
    });
    private final BroadcastReceiver mReceiver = new c();

    public class a implements pv6.a {
        public a() {
        }

        @Override // pv6.a
        public void onOk() {
            BaseBluetoothFragment.this.startReceiver();
            BaseBluetoothFragment.this.openBluetoothSettings();
        }
    }

    public class b implements q01.a {
        public b() {
        }

        @Override // q01.a
        public void onOk() {
            BaseBluetoothFragment.this.startActivity(new Intent(BaseBluetoothFragment.this.getActivity(), (Class<?>) EyevueBindDeviceActivity.class));
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            r59.d(BaseBluetoothFragment.TAG, "配对成功: action名称 = " + action);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(action)) {
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                if (bluetoothDevice != null) {
                    String name = bluetoothDevice.getName();
                    String address = bluetoothDevice.getAddress();
                    r59.d(BaseBluetoothFragment.TAG, "配对成功: 名称 = " + name + ", MAC地址 = " + address);
                    if (intExtra == 10) {
                        r59.d(BaseBluetoothFragment.TAG, "配对取消或未配对: 名称 = " + name);
                        BaseBluetoothFragment.this.searBoundDevice();
                        return;
                    }
                    if (intExtra != 12) {
                        return;
                    }
                    r59.d(BaseBluetoothFragment.TAG, "配对成功: 名称 = " + name + ", MAC地址 = " + address);
                    if (BaseBluetoothFragment.this.mBluetoothSettingsListener != null) {
                        BaseBluetoothFragment.this.mBluetoothSettingsListener.onBondSuccess(bluetoothDevice);
                        return;
                    }
                    return;
                }
                return;
            }
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                if (intExtra2 == 10) {
                    r59.d(BaseBluetoothFragment.TAG, "蓝牙已关闭");
                    if (BaseBluetoothFragment.this.mBluetoothSettingsListener != null) {
                        BaseBluetoothFragment.this.mBluetoothSettingsListener.onBondFail();
                    }
                    ModUtils.bleCore.disconnect();
                    return;
                }
                if (intExtra2 != 12) {
                    return;
                }
                r59.d(BaseBluetoothFragment.TAG, "蓝牙已开启");
                if (PermissionUtil.isHasScanPermission(BaseBluetoothFragment.this.getActivity()) && PermissionUtil.isHasConnectPermission(BaseBluetoothFragment.this.getActivity())) {
                    BaseBluetoothFragment.this.searBoundDevice();
                    return;
                }
                return;
            }
            if ("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
                int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                if (intExtra3 == 0) {
                    r59.d(BaseBluetoothFragment.TAG, "A2DP 设备已断开连接");
                    BaseBluetoothFragment.this.searBoundDevice();
                    return;
                }
                if (intExtra3 != 2) {
                    r59.d(BaseBluetoothFragment.TAG, "A2DP 设备连接状态变化: " + intExtra3);
                    return;
                }
                r59.d(BaseBluetoothFragment.TAG, "A2DP 设备已连接");
                if (PermissionUtil.isHasScanPermission(BaseBluetoothFragment.this.getActivity()) && PermissionUtil.isHasConnectPermission(BaseBluetoothFragment.this.getActivity())) {
                    BaseBluetoothFragment.this.searBoundDevice();
                    return;
                }
                return;
            }
            if ("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED".equals(action)) {
                int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 11);
                r59.d(BaseBluetoothFragment.TAG, "A2DP playingState =" + intExtra4);
                if (intExtra4 == 10) {
                    r59.d(BaseBluetoothFragment.TAG, "A2DP 音频正在播放 =" + bluetoothDevice.getName());
                    return;
                }
                if (intExtra4 == 11) {
                    r59.d(BaseBluetoothFragment.TAG, "A2DP 音频已暂停");
                    return;
                }
                r59.d(BaseBluetoothFragment.TAG, "A2DP 播放状态变化: " + intExtra4);
            }
        }
    }

    public class d implements BluetoothProfile.ServiceListener {
        public final /* synthetic */ BluetoothAdapter a;

        public d(final BluetoothAdapter val$bluetoothAdapter) {
            this.a = val$bluetoothAdapter;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int profile, BluetoothProfile proxy) {
            if (profile == 2) {
                List<BluetoothDevice> connectedDevices = proxy.getConnectedDevices();
                r59.d(BaseBluetoothFragment.TAG, "设备使用 A2DP。数量 ：= " + connectedDevices);
                if (!qc2.isEmpty(connectedDevices)) {
                    r59.d(BaseBluetoothFragment.TAG, "设备使用 A2DP: activeDevice 名称 = " + connectedDevices.get(0).getName() + "GlobalVariableContent.deviceAddress =========" + hv6.b);
                    if (BaseBluetoothFragment.this.mBluetoothSettingsListener != null) {
                        BaseBluetoothFragment.this.mBluetoothSettingsListener.searBoundDeviceSuccess(connectedDevices);
                    }
                } else if (BaseBluetoothFragment.this.mBluetoothSettingsListener != null) {
                    BaseBluetoothFragment.this.mBluetoothSettingsListener.onBondFail();
                }
                this.a.closeProfileProxy(2, proxy);
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int profile) {
            r59.d(BaseBluetoothFragment.TAG, "A2DP 服务断开");
        }
    }

    public class e implements BluetoothProfile.ServiceListener {
        public final /* synthetic */ BluetoothDevice a;
        public final /* synthetic */ BluetoothAdapter b;

        public class a implements BluetoothProfile.ServiceListener {
            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onServiceConnected$0() {
                BaseBluetoothFragment.this.searBoundDevice();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onServiceConnected$1() {
                if (BaseBluetoothFragment.this.mBluetoothSettingsListener != null) {
                    BaseBluetoothFragment.this.mBluetoothSettingsListener.onConnectA2dpFail();
                }
                wdg.showToastShort("请在系统蓝牙中手动连接该设备的音频");
                BaseBluetoothFragment.this.openSystemBluetoothSettings();
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int profile, BluetoothProfile proxy) {
                if (profile == 1) {
                    boolean zConnectDeviceHfp = BluetoothUtil.connectDeviceHfp((BluetoothHeadset) proxy, e.this.a);
                    com.blankj.utilcode.util.f.d(BaseBluetoothFragment.TAG, "connectHfp fallback result = " + zConnectDeviceHfp + ", device = " + e.this.a.getAddress());
                    if (zConnectDeviceHfp) {
                        k.runOnUiThreadDelayed(new Runnable() { // from class: qo0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$onServiceConnected$0();
                            }
                        }, 800L);
                    } else {
                        k.runOnUiThread(new Runnable() { // from class: ro0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$onServiceConnected$1();
                            }
                        });
                    }
                    e.this.b.closeProfileProxy(1, proxy);
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int profile) {
                com.blankj.utilcode.util.f.d(BaseBluetoothFragment.TAG, "HEADSET 服务断开");
            }
        }

        public e(final BluetoothDevice val$device, final BluetoothAdapter val$bluetoothAdapter) {
            this.a = val$device;
            this.b = val$bluetoothAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onServiceConnected$0() {
            BaseBluetoothFragment.this.searBoundDevice();
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int profile, BluetoothProfile proxy) {
            if (profile == 2) {
                BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) proxy;
                List<BluetoothDevice> connectedDevices = bluetoothA2dp.getConnectedDevices();
                boolean z = connectedDevices != null && BaseBluetoothFragment.this.hasTargetDevice(connectedDevices);
                boolean z2 = z || BluetoothUtil.connectDeviceA2dp(bluetoothA2dp, this.a);
                com.blankj.utilcode.util.f.d(BaseBluetoothFragment.TAG, "connectA2dp result = " + z2 + ", alreadyConnected = " + z + ", device = " + this.a.getAddress());
                if (z2) {
                    k.runOnUiThreadDelayed(new Runnable() { // from class: po0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onServiceConnected$0();
                        }
                    }, 600L);
                } else {
                    this.b.getProfileProxy(BaseBluetoothFragment.this.getActivity(), new a(), 1);
                }
                this.b.closeProfileProxy(2, proxy);
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int profile) {
            com.blankj.utilcode.util.f.d(BaseBluetoothFragment.TAG, "A2DP 服务断开");
        }
    }

    public interface f {
        void onBondFail();

        void onBondSuccess(BluetoothDevice device);

        void onConnectA2dpFail();

        void searBoundDeviceSuccess(List<BluetoothDevice> device);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Map map) {
        if (Build.VERSION.SDK_INT >= 31) {
            Boolean bool = (Boolean) map.get(y6c.v);
            Boolean bool2 = Boolean.TRUE;
            if (bool == bool2) {
                bool = (Boolean) map.get(y6c.u);
            }
            if (bool == null) {
                return;
            }
            if (bool != bool2) {
                vdg.showToastShort(getString(R.string.eyevue_user_denies_permissions));
                return;
            }
            r59.d(TAG, "mBtPermissionLauncher ==PermissionUtil.checkGpsProviderEnable(this)======" + PermissionUtil.checkGpsProviderEnable(getActivity()));
            showGoSettingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSystemBluetoothSettings() {
        if (isAdded()) {
            try {
                startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
            } catch (ActivityNotFoundException e2) {
                com.blankj.utilcode.util.f.e(TAG, "openSystemBluetoothSettings ActivityNotFound: " + e2.getMessage());
            }
        }
    }

    private void toLoginActivity(w69 mode) {
        kxd.getInstance().putBoolean("KEY_RETRY_CONNECT_FIRST", true);
        Intent intent = new Intent(getActivity(), (Class<?>) EyevueLoginActivity.class);
        intent.putExtra(st2.a, 2);
        intent.putExtra(st2.b, mode.getCode());
        startActivity(intent);
    }

    public void addDevice() {
        if (PermissionUtil.isHasScanPermission(getActivity()) && PermissionUtil.isHasConnectPermission(getActivity())) {
            openBluetoothSettings();
        } else if (Build.VERSION.SDK_INT >= 31) {
            if (PermissionUtil.isHasScanPermission(getActivity()) && PermissionUtil.isHasConnectPermission(getActivity())) {
                return;
            }
            this.mBtPermissionLauncher.launch(new String[]{y6c.u, y6c.v});
        }
    }

    @Override // com.watchfun.base.BaseFragment, defpackage.us0
    public void addNetDisposable(p84 disposable) {
        if (this.mDisposables == null) {
            this.mDisposables = new xm2();
        }
        this.mDisposables.add(disposable);
    }

    public boolean checkAuth() {
        int i = hv6.o;
        String str = hv6.q;
        String str2 = hv6.r;
        if (i != 0) {
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    return true;
                }
                showBindDeviceDialog();
                return false;
            }
            if (i == 2) {
                showBindDeviceDialog();
                return false;
            }
        }
        return true;
    }

    public void connectA2dp(BluetoothDevice device) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || device == null || getActivity() == null) {
            return;
        }
        try {
            defaultAdapter.getProfileProxy(getActivity(), new e(device, defaultAdapter), 2);
        } catch (SecurityException e2) {
            com.blankj.utilcode.util.f.e(TAG, "connectA2dp SecurityException: " + e2.getMessage());
        }
    }

    public void dismissBindDeviceDialog() {
        q01 q01Var = this.mBindingDeviceDialog;
        if (q01Var != null) {
            if (q01Var.isShowing()) {
                this.mBindingDeviceDialog.dismiss();
            }
            this.mBindingDeviceDialog = null;
        }
    }

    public void dismissGoSettingDialog() {
        pv6 pv6Var = this.mGoSettingSetTipDialog;
        if (pv6Var != null) {
            if (pv6Var.isShowing()) {
                this.mGoSettingSetTipDialog.dismiss();
            }
            this.mGoSettingSetTipDialog = null;
        }
    }

    public void dismissLoadingView() {
        doh dohVar = this.customLoadingDialog;
        if (dohVar != null) {
            dohVar.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseFragment
    public void dispose() {
        xm2 xm2Var = this.mDisposables;
        if (xm2Var != null) {
            xm2Var.dispose();
            this.mDisposables.clear();
        }
    }

    public BluetoothDevice findTargetBondedDevice(BluetoothDevice fallbackDevice) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return fallbackDevice;
        }
        String address = TextUtils.isEmpty(hv6.b) ? fallbackDevice != null ? fallbackDevice.getAddress() : "" : hv6.b;
        if (TextUtils.isEmpty(address)) {
            return fallbackDevice;
        }
        try {
            Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
            if (bondedDevices != null) {
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    if (bluetoothDevice != null && !TextUtils.isEmpty(bluetoothDevice.getAddress()) && address.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                        return bluetoothDevice;
                    }
                }
            }
        } catch (SecurityException e2) {
            com.blankj.utilcode.util.f.e(TAG, "findTargetBondedDevice SecurityException: " + e2.getMessage());
        }
        return fallbackDevice;
    }

    @Override // com.watchfun.base.BaseFragment
    public View findView(@me7 int resId) {
        return this.binding.getRoot().findViewById(resId);
    }

    @Override // com.watchfun.base.BaseFragment, defpackage.us0
    public String getPageName() {
        return "";
    }

    @Override // com.watchfun.base.BaseFragment
    public View getRootView() {
        return this.binding.getRoot();
    }

    @Override // com.watchfun.base.BaseFragment, defpackage.us0
    public j getViewLifecycle() {
        return getLifecycle();
    }

    public boolean hasAuthedCache() {
        return hv6.o == 0 && !TextUtils.isEmpty(hv6.r);
    }

    public boolean hasBondedTargetDevice() {
        Set<BluetoothDevice> bondedDevices;
        if (TextUtils.isEmpty(hv6.b)) {
            return false;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && (bondedDevices = defaultAdapter.getBondedDevices()) != null && !bondedDevices.isEmpty()) {
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    if (bluetoothDevice != null && !TextUtils.isEmpty(bluetoothDevice.getAddress()) && hv6.b.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (SecurityException e2) {
            com.blankj.utilcode.util.f.e(TAG, "读取已配对设备失败: " + e2.getMessage());
        }
    }

    public boolean hasTargetDevice(List<BluetoothDevice> devices) {
        if (!TextUtils.isEmpty(hv6.b) && devices != null) {
            for (BluetoothDevice bluetoothDevice : devices) {
                if (bluetoothDevice != null && !TextUtils.isEmpty(bluetoothDevice.getAddress()) && hv6.b.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.watchfun.base.BaseFragment
    public void initListener() {
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
    }

    @Override // com.watchfun.base.BaseFragment
    public boolean isFragmentValid() {
        return !isDetached() && isAdded();
    }

    @Override // com.watchfun.base.BaseFragment
    public abstract void loadData();

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@dza Context context) {
        super.onAttach(context);
        this.mActivity = (BaseActivity) context;
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(@dza LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        T t = this.binding;
        if (t == null) {
            this.binding = (T) provideViewBinding(viewGroup);
            initView();
            initListener();
        } else {
            ViewGroup viewGroup2 = (ViewGroup) t.getRoot().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.binding.getRoot());
            }
        }
        return this.binding.getRoot();
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.isRegisterReceiver) {
            requireActivity().unregisterReceiver(this.mReceiver);
            this.isRegisterReceiver = false;
        }
        dispose();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onDeviceConnected() {
        String str = hv6.b;
        String str2 = hv6.a;
        StringBuilder sb = new StringBuilder();
        sb.append("mac ==========");
        sb.append(str);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String valueEncoded = iwh.getValueEncoded(str2);
        String string = kxd.getInstance().getString(kxd.b.p);
        boolean z = kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true);
        if (TextUtils.isEmpty(string) || z) {
            string = Locale.getDefault().toString();
        }
        String str3 = string;
        String string2 = kxd.getInstance().getString("KEY_UID");
        if (TextUtils.isEmpty(string2)) {
            string2 = UUID.randomUUID().toString();
        }
        String str4 = string2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deviceName ==========");
        sb2.append(valueEncoded);
        o59.initLogConfig(f00.P, f00.O, BaseApplication.getInstance().getString(R.string.app_name), str4, str3, str, valueEncoded, com.blankj.utilcode.util.b.getAppVersionName());
        o59.initEventConfig(f00.P, f00.Q, BaseApplication.getInstance().getString(R.string.app_name), str4, str3, str, valueEncoded, com.blankj.utilcode.util.b.getAppVersionName());
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentFirstVisible() {
        loadData();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    public void openBluetoothSettings() {
        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        intent.addFlags(268435456);
        startActivity(intent);
    }

    @Override // com.watchfun.base.BaseFragment
    public abstract T provideViewBinding(ViewGroup container);

    @Override // com.watchfun.base.BaseFragment
    public void replaceFragmentReload(int containerId, String fragmentName, Bundle bundle) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(fragmentName);
        if (fragmentFindFragmentByTag == null && fragmentName != null) {
            try {
                fragmentFindFragmentByTag = (Fragment) Class.forName(fragmentName).newInstance();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            if (bundle != null) {
                fragmentFindFragmentByTag.setArguments(bundle);
            }
            fragmentTransactionBeginTransaction.replace(containerId, fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public void searBoundDevice() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
            r59.d(TAG, "pairedDevices 数量 ：= " + bondedDevices);
            if (getActivity() != null && !bondedDevices.isEmpty()) {
                defaultAdapter.getProfileProxy(getActivity(), new d(defaultAdapter), 2);
                return;
            }
            r59.d(TAG, "没有已配对设备");
            f fVar = this.mBluetoothSettingsListener;
            if (fVar != null) {
                fVar.onBondFail();
            }
        }
    }

    public void setOnBluetoothSettingsListener(f listener) {
        this.mBluetoothSettingsListener = listener;
    }

    public void setStatusBarHeight() {
        View viewFindView = findView(R.id.status_bar_height);
        if (viewFindView != null) {
            com.watchfun.theme.a.addMarginTopEqualStatusBarHeight(viewFindView);
        }
    }

    public void showBindDeviceDialog() {
        dismissBindDeviceDialog();
        if (this.mBindingDeviceDialog == null) {
            this.mBindingDeviceDialog = new q01(getActivity(), new b());
        }
        if (this.mBindingDeviceDialog.isShowing()) {
            return;
        }
        this.mBindingDeviceDialog.show();
    }

    public void showGoSettingDialog() {
        dismissGoSettingDialog();
        if (this.mGoSettingSetTipDialog == null) {
            this.mGoSettingSetTipDialog = new pv6(getActivity(), new a());
        }
        if (this.mGoSettingSetTipDialog.isShowing()) {
            return;
        }
        this.mGoSettingSetTipDialog.show();
    }

    public void showGuideAct() {
        String str = hv6.b + j43.m + iv6.s;
        if (kxd.getInstance().getBoolean(str, true)) {
            Intent intent = new Intent(requireActivity(), (Class<?>) EyevueGuideActivity.class);
            intent.putExtra(EyevueGuideActivity.X, true);
            startActivity(intent);
            kxd.getInstance().putBoolean(str, false);
        }
    }

    public void showLoadingView() {
        if (this.customLoadingDialog == null) {
            this.customLoadingDialog = new doh(requireContext());
        }
        this.customLoadingDialog.show();
    }

    public void startReceiver() {
        r59.d(TAG, "配对成功: startReceiver = ");
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        requireActivity().registerReceiver(this.mReceiver, intentFilter);
        this.isRegisterReceiver = true;
    }

    public void startToTransView(Intent intent, w69 mode) {
        int i = hv6.o;
        String str = hv6.q;
        kxd.getInstance().putBoolean("SP_KEY_SUPPORT_TRANS_STATUS", true);
        String str2 = hv6.r;
        String str3 = hv6.b;
        if (this.isCheckAuthing) {
            showLoadingView();
            return;
        }
        if (i == 0) {
            AiWebSocketManager.getInstance().setCanUseAi(false);
            AiWebSocketManager.getInstance().stopAi();
            if (this.isConnectBt) {
                toTrans(intent, mode);
                return;
            } else {
                showGoSettingDialog();
                return;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (i == 2) {
                showBindDeviceDialog();
                return;
            } else {
                vdg.showToastShort(str);
                return;
            }
        }
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            vdg.showToastShort(getString(R.string.eyevue_add_device_dialog_tip));
        } else {
            showBindDeviceDialog();
        }
    }

    public void toTrans(Intent intent, w69 mode) {
        String string = kxd.getInstance().getString("KEY_TOKEN");
        boolean z = kxd.getInstance().getBoolean("SP_KEY_TRANS_LOGIN_SKIP", false);
        if (z) {
            startActivity(intent);
        } else if (TextUtils.isEmpty(string) || z) {
            toLoginActivity(mode);
        } else {
            startActivity(intent);
        }
    }

    public void updateCheckAuthingFromCache() {
        if (hasAuthedCache()) {
            this.isCheckAuthing = false;
            dismissLoadingView();
        }
    }
}
