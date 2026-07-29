package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.media.audiofx.Visualizer;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import defpackage.ac;
import defpackage.kxd;
import defpackage.kya;
import defpackage.ol;
import defpackage.tf0;

/* JADX INFO: loaded from: classes6.dex */
public class RecordDetailActivity extends BaseActivity<ac> {
    public VoiceNotesDao H;
    public long a;
    public VoiceNotesBean b;
    public tf0 c;
    public boolean d;
    public pl.droidsonroids.gif.b m;
    public Visualizer e = null;
    public float f = 0.0f;
    public final int C = 104;
    public Handler F = new Handler(new a());

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            if (message.what != 104 || RecordDetailActivity.this.c == null) {
                return false;
            }
            long currentPosition = RecordDetailActivity.this.c.getCurrentPosition();
            if (currentPosition > RecordDetailActivity.this.b.getRecordTime()) {
                currentPosition = RecordDetailActivity.this.b.getRecordTime();
            }
            ((ac) ((BaseActivity) RecordDetailActivity.this).binding).L.setText(AppUtils.secondsToHMS(currentPosition));
            if (RecordDetailActivity.this.F == null) {
                return false;
            }
            RecordDetailActivity.this.F.sendEmptyMessageDelayed(104, 1000L);
            return false;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordDetailActivity.this.finish();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(RecordDetailActivity.this, (Class<?>) RecordEditDetailActivity.class);
            intent.putExtra("mid", RecordDetailActivity.this.a);
            RecordDetailActivity.this.startActivity(intent);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecordDetailActivity.this.d) {
                RecordDetailActivity.this.d = false;
                if (RecordDetailActivity.this.c != null) {
                    RecordDetailActivity.this.c.pausePlay();
                }
                ((ac) ((BaseActivity) RecordDetailActivity.this).binding).e.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
                pl.droidsonroids.gif.b bVar = RecordDetailActivity.this.m;
                if (bVar != null) {
                    bVar.stop();
                }
                if (RecordDetailActivity.this.F != null) {
                    RecordDetailActivity.this.F.removeMessages(104);
                    return;
                }
                return;
            }
            RecordDetailActivity.this.d = true;
            if (RecordDetailActivity.this.c != null) {
                RecordDetailActivity.this.c.startPlay(RecordDetailActivity.this.b.getRecordPath());
            }
            ((ac) ((BaseActivity) RecordDetailActivity.this).binding).e.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_stop);
            pl.droidsonroids.gif.b bVar2 = RecordDetailActivity.this.m;
            if (bVar2 != null) {
                bVar2.start();
            }
            if (RecordDetailActivity.this.F != null) {
                RecordDetailActivity.this.F.sendEmptyMessageDelayed(104, 1000L);
            }
        }
    }

    public class e implements tf0.b {
        public e() {
        }

        @Override // tf0.b
        public void onPlaybackCompletion() {
            RecordDetailActivity.this.d = false;
            ((ac) ((BaseActivity) RecordDetailActivity.this).binding).L.setText(AppUtils.secondsToHMS(0L));
            ((ac) ((BaseActivity) RecordDetailActivity.this).binding).e.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
            pl.droidsonroids.gif.b bVar = RecordDetailActivity.this.m;
            if (bVar != null) {
                bVar.stop();
            }
            if (RecordDetailActivity.this.F != null) {
                RecordDetailActivity.this.F.removeMessages(104);
            }
        }
    }

    private void findMeeting() {
        VoiceNotesBean voiceNotesBeanFindByMid = this.H.findByMid(this.a);
        this.b = voiceNotesBeanFindByMid;
        if (voiceNotesBeanFindByMid != null) {
            ((ac) this.binding).c.setText(voiceNotesBeanFindByMid.getTitle());
            ((ac) this.binding).b.setText(TextUtils.isEmpty(this.b.language) ? getString(com.watchfun.transcommon.R.string.language_chinese) : this.b.language);
            ((ac) this.binding).H.setText(this.b.getContent());
            if (!TextUtils.isEmpty(this.b.getCreateTime())) {
                ((ac) this.binding).N.setText(AppUtils.getCollectTime(Long.parseLong(this.b.getCreateTime())));
                ((ac) this.binding).L.setText(AppUtils.secondsToHMS(0L));
                ((ac) this.binding).M.setText(AppUtils.secondsToHMS(this.b.getRecordTime()));
            }
            if (this.c == null) {
                tf0 tf0Var = new tf0();
                this.c = tf0Var;
                tf0Var.setOnPlaybackCompletionListener(new e());
            }
        }
    }

    private void setStartBarUtil() {
        com.watchfun.theme.a.setStatusBarDark(this, kxd.getInstance().getBoolean("THEME_DARK", false), true, false);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        this.H = VoiceNotesDatabase.getDatabase(this).messageDao();
        this.a = getIntent().getLongExtra("mid", 0L);
        try {
            pl.droidsonroids.gif.b bVar = new pl.droidsonroids.gif.b(getResources(), com.watchfun.transcommon.R.drawable.wave);
            this.m = bVar;
            bVar.stop();
            this.m.seekToFrame(0);
            ((ac) this.binding).F.setImageDrawable(this.m);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        p(this);
        ((ac) this.binding).d.setOnClickListener(new b());
        ((ac) this.binding).f.setOnClickListener(new c());
        ((ac) this.binding).e.setOnClickListener(new d());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ac getViewBinding() {
        return ac.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.F;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.F.removeMessages(104);
            this.F = null;
        }
        tf0 tf0Var = this.c;
        if (tf0Var != null) {
            tf0Var.stopPlay();
            this.c.release();
            this.c = null;
        }
        pl.droidsonroids.gif.b bVar = this.m;
        if (bVar != null) {
            bVar.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        tf0 tf0Var = this.c;
        if (tf0Var == null || !tf0Var.isPlaying()) {
            return;
        }
        this.d = false;
        this.c.pausePlay();
        ((ac) this.binding).e.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
        pl.droidsonroids.gif.b bVar = this.m;
        if (bVar != null) {
            bVar.stop();
        }
        Handler handler = this.F;
        if (handler != null) {
            handler.removeMessages(104);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        findMeeting();
    }

    public void p(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }
}
