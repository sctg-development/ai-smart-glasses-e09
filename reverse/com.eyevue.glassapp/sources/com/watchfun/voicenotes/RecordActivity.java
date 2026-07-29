package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.translatemodule.BaseWebSocketManager;
import com.watchfun.translatemodule.VoiceWebSocketManager;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import com.watchfun.voicenotes.widget.DialogRecordFragment;
import com.watchfun.voicenotes.widget.DialogRecordHintFragment;
import com.watchfun.voicenotes.widget.DialogRecordStopFragment;
import defpackage.hl;
import defpackage.kxd;
import defpackage.kya;
import defpackage.nrf;
import defpackage.ol;
import defpackage.oy8;
import defpackage.ptb;
import defpackage.rkb;
import defpackage.ulb;
import defpackage.v85;
import defpackage.vc0;
import defpackage.vdg;
import defpackage.wle;
import defpackage.xgb;
import defpackage.yb;
import java.io.File;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class RecordActivity extends BaseActivity<yb> {
    public static final String o1 = "isAutoStart";
    public static final String p1 = "isBackSave";
    public String L;
    public String M;
    public VoiceNotesDao N;
    public pl.droidsonroids.gif.b Q;
    public boolean X;
    public String Y;
    public String Z;
    public boolean a;
    public boolean b;
    public long f;
    public boolean g1;
    public String h1;
    public PowerManager.WakeLock i1;
    public long j1;
    public hl n1;
    public boolean c = true;
    public final long d = 10800;
    public final long e = 1000;
    public boolean m = false;
    public StringBuilder C = new StringBuilder();
    public final int F = 103;
    public final int H = 101;
    public Handler k1 = new Handler(new a());
    public Runnable l1 = new h();
    public final BaseWebSocketManager.AsrDataListener m1 = new b();

    public class a implements Handler.Callback {

        /* JADX INFO: renamed from: com.watchfun.voicenotes.RecordActivity$a$a, reason: collision with other inner class name */
        public class C0287a implements ulb {
            public C0287a() {
            }

            @Override // defpackage.ulb
            public void onKeyEvent(int i) {
                if (i == 1) {
                    RecordActivity.this.saveRecord();
                }
            }
        }

        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            int i = message.what;
            if (i == 101) {
                RecordActivity recordActivity = RecordActivity.this;
                if (recordActivity.m) {
                    recordActivity.f++;
                    ((yb) ((BaseActivity) recordActivity).binding).C.setImageResource(com.watchfun.transcommon.R.drawable.ic_record_mic_status_doing);
                    long j = RecordActivity.this.f;
                    ((yb) ((BaseActivity) RecordActivity.this).binding).Q.setText(String.format(Locale.ENGLISH, "%02d:%02d:%02d", Long.valueOf(j / 3600), Long.valueOf((j % 3600) / 60), Long.valueOf(j % 60)));
                    ((yb) ((BaseActivity) RecordActivity.this).binding).Q.setTextColor(RecordActivity.this.getResources().getColor(com.watchfun.transcommon.R.color.record_time_color));
                    RecordActivity recordActivity2 = RecordActivity.this;
                    if (recordActivity2.f >= 10800) {
                        recordActivity2.m = false;
                        recordActivity2.stopView();
                        oy8.get("record_action").post(v85.j);
                        if (RecordActivity.this.k1 != null) {
                            RecordActivity.this.k1.removeMessages(101);
                            RecordActivity.this.k1.removeMessages(103);
                        }
                        DialogRecordHintFragment dialogRecordHintFragment = new DialogRecordHintFragment();
                        RecordActivity.this.showDialogFragment(dialogRecordHintFragment);
                        dialogRecordHintFragment.setOnEventDialog(new C0287a());
                    } else if (recordActivity2.k1 != null) {
                        RecordActivity.this.k1.sendEmptyMessageDelayed(101, 1000L);
                    }
                }
            } else if (i == 103) {
                new Random().nextInt(120);
            }
            return false;
        }
    }

    public class b extends BaseWebSocketManager.AsrDataListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClose$3(int i) {
            if (i != 1000) {
                ((yb) ((BaseActivity) RecordActivity.this).binding).X.setVisibility(0);
            }
            if (TextUtils.isEmpty(RecordActivity.this.h1)) {
                return;
            }
            RecordActivity recordActivity = RecordActivity.this;
            StringBuilder sb = recordActivity.C;
            sb.append(recordActivity.h1);
            sb.append("\n");
            RecordActivity.this.h1 = "";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMessageOnce$1() {
            ((yb) ((BaseActivity) RecordActivity.this).binding).H.fullScroll(130);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMessageOnce$2(String str, boolean z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            RecordActivity.this.h1 = str;
            if (z) {
                RecordActivity recordActivity = RecordActivity.this;
                StringBuilder sb = recordActivity.C;
                sb.append(str);
                sb.append("\n");
                recordActivity.Z = sb.toString();
                RecordActivity.this.h1 = "";
            } else {
                RecordActivity.this.Z = RecordActivity.this.C.toString() + str;
            }
            ((yb) ((BaseActivity) RecordActivity.this).binding).M.setText(RecordActivity.this.Z);
            if (RecordActivity.this.g1) {
                return;
            }
            ((yb) ((BaseActivity) RecordActivity.this).binding).H.post(new Runnable() { // from class: zad
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onMessageOnce$1();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOpen$0() {
            if (RecordActivity.this.c && RecordActivity.this.a) {
                RecordActivity recordActivity = RecordActivity.this;
                if (!recordActivity.m) {
                    ((yb) ((BaseActivity) recordActivity).binding).m.performClick();
                }
            }
            RecordActivity.this.c = false;
            ((yb) ((BaseActivity) RecordActivity.this).binding).X.setVisibility(8);
        }

        @Override // com.watchfun.translatemodule.BaseWebSocketManager.AsrDataListener, com.watchfun.translatemodule.BaseWebSocketManager.DataListener
        public void onClose(final int i) {
            RecordActivity.this.runOnUiThread(new Runnable() { // from class: abd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onClose$3(i);
                }
            });
        }

        @Override // com.watchfun.translatemodule.BaseWebSocketManager.AsrDataListener, com.watchfun.translatemodule.BaseWebSocketManager.DataListener
        public void onMessageOnce(String str, final String str2, String str3, String str4, String str5, final boolean z) {
            RecordActivity.this.runOnUiThread(new Runnable() { // from class: bbd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onMessageOnce$2(str2, z);
                }
            });
        }

        @Override // com.watchfun.translatemodule.BaseWebSocketManager.AsrDataListener, com.watchfun.translatemodule.BaseWebSocketManager.DataListener
        public void onOpen() {
            RecordActivity.this.runOnUiThread(new Runnable() { // from class: cbd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onOpen$0();
                }
            });
            if (RecordActivity.this.m) {
                oy8.get("record_action").post("resume");
            }
        }

        @Override // com.watchfun.translatemodule.BaseWebSocketManager.AsrDataListener, com.watchfun.translatemodule.BaseWebSocketManager.DataListener
        public void onStopRecord() {
            super.onStopRecord();
            if (RecordActivity.this.m) {
                com.blankj.utilcode.util.f.e("BaseWebSocketManager", "重新发送开始识别");
                oy8.get("record_action").post("resume");
            }
        }
    }

    public class c implements View.OnClickListener {

        public class a implements ulb {
            public a() {
            }

            @Override // defpackage.ulb
            public void onKeyEvent(int i) {
                if (i == 1) {
                    RecordActivity.this.saveRecord();
                }
            }
        }

        public class b implements ulb {
            public b() {
            }

            @Override // defpackage.ulb
            public void onKeyEvent(int i) {
                if (i == 1) {
                    RecordActivity.this.finish();
                }
            }
        }

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordActivity recordActivity = RecordActivity.this;
            if (recordActivity.f == 0) {
                recordActivity.finish();
                return;
            }
            if (recordActivity.b) {
                DialogRecordFragment dialogRecordFragment = new DialogRecordFragment();
                RecordActivity.this.showDialogFragment(dialogRecordFragment);
                dialogRecordFragment.setOnEventDialog(new a());
            } else {
                DialogRecordStopFragment dialogRecordStopFragment = new DialogRecordStopFragment();
                RecordActivity.this.showDialogFragment(dialogRecordStopFragment);
                dialogRecordStopFragment.setOnEventDialog(new b());
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - RecordActivity.this.j1 < 1000) {
                return;
            }
            RecordActivity recordActivity = RecordActivity.this;
            if (recordActivity.f > 10800) {
                RecordActivity.this.showDialogFragment(new DialogRecordHintFragment());
                return;
            }
            if (recordActivity.m) {
                recordActivity.stopView();
                oy8.get("record_action").post(v85.j);
            } else {
                recordActivity.m = true;
                if (recordActivity.Q != null) {
                    RecordActivity.this.Q.start();
                }
                if (RecordActivity.this.X) {
                    ((yb) ((BaseActivity) RecordActivity.this).binding).m.setText(RecordActivity.this.getResources().getText(R.string.text_player_pause));
                    oy8.get("record_action").post("resume");
                } else {
                    RecordActivity.this.X = true;
                    RecordActivity recordActivity2 = RecordActivity.this;
                    recordActivity2.f = 0L;
                    ((yb) ((BaseActivity) recordActivity2).binding).m.setText(RecordActivity.this.getResources().getText(R.string.text_player_pause));
                    oy8.get("record_action").post("start");
                }
                if (RecordActivity.this.k1 != null) {
                    RecordActivity.this.k1.sendEmptyMessageDelayed(101, 1000L);
                }
            }
            RecordActivity.this.j1 = System.currentTimeMillis();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordActivity.this.back();
        }
    }

    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RecordActivity.this.g1 = true;
            RecordActivity.this.k1.removeCallbacks(RecordActivity.this.l1);
            RecordActivity.this.k1.postDelayed(RecordActivity.this.l1, 10000L);
            return false;
        }
    }

    public class g extends rkb {
        public g(boolean z) {
            super(z);
        }

        @Override // defpackage.rkb
        public void handleOnBackPressed() {
            RecordActivity.this.back();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecordActivity.this.g1 = false;
        }
    }

    public class i implements ulb {
        public i() {
        }

        @Override // defpackage.ulb
        public void onKeyEvent(int i) {
            if (i == 1) {
                RecordActivity.this.saveRecord();
            }
        }
    }

    public class j implements xgb<String> {
        public j() {
        }

        @Override // defpackage.xgb
        public void onChanged(String str) {
            RecordActivity.this.L = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void back() {
        if (this.f == 0) {
            finish();
            return;
        }
        DialogRecordFragment dialogRecordFragment = new DialogRecordFragment();
        showDialogFragment(dialogRecordFragment);
        dialogRecordFragment.setOnEventDialog(new i());
    }

    private void dismissAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: xad
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAudioFormatLoading$2();
            }
        });
    }

    @nrf({"InvalidWakeLockTag"})
    private void initWakeLock() {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(805306394, "target");
        this.i1 = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire();
    }

    private void initWssAsr() {
        VoiceWebSocketManager.getInstance().setAsrDataListener(this.m1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAudioFormatLoading$2() {
        hl hlVar = this.n1;
        if (hlVar == null || !hlVar.isShowing()) {
            return;
        }
        this.n1.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveRecord$0(String str, VoiceNotesBean voiceNotesBean, boolean z) {
        if (!z) {
            dismissAudioFormatLoading();
            vdg.showToastShort(getString(R.string.save_error));
            finish();
            return;
        }
        long mp3Duration = ptb.getMp3Duration(str);
        if (mp3Duration != -1) {
            voiceNotesBean.setRecordTime(mp3Duration);
        }
        voiceNotesBean.setRecordPath(str);
        this.N.updateMeetingDataByRecordPath(this.L, voiceNotesBean.getCreateTime(), voiceNotesBean.getRecordTime(), str);
        dismissAudioFormatLoading();
        vdg.showToastShort(getString(R.string.save_success));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAudioFormatLoading$1() {
        if (this.n1 == null) {
            this.n1 = new hl(this);
        }
        if (this.n1.isShowing()) {
            return;
        }
        this.n1.show();
    }

    private void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.i1;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveRecord() {
        showAudioFormatLoading();
        this.m = false;
        final VoiceNotesBean voiceNotesBean = new VoiceNotesBean();
        voiceNotesBean.setContent(this.Z);
        voiceNotesBean.setCreateTime(System.currentTimeMillis() + "");
        voiceNotesBean.setRecordTime(this.f);
        if (!TextUtils.isEmpty(this.L) && new File(this.L).exists()) {
            voiceNotesBean.setRecordTime(ptb.calculateVoiceNoteDuration(new File(this.L).length()));
        }
        if (TextUtils.isEmpty(this.Y)) {
            voiceNotesBean.setTitle(AppUtils.ShowDateMonthToStr(System.currentTimeMillis()) + com.blankj.utilcode.util.f.z + getString(R.string.ai_voice_note_string_record));
        } else {
            voiceNotesBean.setTitle(this.Y);
        }
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_voice_notes"));
        if (transLanguageData != null) {
            voiceNotesBean.setLanguage(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
        }
        voiceNotesBean.setRecordPath(this.L);
        this.N.saveMeetInfo(voiceNotesBean);
        final String strReplace = this.L.replace(".pcm", ".mp3");
        vc0.pcm2mp3(this.L, strReplace, new vc0.b() { // from class: yad
            @Override // vc0.b
            public final void onAudioConverted(boolean z) {
                this.a.lambda$saveRecord$0(strReplace, voiceNotesBean, z);
            }
        });
    }

    private void showAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: wad
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAudioFormatLoading$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopView() {
        this.m = false;
        Handler handler = this.k1;
        if (handler != null) {
            handler.removeMessages(101);
        }
        pl.droidsonroids.gif.b bVar = this.Q;
        if (bVar != null) {
            bVar.stop();
        }
        ((yb) this.binding).m.setText(getResources().getText(R.string.text_start));
        VoiceWebSocketManager.getInstance().stopWssRecord();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public yb getViewBinding() {
        return yb.inflate(getLayoutInflater());
    }

    public void R(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        initWakeLock();
        this.N = VoiceNotesDatabase.getDatabase(this).messageDao();
        initWssAsr();
        try {
            startForegroundService(new Intent(this, (Class<?>) RecordingService.class));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        oy8.get("recorder_file", String.class).observe(this, new j());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        this.Y = getIntent().getStringExtra("noteName");
        this.a = getIntent().getBooleanExtra(o1, false);
        this.b = getIntent().getBooleanExtra(p1, false);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        R(this);
        try {
            pl.droidsonroids.gif.b bVar = new pl.droidsonroids.gif.b(getResources(), com.watchfun.transcommon.R.drawable.wave);
            this.Q = bVar;
            bVar.stop();
            this.Q.seekToFrame(0);
            ((yb) this.binding).L.setImageDrawable(this.Q);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_voice_notes"));
        ((yb) this.binding).b.setText(transLanguageData != null ? AiLangUtil.getValue(this, transLanguageData.getKeyName()) : getString(com.watchfun.transcommon.R.string.language_chinese));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(this.Y)) {
            ((yb) this.binding).c.setText(AppUtils.ShowDateMonthToStr(jCurrentTimeMillis) + com.blankj.utilcode.util.f.z + getString(R.string.ai_voice_note_string_record));
        } else {
            ((yb) this.binding).c.setText(this.Y);
        }
        ((yb) this.binding).N.setText(AppUtils.ShowDateMMToStr(jCurrentTimeMillis));
        ((yb) this.binding).d.setOnClickListener(new c());
        ((yb) this.binding).m.setOnClickListener(new d());
        ((yb) this.binding).f.setOnClickListener(new e());
        ((yb) this.binding).H.setOnTouchListener(new f());
        getOnBackPressedDispatcher().addCallback(this, new g(true));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        back();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        releaseWakeLock();
        Handler handler = this.k1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.k1.removeMessages(101);
            this.k1.removeMessages(103);
            this.k1 = null;
        }
        pl.droidsonroids.gif.b bVar = this.Q;
        if (bVar != null) {
            bVar.stop();
        }
        wle.stopService((Class<?>) RecordingService.class);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            VoiceWebSocketManager.getInstance().unRegisterAsrDataListener();
        }
    }
}
