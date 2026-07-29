package com.platon.offlinesdk.xtts;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.iflytek.aikit.core.AiHelper;
import com.platon.offlinesdk.R;
import com.watchfun.callvideo.base.BaseCallActivity;
import defpackage.bib;
import defpackage.dh3;
import defpackage.f2b;
import defpackage.fl;
import defpackage.ii;
import defpackage.iib;
import defpackage.j9h;
import defpackage.kya;
import defpackage.mbf;
import defpackage.mhb;
import defpackage.mk;
import defpackage.qyb;
import defpackage.rc4;
import defpackage.sf0;
import defpackage.sk;
import defpackage.uzh;
import defpackage.yk;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class XTTSActivity extends AppCompatActivity implements SeekBar.OnSeekBarChangeListener, AdapterView.OnItemSelectedListener {
    public SeekBar C;
    public SeekBar F;
    public SeekBar H;
    public TextView L;
    public TextView M;
    public TextView N;
    public TextView Q;
    public ProgressDialog X;
    public mk Y;
    public String Z;
    public Spinner c;
    public Spinner d;
    public Button e;
    public EditText f;
    public String g1;
    public final String a = "AEELog";
    public String b = iib.m;
    public uzh m = new uzh();
    public int h1 = 1001;
    public sk i1 = new a();
    public Handler j1 = new Handler(new b());

    public class a implements sk {
        public a() {
        }

        @Override // defpackage.sk
        public void onError(int i, int i2, String str, Object obj) {
            if (XTTSActivity.this.X.isShowing()) {
                XTTSActivity.this.X.dismiss();
            }
            XTTSActivity.this.showInfo("能力运行出错，错误码:" + i2 + ",错误信息:" + str);
        }

        @Override // defpackage.sk
        public void onEvent(int i, int i2, List<yk> list, Object obj) {
            if (i2 == ii.AEE_EVENT_END.getValue()) {
                XTTSActivity.this.j1.sendEmptyMessage(XTTSActivity.this.h1);
                return;
            }
            if (i2 == ii.AEE_EVENT_PROGRESS.getValue()) {
                int iBytesToInt = -1;
                int iBytesToInt2 = -1;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    yk ykVar = list.get(i3);
                    if (ykVar.getKey().equals("progress_pos")) {
                        iBytesToInt = f2b.bytesToInt(ykVar.getValue());
                    } else if (ykVar.getKey().equals("progress_len")) {
                        iBytesToInt2 = f2b.bytesToInt(ykVar.getValue());
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("handleID:");
                sb.append(i);
                sb.append("进度:");
                sb.append(iBytesToInt);
                sb.append(rc4.b);
                sb.append(iBytesToInt2);
            }
        }

        @Override // defpackage.sk
        public void onResult(int i, List<yk> list, Object obj) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                byte[] value = list.get(i2).getValue();
                if (value != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onResult:handleID:");
                    sb.append(i);
                    sb.append(j9h.c);
                    sb.append(list.get(i2).getKey());
                    XTTSActivity.this.makeOutPutDir();
                    mhb.writeFile(XTTSActivity.this.getOutFileName(i), value);
                }
            }
        }
    }

    public class b implements Handler.Callback {
        public b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            if (message.what != XTTSActivity.this.h1) {
                return false;
            }
            if (XTTSActivity.this.Y != null) {
                int iEnd = AiHelper.getInst().end(XTTSActivity.this.Y);
                StringBuilder sb = new StringBuilder();
                sb.append("AIKit_End：");
                sb.append(iEnd);
            }
            String str = XTTSActivity.this.Z + File.separator + "OutPut_" + XTTSActivity.this.g1 + ".pcm";
            StringBuilder sb2 = new StringBuilder();
            sb2.append("输出的文件路径为:");
            sb2.append(str);
            XTTSActivity.this.showInfo("合成音频存放路径:" + str);
            sf0.getInstance().setSampleRate(sf0.c.SAMPLE_RATE_16k);
            sf0.getInstance().startPlay(str);
            if (!XTTSActivity.this.X.isShowing()) {
                return false;
            }
            XTTSActivity.this.X.dismiss();
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sf0.getInstance().stopPlay();
            String string = XTTSActivity.this.f.getText().toString();
            if (string == null || "".equals(string)) {
                Toast.makeText(XTTSActivity.this, "未输入要合成的文本", 1).show();
                return;
            }
            try {
                XTTSActivity.this.X.show();
                XTTSActivity.this.g1 = String.valueOf(System.currentTimeMillis());
                XTTSActivity xTTSActivity = XTTSActivity.this;
                if (xTTSActivity.runTTS(xTTSActivity.m, new String(string.getBytes(), dh3.c)) == 1000 || !XTTSActivity.this.X.isShowing()) {
                    return;
                }
                XTTSActivity.this.X.dismiss();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                if (XTTSActivity.this.X.isShowing()) {
                    XTTSActivity.this.X.dismiss();
                }
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            XTTSActivity.this.Q.setText(this.a + "\n");
        }
    }

    private void deleteAllOutPutDir() {
        File file = new File(this.Z);
        if (file.exists() && file.isDirectory() && file.listFiles() != null) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                }
            }
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getOutFileName(int i) {
        return this.Z + File.separator + "OutPut_" + this.g1 + ".pcm";
    }

    private void initDialog() {
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.X = progressDialog;
        progressDialog.setMessage("合成中，请稍后...");
    }

    private void initView() {
        this.c = (Spinner) findViewById(R.id.xtts_sp_vcn);
        this.d = (Spinner) findViewById(R.id.xtts_sp_language);
        this.e = (Button) findViewById(R.id.xtts_btn_start);
        this.f = (EditText) findViewById(R.id.xtts_ed_input);
        this.C = (SeekBar) findViewById(R.id.xtts_sb_pitch);
        this.F = (SeekBar) findViewById(R.id.xtts_sb_speed);
        this.H = (SeekBar) findViewById(R.id.xtts_sb_volume);
        this.L = (TextView) findViewById(R.id.xtts_tv_pitch_txt);
        this.M = (TextView) findViewById(R.id.xtts_tv_speed_txt);
        this.N = (TextView) findViewById(R.id.xtts_tv_volume_txt);
        this.Q = (TextView) findViewById(R.id.xtts_tv_showinfo);
        this.c.setAdapter((SpinnerAdapter) new mbf(this, uzh.getVCN()));
        this.d.setAdapter((SpinnerAdapter) new mbf(this, uzh.getlanguage()));
        this.c.setOnItemSelectedListener(this);
        this.d.setOnItemSelectedListener(this);
        this.e.setOnClickListener(new c());
        this.C.setOnSeekBarChangeListener(this);
        this.F.setOnSeekBarChangeListener(this);
        this.H.setOnSeekBarChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeOutPutDir() {
        File file = new File(this.Z);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInfo(String str) {
        runOnUiThread(new d(str));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_xtts);
        this.Z = bib.a + "xtts" + File.separator + "output";
        AiHelper.getInst().registerListener(this.b, this.i1);
        deleteAllOutPutDir();
        initView();
        initDialog();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AiHelper.getInst().engineUnInit(this.b);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        int id = adapterView.getId();
        if (id == R.id.xtts_sp_vcn) {
            this.m.a = ((qyb) this.c.getAdapter().getItem(i)).b;
            this.d.setSelection(i);
            this.f.setText(uzh.testTxt().get(i));
            return;
        }
        if (id == R.id.xtts_sp_language) {
            this.m.b = Integer.parseInt(((qyb) this.d.getAdapter().getItem(i)).b);
            this.c.setSelection(i);
            this.f.setText(uzh.testTxt().get(i));
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int id = seekBar.getId();
        if (id == R.id.xtts_sb_pitch) {
            this.m.c = i;
            this.L.setText(String.valueOf(i));
        } else if (id == R.id.xtts_sb_speed) {
            this.m.d = i;
            this.M.setText(String.valueOf(i));
        } else if (id == R.id.xtts_sb_volume) {
            this.m.e = i;
            this.N.setText(String.valueOf(i));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        sf0.getInstance().stopPlay();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public int runTTS(uzh uzhVar, String str) {
        showInfo("");
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.param("vcn", "xiaoyuan");
        c0267aBuilder.param(BaseCallActivity.s1, uzhVar.b);
        c0267aBuilder.param("textEncoding", "UTF-8");
        c0267aBuilder.param("pitch", uzhVar.c);
        c0267aBuilder.param("volume", uzhVar.e);
        c0267aBuilder.param("speed", uzhVar.d);
        mk mkVarStart = AiHelper.getInst().start(this.b, c0267aBuilder.build(), null);
        this.Y = mkVarStart;
        if (mkVarStart.getCode() != 0) {
            showInfo("start失败:" + this.Y.getCode());
            this.Y = null;
            return 1002;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("aiHandle.i:");
        sb.append(this.Y.getI());
        sb.append(",");
        sb.append(this.Y.getId());
        com.iflytek.aikit.core.a.C0267a c0267aBuilder2 = com.iflytek.aikit.core.a.builder();
        c0267aBuilder2.payload(fl.get("text").data(str).valid());
        int iWrite = AiHelper.getInst().write(c0267aBuilder2.build(), this.Y);
        if (iWrite == 0) {
            return 1000;
        }
        showInfo("write失败:" + iWrite);
        this.Y = null;
        return 1003;
    }
}
