package androidx.media3.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import defpackage.f4h;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.r0b;
import defpackage.r80;
import defpackage.ui4;
import defpackage.x8h;
import defpackage.yhc;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class e {
    public static final String P = "androidx.media3.ui.notification.play";
    public static final String Q = "androidx.media3.ui.notification.pause";
    public static final String R = "androidx.media3.ui.notification.prev";
    public static final String S = "androidx.media3.ui.notification.next";
    public static final String T = "androidx.media3.ui.notification.ffwd";
    public static final String U = "androidx.media3.ui.notification.rewind";
    public static final String V = "androidx.media3.ui.notification.stop";
    public static final String W = "INSTANCE_ID";
    public static final String X = "androidx.media3.ui.notification.dismiss";
    public static final int Y = 1;
    public static final int Z = 2;
    public static int a0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public int I;
    public int J;

    @ui4
    public int K;
    public int L;
    public int M;
    public boolean N;

    @l1b
    public String O;
    public final Context a;
    public final String b;
    public final int c;
    public final InterfaceC0156e d;

    @l1b
    public final h e;

    @l1b
    public final d f;
    public final Handler g;
    public final NotificationManagerCompat h;
    public final IntentFilter i;
    public final yhc.g j;
    public final g k;
    public final Map<String, NotificationCompat.Action> l;
    public final Map<String, NotificationCompat.Action> m;
    public final PendingIntent n;
    public final int o;

    @l1b
    public NotificationCompat.Builder p;

    @l1b
    public List<NotificationCompat.Action> q;

    @l1b
    public yhc r;
    public boolean s;
    public int t;

    @l1b
    public MediaSession.Token u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final class b {
        public final int a;

        public void onBitmap(Bitmap bitmap) {
            if (bitmap != null) {
                e.this.postUpdateNotificationBitmap(bitmap, this.a);
            }
        }

        private b(int i) {
            this.a = i;
        }
    }

    public interface d {
        Map<String, NotificationCompat.Action> createCustomActions(Context context, int i);

        List<String> getCustomActions(yhc yhcVar);

        void onCustomAction(yhc yhcVar, String str, Intent intent);
    }

    /* JADX INFO: renamed from: androidx.media3.ui.e$e, reason: collision with other inner class name */
    public interface InterfaceC0156e {
        @l1b
        PendingIntent createCurrentContentIntent(yhc yhcVar);

        @l1b
        CharSequence getCurrentContentText(yhc yhcVar);

        CharSequence getCurrentContentTitle(yhc yhcVar);

        @l1b
        Bitmap getCurrentLargeIcon(yhc yhcVar, b bVar);

        @l1b
        default CharSequence getCurrentSubText(yhc yhcVar) {
            return null;
        }
    }

    public static final class f extends NotificationCompat.Style {
        public final int[] a;

        @l1b
        public final MediaSession.Token b;

        public f(@l1b MediaSession.Token token, int[] iArr) {
            this.b = token;
            this.a = iArr;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
            mediaStyle.setShowActionsInCompactView(this.a);
            MediaSession.Token token = this.b;
            if (token != null) {
                mediaStyle.setMediaSession(token);
            }
            notificationBuilderWithBuilderAccessor.getBuilder().setStyle(mediaStyle);
        }
    }

    public class g extends BroadcastReceiver {
        private g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            yhc yhcVar = e.this.r;
            if (yhcVar != null && e.this.s && intent.getIntExtra(e.W, e.this.o) == e.this.o) {
                String action = intent.getAction();
                if (e.P.equals(action)) {
                    x8h.handlePlayButtonAction(yhcVar);
                    return;
                }
                if (e.Q.equals(action)) {
                    x8h.handlePauseButtonAction(yhcVar);
                    return;
                }
                if (e.R.equals(action)) {
                    if (yhcVar.isCommandAvailable(7)) {
                        yhcVar.seekToPrevious();
                        return;
                    }
                    return;
                }
                if (e.U.equals(action)) {
                    if (yhcVar.isCommandAvailable(11)) {
                        yhcVar.seekBack();
                        return;
                    }
                    return;
                }
                if (e.T.equals(action)) {
                    if (yhcVar.isCommandAvailable(12)) {
                        yhcVar.seekForward();
                        return;
                    }
                    return;
                }
                if (e.S.equals(action)) {
                    if (yhcVar.isCommandAvailable(9)) {
                        yhcVar.seekToNext();
                        return;
                    }
                    return;
                }
                if (e.V.equals(action)) {
                    if (yhcVar.isCommandAvailable(3)) {
                        yhcVar.stop();
                    }
                    if (yhcVar.isCommandAvailable(20)) {
                        yhcVar.clearMediaItems();
                        return;
                    }
                    return;
                }
                if (e.X.equals(action)) {
                    e.this.stopNotification(true);
                } else {
                    if (action == null || e.this.f == null || !e.this.m.containsKey(action)) {
                        return;
                    }
                    e.this.f.onCustomAction(yhcVar, action, intent);
                }
            }
        }
    }

    public interface h {
        default void onNotificationCancelled(int i, boolean z) {
        }

        default void onNotificationPosted(int i, Notification notification, boolean z) {
        }
    }

    public class i implements yhc.g {
        private i() {
        }

        @Override // yhc.g
        public void onEvents(yhc yhcVar, yhc.f fVar) {
            if (fVar.containsAny(4, 5, 7, 0, 12, 11, 8, 9, 14)) {
                e.this.postStartOrUpdateNotification();
            }
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    public e(Context context, String str, int i2, InterfaceC0156e interfaceC0156e, @l1b h hVar, @l1b d dVar, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, @l1b String str2) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.c = i2;
        this.d = interfaceC0156e;
        this.e = hVar;
        this.f = dVar;
        this.K = i3;
        this.O = str2;
        int i11 = a0;
        a0 = i11 + 1;
        this.o = i11;
        this.g = x8h.createHandler(Looper.getMainLooper(), new Handler.Callback() { // from class: vic
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.handleMessage(message);
            }
        });
        this.h = NotificationManagerCompat.from(applicationContext);
        this.j = new i();
        this.k = new g();
        this.i = new IntentFilter();
        this.v = true;
        this.w = true;
        this.D = true;
        this.E = true;
        this.z = true;
        this.A = true;
        this.H = true;
        this.N = true;
        this.J = 0;
        this.I = 0;
        this.M = -1;
        this.G = 1;
        this.L = 1;
        Map<String, NotificationCompat.Action> mapCreatePlaybackActions = createPlaybackActions(applicationContext, i11, i4, i5, i6, i7, i8, i9, i10);
        this.l = mapCreatePlaybackActions;
        Iterator<String> it = mapCreatePlaybackActions.keySet().iterator();
        while (it.hasNext()) {
            this.i.addAction(it.next());
        }
        Map<String, NotificationCompat.Action> mapCreateCustomActions = dVar != null ? dVar.createCustomActions(applicationContext, this.o) : Collections.emptyMap();
        this.m = mapCreateCustomActions;
        Iterator<String> it2 = mapCreateCustomActions.keySet().iterator();
        while (it2.hasNext()) {
            this.i.addAction(it2.next());
        }
        this.n = createBroadcastIntent(X, applicationContext, this.o);
        this.i.addAction(X);
    }

    private static PendingIntent createBroadcastIntent(String str, Context context, int i2) {
        Intent intent = new Intent(str).setPackage(context.getPackageName());
        intent.putExtra(W, i2);
        return PendingIntent.getBroadcast(context, i2, intent, 201326592);
    }

    private static Map<String, NotificationCompat.Action> createPlaybackActions(Context context, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        HashMap map = new HashMap();
        map.put(P, new NotificationCompat.Action(i3, context.getString(R.string.exo_controls_play_description), createBroadcastIntent(P, context, i2)));
        map.put(Q, new NotificationCompat.Action(i4, context.getString(R.string.exo_controls_pause_description), createBroadcastIntent(Q, context, i2)));
        map.put(V, new NotificationCompat.Action(i5, context.getString(R.string.exo_controls_stop_description), createBroadcastIntent(V, context, i2)));
        map.put(U, new NotificationCompat.Action(i6, context.getString(R.string.exo_controls_rewind_description), createBroadcastIntent(U, context, i2)));
        map.put(T, new NotificationCompat.Action(i7, context.getString(R.string.exo_controls_fastforward_description), createBroadcastIntent(T, context, i2)));
        map.put(R, new NotificationCompat.Action(i8, context.getString(R.string.exo_controls_previous_description), createBroadcastIntent(R, context, i2)));
        map.put(S, new NotificationCompat.Action(i9, context.getString(R.string.exo_controls_next_description), createBroadcastIntent(S, context, i2)));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            yhc yhcVar = this.r;
            if (yhcVar != null) {
                startOrUpdateNotification(yhcVar, null);
            }
        } else {
            if (i2 != 2) {
                return false;
            }
            yhc yhcVar2 = this.r;
            if (yhcVar2 != null && this.s && this.t == message.arg1) {
                startOrUpdateNotification(yhcVar2, (Bitmap) message.obj);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postStartOrUpdateNotification() {
        if (this.g.hasMessages(1)) {
            return;
        }
        this.g.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postUpdateNotificationBitmap(Bitmap bitmap, int i2) {
        this.g.obtainMessage(2, i2, -1, bitmap).sendToTarget();
    }

    private static void setLargeIcon(NotificationCompat.Builder builder, @l1b Bitmap bitmap) {
        builder.setLargeIcon(bitmap);
    }

    @nrf({"MissingPermission"})
    private void startOrUpdateNotification(yhc yhcVar, @l1b Bitmap bitmap) {
        boolean zM = m(yhcVar);
        NotificationCompat.Builder builderJ = j(yhcVar, this.p, zM, bitmap);
        this.p = builderJ;
        if (builderJ == null) {
            stopNotification(false);
            return;
        }
        Notification notificationBuild = builderJ.build();
        this.h.notify(this.c, notificationBuild);
        if (!this.s) {
            x8h.registerReceiverNotExported(this.a, this.k, this.i);
        }
        h hVar = this.e;
        if (hVar != null) {
            hVar.onNotificationPosted(this.c, notificationBuild, zM || !this.s);
        }
        this.s = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopNotification(boolean z) {
        if (this.s) {
            this.s = false;
            this.g.removeMessages(1);
            this.h.cancel(this.c);
            this.a.unregisterReceiver(this.k);
            h hVar = this.e;
            if (hVar != null) {
                hVar.onNotificationCancelled(this.c, z);
            }
        }
    }

    public final void invalidate() {
        if (this.s) {
            postStartOrUpdateNotification();
        }
    }

    @l1b
    public NotificationCompat.Builder j(yhc yhcVar, @l1b NotificationCompat.Builder builder, boolean z, @l1b Bitmap bitmap) {
        if (yhcVar.getPlaybackState() == 1 && yhcVar.isCommandAvailable(17) && yhcVar.getCurrentTimeline().isEmpty()) {
            this.q = null;
            return null;
        }
        List<String> listL = l(yhcVar);
        ArrayList arrayList = new ArrayList(listL.size());
        for (int i2 = 0; i2 < listL.size(); i2++) {
            String str = listL.get(i2);
            NotificationCompat.Action action = this.l.containsKey(str) ? this.l.get(str) : this.m.get(str);
            if (action != null) {
                arrayList.add(action);
            }
        }
        if (builder == null || !arrayList.equals(this.q)) {
            builder = new NotificationCompat.Builder(this.a, this.b);
            this.q = arrayList;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                builder.addAction((NotificationCompat.Action) arrayList.get(i3));
            }
        }
        builder.setStyle(new f(this.u, k(listL, yhcVar)));
        builder.setDeleteIntent(this.n);
        builder.setBadgeIconType(this.G).setOngoing(z).setColor(this.J).setColorized(this.H).setSmallIcon(this.K).setVisibility(this.L).setPriority(this.M).setDefaults(this.I);
        if (this.N && yhcVar.isCommandAvailable(16) && yhcVar.isPlaying() && !yhcVar.isPlayingAd() && !yhcVar.isCurrentMediaItemDynamic() && yhcVar.getPlaybackParameters().a == 1.0f) {
            builder.setWhen(System.currentTimeMillis() - yhcVar.getContentPosition()).setShowWhen(true).setUsesChronometer(true);
        } else {
            builder.setShowWhen(false).setUsesChronometer(false);
        }
        builder.setContentTitle(this.d.getCurrentContentTitle(yhcVar));
        builder.setContentText(this.d.getCurrentContentText(yhcVar));
        builder.setSubText(this.d.getCurrentSubText(yhcVar));
        if (bitmap == null) {
            InterfaceC0156e interfaceC0156e = this.d;
            int i4 = this.t + 1;
            this.t = i4;
            bitmap = interfaceC0156e.getCurrentLargeIcon(yhcVar, new b(i4));
        }
        setLargeIcon(builder, bitmap);
        builder.setContentIntent(this.d.createCurrentContentIntent(yhcVar));
        String str2 = this.O;
        if (str2 != null) {
            builder.setGroup(str2);
        }
        builder.setOnlyAlertOnce(true);
        return builder;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    public int[] k(List<String> list, yhc yhcVar) {
        int iIndexOf;
        int iIndexOf2;
        int i2;
        int iIndexOf3 = list.indexOf(Q);
        int iIndexOf4 = list.indexOf(P);
        if (this.x) {
            iIndexOf = list.indexOf(R);
        } else {
            iIndexOf = this.B ? list.indexOf(U) : -1;
        }
        if (this.y) {
            iIndexOf2 = list.indexOf(S);
        } else {
            iIndexOf2 = this.C ? list.indexOf(T) : -1;
        }
        int[] iArr = new int[3];
        int i3 = 0;
        if (iIndexOf != -1) {
            iArr[0] = iIndexOf;
            i3 = 1;
        }
        boolean zShouldShowPlayButton = x8h.shouldShowPlayButton(yhcVar, this.E);
        if (iIndexOf3 == -1 || zShouldShowPlayButton) {
            if (iIndexOf4 != -1 && zShouldShowPlayButton) {
                i2 = i3 + 1;
                iArr[i3] = iIndexOf4;
            }
            if (iIndexOf2 != -1) {
                iArr[i3] = iIndexOf2;
                i3++;
            }
            return Arrays.copyOf(iArr, i3);
        }
        i2 = i3 + 1;
        iArr[i3] = iIndexOf3;
        i3 = i2;
        if (iIndexOf2 != -1) {
            iArr[i3] = iIndexOf2;
            i3++;
        }
        return Arrays.copyOf(iArr, i3);
    }

    public List<String> l(yhc yhcVar) {
        boolean zIsCommandAvailable = yhcVar.isCommandAvailable(7);
        boolean zIsCommandAvailable2 = yhcVar.isCommandAvailable(11);
        boolean zIsCommandAvailable3 = yhcVar.isCommandAvailable(12);
        boolean zIsCommandAvailable4 = yhcVar.isCommandAvailable(9);
        ArrayList arrayList = new ArrayList();
        if (this.v && zIsCommandAvailable) {
            arrayList.add(R);
        }
        if (this.z && zIsCommandAvailable2) {
            arrayList.add(U);
        }
        if (this.D) {
            if (x8h.shouldShowPlayButton(yhcVar, this.E)) {
                arrayList.add(P);
            } else {
                arrayList.add(Q);
            }
        }
        if (this.A && zIsCommandAvailable3) {
            arrayList.add(T);
        }
        if (this.w && zIsCommandAvailable4) {
            arrayList.add(S);
        }
        d dVar = this.f;
        if (dVar != null) {
            arrayList.addAll(dVar.getCustomActions(yhcVar));
        }
        if (this.F) {
            arrayList.add(V);
        }
        return arrayList;
    }

    public boolean m(yhc yhcVar) {
        int playbackState = yhcVar.getPlaybackState();
        return (playbackState == 2 || playbackState == 3) && yhcVar.getPlayWhenReady();
    }

    public final void setBadgeIconType(int i2) {
        if (this.G == i2) {
            return;
        }
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException();
        }
        this.G = i2;
        invalidate();
    }

    public final void setColor(int i2) {
        if (this.J != i2) {
            this.J = i2;
            invalidate();
        }
    }

    public final void setColorized(boolean z) {
        if (this.H != z) {
            this.H = z;
            invalidate();
        }
    }

    public final void setDefaults(int i2) {
        if (this.I != i2) {
            this.I = i2;
            invalidate();
        }
    }

    public final void setMediaSessionToken(MediaSession.Token token) {
        if (Objects.equals(this.u, token)) {
            return;
        }
        this.u = token;
        invalidate();
    }

    public final void setPlayer(@l1b yhc yhcVar) {
        boolean z = true;
        r80.checkState(Looper.myLooper() == Looper.getMainLooper());
        if (yhcVar != null && yhcVar.getApplicationLooper() != Looper.getMainLooper()) {
            z = false;
        }
        r80.checkArgument(z);
        yhc yhcVar2 = this.r;
        if (yhcVar2 == yhcVar) {
            return;
        }
        if (yhcVar2 != null) {
            yhcVar2.removeListener(this.j);
            if (yhcVar == null) {
                stopNotification(false);
            }
        }
        this.r = yhcVar;
        if (yhcVar != null) {
            yhcVar.addListener(this.j);
            postStartOrUpdateNotification();
        }
    }

    public final void setPriority(int i2) {
        if (this.M == i2) {
            return;
        }
        if (i2 != -2 && i2 != -1 && i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException();
        }
        this.M = i2;
        invalidate();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        if (this.E != z) {
            this.E = z;
            invalidate();
        }
    }

    public final void setSmallIcon(@ui4 int i2) {
        if (this.K != i2) {
            this.K = i2;
            invalidate();
        }
    }

    public final void setUseChronometer(boolean z) {
        if (this.N != z) {
            this.N = z;
            invalidate();
        }
    }

    public final void setUseFastForwardAction(boolean z) {
        if (this.A != z) {
            this.A = z;
            invalidate();
        }
    }

    public final void setUseFastForwardActionInCompactView(boolean z) {
        if (this.C != z) {
            this.C = z;
            if (z) {
                this.y = false;
            }
            invalidate();
        }
    }

    public final void setUseNextAction(boolean z) {
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
    }

    public final void setUseNextActionInCompactView(boolean z) {
        if (this.y != z) {
            this.y = z;
            if (z) {
                this.C = false;
            }
            invalidate();
        }
    }

    public final void setUsePlayPauseActions(boolean z) {
        if (this.D != z) {
            this.D = z;
            invalidate();
        }
    }

    public final void setUsePreviousAction(boolean z) {
        if (this.v != z) {
            this.v = z;
            invalidate();
        }
    }

    public final void setUsePreviousActionInCompactView(boolean z) {
        if (this.x != z) {
            this.x = z;
            if (z) {
                this.B = false;
            }
            invalidate();
        }
    }

    public final void setUseRewindAction(boolean z) {
        if (this.z != z) {
            this.z = z;
            invalidate();
        }
    }

    public final void setUseRewindActionInCompactView(boolean z) {
        if (this.B != z) {
            this.B = z;
            if (z) {
                this.x = false;
            }
            invalidate();
        }
    }

    public final void setUseStopAction(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        invalidate();
    }

    public final void setVisibility(int i2) {
        if (this.L == i2) {
            return;
        }
        if (i2 != -1 && i2 != 0 && i2 != 1) {
            throw new IllegalStateException();
        }
        this.L = i2;
        invalidate();
    }

    public static class c {
        public final Context a;
        public final int b;
        public final String c;

        @l1b
        public h d;

        @l1b
        public d e;
        public InterfaceC0156e f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;

        @l1b
        public String r;

        @Deprecated
        public c(Context context, int i, String str, InterfaceC0156e interfaceC0156e) {
            this(context, i, str);
            this.f = interfaceC0156e;
        }

        public e build() {
            int i = this.g;
            if (i != 0) {
                r0b.createNotificationChannel(this.a, this.c, i, this.h, this.i);
            }
            return new e(this.a, this.c, this.b, this.f, this.d, this.e, this.j, this.l, this.m, this.n, this.k, this.o, this.p, this.q, this.r);
        }

        public c setChannelDescriptionResourceId(int i) {
            this.h = i;
            return this;
        }

        public c setChannelImportance(int i) {
            this.i = i;
            return this;
        }

        public c setChannelNameResourceId(int i) {
            this.g = i;
            return this;
        }

        public c setCustomActionReceiver(d dVar) {
            this.e = dVar;
            return this;
        }

        public c setFastForwardActionIconResourceId(int i) {
            this.o = i;
            return this;
        }

        public c setGroup(String str) {
            this.r = str;
            return this;
        }

        public c setMediaDescriptionAdapter(InterfaceC0156e interfaceC0156e) {
            this.f = interfaceC0156e;
            return this;
        }

        public c setNextActionIconResourceId(int i) {
            this.q = i;
            return this;
        }

        public c setNotificationListener(h hVar) {
            this.d = hVar;
            return this;
        }

        public c setPauseActionIconResourceId(int i) {
            this.m = i;
            return this;
        }

        public c setPlayActionIconResourceId(int i) {
            this.l = i;
            return this;
        }

        public c setPreviousActionIconResourceId(int i) {
            this.p = i;
            return this;
        }

        public c setRewindActionIconResourceId(int i) {
            this.k = i;
            return this;
        }

        public c setSmallIconResourceId(int i) {
            this.j = i;
            return this;
        }

        public c setStopActionIconResourceId(int i) {
            this.n = i;
            return this;
        }

        public c(Context context, @nu7(from = 1) int i, String str) {
            r80.checkArgument(i > 0);
            this.a = context;
            this.b = i;
            this.c = str;
            this.i = 2;
            this.f = new androidx.media3.ui.b(null);
            this.j = R.drawable.exo_notification_small_icon;
            this.l = R.drawable.exo_notification_play;
            this.m = R.drawable.exo_notification_pause;
            this.n = R.drawable.exo_notification_stop;
            this.k = R.drawable.exo_notification_rewind;
            this.o = R.drawable.exo_notification_fastforward;
            this.p = R.drawable.exo_notification_previous;
            this.q = R.drawable.exo_notification_next;
        }
    }
}
