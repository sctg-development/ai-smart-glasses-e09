package com.watchfun.voicenotes;

import android.app.Activity;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.reflect.TypeToken;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.voicenotes.bean.RecordRvBean;
import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.DialogRecord2Fragment;
import com.watchfun.voicenotes.widget.DialogRecordEditNewFragment;
import com.watchfun.voicenotes.widget.DialogRecordHintFragment;
import com.zlw.main.recorderlib.recorder.RecordService;
import defpackage.ec;
import defpackage.f07;
import defpackage.hl;
import defpackage.ibd;
import defpackage.kxd;
import defpackage.kya;
import defpackage.nrf;
import defpackage.obd;
import defpackage.ol;
import defpackage.pbd;
import defpackage.plh;
import defpackage.ptb;
import defpackage.qk;
import defpackage.qlh;
import defpackage.rkb;
import defpackage.sbg;
import defpackage.tlh;
import defpackage.udg;
import defpackage.ulb;
import defpackage.wlb;
import defpackage.xbd;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class RecordActivityV2 extends BaseActivity<ec> implements qlh.b {
    public static final int j1 = 1;
    public static final String k1 = "RecordActivityV2";
    public VoiceNotesDao C;
    public pl.droidsonroids.gif.b F;
    public boolean H;
    public String L;
    public PowerManager.WakeLock M;
    public pbd N;
    public qlh.a X;
    public long c;
    public VoiceNotesBean g1;
    public ibd h1;
    public hl i1;
    public String m;
    public final long a = 10800;
    public final long b = 1000;
    public boolean d = false;
    public final int e = 103;
    public final int f = 101;
    public List<RecordRvBean> Q = new ArrayList();
    public boolean Y = false;
    public Handler Z = new Handler(new a());

    public class a implements Handler.Callback {

        /* JADX INFO: renamed from: com.watchfun.voicenotes.RecordActivityV2$a$a, reason: collision with other inner class name */
        public class C0288a implements ulb {
            public C0288a() {
            }

            @Override // defpackage.ulb
            public void onKeyEvent(int i) {
                if (i == 1) {
                    RecordActivityV2.this.Y = false;
                } else {
                    RecordActivityV2.this.Y = true;
                }
                RecordActivityV2.this.stopRecord();
            }
        }

        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            int i = message.what;
            if (i == 101) {
                RecordActivityV2 recordActivityV2 = RecordActivityV2.this;
                if (recordActivityV2.d) {
                    recordActivityV2.c++;
                    ((ec) ((BaseActivity) recordActivityV2).binding).C.setImageResource(R.drawable.ic_record_mic_normal);
                    long j = RecordActivityV2.this.c;
                    ((ec) ((BaseActivity) RecordActivityV2.this).binding).Z.setText(String.format(Locale.ENGLISH, "%02d:%02d:%02d", Long.valueOf(j / 3600), Long.valueOf((j % 3600) / 60), Long.valueOf(j % 60)));
                    ((ec) ((BaseActivity) RecordActivityV2.this).binding).Z.setTextColor(RecordActivityV2.this.getResources().getColor(R.color.ai_voice_note_list_title_color));
                    RecordActivityV2 recordActivityV3 = RecordActivityV2.this;
                    if (recordActivityV3.c >= 10800) {
                        recordActivityV3.d = false;
                        recordActivityV3.stopView();
                        RecordActivityV2.this.pauseRecord();
                        if (RecordActivityV2.this.Z != null) {
                            RecordActivityV2.this.Z.removeMessages(101);
                            RecordActivityV2.this.Z.removeMessages(103);
                        }
                        DialogRecordHintFragment dialogRecordHintFragment = new DialogRecordHintFragment();
                        RecordActivityV2.this.showDialogFragment(dialogRecordHintFragment);
                        dialogRecordHintFragment.setOnEventDialog(new C0288a());
                    } else if (recordActivityV3.Z != null) {
                        RecordActivityV2.this.Z.sendEmptyMessageDelayed(101, 1000L);
                    }
                }
            } else if (i == 103) {
                new Random().nextInt(120);
            }
            return false;
        }
    }

    public class b implements obd {
        public b() {
        }

        @Override // defpackage.obd
        public void onError(String str) {
            ToastUtils.showLong("Record Error：" + str);
        }

        @Override // defpackage.obd
        public void onResult(File file) {
            StringBuilder sb = new StringBuilder();
            sb.append("onResult :");
            sb.append(file.getAbsoluteFile());
            RecordActivityV2.this.m = file.getAbsolutePath();
            RecordActivityV2.this.saveRecord();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.zlw.main.recorderlib.recorder.b.h.values().length];
            a = iArr;
            try {
                iArr[com.zlw.main.recorderlib.recorder.b.h.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.b.h.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.b.h.RECORDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.b.h.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.b.h.FINISH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class d extends TypeToken<List<TransLanguageData>> {
        public d() {
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordActivityV2.this.saveAndExit(true);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((ec) ((BaseActivity) RecordActivityV2.this).binding).g1.setVisibility(8);
            RecordActivityV2 recordActivityV2 = RecordActivityV2.this;
            if (recordActivityV2.c > 10800) {
                RecordActivityV2.this.showDialogFragment(new DialogRecordHintFragment());
                return;
            }
            if (recordActivityV2.d) {
                recordActivityV2.stopView();
                RecordActivityV2.this.pauseRecord();
                return;
            }
            recordActivityV2.d = true;
            if (recordActivityV2.F != null) {
                RecordActivityV2.this.F.start();
            }
            if (RecordActivityV2.this.H) {
                ((ec) ((BaseActivity) RecordActivityV2.this).binding).m.setImageResource(R.drawable.ic_record_pause_v1);
                ((ec) ((BaseActivity) RecordActivityV2.this).binding).Y.setText(R.string.ai_voice_note_tip_pause_record);
                RecordActivityV2.this.resumeRecord();
            } else {
                RecordActivityV2.this.H = true;
                RecordActivityV2 recordActivityV3 = RecordActivityV2.this;
                recordActivityV3.c = 0L;
                ((ec) ((BaseActivity) recordActivityV3).binding).m.setImageResource(R.drawable.ic_record_pause_v1);
                ((ec) ((BaseActivity) RecordActivityV2.this).binding).Y.setText(R.string.ai_voice_note_tip_pause_record);
                RecordActivityV2.this.startRecord();
            }
            if (RecordActivityV2.this.Z != null) {
                RecordActivityV2.this.Z.sendEmptyMessageDelayed(101, 1000L);
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordActivityV2.this.saveAndExit(false);
        }
    }

    public class h extends rkb {
        public h(boolean z) {
            super(z);
        }

        @Override // defpackage.rkb
        public void handleOnBackPressed() {
            RecordActivityV2.this.saveAndExit(true);
        }
    }

    public class i extends TypeToken<List<TransLanguageData>> {
        public i() {
        }
    }

    public class j implements wlb {
        public final /* synthetic */ DialogRecordEditNewFragment a;

        public j(DialogRecordEditNewFragment dialogRecordEditNewFragment) {
            this.a = dialogRecordEditNewFragment;
        }

        @Override // defpackage.wlb
        public void onInput(String str) {
            if (TextUtils.isEmpty(str)) {
                udg.showToastShort(RecordActivityV2.this.getResources().getString(R.string.ai_voice_note_please_input_record_title));
                return;
            }
            this.a.dismiss();
            RecordActivityV2.this.L = str;
            RecordActivityV2.this.stopRecord();
        }
    }

    public class k implements xbd {
        public k() {
        }

        @Override // defpackage.xbd
        public void onError(String str) {
            Log.e(RecordActivityV2.k1, "onError errInfo:" + str);
        }

        @Override // defpackage.xbd
        public void onStateChange(com.zlw.main.recorderlib.recorder.b.h hVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStateChange: ");
            sb.append(hVar.name());
            int i = c.a[hVar.ordinal()];
        }
    }

    private void doSave() {
        this.d = false;
        VoiceNotesBean voiceNotesBean = new VoiceNotesBean();
        this.g1 = voiceNotesBean;
        voiceNotesBean.setContent("");
        this.g1.setCreateTime(System.currentTimeMillis() + "");
        this.g1.setRecordTime(this.c);
        if (TextUtils.isEmpty(this.L)) {
            this.g1.setTitle(sbg.ShowDateToStr(System.currentTimeMillis()));
        } else {
            this.g1.setTitle(this.L);
        }
        List list = (List) f07.fromJson(kxd.getInstance().getString(plh.e), new i().getType());
        if (list != null && list.size() > 0) {
            this.g1.setLanguage(qk.getValue(this, list));
        }
        this.g1.setRecordPath(this.m);
        if (!TextUtils.isEmpty(this.m) && new File(this.m).exists()) {
            this.g1.setRecordTime(ptb.calculateVoiceNoteDuration(new File(this.m).length()));
        }
        File parentFile = new File(this.m).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        long mp3Duration = ptb.getMp3Duration(this.m);
        this.g1.setRecordPath(this.m);
        if (mp3Duration != -1) {
            this.g1.setRecordTime(mp3Duration);
        }
        this.C.saveMeetInfo(this.g1);
        saveVoiceNote(this.g1.getTitle(), this.g1.getLanguage(), (int) this.g1.getRecordTime());
    }

    private void initMP3RecordParams() {
        ibd ibdVar = ibd.getInstance();
        this.h1 = ibdVar;
        ibdVar.changeFormat(com.zlw.main.recorderlib.recorder.a.EnumC0292a.MP3);
        this.h1.changeRecordConfig(RecordService.getRecordConfig().setSampleRate(16000));
        this.h1.changeRecordConfig(RecordService.getRecordConfig().setEncodingConfig(2));
        this.h1.setSource(com.zlw.main.recorderlib.recorder.a.m);
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/audio/");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.h1.changeRecordDir(file.getAbsolutePath());
        initRecordEvent();
    }

    private void initRecordEvent() {
        this.h1.setRecordStateListener(new k());
        this.h1.setRecordResultListener(new b());
    }

    @nrf({"InvalidWakeLockTag"})
    private void initWakeLock() {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(805306394, "target");
        this.M = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0() {
        ((ec) this.binding).m.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveAndExit$1(int i2) {
        if (i2 == 1) {
            showInputRecordNameDialog();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseRecord() {
        this.h1.pause();
    }

    private void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.M;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeRecord() {
        this.h1.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveAndExit(boolean z) {
        if (this.c == 0) {
            finish();
            return;
        }
        if (this.H && this.d) {
            ((ec) this.binding).m.performClick();
        }
        if (!z) {
            showInputRecordNameDialog();
            return;
        }
        DialogRecord2Fragment dialogRecord2Fragment = new DialogRecord2Fragment();
        showDialogFragment(dialogRecord2Fragment);
        dialogRecord2Fragment.setTitle(getString(R.string.ai_voice_note_record_tip_on_exit));
        dialogRecord2Fragment.setLeftText(getString(R.string.ai_voice_note_record_abort));
        dialogRecord2Fragment.setRightText(getString(R.string.ai_voice_note_string_save));
        dialogRecord2Fragment.setOnEventDialog(new ulb() { // from class: dbd
            @Override // defpackage.ulb
            public final void onKeyEvent(int i2) {
                this.a.lambda$saveAndExit$1(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveRecord() {
        showLoadingView();
        doSave();
    }

    private void saveVoiceNote(String str, String str2, int i2) {
        SaveVoiceNoteReq saveVoiceNoteReq = new SaveVoiceNoteReq();
        saveVoiceNoteReq.setTitle(str);
        saveVoiceNoteReq.setLanguage(str2);
        saveVoiceNoteReq.setVoiceDuration(i2);
        this.X.saveVoiceNote(saveVoiceNoteReq);
    }

    private void showInputRecordNameDialog() {
        DialogRecordEditNewFragment dialogRecordEditNewFragment = DialogRecordEditNewFragment.getInstance(sbg.ShowDateToStr(System.currentTimeMillis()));
        dialogRecordEditNewFragment.setTitleTip(getString(R.string.ai_voice_note_record_tip_on_exit));
        showDialogFragment(dialogRecordEditNewFragment);
        dialogRecordEditNewFragment.setOnEventEditDialog(new j(dialogRecordEditNewFragment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecord() {
        this.h1.start();
    }

    private void startRecordingService() {
    }

    private void startService() {
        this.h1.startService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecord() {
        this.h1.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopView() {
        this.d = false;
        Handler handler = this.Z;
        if (handler != null) {
            handler.removeMessages(101);
        }
        pl.droidsonroids.gif.b bVar = this.F;
        if (bVar != null) {
            bVar.stop();
        }
        ((ec) this.binding).m.setImageResource(R.drawable.ic_record_start_v1);
        ((ec) this.binding).Y.setText(R.string.ai_voice_note_tip_start_record);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ec getViewBinding() {
        return ec.inflate(getLayoutInflater());
    }

    public void E(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }

    public void dismissLoadingView() {
        hl hlVar = this.i1;
        if (hlVar != null) {
            hlVar.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        initWakeLock();
        this.C = VoiceNotesDatabase.getDatabase(this).messageDao();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        this.L = getIntent().getStringExtra("noteName");
    }

    @Override // com.watchfun.base.BaseActivity
    @nrf({"ClickableViewAccessibility"})
    public void initView() {
        super.initView();
        E(this);
        ((ec) this.binding).i1.setText(R.string.ai_voice_note_title_record_page);
        this.X = new tlh(this);
        initMP3RecordParams();
        try {
            pl.droidsonroids.gif.b bVar = new pl.droidsonroids.gif.b(getResources(), R.drawable.ai_voice_note_wave_v1);
            this.F = bVar;
            bVar.stop();
            this.F.seekToFrame(0);
            ((ec) this.binding).N.setImageDrawable(this.F);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        List list = (List) f07.fromJson(kxd.getInstance().getString(plh.e), new d().getType());
        ((ec) this.binding).b.setText((list == null || list.isEmpty()) ? getString(R.string.language_chinese) : qk.getValue(this, list));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(this.L)) {
            ((ec) this.binding).c.setText(sbg.ShowDateToStr(jCurrentTimeMillis));
        } else {
            ((ec) this.binding).c.setText(this.L);
        }
        ((ec) this.binding).X.setText(sbg.ShowDateMMToStr(jCurrentTimeMillis));
        this.N = new pbd(this, this.Q);
        ((ec) this.binding).M.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((ec) this.binding).M.setAdapter(this.N);
        ((ec) this.binding).d.setOnClickListener(new e());
        ((ec) this.binding).m.setOnClickListener(new f());
        ((ec) this.binding).f.setOnClickListener(new g());
        getOnBackPressedDispatcher().addCallback(this, new h(true));
        startService();
        ((ec) this.binding).m.postDelayed(new Runnable() { // from class: ebd
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initView$0();
            }
        }, 100L);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @nrf({"MissingSuperCall"})
    public void onBackPressed() {
        saveAndExit(true);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.Z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            releaseWakeLock();
            Handler handler = this.Z;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.Z.removeMessages(101);
                this.Z.removeMessages(103);
            }
            pl.droidsonroids.gif.b bVar = this.F;
            if (bVar != null) {
                bVar.stop();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 1 && iArr.length > 0 && iArr[0] == 0) {
            startRecordingService();
        }
    }

    @Override // qlh.b
    public void queryVoiceNodeLimitFail() {
    }

    @Override // qlh.b
    public void queryVoiceNodeLimitTimeSuccess(boolean z, int i2, int i3) {
    }

    @Override // qlh.b
    public void saveVoiceNoteFail() {
        dismissLoadingView();
        if (this.Y) {
            this.Y = false;
        } else {
            finish();
        }
    }

    @Override // qlh.b
    public void saveVoiceNoteSuccess(SaveVoiceNoteResp saveVoiceNoteResp) {
        try {
            this.g1.setId(saveVoiceNoteResp.getId());
            this.C.updateMeetingDataByRecordPath(this.g1.getRecordPath(), this.g1.getCreateTime(), this.g1.getId());
        } catch (Exception e2) {
            Log.e(k1, "saveVoiceNoteSuccess: " + e2);
        }
        ToastUtils.showShort(getString(R.string.save_success));
        dismissLoadingView();
        if (this.Y) {
            this.Y = false;
        } else {
            finish();
        }
    }

    public void showLoadingView() {
        if (this.i1 == null) {
            this.i1 = new hl(this);
        }
        this.i1.show();
    }

    @Override // qlh.b
    public void updateNoteTitleFail() {
    }

    @Override // qlh.b
    public void updateNoteTitleSuccess() {
    }
}
