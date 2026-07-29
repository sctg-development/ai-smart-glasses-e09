package com.eyevue.glassapp.view.home;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.bean.AITransBean;
import com.eyevue.common.bean.ProjectInfoBean;
import com.eyevue.common.bean.SupportDeviceBean;
import com.eyevue.common.bean.ota.OtaBean;
import com.eyevue.common.bean.update.VersionData;
import com.eyevue.glassapp.base.BaseBluetoothFragment;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.database.device.DeviceInfoBean;
import com.eyevue.glassapp.database.device.DeviceListDao;
import com.eyevue.glassapp.database.device.DeviceListDatabase;
import com.eyevue.glassapp.floatwindow.service.DaemonService;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.helper.UpdateHelper;
import com.eyevue.glassapp.location.LocationManager;
import com.eyevue.glassapp.services.EyevueAiService;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.view.MainActivity;
import com.eyevue.glassapp.view.alarmclock.EyevueAlarmClockActivity;
import com.eyevue.glassapp.view.connect.EyevueDeviceListActivity;
import com.eyevue.glassapp.view.guidance.EyevueGuideActivity;
import com.eyevue.glassapp.view.guidance.EyevueVoiceAssistantActivity;
import com.eyevue.glassapp.view.home.HomeFragment;
import com.eyevue.glassapp.view.live.EyevueLiveActivity;
import com.eyevue.glassapp.view.live.EyevueTLiveActivity;
import com.eyevue.glassapp.view.setting.EyevueDeviceSettingActivity;
import com.eyevue.glassapp.view.setting.EyevueOtaActivity;
import com.eyevue.glassapp.view.setting.EyevueTOtaActivity;
import com.eyevue.glassapp.view.sound.EyevueQuickVolumeActivity;
import com.eyevue.glassapp.view.translate.headsetmodel.TransAiActivity;
import com.eyevue.glassapp.view.translate.simultaneous.RealTimeTranslationActivity;
import com.eyevue.glassapp.view.translate.transfreely.TransChatFreelyActivity;
import com.google.gson.Gson;
import com.watchfun.callvideo.activity.TransVideoActivity;
import com.watchfun.transphoto.PhotoTransActivity;
import com.watchfun.voicenotes.RecordActivity;
import com.watchfun.voicenotes.VoiceNoteActivityV1;
import com.watchfun.voicenotes.VoiceNoteActivityV2;
import com.watchfun.voicenotes.bean.BleConnectStatusEvent;
import defpackage.b24;
import defpackage.b81;
import defpackage.bj7;
import defpackage.e07;
import defpackage.e0b;
import defpackage.eu5;
import defpackage.f9h;
import defpackage.fr2;
import defpackage.frb;
import defpackage.g5h;
import defpackage.gc;
import defpackage.gx2;
import defpackage.hc2;
import defpackage.hv6;
import defpackage.hvf;
import defpackage.hxd;
import defpackage.i5h;
import defpackage.irb;
import defpackage.iv6;
import defpackage.ixc;
import defpackage.km;
import defpackage.kxc;
import defpackage.kxd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mrb;
import defpackage.mv1;
import defpackage.nc;
import defpackage.ni6;
import defpackage.nof;
import defpackage.oy8;
import defpackage.q74;
import defpackage.r14;
import defpackage.r21;
import defpackage.r24;
import defpackage.r59;
import defpackage.r71;
import defpackage.rc;
import defpackage.t14;
import defpackage.tsf;
import defpackage.vnh;
import defpackage.vua;
import defpackage.w69;
import defpackage.wdg;
import defpackage.wle;
import defpackage.wnh;
import defpackage.xgb;
import defpackage.y30;
import defpackage.y6c;
import defpackage.zn0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class HomeFragment extends BaseBluetoothFragment<ni6> implements ixc.b, r14.b, BaseBluetoothFragment.f, xgb<Boolean>, frb.b, g5h.b {
    public static final String B1 = "HomeFragment";
    public hc2 A1;
    public boolean C;
    public long F;
    public DeviceListDao L;
    public GridLayoutManager M;
    public defpackage.h N;
    public wnh Q;
    public vnh X;
    public t14 Y;
    public int Z;
    public kxc a;
    public Runnable c;
    public boolean d;
    public boolean e;
    public fr2 f;
    public int h1;
    public boolean j1;
    public boolean k1;
    public String l1;
    public b81 m;
    public String m1;
    public mrb n1;
    public i5h o1;
    public rc<Intent> p1;
    public boolean q1;
    public BluetoothDevice r1;
    public mv1 s1;
    public final Handler b = new Handler();
    public final int H = 6;
    public final int g1 = 3;
    public final int i1 = 3;
    public Runnable t1 = new j();
    public final nof<r71> u1 = new nof() { // from class: b87
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$12((r71) obj);
        }
    };
    public final ModBleResponse.OnBatterDataListener v1 = new l();
    public final nof<b24> w1 = new nof() { // from class: c87
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$13((b24) obj);
        }
    };
    public final nof<irb> x1 = new nof() { // from class: d87
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$14((irb) obj);
        }
    };
    public final nof<r21> y1 = new m();
    public final rc<String[]> z1 = registerForActivityResult(new nc.k(), new gc() { // from class: e87
        @Override // defpackage.gc
        public final void onActivityResult(Object obj) {
            this.a.lambda$new$17((Map) obj);
        }
    });

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!ModUtils.bleCore.isConnected()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            if (iv6.H || iv6.G) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_recording_tip));
            } else if (iv6.I) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_isp_importing));
            } else {
                HomeFragment.this.startActivity(new Intent(HomeFragment.this.getContext(), (Class<?>) EyevueGuideActivity.class));
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!ModUtils.bleCore.isConnected()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            if (iv6.H || iv6.G) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_recording_tip));
            } else if (iv6.I) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_isp_importing));
            } else {
                ModUtils.sendViaBle().takePhoto(Command.Param.TAKE_PHOTO_THUMBNAIL);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!ModUtils.bleCore.isConnected()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            if (iv6.H) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_recording_tip));
                return;
            }
            if (iv6.I) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_isp_importing));
            } else if (iv6.G) {
                ModUtils.sendViaBle().stopRecord();
            } else {
                ModUtils.sendViaBle().startRecord();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!ModUtils.bleCore.isConnected()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            if (iv6.G) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_recording_tip));
                return;
            }
            if (iv6.I) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_isp_importing));
            } else if (iv6.H) {
                ModUtils.sendViaBle().controlRecordAudio(Command.Param.RECORD_AUDIO_END);
            } else {
                ModUtils.sendViaBle().controlRecordAudio(Command.Param.RECORD_AUDIO_START);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ModUtils.bleCore.isConnected()) {
                HomeFragment.this.startActivity(new Intent(HomeFragment.this.requireContext(), (Class<?>) EyevueQuickVolumeActivity.class));
            } else {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!ModUtils.bleCore.isConnected()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            if (iv6.H || iv6.G) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_recording_tip));
                return;
            }
            if (iv6.I) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.string_isp_importing));
            } else if (iv6.h < 20) {
                ToastUtils.showShort(HomeFragment.this.getString(R.string.string_eyevue_live_media_low_battery_tip));
            } else {
                HomeFragment.this.startActivity(new Intent(HomeFragment.this.requireContext(), (Class<?>) (iv6.r ? EyevueTLiveActivity.class : EyevueLiveActivity.class)));
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            HomeFragment.this.startActivity(new Intent(HomeFragment.this.requireContext(), (Class<?>) EyevueVoiceAssistantActivity.class));
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (HomeFragment.this.r1 != null) {
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).e.setText(HomeFragment.this.getString(R.string.eyevue_status_connecting));
                HomeFragment homeFragment = HomeFragment.this;
                BluetoothDevice bluetoothDeviceFindTargetBondedDevice = homeFragment.findTargetBondedDevice(homeFragment.r1);
                if (bluetoothDeviceFindTargetBondedDevice == null || bluetoothDeviceFindTargetBondedDevice.getBondState() != 12) {
                    if (bluetoothDeviceFindTargetBondedDevice == null) {
                        bluetoothDeviceFindTargetBondedDevice = HomeFragment.this.r1;
                    }
                    BluetoothUtil.createBond(bluetoothDeviceFindTargetBondedDevice, 1);
                } else {
                    ModUtils.sendViaBle().connectA2dp();
                    HomeFragment.this.b.removeCallbacks(HomeFragment.this.t1);
                    HomeFragment.this.b.postDelayed(HomeFragment.this.t1, 10000L);
                }
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            HomeFragment.this.startActivity(new Intent(HomeFragment.this.getContext(), (Class<?>) EyevueAlarmClockActivity.class));
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((BaseBluetoothFragment) HomeFragment.this).binding == null || ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).e.getVisibility() != 0) {
                return;
            }
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).e.setText(HomeFragment.this.getString(R.string.string_click_connect));
        }
    }

    public class k extends ViewPager2.OnPageChangeCallback {
        public k() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            if (HomeFragment.this.Q != null) {
                HomeFragment.this.Q.setSelectPosition(position);
            }
        }
    }

    public class l implements ModBleResponse.OnBatterDataListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBatterData$0(int i, boolean z) {
            if (((BaseBluetoothFragment) HomeFragment.this).binding != null) {
                if (i < 0) {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).b.setVisibility(8);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).v1.setVisibility(8);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).w1.setVisibility(8);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).h1.setVisibility(8);
                } else if (ModUtils.bleCore.isConnected()) {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).b.setVisibility(0);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).v1.setVisibility(0);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).w1.setVisibility(0);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).b.setPower(i);
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).v1.setText(i + bj7.a);
                    if (z) {
                        ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).h1.setVisibility(0);
                    } else {
                        ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).h1.setVisibility(8);
                    }
                }
                iv6.h = i;
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnBatterDataListener
        public void onBatterData(final int value, final boolean isCharging) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: p87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onBatterData$0(value, isCharging);
                }
            });
        }
    }

    public class m implements nof<r21> {
        public m() {
        }

        @Override // defpackage.nof
        public void onEvent(r21 bleConnectEvent) {
            if (((BaseBluetoothFragment) HomeFragment.this).binding != null) {
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).k1.setVisibility(0);
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).y1.setText(HomeFragment.this.getString(R.string.string_connect_new_device) + bleConnectEvent.b);
                if (HomeFragment.this.f == null || !HomeFragment.this.f.isShowing()) {
                    return;
                }
                HomeFragment.this.f.dismiss();
            }
        }
    }

    public class n implements mv1.b {
        public n() {
        }

        @Override // mv1.b
        public void onAgree() {
        }

        @Override // mv1.b
        public void onDisagree() {
        }
    }

    public class o implements fr2.n {
        public o() {
        }

        @Override // fr2.n
        public void onFinish() {
        }
    }

    public class p implements DialogInterface.OnDismissListener {
        public p() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (HomeFragment.this.k1 && ModUtils.bleCore.isConnected() && !TextUtils.isEmpty(hv6.b)) {
                HomeFragment.this.showGuideAct();
            }
        }
    }

    public class q implements b81.a {
        public q() {
        }

        @Override // b81.a
        public void onOk() {
        }
    }

    public class r implements ModBleResponse.OnTakePhotoStatusListener {
        public r() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTakePhotoState$0(boolean z) {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnTakePhotoStatusListener
        public void onTakePhotoState(final boolean isTakePhoto) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: o87
                @Override // java.lang.Runnable
                public final void run() {
                    HomeFragment.r.lambda$onTakePhotoState$0(isTakePhoto);
                }
            });
        }
    }

    public class s implements ModBleResponse.OnTakeVideoStatusListener {
        public s() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTakeVideoState$0(boolean z) {
            if (((BaseBluetoothFragment) HomeFragment.this).binding == null) {
                return;
            }
            iv6.G = z;
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).m1.setVisibility(z ? 0 : 8);
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).A1.setText(z ? R.string.string_video_recoeding : R.string.string_take_video);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnTakeVideoStatusListener
        public void onTakeVideoState(final boolean isTakeVideo) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: q87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onTakeVideoState$0(isTakeVideo);
                }
            });
        }
    }

    public class t implements ModBleResponse.OnTakeAudioStatusListener {
        public t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTakeAudioState$0(boolean z) {
            if (((BaseBluetoothFragment) HomeFragment.this).binding == null) {
                return;
            }
            iv6.H = z;
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).l1.setVisibility(z ? 0 : 8);
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).z1.setText(z ? R.string.string_audio_recoeding : R.string.string_record);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnTakeAudioStatusListener
        public void onTakeAudioState(final boolean isTakeAudio) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: r87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onTakeAudioState$0(isTakeAudio);
                }
            });
        }
    }

    public class u implements ModBleResponse.OnCustomerListener {
        public u() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCustomer$0(String str) {
            if (!str.contains(r24.d) && !str.contains(r24.e)) {
                HomeFragment.this.j1 = false;
                return;
            }
            HomeFragment.this.j1 = true;
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).i1.showHomeImg(null);
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnCustomerListener
        public void onCustomer(final String customer, String project) {
            r59.e(HomeFragment.B1, customer + ":::::" + project);
            HomeFragment.this.l1 = project + customer;
            HomeFragment homeFragment = HomeFragment.this;
            homeFragment.isCheckAuthing = homeFragment.hasAuthedCache() ^ true;
            if (!HomeFragment.this.k1) {
                r59.e(HomeFragment.B1, "开始请求鉴权接口:" + HomeFragment.this.l1);
                HomeFragment.this.a.requestData(HomeFragment.this.l1);
            }
            ModUtils.sendViaBle().appGetDevicdInfo();
            if (project.startsWith("T")) {
                iv6.r = true;
            } else {
                iv6.r = false;
            }
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: s87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onCustomer$0(customer);
                }
            });
        }
    }

    public class v implements ModBleResponse.OnSupportFunctionListener {
        public v() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSupport$0(boolean z, boolean z2) {
            if (((BaseBluetoothFragment) HomeFragment.this).binding != null) {
                if (!iv6.J && z) {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).L.setVisibility(0);
                } else {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).L.setVisibility(8);
                }
                if (z2) {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).M.setVisibility(0);
                } else {
                    ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).M.setVisibility(8);
                }
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnSupportFunctionListener
        public void onSupport(final boolean supportLive, final boolean supportQuickVolume) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: t87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onSupport$0(supportLive, supportQuickVolume);
                }
            });
        }
    }

    public class w implements ModBleResponse.OnDeviceInfoListener {
        public w() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnDeviceInfoListener
        public void onDeviceInfo(String btVersion, String ispVersion, String deviceVersion) {
            HomeFragment.this.m1 = btVersion;
            if (HomeFragment.this.q1) {
                return;
            }
            HomeFragment.this.n1.requestData(HomeFragment.this.m1, HomeFragment.this.l1);
        }
    }

    public class x implements View.OnClickListener {
        public x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!BluetoothUtil.isBluetoothEnable()) {
                wdg.showToastShort(HomeFragment.this.getString(R.string.eyevue_bluetooth_is_close));
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).k1.setVisibility(8);
                HomeFragment.this.openBluetoothSettings();
                return;
            }
            if (HomeFragment.this.F >= 6) {
                if (((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).k1.getVisibility() == 0) {
                    return;
                }
                HomeFragment.this.showGuideDialog(1);
                return;
            }
            DeviceInfoBean latestOne = HomeFragment.this.L.getLatestOne();
            if (latestOne == null || TextUtils.isEmpty(latestOne.getMac())) {
                return;
            }
            HomeFragment.M(HomeFragment.this);
            ModUtils.bleCore.connect(latestOne.getMac());
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).k1.setVisibility(0);
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).y1.setText(HomeFragment.this.getString(R.string.eyevue_connect_glasses) + latestOne.getName());
            com.bumptech.glide.a.with(HomeFragment.this.getContext()).asGif().load(Integer.valueOf(R.drawable.gif_reconnect)).diskCacheStrategy(q74.d).into(((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).k1);
            ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).i1.showHomeImg(null);
            if (TextUtils.isEmpty(latestOne.getName()) || !(latestOne.getName().contains(r24.d) || latestOne.getName().contains(r24.e))) {
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).i1.setImageResource(R.drawable.ic_default_icon);
            } else {
                ((ni6) ((BaseBluetoothFragment) HomeFragment.this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
            }
        }
    }

    public class y implements View.OnClickListener {
        public y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomeFragment.this.startActivity(new Intent(HomeFragment.this.getContext(), (Class<?>) EyevueDeviceListActivity.class));
        }
    }

    public static /* synthetic */ long M(HomeFragment homeFragment) {
        long j2 = homeFragment.F;
        homeFragment.F = 1 + j2;
        return j2;
    }

    private void addDevicePermission() {
        try {
            if (PermissionUtil.isHasScanPermission(getContext()) && PermissionUtil.isHasConnectPermission(getContext())) {
                startReceiver();
                showGuideDialog(0);
            } else if (Build.VERSION.SDK_INT >= 31 && (!PermissionUtil.isHasScanPermission(getContext()) || !PermissionUtil.isHasConnectPermission(getContext()))) {
                this.z1.launch(new String[]{y6c.u, y6c.v});
            }
        } catch (SecurityException e2) {
            Log.e("PermissionError", "权限请求失败: " + e2.getMessage());
        }
    }

    private void applyProjectInfo(ProjectInfoBean projectInfo) {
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
        hv6.w = e07.toJson(projectInfo.getAiModels());
        hv6.y = projectInfo.getSpeechProvider();
        hv6.z = projectInfo.getTranslationProvider();
        hv6.A = projectInfo.getTtsProvider();
        iv6.E = projectInfo.getOfflineCommands();
        iv6.F = projectInfo.getAiModelAwakening();
        iv6.g = projectInfo.isSupportTextTranslation();
        iv6.b = TextUtils.isEmpty(projectInfo.getProjectFunctionType()) ? iv6.a : projectInfo.getProjectFunctionType();
        iv6.c = projectInfo.getProjectCompatibleSdk();
        iv6.d = projectInfo.getAiModelAwakening();
        iv6.j = projectInfo.isSupportVoiceNotesV1();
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
        if (TextUtils.isEmpty(projectInfo.getRealtimeProvider())) {
            return;
        }
        iv6.l = Integer.parseInt(projectInfo.getRealtimeProvider());
    }

    private void cancelTimeoutTimer() {
        Runnable runnable = this.c;
        if (runnable != null) {
            this.b.removeCallbacks(runnable);
            this.c = null;
        }
    }

    private void checkConnect() {
        if (iv6.f) {
            iv6.f = false;
            hvf hvfVar = new hvf();
            hvfVar.a = 1;
            e0b.defaultCenter().publish(hvfVar);
            b24 b24Var = new b24();
            b24Var.a = 1;
            e0b.defaultCenter().publish(b24Var);
        }
    }

    private void checkStoragePermission(VersionData versionData, boolean isClick) {
        if (gx2.checkSelfPermission(getActivity(), y6c.E) != 0) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{y6c.E}, 10000);
        } else {
            UpdateHelper.getInstance().checkVersion(getActivity(), versionData, this.p1, isClick);
        }
    }

    private void dismissTipDialog() {
        b81 b81Var = this.m;
        if (b81Var != null) {
            if (b81Var.isShowing()) {
                this.m.dismiss();
            }
            this.m = null;
        }
    }

    private void dismisscheckDeiceDialog() {
        mv1 mv1Var = this.s1;
        if (mv1Var != null) {
            if (mv1Var.isShowing()) {
                this.s1.dismiss();
            }
            this.s1 = null;
        }
    }

    private VersionData getData(String text) {
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        return (VersionData) new Gson().fromJson(text, VersionData.class);
    }

    private void initLocation() {
        if (PermissionUtil.isHasLocationPermission(getContext()) && PermissionUtil.checkGpsProviderEnable(getContext())) {
            r59.e(B1, "有权限去，去定位");
            LocationManager.getInstance().startLocation();
        }
    }

    private void initTransView() {
        if (this.e) {
            return;
        }
        this.e = true;
        if (((BaseBluetoothFragment) this).binding != 0) {
            this.M = new GridLayoutManager(getContext(), 3);
            ((ni6) ((BaseBluetoothFragment) this).binding).s1.setPadding(0, 0, 0, 0);
            ((ni6) ((BaseBluetoothFragment) this).binding).s1.setLayoutManager(this.M);
            ((ni6) ((BaseBluetoothFragment) this).binding).s1.addItemDecoration(hxd.builder().type(0).prop(f9h.dip2px(getContext(), 12.0f), f9h.dip2px(getContext(), 0.0f), true, true).buildType().type(1).prop(f9h.dip2px(getContext(), 12.0f), f9h.dip2px(getContext(), 0.0f), true, true).buildType().type(2).prop(f9h.dip2px(getContext(), 12.0f), f9h.dip2px(getContext(), 12.0f), true, true).buildType().build());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AITransBean(R.drawable.ic_main_ai_record, R.string.string_ai_record));
        arrayList.add(new AITransBean(R.drawable.ic_main_trans, R.string.trans_phone_tip));
        arrayList.add(new AITransBean(R.drawable.ic_main_realtime, R.string.string_realtime_trans_tip));
        arrayList.add(new AITransBean(R.drawable.ic_main_video_trans, R.string.trans_video_or_audio_tip));
        arrayList.add(new AITransBean(R.drawable.ic_main_glasses_phone, R.string.trans_ear_glasses_tip));
        arrayList.add(new AITransBean(R.drawable.ic_main_photo_trans, R.string.trans_photo_tip));
        defpackage.h hVar = new defpackage.h(arrayList, getContext());
        this.N = hVar;
        hVar.setOnItemClickListener(new h.e() { // from class: x77
            @Override // h.e
            public final void onItemClick(AITransBean aITransBean) {
                this.a.lambda$initTransView$5(aITransBean);
            }
        });
        T t2 = ((BaseBluetoothFragment) this).binding;
        if (t2 != 0) {
            ((ni6) t2).s1.setAdapter(this.N);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTransView$5(AITransBean aITransBean) {
        if (f9h.isFastClick()) {
            return;
        }
        if (aITransBean.getIconResId() == R.drawable.ic_main_realtime) {
            startToTransView(new Intent(getContext(), (Class<?>) RealTimeTranslationActivity.class), w69.REAL_TIME_TRANS);
            return;
        }
        if (aITransBean.getIconResId() == R.drawable.ic_main_trans) {
            AiWebSocketManager.getInstance().setCanUseAi(false);
            AiWebSocketManager.getInstance().stopAi();
            toTrans(new Intent(getContext(), (Class<?>) TransChatFreelyActivity.class), w69.TRANSLATOR);
            return;
        }
        if (aITransBean.getIconResId() == R.drawable.ic_main_glasses_phone) {
            startToTransView(new Intent(getContext(), (Class<?>) TransAiActivity.class), w69.PHONE_HEADSET);
            return;
        }
        if (aITransBean.getIconResId() != R.drawable.ic_main_ai_record) {
            if (aITransBean.getIconResId() == R.drawable.ic_main_photo_trans) {
                startToTransView(new Intent(getContext(), (Class<?>) PhotoTransActivity.class), w69.PHOTO_TRANS);
                return;
            } else {
                if (aITransBean.getIconResId() == R.drawable.ic_main_video_trans) {
                    startToTransView(new Intent(getContext(), (Class<?>) TransVideoActivity.class), w69.VIDEO_AUDIO_CALL);
                    return;
                }
                return;
            }
        }
        if (iv6.j) {
            r59.e(B1, "使用V1版本的语音笔记");
            startToTransView(new Intent(getContext(), (Class<?>) VoiceNoteActivityV2.class), w69.AI_RECORD);
        } else {
            Intent intent = new Intent(getContext(), (Class<?>) VoiceNoteActivityV1.class);
            intent.putExtra(RecordActivity.o1, true);
            intent.putExtra(RecordActivity.p1, true);
            startToTransView(intent, w69.VOICE_NOTE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$initView$1(String str, List list, String str2) {
        return getString(R.string.network_all_domains_failed_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$2(String str, List list, String str2, String str3) {
        if (str2.isEmpty()) {
            return;
        }
        ToastUtils.showLong(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$10() {
        Resources resources;
        if (!iv6.B || !isAdded() || getActivity() == null || (resources = getResources()) == null) {
            return;
        }
        String string = resources.getConfiguration().locale.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if (string.contains("zh")) {
            ModUtils.sendViaBle().setOfflineLanguage(Command.Param.OFFLINE_LANGUAGE_ZH);
        } else {
            ModUtils.sendViaBle().setOfflineLanguage(Command.Param.OFFLINE_LANGUAGE_EN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$11() {
        fr2 fr2Var = this.f;
        if (fr2Var == null || !fr2Var.isShowing()) {
            showCheckDeiceDialog();
            return;
        }
        fr2 fr2Var2 = this.f;
        if ((fr2Var2 == null || fr2Var2.canShowFailView()) && !ModUtils.bleCore.isConnecting()) {
            showGuideDialog(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$12(r71 r71Var) {
        String str = r71Var.a;
        str.hashCode();
        if (str.equals(r71.f)) {
            r59.e(B1, "断开连接:" + this.F);
            this.k1 = false;
            this.isCheckAuthing = false;
            this.q1 = false;
            this.r1 = null;
            dismissLoadingView();
            dismissBindDeviceDialog();
            iv6.r = false;
            iv6.I = false;
            AiWebSocketManager.getInstance().stopAi();
            ((ni6) ((BaseBluetoothFragment) this).binding).k1.setVisibility(8);
            setInitView();
            if (this.F >= 6) {
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: l87
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$new$11();
                    }
                }, 500L);
                return;
            }
            fr2 fr2Var = this.f;
            if ((fr2Var != null && fr2Var.isShowing()) || (com.blankj.utilcode.util.a.getTopActivity() instanceof EyevueOtaActivity) || (com.blankj.utilcode.util.a.getTopActivity() instanceof EyevueTOtaActivity) || ((BaseBluetoothFragment) this).binding == 0) {
                return;
            }
            r59.e(B1, "连接失败，重新连接");
            ((ni6) ((BaseBluetoothFragment) this).binding).N.performClick();
            return;
        }
        if (str.equals(r71.e)) {
            if (!TextUtils.isEmpty(r71Var.c)) {
                if (r71Var.c.contains(r24.d) || r71Var.c.contains(r24.e)) {
                    this.j1 = true;
                } else {
                    this.j1 = false;
                }
            }
            r59.e(B1, "连接成功");
            this.F = 0L;
            BluetoothDevice bluetoothDevice = r71Var.d;
            this.r1 = bluetoothDevice;
            saveDevice(bluetoothDevice);
            restoreProjectInfoForConnectedDevice(hv6.b);
            searBoundDevice();
            T t2 = ((BaseBluetoothFragment) this).binding;
            if (t2 != 0) {
                ((ni6) t2).w1.setText(getString(R.string.eyevue_status_connected));
                ((ni6) ((BaseBluetoothFragment) this).binding).n1.setVisibility(8);
                ((ni6) ((BaseBluetoothFragment) this).binding).j1.setVisibility(0);
                ((ni6) ((BaseBluetoothFragment) this).binding).N.setVisibility(8);
                ((ni6) ((BaseBluetoothFragment) this).binding).k1.setVisibility(8);
                ((ni6) ((BaseBluetoothFragment) this).binding).x1.setText(hv6.a);
            }
            fr2 fr2Var2 = this.f;
            if ((fr2Var2 == null || !fr2Var2.isShowing()) && com.blankj.utilcode.util.a.getTopActivity() != null && (com.blankj.utilcode.util.a.getTopActivity() instanceof MainActivity)) {
                wdg.showToastShort(getString(R.string.string_connect_success));
            }
            ModUtils.sendViaBle().getDevicePower();
            ModUtils.sendViaBle().getCustomer();
            ModUtils.sendViaBle().appGetDeviceStatus();
            ModUtils.sendViaBle().actionSync();
            ModUtils.sendViaBle().setTime(System.currentTimeMillis());
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: k87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$10();
                }
            }, 3000L);
            saveDeviceToDb(r71Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$13(b24 b24Var) {
        if (b24Var.a == 2) {
            String str = hv6.c;
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
            if (this.j1) {
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                T t2 = ((BaseBluetoothFragment) this).binding;
                if (t2 != 0) {
                    ((ni6) t2).i1.setImageResource(R.drawable.ic_default_icon);
                    return;
                }
                return;
            }
            T t3 = ((BaseBluetoothFragment) this).binding;
            if (t3 != 0) {
                ((ni6) t3).i1.showHomeImg(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$14(irb irbVar) {
        T t2 = ((BaseBluetoothFragment) this).binding;
        if (t2 != 0) {
            ((ni6) t2).N.performClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$17(Map map) {
        if (Build.VERSION.SDK_INT >= 31) {
            Boolean bool = (Boolean) map.get(y6c.v);
            Boolean bool2 = Boolean.TRUE;
            if (bool == bool2) {
                bool = (Boolean) map.get(y6c.u);
            }
            if (bool != bool2) {
                dismissTipDialog();
                wdg.showToastShort(getString(R.string.eyevue_user_denies_permissions));
                return;
            }
            dismissTipDialog();
            StringBuilder sb = new StringBuilder();
            sb.append("mBtPermissionLauncher ==PermissionUtil.checkGpsProviderEnable(this)======");
            sb.append(PermissionUtil.checkGpsProviderEnable(getContext()));
            startReceiver();
            showGuideDialog(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFragmentResume$3() {
        if (((BaseBluetoothFragment) this).binding != 0) {
            List<DeviceInfoBean> all = this.L.getAll();
            if (TextUtils.isEmpty(hv6.b) && all.isEmpty()) {
                showAddDeviceView();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onGetDataSuccess$16() {
        ModUtils.sendViaBle().getSupportFunction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setInitView$4() {
        if (((BaseBluetoothFragment) this).binding != 0) {
            List<DeviceInfoBean> all = this.L.getAll();
            if (TextUtils.isEmpty(hv6.b) && all.isEmpty()) {
                r59.e(B1, TextUtils.isEmpty(hv6.b) + ":出时添加布局::" + all.isEmpty());
                showAddDeviceView();
            }
            initTransView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$6(View view) {
        if (PermissionUtil.isHasScanPermission(getContext()) && PermissionUtil.isHasConnectPermission(getContext())) {
            showGuideDialog(0);
        } else {
            showBlueToothPermissionDialog();
            addDevicePermission();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$7(View view) {
        startActivity(new Intent(getContext(), (Class<?>) EyevueDeviceSettingActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$8(View view) {
        if (((ni6) ((BaseBluetoothFragment) this).binding).k1.getVisibility() == 0) {
            this.F = 0L;
            ModUtils.bleCore.disconnect();
        }
        this.F = 6L;
        showGuideDialog(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$9() {
        ((ni6) ((BaseBluetoothFragment) this).binding).N.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showBtDisConnect$18() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startTimeoutTimer$15() {
        ToastUtils.showShort(R.string.eyevue_network_loss);
        cancelTimeoutTimer();
    }

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    private void reSetBleListener() {
        ModUtils.modBleResponse().setOnTakePhotoStatusListener(new r());
        ModUtils.modBleResponse().setOnTakeVideoStatusListener(new s());
        ModUtils.modBleResponse().setOnTakeAudioStatusListener(new t());
        ModUtils.modBleResponse().setOnCustomerListener(new u());
        ModUtils.modBleResponse().setOnSupportFunctionListener(new v());
        ModUtils.modBleResponse().setOnDeviceInfoListener(new w());
    }

    private void registerVoiceNoteEventCallback() {
        oy8.get(BleConnectStatusEvent.EVENT_KEY_SHOW_DISCONNECT_BT_CONNECT_DIALOG, Boolean.class).observe(this, this);
    }

    private void resetConnectedDeviceProjectInfo() {
        hv6.e = false;
        hv6.g = false;
        hv6.h = false;
        hv6.d = false;
        hv6.f = false;
        hv6.o = -1;
        hv6.q = "";
        hv6.p = 0;
        hv6.i = false;
        hv6.j = false;
        hv6.k = false;
        hv6.l = false;
        hv6.r = "";
        hv6.w = "";
        hv6.y = "";
        hv6.z = "";
        hv6.A = "";
        iv6.E = null;
        iv6.F = "";
        iv6.d = "";
        iv6.o = 6;
        iv6.p = "";
        iv6.e = "";
        iv6.reset();
    }

    private void resetInitCode() {
        hv6.b = "";
        hv6.a = "";
        hv6.c = "";
        hv6.e = false;
        hv6.d = false;
        hv6.f = false;
        hv6.h = false;
        hv6.j = false;
        hv6.k = false;
        hv6.l = false;
        hv6.o = -1;
        hv6.q = "";
        hv6.p = 0;
        hv6.r = "";
        iv6.reset();
        dismissLoadingView();
        this.j1 = false;
        ((ni6) ((BaseBluetoothFragment) this).binding).C.setBackgroundResource(R.drawable.ic_device_setting);
        ((ni6) ((BaseBluetoothFragment) this).binding).L.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).M.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).e.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).y1.setText(getString(R.string.eyevue_connect_glasses));
        ((ni6) ((BaseBluetoothFragment) this).binding).m1.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).A1.setText(R.string.string_take_video);
        ((ni6) ((BaseBluetoothFragment) this).binding).l1.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).z1.setText(R.string.string_record);
        DeviceInfoBean latestOne = this.L.getLatestOne();
        if (latestOne != null && (!ModUtils.bleCore.isConnected() || !BluetoothUtil.isBluetoothEnable() || TextUtils.isEmpty(hv6.b))) {
            restoreProjectInfoFromCache(latestOne);
            showDisConnectBleView(latestOne.getName());
        }
        hvf hvfVar = new hvf();
        hvfVar.a = 1;
        e0b.defaultCenter().publish(hvfVar);
        if (this.C) {
            this.C = false;
            tsf tsfVar = new tsf();
            tsfVar.a = true;
            e0b.defaultCenter().publish(tsfVar);
        }
        oy8.get(BleConnectStatusEvent.EVENT_KEY_DISCONNECT_BT_CONNECT).post(Boolean.TRUE);
    }

    private void restoreProjectInfoForConnectedDevice(String deviceAddress) {
        DeviceListDao deviceListDao;
        if (TextUtils.isEmpty(deviceAddress) || (deviceListDao = this.L) == null) {
            resetConnectedDeviceProjectInfo();
            return;
        }
        DeviceInfoBean deviceByMac = deviceListDao.getDeviceByMac(deviceAddress);
        if (deviceByMac != null) {
            restoreProjectInfoFromCache(deviceByMac);
        } else {
            resetConnectedDeviceProjectInfo();
        }
    }

    private void restoreProjectInfoFromCache(DeviceInfoBean latestOne) {
        if (!TextUtils.isEmpty(latestOne.getProjectInfoJson())) {
            try {
                ProjectInfoBean projectInfoBean = (ProjectInfoBean) e07.fromJson(latestOne.getProjectInfoJson(), ProjectInfoBean.class);
                if (projectInfoBean != null) {
                    applyProjectInfo(projectInfoBean);
                    updateCheckAuthingFromCache();
                    return;
                }
            } catch (Exception e2) {
                r59.e(B1, "恢复项目缓存失败:" + e2.getMessage());
            }
        }
        iv6.b = TextUtils.isEmpty(latestOne.getProjectFunctionType()) ? iv6.a : latestOne.getProjectFunctionType();
        iv6.c = latestOne.getProjectCompatibleSdk();
        hv6.y = latestOne.getSpeechProvider();
        hv6.z = latestOne.getTranslationProvider();
        hv6.A = latestOne.getTtsProvider();
        iv6.l = latestOne.getRealtimeProvider();
        iv6.k = latestOne.isSupportLimitChinaModel();
        updateCheckAuthingFromCache();
    }

    private void saveDevice(BluetoothDevice device) {
        DeviceInfoBean deviceByMac;
        r59.e("------------------------------", "saveDevice " + device.getName() + " is bonded");
        this.C = true;
        ((ni6) ((BaseBluetoothFragment) this).binding).i1.setVisibility(0);
        ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
        if (this.j1) {
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
        } else {
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_default_icon);
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).r1.setVisibility(8);
        ((ni6) ((BaseBluetoothFragment) this).binding).g1.setVisibility(0);
        setConnectView();
        String deviceName = y30.getDeviceName(device);
        hv6.b = device.getAddress();
        hv6.a = deviceName;
        DeviceListDao deviceListDao = this.L;
        if (deviceListDao != null && (deviceByMac = deviceListDao.getDeviceByMac(device.getAddress())) != null && Objects.equals(hv6.b, hv6.a) && !TextUtils.isEmpty(deviceByMac.getName())) {
            hv6.a = deviceByMac.getName();
        }
        onDeviceConnected();
        startTimeoutTimer();
    }

    private void saveDeviceToDb(r71 bluetoothEvent) {
        String name;
        String address;
        if (!TextUtils.isEmpty(bluetoothEvent.c)) {
            name = bluetoothEvent.c;
        } else if (TextUtils.isEmpty(hv6.a)) {
            name = !TextUtils.isEmpty(bluetoothEvent.d.getName()) ? bluetoothEvent.d.getName() : bluetoothEvent.b;
        } else {
            name = hv6.a;
        }
        if (TextUtils.isEmpty(bluetoothEvent.b)) {
            address = !TextUtils.isEmpty(hv6.b) ? hv6.b : bluetoothEvent.d.getAddress();
        } else {
            address = bluetoothEvent.b;
        }
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(address) || !BluetoothUtil.isValidBluetoothAddress(address)) {
            return;
        }
        DeviceInfoBean deviceByMac = this.L.getDeviceByMac(address);
        String str = TextUtils.isEmpty(iv6.b) ? iv6.a : iv6.b;
        String str2 = iv6.c;
        if (deviceByMac == null) {
            this.L.insert(new DeviceInfoBean(name, address, str, str2));
            return;
        }
        deviceByMac.setName(name);
        deviceByMac.setProjectFunctionType(str);
        deviceByMac.setProjectCompatibleSdk(str2);
        deviceByMac.setUpdateTime(System.currentTimeMillis());
        this.L.update(deviceByMac);
    }

    private void sendConnectMsg() {
        BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
        StringBuilder sb = new StringBuilder();
        sb.append("sendConnectMsg: ");
        sb.append(ModUtils.bleCore.isConnected());
        sb.append(":::");
        sb.append(curBluetoothDevice != null);
        r59.e(B1, sb.toString());
        if (!ModUtils.bleCore.isConnected() || curBluetoothDevice == null) {
            return;
        }
        r71 r71Var = new r71();
        r71Var.a = r71.e;
        r71Var.b = curBluetoothDevice.getAddress();
        r71Var.c = curBluetoothDevice.getName();
        r71Var.d = curBluetoothDevice;
        e0b.defaultCenter().publish(r71Var);
    }

    private void setConnectView() {
        if (((BaseBluetoothFragment) this).binding != 0) {
            dismissLoadingView();
            ((ni6) ((BaseBluetoothFragment) this).binding).r1.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).g1.setVisibility(0);
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.setAlpha(1.0f);
        }
        updateHomeView();
    }

    private void setInitView() {
        resetInitCode();
        com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: y77
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setInitView$4();
            }
        });
        b24 b24Var = new b24();
        b24Var.a = 3;
        e0b.defaultCenter().publish(b24Var);
    }

    private void setLister() {
        setOnBluetoothSettingsListener(this);
        ModUtils.modBleResponse().setOnBatterDataListener(this.v1);
        ((ni6) ((BaseBluetoothFragment) this).binding).F.setOnClickListener(new View.OnClickListener() { // from class: w77
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setLister$6(view);
            }
        });
        ((ni6) ((BaseBluetoothFragment) this).binding).C.setOnClickListener(new View.OnClickListener() { // from class: f87
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setLister$7(view);
            }
        });
        ((ni6) ((BaseBluetoothFragment) this).binding).m.setOnClickListener(new View.OnClickListener() { // from class: g87
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setLister$8(view);
            }
        });
        e0b.defaultCenter().subscribeStrongly(r71.class, this.u1);
        if (this.L.getLatestOne() != null && ((ni6) ((BaseBluetoothFragment) this).binding).k1.getVisibility() != 0 && !ModUtils.bleCore.isConnected()) {
            ((ni6) ((BaseBluetoothFragment) this).binding).N.post(new Runnable() { // from class: h87
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setLister$9();
                }
            });
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).N.setOnClickListener(new x());
        ((ni6) ((BaseBluetoothFragment) this).binding).f.setOnClickListener(new y());
        ((ni6) ((BaseBluetoothFragment) this).binding).Z.setOnClickListener(new a());
        ((ni6) ((BaseBluetoothFragment) this).binding).Y.setOnClickListener(new b());
        ((ni6) ((BaseBluetoothFragment) this).binding).X.setOnClickListener(new c());
        ((ni6) ((BaseBluetoothFragment) this).binding).Q.setOnClickListener(new d());
        ((ni6) ((BaseBluetoothFragment) this).binding).M.setOnClickListener(new e());
        ((ni6) ((BaseBluetoothFragment) this).binding).L.setOnClickListener(new f());
        ((ni6) ((BaseBluetoothFragment) this).binding).c.setOnClickListener(new g());
        ((ni6) ((BaseBluetoothFragment) this).binding).e.setOnClickListener(new h());
        ((ni6) ((BaseBluetoothFragment) this).binding).d.setOnClickListener(new i());
    }

    private void showAddDeviceView() {
        if (this.Q == null) {
            this.Q = new wnh();
            ((ni6) ((BaseBluetoothFragment) this).binding).u1.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            ((ni6) ((BaseBluetoothFragment) this).binding).u1.setAdapter(this.Q);
        }
        if (this.X == null) {
            vnh vnhVar = new vnh();
            this.X = vnhVar;
            ((ni6) ((BaseBluetoothFragment) this).binding).E1.setAdapter(vnhVar);
            ((ni6) ((BaseBluetoothFragment) this).binding).E1.setCurrentItem(498, false);
            ((ni6) ((BaseBluetoothFragment) this).binding).E1.registerOnPageChangeCallback(new k());
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).r1.setVisibility(0);
        ((ni6) ((BaseBluetoothFragment) this).binding).g1.setVisibility(8);
    }

    private void showBlueToothPermissionDialog() {
        b81 b81Var = new b81(getContext(), new q());
        this.m = b81Var;
        b81Var.show();
    }

    private void showBtDisConnect() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !isAdded()) {
            return;
        }
        if (this.A1 == null) {
            hc2 hc2Var = new hc2(activity, new hc2.a() { // from class: i87
                @Override // hc2.a
                public final void onOk() {
                    HomeFragment.lambda$showBtDisConnect$18();
                }
            });
            this.A1 = hc2Var;
            hc2Var.setLeftText(getString(R.string.confirm));
            this.A1.setTitle(getString(R.string.device_status_tip));
            this.A1.hideLeftText();
        }
        if (this.A1.isShowing()) {
            return;
        }
        this.A1.show();
    }

    private void showCheckDeiceDialog() {
        if (this.s1 == null) {
            this.s1 = new mv1(requireActivity(), new n());
        }
        mv1 mv1Var = this.s1;
        if (mv1Var != null) {
            mv1Var.show();
        }
    }

    private void showDisConnectBleView(String name) {
        T t2 = ((BaseBluetoothFragment) this).binding;
        if (t2 != 0) {
            ((ni6) t2).x1.setText(getString(R.string.string_connect_new_device));
            ((ni6) ((BaseBluetoothFragment) this).binding).w1.setText(getString(R.string.eyevue_status_disconnect));
            ((ni6) ((BaseBluetoothFragment) this).binding).n1.setVisibility(0);
            ((ni6) ((BaseBluetoothFragment) this).binding).j1.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).b.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).h1.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).v1.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).N.setVisibility(0);
            ((ni6) ((BaseBluetoothFragment) this).binding).k1.setVisibility(8);
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
            if (name.contains(r24.d) || name.contains(r24.e)) {
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
            } else {
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_default_icon);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGuideDialog(int type) {
        if (this.f == null) {
            fr2 fr2Var = new fr2(getContext(), type, new o());
            this.f = fr2Var;
            fr2Var.setOnDismissListener(new p());
        }
        fr2 fr2Var2 = this.f;
        if (fr2Var2 != null) {
            fr2Var2.setCurType(type);
            this.f.show();
        }
    }

    private void startTimeoutTimer() {
        Runnable runnable = new Runnable() { // from class: n87
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startTimeoutTimer$15();
            }
        };
        this.c = runnable;
        this.b.postDelayed(runnable, 5000L);
    }

    private void unRegisterVoiceNoteEventCallback() {
        oy8.get(BleConnectStatusEvent.EVENT_KEY_SHOW_DISCONNECT_BT_CONNECT_DIALOG, Boolean.class).removeObserver(this);
    }

    private void updateHomeView() {
        if (((BaseBluetoothFragment) this).binding == 0 || TextUtils.isEmpty(hv6.r)) {
            return;
        }
        boolean z = hv6.f;
        boolean z2 = hv6.j;
        boolean z3 = iv6.j;
        boolean z4 = hv6.k;
        boolean z5 = hv6.l;
        boolean z6 = hv6.h;
        ArrayList arrayList = new ArrayList();
        if (z2 || z3) {
            arrayList.add(new AITransBean(R.drawable.ic_main_ai_record, R.string.string_ai_record));
        }
        arrayList.add(new AITransBean(R.drawable.ic_main_trans, R.string.trans_phone_tip));
        if (z6) {
            arrayList.add(new AITransBean(R.drawable.ic_main_realtime, R.string.string_realtime_trans_tip));
        }
        if (z5) {
            arrayList.add(new AITransBean(R.drawable.ic_main_video_trans, R.string.trans_video_or_audio_tip));
        }
        if (z) {
            arrayList.add(new AITransBean(R.drawable.ic_main_glasses_phone, R.string.trans_ear_glasses_tip));
        }
        if (z4) {
            arrayList.add(new AITransBean(R.drawable.ic_main_photo_trans, R.string.trans_photo_tip));
        }
        defpackage.h hVar = this.N;
        if (hVar != null) {
            hVar.updateData(arrayList);
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public ni6 provideViewBinding(ViewGroup container) {
        return ni6.inflate(getLayoutInflater(), container, false);
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        this.L = DeviceListDatabase.getDatabase(getContext()).getDeviceListDao();
        this.a = new kxc(this);
        this.n1 = new mrb(this);
        this.Y = new t14(this);
        this.o1 = new i5h(this);
        this.Y.refreshData();
        e0b.defaultCenter().subscriber(b24.class, this.w1);
        e0b.defaultCenter().subscribeStrongly(irb.class, this.x1);
        e0b.defaultCenter().subscribeStrongly(r21.class, this.y1);
        com.watchfun.theme.a.setStatusBarDark(getActivity(), false, false, false, getContext().getColor(R.color.tab_bg));
        zn0.setStatusBarLightMode((Activity) getActivity(), false);
        startReceiver();
        initLocation();
        setInitView();
        setLister();
        sendConnectMsg();
        registerVoiceNoteEventCallback();
        vua.setAllDomainsFailedTipProvider(new vua.b() { // from class: z77
            @Override // vua.b
            public final String provideTip(String str, List list, String str2) {
                return this.a.lambda$initView$1(str, list, str2);
            }
        });
        vua.setOnAllDomainsFailedListener(new vua.c() { // from class: a87
            @Override // vua.c
            public final void onAllDomainsFailed(String str, List list, String str2, String str3) {
                HomeFragment.lambda$initView$2(str, list, str2, str3);
            }
        });
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // r14.b
    public void loadDeviceListError() {
        int i2 = this.h1;
        if (i2 < 3) {
            this.h1 = i2 + 1;
            this.Y.refreshData();
        }
    }

    @Override // r14.b
    public void loadDeviceListSuccess(List<SupportDeviceBean> deviceList, boolean isCache) {
        if (deviceList.isEmpty()) {
            return;
        }
        this.h1 = 0;
        r59.e(B1, "支持的列表::" + e07.toJson(deviceList));
        kxd.getInstance().putString(fr2.y1, e07.toJson(deviceList));
    }

    @Override // g5h.b
    public void loadVersionSuccess(VersionData versionData, boolean isCache) {
        String str = "v" + f9h.getVersion(getActivity());
        if (!versionData.isNeedUpdate() || versionData.getVersion().equals(str)) {
            kxd.getInstance().putString("SP_UPDATE_DATA", "");
            UpdateHelper.getInstance().deleteApkIfExists(getActivity());
        } else {
            kxd.getInstance().putBoolean("SP_UPDATE_GET", true);
            kxd.getInstance().putString("SP_UPDATE_DATA", VersionData.toJson(versionData));
            checkStoragePermission(versionData, false);
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onBondFail() {
        r59.e(B1, "获取经典设备失败");
        this.isConnectBt = false;
        if (((BaseBluetoothFragment) this).binding == 0 || !ModUtils.bleCore.isConnected()) {
            return;
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).e.setText(getString(R.string.string_click_connect));
        ((ni6) ((BaseBluetoothFragment) this).binding).e.setVisibility(0);
        ModUtils.sendViaBle().connectA2dp();
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onBondSuccess(BluetoothDevice device) {
        r59.e(B1, "绑定成功:" + device.getAddress());
        this.isConnectBt = true;
        if (((BaseBluetoothFragment) this).binding != 0 && ModUtils.bleCore.isConnected() && hv6.b.equals(device.getAddress())) {
            ((ni6) ((BaseBluetoothFragment) this).binding).e.setText(getString(R.string.string_click_connect));
            ((ni6) ((BaseBluetoothFragment) this).binding).e.setVisibility(4);
            searBoundDevice();
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onConnectA2dpFail() {
        T t2 = ((BaseBluetoothFragment) this).binding;
        if (t2 != 0) {
            ((ni6) t2).e.setText(getString(R.string.string_click_connect));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(@kya LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        com.watchfun.theme.a.setStatusBarDark(getActivity(), false, false, false, getContext().getColor(R.color.tab_bg));
        zn0.setStatusBarLightMode((Activity) getActivity(), false);
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(b24.class, this.w1);
        e0b.defaultCenter().unsubscribe(r71.class, this.u1);
        e0b.defaultCenter().unsubscribe(irb.class, this.x1);
        e0b.defaultCenter().unsubscribe(r21.class, this.y1);
        unRegisterVoiceNoteEventCallback();
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentFirstVisible() {
        super.onFragmentFirstVisible();
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentPause() {
        super.onFragmentPause();
        this.d = true;
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
        this.d = false;
        com.watchfun.theme.a.setStatusBarDark(getActivity(), false, false, false, getContext().getColor(R.color.tab_bg));
        zn0.setStatusBarLightMode((Activity) getActivity(), false);
        km kmVar = new km();
        kmVar.a = false;
        e0b.defaultCenter().publish(kmVar);
        com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: j87
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onFragmentResume$3();
            }
        });
        if (com.blankj.utilcode.util.g.areNotificationsEnabled() && PermissionUtil.isHasLocationPermission(getContext()) && PermissionUtil.checkGpsProviderEnable(getContext()) && (!wle.isServiceRunning((Class<?>) DaemonService.class) || !wle.isServiceRunning((Class<?>) EyevueAiService.class))) {
            eu5.getInstance(getContext()).create(getActivity());
        }
        reSetBleListener();
        if (!TextUtils.isEmpty(hv6.b) && ModUtils.bleCore.isConnected()) {
            ModUtils.sendViaBle().getDevicePower();
            ModUtils.sendViaBle().appGetDeviceStatus();
            ModUtils.sendViaBle().getSupportFunction();
            ModUtils.sendViaBle().actionSync();
            ModUtils.sendViaBle().getCustomer();
        }
        initLocation();
        checkConnect();
        if (this.k1 && ModUtils.bleCore.isConnected() && !TextUtils.isEmpty(hv6.b)) {
            showGuideAct();
        }
    }

    @Override // frb.b
    public void onGetDataFail(int code, String msg) {
    }

    @Override // ixc.b
    public void onGetDataSuccess(ProjectInfoBean projectInfo, boolean isCache, boolean isRefresh) {
        cancelTimeoutTimer();
        this.Z = 0;
        this.isCheckAuthing = false;
        dismissLoadingView();
        if (isAdded()) {
            if (projectInfo == null) {
                r59.e(B1, "鉴权接口数据为空！");
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
                if (this.j1) {
                    ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
                } else {
                    ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_default_icon);
                }
                setConnectView();
                return;
            }
            r59.e(B1, "请求到鉴权接口:" + e07.toJson(projectInfo));
            applyProjectInfo(projectInfo);
            String imageUrl = projectInfo.getImageUrl();
            if (this.j1) {
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
            } else if (TextUtils.isEmpty(imageUrl)) {
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
                StringBuilder sb = new StringBuilder();
                sb.append("ivDeviceImg---------------------------- ");
                sb.append(imageUrl);
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_default_icon);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("setDataSuccess projectInfo==========imgUrl======= ");
                sb2.append(imageUrl);
                ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(imageUrl);
                hv6.c = imageUrl;
            }
            iv6.f = true;
            if (!this.d) {
                checkConnect();
            }
            setConnectView();
            this.k1 = checkAuth();
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: m87
                @Override // java.lang.Runnable
                public final void run() {
                    HomeFragment.lambda$onGetDataSuccess$16();
                }
            }, 600L);
            if (TextUtils.isEmpty(hv6.a) || TextUtils.isEmpty(hv6.b) || !BluetoothUtil.isValidBluetoothAddress(hv6.b)) {
                return;
            }
            this.L.insert(new DeviceInfoBean(hv6.a, hv6.b, projectInfo.getProjectFunctionType(), projectInfo.getProjectCompatibleSdk(), projectInfo.getSpeechProvider(), projectInfo.getTranslationProvider(), projectInfo.getTtsProvider(), iv6.l, projectInfo.isSupportLimitChinaModel(), e07.toJson(projectInfo)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        VersionData data;
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 10000 && grantResults.length > 0 && grantResults[0] == 0) {
            String string = kxd.getInstance().getString("SP_UPDATE_DATA");
            if (TextUtils.isEmpty(string) || (data = getData(string)) == null) {
                return;
            }
            String str = "v" + f9h.getVersion(getActivity());
            if (!data.isNeedUpdate() || data.getVersion().equals(str)) {
                return;
            }
            UpdateHelper.getInstance().checkVersion(getActivity(), data, this.p1, false);
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onResume() {
        T t2;
        super.onResume();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            setInitView();
        } else {
            if (!PermissionUtil.isHasScanPermission(getActivity()) || !PermissionUtil.isHasConnectPermission(getActivity()) || (t2 = ((BaseBluetoothFragment) this).binding) == 0 || ((ni6) t2).e.getVisibility() == 0) {
                return;
            }
            searBoundDevice();
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void searBoundDeviceSuccess(List<BluetoothDevice> device) {
        r59.e(B1, "searBoundDeviceSuccess 获取经典设备成功:" + device.size());
        boolean zHasTargetDevice = hasTargetDevice(device);
        this.isConnectBt = zHasTargetDevice;
        if (((BaseBluetoothFragment) this).binding == 0 || !ModUtils.bleCore.isConnected()) {
            return;
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).e.setVisibility(zHasTargetDevice ? 4 : 0);
    }

    @Override // defpackage.xgb
    public void onChanged(Boolean isNeedShowBtDisDialog) {
        if (isNeedShowBtDisDialog.booleanValue()) {
            showBtDisConnect();
        }
    }

    @Override // ixc.b
    public void onGetDataFail() {
        cancelTimeoutTimer();
        ((ni6) ((BaseBluetoothFragment) this).binding).i1.showHomeImg(null);
        if (this.j1) {
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_guide_glasses_s100);
        } else {
            ((ni6) ((BaseBluetoothFragment) this).binding).i1.setImageResource(R.drawable.ic_default_icon);
        }
        setConnectView();
        if (this.Z >= 3 || TextUtils.isEmpty(this.l1)) {
            this.isCheckAuthing = false;
            dismissLoadingView();
        } else {
            this.Z++;
            this.a.requestData(this.l1);
            this.isCheckAuthing = !hasAuthedCache();
        }
    }

    @Override // frb.b
    public void onGetDataSuccess(OtaBean otaBean, boolean isCache, boolean isRefresh) {
        this.q1 = true;
        if (otaBean.getBle() == null && otaBean.getWifi() == null) {
            ((ni6) ((BaseBluetoothFragment) this).binding).C.setBackgroundResource(R.drawable.ic_device_setting);
            return;
        }
        OtaBean.WifiDTO wifi = otaBean.getWifi();
        if (wifi != null && wifi.getOtaPackage() != null) {
            ((ni6) ((BaseBluetoothFragment) this).binding).C.setBackgroundResource(R.drawable.ic_device_setting_update);
        }
        OtaBean.BleDTO ble = otaBean.getBle();
        if (ble == null || ble.getOtaPackage() == null) {
            return;
        }
        ((ni6) ((BaseBluetoothFragment) this).binding).C.setBackgroundResource(R.drawable.ic_device_setting_update);
    }
}
