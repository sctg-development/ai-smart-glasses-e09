package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.watchfun.aichatmodule.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public class gk {
    public static final int u = 20;
    public static final int v = 1000;
    public static final int w = 1000;
    public static final int x = 30;
    public static final int y = 10000;
    public static final String z = "WebSocketHelper";
    public WebSocket a;
    public Handler b;
    public OkHttpClient c;
    public boolean d;
    public boolean e;
    public f f;
    public AtomicBoolean g;
    public String h;
    public int i;
    public boolean j;
    public Timer k;
    public boolean l;
    public Context m;
    public String n;
    public String o;
    public String p;
    public boolean q;
    public long r;
    public String s;
    public String t;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!gk.this.l || System.currentTimeMillis() - gk.this.r < 10000) {
                return;
            }
            gk.this.l = false;
            if (gk.this.f != null) {
                gk.this.f.onServerResponseTimeout();
            }
        }
    }

    public class c implements FilenameFilter {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.contains("ai_chat_" + this.a);
        }
    }

    public class d implements Comparator<File> {
        public d() {
        }

        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            return Integer.compare(gk.this.extractIndex(file.getName()), gk.this.extractIndex(file2.getName()));
        }
    }

    public class e implements FilenameFilter {
        public e() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.contains("ai_chat_");
        }
    }

    public interface f {
        void onClosed(int i);

        void onFailure();

        void onMessage(bk bkVar);

        void onMessageBytes(byte[] bArr);

        void onOpen();

        void onServerResponseTimeout();

        void onSpeechStarted();

        void onSpeechStoped();

        void onVoiceTranscribe(ck ckVar);
    }

    public static class g {
        public static final gk a = new gk(null);

        private g() {
        }
    }

    public /* synthetic */ gk(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int extractIndex(String str) {
        int iLastIndexOf = str.lastIndexOf(j43.m);
        int iLastIndexOf2 = str.lastIndexOf(".");
        if (iLastIndexOf != -1 && iLastIndexOf2 != -1 && iLastIndexOf < iLastIndexOf2) {
            try {
                return Integer.parseInt(str.substring(iLastIndexOf + 1, iLastIndexOf2));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static gk getInstance() {
        return g.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVoiceRecord$0(byte[] bArr, int i, int i2) {
        send(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVoiceRecord$1(byte[] bArr, int i, int i2) {
        send(bArr);
    }

    private File saveFile(Context context, String str, byte[] bArr) throws IOException {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("saveFile: msgId ");
        sb.append(str);
        sb.append(", datas.length ");
        sb.append(bArr.length);
        File file = new File(context.getFilesDir(), "aivoice");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "ai_chat_" + str + j43.m + this.i + ".mp3");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                try {
                    channel.write(ByteBuffer.wrap(bArr));
                    channel.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e2) {
            Log.e(z, "saveFile: " + e2);
        }
        return file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startReconnect() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.postDelayed(new Runnable() { // from class: dk
            @Override // java.lang.Runnable
            public final void run() {
                this.a.connect();
            }
        }, 1000L);
        r59.d(z, "将在 1 秒后尝试重连");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startVoiceRecord(boolean z2, String str) {
        if (!z2 || TextUtils.isEmpty(str)) {
            se0.getInstance().startRecord(new se0.c() { // from class: fk
                @Override // se0.c
                public final void recordOfByte(byte[] bArr, int i, int i2) {
                    this.a.lambda$startVoiceRecord$1(bArr, i, i2);
                }
            });
        } else {
            se0.getInstance().startRecord(str, new se0.c() { // from class: ek
                @Override // se0.c
                public final void recordOfByte(byte[] bArr, int i, int i2) {
                    this.a.lambda$startVoiceRecord$0(bArr, i, i2);
                }
            });
        }
    }

    public void cacheAudioFile(String str, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("cacheAudioFile: ");
        sb.append(bArr.length);
        try {
            if (!TextUtils.equals(str, this.h)) {
                this.i = 0;
                this.h = str;
            }
            this.i++;
            saveFile(this.m, str, bArr);
        } catch (IOException e2) {
            Log.e(z, "cacheAudioFile: " + e2);
        }
    }

    public void cancel() {
        this.j = false;
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            try {
                webSocket.cancel();
            } catch (Exception e2) {
                r59.e(z, "cancel: " + e2);
            }
        }
    }

    public void close() {
        this.j = false;
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            try {
                webSocket.close(1000, "Activity destroyed");
            } catch (Exception e2) {
                r59.e(z, "close: " + e2);
            }
        }
    }

    public void connect() {
        this.j = true;
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        this.a = this.c.newWebSocket(new Request.Builder().url(this.p).addHeader("x-request-appid", this.n).addHeader("x-request-timestamp", strValueOf).addHeader("x-request-sign", ad9.stringToMD5(this.n + this.o + strValueOf)).build(), new b());
    }

    public void dealOverCountCacheVoiceFile(Context context) {
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir(), "aivoice");
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles(new e());
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                String strReplace = name.substring(0, name.lastIndexOf(j43.m)).replace("ai_chat_", "");
                if (!arrayList.contains(strReplace)) {
                    arrayList.add(strReplace);
                }
            }
            Collections.sort(arrayList);
            if (arrayList.size() > 20) {
                Arrays.sort(fileArrListFiles);
                List listSubList = arrayList.subList(0, arrayList.size() - 19);
                for (int i = 0; i < listSubList.size(); i++) {
                    String str = (String) listSubList.get(i);
                    for (File file3 : fileArrListFiles) {
                        String name2 = file3.getName();
                        if (name2.contains(str)) {
                            file3.delete();
                            StringBuilder sb = new StringBuilder();
                            sb.append("dealOverCountCacheVoiceFile: delFile ");
                            sb.append(name2);
                        }
                    }
                }
            }
        }
    }

    public File[] getAiVoiceFiles(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(this.m.getFilesDir(), "aivoice");
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles(new c(str));
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            Arrays.sort(fileArrListFiles, new d());
        }
        return fileArrListFiles;
    }

    public String getAppName(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "Unknown");
    }

    public String getCacheAudioFilePath(String str) {
        return this.m.getFilesDir().getAbsolutePath() + File.separator + "ai_chat_" + str + ".mp3";
    }

    public String getHostName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String host = new URL(str).getHost();
            StringBuilder sb = new StringBuilder();
            sb.append("getHostName: ");
            sb.append(host);
            return host;
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = new URL(str).getPath();
            StringBuilder sb = new StringBuilder();
            sb.append("path: ");
            sb.append(path);
            return path;
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getProtocol(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String protocol = new URL(str).getProtocol();
            StringBuilder sb = new StringBuilder();
            sb.append("protocol: ");
            sb.append(protocol);
            return protocol;
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public void init(Context context, String str, String str2, String str3) {
        init(context, str, str2, str3, false);
    }

    public boolean isConnected() {
        return this.e;
    }

    public boolean isVoiceSpeechStart() {
        return this.g.get();
    }

    public void release() {
        se0.getInstance().stopRecord();
        this.f = null;
        cancel();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void send(byte[] bArr) {
        if (!isConnected()) {
            udg.showToastShort(this.m.getString(R.string.loading_no_net_view_text_hint));
            r59.d(z, "send bytes fail, because not connected");
        } else if (this.a != null) {
            this.a.send(ByteString.of(bArr));
        }
    }

    public void sendChatCmd(defpackage.c cVar) {
        if (!this.e) {
            udg.showToastShort(this.m.getString(R.string.loading_no_net_view_text_hint));
            return;
        }
        dealOverCountCacheVoiceFile(this.m);
        if (cVar != null) {
            cVar.setCommand("chat");
            String json = f07.toJson(cVar);
            r59.d(z, "sendChatCmd: " + json);
            this.a.send(json);
            this.l = true;
            this.r = System.currentTimeMillis();
        }
    }

    public void sendConfig(hk hkVar) {
        if (hkVar != null) {
            if (hkVar.getSampleRate() == 0) {
                hkVar.setSampleRate(44100);
            }
            String json = f07.toJson(hkVar);
            r59.d(z, "sendConfig: " + json);
            this.a.send(json);
        }
    }

    public void sendStartVoiceCmd() {
        defpackage.c cVar = new defpackage.c();
        cVar.setCommand("startSpeech");
        String json = f07.toJson(cVar);
        r59.d(z, "sendStartVoiceCmd: " + json);
        this.a.send(json);
        this.g.set(true);
    }

    public void sendStopVoiceCmd() {
        se0.getInstance().stopRecord();
        defpackage.c cVar = new defpackage.c();
        cVar.setCommand("stopSpeech");
        String json = f07.toJson(cVar);
        r59.d(z, "sendStopVoiceCmd: " + json);
        this.a.send(json);
        this.g.set(false);
    }

    public void setVoiceSpeechStart(boolean z2) {
        this.g.set(z2);
    }

    public void setWebSocketListener(f fVar) {
        this.f = fVar;
    }

    private gk() {
        this.d = false;
        this.g = new AtomicBoolean(false);
        this.j = true;
        this.s = f00.T;
        this.t = "wss://" + this.s + "/ws/v1/chat";
        this.c = new OkHttpClient.Builder().dns(new c47()).pingInterval(30L, TimeUnit.SECONDS).build();
        this.b = new Handler();
        this.k = new Timer();
        this.k.schedule(new a(), 0L, 1000L);
    }

    public void init(Context context, String str, String str2, String str3, boolean z2) {
        if (context == null) {
            r59.e(z, "init fail, because context is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            r59.e(z, "init fail, because appId is empty");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            r59.e(z, "init fail, because appSecret is empty");
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            r59.e(z, "init fail, because webSocketUrl is empty");
            return;
        }
        this.m = context.getApplicationContext();
        this.n = str;
        this.o = str2;
        this.p = str3;
        this.q = z2;
    }

    public class b extends WebSocketListener {
        public b() {
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i, String str) {
            super.onClosed(webSocket, i, str);
            StringBuilder sb = new StringBuilder();
            sb.append("appName=");
            gk gkVar = gk.this;
            sb.append(gkVar.getAppName(gkVar.m));
            sb.append(" reqHost=");
            gk gkVar2 = gk.this;
            sb.append(gkVar2.getHostName(gkVar2.p));
            sb.append(" reqUrl=");
            gk gkVar3 = gk.this;
            sb.append(gkVar3.getPath(gkVar3.p));
            sb.append(" reqProtol=");
            gk gkVar4 = gk.this;
            sb.append(gkVar4.getProtocol(gkVar4.p));
            sb.append(" resCode=");
            sb.append(i);
            sb.append(" resMsg=");
            sb.append(str);
            sb.append(" action=closed");
            r59.d(gk.z, sb.toString());
            gk.this.e = false;
            gk.this.d = false;
            if (gk.this.f != null) {
                gk.this.f.onClosed(i);
            }
            if (gk.this.j) {
                gk.this.startReconnect();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th, Response response) {
            super.onFailure(webSocket, th, response);
            StringBuilder sb = new StringBuilder();
            sb.append("appName=");
            gk gkVar = gk.this;
            sb.append(gkVar.getAppName(gkVar.m));
            sb.append(" reqHost=");
            gk gkVar2 = gk.this;
            sb.append(gkVar2.getHostName(gkVar2.p));
            sb.append(" reqUrl=");
            gk gkVar3 = gk.this;
            sb.append(gkVar3.getPath(gkVar3.p));
            sb.append(" reqProtol=");
            gk gkVar4 = gk.this;
            sb.append(gkVar4.getProtocol(gkVar4.p));
            sb.append(" resCode=null resMsg=");
            sb.append(th.getMessage());
            sb.append(" action=failed");
            r59.d(gk.z, sb.toString());
            gk.this.e = false;
            gk.this.d = false;
            if (gk.this.f != null) {
                gk.this.f.onFailure();
            }
            if ((th instanceof UnknownHostException) || (th instanceof SSLException) || (th instanceof SocketTimeoutException) || ((th instanceof IOException) && th.getMessage() != null && (th.getMessage().contains(p02.g.b) || th.getMessage().contains("TIMED_OUT") || th.getMessage().contains("Unable to resolve host") || th.getMessage().contains("No address associated with hostname")))) {
                gk gkVar5 = gk.this;
                gkVar5.p = gkVar5.t;
            }
            if (gk.this.j) {
                gk.this.startReconnect();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(@kya WebSocket webSocket, @kya ByteString byteString) {
            super.onMessage(webSocket, byteString);
            byte[] byteArray = byteString.toByteArray();
            r59.d(gk.z, "收到服务器消息: 字节长度 " + byteArray.length);
            if (gk.this.f != null) {
                gk.this.f.onMessageBytes(byteArray);
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            super.onOpen(webSocket, response);
            StringBuilder sb = new StringBuilder();
            sb.append("appName=");
            gk gkVar = gk.this;
            sb.append(gkVar.getAppName(gkVar.m));
            sb.append(" reqHost=");
            gk gkVar2 = gk.this;
            sb.append(gkVar2.getHostName(gkVar2.p));
            sb.append(" reqUrl=");
            gk gkVar3 = gk.this;
            sb.append(gkVar3.getPath(gkVar3.p));
            sb.append(" reqProtol=");
            gk gkVar4 = gk.this;
            sb.append(gkVar4.getProtocol(gkVar4.p));
            sb.append(" resCode=1000 resMsg=null action=open");
            r59.d(gk.z, sb.toString());
            gk.this.e = true;
            gk.this.d = false;
            if (gk.this.f != null) {
                gk.this.f.onOpen();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            bk bkVar;
            ck ckVar;
            super.onMessage(webSocket, str);
            r59.d(gk.z, "收到服务器消息: " + str);
            gk.this.r = System.currentTimeMillis();
            if (TextUtils.isEmpty(str) || (bkVar = (bk) f07.fromJson(str, bk.class)) == null) {
                return;
            }
            if (TextUtils.equals(bkVar.getType(), "speechStarted")) {
                if (!gk.this.q) {
                    gk.this.startVoiceRecord(false, "");
                }
                if (gk.this.f != null) {
                    gk.this.f.onSpeechStarted();
                    return;
                }
                return;
            }
            if (TextUtils.equals(bkVar.getType(), ak.b.m)) {
                if (gk.this.f != null) {
                    gk.this.f.onSpeechStoped();
                }
            } else {
                if (TextUtils.equals(bkVar.getType(), "chatMessage")) {
                    if (TextUtils.equals(bkVar.getStatus(), bk.h)) {
                        gk.this.l = false;
                    }
                    if (gk.this.f != null) {
                        gk.this.f.onMessage(bkVar);
                        return;
                    }
                    return;
                }
                if (!TextUtils.equals(bkVar.getType(), "transcribe") || (ckVar = (ck) f07.fromJson(str, ck.class)) == null || gk.this.f == null) {
                    return;
                }
                gk.this.f.onVoiceTranscribe(ckVar);
            }
        }
    }

    public void sendChatCmd(List<c.b> list, String str) {
        if (!this.e) {
            udg.showToastShort(this.m.getString(R.string.loading_no_net_view_text_hint));
            return;
        }
        defpackage.c cVar = new defpackage.c();
        c.a aVar = new c.a();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        c.b bVar = new c.b();
        bVar.setRole("user");
        bVar.setContent(str);
        arrayList.add(bVar);
        aVar.setMessages(arrayList);
        aVar.setEnableSearch(true);
        cVar.setData(aVar);
        getInstance().sendChatCmd(cVar);
    }
}
