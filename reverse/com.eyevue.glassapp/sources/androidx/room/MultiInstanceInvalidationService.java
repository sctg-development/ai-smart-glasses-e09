package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import defpackage.dza;
import defpackage.i65;
import defpackage.id7;
import defpackage.jd7;
import defpackage.k1b;
import defpackage.ksd;
import defpackage.t08;
import defpackage.u1h;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@i65
public final class MultiInstanceInvalidationService extends Service {
    public int a;

    @dza
    public final Map<Integer, String> b = new LinkedHashMap();

    @dza
    public final RemoteCallbackList<id7> c = new b();

    @dza
    public final jd7.b d = new a();

    public static final class a extends jd7.b {
        public a() {
        }

        @Override // defpackage.jd7
        public void broadcastInvalidation(int i, @dza String[] strArr) {
            t08.checkNotNullParameter(strArr, "tables");
            RemoteCallbackList<id7> callbackList$room_runtime_release = MultiInstanceInvalidationService.this.getCallbackList$room_runtime_release();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (callbackList$room_runtime_release) {
                try {
                    String str = multiInstanceInvalidationService.getClientNames$room_runtime_release().get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w(ksd.b, "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = multiInstanceInvalidationService.getCallbackList$room_runtime_release().beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService.getCallbackList$room_runtime_release().getBroadcastCookie(i2);
                            t08.checkNotNull(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str2 = multiInstanceInvalidationService.getClientNames$room_runtime_release().get(num);
                            if (i != iIntValue && t08.areEqual(str, str2)) {
                                try {
                                    ((id7) multiInstanceInvalidationService.getCallbackList$room_runtime_release().getBroadcastItem(i2)).onInvalidation(strArr);
                                } catch (RemoteException e) {
                                    Log.w(ksd.b, "Error invoking a remote callback", e);
                                }
                            }
                        } catch (Throwable th) {
                            multiInstanceInvalidationService.getCallbackList$room_runtime_release().finishBroadcast();
                            throw th;
                        }
                    }
                    multiInstanceInvalidationService.getCallbackList$room_runtime_release().finishBroadcast();
                    u1h u1hVar = u1h.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.jd7
        public int registerCallback(@dza id7 id7Var, @k1b String str) {
            t08.checkNotNullParameter(id7Var, "callback");
            int i = 0;
            if (str == null) {
                return 0;
            }
            RemoteCallbackList<id7> callbackList$room_runtime_release = MultiInstanceInvalidationService.this.getCallbackList$room_runtime_release();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (callbackList$room_runtime_release) {
                try {
                    multiInstanceInvalidationService.setMaxClientId$room_runtime_release(multiInstanceInvalidationService.getMaxClientId$room_runtime_release() + 1);
                    int maxClientId$room_runtime_release = multiInstanceInvalidationService.getMaxClientId$room_runtime_release();
                    if (multiInstanceInvalidationService.getCallbackList$room_runtime_release().register(id7Var, Integer.valueOf(maxClientId$room_runtime_release))) {
                        multiInstanceInvalidationService.getClientNames$room_runtime_release().put(Integer.valueOf(maxClientId$room_runtime_release), str);
                        i = maxClientId$room_runtime_release;
                    } else {
                        multiInstanceInvalidationService.setMaxClientId$room_runtime_release(multiInstanceInvalidationService.getMaxClientId$room_runtime_release() - 1);
                        multiInstanceInvalidationService.getMaxClientId$room_runtime_release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i;
        }

        @Override // defpackage.jd7
        public void unregisterCallback(@dza id7 id7Var, int i) {
            t08.checkNotNullParameter(id7Var, "callback");
            RemoteCallbackList<id7> callbackList$room_runtime_release = MultiInstanceInvalidationService.this.getCallbackList$room_runtime_release();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (callbackList$room_runtime_release) {
                multiInstanceInvalidationService.getCallbackList$room_runtime_release().unregister(id7Var);
                multiInstanceInvalidationService.getClientNames$room_runtime_release().remove(Integer.valueOf(i));
            }
        }
    }

    public static final class b extends RemoteCallbackList<id7> {
        public b() {
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(@dza id7 id7Var, @dza Object obj) {
            t08.checkNotNullParameter(id7Var, "callback");
            t08.checkNotNullParameter(obj, "cookie");
            MultiInstanceInvalidationService.this.getClientNames$room_runtime_release().remove((Integer) obj);
        }
    }

    @dza
    public final RemoteCallbackList<id7> getCallbackList$room_runtime_release() {
        return this.c;
    }

    @dza
    public final Map<Integer, String> getClientNames$room_runtime_release() {
        return this.b;
    }

    public final int getMaxClientId$room_runtime_release() {
        return this.a;
    }

    @Override // android.app.Service
    @dza
    public IBinder onBind(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "intent");
        return this.d;
    }

    public final void setMaxClientId$room_runtime_release(int i) {
        this.a = i;
    }
}
