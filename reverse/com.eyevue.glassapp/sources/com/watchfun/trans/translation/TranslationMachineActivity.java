package com.watchfun.trans.translation;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.NetworkUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.R;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import com.watchfun.trans.translation.TranslationMachineActivity;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.ekg;
import defpackage.gx2;
import defpackage.knc;
import defpackage.kxd;
import defpackage.nd;
import defpackage.nkg;
import defpackage.nrf;
import defpackage.okg;
import defpackage.ou6;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r59;
import defpackage.rc4;
import defpackage.upg;
import defpackage.vdg;
import defpackage.y6c;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Queue;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
public class TranslationMachineActivity extends BaseAsrActivity<nd, TransMachineDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String o1 = "TranslationMachineActivity";
    public static final Handler p1 = new Handler(Looper.getMainLooper());
    public boolean H;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean Q;
    public boolean X;
    public nkg Y;
    public boolean Z;
    public upg b;
    public upg c;
    public ekg d;
    public MediaPlayer e;
    public AudioManager f;
    public int g1;
    public boolean h1;
    public knc i1;
    public String k1;
    public String l1;
    public long m;
    public String[] a = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public boolean C = true;
    public Queue<nkg> F = new LinkedList();
    public final long j1 = 30000;
    public Runnable m1 = new k();
    public boolean n1 = true;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TranslationMachineActivity.this.i1.setTopView(true);
            if (motionEvent.getAction() == 0) {
                if (TranslationMachineActivity.this.isAsring()) {
                    TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
                    translationMachineActivity.setClearScreen(true ^ translationMachineActivity.h1);
                } else {
                    TranslationMachineActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TranslationMachineActivity.this.i1.setTopView(false);
            if (motionEvent.getAction() == 0) {
                if (TranslationMachineActivity.this.isAsring()) {
                    TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
                    translationMachineActivity.setClearScreen(!translationMachineActivity.h1);
                } else {
                    TranslationMachineActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TranslationMachineActivity.this.m <= 500) {
                return;
            }
            TranslationMachineActivity.this.m = System.currentTimeMillis();
            TranslationMachineActivity.this.voiceViewGone();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - TranslationMachineActivity.this.m <= 500) {
                return;
            }
            TranslationMachineActivity.this.m = System.currentTimeMillis();
            TranslationMachineActivity.this.F.clear();
            if (AudioPlayerManager.getInstance().isPlaying()) {
                TranslationMachineActivity.this.L = false;
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleX(1.0f);
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleY(1.0f);
                TranslationMachineActivity.this.stopRecognizerAndRecord();
                TranslationMachineActivity.this.F.clear();
                return;
            }
            if (!TranslationMachineActivity.this.L) {
                TranslationMachineActivity.this.L = true;
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_playing);
                TranslationMachineActivity.this.startPlaying();
            } else {
                TranslationMachineActivity.this.L = false;
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleX(1.0f);
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleY(1.0f);
                TranslationMachineActivity.this.stopRecognizerAndRecord();
                TranslationMachineActivity.this.F.clear();
            }
        }
    }

    public class e implements AudioPlayerManager.AudioPlayerListener {
        public e() {
        }

        @Override // com.watchfun.transcommon.manager.trans.AudioPlayerManager.AudioPlayerListener
        public void onAudioPlaybackCompleted() {
            ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleX(1.0f);
            ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).Q.setScaleY(1.0f);
            if (TranslationMachineActivity.this.L) {
                TranslationMachineActivity.this.loopStartPlaying();
            }
        }
    }

    public class f implements View.OnClickListener {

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

        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TranslationMachineActivity.this.isAsring() || TranslationMachineActivity.this.c == null || TranslationMachineActivity.this.c.getItemCount() <= 0) {
                return;
            }
            nkg xfTransFreelyMessage = TranslationMachineActivity.this.c.getData().get(TranslationMachineActivity.this.c.getItemCount() - 1).getXfTransFreelyMessage();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfTransFreelyMessage.getVoicePath())) {
                if (yi5.isFileExists(xfTransFreelyMessage.getVoicePath())) {
                    TranslationMachineActivity.this.playFile(yi5.getFileByPath(xfTransFreelyMessage.getVoicePath()));
                    return;
                } else {
                    TranslationMachineActivity.this.startTTS(xfTransFreelyMessage.getTransResult(), xfTransFreelyMessage.getIsLangCode(), xfTransFreelyMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TranslationMachineActivity.this.startTTS(xfTransFreelyMessage.getTransResult(), xfTransFreelyMessage.getIsLangCode(), str);
            xfTransFreelyMessage.setVoicePath(str);
            TranslationMachineActivity.this.d.updateVoicePathByMessageTime(xfTransFreelyMessage.getMessageTime(), str);
        }
    }

    public class g implements BottomEditView.OnEditClickListener {
        public g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<nkg> it = TranslationMachineActivity.this.d.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TranslationMachineActivity.this.d.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TranslationMachineActivity.this.b.setEditMode(false);
            TranslationMachineActivity.this.c.setEditMode(false);
            ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).h1.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: rpg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (nkg nkgVar : TranslationMachineActivity.this.b.getSelectData()) {
                    TranslationMachineActivity.this.d.deleteSelectData(nkgVar.getMessageTime());
                    yi5.delete(nkgVar.getVoicePath());
                }
                for (nkg nkgVar2 : TranslationMachineActivity.this.c.getSelectData()) {
                    TranslationMachineActivity.this.d.deleteSelectData(nkgVar2.getMessageTime());
                    yi5.delete(nkgVar2.getVoicePath());
                }
            }
            TranslationMachineActivity.this.b.removeSelectData();
            TranslationMachineActivity.this.c.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TranslationMachineActivity.this.b.setAllSelectState(isAllSelect);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.loopStartPlaying();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.loopStartPlaying();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.startPlaying();
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.h1 = true;
            TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
            translationMachineActivity.setClearScreen(translationMachineActivity.h1);
        }
    }

    public class l implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public l() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
        }
    }

    public class m implements AudioManager.OnAudioFocusChangeListener {
        public m() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class n implements MediaPlayer.OnCompletionListener {
        public n() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (TranslationMachineActivity.this.e != null) {
                TranslationMachineActivity.this.e.reset();
            }
            TranslationMachineActivity.this.setupMediaPlayer();
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.h1 = false;
            TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
            translationMachineActivity.setClearScreen(translationMachineActivity.h1);
            ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).m1.setVisibility(8);
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachineActivity.this.d.deleteAll();
            ArrayList<okg> data = TranslationMachineActivity.this.c.getData();
            for (int i = 0; i < data.size(); i++) {
                yi5.delete(data.get(i).getXfTransFreelyMessage().getVoicePath());
            }
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
            translationMachineActivity.N = translationMachineActivity.isAsring();
            TranslationMachineActivity.this.Q = true;
            TranslationMachineActivity.this.Z = false;
            TranslationMachineActivity translationMachineActivity2 = TranslationMachineActivity.this;
            translationMachineActivity2.startSelectTransActivity(((nd) ((BaseActivity) translationMachineActivity2).binding).c.getText().toString(), ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).f.getText().toString(), 1, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class r implements View.OnClickListener {
        public r() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClick$0() {
            TranslationMachineActivity.this.startAsrNoVad();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TranslationMachineActivity.this.m <= 500) {
                return;
            }
            TranslationMachineActivity.this.m = System.currentTimeMillis();
            TranslationMachineActivity.this.exchangeLanguage();
            TextView textView = ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).c;
            TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
            textView.setText(AiLangUtil.getValue(translationMachineActivity, ((BaseAsrActivity) translationMachineActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).f;
            TranslationMachineActivity translationMachineActivity2 = TranslationMachineActivity.this;
            textView2.setText(AiLangUtil.getValue(translationMachineActivity2, ((BaseAsrActivity) translationMachineActivity2).toLanguageData.getKeyName()));
            if (TranslationMachineActivity.this.isAsring()) {
                TranslationMachineActivity.this.stopAsr();
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: spg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onClick$0();
                    }
                }, 100L);
            }
        }
    }

    public class s implements View.OnClickListener {
        public s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
            translationMachineActivity.N = translationMachineActivity.isAsring();
            TranslationMachineActivity.this.Q = true;
            TranslationMachineActivity.this.Z = false;
            TranslationMachineActivity translationMachineActivity2 = TranslationMachineActivity.this;
            translationMachineActivity2.startSelectTransActivity(((nd) ((BaseActivity) translationMachineActivity2).binding).f.getText().toString(), ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).c.getText().toString(), 2, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class t implements View.OnClickListener {
        public t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - TranslationMachineActivity.this.m <= 500) {
                return;
            }
            TranslationMachineActivity.this.m = System.currentTimeMillis();
            if (!TranslateWebSocketManager.getInstance().isAsring()) {
                TranslationMachineActivity.p1.removeCallbacks(TranslationMachineActivity.this.m1);
                TranslationMachineActivity.p1.postDelayed(TranslationMachineActivity.this.m1, 30000L);
                TranslationMachineActivity.this.startGptVoice();
            } else {
                TranslationMachineActivity.p1.removeCallbacks(TranslationMachineActivity.this.m1);
                ((nd) ((BaseActivity) TranslationMachineActivity.this).binding).m1.setVisibility(8);
                TranslationMachineActivity.this.h1 = false;
                TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
                translationMachineActivity.setClearScreen(translationMachineActivity.h1);
                TranslationMachineActivity.this.voiceViewGone();
            }
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TranslationMachineActivity.this.isAsring()) {
                TranslationMachineActivity.this.setClearScreen(false);
            } else {
                TranslationMachineActivity translationMachineActivity = TranslationMachineActivity.this;
                translationMachineActivity.setClearScreen(!translationMachineActivity.h1);
            }
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.f = audioManager;
        sendPauseKeyEvent(audioManager);
        this.f.requestAudioFocus(new m(), 3, 1);
    }

    private void autoStartAsr() {
        if (findUnPermissions(this.a).length <= 0 && this.C) {
            this.C = false;
            r59.e("TranslationMachineActivity", "msg = 自动启动语音识别.");
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: jpg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$autoStartAsr$0();
                }
            }, 1000L);
        }
    }

    private nkg copyMessage(nkg source) {
        nkg nkgVar = new nkg();
        nkgVar.setMessageTime(source.getMessageTime());
        nkgVar.setPause(source.isPause());
        nkgVar.setIsGptOrXF(source.getIsGptOrXF());
        nkgVar.setType(source.getType());
        nkgVar.setIsLangCode(source.getIsLangCode());
        nkgVar.setResult(source.getResult());
        nkgVar.setTransResult(source.getTransResult());
        nkgVar.setVoicePath(source.getVoicePath());
        return nkgVar;
    }

    private void dismissNotifyDialog() {
    }

    private String[] findUnPermissions(String[] wanted) {
        ArrayList arrayList = new ArrayList();
        for (String str : wanted) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private void gptVoice() {
        showGptVoice();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: kpg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$4();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.e = mediaPlayer;
        mediaPlayer.reset();
    }

    private void initRv() {
        ((nd) this.binding).k1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((nd) this.binding).l1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.b = new upg(this, ((nd) this.binding).k1, this.d, true);
        this.c = new upg(this, ((nd) this.binding).l1, this.d, false);
        List<nkg> latestData = this.H ? this.d.getLatestData() : new ArrayList<>();
        if (qc2.isEmpty(latestData)) {
            ((nd) this.binding).g1.setVisibility(8);
            nkg nkgVar = new nkg();
            nkgVar.setResult(ou6.a.d);
            nkgVar.setTransResult(ou6.a.d);
            this.b.addData(nkgVar);
            this.c.addData(nkgVar);
            showEmptyView();
        } else {
            ((nd) this.binding).C.setVisibility(8);
            ((nd) this.binding).m.setVisibility(0);
            Collections.reverse(latestData);
            nkg nkgVar2 = new nkg();
            nkgVar2.setResult(ou6.a.d);
            nkgVar2.setTransResult(ou6.a.d);
            latestData.add(nkgVar2);
            this.b.setData(latestData);
            this.c.setData(latestData);
            ((nd) this.binding).m1.setVisibility(8);
        }
        ((nd) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
        ((nd) this.binding).k1.setAdapter(this.b);
        ((nd) this.binding).k1.setItemAnimator(null);
        ((nd) this.binding).l1.scrollToPosition(this.c.getItemCount() - 1);
        ((nd) this.binding).l1.setAdapter(this.c);
        ((nd) this.binding).l1.setItemAnimator(null);
        knc kncVar = new knc();
        this.i1 = kncVar;
        T t2 = this.binding;
        kncVar.syncPositions(((nd) t2).k1, ((nd) t2).l1);
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        initRv();
        ((nd) this.binding).N.setOnClickListener(new View.OnClickListener() { // from class: npg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$1(view);
            }
        });
        ((nd) this.binding).X.setOnClickListener(new View.OnClickListener() { // from class: opg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$2(view);
            }
        });
        ((nd) this.binding).c.setOnClickListener(new q());
        ((nd) this.binding).H.setOnClickListener(new r());
        ((nd) this.binding).f.setOnClickListener(new s());
        ((nd) this.binding).d.setOnClickListener(new t());
        ((nd) this.binding).Y.setOnClickListener(new u());
        ((nd) this.binding).j1.setOnClickListener(new v());
        ((nd) this.binding).h1.setOnClickListener(new View.OnClickListener() { // from class: ppg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$3(view);
            }
        });
        ((nd) this.binding).k1.setOnTouchListener(new a());
        ((nd) this.binding).l1.setOnTouchListener(new b());
        ((nd) this.binding).p1.setOnClickListener(new c());
        ((nd) this.binding).Q.setOnClickListener(new d());
        AudioPlayerManager.getInstance().setAudioPlayerListener(new e());
        ((nd) this.binding).g1.setOnClickListener(new f());
        ((nd) this.binding).b.setOnEditClickListener(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$autoStartAsr$0() {
        ((nd) this.binding).Y.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$4() {
        if (((nd) this.binding).p1.getVisibility() == 0) {
            ((nd) this.binding).p1.setVisibility(8);
        }
        if (((nd) this.binding).M.getVisibility() == 0) {
            ((nd) this.binding).M.setVisibility(8);
        }
        this.m = System.currentTimeMillis();
        upg upgVar = this.b;
        if (upgVar == null || upgVar.getItemCount() <= 0) {
            ((nd) this.binding).m.setVisibility(8);
            ((nd) this.binding).g1.setVisibility(8);
            showEmptyView();
        } else {
            ((nd) this.binding).m.setVisibility(0);
        }
        ((nd) this.binding).n1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$1(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$2(View view) {
        kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_SAVE_DATA", false);
        com.blankj.utilcode.util.k.getSinglePool().execute(new p());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$3(View view) {
        if (isAsring()) {
            setClearScreen(!this.h1);
        } else {
            setClearScreen(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAsrResultOnce$5(boolean z, String str, String str2, String str3, String str4) {
        if (z) {
            r59.i("TranslationMachineActivity", "msg ==========================================");
            r59.e("TranslationMachineActivity", "msg =" + str + " isFinal=" + z + " mp3Filepath =" + str2);
        } else {
            r59.d("TranslationMachineActivity", "msg =" + str + " isFinal=" + z + " mp3Filepath =" + str2);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            if (this.L && !this.Z) {
                loopStartPlaying();
            }
            nkg nkgVarQueryByVoicePath = this.d.queryByVoicePath(str2);
            this.Y = nkgVarQueryByVoicePath;
            if (nkgVarQueryByVoicePath == null) {
                nkg nkgVar = new nkg();
                nkgVar.setMessageTime(Long.parseLong(str3));
                nkgVar.setPause(false);
                if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
                    nkgVar.setIsGptOrXF(3);
                } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
                    nkgVar.setIsGptOrXF(3);
                } else {
                    nkgVar.setIsGptOrXF(1);
                }
                nkgVar.setType(this.type);
                nkgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
                nkgVar.setResult(str);
                nkgVar.setTransResult(str4);
                if (!TextUtils.isEmpty(str2)) {
                    nkgVar.setVoicePath(str2);
                }
                this.F.offer(nkgVar);
                r59.i("TranslationMachineActivity", "msg =插入内容：" + str + " id=" + this.d.insert(nkgVar) + " 音频文件:" + nkgVar.getVoicePath());
            } else {
                r59.i("TranslationMachineActivity", "msg = 需要更新内容");
            }
        }
        showTextGPTResult(str, str4, str2, str3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$7(MediaPlayer mediaPlayer) {
        this.e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$6(ArrayList arrayList, String str, int i2) {
        if (TextUtils.isEmpty(((okg) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath())) {
            return false;
        }
        return ((okg) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loopStartPlaying() {
        if (this.M) {
            return;
        }
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new j(), 200L);
    }

    private void scrollToBottom() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClearScreen(boolean isClear) {
        this.h1 = isClear;
        ((nd) this.binding).i1.setVisibility(isClear ? 4 : 0);
        Handler handler = p1;
        handler.removeCallbacks(this.m1);
        if (isClear || !isAsring()) {
            return;
        }
        handler.postDelayed(this.m1, 30000L);
    }

    private void setTransLanguageData(TransLanguageData fromLanguageData, TransLanguageData toLanguageData) {
        this.Q = false;
        this.k1 = fromLanguageData.getIatLanguage();
        ((nd) this.binding).c.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        this.l1 = toLanguageData.getIatLanguage();
        ((nd) this.binding).f.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        if (this.N && TranslateWebSocketManager.getInstance().isOpen() && !isAsring()) {
            r59.i("TranslationMachineActivity", "msg = 重新开始语音识别.");
            this.m = 0L;
            ((nd) this.binding).Y.performClick();
            this.m = 0L;
            if (this.L) {
                this.L = false;
                ((nd) this.binding).Q.performClick();
            }
        }
        this.N = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            this.e.reset();
            this.e.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.e.setDataSource(this, Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.e.prepareAsync();
            sendPauseKeyEvent(this.f);
            this.e.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: qpg
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$7(mediaPlayer);
                }
            });
            this.e.setOnCompletionListener(new n());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new l()).show();
    }

    private void showEmptyView() {
        com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_free_talk_model)).diskCacheStrategy(q74.d).into(((nd) this.binding).L);
    }

    private void showGptVoice() {
        this.b.setBeginning(true);
        this.c.setBeginning(true);
        ((nd) this.binding).g1.setVisibility(8);
        if (this.b.getData() != null && (this.b.getData().isEmpty() || this.b.getData().size() == 1)) {
            ((nd) this.binding).m1.setVisibility(0);
        }
        ((nd) this.binding).M.setVisibility(0);
        ((nd) this.binding).n1.setText("");
        ((nd) this.binding).m.setVisibility(0);
        if (!isDestroyed() && !isFinishing()) {
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.translate_foot_voice)).diskCacheStrategy(q74.d).into(((nd) this.binding).M);
        }
        ((nd) this.binding).C.setVisibility(8);
        r59.d("TranslationMachineActivity", "showGptVoice-------------------- ");
        if (isAsring()) {
            stopAsr();
        }
        startAsrNoVad();
    }

    private void showTextGPTResult(String text, String translateString, final String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        long j2 = Long.parseLong(startTimeId);
        final ArrayList<okg> data = this.b.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: mpg
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TranslationMachineActivity.lambda$showTextGPTResult$6(data, mp3Filepath, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent() && !this.X) {
            if (isFinalResult) {
                this.X = true;
            }
            nkg xfTransFreelyMessage = data.get(optionalIntFindFirst.getAsInt()).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            nkg nkgVarCopyMessage = copyMessage(xfTransFreelyMessage);
            nkg nkgVarCopyMessage2 = copyMessage(xfTransFreelyMessage);
            upg upgVar = this.b;
            upgVar.updateMessage(nkgVarCopyMessage, upgVar.getItemCount() - 2);
            upg upgVar2 = this.c;
            upgVar2.updateMessage(nkgVarCopyMessage2, upgVar2.getItemCount() - 2);
            ((nd) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
            ((nd) this.binding).l1.scrollToPosition(this.c.getItemCount() - 1);
            scrollToBottom();
            return;
        }
        this.X = false;
        nkg nkgVar = new nkg();
        nkgVar.setMessageTime(j2);
        nkgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            nkgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            nkgVar.setIsGptOrXF(3);
        } else {
            nkgVar.setIsGptOrXF(1);
        }
        nkgVar.setType(this.type);
        nkgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        nkgVar.setResult(text);
        nkgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            nkgVar.setVoicePath(mp3Filepath);
        }
        nkg nkgVarCopyMessage3 = copyMessage(nkgVar);
        nkg nkgVarCopyMessage4 = copyMessage(nkgVar);
        ((nd) this.binding).m1.setVisibility(8);
        upg upgVar3 = this.b;
        upgVar3.addData(upgVar3.getItemCount() - 1, nkgVarCopyMessage3);
        upg upgVar4 = this.c;
        upgVar4.addData(upgVar4.getItemCount() - 1, nkgVarCopyMessage4);
        ((nd) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
        ((nd) this.binding).l1.scrollToPosition(this.c.getItemCount() - 1);
        scrollToBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGptVoice() {
        if (checkAndRequestPermissions()) {
            if (!NetworkUtils.isConnected()) {
                vdg.showToastShort(getString(R.string.loading_no_net_view_text_hint));
                return;
            }
            ((nd) this.binding).l1.setVisibility(0);
            ((nd) this.binding).i1.setVisibility(0);
            ((nd) this.binding).o1.setVisibility(0);
            upg upgVar = this.b;
            if (upgVar != null && upgVar.getItemCount() > 0) {
                ((nd) this.binding).k1.scrollToPosition(this.b.getItemCount() - 1);
            }
            upg upgVar2 = this.c;
            if (upgVar2 != null && upgVar2.getItemCount() > 0) {
                ((nd) this.binding).l1.scrollToPosition(this.c.getItemCount() - 1);
            }
            this.type = this.phoneType;
            ((nd) this.binding).Y.setImageResource(R.drawable.ic_broadcast_pause);
            gptVoice();
        }
    }

    private void startPlayFile(okg transMachineMessageSelect, String voicePath) {
        if (transMachineMessageSelect != null && !transMachineMessageSelect.isAlreadyPlayed()) {
            transMachineMessageSelect.setAlreadyPlayed(true);
            if (this.c.getItemCount() - 3 >= 0) {
                this.c.getData().get(this.c.getItemCount() - 3).setAlreadyPlayed(true);
            }
        }
        this.g1 = 0;
        playFile(yi5.getFileByPath(voicePath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startPlaying() {
        okg okgVar;
        if (this.Q) {
            r59.i("TranslationMachineActivity", "msg =选择语言中，停止...");
            return;
        }
        this.Z = true;
        if (AudioPlayerManager.getInstance().isPlaying()) {
            r59.i("TranslationMachineActivity", "msg =播报中，请等待");
            loopStartPlaying();
            return;
        }
        if (!this.L) {
            ((nd) this.binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
            ((nd) this.binding).Q.setScaleX(1.0f);
            ((nd) this.binding).Q.setScaleY(1.0f);
            r59.i("TranslationMachineActivity", "msg =停止播报中");
            return;
        }
        nkg nkgVarPoll = this.F.poll();
        ((nd) this.binding).Q.setImageResource(R.drawable.ic_trans_playing);
        okg okgVar2 = this.c.getItemCount() + (-2) >= 0 ? this.c.getData().get(this.c.getItemCount() - 2) : null;
        if (nkgVarPoll == null || TextUtils.isEmpty(nkgVarPoll.getVoicePath())) {
            if (isAsring()) {
                if (this.c.getItemCount() - 2 >= 0) {
                    okgVar2 = this.c.getData().get(this.c.getItemCount() - 2);
                }
                if ((okgVar2 == null || okgVar2.isAlreadyPlayed() || !yi5.isFileExists(okgVar2.getXfTransFreelyMessage().getVoicePath())) && this.c.getItemCount() - 3 >= 0 && (okgVar = this.c.getData().get(this.c.getItemCount() - 2)) != null && !okgVar.isAlreadyPlayed()) {
                    okgVar2 = this.c.getData().get(this.c.getItemCount() - 3);
                }
            }
            if (okgVar2 == null || okgVar2.isAlreadyPlayed()) {
                r59.i("TranslationMachineActivity", "msg =音频全部播报完毕");
                this.Z = false;
                ((nd) this.binding).Q.setScaleX(1.0f);
                ((nd) this.binding).Q.setScaleY(1.0f);
            } else {
                String voicePath = okgVar2.getXfTransFreelyMessage().getVoicePath();
                if (yi5.isFileExists(voicePath)) {
                    okgVar2.setAlreadyPlayed(true);
                    r59.e("TranslationMachineActivity", "msg =列表，播报:" + okgVar2.getXfTransFreelyMessage().getTransResult() + " 音频文件:" + voicePath);
                    playFile(yi5.getFileByPath(voicePath));
                } else {
                    r59.i("TranslationMachineActivity", "msg =列表，音频文件未生成:" + voicePath);
                    com.blankj.utilcode.util.k.runOnUiThreadDelayed(new i(), 1000L);
                }
            }
        } else {
            ((nd) this.binding).Q.setScaleX(1.2f);
            ((nd) this.binding).Q.setScaleY(1.2f);
            if (yi5.isFileExists(nkgVarPoll.getVoicePath())) {
                r59.e("TranslationMachineActivity", "msg =队列，播报:" + nkgVarPoll.getTransResult() + " 音频文件:" + nkgVarPoll.getVoicePath());
                if (okgVar2 != null && !okgVar2.isAlreadyPlayed()) {
                    okgVar2.setAlreadyPlayed(true);
                    if (this.c.getItemCount() - 3 >= 0) {
                        this.c.getData().get(this.c.getItemCount() - 3).setAlreadyPlayed(true);
                    }
                }
                this.g1 = 0;
                playFile(yi5.getFileByPath(nkgVarPoll.getVoicePath()));
            } else {
                r59.i("TranslationMachineActivity", "msg =队列，音频文件未生成,重试:" + (this.g1 + 1) + " path:" + nkgVarPoll.getVoicePath());
                int i2 = this.g1;
                if (i2 <= 3) {
                    this.g1 = i2 + 1;
                    this.F.offer(nkgVarPoll);
                    this.L = true;
                } else {
                    this.g1 = 0;
                }
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new h(), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecognizerAndRecord() {
        r59.e("TranslationMachineActivity", "msg = 停止播报.");
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
        ((nd) this.binding).Q.setScaleX(1.0f);
        ((nd) this.binding).Q.setScaleY(1.0f);
        if (this.Q) {
            return;
        }
        ((nd) this.binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
        this.L = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        ((nd) this.binding).Y.setImageResource(R.drawable.ic_start_recording);
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.V;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.U;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        this.k1 = fromLanguageData.getIatLanguage();
        ((nd) this.binding).c.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        this.l1 = toLanguageData.getIatLanguage();
        ((nd) this.binding).f.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        setTransLanguageData(this.fromLanguageData, toLanguageData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        this.C = true;
        this.H = kxd.getInstance().getBoolean("SP_KEY_AI_CHAT_SAVE_DATA", false);
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.d = ((TransMachineDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public TransMachineDatabase getDatabase() {
        return TransMachineDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public nd getViewBinding() {
        return nd.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        playFile(responseData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultOnce(String sourLangeuage, final String result, final String transText, final String mp3Filepath, final String startTimeId, final boolean isFinal) {
        runOnUiThread(new Runnable() { // from class: lpg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onAsrResultOnce$5(isFinal, result, mp3Filepath, startTimeId, transText);
            }
        });
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_SAVE_DATA", true);
        finish();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecord();
        dismissNotifyDialog();
        Handler handler = p1;
        if (handler != null) {
            handler.removeCallbacks(this.m1);
        }
        this.M = true;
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
        r59.i("TranslationMachineActivity", "msg = 收到停止语音识别回调.");
        voiceViewGone();
        p1.removeCallbacks(this.m1);
        runOnUiThread(new o());
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onWebSocketOpen() {
        super.onWebSocketOpen();
        r59.e("TranslationMachineActivity", "msg = WebSocket连接成功.");
        autoStartAsr();
    }

    public void playFile(File file) {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        AudioPlayerManager.getInstance().playAudioFile(this.f, file, 3);
    }

    public void stopPlayback() {
        r59.d("TranslationMachineActivity", "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.e = null;
        }
    }
}
