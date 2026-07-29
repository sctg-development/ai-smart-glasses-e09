package com.platon.offlinesdk.ivw;

import android.app.Activity;
import android.content.Context;
import android.media.AudioRecord;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.google.android.material.tabs.TabLayout;
import com.hjq.permissions.OnPermission;
import com.hjq.permissions.XXPermissions;
import com.iflytek.aikit.core.AiHelper;
import com.platon.offlinesdk.R;
import com.platon.offlinesdk.ivw.adapter.MyViewPager;
import com.platon.offlinesdk.ivw.fragment.LocalAudioFragment;
import com.platon.offlinesdk.ivw.fragment.RecordFragment;
import defpackage.al;
import defpackage.bib;
import defpackage.gj;
import defpackage.hbd;
import defpackage.j9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mhb;
import defpackage.mk;
import defpackage.sk;
import defpackage.ti5;
import defpackage.y42;
import defpackage.y6c;
import defpackage.yk;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class IVWActivity extends AppCompatActivity {
    public static final String k1 = "e867a88f2";
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 3;
    public static final int o1 = 4;
    public static final String[] p1 = {"上传音频", "录音"};
    public TextView C;
    public LocalAudioFragment F;
    public RecordFragment H;
    public NestedScrollView L;
    public String M;
    public String Y;
    public mk Z;
    public EditText d;
    public TabLayout e;
    public MyViewPager f;
    public Handler g1;
    public TextView m;
    public final String a = "AEELog";
    public AtomicBoolean b = new AtomicBoolean(true);
    public AtomicBoolean c = new AtomicBoolean(false);
    public AudioRecord N = null;
    public final int Q = 1280;
    public AtomicBoolean X = new AtomicBoolean(false);
    public Thread h1 = new Thread(new a());
    public sk i1 = new b();
    public List<Fragment> j1 = new ArrayList();

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.platon.offlinesdk.ivw.IVWActivity$a$a, reason: collision with other inner class name */
        public class HandlerC0273a extends Handler {

            /* JADX INFO: renamed from: com.platon.offlinesdk.ivw.IVWActivity$a$a$a, reason: collision with other inner class name */
            public class RunnableC0274a implements Runnable {
                public final /* synthetic */ int a;

                public RunnableC0274a(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    IVWActivity.this.C.setText("当前分贝:" + Math.abs(this.a));
                }
            }

            /* JADX INFO: renamed from: com.platon.offlinesdk.ivw.IVWActivity$a$a$b */
            public class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    IVWActivity.this.C.setText("当前分贝: ");
                }
            }

            public HandlerC0273a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(@kya Message message) {
                al alVar;
                super.handleMessage(message);
                int i = message.what;
                if (i == 1) {
                    if (IVWActivity.this.start() == 0) {
                        int i2 = message.arg1;
                        if (i2 == 2) {
                            IVWActivity.this.createAudioRecord();
                            IVWActivity.this.X.set(true);
                            IVWActivity.this.H.startRecord();
                            IVWActivity.this.N.startRecording();
                        }
                        IVWActivity.this.g1.removeCallbacksAndMessages(null);
                        Message message2 = new Message();
                        message2.what = i2;
                        message2.obj = al.BEGIN;
                        IVWActivity.this.g1.sendMessage(message2);
                        return;
                    }
                    return;
                }
                int i3 = 0;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        IVWActivity.this.end();
                        return;
                    }
                    try {
                        byte[] stream = mhb.readStream(IVWActivity.this.M);
                        int length = stream.length;
                        while (length > 0) {
                            int i4 = 320;
                            if (length <= 320) {
                                i4 = length;
                            }
                            length -= i4;
                            int i5 = i3 * 320;
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(stream, i5, i4 + i5);
                            if (i3 == 0) {
                                alVar = al.BEGIN;
                            } else {
                                alVar = length == 0 ? al.END : al.CONTINUE;
                            }
                            IVWActivity.this.write(bArrCopyOfRange, alVar);
                            i3++;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    IVWActivity.this.g1.sendEmptyMessage(4);
                    return;
                }
                al alVar2 = (al) message.obj;
                byte[] bArr = new byte[1280];
                int i6 = IVWActivity.this.N.read(bArr, 0, 1280);
                IVWActivity.this.runOnUiThread(new RunnableC0274a(IVWActivity.this.calculateVolume(bArr)));
                if (-3 != i6) {
                    IVWActivity.this.write(bArr, alVar2);
                }
                if (al.END != alVar2) {
                    if (IVWActivity.this.X.get()) {
                        Message message3 = new Message();
                        message3.what = 2;
                        message3.obj = al.CONTINUE;
                        IVWActivity.this.g1.sendMessage(message3);
                        return;
                    }
                    return;
                }
                if (IVWActivity.this.H == null || IVWActivity.this.N == null) {
                    return;
                }
                IVWActivity.this.H.stopRecord();
                IVWActivity.this.N.stop();
                IVWActivity.this.X.set(false);
                IVWActivity.this.C.postDelayed(new b(), 200L);
                IVWActivity.this.g1.sendEmptyMessage(4);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            IVWActivity.this.g1 = new HandlerC0273a(Looper.myLooper());
            Looper.loop();
        }
    }

    public class b implements sk {
        public b() {
        }

        @Override // defpackage.sk
        public void onError(int i, int i2, String str, Object obj) {
            IVWActivity.this.showInfo("错误通知，能力执行终止,Ability " + i + " ERROR::" + str + ",err code:" + i2);
        }

        @Override // defpackage.sk
        public void onEvent(int i, int i2, List<yk> list, Object obj) {
            Log.i("AEELog", "onEvent:" + i + ",event:" + i2);
        }

        @Override // defpackage.sk
        public void onResult(int i, List<yk> list, Object obj) {
            if (list == null || list.size() <= 0) {
                return;
            }
            Log.i("AEELog", "onResult:handleID:" + i + j9h.c + list.size() + ",usrContext:" + obj);
            for (int i2 = 0; i2 < list.size(); i2++) {
                StringBuilder sb = new StringBuilder();
                sb.append("onResult:handleID:");
                sb.append(i);
                sb.append(j9h.c);
                sb.append(list.get(i2).getKey());
                String key = list.get(i2).getKey();
                String str = new String(list.get(i2).getValue());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("key=");
                sb2.append(key);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("value=");
                sb3.append(str);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("status=");
                sb4.append(list.get(i2).getStatus());
                if (key.equals("func_wake_up") || key.equals("func_pre_wakeup")) {
                    IVWActivity.this.showInfo(key + ": \n " + str);
                }
            }
        }
    }

    public class c implements OnPermission {
        public c() {
        }

        public void hasPermission(List<String> list, boolean z) {
            StringBuilder sb = new StringBuilder();
            sb.append("SDK获取系统权限成功:");
            sb.append(z);
            for (int i = 0; i < list.size(); i++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("获取到的权限有：");
                sb2.append(list.get(i));
            }
            if (z) {
                IVWActivity.this.c.set(false);
                Message message = new Message();
                message.what = 1;
                message.arg1 = 2;
                IVWActivity.this.g1.sendMessage(message);
            }
        }

        public void noPermission(List<String> list, boolean z) {
            if (!z) {
                IVWActivity.this.showInfo("SDK获取录音权限失败，请手动赋予录音权限。");
                Log.e("AEELog", "onDenied:权限获取失败");
            } else {
                Log.e("AEELog", "onDenied:被永久拒绝授权，请手动授予权限");
                IVWActivity.this.showInfo("SDK获取录音权限失败，请手动赋予录音权限。");
                XXPermissions.startPermissionActivity((Context) IVWActivity.this, list);
            }
        }
    }

    public class d implements y42 {
        public d() {
        }

        @Override // defpackage.y42
        public void codingMsg(String str) {
            IVWActivity.this.showInfo(str);
        }

        @Override // defpackage.y42
        public void start(String str) {
            if (!IVWActivity.this.b.get()) {
                IVWActivity.this.showInfo("等待结果中,请稍等.");
                return;
            }
            IVWActivity.this.M = str;
            Message message = new Message();
            message.what = 1;
            message.arg1 = 3;
            IVWActivity.this.g1.sendMessage(message);
        }
    }

    public class e implements hbd {
        public e() {
        }

        @Override // defpackage.hbd
        public void end() {
            Log.e("AEELog", "stop recording");
            Message message = new Message();
            message.what = 2;
            message.obj = al.END;
            IVWActivity.this.g1.sendMessage(message);
        }

        @Override // defpackage.hbd
        public void start() {
            Log.e("AEELog", "start recording");
            IVWActivity.this.getPermission();
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ String a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: com.platon.offlinesdk.ivw.IVWActivity$f$a$a, reason: collision with other inner class name */
            public class RunnableC0275a implements Runnable {
                public RunnableC0275a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    IVWActivity.this.L.fullScroll(130);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IVWActivity.this.m.append("\r\n");
                IVWActivity.this.m.append(f.this.a);
                IVWActivity.this.L.post(new RunnableC0275a());
            }
        }

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IVWActivity.this.m.post(new a());
        }
    }

    public static class g extends FragmentPagerAdapter {
        public List<Fragment> a;

        public g(@kya FragmentManager fragmentManager) {
            super(fragmentManager);
            this.a = new ArrayList();
        }

        @Override // defpackage.lub
        public int getCount() {
            return this.a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @kya
        public Fragment getItem(int i) {
            return this.a.get(i);
        }

        @Override // defpackage.lub
        @l1b
        public CharSequence getPageTitle(int i) {
            return IVWActivity.p1[i];
        }

        public void setFragments(List<Fragment> list) {
            this.a.clear();
            this.a.addAll(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int calculateVolume(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i = 0; i < bArr.length; i += 2) {
            int i2 = (bArr[i] & 255) + ((bArr[i + 1] & 255) << 8);
            if (i2 >= 32768) {
                i2 = 65535 - i2;
            }
            dAbs += (double) Math.abs(i2);
        }
        return (int) (Math.log10(((dAbs / ((double) bArr.length)) / 2.0d) + 1.0d) * 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createAudioRecord() {
        if (!this.X.get() && this.N == null) {
            this.N = new AudioRecord(1, 16000, 16, 2, 1280);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void end() {
        if (this.b.get()) {
            return;
        }
        int iEnd = AiHelper.getInst().end(this.Z);
        if (iEnd != 0) {
            this.b.set(false);
            showInfo("唤醒完成，end： " + iEnd);
            return;
        }
        this.b.set(true);
        this.Z = null;
        showInfo("唤醒完成，end： " + iEnd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPermission() {
        XXPermissions.with((Activity) this).permission(y6c.G).request(new c());
    }

    private void initFragment() {
        LocalAudioFragment localAudioFragment = new LocalAudioFragment();
        this.F = localAudioFragment;
        localAudioFragment.setCodingListener(new d());
        RecordFragment recordFragment = new RecordFragment();
        this.H = recordFragment;
        recordFragment.setRecordListener(new e());
        this.j1.clear();
        this.j1.add(this.F);
        this.j1.add(this.H);
    }

    private void initTab() {
        initFragment();
        g gVar = new g(getSupportFragmentManager());
        gVar.setFragments(this.j1);
        gVar.notifyDataSetChanged();
        this.e.setupWithViewPager(this.f);
        this.f.setAdapter(gVar);
    }

    private void initView() {
        this.m = (TextView) findViewById(R.id.ivw_tv_content);
        this.C = (TextView) findViewById(R.id.ivw_tv_db);
        this.e = (TabLayout) findViewById(R.id.ivw_tl_layout);
        this.f = (MyViewPager) findViewById(R.id.ivw_vp_pager);
        this.L = (NestedScrollView) findViewById(R.id.ivw_nsv_scroll);
        this.d = (EditText) findViewById(R.id.ivw_et_keyword);
        initTab();
    }

    private boolean keyword2File() {
        try {
            File file = new File(this.Y + "/keyword.txt");
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(this.Y + "/keyword.bin");
            if (file2.exists()) {
                file2.delete();
            }
            String string = this.d.getText().toString();
            if (string.isEmpty()) {
                string = "你好小迪";
            }
            String[] strArrSplit = string.replace("，", ",").split(",");
            if (!file.exists()) {
                file.createNewFile();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
            for (String str : strArrSplit) {
                bufferedWriter.write(str);
                bufferedWriter.write(";");
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInfo(String str) {
        runOnUiThread(new f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int start() {
        if (!keyword2File()) {
            showInfo("唤醒词文件写入失败，请检查是否有读写权限。");
            return -1;
        }
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.customText("key_word", this.Y + "/keyword.txt", 0);
        int iLoadData = AiHelper.getInst().loadData(k1, c0267aBuilder.build());
        if (iLoadData != 0) {
            showInfo("open ivw loadData 失败：" + iLoadData);
            return iLoadData;
        }
        showInfo("open ivw loadData  success：" + iLoadData);
        int iSpecifyDataSet = AiHelper.getInst().specifyDataSet(k1, "key_word", new int[]{0});
        if (iSpecifyDataSet != 0) {
            showInfo("open ivw specifyDataSet 失败：" + iSpecifyDataSet);
            return iSpecifyDataSet;
        }
        showInfo("open ivw specifyDataSet  success：" + iSpecifyDataSet);
        com.iflytek.aikit.core.a.C0267a c0267aBuilder2 = com.iflytek.aikit.core.a.builder();
        c0267aBuilder2.param("wdec_param_nCmThreshold", "0 0:800");
        c0267aBuilder2.param("gramLoad", true);
        this.b.set(false);
        mk mkVarStart = AiHelper.getInst().start(k1, c0267aBuilder2.build(), null);
        this.Z = mkVarStart;
        if (mkVarStart.getCode() == 0) {
            return 0;
        }
        showInfo("open ivw start失败：" + this.Z.getCode());
        return this.Z.getCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void write(byte[] bArr, al alVar) {
        if (this.b.get()) {
            return;
        }
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.payload(gj.get(ti5.b).data(bArr).status(alVar).valid());
        int iWrite = AiHelper.getInst().write(c0267aBuilder.build(), this.Z);
        if (iWrite != 0) {
            showInfo("write失败：" + iWrite + com.blankj.utilcode.util.f.z);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_ivw);
        initView();
        AiHelper.getInst().registerListener(k1, this.i1);
        this.Y = bib.a + "ivw";
        this.h1.start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RecordFragment recordFragment = this.H;
        if (recordFragment != null && this.N != null) {
            recordFragment.stopRecord();
            this.N.stop();
            this.X.set(false);
        }
        end();
        this.N = null;
    }
}
