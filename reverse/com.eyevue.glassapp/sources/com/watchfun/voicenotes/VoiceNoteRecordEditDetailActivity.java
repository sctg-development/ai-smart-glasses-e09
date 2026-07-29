package com.watchfun.voicenotes;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.theme.a;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.voicenotes.VoiceNoteRecordEditDetailActivity;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.CustomSeekBar;
import defpackage.bmh;
import defpackage.e9h;
import defpackage.ol;
import defpackage.r4a;
import defpackage.sb;
import defpackage.x30;
import java.util.Objects;
import pl.droidsonroids.gif.b;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceNoteRecordEditDetailActivity extends BaseActivity<sb> implements MediaNewButtonReceiver.IKeyDownListener {
    public long a;
    public VoiceNotesBean b;
    public b c;
    public VoiceNotesDao d;

    private void findMeeting() {
        VoiceNotesBean voiceNotesBeanFindByMid = this.d.findByMid(this.a);
        this.b = voiceNotesBeanFindByMid;
        if (voiceNotesBeanFindByMid != null) {
            ((sb) this.binding).c.setText(voiceNotesBeanFindByMid.getTitle());
            ((sb) this.binding).b.setText(this.b.getContent());
            if (!TextUtils.isEmpty(this.b.getCreateTime())) {
                ((sb) this.binding).Q.setText(x30.getCollectTime(Long.parseLong(this.b.getCreateTime())));
                ((sb) this.binding).N.setText(x30.secondsToHMS(this.b.getRecordTime()));
            }
        }
        initMediaPlayListener();
    }

    private void initMediaPlayListener() {
        r4a.getInstance().setPlayCallback(new r4a.e() { // from class: pmh
            @Override // r4a.e
            public final void onState(int i) {
                this.a.lambda$initMediaPlayListener$6(i);
            }
        });
        r4a.getInstance().setSeekCallback(new r4a.g() { // from class: qmh
            @Override // r4a.g
            public final void onSeek(int i, float f, boolean z, boolean z2) {
                this.a.lambda$initMediaPlayListener$7(i, f, z, z2);
            }
        });
        CustomSeekBar customSeekBar = ((sb) this.binding).F;
        r4a r4aVar = r4a.getInstance();
        Objects.requireNonNull(r4aVar);
        customSeekBar.setOnProgressChangeListener(new bmh(r4aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMediaPlayListener$6(int i) {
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
    public /* synthetic */ void lambda$initMediaPlayListener$7(int i, float f, boolean z, boolean z2) {
        if (isFinishing()) {
            return;
        }
        ((sb) this.binding).F.setProgress(f);
        ((sb) this.binding).M.setText(x30.secondsToHMS(((long) i) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$1(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        r4a.getInstance().seekTo(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$2(View view) {
        if (x30.isFastClick(300L)) {
            return;
        }
        r4a.getInstance().seekTo(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        if (this.b != null) {
            String string = ((sb) this.binding).b.getText().toString();
            if (!TextUtils.isEmpty(string)) {
                this.b.setContent(string);
            }
            String string2 = ((sb) this.binding).c.getText().toString();
            if (!TextUtils.isEmpty(string2)) {
                this.b.setTitle(string2);
            }
            this.d.updateMeetInfo(this.b);
            ToastUtils.showShort(getString(R.string.save_success));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(boolean z) {
        if (x30.isFastClick(300L)) {
            return;
        }
        if (z) {
            ((sb) this.binding).f.setImageResource(R.drawable.ic_play_stop_v1);
            b bVar = this.c;
            if (bVar != null) {
                bVar.start();
                return;
            }
            return;
        }
        ((sb) this.binding).f.setImageResource(R.drawable.ic_play_start_v1);
        b bVar2 = this.c;
        if (bVar2 != null) {
            bVar2.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$5(View view) {
        r4a.getInstance().playOrPause(new r4a.f() { // from class: omh
            @Override // r4a.f
            public final void onState(boolean z) {
                this.a.lambda$initView$4(z);
            }
        });
    }

    private void refreshInitBtnState() {
        ((sb) this.binding).M.setText(x30.secondsToHMS(0L));
        ((sb) this.binding).F.setProgress(0.0f);
        ((sb) this.binding).f.setImageResource(R.drawable.ic_play_start_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    private void refreshPauseBtnState() {
        ((sb) this.binding).f.setImageResource(R.drawable.ic_play_start_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.stop();
        }
    }

    private void refreshPlayingBtnState() {
        ((sb) this.binding).f.setImageResource(R.drawable.ic_play_stop_v1);
        b bVar = this.c;
        if (bVar != null) {
            bVar.start();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        this.d = VoiceNotesDatabase.getDatabase(this).messageDao();
        this.a = getIntent().getLongExtra("mid", 0L);
        findMeeting();
        try {
            b bVar = new b(getResources(), R.drawable.wave);
            this.c = bVar;
            bVar.stop();
            this.c.seekToFrame(0);
            ((sb) this.binding).H.setImageDrawable(this.c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        m(this);
        ((sb) this.binding).L.setOnClickListener(new View.OnClickListener() { // from class: jmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        T t = this.binding;
        e9h.setupTextWatcher(((sb) t).c, ((sb) t).X);
        ((sb) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: kmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoiceNoteRecordEditDetailActivity.lambda$initView$1(view);
            }
        });
        ((sb) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: lmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoiceNoteRecordEditDetailActivity.lambda$initView$2(view);
            }
        });
        ((sb) this.binding).X.setOnClickListener(new View.OnClickListener() { // from class: mmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
        ((sb) this.binding).f.setOnClickListener(new View.OnClickListener() { // from class: nmh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$5(view);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public sb getViewBinding() {
        return sb.inflate(getLayoutInflater());
    }

    public void m(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            a.setStatusBarDark(this, true, false, false);
        } else {
            a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
        ((sb) this.binding).f.setImageResource(r4a.getInstance().d ? R.drawable.ic_play_stop_v1 : R.drawable.ic_play_start_v1);
        ((sb) this.binding).F.setProgress(r4a.getInstance().getSeekPercent());
        if (!r4a.getInstance().d || (bVar = this.c) == null) {
            return;
        }
        bVar.start();
    }
}
