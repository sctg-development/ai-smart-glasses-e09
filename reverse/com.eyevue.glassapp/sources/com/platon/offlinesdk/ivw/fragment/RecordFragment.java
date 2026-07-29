package com.platon.offlinesdk.ivw.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.platon.offlinesdk.R;
import defpackage.hbd;
import defpackage.j9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.u33;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class RecordFragment extends Fragment {
    public static final int H = 1024;
    public TimerTask C;
    public Timer F;
    public View a;
    public TextView b;
    public TextView c;
    public hbd d;
    public AtomicBoolean e = new AtomicBoolean(false);
    public Handler f = new e();
    public long m = 0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecordFragment.this.d != null) {
                if (RecordFragment.this.e.get()) {
                    RecordFragment.this.d.end();
                } else {
                    RecordFragment.this.d.start();
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecordFragment.this.e.set(true);
            RecordFragment.this.b.setText("停止执行");
            RecordFragment.this.countDownTime();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecordFragment.this.e.set(false);
            RecordFragment.this.b.setText("开始执行");
            if (RecordFragment.this.C != null) {
                RecordFragment.this.C.cancel();
            }
            RecordFragment.this.m = 0L;
            RecordFragment.this.setTimeView();
        }
    }

    public class d extends TimerTask {
        public d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1024;
            RecordFragment.this.f.sendMessage(messageObtain);
            RecordFragment.g(RecordFragment.this);
        }
    }

    public class e extends Handler {
        public e() {
        }

        @Override // android.os.Handler
        public void handleMessage(@kya Message message) {
            if (message.what != 1024) {
                return;
            }
            RecordFragment.this.setTimeView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void countDownTime() {
        Timer timer = this.F;
        if (timer != null) {
            timer.cancel();
            this.F = null;
        }
        TimerTask timerTask = this.C;
        if (timerTask != null) {
            timerTask.cancel();
            this.C = null;
        }
        this.C = new d();
        Timer timer2 = new Timer();
        this.F = timer2;
        timer2.schedule(this.C, 0L, 1000L);
    }

    public static /* synthetic */ long g(RecordFragment recordFragment) {
        long j = recordFragment.m;
        recordFragment.m = 1 + j;
        return j;
    }

    private void initView() {
        this.b = (TextView) this.a.findViewById(R.id.tv_record);
        this.c = (TextView) this.a.findViewById(R.id.tv_time);
        this.b.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeView() {
        long j = this.m;
        int i = (int) (j % 60);
        int i2 = (int) ((j / 60) % 60);
        int i3 = (int) (j / 3600);
        StringBuilder sb = new StringBuilder();
        if (i3 < 10) {
            sb.append(u33.l);
        }
        sb.append(i3);
        sb.append(j9h.c);
        if (i2 < 10) {
            sb.append(u33.l);
        }
        sb.append(i2);
        sb.append(j9h.c);
        if (i < 10) {
            sb.append(u33.l);
        }
        sb.append(i);
        this.c.setText(sb.toString());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        this.a = LayoutInflater.from(getContext()).inflate(R.layout.fragment_record_ivw, viewGroup, false);
        initView();
        return this.a;
    }

    public void setRecordListener(hbd hbdVar) {
        this.d = hbdVar;
    }

    public void startRecord() {
        this.b.post(new b());
    }

    public void stopRecord() {
        this.b.post(new c());
    }
}
