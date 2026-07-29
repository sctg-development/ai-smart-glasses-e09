package com.watchfun.trans.twoear;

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
import com.watchfun.trans.database.twoear.TransTwoEarDatabase;
import com.watchfun.trans.twoear.TransTwoEarAiActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.amg;
import defpackage.e0b;
import defpackage.eva;
import defpackage.j9h;
import defpackage.kxd;
import defpackage.nrf;
import defpackage.pd;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r59;
import defpackage.rc4;
import defpackage.slg;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.xlg;
import defpackage.yi5;
import defpackage.zlg;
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
public class TransTwoEarAiActivity extends BaseAsrActivity<pd, TransTwoEarDatabase> implements GPTContract.AiGPTTextToAudioView, MediaNewButtonReceiver.IKeyDownListener, MediaHelper.OnMediaKeyEvent {
    public static final String L = "TransTwoEarAiActivity";
    public zlg F;
    public int H;
    public com.watchfun.trans.twoear.a a;
    public xlg b;
    public MediaPlayer c;
    public MediaNewButtonReceiver e;
    public AudioManager f;
    public long m;
    public boolean d = false;
    public boolean C = false;

    public class a implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public a() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_TWO_EAR_TIP", isChecked);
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
            TransTwoEarAiActivity.this.c.reset();
            TransTwoEarAiActivity.this.setupMediaPlayer();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransTwoEarAiActivity.this.finish();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransTwoEarAiActivity.this.isAsring()) {
                return;
            }
            TransTwoEarAiActivity.this.exchangeLanguage();
            TextView textView = ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).d;
            TransTwoEarAiActivity transTwoEarAiActivity = TransTwoEarAiActivity.this;
            textView.setText(AiLangUtil.getValue(transTwoEarAiActivity, ((BaseAsrActivity) transTwoEarAiActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).e;
            TransTwoEarAiActivity transTwoEarAiActivity2 = TransTwoEarAiActivity.this;
            textView2.setText(AiLangUtil.getValue(transTwoEarAiActivity2, ((BaseAsrActivity) transTwoEarAiActivity2).fromLanguageData.getKeyName()));
            TextView textView3 = ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).f;
            TransTwoEarAiActivity transTwoEarAiActivity3 = TransTwoEarAiActivity.this;
            textView3.setText(AiLangUtil.getValue(transTwoEarAiActivity3, ((BaseAsrActivity) transTwoEarAiActivity3).toLanguageData.getKeyName()));
            TextView textView4 = ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).m;
            TransTwoEarAiActivity transTwoEarAiActivity4 = TransTwoEarAiActivity.this;
            textView4.setText(AiLangUtil.getValue(transTwoEarAiActivity4, ((BaseAsrActivity) transTwoEarAiActivity4).toLanguageData.getKeyName()));
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransTwoEarAiActivity.this.startSelectTransActivity(((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).d.getText().toString(), ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).m.getText().toString(), 1, TransActionEnumMode.DUAL_EAR_TYPE.getCode());
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransTwoEarAiActivity.this.startSelectTransActivity(((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).m.getText().toString(), ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).d.getText().toString(), 2, TransActionEnumMode.DUAL_EAR_TYPE.getCode());
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransTwoEarAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransTwoEarAiActivity.this)) {
                    vdg.showToastShort(TransTwoEarAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                TransTwoEarAiActivity transTwoEarAiActivity = TransTwoEarAiActivity.this;
                ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).h1.setText(TransTwoEarAiActivity.this.getString(R.string.text_right_ear_tip) + j9h.c + AiLangUtil.getValue(transTwoEarAiActivity, ((BaseAsrActivity) transTwoEarAiActivity).toLanguageData.getKeyName()));
                TransTwoEarAiActivity.this.gptRightVoice();
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransTwoEarAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransTwoEarAiActivity.this)) {
                    vdg.showToastShort(TransTwoEarAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                TransTwoEarAiActivity transTwoEarAiActivity = TransTwoEarAiActivity.this;
                ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).h1.setText(TransTwoEarAiActivity.this.getString(R.string.text_left_ear_tip) + j9h.c + AiLangUtil.getValue(transTwoEarAiActivity, ((BaseAsrActivity) transTwoEarAiActivity).fromLanguageData.getKeyName()));
                TransTwoEarAiActivity.this.gptLeftVoice();
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TransTwoEarAiActivity.this.m <= 500) {
                return;
            }
            TransTwoEarAiActivity.this.m = System.currentTimeMillis();
            TransTwoEarAiActivity.this.voiceViewGone();
        }
    }

    public class k implements com.watchfun.trans.twoear.a.g {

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

        @Override // com.watchfun.trans.twoear.a.g
        public void click(boolean isSelect) {
            TransTwoEarAiActivity.this.C = isSelect;
            ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).c.setViewSelected(TransTwoEarAiActivity.this.C);
        }

        @Override // com.watchfun.trans.twoear.a.g
        public void onItemChatPlayVoice(View v, int postion, zlg xfAiMessage) {
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            ((BaseAsrActivity) TransTwoEarAiActivity.this).type = xfAiMessage.getType();
            r59.d(TransTwoEarAiActivity.L, "type =" + ((BaseAsrActivity) TransTwoEarAiActivity.this).type);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransTwoEarAiActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    TransTwoEarAiActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransTwoEarAiActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransTwoEarAiActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            TransTwoEarAiActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.twoear.a.g
        public void onItemLongClick(View v, int postion, zlg xfAiMessage, boolean isEditMode) {
            ((pd) ((BaseActivity) TransTwoEarAiActivity.this).binding).c.setEditMode(isEditMode);
            TransTwoEarAiActivity.this.updateRecyclerViewBottomMargin(isEditMode);
        }
    }

    public class l implements BottomEditView.OnEditClickListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<zlg> it = TransTwoEarAiActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransTwoEarAiActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransTwoEarAiActivity.this.a.setEditMode(false);
            TransTwoEarAiActivity.this.updateRecyclerViewBottomMargin(false);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: wlg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (zlg zlgVar : TransTwoEarAiActivity.this.a.getSelectData()) {
                    TransTwoEarAiActivity.this.b.deleteSelectData(zlgVar.getMessageTime());
                    yi5.delete(zlgVar.getVoicePath());
                }
            }
            TransTwoEarAiActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransTwoEarAiActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        this.f = (AudioManager) getSystemService("audio");
        this.f.requestAudioFocus(new b(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptLeftVoice() {
        if (System.currentTimeMillis() - this.m <= 500) {
            return;
        }
        this.m = System.currentTimeMillis();
        this.d = true;
        this.type = this.phoneType;
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptRightVoice() {
        if (System.currentTimeMillis() - this.m <= 500) {
            return;
        }
        this.m = System.currentTimeMillis();
        this.d = true;
        this.type = this.earType;
        showGptVoice();
        r59.d(L, "data.getIatLanguage() =" + this.toLanguageData.getIatLanguage());
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: ulg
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
        if (!kxd.getInstance().getBoolean("SP_KEY_TWO_EAR_TIP", false)) {
            showDialog();
        }
        ((pd) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.twoear.a(this, ((pd) this.binding).b, this.b);
        List<zlg> latestTen = this.b.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((pd) this.binding).H.setVisibility(0);
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_two_ear_model)).diskCacheStrategy(q74.d).into(((pd) this.binding).M);
        } else {
            ((pd) this.binding).H.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((pd) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((pd) this.binding).b.setAdapter(this.a);
        ((pd) this.binding).b.setItemAnimator(null);
        ((pd) this.binding).Q.setOnClickListener(new d());
        ((pd) this.binding).L.setOnClickListener(new e());
        ((pd) this.binding).d.setOnClickListener(new f());
        ((pd) this.binding).m.setOnClickListener(new g());
        ((pd) this.binding).f.setOnClickListener(new h());
        ((pd) this.binding).e.setOnClickListener(new i());
        ((pd) this.binding).i1.setOnClickListener(new j());
        this.a.setOnItemClickListener(new k());
        ((pd) this.binding).c.setOnEditClickListener(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        this.d = false;
        this.m = System.currentTimeMillis();
        if (((pd) this.binding).i1.getVisibility() == 0) {
            ((pd) this.binding).i1.setVisibility(8);
        }
        ((pd) this.binding).h1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$2(MediaPlayer mediaPlayer) {
        this.c.start();
        r59.d(L, "mediaNewButtonReceiver -------------" + this.e);
        if (this.e == null) {
            this.e = new MediaNewButtonReceiver(this, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$1(ArrayList arrayList, long j2, int i2) {
        return ((amg) arrayList.get(i2)).getXfTransTwoEarMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        if (isAsring()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.f, file, this.phoneType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d(L, "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.c.prepareAsync();
            r59.d(L, "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.f);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: tlg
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
        new PhoneEarModelShowTipDialog(this, 0, -1, new a()).show();
    }

    private void showGptVoice() {
        this.d = true;
        ((pd) this.binding).i1.setVisibility(0);
        ((pd) this.binding).c.setEditMode(false);
        this.a.setEditMode(false);
        updateRecyclerViewBottomMargin(false);
        ((pd) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((pd) this.binding).N);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((pd) this.binding).N);
            }
        }
        ((pd) this.binding).H.setVisibility(8);
        startAsr(false);
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        final long j2 = Long.parseLong(startTimeId);
        if (isFinalResult) {
            slg slgVar = new slg();
            slgVar.b = 1;
            slgVar.a = translateString;
            e0b.defaultCenter().publish(slgVar);
        }
        final ArrayList<amg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: vlg
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransTwoEarAiActivity.lambda$showTextGPTResult$1(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            zlg xfTransTwoEarMessage = data.get(asInt).getXfTransTwoEarMessage();
            xfTransTwoEarMessage.setResult(text);
            xfTransTwoEarMessage.setTransResult(translateString);
            this.a.updateMessage(xfTransTwoEarMessage, asInt);
            this.b.updateTransResultByMessageTime(j2, text, translateString);
            ((pd) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
            return;
        }
        zlg zlgVar = new zlg();
        zlgVar.setMessageTime(j2);
        zlgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            zlgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            zlgVar.setIsGptOrXF(3);
        } else {
            zlgVar.setIsGptOrXF(1);
        }
        zlgVar.setType(this.type);
        zlgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        zlgVar.setResult(text);
        zlgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            zlgVar.setVoicePath(mp3Filepath);
        }
        this.a.addData(zlgVar);
        ((pd) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(zlgVar);
    }

    private void stopRecognizerAndRecoveryKey() {
        MediaNewButtonReceiver mediaNewButtonReceiver = this.e;
        if (mediaNewButtonReceiver != null) {
            mediaNewButtonReceiver.release();
            this.e = null;
        }
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((pd) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((pd) this.binding).b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        this.d = false;
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return "woke_language_from_two_ear_news";
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return "woke_language_to_two_ear_news";
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((pd) this.binding).d.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((pd) this.binding).e.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((pd) this.binding).f.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        ((pd) this.binding).m.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.b = ((TransTwoEarDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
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
        stopRecognizerAndRecoveryKey();
        kxd.getInstance().putBoolean("SP_KEY_SUPPORT_TRANS_STATUS", false);
    }

    @Override // com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver.IKeyDownListener
    public void onKeyDown(int keyAction) {
        if (keyAction == 87) {
            StringBuilder sb = new StringBuilder();
            sb.append("下一首...");
            sb.append(this.d);
            if (this.d) {
                return;
            }
            ((pd) this.binding).f.performClick();
            return;
        }
        if (keyAction != 88) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("上一首...");
        sb2.append(this.d);
        if (this.d) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("上一首...3333333");
        sb3.append(this.d);
        ((pd) this.binding).e.performClick();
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

    public void stopPlayback() {
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.c = null;
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public TransTwoEarDatabase getDatabase() {
        return TransTwoEarDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public pd getViewBinding() {
        return pd.inflate(getLayoutInflater());
    }
}
