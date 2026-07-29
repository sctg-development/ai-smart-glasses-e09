package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.voicenotes.VoiceNoteRecordDetailActivity;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.CustomSeekBar;
import defpackage.bmh;
import defpackage.hl;
import defpackage.kbb;
import defpackage.ol;
import defpackage.p84;
import defpackage.r4a;
import defpackage.rb;
import defpackage.t7b;
import defpackage.v6e;
import defpackage.vc0;
import defpackage.vgb;
import defpackage.wi5;
import defpackage.x30;
import defpackage.yu;
import io.reactivex.Observable;
import java.io.File;
import java.util.Objects;
import pl.droidsonroids.gif.b;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceNoteRecordDetailActivity extends BaseActivity<rb> implements MediaNewButtonReceiver.IKeyDownListener {
    public long a;
    public VoiceNotesBean b;
    public b c;
    public VoiceNotesDao d;
    public hl e;

    public class a implements vgb<File> {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
        }

        @Override // defpackage.vgb
        public void onNext(File file) {
            if (file != null) {
                try {
                    if (file.exists()) {
                        Uri uriForFile = FileProvider.getUriForFile(this.a, this.a.getPackageName() + ".fileProvider", file);
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("audio/*");
                        intent.putExtra("android.intent.extra.STREAM", uriForFile);
                        intent.addFlags(1);
                        this.a.startActivity(Intent.createChooser(intent, ""));
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            Toast.makeText(this.a, "audio is not exist", 0).show();
        }
    }

    private void dismissAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: ylh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAudioFormatLoading$13();
            }
        });
    }

    private void findMeeting() {
        VoiceNotesBean voiceNotesBeanFindByMid = this.d.findByMid(this.a);
        this.b = voiceNotesBeanFindByMid;
        if (voiceNotesBeanFindByMid != null) {
            if (voiceNotesBeanFindByMid.getRecordPath() != null) {
                String recordPath = this.b.getRecordPath();
                if (recordPath.endsWith(".pcm")) {
                    showAudioFormatLoading();
                    final String strReplace = recordPath.replace(".pcm", ".mp3");
                    vc0.pcm2mp3(recordPath, strReplace, new vc0.b() { // from class: cmh
                        @Override // vc0.b
                        public final void onAudioConverted(boolean z) {
                            this.a.lambda$findMeeting$9(strReplace, z);
                        }
                    });
                } else {
                    r4a.getInstance().initMediaPayer(recordPath, 1.0f, this, this);
                }
            }
            ((rb) this.binding).c.setText(this.b.getTitle());
            ((rb) this.binding).b.setText(TextUtils.isEmpty(this.b.language) ? getString(R.string.language_chinese) : this.b.language);
            if (TextUtils.isEmpty(this.b.getContent())) {
                ((rb) this.binding).L.setVisibility(8);
                ((rb) this.binding).F.setVisibility(8);
                ((rb) this.binding).Q.setText("");
            } else {
                ((rb) this.binding).L.setVisibility(0);
                ((rb) this.binding).F.setVisibility(0);
                ((rb) this.binding).Q.setText(this.b.getContent());
            }
            if (TextUtils.isEmpty(this.b.getCreateTime())) {
                return;
            }
            ((rb) this.binding).Z.setText(x30.getCollectTime(Long.parseLong(this.b.getCreateTime())));
            ((rb) this.binding).X.setText(x30.secondsToHMS(0L));
            ((rb) this.binding).Y.setText(x30.secondsToHMS(this.b.getRecordTime()));
        }
    }

    private void initMediaPlayListener() {
        r4a.getInstance().setPlayCallback(new r4a.e() { // from class: ulh
            @Override // r4a.e
            public final void onState(int i) {
                this.a.lambda$initMediaPlayListener$10(i);
            }
        });
        r4a.getInstance().setSeekCallback(new r4a.g() { // from class: amh
            @Override // r4a.g
            public final void onSeek(int i, float f, boolean z, boolean z2) {
                this.a.lambda$initMediaPlayListener$11(i, f, z, z2);
            }
        });
        CustomSeekBar customSeekBar = ((rb) this.binding).M;
        r4a r4aVar = r4a.getInstance();
        Objects.requireNonNull(r4aVar);
        customSeekBar.setOnProgressChangeListener(new bmh(r4aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAudioFormatLoading$13() {
        hl hlVar = this.e;
        if (hlVar == null || !hlVar.isShowing()) {
            return;
        }
        this.e.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$findMeeting$9(String str, boolean z) {
        if (z) {
            r4a.getInstance().initMediaPayer(str, 1.0f, this, this);
            this.b.setRecordPath(str);
            this.d.updateMeetInfo(this.b);
        }
        dismissAudioFormatLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayListener$10(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    refreshPauseBtnState();
                    return;
                } else if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            refreshPlayingBtnState();
            return;
        }
        refreshInitBtnState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayListener$11(int i, float f, boolean z, boolean z2) {
        if (isFinishing()) {
            return;
        }
        ((rb) this.binding).M.setProgress(f);
        ((rb) this.binding).X.setText(x30.secondsToHMS(((long) i) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        shareAudio(this.b.getTitle(), this.b.getRecordPath(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$3(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        r4a.getInstance().seekTo(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$4(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        r4a.getInstance().seekTo(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$5(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$6(View view) {
        Intent intent = new Intent(this, (Class<?>) VoiceNoteRecordEditDetailActivity.class);
        intent.putExtra("mid", this.a);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$7(boolean z) {
        if (z) {
            ((rb) this.binding).m.setImageResource(R.drawable.ic_play_stop_v1);
            b bVar = this.c;
            if (bVar != null) {
                bVar.start();
                return;
            }
            return;
        }
        ((rb) this.binding).m.setImageResource(R.drawable.ic_play_start_v1);
        b bVar2 = this.c;
        if (bVar2 != null) {
            bVar2.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$8(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        r4a.getInstance().playOrPause(new r4a.f() { // from class: dmh
            @Override // r4a.f
            public final void onState(boolean z) {
                this.a.lambda$initView$7(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$shareAudio$0(Context context) {
        Toast.makeText(context, "audio is not exist", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$shareAudio$1(String str, final Context context, String str2, t7b t7bVar) throws Exception {
        File file = new File(str);
        if (!file.exists()) {
            runOnUiThread(new Runnable() { // from class: zlh
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceNoteRecordDetailActivity.lambda$shareAudio$0(context);
                }
            });
        } else {
            t7bVar.onNext(wi5.copyShareFileToCache(str2, file));
            t7bVar.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAudioFormatLoading$12() {
        if (this.e == null) {
            this.e = new hl(this);
        }
        if (this.e.isShowing()) {
            return;
        }
        this.e.show();
    }

    private void refreshInitBtnState() {
        ((rb) this.binding).X.setText(x30.secondsToHMS(0L));
        ((rb) this.binding).M.setProgress(0.0f);
        ((rb) this.binding).m.setImageResource(R.drawable.ic_play_start_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    private void refreshPauseBtnState() {
        ((rb) this.binding).m.setImageResource(R.drawable.ic_play_start_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    private void refreshPlayingBtnState() {
        ((rb) this.binding).m.setImageResource(R.drawable.ic_play_stop_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.start();
        }
    }

    private void shareAudio(final String str, final String str2, final Context context) {
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Observable.create(new kbb() { // from class: xlh
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                this.a.lambda$shareAudio$1(str2, context, str, t7bVar);
            }
        }).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a(context));
    }

    private void showAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: wlh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAudioFormatLoading$12();
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        this.d = VoiceNotesDatabase.getDatabase(this).messageDao();
        this.a = getIntent().getLongExtra("mid", 0L);
        try {
            b bVar = new b(getResources(), R.drawable.wave);
            this.c = bVar;
            bVar.stop();
            this.c.seekToFrame(0);
            ((rb) this.binding).N.setImageDrawable(this.c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        s(this);
        ((rb) this.binding).C.setOnClickListener(new View.OnClickListener() { // from class: emh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        ((rb) this.binding).f.setOnClickListener(new View.OnClickListener() { // from class: fmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoiceNoteRecordDetailActivity.lambda$initView$3(view);
            }
        });
        ((rb) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: gmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoiceNoteRecordDetailActivity.lambda$initView$4(view);
            }
        });
        ((rb) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: hmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$5(view);
            }
        });
        ((rb) this.binding).F.setOnClickListener(new View.OnClickListener() { // from class: imh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$6(view);
            }
        });
        ((rb) this.binding).m.setOnClickListener(new View.OnClickListener() { // from class: vlh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$8(view);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r4a.getInstance().release();
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    @Override // com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver.IKeyDownListener
    public void onKeyDown(int i) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        b bVar;
        super.onResume();
        ((rb) this.binding).m.setImageResource(r4a.getInstance().d ? R.drawable.ic_play_stop_v1 : R.drawable.ic_play_start_v1);
        ((rb) this.binding).M.setProgress(r4a.getInstance().getSeekPercent());
        if (r4a.getInstance().d && (bVar = this.c) != null) {
            bVar.start();
        }
        findMeeting();
        initMediaPlayListener();
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public rb getViewBinding() {
        return rb.inflate(getLayoutInflater());
    }

    public void s(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }
}
