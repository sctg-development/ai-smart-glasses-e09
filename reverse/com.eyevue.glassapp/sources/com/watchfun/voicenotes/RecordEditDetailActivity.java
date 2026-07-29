package com.watchfun.voicenotes;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import defpackage.cc;
import defpackage.kya;
import defpackage.ol;
import defpackage.tf0;

/* JADX INFO: loaded from: classes6.dex */
public class RecordEditDetailActivity extends BaseActivity<cc> {
    public VoiceNotesDao C;
    public long a;
    public VoiceNotesBean b;
    public tf0 c;
    public boolean d;
    public pl.droidsonroids.gif.b e;
    public final int f = 104;
    public Handler m = new Handler(new a());

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            if (message.what != 104 || RecordEditDetailActivity.this.c == null) {
                return false;
            }
            long currentPosition = RecordEditDetailActivity.this.c.getCurrentPosition();
            if (currentPosition > RecordEditDetailActivity.this.b.getRecordTime()) {
                currentPosition = RecordEditDetailActivity.this.b.getRecordTime();
            }
            ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).F.setText(AppUtils.secondsToHMS(currentPosition));
            if (RecordEditDetailActivity.this.m == null) {
                return false;
            }
            RecordEditDetailActivity.this.m.sendEmptyMessageDelayed(104, 1000L);
            return false;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordEditDetailActivity.this.finish();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecordEditDetailActivity.this.b != null) {
                String string = ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).b.getText().toString();
                if (!TextUtils.isEmpty(string)) {
                    RecordEditDetailActivity.this.b.setContent(string);
                }
                String string2 = ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).c.getText().toString();
                if (!TextUtils.isEmpty(string2)) {
                    RecordEditDetailActivity.this.b.setTitle(string2);
                }
                RecordEditDetailActivity.this.C.updateMeetInfo(RecordEditDetailActivity.this.b);
                ToastUtils.showShort(RecordEditDetailActivity.this.getString(com.watchfun.transcommon.R.string.save_success));
            }
            RecordEditDetailActivity.this.finish();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecordEditDetailActivity.this.d) {
                RecordEditDetailActivity.this.d = false;
                if (RecordEditDetailActivity.this.c != null) {
                    RecordEditDetailActivity.this.c.pausePlay();
                }
                ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).d.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
                pl.droidsonroids.gif.b bVar = RecordEditDetailActivity.this.e;
                if (bVar != null) {
                    bVar.stop();
                }
                if (RecordEditDetailActivity.this.m != null) {
                    RecordEditDetailActivity.this.m.removeMessages(104);
                    return;
                }
                return;
            }
            RecordEditDetailActivity.this.d = true;
            if (RecordEditDetailActivity.this.c != null) {
                RecordEditDetailActivity.this.c.startPlay(RecordEditDetailActivity.this.b.getRecordPath());
            }
            ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).d.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_stop);
            pl.droidsonroids.gif.b bVar2 = RecordEditDetailActivity.this.e;
            if (bVar2 != null) {
                bVar2.start();
            }
            if (RecordEditDetailActivity.this.m != null) {
                RecordEditDetailActivity.this.m.sendEmptyMessageDelayed(104, 1000L);
            }
        }
    }

    public class e implements tf0.b {
        public e() {
        }

        @Override // tf0.b
        public void onPlaybackCompletion() {
            RecordEditDetailActivity.this.d = false;
            ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).F.setText(AppUtils.secondsToHMS(0L));
            ((cc) ((BaseActivity) RecordEditDetailActivity.this).binding).d.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
            pl.droidsonroids.gif.b bVar = RecordEditDetailActivity.this.e;
            if (bVar != null) {
                bVar.stop();
            }
            if (RecordEditDetailActivity.this.m != null) {
                RecordEditDetailActivity.this.m.removeMessages(104);
            }
        }
    }

    private void findMeeting() {
        VoiceNotesBean voiceNotesBeanFindByMid = this.C.findByMid(this.a);
        this.b = voiceNotesBeanFindByMid;
        if (voiceNotesBeanFindByMid != null) {
            ((cc) this.binding).c.setText(voiceNotesBeanFindByMid.getTitle());
            ((cc) this.binding).b.setText(this.b.getContent());
            if (!TextUtils.isEmpty(this.b.getCreateTime())) {
                ((cc) this.binding).L.setText(AppUtils.getCollectTime(Long.parseLong(this.b.getCreateTime())));
                ((cc) this.binding).H.setText(AppUtils.secondsToHMS(this.b.getRecordTime()));
            }
            tf0 tf0Var = new tf0();
            this.c = tf0Var;
            tf0Var.setOnPlaybackCompletionListener(new e());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        this.C = VoiceNotesDatabase.getDatabase(this).messageDao();
        this.a = getIntent().getLongExtra("mid", 0L);
        findMeeting();
        try {
            pl.droidsonroids.gif.b bVar = new pl.droidsonroids.gif.b(getResources(), com.watchfun.transcommon.R.drawable.wave);
            this.e = bVar;
            bVar.stop();
            this.e.seekToFrame(0);
            ((cc) this.binding).m.setImageDrawable(this.e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        r(this);
        ((cc) this.binding).C.setOnClickListener(new b());
        T t = this.binding;
        AppUtils.setupTextWatcher(((cc) t).c, ((cc) t).M, false, com.watchfun.transcommon.R.color.text_important_color, com.watchfun.transcommon.R.drawable.shape_add_device_bg, com.watchfun.transcommon.R.color.base_purple, com.watchfun.transcommon.R.drawable.shape_un_add_device_bg);
        ((cc) this.binding).M.setOnClickListener(new c());
        ((cc) this.binding).d.setOnClickListener(new d());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.m.removeMessages(104);
            this.m = null;
        }
        tf0 tf0Var = this.c;
        if (tf0Var != null) {
            tf0Var.stopPlay();
            this.c.release();
            this.c = null;
        }
        pl.droidsonroids.gif.b bVar = this.e;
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
        ((cc) this.binding).d.setImageResource(com.watchfun.transcommon.R.drawable.ic_play_start);
        pl.droidsonroids.gif.b bVar = this.e;
        if (bVar != null) {
            bVar.stop();
        }
        Handler handler = this.m;
        if (handler != null) {
            handler.removeMessages(104);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public cc getViewBinding() {
        return cc.inflate(getLayoutInflater());
    }

    public void r(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }
}
