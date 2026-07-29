package com.watchfun.trans.transfreely;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.database.transfreely.TransFreelyDatabase;
import com.watchfun.trans.transfreely.TransChatFreelyTouchActivity;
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
import defpackage.eva;
import defpackage.jjg;
import defpackage.kjg;
import defpackage.kxd;
import defpackage.m9g;
import defpackage.nrf;
import defpackage.q74;
import defpackage.q9;
import defpackage.r59;
import defpackage.rc4;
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
public class TransChatFreelyTouchActivity extends BaseAsrActivity<q9, TransFreelyDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String F = "TransChatFreelyTouchActivity";
    public int C;
    public com.watchfun.trans.transfreely.a a;
    public djg b;
    public MediaPlayer c;
    public AudioManager d;
    public long e;
    public boolean f = false;
    public jjg m;

    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            TransChatFreelyTouchActivity.this.c.reset();
            TransChatFreelyTouchActivity.this.setupMediaPlayer();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchActivity.this.finish();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchActivity transChatFreelyTouchActivity = TransChatFreelyTouchActivity.this;
            transChatFreelyTouchActivity.startSelectTransActivity(((q9) ((BaseActivity) transChatFreelyTouchActivity).binding).e.getText().toString(), ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).F.getText().toString(), 1, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyTouchActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyTouchActivity.this.exchangeLanguage();
            TextView textView = ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).e;
            TransChatFreelyTouchActivity transChatFreelyTouchActivity = TransChatFreelyTouchActivity.this;
            textView.setText(AiLangUtil.getValue(transChatFreelyTouchActivity, ((BaseAsrActivity) transChatFreelyTouchActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).m;
            TransChatFreelyTouchActivity transChatFreelyTouchActivity2 = TransChatFreelyTouchActivity.this;
            textView2.setText(AiLangUtil.getValue(transChatFreelyTouchActivity2, ((BaseAsrActivity) transChatFreelyTouchActivity2).fromLanguageData.getKeyName()));
            TextView textView3 = ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).d;
            TransChatFreelyTouchActivity transChatFreelyTouchActivity3 = TransChatFreelyTouchActivity.this;
            textView3.setText(AiLangUtil.getValue(transChatFreelyTouchActivity3, ((BaseAsrActivity) transChatFreelyTouchActivity3).toLanguageData.getKeyName()));
            TextView textView4 = ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).F;
            TransChatFreelyTouchActivity transChatFreelyTouchActivity4 = TransChatFreelyTouchActivity.this;
            textView4.setText(AiLangUtil.getValue(transChatFreelyTouchActivity4, ((BaseAsrActivity) transChatFreelyTouchActivity4).toLanguageData.getKeyName()));
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchActivity transChatFreelyTouchActivity = TransChatFreelyTouchActivity.this;
            transChatFreelyTouchActivity.startSelectTransActivity(((q9) ((BaseActivity) transChatFreelyTouchActivity).binding).F.getText().toString(), ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).e.getText().toString(), 2, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class g implements View.OnTouchListener {
        public g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                TransChatFreelyTouchActivity.this.voiceViewGone();
                return true;
            }
            if (!TransChatFreelyTouchActivity.this.checkAndRequestPermissions()) {
                return true;
            }
            if (eva.isNetworkAvailable(TransChatFreelyTouchActivity.this)) {
                TransChatFreelyTouchActivity.this.gptRightVoice();
                return true;
            }
            vdg.showToastShort(TransChatFreelyTouchActivity.this.getString(R.string.loading_no_net_view_text_hint));
            return true;
        }
    }

    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                TransChatFreelyTouchActivity.this.voiceViewGone();
                return true;
            }
            if (!TransChatFreelyTouchActivity.this.checkAndRequestPermissions()) {
                return true;
            }
            if (eva.isNetworkAvailable(TransChatFreelyTouchActivity.this)) {
                TransChatFreelyTouchActivity.this.gptPhoneVoice();
                return true;
            }
            vdg.showToastShort(TransChatFreelyTouchActivity.this.getString(R.string.loading_no_net_view_text_hint));
            return false;
        }
    }

    public class i implements com.watchfun.trans.transfreely.a.g {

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

        public i() {
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void click(boolean isSelect) {
            TransChatFreelyTouchActivity.this.f = isSelect;
            ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).c.setViewSelected(TransChatFreelyTouchActivity.this.f);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemChatPlayVoice(View v, int postion, jjg xfAiMessage) {
            ((BaseAsrActivity) TransChatFreelyTouchActivity.this).type = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransChatFreelyTouchActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    TransChatFreelyTouchActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransChatFreelyTouchActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransChatFreelyTouchActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            TransChatFreelyTouchActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemLongClick(View v, int postion, jjg xfAiMessage, boolean isEditMode) {
            ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).c.setEditMode(isEditMode);
            TransChatFreelyTouchActivity.this.updateRecyclerViewBottomMargin(isEditMode);
            ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).H.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class j implements BottomEditView.OnEditClickListener {
        public j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<jjg> it = TransChatFreelyTouchActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransChatFreelyTouchActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransChatFreelyTouchActivity.this.a.setEditMode(false);
            TransChatFreelyTouchActivity.this.updateRecyclerViewBottomMargin(false);
            ((q9) ((BaseActivity) TransChatFreelyTouchActivity.this).binding).H.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: yig
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (jjg jjgVar : TransChatFreelyTouchActivity.this.a.getSelectData()) {
                    TransChatFreelyTouchActivity.this.b.deleteSelectData(jjgVar.getMessageTime());
                    yi5.delete(jjgVar.getVoicePath());
                }
            }
            TransChatFreelyTouchActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransChatFreelyTouchActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    public class k implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public k() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
        }
    }

    private void audioStopMusic() {
        this.d = (AudioManager) getSystemService("audio");
        this.d.requestAudioFocus(new a(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptPhoneVoice() {
        this.type = this.phoneType;
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptRightVoice() {
        this.type = this.earType;
        showGptVoice();
        r59.d("TransChatFreelyTouchActivity", "data.getIatLanguage() =" + this.toLanguageData.getIatLanguage());
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: xig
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
        ((q9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.transfreely.a(this, ((q9) this.binding).b, this.b);
        List<jjg> latestTen = this.b.getLatestTen();
        if (AppUtils.isEmpty(latestTen)) {
            ((q9) this.binding).M.setVisibility(0);
        } else {
            ((q9) this.binding).M.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((q9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((q9) this.binding).b.setAdapter(this.a);
        ((q9) this.binding).b.setItemAnimator(null);
        ((q9) this.binding).g1.setOnClickListener(new c());
        ((q9) this.binding).e.setOnClickListener(new d());
        ((q9) this.binding).X.setOnClickListener(new e());
        ((q9) this.binding).F.setOnClickListener(new f());
        ((q9) this.binding).C.setOnTouchListener(new g());
        ((q9) this.binding).f.setOnTouchListener(new h());
        this.a.setItemClickListener(new i());
        ((q9) this.binding).c.setOnEditClickListener(new j());
        m9g.getUiThreadHandler().postDelayed(new Runnable() { // from class: uig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initUI$0();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$1() {
        this.e = System.currentTimeMillis();
        if (((q9) this.binding).m1.getVisibility() == 0) {
            ((q9) this.binding).m1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$0() {
        ((q9) this.binding).f.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$3(MediaPlayer mediaPlayer) {
        this.c.start();
        r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer -------222------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$2(ArrayList arrayList, long j2, int i2) {
        return ((kjg) arrayList.get(i2)).getXfTransFreelyMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        r59.d("TransChatFreelyTouchActivity", "playFile-----------------isAsring--- " + isAsring());
        if (isAsring()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.d, file, this.phoneType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.c.prepare();
            r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.d);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: wig
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$3(mediaPlayer);
                }
            });
            this.c.setOnCompletionListener(new b());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new k()).show();
    }

    private void showGptVoice() {
        ((q9) this.binding).m1.setVisibility(0);
        ((q9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(com.watchfun.trans.R.drawable.ic_volume_white)).diskCacheStrategy(q74.d).into(((q9) this.binding).Z);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(com.watchfun.trans.R.drawable.ic_volume_white)).diskCacheStrategy(q74.d).into(((q9) this.binding).Z);
            }
        }
        ((q9) this.binding).M.setVisibility(8);
        r59.d("TransChatFreelyTouchActivity", "showGptVoice-------------------- ");
        AudioPlayerManager.getInstance().stopAudio();
        if (this.type == this.phoneType) {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.fromLanguageData.getIatLanguage(), this.toLanguageData.getIatLanguage(), 86400000L, false, "");
        } else {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.toLanguageData.getIatLanguage(), this.fromLanguageData.getIatLanguage(), 86400000L, false, "");
        }
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<kjg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: vig
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransChatFreelyTouchActivity.lambda$showTextGPTResult$2(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            jjg xfTransFreelyMessage = data.get(asInt).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            this.a.updateMessage(xfTransFreelyMessage, asInt);
            this.b.updateTransResultByMessageTime(j2, text, translateString);
            ((q9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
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
        ((q9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(jjgVar);
    }

    private void stopRecognizerAndRecord() {
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((q9) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((q9) this.binding).b.setLayoutParams(layoutParams);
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
        ((q9) this.binding).e.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((q9) this.binding).m.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((q9) this.binding).F.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        ((q9) this.binding).d.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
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
        r59.d("TransChatFreelyTouchActivity", "responseData =" + responseData.getPath());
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
        r59.d("TransChatFreelyTouchActivity", "stopPlayback--------------------- =");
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
    public q9 getViewBinding() {
        return q9.inflate(getLayoutInflater());
    }
}
