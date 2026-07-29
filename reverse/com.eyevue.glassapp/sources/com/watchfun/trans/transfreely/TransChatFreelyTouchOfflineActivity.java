package com.watchfun.trans.transfreely;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.R;
import com.watchfun.trans.database.transfreely.TransFreelyDatabase;
import com.watchfun.trans.offline.OfflineLanguageActivity;
import com.watchfun.trans.transfreely.TransChatFreelyTouchOfflineActivity;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.cf4;
import defpackage.dib;
import defpackage.dif;
import defpackage.djg;
import defpackage.eva;
import defpackage.gx2;
import defpackage.jjg;
import defpackage.kjg;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lhb;
import defpackage.nrf;
import defpackage.ohb;
import defpackage.on4;
import defpackage.q74;
import defpackage.r59;
import defpackage.r9;
import defpackage.rc;
import defpackage.rc4;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.y6c;
import defpackage.yhb;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
public class TransChatFreelyTouchOfflineActivity extends BaseAsrActivity<r9, TransFreelyDatabase> implements MediaHelper.OnMediaKeyEvent, MediaNewButtonReceiver.IKeyDownListener {
    public static final String u1 = "TransChatFreelyTouchActivity";
    public static final String v1 = "TRANS_OFFLINE_AUTH_SUCCESS";
    public static final int w1 = 100;
    public static final long x1 = 500;
    public static final int y1 = 10000;
    public int C;
    public rc<String[]> F;
    public boolean H;
    public TransChatFreelyTouchOfflineActivity L;
    public String M;
    public String N;
    public Handler X;
    public com.watchfun.trans.transfreely.a a;
    public djg b;
    public MediaPlayer c;
    public AudioManager d;
    public long e;
    public jjg i1;
    public on4 j1;
    public on4 k1;
    public boolean l1;
    public jjg m;
    public String n1;
    public NetworkChangeReceiver o1;
    public long p1;
    public boolean q1;
    public boolean s1;
    public MediaNewButtonReceiver t1;
    public boolean f = false;
    public boolean Q = false;
    public int Y = 0;
    public final int Z = 1;
    public final int g1 = 2;
    public long h1 = 0;
    public int m1 = 0;
    public String[] r1 = {y6c.E, y6c.D};

