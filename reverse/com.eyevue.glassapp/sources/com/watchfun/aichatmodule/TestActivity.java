package com.watchfun.aichatmodule;

import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.bk;
import defpackage.ck;
import defpackage.gk;
import defpackage.hk;
import defpackage.l1b;
import defpackage.yi5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class TestActivity extends AppCompatActivity {
    public static final String b = "OuHQBNvFcVEhLwLH68C3Xw";
    public static final String c = "hwk2NWJkJot1mnalBjkrajygJLELfuBllQPqStu9RpQ";
    public static final String d = "ai.watchfun.cn";
    public static String e = "wss://ai.watchfun.cn/ws/v1/chat";
    public Handler a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hk hkVar = new hk();
            hkVar.setCommand("config");
            hkVar.setSourceLanguage("zh-CN");
            gk.getInstance().sendConfig(hkVar);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            defpackage.c cVar = new defpackage.c();
            c.b bVar = new c.b();
            ArrayList arrayList = new ArrayList();
            c.a aVar = new c.a();
            bVar.setRole("user");
            bVar.setContent("android");
            arrayList.add(bVar);
            aVar.setMessages(arrayList);
            cVar.setData(aVar);
            gk.getInstance().sendChatCmd(cVar);
        }
    }

    public class c implements gk.f {
        public c() {
        }

        @Override // gk.f
        public void onClosed(int i) {
        }

        @Override // gk.f
        public void onFailure() {
        }

        @Override // gk.f
        public void onMessage(bk bkVar) {
        }

        @Override // gk.f
        public void onMessageBytes(byte[] bArr) throws Throwable {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            String str = TestActivity.this.getFilesDir() + "/ppt.mp3";
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            TestActivity.saveByteBufferToPCMFile(byteBufferWrap, str);
        }

        @Override // gk.f
        public void onOpen() {
        }

        @Override // gk.f
        public void onServerResponseTimeout() {
        }

        @Override // gk.f
        public void onSpeechStarted() {
        }

        @Override // gk.f
        public void onSpeechStoped() {
        }

        @Override // gk.f
        public void onVoiceTranscribe(ck ckVar) {
        }
    }

    public static String saveByteBufferToPCMFile(ByteBuffer byteBuffer, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(str);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, true);
                try {
                    fileOutputStream2.getChannel().write(byteBuffer);
                    fileOutputStream2.close();
                    String absolutePath = fileByPath.getAbsolutePath();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return absolutePath;
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return "";
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        this.a = new Handler();
        gk.getInstance().init(this, b, c, e);
        gk.getInstance().connect();
        this.a.postDelayed(new a(), 2000L);
        this.a.postDelayed(new b(), 4500L);
        gk.getInstance().setWebSocketListener(new c());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
    }
}
