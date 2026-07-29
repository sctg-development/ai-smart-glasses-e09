package com.watchfun.trans.transfreely;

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
import com.watchfun.trans.database.transfreely.TransFreelyDatabase;
import com.watchfun.trans.transfreely.TransChatFreelyActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.djg;
import defpackage.e0b;
import defpackage.eva;
import defpackage.jjg;
import defpackage.kjg;
import defpackage.kxd;
import defpackage.nrf;
import defpackage.o9;
import defpackage.q74;
import defpackage.r59;
import defpackage.rc4;
import defpackage.slg;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
public class TransChatFreelyActivity extends BaseAsrActivity<o9, TransFreelyDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String F = "TransChatFreelyActivity";
    public int C;
    public com.watchfun.trans.transfreely.a a;
    public djg b;
    public MediaPlayer c;
    public AudioManager d;
    public long e;
    public boolean f = false;
    public jjg m;

    public class a implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public a() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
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
            TransChatFreelyActivity.this.c.reset();
            TransChatFreelyActivity.this.setupMediaPlayer();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity.this.finish();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            transChatFreelyActivity.startSelectTransActivity(((o9) ((BaseActivity) transChatFreelyActivity).binding).e.getText().toString(), ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).F.getText().toString(), 1, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyActivity.this.exchangeLanguage();
            TextView textView = ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).e;
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            textView.setText(AiLangUtil.getValue(transChatFreelyActivity, ((BaseAsrActivity) transChatFreelyActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).m;
            TransChatFreelyActivity transChatFreelyActivity2 = TransChatFreelyActivity.this;
            textView2.setText(AiLangUtil.getValue(transChatFreelyActivity2, ((BaseAsrActivity) transChatFreelyActivity2).fromLanguageData.getKeyName()));
            TextView textView3 = ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).d;
            TransChatFreelyActivity transChatFreelyActivity3 = TransChatFreelyActivity.this;
            textView3.setText(AiLangUtil.getValue(transChatFreelyActivity3, ((BaseAsrActivity) transChatFreelyActivity3).toLanguageData.getKeyName()));
            TextView textView4 = ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).F;
            TransChatFreelyActivity transChatFreelyActivity4 = TransChatFreelyActivity.this;
            textView4.setText(AiLangUtil.getValue(transChatFreelyActivity4, ((BaseAsrActivity) transChatFreelyActivity4).toLanguageData.getKeyName()));
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            transChatFreelyActivity.startSelectTransActivity(((o9) ((BaseActivity) transChatFreelyActivity).binding).F.getText().toString(), ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).e.getText().toString(), 2, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.checkAndRequestPermissions()) {
                if (eva.isNetworkAvailable(TransChatFreelyActivity.this)) {
                    TransChatFreelyActivity.this.gptRightVoice();
                } else {
                    vdg.showToastShort(TransChatFreelyActivity.this.getString(R.string.loading_no_net_view_text_hint));
                }
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.checkAndRequestPermissions()) {
                if (eva.isNetworkAvailable(TransChatFreelyActivity.this)) {
                    TransChatFreelyActivity.this.gptPhoneVoice();
                } else {
                    vdg.showToastShort(TransChatFreelyActivity.this.getString(R.string.loading_no_net_view_text_hint));
                }
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TransChatFreelyActivity.this.e <= 500) {
                return;
            }
            TransChatFreelyActivity.this.e = System.currentTimeMillis();
            TransChatFreelyActivity.this.voiceViewGone();
        }
    }

    public class k implements com.watchfun.trans.transfreely.a.g {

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

        @Override // com.watchfun.trans.transfreely.a.g
        public void click(boolean isSelect) {
            TransChatFreelyActivity.this.f = isSelect;
            ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).c.setViewSelected(TransChatFreelyActivity.this.f);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemChatPlayVoice(View v, int postion, jjg xfAiMessage) {
            ((BaseAsrActivity) TransChatFreelyActivity.this).type = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransChatFreelyActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    TransChatFreelyActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransChatFreelyActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransChatFreelyActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            TransChatFreelyActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemLongClick(View v, int postion, jjg xfAiMessage, boolean isEditMode) {
            ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).c.setEditMode(isEditMode);
            TransChatFreelyActivity.this.updateRecyclerViewBottomMargin(isEditMode);
            ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).H.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class l implements BottomEditView.OnEditClickListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<jjg> it = TransChatFreelyActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransChatFreelyActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransChatFreelyActivity.this.a.setEditMode(false);
            TransChatFreelyActivity.this.updateRecyclerViewBottomMargin(false);
            ((o9) ((BaseActivity) TransChatFreelyActivity.this).binding).H.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: sig
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (jjg jjgVar : TransChatFreelyActivity.this.a.getSelectData()) {
                    TransChatFreelyActivity.this.b.deleteSelectData(jjgVar.getMessageTime());
                    yi5.delete(jjgVar.getVoicePath());
                }
            }
            TransChatFreelyActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransChatFreelyActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.d = audioManager;
        audioManager.setMode(3);
        this.d.setSpeakerphoneOn(true);
        this.d.setBluetoothScoOn(false);
        this.d.stopBluetoothSco();
        this.d.requestAudioFocus(new b(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptPhoneVoice() {
        if (System.currentTimeMillis() - this.e <= 500) {
            return;
        }
        this.e = System.currentTimeMillis();
        this.type = this.phoneType;
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptRightVoice() {
        if (System.currentTimeMillis() - this.e <= 500) {
            return;
        }
        this.e = System.currentTimeMillis();
        this.type = this.earType;
        showGptVoice();
        r59.d("TransChatFreelyActivity", "data.getIatLanguage() =" + this.toLanguageData.getIatLanguage());
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: kig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$0();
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
        if (!kxd.getInstance().getBoolean("SP_KEY_PHONE_MODEL_TIP", false)) {
            showDialog();
        }
        ((o9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.transfreely.a(this, ((o9) this.binding).b, this.b);
        List<jjg> latestTen = this.b.getLatestTen();
        if (AppUtils.isEmpty(latestTen)) {
            ((o9) this.binding).M.setVisibility(0);
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_phone_model)).diskCacheStrategy(q74.d).into(((o9) this.binding).Y);
        } else {
            ((o9) this.binding).M.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((o9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((o9) this.binding).b.setAdapter(this.a);
        ((o9) this.binding).b.setItemAnimator(null);
        ((o9) this.binding).g1.setOnClickListener(new d());
        ((o9) this.binding).e.setOnClickListener(new e());
        ((o9) this.binding).X.setOnClickListener(new f());
        ((o9) this.binding).F.setOnClickListener(new g());
        ((o9) this.binding).C.setOnClickListener(new h());
        ((o9) this.binding).f.setOnClickListener(new i());
        ((o9) this.binding).n1.setOnClickListener(new j());
        this.a.setItemClickListener(new k());
        ((o9) this.binding).c.setOnEditClickListener(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        this.e = System.currentTimeMillis();
        if (((o9) this.binding).n1.getVisibility() == 0) {
            ((o9) this.binding).n1.setVisibility(8);
        }
        ((o9) this.binding).m1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$2(MediaPlayer mediaPlayer) {
        this.c.start();
        r59.d("TransChatFreelyActivity", "setupMediaPlayer -------222------");
        if (this.d.isSpeakerphoneOn()) {
            r59.d("TransChatFreelyActivity", "当前处于扬声器模式");
            this.d.setMode(3);
            this.d.setSpeakerphoneOn(true);
        } else {
            this.d.setMode(3);
            this.d.setSpeakerphoneOn(true);
            this.d.setBluetoothScoOn(false);
            this.d.stopBluetoothSco();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$1(ArrayList arrayList, long j2, int i2) {
        return ((kjg) arrayList.get(i2)).getXfTransFreelyMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        if (isAsring()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.d, file, this.earType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransChatFreelyActivity", "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.c.prepare();
            r59.d("TransChatFreelyActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.d);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: oig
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
        new PhoneEarModelShowTipDialog(this, 2, 2, new a()).show();
    }

    private void showGptVoice() {
        ((o9) this.binding).m1.setText("");
        ((o9) this.binding).n1.setVisibility(0);
        ((o9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((o9) this.binding).Z);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((o9) this.binding).Z);
            }
        }
        ((o9) this.binding).M.setVisibility(8);
        r59.d("TransChatFreelyActivity", "showGptVoice-------------------- ");
        startAsr(false);
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        if (isFinalResult) {
            slg slgVar = new slg();
            slgVar.b = 1;
            slgVar.a = translateString;
            e0b.defaultCenter().publish(slgVar);
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<kjg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: mig
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransChatFreelyActivity.lambda$showTextGPTResult$1(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            jjg xfTransFreelyMessage = data.get(asInt).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            this.a.updateMessage(xfTransFreelyMessage, asInt);
            this.b.updateTransResultByMessageTime(j2, text, translateString);
            ((o9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
            return;
        }
        jjg jjgVar = new jjg();
        jjgVar.setMessageTime(j2);
        jjgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else {
            jjgVar.setIsGptOrXF(1);
        }
        jjgVar.setType(this.type);
        jjgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        jjgVar.setResult(text);
        jjgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            jjgVar.setVoicePath(mp3Filepath);
        }
        this.a.addData(jjgVar);
        ((o9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(jjgVar);
    }

    private void stopRecognizerAndRecord() {
        AudioManager audioManager = this.d;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.d.setSpeakerphoneOn(false);
        }
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((o9) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((o9) this.binding).b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.T;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.S;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((o9) this.binding).e.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((o9) this.binding).m.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((o9) this.binding).F.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        ((o9) this.binding).d.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.b = ((TransFreelyDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        r59.d("TransChatFreelyActivity", "responseData =" + responseData.getPath());
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        playFile(responseData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultContinuous(String result, String transContent, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultContinuous(result, transContent, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(result, transContent, mp3Filepath, startTimeId, isFinal);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecord();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
        if (isFinishing()) {
            stopAsrSocket();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        initMedia();
        audioStopMusic();
        AudioManager audioManager = this.d;
        if (audioManager != null) {
            audioManager.setMode(3);
            this.d.setSpeakerphoneOn(true);
        }
        setupMediaPlayer();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopRecognizerAndRecord();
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

    public void stopPlayback() {
        r59.d("TransChatFreelyActivity", "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.c = null;
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public TransFreelyDatabase getDatabase() {
        return TransFreelyDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public o9 getViewBinding() {
        return o9.inflate(getLayoutInflater());
    }
}