    public class NetworkChangeReceiver extends BroadcastReceiver {
        public NetworkChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                    ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).h1.setVisibility(0);
                } else {
                    ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).h1.setVisibility(8);
                }
            }
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(TransChatFreelyTouchOfflineActivity.this.n1) || !new File(TransChatFreelyTouchOfflineActivity.this.n1).exists() || TransChatFreelyTouchOfflineActivity.this.m == null) {
                return;
            }
            TransChatFreelyTouchOfflineActivity.this.m.setVoicePath(TransChatFreelyTouchOfflineActivity.this.n1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Log.e("yujl", "stopOfflineTrans :  showTextOfflineResult(currentMessage, startTime);");
            TransChatFreelyTouchOfflineActivity transChatFreelyTouchOfflineActivity = TransChatFreelyTouchOfflineActivity.this;
            transChatFreelyTouchOfflineActivity.showTextOfflineResult(transChatFreelyTouchOfflineActivity.m, jCurrentTimeMillis);
        }
    }

    public class b implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public b() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
        }
    }

    public class c implements AudioManager.OnAudioFocusChangeListener {
        public c() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class d implements MediaPlayer.OnCompletionListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            TransChatFreelyTouchOfflineActivity.this.c.reset();
            TransChatFreelyTouchOfflineActivity.this.setupMediaPlayer();
        }
    }

    public class e implements on4.c {
        public final /* synthetic */ String[] a;

        public e(final String[] val$permissions) {
            this.a = val$permissions;
        }

        @Override // on4.c
        public void onLeftClick() {
        }

        @Override // on4.c
        public void onRightClick() {
            Arrays.asList(this.a);
            if (Build.VERSION.SDK_INT >= 33 || gx2.checkSelfPermission(TransChatFreelyTouchOfflineActivity.this.L, y6c.E) == 0) {
                return;
            }
            ActivityCompat.requestPermissions(TransChatFreelyTouchOfflineActivity.this.L, new String[]{y6c.E}, 10000);
        }
    }

    public class f implements on4.c {
        public f() {
        }

        @Override // on4.c
        public void onLeftClick() {
            TransChatFreelyTouchOfflineActivity.this.k1 = null;
        }

        @Override // on4.c
        public void onRightClick() {
            TransChatFreelyTouchOfflineActivity.this.startActivity(new Intent(TransChatFreelyTouchOfflineActivity.this.L, (Class<?>) OfflineLanguageActivity.class));
            TransChatFreelyTouchOfflineActivity.this.k1 = null;
        }
    }

    public class g implements dib.h {
        public g() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int code) {
            kxd.getInstance().putBoolean("TRANS_OFFLINE_AUTH_SUCCESS", true);
            if (code == 0) {
                TransChatFreelyTouchOfflineActivity.this.H = true;
                dib.getInstance().engineInit();
            }
        }

        @Override // dib.h
        public void onRecognizeResult(String result, String s1) {
            Log.e("yujl", "onRecognizeResult isOfflineRecording : " + TransChatFreelyTouchOfflineActivity.this.s1);
            Log.e("yujl", "onRecognizeResult : " + result);
            if (TransChatFreelyTouchOfflineActivity.this.m == null) {
                TransChatFreelyTouchOfflineActivity.this.m = new jjg();
            }
            TransChatFreelyTouchOfflineActivity.this.m.setType(((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).type);
            TransChatFreelyTouchOfflineActivity.this.m.setResult(result);
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String result, String s1) {
            Log.e("yujl", "onTranslateResult isOfflineRecording : " + TransChatFreelyTouchOfflineActivity.this.s1);
            Log.e("yujl", "onTranslateResult : " + result);
            if (TransChatFreelyTouchOfflineActivity.this.m != null) {
                TransChatFreelyTouchOfflineActivity.this.m.setTransResult(result);
            }
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String s) {
            Log.e("yujl", "onTtsConvertMp3Finish : " + s);
        }

        @Override // dib.h
        public void onTtsResult(String result) {
            Log.e("yujl", "onTtsResult isOfflineRecording : " + TransChatFreelyTouchOfflineActivity.this.s1);
            Log.e("yujl", "onTtsResult : " + result);
            TransChatFreelyTouchOfflineActivity.this.n1 = result;
            if (TextUtils.isEmpty(result) || TransChatFreelyTouchOfflineActivity.this.m == null || TransChatFreelyTouchOfflineActivity.this.Q) {
                return;
            }
            TransChatFreelyTouchOfflineActivity.this.m.setVoicePath(result);
            System.currentTimeMillis();
            Log.e("yujl", "showTextOfflineResult : ");
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchOfflineActivity.this.finish();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchOfflineActivity.this.m1 = -1;
            TransChatFreelyTouchOfflineActivity transChatFreelyTouchOfflineActivity = TransChatFreelyTouchOfflineActivity.this;
            transChatFreelyTouchOfflineActivity.startSelectTransActivity(((r9) ((BaseActivity) transChatFreelyTouchOfflineActivity).binding).e.getText().toString(), ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).F.getText().toString(), 1, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyTouchOfflineActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyTouchOfflineActivity.this.exchangeLanguage();
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).e.setText(AiLangUtil.getValue(TransChatFreelyTouchOfflineActivity.this.L, ((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).fromLanguageData.getKeyName()));
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).m.setText(AiLangUtil.getValue(TransChatFreelyTouchOfflineActivity.this.L, ((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).fromLanguageData.getKeyName()));
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).d.setText(AiLangUtil.getValue(TransChatFreelyTouchOfflineActivity.this.L, ((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).toLanguageData.getKeyName()));
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).F.setText(AiLangUtil.getValue(TransChatFreelyTouchOfflineActivity.this.L, ((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).toLanguageData.getKeyName()));
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyTouchOfflineActivity.this.m1 = -1;
            TransChatFreelyTouchOfflineActivity transChatFreelyTouchOfflineActivity = TransChatFreelyTouchOfflineActivity.this;
            transChatFreelyTouchOfflineActivity.startSelectTransActivity(((r9) ((BaseActivity) transChatFreelyTouchOfflineActivity).binding).F.getText().toString(), ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).e.getText().toString(), 2, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class l implements View.OnTouchListener {
        public l() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                Log.e("yujl", "ACTION_UP ACTION_CANCEL:");
                if (TransChatFreelyTouchOfflineActivity.this.X != null) {
                    TransChatFreelyTouchOfflineActivity.this.X.removeCallbacksAndMessages(null);
                }
                TransChatFreelyTouchOfflineActivity.this.s1 = false;
                if (eva.isNetworkAvailable(TransChatFreelyTouchOfflineActivity.this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                    TransChatFreelyTouchOfflineActivity.this.voiceViewGone();
                } else {
                    TransChatFreelyTouchOfflineActivity.this.s1 = false;
                    dib.getInstance().recognizeStopRecord();
                    TransChatFreelyTouchOfflineActivity.this.stopOfflineTrans();
                    TransChatFreelyTouchOfflineActivity.this.p1 = System.currentTimeMillis();
                }
                return true;
            }
            Log.e("yujl", "ACTION_DOWN ACTION_DOWN:");
            if (!TransChatFreelyTouchOfflineActivity.this.checkAndRequestPermissions()) {
                return true;
            }
            if (TransChatFreelyTouchOfflineActivity.this.X != null) {
                TransChatFreelyTouchOfflineActivity.this.X.removeCallbacksAndMessages(null);
            }
            if (eva.isNetworkAvailable(TransChatFreelyTouchOfflineActivity.this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                TransChatFreelyTouchOfflineActivity.this.gptRightVoice();
                return true;
            }
            if (!TransChatFreelyTouchOfflineActivity.this.checkAndRequestOfflinePermissions()) {
                return true;
            }
            TransChatFreelyTouchOfflineActivity transChatFreelyTouchOfflineActivity = TransChatFreelyTouchOfflineActivity.this;
            if (!transChatFreelyTouchOfflineActivity.isOfflineStartTooFast(transChatFreelyTouchOfflineActivity.p1) && TransChatFreelyTouchOfflineActivity.this.checkOfflineResource()) {
                TransChatFreelyTouchOfflineActivity.this.Y = 2;
                TransChatFreelyTouchOfflineActivity.this.q1 = true;
                if (TransChatFreelyTouchOfflineActivity.this.m1 != 2) {
                    TransChatFreelyTouchOfflineActivity.this.m1 = 2;
                    ohb ohbVarFromCode = ohb.fromCode(((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).fromLanguageData.getKeyName());
                    dib.getInstance().setLanguage(ohb.fromCode(((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).toLanguageData.getKeyName()).getOfflineLanguageType(), ohbVarFromCode.getOfflineLanguageType());
                }
                TransChatFreelyTouchOfflineActivity.this.useOfflineTrans();
            }
            return true;
        }
    }

    public class m implements View.OnTouchListener {
        public m() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                Log.e("yujl", "ACTION_UP ACTION_CANCEL:");
                if (TransChatFreelyTouchOfflineActivity.this.X != null) {
                    TransChatFreelyTouchOfflineActivity.this.X.removeCallbacksAndMessages(null);
                }
                if (eva.isNetworkAvailable(TransChatFreelyTouchOfflineActivity.this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                    TransChatFreelyTouchOfflineActivity.this.voiceViewGone();
                } else {
                    TransChatFreelyTouchOfflineActivity.this.Q = false;
                    TransChatFreelyTouchOfflineActivity.this.s1 = false;
                    dib.getInstance().recognizeStopRecord();
                    TransChatFreelyTouchOfflineActivity.this.stopOfflineTrans();
                    TransChatFreelyTouchOfflineActivity.this.p1 = System.currentTimeMillis();
                }
                return true;
            }
            Log.e("yujl", "ACTION_DOWN ACTION_DOWN:");
            if (!TransChatFreelyTouchOfflineActivity.this.checkAndRequestPermissions()) {
                return true;
            }
            if (TransChatFreelyTouchOfflineActivity.this.X != null) {
                TransChatFreelyTouchOfflineActivity.this.X.removeCallbacksAndMessages(null);
            }
            if (eva.isNetworkAvailable(TransChatFreelyTouchOfflineActivity.this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                TransChatFreelyTouchOfflineActivity.this.gptPhoneVoice();
            } else {
                if (!TransChatFreelyTouchOfflineActivity.this.checkAndRequestOfflinePermissions()) {
                    return true;
                }
                TransChatFreelyTouchOfflineActivity transChatFreelyTouchOfflineActivity = TransChatFreelyTouchOfflineActivity.this;
                if (!transChatFreelyTouchOfflineActivity.isOfflineStartTooFast(transChatFreelyTouchOfflineActivity.p1) && TransChatFreelyTouchOfflineActivity.this.checkOfflineResource()) {
                    TransChatFreelyTouchOfflineActivity.this.Y = 1;
                    TransChatFreelyTouchOfflineActivity.this.q1 = true;
                    if (TransChatFreelyTouchOfflineActivity.this.m1 != 1) {
                        TransChatFreelyTouchOfflineActivity.this.m1 = 1;
                        dib.getInstance().setLanguage(ohb.fromCode(((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).fromLanguageData.getKeyName()).getOfflineLanguageType(), ohb.fromCode(((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).toLanguageData.getKeyName()).getOfflineLanguageType());
                    }
                    TransChatFreelyTouchOfflineActivity.this.useOfflineTrans();
                }
            }
            return true;
        }
    }

    public class n implements com.watchfun.trans.transfreely.a.g {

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

        public n() {
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void click(boolean isSelect) {
            TransChatFreelyTouchOfflineActivity.this.f = isSelect;
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).c.setViewSelected(TransChatFreelyTouchOfflineActivity.this.f);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemChatPlayVoice(View v, int postion, jjg xfAiMessage) {
            if (TransChatFreelyTouchOfflineActivity.this.isFastClick(1500L)) {
                return;
            }
            ((BaseAsrActivity) TransChatFreelyTouchOfflineActivity.this).type = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (!yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransChatFreelyTouchOfflineActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                } else if (!xfAiMessage.getVoicePath().endsWith(".pcm")) {
                    TransChatFreelyTouchOfflineActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    AudioPlayerManager.getInstance().stopAudio();
                    dib.getInstance().playPcm(xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransChatFreelyTouchOfflineActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransChatFreelyTouchOfflineActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            TransChatFreelyTouchOfflineActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.transfreely.a.g
        public void onItemLongClick(View v, int postion, jjg xfAiMessage, boolean isEditMode) {
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).c.setEditMode(isEditMode);
            TransChatFreelyTouchOfflineActivity.this.updateRecyclerViewBottomMargin(isEditMode);
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).H.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class o implements BottomEditView.OnEditClickListener {
        public o() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<jjg> it = TransChatFreelyTouchOfflineActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransChatFreelyTouchOfflineActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransChatFreelyTouchOfflineActivity.this.a.setEditMode(false);
            TransChatFreelyTouchOfflineActivity.this.updateRecyclerViewBottomMargin(false);
            ((r9) ((BaseActivity) TransChatFreelyTouchOfflineActivity.this).binding).H.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: cjg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (jjg jjgVar : TransChatFreelyTouchOfflineActivity.this.a.getSelectData()) {
                    TransChatFreelyTouchOfflineActivity.this.b.deleteSelectData(jjgVar.getMessageTime());
                    yi5.delete(jjgVar.getVoicePath());
                }
            }
            TransChatFreelyTouchOfflineActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransChatFreelyTouchOfflineActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        this.d = (AudioManager) getSystemService("audio");
        this.d.requestAudioFocus(new c(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAndRequestOfflinePermissions() {
        if (Build.VERSION.SDK_INT >= 33 || dif.hasPermissions(this.L, this.r1)) {
            return true;
        }
        showPermissionReqDialog(this.r1);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkOfflineResource() {
        return isOfflineResExist(this.fromLanguageData) && isOfflineResExist(this.toLanguageData);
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

    private void handlePresse(boolean isLeft, boolean isPressed) {
        if (isLeft) {
            if (!isPressed) {
                Log.e("yujl", "ACTION_UP ACTION_CANCEL:");
                Handler handler = this.X;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                    voiceViewGone();
                    return;
                }
                this.Q = false;
                this.s1 = false;
                dib.getInstance().recognizeStopRecord();
                stopOfflineTrans();
                this.p1 = System.currentTimeMillis();
                return;
            }
            Log.e("yujl", "ACTION_DOWN ACTION_DOWN:");
            if (checkAndRequestPermissions()) {
                Handler handler2 = this.X;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                    gptPhoneVoice();
                    return;
                }
                if (checkAndRequestOfflinePermissions() && !isOfflineStartTooFast(this.p1) && checkOfflineResource()) {
                    this.Y = 1;
                    this.q1 = true;
                    if (this.m1 != 1) {
                        this.m1 = 1;
                        dib.getInstance().setLanguage(ohb.fromCode(this.fromLanguageData.getKeyName()).getOfflineLanguageType(), ohb.fromCode(this.toLanguageData.getKeyName()).getOfflineLanguageType());
                    }
                    useOfflineTrans();
                    return;
                }
                return;
            }
            return;
        }
        if (!isPressed) {
            Log.e("yujl", "ACTION_UP ACTION_CANCEL:");
            Handler handler3 = this.X;
            if (handler3 != null) {
                handler3.removeCallbacksAndMessages(null);
            }
            this.s1 = false;
            if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                voiceViewGone();
                return;
            }
            this.s1 = false;
            dib.getInstance().recognizeStopRecord();
            stopOfflineTrans();
            this.p1 = System.currentTimeMillis();
            return;
        }
        Log.e("yujl", "ACTION_DOWN ACTION_DOWN:");
        if (checkAndRequestPermissions()) {
            Handler handler4 = this.X;
            if (handler4 != null) {
                handler4.removeCallbacksAndMessages(null);
            }
            if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                gptRightVoice();
                return;
            }
            if (checkAndRequestOfflinePermissions() && !isOfflineStartTooFast(this.p1) && checkOfflineResource()) {
                this.Y = 2;
                this.q1 = true;
                if (this.m1 != 2) {
                    this.m1 = 2;
                    ohb ohbVarFromCode = ohb.fromCode(this.fromLanguageData.getKeyName());
                    dib.getInstance().setLanguage(ohb.fromCode(this.toLanguageData.getKeyName()).getOfflineLanguageType(), ohbVarFromCode.getOfflineLanguageType());
                }
                useOfflineTrans();
            }
        }
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: ajg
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

    private void initOffLineTrans() {
        if (lhb.getInstance().isSupportOfflineTranslation()) {
            cf4.getInstance().init(this);
            if (Build.VERSION.SDK_INT >= 33) {
                if (dib.getInstance().getAuthResult() != 0) {
                    dib.getInstance().initSDK(this.L);
                } else {
                    this.H = true;
                }
            } else if (dif.hasPermissions(this.L, this.r1)) {
                if (dib.getInstance().getAuthResult() != 0) {
                    dib.getInstance().initSDK(this.L);
                } else {
                    this.H = true;
                }
            }
            dib.getInstance().setOfflineSdkListener(new g());
        }
    }

    private void initReceiver() {
        if (eva.isNetworkAvailable(this.L)) {
            ((r9) this.binding).h1.setVisibility(8);
        } else {
            ((r9) this.binding).h1.setVisibility(0);
        }
        this.o1 = new NetworkChangeReceiver();
        registerReceiver(this.o1, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        setNeedUseOfflineMode(true);
        ((r9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.transfreely.a(this, ((r9) this.binding).b, this.b);
        List<jjg> latestTen = this.b.getLatestTen();
        if (AppUtils.isEmpty(latestTen)) {
            ((r9) this.binding).M.setVisibility(0);
        } else {
            ((r9) this.binding).M.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((r9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((r9) this.binding).b.setAdapter(this.a);
        ((r9) this.binding).b.setItemAnimator(null);
        ((r9) this.binding).g1.setOnClickListener(new h());
        ((r9) this.binding).e.setOnClickListener(new i());
        ((r9) this.binding).X.setOnClickListener(new j());
        ((r9) this.binding).F.setOnClickListener(new k());
        ((r9) this.binding).C.setOnTouchListener(new l());
        ((r9) this.binding).f.setOnTouchListener(new m());
        this.a.setItemClickListener(new n());
        ((r9) this.binding).c.setOnEditClickListener(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFastClick(long clickDelay) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h1 < clickDelay) {
            return true;
        }
        this.p1 = System.currentTimeMillis();
        this.h1 = jCurrentTimeMillis;
        return false;
    }

    private boolean isOfflineResExist(TransLanguageData transLanguageData) {
        ohb ohbVarFromCode = ohb.fromCode(transLanguageData.getKeyName());
        if (ohbVarFromCode != null) {
            int iCheckOfflineResource = yhb.checkOfflineResource(ohbVarFromCode.getOfflineLanguageType());
            if (iCheckOfflineResource == 0) {
                showDownloadDialog(String.format(getString(R.string.language_resource_not_download), this.L.getResources().getString(ohbVarFromCode.getLanguageId())));
                return false;
            }
            if (iCheckOfflineResource == 1) {
                return true;
            }
            if (iCheckOfflineResource == 2) {
                showDownloadDialog(getString(R.string.base_resource_not_download));
                return false;
            }
        } else {
            ToastUtils.showShort(getString(R.string.language_resource_not_support) + AiLangUtil.getValue(this.L, transLanguageData.getKeyName()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOfflineStartTooFast(long offlineLastStopTime) {
        if (System.currentTimeMillis() - offlineLastStopTime < 400) {
            return true;
        }
        this.p1 = System.currentTimeMillis();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        this.e = System.currentTimeMillis();
        if (((r9) this.binding).n1.getVisibility() == 0) {
            ((r9) this.binding).n1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$2(MediaPlayer mediaPlayer) {
        this.c.start();
        r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer -------222------");
        if (this.t1 == null) {
            this.t1 = new MediaNewButtonReceiver(this, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$1(ArrayList arrayList, long j2, int i2) {
        return ((kjg) arrayList.get(i2)).getXfTransFreelyMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        r59.d("TransChatFreelyTouchActivity", "playFile-----------------isAsring--- " + isAsring());
        if (isAsring()) {
            return;
        }
        dib.getInstance().stopPcmPlay();
        this.type = this.phoneType;
        AudioPlayerManager.getInstance().playAudioFile(this.d, file, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + com.watchfun.transcommon.R.raw.aaa));
            this.c.prepare();
            r59.d("TransChatFreelyTouchActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.d);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: zig
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$2(mediaPlayer);
                }
            });
            this.c.setOnCompletionListener(new d());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new b()).show();
    }

    private void showDownloadDialog(String text) {
        if (this.k1 == null) {
            this.k1 = new on4(this);
        }
        this.k1.setMessage(text).setLeftButtonText(getString(com.watchfun.transcommon.R.string.cancel)).setRightButtonText(getString(com.watchfun.transcommon.R.string.confirm));
        this.k1.setOnDialogClickListener(new f());
        this.k1.show();
    }

    private void showGptVoice() {
        showRecordingUI();
        r59.d("TransChatFreelyTouchActivity", "showGptVoice-------------------- ");
        AudioPlayerManager.getInstance().stopAudio();
        if (this.type == this.phoneType) {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.fromLanguageData.getIatLanguage(), this.toLanguageData.getIatLanguage(), 86400000L, false, "");
        } else {
            TranslateWebSocketManager.getInstance().startNormalAsrVad(this.toLanguageData.getIatLanguage(), this.fromLanguageData.getIatLanguage(), 86400000L, false, "");
        }
    }

    private void showPermissionReqDialog(String[] permissions2) {
        this.j1 = new on4(this);
        this.j1.setMessage(getString(R.string.permission_download_language)).setLeftButtonText(getString(com.watchfun.transcommon.R.string.cancel)).setRightButtonText(getString(com.watchfun.transcommon.R.string.confirm));
        this.j1.setOnDialogClickListener(new e(permissions2));
        this.j1.show();
    }

    private void showRecordingUI() {
        ((r9) this.binding).n1.setVisibility(0);
        ((r9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_white)).diskCacheStrategy(q74.d).into(((r9) this.binding).Z);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_white)).diskCacheStrategy(q74.d).into(((r9) this.binding).Z);
            }
        }
        ((r9) this.binding).M.setVisibility(8);
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<kjg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: bjg
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransChatFreelyTouchOfflineActivity.lambda$showTextGPTResult$1(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            jjg xfTransFreelyMessage = data.get(asInt).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            this.a.updateMessage(xfTransFreelyMessage, asInt);
            this.b.updateTransResultByMessageTime(j2, text, translateString);
            ((r9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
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
        ((r9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(jjgVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTextOfflineResult(jjg message, long startTimeId) {
        if (TextUtils.isEmpty(message.getResult()) || message.getResult().equals("null")) {
            return;
        }
        jjg jjgVar = new jjg();
        jjgVar.setMessageTime(startTimeId);
        jjgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else {
            jjgVar.setIsGptOrXF(1);
        }
        jjgVar.setType(this.Y);
        jjgVar.setIsLangCode((this.Y == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        jjgVar.setResult(message.getResult());
        jjgVar.setTransResult(message.getTransResult());
        if (!TextUtils.isEmpty(message.getVoicePath())) {
            jjgVar.setVoicePath(message.getVoicePath());
        }
        this.a.addData(jjgVar);
        ((r9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(jjgVar);
        Log.e("yujl", "messageDao.insert(msg); :  messageDao.insert(msg);");
        this.m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopOfflineTrans() {
        this.Q = false;
        hideVoiceView();
        this.X.postDelayed(new a(), 600L);
    }

    private void stopRecognizerAndRecord() {
        MediaNewButtonReceiver mediaNewButtonReceiver = this.t1;
        if (mediaNewButtonReceiver != null) {
            mediaNewButtonReceiver.release();
            this.t1 = null;
        }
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
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((r9) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((r9) this.binding).b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void useOfflineTrans() {
        if (!kxd.getInstance().getBoolean("TRANS_OFFLINE_AUTH_SUCCESS", false)) {
            vdg.showToastShort(getString(R.string.sdk_not_auth));
            return;
        }
        if (!this.H) {
            vdg.showToastShort(getString(R.string.sdk_not_init));
            return;
        }
        this.Q = true;
        this.n1 = "";
        showRecordingUI();
        Handler handler = this.X;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.s1 = true;
        dib.getInstance().recognizeStartRecord();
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
        ((r9) this.binding).e.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((r9) this.binding).m.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((r9) this.binding).F.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        ((r9) this.binding).d.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        this.L = this;
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.b = ((TransFreelyDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
        initReceiver();
        initOffLineTrans();
        this.X = new Handler();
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
        NetworkChangeReceiver networkChangeReceiver = this.o1;
        if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }
        dib.getInstance().stopPcmPlay();
    }

    @Override // com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver.IKeyDownListener
    public void onKeyDown(int keyAction) {
        if (keyAction == 87) {
            if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
                if (TranslateWebSocketManager.getInstance().isAsring()) {
                    handlePresse(false, false);
                    return;
                } else {
                    handlePresse(false, true);
                    return;
                }
            }
            if (dib.getInstance().isRecordStart()) {
                handlePresse(false, false);
                return;
            } else {
                handlePresse(false, true);
                return;
            }
        }
        if (keyAction != 88) {
            return;
        }
        if (eva.isNetworkAvailable(this.L) || !lhb.getInstance().isSupportOfflineTranslation()) {
            if (TranslateWebSocketManager.getInstance().isAsring()) {
                handlePresse(true, false);
                return;
            } else {
                handlePresse(true, true);
                return;
            }
        }
        if (dib.getInstance().isRecordStart()) {
            handlePresse(true, false);
        } else {
            handlePresse(true, true);
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
        if (isFinishing()) {
            stopAsrSocket();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (Build.VERSION.SDK_INT >= 33 || requestCode != 10000) {
            return;
        }
        for (int i2 : grantResults) {
            if (i2 != 0) {
                vdg.showToastShort(this, R.string.file_permission_denied);
                return;
            }
        }
        if (dib.getInstance().getAuthResult() != 0) {
            dib.getInstance().initSDK(this.L);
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
    public r9 getViewBinding() {
        return r9.inflate(getLayoutInflater());
    }

    private boolean isFastClick() {
        return isFastClick(500L);
    }
}
