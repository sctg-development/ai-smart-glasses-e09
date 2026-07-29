package com.eyevue.glassapp.view.setting;

import android.app.Activity;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.common.bean.DeviceSettingBean;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.view.setting.EyevueDeviceGestureActivity;
import com.watchfun.base.BaseActivity;
import defpackage.ha;
import defpackage.mcd;
import defpackage.o24;
import defpackage.zn0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueDeviceGestureActivity extends BaseActivity<ha> {
    public int F;
    public int H;
    public int L;
    public int M;
    public int N;
    public mcd Q;
    public boolean X;
    public o24 f;
    public List<DeviceSettingBean> m;
    public final int a = 0;
    public final int b = 1;
    public final int c = 2;
    public final int d = 3;
    public final int e = 4;
    public HashMap<Integer, String> C = new HashMap<>();

    public class a implements ModBleResponse.onGestureListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGesture$0(int i, int i2) {
            if (i == 7) {
                EyevueDeviceGestureActivity.this.F = i2;
                ((ha) ((BaseActivity) EyevueDeviceGestureActivity.this).binding).M.setText((CharSequence) EyevueDeviceGestureActivity.this.C.get(Integer.valueOf(i2)));
                EyevueDeviceGestureActivity.this.showSettingSuccess();
                return;
            }
            if (i == 8) {
                EyevueDeviceGestureActivity.this.H = i2;
                ((ha) ((BaseActivity) EyevueDeviceGestureActivity.this).binding).L.setText((CharSequence) EyevueDeviceGestureActivity.this.C.get(Integer.valueOf(i2)));
                EyevueDeviceGestureActivity.this.showSettingSuccess();
                return;
            }
            if (i == 9) {
                EyevueDeviceGestureActivity.this.L = i2;
                ((ha) ((BaseActivity) EyevueDeviceGestureActivity.this).binding).H.setText((CharSequence) EyevueDeviceGestureActivity.this.C.get(Integer.valueOf(i2)));
                EyevueDeviceGestureActivity.this.showSettingSuccess();
            } else if (i == 16) {
                EyevueDeviceGestureActivity.this.M = i2;
                ((ha) ((BaseActivity) EyevueDeviceGestureActivity.this).binding).F.setText((CharSequence) EyevueDeviceGestureActivity.this.C.get(Integer.valueOf(i2)));
                EyevueDeviceGestureActivity.this.showSettingSuccess();
            } else {
                if (i != 17) {
                    return;
                }
                EyevueDeviceGestureActivity.this.N = i2;
                ((ha) ((BaseActivity) EyevueDeviceGestureActivity.this).binding).N.setText((CharSequence) EyevueDeviceGestureActivity.this.C.get(Integer.valueOf(i2)));
                EyevueDeviceGestureActivity.this.showSettingSuccess();
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.onGestureListener
        public void onGesture(final int commandId, final int gesture) {
            EyevueDeviceGestureActivity.this.runOnUiThread(new Runnable() { // from class: ka5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onGesture$0(commandId, gesture);
                }
            });
        }
    }

    public class b implements mcd.c {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onAgree$0() {
            ModUtils.sendViaBle().appGetDeviceStatus();
        }

        @Override // mcd.c
        public void onAgree() {
            ModUtils.sendViaBle().gestureRecover();
            k.runOnUiThreadDelayed(new Runnable() { // from class: la5
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueDeviceGestureActivity.b.lambda$onAgree$0();
                }
            }, 1000L);
        }

        @Override // mcd.c
        public void onDisagree() {
        }
    }

    private void initListener() {
        ((ha) this.binding).f.setOnClickListener(new View.OnClickListener() { // from class: da5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$0(view);
            }
        });
        ((ha) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: ea5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$1(view);
            }
        });
        ((ha) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: fa5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$2(view);
            }
        });
        ((ha) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: ga5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$3(view);
            }
        });
        ((ha) this.binding).m.setOnClickListener(new View.OnClickListener() { // from class: ha5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$4(view);
            }
        });
        ((ha) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: ia5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initListener$5(view);
            }
        });
        ModUtils.modBleResponse().setOnGestureListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view) {
        showSettingDialog(0, getString(R.string.string_slide_forward), this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view) {
        showSettingDialog(1, getString(R.string.string_slide_back), this.H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(View view) {
        showSettingDialog(2, getString(R.string.eyevue_single_click), this.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        showSettingDialog(3, getString(R.string.eyevue_double_click), this.M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$4(View view) {
        showSettingDialog(4, getString(R.string.eyevue_three_click), this.N);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$5(View view) {
        showRecoverDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSettingDialog$6(int i, int i2) {
        if (i == 0) {
            ModUtils.sendViaBle().gestureFrontSwipe(i2);
        } else if (i == 1) {
            ModUtils.sendViaBle().gestureBackSwipe(i2);
        } else if (i == 2) {
            ModUtils.sendViaBle().gestureClick(i2);
        } else if (i == 3) {
            ModUtils.sendViaBle().gestureDoubleClick(i2);
        } else if (i == 4) {
            ModUtils.sendViaBle().gestureTripleClick(i2);
        }
        this.X = true;
    }

    private void showRecoverDialog() {
        if (this.Q == null) {
            this.Q = new mcd(this, new b());
        }
        mcd mcdVar = this.Q;
        if (mcdVar == null || mcdVar.isShowing()) {
            return;
        }
        this.Q.show();
    }

    private void showSettingDialog(final int type, String title, int intValue) {
        o24 o24Var = this.f;
        if (o24Var != null) {
            o24Var.dismiss();
            this.f = null;
        }
        o24 o24Var2 = new o24(this, title, this.m, intValue, new o24.a() { // from class: ja5
            @Override // o24.a
            public final void onValue(int i) {
                this.a.lambda$showSettingDialog$6(type, i);
            }
        });
        this.f = o24Var2;
        o24Var2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSettingSuccess() {
        if (this.X) {
            ToastUtils.showShort(getString(R.string.string_setting_success));
            this.X = false;
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setStatusBarLightMode((Activity) this, false);
        ((ha) this.binding).C.setTitle(getString(R.string.string_device_gesture));
        this.m = Arrays.asList(new DeviceSettingBean(getString(R.string.string_next_song), Command.Param.MUSIC_NEXT, 52), new DeviceSettingBean(getString(R.string.string_pre_song), Command.Param.MUSIC_PREV, 51), new DeviceSettingBean(getString(R.string.string_pause_play_answer), Command.Param.VOLUME_PAUSE_PLAY_ANSWER_HANGUP, 50), new DeviceSettingBean(getString(R.string.string_volume_up), Command.Param.VOLUME_BIG, 49), new DeviceSettingBean(getString(R.string.string_volume_down), Command.Param.VOLUME_SMALL, 48));
        this.C.put(Integer.valueOf(Command.Param.MUSIC_NEXT), getString(R.string.string_next_song));
        this.C.put(Integer.valueOf(Command.Param.MUSIC_PREV), getString(R.string.string_pre_song));
        this.C.put(Integer.valueOf(Command.Param.VOLUME_PAUSE_PLAY_ANSWER_HANGUP), getString(R.string.string_pause_play_answer));
        this.C.put(Integer.valueOf(Command.Param.VOLUME_BIG), getString(R.string.string_volume_up));
        this.C.put(Integer.valueOf(Command.Param.VOLUME_SMALL), getString(R.string.string_volume_down));
        initListener();
        ModUtils.sendViaBle().appGetDeviceStatus();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ha getViewBinding() {
        return ha.inflate(getLayoutInflater());
    }
}
