package com.blankj.utilcode.util;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MessengerUtils {
    public static ConcurrentHashMap<String, b> a = new ConcurrentHashMap<>();
    public static Map<String, a> b = new HashMap();
    public static a c = null;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final String g = "MESSENGER_UTILS";

    public static class ServerService extends Service {
        public final ConcurrentHashMap<Integer, Messenger> a = new ConcurrentHashMap<>();

        @nrf({"HandlerLeak"})
        public final Handler b;
        public final Messenger c;

        public class a extends Handler {
            public a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.a.put(Integer.valueOf(message.arg1), message.replyTo);
                    return;
                }
                if (i == 1) {
                    ServerService.this.a.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.sendMsg2Client(message);
                    ServerService.this.consumeServerProcessCallback(message);
                }
            }
        }

        public ServerService() {
            a aVar = new a();
            this.b = aVar;
            this.c = new Messenger(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void consumeServerProcessCallback(Message message) {
            String string;
            b bVar;
            Bundle data = message.getData();
            if (data == null || (string = data.getString(MessengerUtils.g)) == null || (bVar = (b) MessengerUtils.a.get(string)) == null) {
                return;
            }
            bVar.messageCall(data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendMsg2Client(Message message) {
            for (Messenger messenger : this.a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // android.app.Service
        @l1b
        public IBinder onBind(Intent intent) {
            return this.c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            startForeground(1, n.a0(g.a.b, null));
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message messageObtain = Message.obtain(this.b, 2);
                messageObtain.replyTo = this.c;
                messageObtain.setData(extras);
                sendMsg2Client(messageObtain);
                consumeServerProcessCallback(messageObtain);
            }
            return 2;
        }
    }

    public static class a {
        public String a;
        public Messenger b;
        public LinkedList<Bundle> c = new LinkedList<>();

        @nrf({"HandlerLeak"})
        public Handler d = new HandlerC0225a();
        public Messenger e = new Messenger(this.d);
        public ServiceConnection f = new b();

        /* JADX INFO: renamed from: com.blankj.utilcode.util.MessengerUtils$a$a, reason: collision with other inner class name */
        public class HandlerC0225a extends Handler {
            public HandlerC0225a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                b bVar;
                Bundle data = message.getData();
                data.setClassLoader(MessengerUtils.class.getClassLoader());
                String string = data.getString(MessengerUtils.g);
                if (string == null || (bVar = (b) MessengerUtils.a.get(string)) == null) {
                    return;
                }
                bVar.messageCall(data);
            }
        }

        public class b implements ServiceConnection {
            public b() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                StringBuilder sb = new StringBuilder();
                sb.append("client service connected ");
                sb.append(componentName);
                a.this.b = new Messenger(iBinder);
                Message messageObtain = Message.obtain(a.this.d, 0, n.M().hashCode(), 0);
                messageObtain.getData().setClassLoader(MessengerUtils.class.getClassLoader());
                a aVar = a.this;
                messageObtain.replyTo = aVar.e;
                try {
                    aVar.b.send(messageObtain);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                a.this.sendCachedMsg2Server();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.w("MessengerUtils", "client service disconnected:" + componentName);
                a aVar = a.this;
                aVar.b = null;
                if (aVar.b()) {
                    return;
                }
                Log.e("MessengerUtils", "client service rebind failed: " + componentName);
            }
        }

        public a(String str) {
            this.a = str;
        }

        private boolean send2Server(Bundle bundle) {
            Message messageObtain = Message.obtain(this.d, 2);
            bundle.setClassLoader(MessengerUtils.class.getClassLoader());
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.e;
            try {
                this.b.send(messageObtain);
                return true;
            } catch (RemoteException e) {
                e.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendCachedMsg2Server() {
            if (this.c.isEmpty()) {
                return;
            }
            for (int size = this.c.size() - 1; size >= 0; size--) {
                if (send2Server(this.c.get(size))) {
                    this.c.remove(size);
                }
            }
        }

        public boolean b() {
            if (TextUtils.isEmpty(this.a)) {
                return l.getApp().bindService(new Intent(l.getApp(), (Class<?>) ServerService.class), this.f, 1);
            }
            if (!n.r0(this.a)) {
                Log.e("MessengerUtils", "bind: the app is not installed -> " + this.a);
                return false;
            }
            if (!n.s0(this.a)) {
                Log.e("MessengerUtils", "bind: the app is not running -> " + this.a);
                return false;
            }
            Intent intent = new Intent(this.a + ".messenger");
            intent.setPackage(this.a);
            return l.getApp().bindService(intent, this.f, 1);
        }

        public void c(Bundle bundle) {
            if (this.b != null) {
                sendCachedMsg2Server();
                if (send2Server(bundle)) {
                    return;
                }
                this.c.addFirst(bundle);
                return;
            }
            this.c.addFirst(bundle);
            Log.i("MessengerUtils", "save the bundle " + bundle);
        }

        public void d() {
            Message messageObtain = Message.obtain(this.d, 1, n.M().hashCode(), 0);
            messageObtain.replyTo = this.e;
            try {
                this.b.send(messageObtain);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            try {
                l.getApp().unbindService(this.f);
            } catch (Exception unused) {
            }
        }
    }

    public interface b {
        void messageCall(Bundle bundle);
    }

    public static void post(@kya String str, @kya Bundle bundle) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (bundle == null) {
            throw new NullPointerException("Argument 'data' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        bundle.putString(g, str);
        a aVar = c;
        if (aVar != null) {
            aVar.c(bundle);
        } else {
            Intent intent = new Intent(l.getApp(), (Class<?>) ServerService.class);
            intent.putExtras(bundle);
            startServiceCompat(intent);
        }
        Iterator<a> it = b.values().iterator();
        while (it.hasNext()) {
            it.next().c(bundle);
        }
    }

    public static void register() {
        if (n.y0()) {
            if (n.B0(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service is running.");
                return;
            } else {
                startServiceCompat(new Intent(l.getApp(), (Class<?>) ServerService.class));
                return;
            }
        }
        if (c != null) {
            Log.i("MessengerUtils", "The client have been bind.");
            return;
        }
        a aVar = new a(null);
        if (aVar.b()) {
            c = aVar;
        } else {
            Log.e("MessengerUtils", "Bind service failed.");
        }
    }

    private static void startServiceCompat(Intent intent) {
        try {
            intent.setFlags(32);
            l.getApp().startForegroundService(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void subscribe(@kya String str, @kya b bVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (bVar == null) {
            throw new NullPointerException("Argument 'callback' of type MessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        a.put(str, bVar);
    }

    public static void unregister() {
        if (n.y0()) {
            if (!n.B0(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service isn't running.");
                return;
            } else {
                l.getApp().stopService(new Intent(l.getApp(), (Class<?>) ServerService.class));
            }
        }
        a aVar = c;
        if (aVar != null) {
            aVar.d();
        }
    }

    public static void unsubscribe(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        a.remove(str);
    }

    public static void unregister(String str) {
        if (!b.containsKey(str)) {
            Log.i("MessengerUtils", "unregister: client didn't register: " + str);
            return;
        }
        a aVar = b.get(str);
        b.remove(str);
        if (aVar != null) {
            aVar.d();
        }
    }

    public static void register(String str) {
        if (b.containsKey(str)) {
            Log.i("MessengerUtils", "register: client registered: " + str);
            return;
        }
        a aVar = new a(str);
        if (aVar.b()) {
            b.put(str, aVar);
            return;
        }
        Log.e("MessengerUtils", "register: client bind failed: " + str);
    }
}
