package com.watchfun.trans.translation;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.R;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import defpackage.ei5;
import defpackage.ekg;
import defpackage.fw8;
import defpackage.ilg;
import defpackage.j9h;
import defpackage.kd;
import defpackage.khd;
import defpackage.nkg;
import defpackage.pqe;
import defpackage.tkg;
import defpackage.vbd;
import defpackage.vbg;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TransMachineRecordDetailActivity extends BaseActivity<kd> {
    public static final String N = "KEY_ID";
    public ilg C;
    public tkg F;
    public khd H;
    public vbd L;
    public Context M;
    public MediaPlayer a;
    public boolean b = false;
    public boolean c = false;
    public Handler d;
    public Runnable e;
    public TransMachineDatabase f;
    public ekg m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TransMachineRecordDetailActivity.this.b) {
                TransMachineRecordDetailActivity.this.pauseMusic();
            } else {
                TransMachineRecordDetailActivity.this.startMusic();
            }
        }
    }

    public class b implements SeekBar.OnSeekBarChangeListener {
        public b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser) {
                TransMachineRecordDetailActivity.this.a.seekTo(progress);
                int currentPosition = TransMachineRecordDetailActivity.this.a.getCurrentPosition();
                Log.e("MediaPlayer", "当前播放位置: " + currentPosition + "ms");
                ((kd) ((BaseActivity) TransMachineRecordDetailActivity.this).binding).M.setText(vbg.formatLongToTime((long) currentPosition));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            TransMachineRecordDetailActivity.this.c = true;
            ((kd) ((BaseActivity) TransMachineRecordDetailActivity.this).binding).d.setImageResource(R.drawable.ic_play_start);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            TransMachineRecordDetailActivity.this.c = false;
            if (TransMachineRecordDetailActivity.this.b) {
                ((kd) ((BaseActivity) TransMachineRecordDetailActivity.this).binding).d.setImageResource(R.drawable.ic_play_stop);
            } else {
                ((kd) ((BaseActivity) TransMachineRecordDetailActivity.this).binding).d.setImageResource(R.drawable.ic_play_start);
            }
        }
    }

    public class c implements vbd.a {
        public final /* synthetic */ tkg a;

        public c(final tkg val$record) {
            this.a = val$record;
        }

        @Override // vbd.a
        public void cancel() {
            TransMachineRecordDetailActivity.this.L.dismiss();
        }

        @Override // vbd.a
        public void delete() {
            TransMachineRecordDetailActivity.this.m.deleteRecordById(this.a.getId());
            TransMachineRecordDetailActivity.this.finish();
            TransMachineRecordDetailActivity.this.L.dismiss();
        }

        @Override // vbd.a
        public void rename() {
            TransMachineRecordDetailActivity.this.showRenameDialog(this.a);
            TransMachineRecordDetailActivity.this.L.dismiss();
        }

        @Override // vbd.a
        public void shareAudio() {
            String sourceVoicePath = this.a.getSourceVoicePath();
            if (TextUtils.isEmpty(sourceVoicePath)) {
                return;
            }
            File file = new File(sourceVoicePath);
            if (file.exists()) {
                pqe.shareMp3File(TransMachineRecordDetailActivity.this, file);
            }
            TransMachineRecordDetailActivity.this.L.dismiss();
        }

        @Override // vbd.a
        public void shareText() {
            List<nkg> messageList = this.a.getMessageList();
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getName());
            sb.append(System.lineSeparator());
            sb.append(TransMachineRecordDetailActivity.this.M.getResources().getString(R.string.duration));
            sb.append(j9h.c);
            sb.append(vbg.formatLongToTime(this.a.getDuration()));
            sb.append(fw8.c);
            sb.append(TransMachineRecordDetailActivity.this.M.getResources().getString(R.string.time));
            sb.append(vbg.formatLongToDate(this.a.getTime()));
            sb.append(System.lineSeparator());
            for (nkg nkgVar : messageList) {
                sb.append(nkgVar.getResult());
                sb.append(System.lineSeparator());
                sb.append(nkgVar.getTransResult());
                sb.append(System.lineSeparator());
            }
            String string = sb.toString();
            pqe.shareTextFile(TransMachineRecordDetailActivity.this, ei5.getTextPath(TransMachineRecordDetailActivity.this, this.a.getName()), string);
            TransMachineRecordDetailActivity.this.L.dismiss();
        }
    }

    public class d implements khd.b {
        public final /* synthetic */ tkg a;

        public d(final tkg val$record) {
            this.a = val$record;
        }

        @Override // khd.b
        public void onCancel() {
            TransMachineRecordDetailActivity.this.H.dismiss();
        }

        @Override // khd.b
        public void onSure(String name) {
            if (TextUtils.isEmpty(name)) {
                ToastUtils.showShort(TransMachineRecordDetailActivity.this.M.getResources().getString(R.string.title_cannot_be_empty));
            } else {
                String mP3Path = ei5.getMP3Path(TransMachineRecordDetailActivity.this.M, vbg.formatLongToYMDHMSS(this.a.getTime()), name);
                if (ei5.renameFile(mP3Path, this.a)) {
                    TransMachineRecordDetailActivity.this.m.reRecordNameById(this.a.getId(), name, mP3Path);
                    ((kd) ((BaseActivity) TransMachineRecordDetailActivity.this).binding).Q.setText(TransMachineRecordDetailActivity.this.m.getRecordById(this.a.getId()).getName());
                } else {
                    ToastUtils.showShort(TransMachineRecordDetailActivity.this.M.getResources().getString(com.watchfun.transcommon.R.string.reboot_failed));
                }
            }
            TransMachineRecordDetailActivity.this.H.dismiss();
        }
    }

    private void initMediaPlayer(String filePath) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.a = mediaPlayer;
        try {
            mediaPlayer.setDataSource(filePath);
            this.a.prepareAsync();
            this.a.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: alg
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    this.a.lambda$initMediaPlayer$3(mediaPlayer2);
                }
            });
            this.a.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: blg
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    return this.a.lambda$initMediaPlayer$5(mediaPlayer2, i, i2);
                }
            });
            this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: clg
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    this.a.lambda$initMediaPlayer$7(mediaPlayer2);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "初始化播放器失败", 0).show();
        }
    }

    private void initSeekBar() {
        ((kd) this.binding).H.setOnSeekBarChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayer$2() {
        int duration = this.a.getDuration();
        if (duration <= 0) {
            Toast.makeText(this, "无法获取音频时长，请检查文件格式", 0).show();
        } else {
            ((kd) this.binding).L.setText(vbg.formatLongToTime(duration));
            ((kd) this.binding).H.setMax(duration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayer$3(MediaPlayer mediaPlayer) {
        runOnUiThread(new Runnable() { // from class: flg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initMediaPlayer$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayer$4(int i, int i2) {
        Toast.makeText(this, "播放错误：what=" + i + ", extra=" + i2, 1).show();
        this.b = false;
        updatePlayButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initMediaPlayer$5(MediaPlayer mediaPlayer, final int i, final int i2) {
        runOnUiThread(new Runnable() { // from class: elg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initMediaPlayer$4(i, i2);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayer$6() {
        this.b = false;
        this.a.seekTo(0);
        ((kd) this.binding).H.setProgress(0);
        ((kd) this.binding).M.setText(vbg.formatLongToTime(0L));
        ((kd) this.binding).d.setImageResource(R.drawable.ic_play_start);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayer$7(MediaPlayer mediaPlayer) {
        runOnUiThread(new Runnable() { // from class: dlg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initMediaPlayer$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$0(View view) {
        showRecordShareDialog(this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseMusic() {
        if (this.a.isPlaying()) {
            this.a.pause();
            this.b = false;
            updatePlayButton();
            this.d.removeCallbacks(this.e);
        }
    }

    private void setOnClickListener() {
        ((kd) this.binding).d.setOnClickListener(new a());
        ((kd) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: glg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setOnClickListener$0(view);
            }
        });
        ((kd) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: hlg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setOnClickListener$1(view);
            }
        });
    }

    private void showRecordShareDialog(tkg record) {
        if (this.L == null) {
            this.L = new vbd(this, new c(record));
        }
        if (this.L.isShowing()) {
            return;
        }
        this.L.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRenameDialog(tkg record) {
        if (this.H == null) {
            this.H = new khd(this, record, new d(record));
        }
        if (this.H.isShowing()) {
            return;
        }
        this.H.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startMusic() {
        if (this.a.isPlaying()) {
            return;
        }
        if (this.a.getDuration() / 1000 == this.F.getDuration() / 1000) {
            this.a.seekTo(0);
            ((kd) this.binding).H.setProgress(0);
        }
        this.a.start();
        this.b = true;
        updatePlayButton();
        startProgressUpdater();
    }

    private void startProgressUpdater() {
        updateProgress();
    }

    private void updatePlayButton() {
        ((kd) this.binding).d.setImageResource(this.b ? R.drawable.ic_play_stop : R.drawable.ic_play_start);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        if (!this.b || this.c) {
            return;
        }
        int currentPosition = this.a.getCurrentPosition();
        ((kd) this.binding).H.setProgress(currentPosition);
        ((kd) this.binding).M.setText(vbg.formatLongToTime(currentPosition));
        this.d.postDelayed(this.e, 100L);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public kd getViewBinding() {
        return kd.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        long longExtra = getIntent().getLongExtra(N, 0L);
        TransMachineDatabase database = TransMachineDatabase.getDatabase(this);
        this.f = database;
        ekg ekgVarMessageDao = database.messageDao();
        this.m = ekgVarMessageDao;
        tkg recordById = ekgVarMessageDao.getRecordById(longExtra);
        this.F = recordById;
        if (recordById != null) {
            List<nkg> messageList = recordById.getMessageList();
            this.C = new ilg(this);
            ((kd) this.binding).C.setLayoutManager(new LinearLayoutManager(this, 1, false));
            this.C.setData(messageList);
            ((kd) this.binding).C.setAdapter(this.C);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initSeekBar();
        setOnClickListener();
        tkg tkgVar = this.F;
        if (tkgVar != null) {
            ((kd) this.binding).Q.setText(tkgVar.getName());
            ((kd) this.binding).X.setText(vbg.formatLongToTime(this.F.getDuration()));
            ((kd) this.binding).N.setText(vbg.formatLongToDate(this.F.getTime()));
            if (TextUtils.isEmpty(this.F.getSourceVoicePath())) {
                return;
            }
            initMediaPlayer(this.F.getSourceVoicePath());
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.d = new Handler();
        this.e = new Runnable() { // from class: zkg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateProgress();
            }
        };
        this.M = this;
        initData();
        initView();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.d.removeCallbacks(this.e);
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.a.stop();
            }
            this.a.release();
            this.a = null;
        }
    }
}
