package com.watchfun.trans.freedomtalk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.database.freedomTalk.FreedomTalkDatabase;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.e0b;
import defpackage.eva;
import defpackage.kxd;
import defpackage.m9;
import defpackage.m9g;
import defpackage.nrf;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r59;
import defpackage.rc4;
import defpackage.rk6;
import defpackage.slg;
import defpackage.tk6;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class FreedomTalkActivity extends BaseAsrActivity<m9, FreedomTalkDatabase> implements GPTContract.AiGPTTextToAudioView, AudioPlayerManager.AudioPlayerListener, MediaHelper.OnMediaKeyEvent {
    public static final String L = "FreedomTalkActivity";
    public int C;
    public long F;
    public com.watchfun.trans.freedomtalk.a a;
    public rk6 b;
    public MediaPlayer c;
    public AudioManager d;
    public boolean e;
    public tk6 m;
    public boolean f = false;
    public final BroadcastReceiver H = new d();

    public class a implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public a() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_FREEDOM_TALK_TIP", isChecked);
        }
    }

    public class b implements AudioManager.OnAudioFocusChangeListener {
        public b() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class c implements MediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            FreedomTalkActivity.this.c.reset();
            FreedomTalkActivity.this.setupMediaPlayer();
        }
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction())) {
                vdg.showToastLong(FreedomTalkActivity.this.getString(R.string.device_status_tip));
                FreedomTalkActivity.this.finish();
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FreedomTalkActivity.this.finish();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FreedomTalkActivity.this.isAsring()) {
                return;
            }
            FreedomTalkActivity.this.exchangeLanguage();
            TextView textView = ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).d;
            FreedomTalkActivity freedomTalkActivity = FreedomTalkActivity.this;
            textView.setText(AiLangUtil.getValue(freedomTalkActivity, ((BaseAsrActivity) freedomTalkActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).f;
            FreedomTalkActivity freedomTalkActivity2 = FreedomTalkActivity.this;
            textView2.setText(AiLangUtil.getValue(freedomTalkActivity2, ((BaseAsrActivity) freedomTalkActivity2).toLanguageData.getKeyName()));
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FreedomTalkActivity.this.startSelectTransActivity(((m9) ((BaseActivity) FreedomTalkActivity.this).binding).d.getText().toString(), ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).f.getText().toString(), 1, TransActionEnumMode.DUAL_FREEDOM_TALK_TYPE.getCode());
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FreedomTalkActivity.this.startSelectTransActivity(((m9) ((BaseActivity) FreedomTalkActivity.this).binding).f.getText().toString(), ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).d.getText().toString(), 2, TransActionEnumMode.DUAL_FREEDOM_TALK_TYPE.getCode());
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FreedomTalkActivity.this.checkAndRequestPermissions()) {
                if (eva.isNetworkAvailable(FreedomTalkActivity.this)) {
                    FreedomTalkActivity.this.showGptVoice();
                } else {
                    vdg.showToastShort(FreedomTalkActivity.this.getString(R.string.loading_no_net_view_text_hint));
                }
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - FreedomTalkActivity.this.F <= 500) {
                return;
            }
            FreedomTalkActivity.this.F = System.currentTimeMillis();
            FreedomTalkActivity.this.voiceViewGone();
        }
    }

    public class k implements com.watchfun.trans.freedomtalk.a.g {

        public class a implements Runnable {
            public final /* synthetic */ View a;

            public a(final View val$v) {
                this.a = val$v;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.setScaleX(1.0f);
                this.a.setScaleY(1.0f);
            }
        }

        public k() {
        }

        @Override // com.watchfun.trans.freedomtalk.a.g
        public void click(boolean isSelect) {
            FreedomTalkActivity.this.f = isSelect;
            ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).c.setViewSelected(FreedomTalkActivity.this.f);
        }

        @Override // com.watchfun.trans.freedomtalk.a.g
        public void onItemChatPlayVoice(View v, int postion, tk6 xfAiMessage) {
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            ((BaseAsrActivity) FreedomTalkActivity.this).type = xfAiMessage.getType();
            r59.d(FreedomTalkActivity.L, "type =" + ((BaseAsrActivity) FreedomTalkActivity.this).type);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    FreedomTalkActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    FreedomTalkActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            FreedomTalkActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            FreedomTalkActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            FreedomTalkActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.freedomtalk.a.g
        public void onItemLongClick(View v, int postion, tk6 xfAiMessage, boolean isEditMode) {
            ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).c.setEditMode(isEditMode);
            FreedomTalkActivity.this.updateRecyclerViewBottomMargin(isEditMode);
            ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).e.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class l implements BottomEditView.OnEditClickListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<tk6> it = FreedomTalkActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            FreedomTalkActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            FreedomTalkActivity.this.a.setEditMode(false);
            FreedomTalkActivity.this.updateRecyclerViewBottomMargin(false);
            ((m9) ((BaseActivity) FreedomTalkActivity.this).binding).e.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: qk6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (tk6 tk6Var : FreedomTalkActivity.this.a.getSelectData()) {
                    FreedomTalkActivity.this.b.deleteSelectData(tk6Var.getMessageTime());
                    yi5.delete(tk6Var.getVoicePath());
                }
            }
            FreedomTalkActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            FreedomTalkActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.d = audioManager;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.d.setSpeakerphoneOn(false);
        }
        this.d.requestAudioFocus(new b(), 3, 1);
    }

    private void autoStartAsr() {
        if (kxd.getInstance().getBoolean("SP_KEY_FREEDOM_TALK_TIP", false)) {
            m9g.postOnMainThreadDelayed(new Runnable() { // from class: nk6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$autoStartAsr$0();
                }
            }, 500L);
        }
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: pk6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$1();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.c = mediaPlayer;
        mediaPlayer.reset();
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        if (!kxd.getInstance().getBoolean("SP_KEY_FREEDOM_TALK_TIP", false)) {
            showDialog();
        }
        ((m9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.freedomtalk.a(this, ((m9) this.binding).b, this.b);
        List<tk6> latestTen = this.b.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((m9) this.binding).C.setVisibility(0);
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.free_talk_image)).diskCacheStrategy(q74.d).into(((m9) this.binding).L);
        } else {
            ((m9) this.binding).C.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((m9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((m9) this.binding).b.setAdapter(this.a);
        ((m9) this.binding).b.setItemAnimator(null);
        ((m9) this.binding).N.setOnClickListener(new e());
        ((m9) this.binding).H.setOnClickListener(new f());
        ((m9) this.binding).d.setOnClickListener(new g());
        ((m9) this.binding).f.setOnClickListener(new h());
        ((m9) this.binding).e.setOnClickListener(new i());
        ((m9) this.binding).i1.setOnClickListener(new j());
        this.a.setOnItemClickListener(new k());
        ((m9) this.binding).c.setOnEditClickListener(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$autoStartAsr$0() {
        ((m9) this.binding).e.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$1() {
        if (((m9) this.binding).i1.getVisibility() == 0) {
            ((m9) this.binding).i1.setVisibility(8);
        }
        ((m9) this.binding).h1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$2(MediaPlayer mediaPlayer) {
        this.c.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        AudioPlayerManager.getInstance().playAudioFile(this.d, file, this.phoneType);
    }

    private void registerBluetoothReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        registerReceiver(this.H, intentFilter);
        this.e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d(L, "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.c.prepareAsync();
            r59.d(L, "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.d);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ok6
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$2(mediaPlayer);
                }
            });
            this.c.setOnCompletionListener(new c());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 3, new a()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGptVoice() {
        if (System.currentTimeMillis() - this.F <= 500) {
            return;
        }
        this.F = System.currentTimeMillis();
        ((m9) this.binding).i1.setVisibility(0);
        ((m9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        ((m9) this.binding).c.setEditMode(false);
        this.a.setEditMode(false);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((m9) this.binding).M);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((m9) this.binding).M);
            }
        }
        ((m9) this.binding).C.setVisibility(8);
        startAsr(true);
    }

    private void showTextGPTResult(String language, String text, String translateString, String mp3Filepath, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        if (this.m == null) {
            tk6 tk6Var = new tk6();
            this.m = tk6Var;
            tk6Var.setMessageTime(System.currentTimeMillis());
            this.m.setPause(false);
            this.a.addData(this.m);
            this.C = this.a.getItemCount() - 1;
        }
        this.m.setResult(text);
        this.m.setTransResult(translateString);
        if (this.fromLanguageData.getIatLanguage().contains(language)) {
            this.type = this.phoneType;
        } else {
            this.type = this.earType;
        }
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            this.m.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            this.m.setIsGptOrXF(3);
        } else {
            this.m.setIsGptOrXF(1);
        }
        this.m.setType(this.type);
        this.m.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        this.a.notifyItemChanged(this.C);
        ((m9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (isFinalResult) {
            if (!TextUtils.isEmpty(mp3Filepath)) {
                this.m.setVoicePath(mp3Filepath);
            }
            this.b.insert(this.m);
            this.m = null;
            this.C = -1;
            slg slgVar = new slg();
            slgVar.b = 1;
            slgVar.a = translateString;
            e0b.defaultCenter().publish(slgVar);
        }
    }

    private void stopRecognizerAndRecoveryKey() {
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    private void unRegisterBluetoothReceiver() {
        BroadcastReceiver broadcastReceiver = this.H;
        if (broadcastReceiver != null && this.e) {
            unregisterReceiver(broadcastReceiver);
        }
        this.e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((m9) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((m9) this.binding).b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        hideVoiceView();
        stopAsr();
    }

    public boolean containsChinese(String input) {
        return Pattern.compile("[一-龥]").matcher(input).find();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.X;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.W;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((m9) this.binding).d.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((m9) this.binding).f.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.b = ((FreedomTalkDatabase) this.database).messageDao();
        initUI();
        startAsrSocketAsLanguages();
        registerBluetoothReceiver();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        playFile(responseData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultOnce(String sourLangeuage, String result, String transText, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultOnce(sourLangeuage, result, transText, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(sourLangeuage, result, transText, mp3Filepath, isFinal);
    }

    @Override // com.watchfun.transcommon.manager.trans.AudioPlayerManager.AudioPlayerListener
    public void onAudioPlaybackCompleted() {
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecoveryKey();
        kxd.getInstance().putBoolean("SP_KEY_SUPPORT_TRANS_STATUS", false);
        unRegisterBluetoothReceiver();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
        updateRecyclerViewBottomMargin(false);
        ((m9) this.binding).e.setVisibility(0);
        if (isFinishing()) {
            stopAsrSocket();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onPermissionSuccess() {
        super.onPermissionSuccess();
        autoStartAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        autoStartAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopRecognizerAndRecoveryKey();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onStopAsrView() {
        super.onStopAsrView();
        hideVoiceView();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onTtsFile(File file) {
        super.onTtsFile(file);
        playFile(file);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onWebSocketOpen() {
        super.onWebSocketOpen();
        autoStartAsr();
    }

    public void stopPlayback() {
        r59.d(L, "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.c = null;
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public FreedomTalkDatabase getDatabase() {
        return FreedomTalkDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public m9 getViewBinding() {
        return m9.inflate(getLayoutInflater());
    }
}
