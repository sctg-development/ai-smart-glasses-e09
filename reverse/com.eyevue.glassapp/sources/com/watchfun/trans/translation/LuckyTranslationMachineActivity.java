package com.watchfun.trans.translation;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.NetworkUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.acd;
import defpackage.ei5;
import defpackage.ekg;
import defpackage.eva;
import defpackage.kxd;
import defpackage.ld8;
import defpackage.nb;
import defpackage.nkg;
import defpackage.nrf;
import defpackage.q74;
import defpackage.rc4;
import defpackage.ti5;
import defpackage.tkg;
import defpackage.tpg;
import defpackage.vbg;
import defpackage.vdg;
import defpackage.vlb;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class LuckyTranslationMachineActivity extends BaseAsrActivity<nb, TransMachineDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String A1 = "TranslationMachineActivity";
    public static final String B1 = "extra_show_receive_btn";
    public nkg F;
    public int H;
    public int L;
    public long M;
    public GestureDetector N;
    public float Q;
    public float X;
    public boolean Y;
    public tpg a;
    public tpg b;
    public ekg c;
    public MediaPlayer e;
    public AudioManager f;
    public float k1;
    public long m;
    public tkg m1;
    public String n1;
    public UUID s1;
    public boolean t1;
    public boolean v1;
    public TransLanguageData x1;
    public TransLanguageData y1;
    public acd z1;
    public boolean d = false;
    public boolean C = false;
    public boolean Z = false;
    public boolean g1 = false;
    public long h1 = 0;
    public boolean i1 = false;
    public boolean j1 = false;
    public boolean l1 = false;
    public ArrayList<nkg> o1 = new ArrayList<>();
    public int p1 = 44100;
    public int q1 = 16;
    public int r1 = 1;
    public boolean u1 = true;
    public boolean w1 = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LuckyTranslationMachineActivity.this.startActivity(new Intent(LuckyTranslationMachineActivity.this, (Class<?>) TransMachineRecordActivity.class));
        }
    }

    public class b implements vlb {
        public b() {
        }

        @Override // defpackage.vlb
        public void onKeyEvent(int type) {
            if (type == 1) {
                LuckyTranslationMachineActivity.this.finish();
            }
        }
    }

    public class c implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public c() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
        }
    }

    public class d implements AudioManager.OnAudioFocusChangeListener {
        public d() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class e implements MediaPlayer.OnCompletionListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (LuckyTranslationMachineActivity.this.e != null) {
                LuckyTranslationMachineActivity.this.e.reset();
            }
            LuckyTranslationMachineActivity.this.setupMediaPlayer();
        }
    }

    public class f implements acd.b {
        public f() {
        }

        @Override // acd.b
        public void onCancel() {
            if (LuckyTranslationMachineActivity.this.checkAndRequestPermissions()) {
                if (!NetworkUtils.isConnected()) {
                    vdg.showToastShort(LuckyTranslationMachineActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                LuckyTranslationMachineActivity.this.g1 = true;
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_pause);
                LuckyTranslationMachineActivity.this.gptVoice();
                LuckyTranslationMachineActivity.this.z1.dismiss();
                LuckyTranslationMachineActivity.this.z1 = null;
            }
        }

        @Override // acd.b
        public void onSure(String name) {
            if (!TextUtils.isEmpty(name)) {
                LuckyTranslationMachineActivity.this.m1.setName(name);
            }
            LuckyTranslationMachineActivity.this.saveRecord();
            LuckyTranslationMachineActivity.this.z1.dismiss();
            LuckyTranslationMachineActivity.this.z1 = null;
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            LuckyTranslationMachineActivity.this.back();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            LuckyTranslationMachineActivity luckyTranslationMachineActivity = LuckyTranslationMachineActivity.this;
            luckyTranslationMachineActivity.startSelectTransActivityForResult(((nb) ((BaseActivity) luckyTranslationMachineActivity).binding).d.getText().toString(), ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).m.getText().toString(), 1, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode(), 10001);
            LuckyTranslationMachineActivity.this.stopAsr();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            LuckyTranslationMachineActivity.this.exchangeLanguage();
            TextView textView = ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).d;
            LuckyTranslationMachineActivity luckyTranslationMachineActivity = LuckyTranslationMachineActivity.this;
            textView.setText(AiLangUtil.getValue(luckyTranslationMachineActivity, ((BaseAsrActivity) luckyTranslationMachineActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).m;
            LuckyTranslationMachineActivity luckyTranslationMachineActivity2 = LuckyTranslationMachineActivity.this;
            textView2.setText(AiLangUtil.getValue(luckyTranslationMachineActivity2, ((BaseAsrActivity) luckyTranslationMachineActivity2).toLanguageData.getKeyName()));
            LuckyTranslationMachineActivity.this.w1 = true;
            if (TextUtils.isEmpty(LuckyTranslationMachineActivity.this.n1)) {
                return;
            }
            LuckyTranslationMachineActivity luckyTranslationMachineActivity3 = LuckyTranslationMachineActivity.this;
            luckyTranslationMachineActivity3.startAsrVad(luckyTranslationMachineActivity3.n1);
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            LuckyTranslationMachineActivity luckyTranslationMachineActivity = LuckyTranslationMachineActivity.this;
            luckyTranslationMachineActivity.startSelectTransActivityForResult(((nb) ((BaseActivity) luckyTranslationMachineActivity).binding).m.getText().toString(), ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).d.getText().toString(), 2, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode(), 10001);
            LuckyTranslationMachineActivity.this.stopAsr();
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            LuckyTranslationMachineActivity.this.toggleRecyclerViewFlip();
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - LuckyTranslationMachineActivity.this.m <= 500) {
                return;
            }
            LuckyTranslationMachineActivity.this.m = System.currentTimeMillis();
            if (LuckyTranslationMachineActivity.this.checkAndRequestPermissions()) {
                if (!NetworkUtils.isConnected()) {
                    vdg.showToastShort(LuckyTranslationMachineActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                LuckyTranslationMachineActivity.this.u1 = false;
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).k1.setVisibility(0);
                if (LuckyTranslationMachineActivity.this.a != null && LuckyTranslationMachineActivity.this.a.getItemCount() > 0) {
                    ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).j1.scrollToPosition(LuckyTranslationMachineActivity.this.a.getItemCount() - 1);
                }
                if (LuckyTranslationMachineActivity.this.b != null && LuckyTranslationMachineActivity.this.b.getItemCount() > 0) {
                    ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).k1.scrollToPosition(LuckyTranslationMachineActivity.this.b.getItemCount() - 1);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (LuckyTranslationMachineActivity.this.m1 == null) {
                    LuckyTranslationMachineActivity.this.m1 = new tkg();
                    LuckyTranslationMachineActivity.this.m1.setTime(jCurrentTimeMillis);
                    LuckyTranslationMachineActivity.this.m1.setName(LuckyTranslationMachineActivity.this.getDefaultRecordName());
                }
                LuckyTranslationMachineActivity luckyTranslationMachineActivity = LuckyTranslationMachineActivity.this;
                luckyTranslationMachineActivity.n1 = luckyTranslationMachineActivity.getPcmPath(jCurrentTimeMillis);
                LuckyTranslationMachineActivity.this.m1.setSourcePcmPath(LuckyTranslationMachineActivity.this.n1);
                LuckyTranslationMachineActivity.this.showGptVoice();
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_pause);
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).f.setVisibility(8);
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).L.setVisibility(8);
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).Z.setVisibility(0);
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).g1.setVisibility(0);
                LuckyTranslationMachineActivity.this.g1 = true;
            }
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - LuckyTranslationMachineActivity.this.m <= 500) {
                return;
            }
            LuckyTranslationMachineActivity.this.m = System.currentTimeMillis();
            if (!LuckyTranslationMachineActivity.this.g1) {
                if (LuckyTranslationMachineActivity.this.checkAndRequestPermissions()) {
                    if (!NetworkUtils.isConnected()) {
                        vdg.showToastShort(LuckyTranslationMachineActivity.this.getString(R.string.loading_no_net_view_text_hint));
                        return;
                    }
                    LuckyTranslationMachineActivity.this.g1 = true;
                    ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_pause);
                    LuckyTranslationMachineActivity.this.gptVoice();
                    return;
                }
                return;
            }
            LuckyTranslationMachineActivity.this.l1 = true;
            LuckyTranslationMachineActivity.this.g1 = false;
            ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_start);
            LuckyTranslationMachineActivity.this.stopAsr();
            LuckyTranslationMachineActivity.this.hideVoiceView();
            if (LuckyTranslationMachineActivity.this.a.getItemCount() != 0) {
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).H.setVisibility(8);
            } else {
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).H.setVisibility(0);
                ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).m1.setVisibility(8);
            }
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - LuckyTranslationMachineActivity.this.m <= 500) {
                return;
            }
            LuckyTranslationMachineActivity.this.showTitleDialog();
        }
    }

    public class o implements BottomEditView.OnEditClickListener {
        public o() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<nkg> it = LuckyTranslationMachineActivity.this.c.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            LuckyTranslationMachineActivity.this.c.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            LuckyTranslationMachineActivity.this.a.setEditMode(false);
            LuckyTranslationMachineActivity.this.b.setEditMode(false);
            ((nb) ((BaseActivity) LuckyTranslationMachineActivity.this).binding).i1.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: xc9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (nkg nkgVar : LuckyTranslationMachineActivity.this.a.getSelectData()) {
                    LuckyTranslationMachineActivity.this.c.deleteSelectData(nkgVar.getMessageTime());
                    yi5.delete(nkgVar.getVoicePath());
                }
                for (nkg nkgVar2 : LuckyTranslationMachineActivity.this.b.getSelectData()) {
                    LuckyTranslationMachineActivity.this.c.deleteSelectData(nkgVar2.getMessageTime());
                    yi5.delete(nkgVar2.getVoicePath());
                }
            }
            LuckyTranslationMachineActivity.this.a.removeSelectData();
            LuckyTranslationMachineActivity.this.b.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            LuckyTranslationMachineActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        this.f = (AudioManager) getSystemService("audio");
        this.f.requestAudioFocus(new d(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void back() {
        if (this.u1) {
            finish();
            return;
        }
        DialogRecordStopFragment dialogRecordStopFragment = new DialogRecordStopFragment();
        showDialogFragment(dialogRecordStopFragment);
        dialogRecordStopFragment.setOnEventDialog(new b());
    }

    public static long calculateDuration(long fileSizeInBytes, int sampleRate, int bitsPerSample, int channels) {
        return ((fileSizeInBytes / ((long) ((bitsPerSample / 8) * channels))) / ((long) sampleRate)) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptVoice() {
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: tc9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$0();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.e = mediaPlayer;
        mediaPlayer.reset();
    }

    private void initRv() {
        ((nb) this.binding).j1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((nb) this.binding).k1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new tpg(this, ((nb) this.binding).j1, this.c, false);
        this.b = new tpg(this, ((nb) this.binding).k1, this.c, true);
        this.c.getLatestTen();
        showEmptyView();
        ((nb) this.binding).j1.scrollToPosition(this.a.getItemCount() - 1);
        ((nb) this.binding).j1.setAdapter(this.a);
        ((nb) this.binding).j1.setItemAnimator(null);
        ((nb) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
        ((nb) this.binding).k1.setAdapter(this.b);
        ((nb) this.binding).k1.setItemAnimator(null);
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        initRv();
        ((nb) this.binding).Y.setOnClickListener(new g());
        ((nb) this.binding).d.setOnClickListener(new h());
        ((nb) this.binding).N.setOnClickListener(new i());
        ((nb) this.binding).m.setOnClickListener(new j());
        ((nb) this.binding).c.setOnClickListener(new k());
        ((nb) this.binding).e.setOnClickListener(new l());
        ((nb) this.binding).Z.setOnClickListener(new m());
        ((nb) this.binding).g1.setOnClickListener(new n());
        ((nb) this.binding).b.setOnEditClickListener(new o());
        ((nb) this.binding).L.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        if (((nb) this.binding).X.getVisibility() == 0) {
            ((nb) this.binding).X.setVisibility(8);
        }
        if (!this.l1) {
            ((nb) this.binding).f.setVisibility(0);
            ((nb) this.binding).L.setVisibility(0);
            ((nb) this.binding).Z.setVisibility(8);
            ((nb) this.binding).g1.setVisibility(8);
        }
        this.l1 = false;
        this.m = System.currentTimeMillis();
        tpg tpgVar = this.a;
        if (tpgVar != null && tpgVar.getItemCount() > 0) {
            ((nb) this.binding).F.setVisibility(0);
        } else {
            ((nb) this.binding).F.setVisibility(8);
            showEmptyView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$3(MediaPlayer mediaPlayer) {
        this.e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextGPTResult$1() {
        ((nb) this.binding).j1.scrollToPosition(this.a.getItemCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextGPTResult$2() {
        ((nb) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
    }

    private void onFlipCompleted() {
        ((nb) this.binding).k1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveRecord() {
        nkg nkgVar;
        this.u1 = true;
        this.m = System.currentTimeMillis();
        voiceViewGone();
        ((nb) this.binding).f.setVisibility(0);
        ((nb) this.binding).L.setVisibility(0);
        ((nb) this.binding).Z.setVisibility(8);
        ((nb) this.binding).g1.setVisibility(8);
        this.g1 = false;
        ((nb) this.binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_pause);
        this.h1 = 0L;
        if (!this.t1 && (nkgVar = this.F) != null) {
            this.o1.add(nkgVar);
        }
        this.m1.setMessageList(this.o1);
        this.m1.setSourcePcmPath(this.n1);
        File file = new File(this.n1);
        if (file.exists()) {
            this.m1.setDuration(calculateDuration(file.length(), this.p1, this.q1, this.r1));
        }
        this.c.insert(this.m1);
        String mP3Path = ei5.getMP3Path(this, vbg.formatLongToYMDHMSS(this.m1.getTime()), this.m1.getName());
        File file2 = new File(mP3Path);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
                Intent intent = new Intent(this, (Class<?>) ConvertIntentService.class);
                intent.putExtra("key_time", this.m1.getTime());
                intent.putExtra("key_pcm_path", this.n1);
                intent.putExtra(ConvertIntentService.d, mP3Path);
                startService(intent);
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        this.b.clearData();
        this.a.clearData();
        this.o1.clear();
        this.n1 = "";
        this.m1 = null;
        this.F = null;
        this.H = -1;
        this.L = -1;
        this.w1 = false;
        showEmptyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            this.e.reset();
            this.e.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.e.setDataSource(this, Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.e.prepareAsync();
            sendPauseKeyEvent(this.f);
            this.e.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: uc9
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$3(mediaPlayer);
                }
            });
            this.e.setOnCompletionListener(new e());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new c()).show();
    }

    private void showEmptyView() {
        ((nb) this.binding).H.setVisibility(0);
        ((nb) this.binding).m1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGptVoice() {
        this.type = this.phoneType;
        this.a.setBeginning(true);
        this.b.setBeginning(true);
        ((nb) this.binding).X.setVisibility(0);
        ((nb) this.binding).F.setVisibility(0);
        if (!isDestroyed() && !isFinishing()) {
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(com.watchfun.trans.R.drawable.ic_volume_lucky)).diskCacheStrategy(q74.d).into(((nb) this.binding).X);
        }
        ((nb) this.binding).H.setVisibility(8);
        startAsrVad(this.n1);
    }

    private void showTextGPTResult(String sourLangeuage, String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        this.t1 = isFinalResult;
        if (this.u1 || TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("text-------------------- ");
        sb.append(text);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("translateString-------------------- ");
        sb2.append(translateString);
        if (this.F == null) {
            nkg nkgVar = new nkg();
            this.F = nkgVar;
            nkgVar.setMessageTime(System.currentTimeMillis());
            this.F.setPause(false);
            this.a.addData(this.F);
            this.b.addData(this.F);
            this.H = this.a.getItemCount() - 1;
            this.L = this.b.getItemCount() - 1;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("sourLangeuage-------------------- ");
        sb3.append(sourLangeuage);
        sb3.append("fromLanguageData.getIatLanguage() =");
        sb3.append(this.fromLanguageData.getIatLanguage());
        this.F.setResult(text);
        this.F.setTransResult(translateString);
        if (this.fromLanguageData.getIatLanguage().contains(sourLangeuage)) {
            this.F.setSourceLanguage(((nb) this.binding).d.getText().toString());
            this.F.setTransLanguage(((nb) this.binding).m.getText().toString());
        } else {
            this.F.setSourceLanguage(((nb) this.binding).m.getText().toString());
            this.F.setTransLanguage(((nb) this.binding).d.getText().toString());
        }
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            this.F.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            this.F.setIsGptOrXF(3);
        } else {
            this.F.setIsGptOrXF(1);
        }
        this.F.setType(this.type);
        if (this.w1) {
            this.F.setLanguageChange(true);
        } else {
            this.F.setLanguageChange(false);
        }
        if (isFinalResult) {
            this.w1 = false;
        }
        this.F.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        this.a.notifyItemChanged(this.H);
        this.b.notifyItemChanged(this.L);
        ((nb) this.binding).j1.post(new Runnable() { // from class: vc9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showTextGPTResult$1();
            }
        });
        ((nb) this.binding).k1.post(new Runnable() { // from class: wc9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showTextGPTResult$2();
            }
        });
        ((nb) this.binding).j1.setItemAnimator(null);
        ((nb) this.binding).k1.setItemAnimator(null);
        if (isFinalResult) {
            if (!TextUtils.isEmpty(mp3Filepath)) {
                this.F.setVoicePath(mp3Filepath);
            }
            this.c.insert(this.F);
            if (!this.u1) {
                this.o1.add(this.F);
            }
            this.F = null;
            this.H = -1;
            this.L = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTitleDialog() {
        if (this.g1) {
            this.l1 = true;
            this.g1 = false;
            ((nb) this.binding).Z.setImageResource(com.watchfun.trans.R.drawable.ic_volume_start);
            stopAsr();
            hideVoiceView();
        }
        if (this.z1 == null) {
            this.z1 = new acd(this, new f());
        }
        if (this.z1.isShowing()) {
            return;
        }
        this.z1.show();
    }

    private void stopRecognizerAndRecord() {
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleRecyclerViewFlip() {
        RecyclerView recyclerView = ((nb) this.binding).k1;
        float f2 = this.k1;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, ld8.i, f2, f2 - 180.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        this.k1 -= 180.0f;
    }

    private void voiceViewGone() {
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public TransMachineDatabase getDatabase() {
        return TransMachineDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public nb getViewBinding() {
        return nb.inflate(getLayoutInflater());
    }

    public String getDefaultRecordName() {
        int todayRecordCount = this.c.getTodayRecordCount() + 1;
        return vbg.formatLongToDay(System.currentTimeMillis()) + com.blankj.utilcode.util.f.z + getResources().getString(R.string.simultaneous_interpretation_transcript) + todayRecordCount;
    }

    public String getPcmPath(long startTime) {
        String str = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.US).format(new Date(startTime));
        File file = new File(getExternalFilesDir(null), ti5.c);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator + str + ".pcm";
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.V;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.U;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((nb) this.binding).d.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((nb) this.binding).m.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.c = ((TransMachineDatabase) this.database).messageDao();
        this.Z = getIntent().getBooleanExtra(B1, true);
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        playFile(responseData);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10001 && resultCode == -1) {
            boolean booleanExtra = data.getBooleanExtra(SelectTransActivity.KEY_LANGUAGE_CHANGE, false);
            if (this.u1 || !booleanExtra) {
                return;
            }
            this.w1 = true;
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultOnce(String sourLangeuage, String result, String transText, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultOnce(sourLangeuage, result, transText, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(sourLangeuage, result, transText, mp3Filepath, startTimeId, isFinal);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecord();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        back();
        return true;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            stopAsrSocket();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.v1) {
            this.v1 = false;
            if (!eva.isNetworkAvailable(this) || TextUtils.isEmpty(this.n1)) {
                return;
            }
            startAsrVad(this.n1);
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.v1 = true;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onStopAsrView() {
        super.onStopAsrView();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onTtsFile(File file) {
        super.onTtsFile(file);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onWebSocketOpen() {
        if (!checkAndRequestPermissions() || this.u1 || TextUtils.isEmpty(this.n1)) {
            return;
        }
        startAsrVad(this.n1);
    }

    public void playFile(File file) {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        if (isAsring()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.f, file, 3);
    }

    public void startAsrVad(String pcmPath) {
        AudioPlayerManager.getInstance().stopAudio();
        if (this.type == this.phoneType) {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.fromLanguageData.getIatLanguage(), this.toLanguageData.getIatLanguage(), 300000L, pcmPath, true);
        } else {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.toLanguageData.getIatLanguage(), this.fromLanguageData.getIatLanguage(), 300000L, pcmPath, true);
        }
    }

    public void stopPlayback() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.e = null;
        }
    }
}
