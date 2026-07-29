package com.watchfun.callvideo.activity;

import android.os.SystemClock;
import android.view.View;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import defpackage.qd;
import defpackage.qdh;
import defpackage.uw8;
import defpackage.vdg;
import im.zego.zegoexpress.ZegoExpressEngine;

/* JADX INFO: loaded from: classes5.dex */
public class VideoChatActivity extends BaseCallActivity<qd> {
    public boolean y1 = true;
    public boolean z1 = true;

    private void initCallView() {
        if (this.F.equals("video")) {
            ((qd) this.binding).Q.setVisibility(0);
            ((qd) this.binding).i1.setVisibility(0);
            ((qd) this.binding).L.setVisibility(0);
        } else {
            ((qd) this.binding).Q.setVisibility(8);
            ((qd) this.binding).M.setVisibility(8);
            ((qd) this.binding).i1.setVisibility(8);
            ((qd) this.binding).L.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$2(View view) {
        ZegoExpressEngine zegoExpressEngine = this.M;
        if (zegoExpressEngine != null) {
            boolean z = !this.y1;
            this.y1 = z;
            zegoExpressEngine.useFrontCamera(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$3(View view) {
        ZegoExpressEngine zegoExpressEngine = this.M;
        if (zegoExpressEngine != null) {
            boolean z = !this.L;
            this.L = z;
            zegoExpressEngine.muteMicrophone(z);
        }
        if (this.L) {
            ((qd) this.binding).d.setBackgroundResource(R.drawable.ic_video_mic_un);
        } else {
            ((qd) this.binding).d.setBackgroundResource(R.drawable.ic_video_mic);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$4(View view) {
        ZegoExpressEngine zegoExpressEngine = this.M;
        if (zegoExpressEngine != null) {
            boolean z = !this.H;
            this.H = z;
            zegoExpressEngine.muteSpeaker(z);
        }
        if (this.H) {
            ((qd) this.binding).e.setBackgroundResource(R.drawable.ic_video_sound_un);
        } else {
            ((qd) this.binding).e.setBackgroundResource(R.drawable.ic_video_sound);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setButtonEvent$5(View view) {
        this.z1 = !this.z1;
        qdh.getInstance().enableCamera(this.z1);
        if (this.z1) {
            ((qd) this.binding).M.setBackgroundResource(R.drawable.ic_camera_open);
            ((qd) this.binding).F.setVisibility(8);
        } else {
            ((qd) this.binding).M.setBackgroundResource(R.drawable.ic_camera_close);
            ((qd) this.binding).F.setVisibility(0);
        }
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        ((qd) this.binding).X.setAdapter(this.h1);
        ((qd) this.binding).X.setItemAnimator(null);
        ((qd) this.binding).X.setLayoutManager(this.i1);
        T t = this.binding;
        uw8.bindingRecyclerView(((qd) t).X, ((qd) t).Y);
        setButtonEvent();
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void j() {
        super.j();
        TransLanguageData transLanguageData = this.N;
        if (transLanguageData != null) {
            ((qd) this.binding).b.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
        }
        TransLanguageData transLanguageData2 = this.Q;
        if (transLanguageData2 != null) {
            ((qd) this.binding).f.setText(AiLangUtil.getValue(this, transLanguageData2.getKeyName()));
        }
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void l(boolean z) {
        super.l(z);
        if (z) {
            ((qd) this.binding).g1.setVisibility(8);
        } else {
            ((qd) this.binding).g1.setVisibility(0);
            ((qd) this.binding).g1.setText(getString(com.watchfun.callvideo.R.string.string_poor_network));
        }
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void n(boolean z) {
        super.n(z);
        if (this.F.equals("video")) {
            if (z) {
                ((qd) this.binding).Z.setVisibility(8);
            } else {
                ((qd) this.binding).Z.setVisibility(0);
                vdg.showToastShort(getString(R.string.string_call_other_close_camera_tip));
            }
        }
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void o() {
        super.o();
        qdh.getInstance().enableAudioCaptureDevice(true);
        if (this.F.equals("video")) {
            qdh.getInstance().enableCamera(true);
            qdh.getInstance().startOtherLive(((qd) this.binding).i1);
            qdh qdhVar = qdh.getInstance();
            T t = this.binding;
            qdhVar.startLive(true, ((qd) t).i1, ((qd) t).Q);
            ((qd) this.binding).M.setVisibility(0);
        } else {
            qdh.getInstance().enableCamera(false);
            qdh.getInstance().startOtherLive(null);
        }
        ((qd) this.binding).h1.setVisibility(8);
        ((qd) this.binding).m.setVisibility(0);
        ((qd) this.binding).m.setBase(SystemClock.elapsedRealtime());
        ((qd) this.binding).m.start();
        startAsr();
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            ((qd) this.binding).m.stop();
        }
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void p() {
        super.p();
        qdh.getInstance().enableAudioCaptureDevice(true);
        if (this.F.equals("video")) {
            qdh.getInstance().enableCamera(true);
            qdh qdhVar = qdh.getInstance();
            T t = this.binding;
            qdhVar.startLive(false, ((qd) t).i1, ((qd) t).Q);
        } else {
            qdh.getInstance().enableCamera(false);
            qdh.getInstance().startLive(false, null, null);
        }
        initCallView();
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity
    public void q() {
        super.q();
        this.i1.smoothScrollToPosition(((qd) this.binding).X, null, this.h1.getItemCount());
    }

    public void setButtonEvent() {
        ((qd) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: zdh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$0(view);
            }
        });
        ((qd) this.binding).H.setOnClickListener(new View.OnClickListener() { // from class: aeh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$1(view);
            }
        });
        ((qd) this.binding).L.setOnClickListener(new View.OnClickListener() { // from class: beh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$2(view);
            }
        });
        ((qd) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: ceh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$3(view);
            }
        });
        ((qd) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: deh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$4(view);
            }
        });
        ((qd) this.binding).M.setOnClickListener(new View.OnClickListener() { // from class: eeh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setButtonEvent$5(view);
            }
        });
    }

    @Override // com.watchfun.callvideo.base.BaseCallActivity, com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public qd getViewBinding() {
        return qd.inflate(getLayoutInflater());
    }
}
