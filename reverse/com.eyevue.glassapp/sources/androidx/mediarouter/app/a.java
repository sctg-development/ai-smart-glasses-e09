package androidx.mediarouter.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.R;
import defpackage.c7a;
import defpackage.hwb;
import defpackage.ro3;
import defpackage.w3b;
import defpackage.wja;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class a extends androidx.appcompat.app.d {
    public static final String j2 = "MediaRouteCtrlDialog";
    public static final int l2 = 500;
    public static final int n2 = 16908315;
    public static final int o2 = 16908314;
    public static final int p2 = 16908313;
    public Set<androidx.mediarouter.media.g.i> A1;
    public Set<androidx.mediarouter.media.g.i> B1;
    public Set<androidx.mediarouter.media.g.i> C1;
    public SeekBar D1;
    public q E1;
    public final androidx.mediarouter.media.g F;
    public androidx.mediarouter.media.g.i F1;
    public int G1;
    public final p H;
    public int H1;
    public int I1;
    public final int J1;
    public Map<androidx.mediarouter.media.g.i, SeekBar> K1;
    public final androidx.mediarouter.media.g.i L;
    public MediaControllerCompat L1;
    public Context M;
    public o M1;
    public boolean N;
    public PlaybackStateCompat N1;
    public MediaDescriptionCompat O1;
    public n P1;
    public boolean Q;
    public Bitmap Q1;
    public Uri R1;
    public boolean S1;
    public Bitmap T1;
    public int U1;
    public boolean V1;
    public boolean W1;
    public int X;
    public boolean X1;
    public View Y;
    public boolean Y1;
    public Button Z;
    public boolean Z1;
    public int a2;
    public int b2;
    public int c2;
    public Interpolator d2;
    public Interpolator e2;
    public Interpolator f2;
    public Button g1;
    public Interpolator g2;
    public ImageButton h1;
    public final AccessibilityManager h2;
    public ImageButton i1;
    public Runnable i2;
    public MediaRouteExpandCollapseButton j1;
    public FrameLayout k1;
    public LinearLayout l1;
    public FrameLayout m1;
    public FrameLayout n1;
    public ImageView o1;
    public TextView p1;
    public TextView q1;
    public TextView r1;
    public boolean s1;
    public LinearLayout t1;
    public RelativeLayout u1;
    public LinearLayout v1;
    public View w1;
    public OverlayListView x1;
    public r y1;
    public List<androidx.mediarouter.media.g.i> z1;
    public static final boolean k2 = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public static final int m2 = (int) TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: androidx.mediarouter.app.a$a, reason: collision with other inner class name */
    public class C0158a implements OverlayListView.a.InterfaceC0157a {
        public final /* synthetic */ androidx.mediarouter.media.g.i a;

        public C0158a(androidx.mediarouter.media.g.i iVar) {
            this.a = iVar;
        }

        @Override // androidx.mediarouter.app.OverlayListView.a.InterfaceC0157a
        public void onAnimationEnd() {
            a.this.C1.remove(this.a);
            a.this.y1.notifyDataSetChanged();
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.x1.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            a.this.r();
        }
    }

    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            a.this.h(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.q();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PendingIntent sessionActivity;
            MediaControllerCompat mediaControllerCompat = a.this.L1;
            if (mediaControllerCompat == null || (sessionActivity = mediaControllerCompat.getSessionActivity()) == null) {
                return;
            }
            try {
                sessionActivity.send();
                a.this.dismiss();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            boolean z = aVar.X1;
            aVar.X1 = !z;
            if (!z) {
                aVar.x1.setVisibility(0);
            }
            a.this.o();
            a.this.v(true);
        }
    }

    public class i implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ boolean a;

        public i(boolean z) {
            this.a = z;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.m1.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            a aVar = a.this;
            if (aVar.Y1) {
                aVar.Z1 = true;
            } else {
                aVar.w(this.a);
            }
        }
    }

    public class j extends Animation {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ View c;

        public j(int i, int i2, View view) {
            this.a = i;
            this.b = i2;
            this.c = view;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            int i = this.a;
            a.p(this.c, i - ((int) ((i - this.b) * f)));
        }
    }

    public class k implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Map a;
        public final /* synthetic */ Map b;

        public k(Map map, Map map2) {
            this.a = map;
            this.b = map2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.x1.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            a.this.e(this.a, this.b);
        }
    }

    public class l implements Animation.AnimationListener {
        public l() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            a.this.x1.startAnimationAll();
            a aVar = a.this;
            aVar.x1.postDelayed(aVar.i2, aVar.a2);
        }
    }

    public final class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackStateCompat playbackStateCompat;
            int id = view.getId();
            if (id == 16908313 || id == 16908314) {
                if (a.this.L.isSelected()) {
                    a.this.F.unselect(id == 16908313 ? 2 : 1);
                }
                a.this.dismiss();
                return;
            }
            if (id != R.id.mr_control_playback_ctrl) {
                if (id == R.id.mr_close) {
                    a.this.dismiss();
                    return;
                }
                return;
            }
            a aVar = a.this;
            if (aVar.L1 == null || (playbackStateCompat = aVar.N1) == null) {
                return;
            }
            int i = 0;
            int i2 = playbackStateCompat.getState() != 3 ? 0 : 1;
            if (i2 != 0 && a.this.k()) {
                a.this.L1.getTransportControls().pause();
                i = R.string.mr_controller_pause;
            } else if (i2 != 0 && a.this.m()) {
                a.this.L1.getTransportControls().stop();
                i = R.string.mr_controller_stop;
            } else if (i2 == 0 && a.this.l()) {
                a.this.L1.getTransportControls().play();
                i = R.string.mr_controller_play;
            }
            AccessibilityManager accessibilityManager = a.this.h2;
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || i == 0) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setPackageName(a.this.M.getPackageName());
            accessibilityEventObtain.setClassName(m.class.getName());
            accessibilityEventObtain.getText().add(a.this.M.getString(i));
            a.this.h2.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public class n extends AsyncTask<Void, Void, Bitmap> {
        public static final long f = 120;
        public final Bitmap a;
        public final Uri b;
        public int c;
        public long d;

        public n() {
            MediaDescriptionCompat mediaDescriptionCompat = a.this.O1;
            Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
            if (a.j(iconBitmap)) {
                Log.w("MediaRouteCtrlDialog", "Can't fetch the given art bitmap because it's already recycled.");
                iconBitmap = null;
            }
            this.a = iconBitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = a.this.O1;
            this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        }

        private InputStream openInputStreamByScheme(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if (ro3.t.equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = a.this.M.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                int i = a.m2;
                uRLConnectionOpenConnection.setConnectTimeout(i);
                uRLConnectionOpenConnection.setReadTimeout(i);
                inputStreamOpenInputStream = uRLConnectionOpenConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) throws Throwable {
            InputStream inputStreamOpenInputStreamByScheme;
            Bitmap bitmap = this.a;
            ?? r4 = 0;
            if (bitmap == null) {
                Uri uri = this.b;
                try {
                    if (uri != null) {
                        try {
                            inputStreamOpenInputStreamByScheme = openInputStreamByScheme(uri);
                            try {
                                if (inputStreamOpenInputStreamByScheme == null) {
                                    Log.w("MediaRouteCtrlDialog", "Unable to open: " + this.b);
                                    if (inputStreamOpenInputStreamByScheme != null) {
                                        try {
                                            inputStreamOpenInputStreamByScheme.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    return null;
                                }
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeStream(inputStreamOpenInputStreamByScheme, null, options);
                                if (options.outWidth == 0 || options.outHeight == 0) {
                                    try {
                                        inputStreamOpenInputStreamByScheme.close();
                                    } catch (IOException unused2) {
                                    }
                                    return null;
                                }
                                try {
                                    inputStreamOpenInputStreamByScheme.reset();
                                } catch (IOException unused3) {
                                    inputStreamOpenInputStreamByScheme.close();
                                    inputStreamOpenInputStreamByScheme = openInputStreamByScheme(this.b);
                                    if (inputStreamOpenInputStreamByScheme == null) {
                                        Log.w("MediaRouteCtrlDialog", "Unable to open: " + this.b);
                                        if (inputStreamOpenInputStreamByScheme != null) {
                                            try {
                                                inputStreamOpenInputStreamByScheme.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        return null;
                                    }
                                }
                                options.inJustDecodeBounds = false;
                                options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / a.this.i(options.outWidth, options.outHeight)));
                                if (isCancelled()) {
                                    try {
                                        inputStreamOpenInputStreamByScheme.close();
                                    } catch (IOException unused5) {
                                    }
                                    return null;
                                }
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStreamByScheme, null, options);
                                try {
                                    inputStreamOpenInputStreamByScheme.close();
                                } catch (IOException unused6) {
                                }
                                bitmap = bitmapDecodeStream;
                            } catch (IOException e) {
                                e = e;
                                Log.w("MediaRouteCtrlDialog", "Unable to open: " + this.b, e);
                                if (inputStreamOpenInputStreamByScheme != null) {
                                    try {
                                        inputStreamOpenInputStreamByScheme.close();
                                    } catch (IOException unused7) {
                                    }
                                }
                                bitmap = null;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            inputStreamOpenInputStreamByScheme = null;
                        } catch (Throwable th) {
                            th = th;
                            if (r4 != 0) {
                                try {
                                    r4.close();
                                } catch (IOException unused8) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        bitmap = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r4 = uri;
                }
            }
            if (a.j(bitmap)) {
                Log.w("MediaRouteCtrlDialog", "Can't use recycled bitmap: " + bitmap);
                return null;
            }
            if (bitmap != null && bitmap.getWidth() < bitmap.getHeight()) {
                hwb hwbVarGenerate = new hwb.b(bitmap).maximumColorCount(1).generate();
                this.c = hwbVarGenerate.getSwatches().isEmpty() ? 0 : hwbVarGenerate.getSwatches().get(0).getRgb();
            }
            return bitmap;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            a aVar = a.this;
            aVar.P1 = null;
            if (w3b.equals(aVar.Q1, this.a) && w3b.equals(a.this.R1, this.b)) {
                return;
            }
            a aVar2 = a.this;
            aVar2.Q1 = this.a;
            aVar2.T1 = bitmap;
            aVar2.R1 = this.b;
            aVar2.U1 = this.c;
            aVar2.S1 = true;
            a.this.s(SystemClock.uptimeMillis() - this.d > 120);
        }

        public Bitmap getIconBitmap() {
            return this.a;
        }

        public Uri getIconUri() {
            return this.b;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            this.d = SystemClock.uptimeMillis();
            a.this.g();
        }
    }

    public final class o extends MediaControllerCompat.Callback {
        public o() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            a.this.O1 = mediaMetadataCompat == null ? null : mediaMetadataCompat.getDescription();
            a.this.t();
            a.this.s(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            a aVar = a.this;
            aVar.N1 = playbackStateCompat;
            aVar.s(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionDestroyed() {
            a aVar = a.this;
            MediaControllerCompat mediaControllerCompat = aVar.L1;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.unregisterCallback(aVar.M1);
                a.this.L1 = null;
            }
        }
    }

    public final class p extends androidx.mediarouter.media.g.b {
        public p() {
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            a.this.s(true);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteUnselected(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            a.this.s(false);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteVolumeChanged(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            SeekBar seekBar = a.this.K1.get(iVar);
            int volume = iVar.getVolume();
            if (a.k2) {
                StringBuilder sb = new StringBuilder();
                sb.append("onRouteVolumeChanged(), route.getVolume:");
                sb.append(volume);
            }
            if (seekBar == null || a.this.F1 == iVar) {
                return;
            }
            seekBar.setProgress(volume);
        }
    }

    public class q implements SeekBar.OnSeekBarChangeListener {
        public final Runnable a = new RunnableC0159a();

        /* JADX INFO: renamed from: androidx.mediarouter.app.a$q$a, reason: collision with other inner class name */
        public class RunnableC0159a implements Runnable {
            public RunnableC0159a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                if (aVar.F1 != null) {
                    aVar.F1 = null;
                    if (aVar.V1) {
                        aVar.s(aVar.W1);
                    }
                }
            }
        }

        public q() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) seekBar.getTag();
                if (a.k2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onProgressChanged(): calling MediaRouter.RouteInfo.requestSetVolume(");
                    sb.append(i);
                    sb.append(wja.d);
                }
                iVar.requestSetVolume(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            a aVar = a.this;
            if (aVar.F1 != null) {
                aVar.D1.removeCallbacks(this.a);
            }
            a.this.F1 = (androidx.mediarouter.media.g.i) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            a.this.D1.postDelayed(this.a, 500L);
        }
    }

    public class r extends ArrayAdapter<androidx.mediarouter.media.g.i> {
        public final float a;

        public r(Context context, List<androidx.mediarouter.media.g.i> list) {
            super(context, 0, list);
            this.a = androidx.mediarouter.app.c.h(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
            } else {
                a.this.x(view);
            }
            androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) getItem(i);
            if (iVar != null) {
                boolean zIsEnabled = iVar.isEnabled();
                TextView textView = (TextView) view.findViewById(R.id.mr_name);
                textView.setEnabled(zIsEnabled);
                textView.setText(iVar.getName());
                MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
                androidx.mediarouter.app.c.s(viewGroup.getContext(), mediaRouteVolumeSlider, a.this.x1);
                mediaRouteVolumeSlider.setTag(iVar);
                a.this.K1.put(iVar, mediaRouteVolumeSlider);
                mediaRouteVolumeSlider.setHideThumb(!zIsEnabled);
                mediaRouteVolumeSlider.setEnabled(zIsEnabled);
                if (zIsEnabled) {
                    if (a.this.n(iVar)) {
                        mediaRouteVolumeSlider.setMax(iVar.getVolumeMax());
                        mediaRouteVolumeSlider.setProgress(iVar.getVolume());
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(a.this.E1);
                    } else {
                        mediaRouteVolumeSlider.setMax(100);
                        mediaRouteVolumeSlider.setProgress(100);
                        mediaRouteVolumeSlider.setEnabled(false);
                    }
                }
                ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(zIsEnabled ? 255 : (int) (this.a * 255.0f));
                ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(a.this.C1.contains(iVar) ? 4 : 0);
                Set<androidx.mediarouter.media.g.i> set = a.this.A1;
                if (set != null && set.contains(iVar)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    alphaAnimation.setDuration(0L);
                    alphaAnimation.setFillEnabled(true);
                    alphaAnimation.setFillAfter(true);
                    view.clearAnimation();
                    view.startAnimation(alphaAnimation);
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return false;
        }
    }

    public a(Context context) {
        this(context, 0);
    }

    private void animateGroupListItems(Map<androidx.mediarouter.media.g.i, Rect> map, Map<androidx.mediarouter.media.g.i, BitmapDrawable> map2) {
        this.x1.setEnabled(false);
        this.x1.requestLayout();
        this.Y1 = true;
        this.x1.getViewTreeObserver().addOnGlobalLayoutListener(new k(map, map2));
    }

    private void animateLayoutHeight(View view, int i2) {
        j jVar = new j(getLayoutHeight(view), i2, view);
        jVar.setDuration(this.a2);
        jVar.setInterpolator(this.d2);
        view.startAnimation(jVar);
    }

    private boolean canShowPlaybackControlLayout() {
        return this.Y == null && !(this.O1 == null && this.N1 == null);
    }

    private void fadeInAddedRoutes() {
        c cVar = new c();
        int firstVisiblePosition = this.x1.getFirstVisiblePosition();
        boolean z = false;
        for (int i2 = 0; i2 < this.x1.getChildCount(); i2++) {
            View childAt = this.x1.getChildAt(i2);
            if (this.A1.contains((androidx.mediarouter.media.g.i) this.y1.getItem(firstVisiblePosition + i2))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(this.b2);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z) {
                    alphaAnimation.setAnimationListener(cVar);
                    z = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }

    private static int getLayoutHeight(View view) {
        return view.getLayoutParams().height;
    }

    private int getMainControllerHeight(boolean z) {
        if (!z && this.v1.getVisibility() != 0) {
            return 0;
        }
        int paddingTop = this.t1.getPaddingTop() + this.t1.getPaddingBottom();
        if (z) {
            paddingTop += this.u1.getMeasuredHeight();
        }
        if (this.v1.getVisibility() == 0) {
            paddingTop += this.v1.getMeasuredHeight();
        }
        return (z && this.v1.getVisibility() == 0) ? this.w1.getMeasuredHeight() + paddingTop : paddingTop;
    }

    private boolean isIconChanged() {
        MediaDescriptionCompat mediaDescriptionCompat = this.O1;
        Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.O1;
        Uri iconUri = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        n nVar = this.P1;
        Bitmap iconBitmap2 = nVar == null ? this.Q1 : nVar.getIconBitmap();
        n nVar2 = this.P1;
        Uri iconUri2 = nVar2 == null ? this.R1 : nVar2.getIconUri();
        if (iconBitmap2 != iconBitmap) {
            return true;
        }
        return iconBitmap2 == null && !uriEquals(iconUri2, iconUri);
    }

    public static boolean j(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    public static void p(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    private void rebuildVolumeGroupList(boolean z) {
        List<androidx.mediarouter.media.g.i> memberRoutes = this.L.getMemberRoutes();
        if (memberRoutes.isEmpty()) {
            this.z1.clear();
            this.y1.notifyDataSetChanged();
            return;
        }
        if (c7a.listUnorderedEquals(this.z1, memberRoutes)) {
            this.y1.notifyDataSetChanged();
            return;
        }
        HashMap itemBoundMap = z ? c7a.getItemBoundMap(this.x1, this.y1) : null;
        HashMap itemBitmapMap = z ? c7a.getItemBitmapMap(this.M, this.x1, this.y1) : null;
        this.A1 = c7a.getItemsAdded(this.z1, memberRoutes);
        this.B1 = c7a.getItemsRemoved(this.z1, memberRoutes);
        this.z1.addAll(0, this.A1);
        this.z1.removeAll(this.B1);
        this.y1.notifyDataSetChanged();
        if (z && this.X1 && this.A1.size() + this.B1.size() > 0) {
            animateGroupListItems(itemBoundMap, itemBitmapMap);
        } else {
            this.A1 = null;
            this.B1 = null;
        }
    }

    private void setMediaSession(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.L1;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(this.M1);
            this.L1 = null;
        }
        if (token != null && this.Q) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.M, token);
            this.L1 = mediaControllerCompat2;
            mediaControllerCompat2.registerCallback(this.M1);
            MediaMetadataCompat metadata = this.L1.getMetadata();
            this.O1 = metadata != null ? metadata.getDescription() : null;
            this.N1 = this.L1.getPlaybackState();
            t();
            s(false);
        }
    }

    private void updateMediaControlVisibility(boolean z) {
        int i2 = 0;
        this.w1.setVisibility((this.v1.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.t1;
        if (this.v1.getVisibility() == 8 && !z) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    private void updatePlaybackControlLayout() {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        PlaybackStateCompat playbackStateCompat;
        boolean z3;
        Context context;
        int i4;
        int i5;
        if (canShowPlaybackControlLayout()) {
            MediaDescriptionCompat mediaDescriptionCompat = this.O1;
            CharSequence title = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getTitle();
            boolean zIsEmpty = TextUtils.isEmpty(title);
            MediaDescriptionCompat mediaDescriptionCompat2 = this.O1;
            CharSequence subtitle = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getSubtitle() : null;
            boolean zIsEmpty2 = TextUtils.isEmpty(subtitle);
            boolean z4 = true;
            if (this.L.getPresentationDisplayId() != -1) {
                this.p1.setText(R.string.mr_controller_casting_screen);
            } else {
                PlaybackStateCompat playbackStateCompat2 = this.N1;
                if (playbackStateCompat2 != null && playbackStateCompat2.getState() != 0) {
                    if (zIsEmpty && zIsEmpty2) {
                        this.p1.setText(R.string.mr_controller_no_info_available);
                    } else {
                        if (zIsEmpty) {
                            z = false;
                        } else {
                            this.p1.setText(title);
                            z = true;
                        }
                        if (zIsEmpty2) {
                            z2 = false;
                        } else {
                            this.q1.setText(subtitle);
                            z2 = true;
                        }
                    }
                    TextView textView = this.p1;
                    if (z) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    textView.setVisibility(i2);
                    TextView textView2 = this.q1;
                    if (z2) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    textView2.setVisibility(i3);
                    playbackStateCompat = this.N1;
                    if (playbackStateCompat != null) {
                        if (playbackStateCompat.getState() != 6 || this.N1.getState() == 3) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        context = this.h1.getContext();
                        if (!z3 && k()) {
                            i4 = R.attr.mediaRoutePauseDrawable;
                            i5 = R.string.mr_controller_pause;
                        } else if (!z3 && m()) {
                            i4 = R.attr.mediaRouteStopDrawable;
                            i5 = R.string.mr_controller_stop;
                        } else if (z3 && l()) {
                            i4 = R.attr.mediaRoutePlayDrawable;
                            i5 = R.string.mr_controller_play;
                        } else {
                            i4 = 0;
                            i5 = 0;
                            z4 = false;
                        }
                        this.h1.setVisibility(z4 ? 0 : 8);
                        if (z4) {
                            this.h1.setImageResource(androidx.mediarouter.app.c.m(context, i4));
                            this.h1.setContentDescription(context.getResources().getText(i5));
                        }
                    }
                }
                this.p1.setText(R.string.mr_controller_no_media_selected);
            }
            z = true;
            z2 = false;
            TextView textView3 = this.p1;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView3.setVisibility(i2);
            TextView textView4 = this.q1;
            if (z2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            textView4.setVisibility(i3);
            playbackStateCompat = this.N1;
            if (playbackStateCompat != null) {
                if (playbackStateCompat.getState() != 6) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                context = this.h1.getContext();
                if (!z3) {
                    if (!z3) {
                        if (z3) {
                            i4 = 0;
                            i5 = 0;
                            z4 = false;
                        } else {
                            i4 = 0;
                            i5 = 0;
                            z4 = false;
                        }
                    } else if (z3) {
                        i4 = 0;
                        i5 = 0;
                        z4 = false;
                    } else {
                        i4 = 0;
                        i5 = 0;
                        z4 = false;
                    }
                } else if (!z3) {
                    if (z3) {
                        i4 = 0;
                        i5 = 0;
                        z4 = false;
                    } else {
                        i4 = 0;
                        i5 = 0;
                        z4 = false;
                    }
                } else if (z3) {
                    i4 = 0;
                    i5 = 0;
                    z4 = false;
                } else {
                    i4 = 0;
                    i5 = 0;
                    z4 = false;
                }
                this.h1.setVisibility(z4 ? 0 : 8);
                if (z4) {
                    this.h1.setImageResource(androidx.mediarouter.app.c.m(context, i4));
                    this.h1.setContentDescription(context.getResources().getText(i5));
                }
            }
        }
    }

    private void updateVolumeControlLayout() {
        if (!n(this.L)) {
            this.v1.setVisibility(8);
        } else if (this.v1.getVisibility() == 8) {
            this.v1.setVisibility(0);
            this.D1.setMax(this.L.getVolumeMax());
            this.D1.setProgress(this.L.getVolume());
            this.j1.setVisibility(this.L.isGroup() ? 0 : 8);
        }
    }

    private static boolean uriEquals(Uri uri, Uri uri2) {
        if (uri == null || !uri.equals(uri2)) {
            return uri == null && uri2 == null;
        }
        return true;
    }

    public void e(Map<androidx.mediarouter.media.g.i, Rect> map, Map<androidx.mediarouter.media.g.i, BitmapDrawable> map2) {
        OverlayListView.a animationEndListener;
        Set<androidx.mediarouter.media.g.i> set = this.A1;
        if (set == null || this.B1 == null) {
            return;
        }
        int size = set.size() - this.B1.size();
        l lVar = new l();
        int firstVisiblePosition = this.x1.getFirstVisiblePosition();
        boolean z = false;
        for (int i2 = 0; i2 < this.x1.getChildCount(); i2++) {
            View childAt = this.x1.getChildAt(i2);
            androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) this.y1.getItem(firstVisiblePosition + i2);
            Rect rect = map.get(iVar);
            int top = childAt.getTop();
            int i3 = rect != null ? rect.top : (this.H1 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            Set<androidx.mediarouter.media.g.i> set2 = this.A1;
            if (set2 != null && set2.contains(iVar)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(this.b2);
                animationSet.addAnimation(alphaAnimation);
                i3 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i3 - top, 0.0f);
            translateAnimation.setDuration(this.a2);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(this.d2);
            if (!z) {
                animationSet.setAnimationListener(lVar);
                z = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(iVar);
            map2.remove(iVar);
        }
        for (Map.Entry<androidx.mediarouter.media.g.i, BitmapDrawable> entry : map2.entrySet()) {
            androidx.mediarouter.media.g.i key = entry.getKey();
            BitmapDrawable value = entry.getValue();
            Rect rect2 = map.get(key);
            if (this.B1.contains(key)) {
                animationEndListener = new OverlayListView.a(value, rect2).setAlphaAnimation(1.0f, 0.0f).setDuration(this.c2).setInterpolator(this.d2);
            } else {
                animationEndListener = new OverlayListView.a(value, rect2).setTranslateYAnimation(this.H1 * size).setDuration(this.a2).setInterpolator(this.d2).setAnimationEndListener(new C0158a(key));
                this.C1.add(key);
            }
            this.x1.addOverlayObject(animationEndListener);
        }
    }

    public void f(boolean z) {
        Set<androidx.mediarouter.media.g.i> set;
        int firstVisiblePosition = this.x1.getFirstVisiblePosition();
        for (int i2 = 0; i2 < this.x1.getChildCount(); i2++) {
            View childAt = this.x1.getChildAt(i2);
            androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) this.y1.getItem(firstVisiblePosition + i2);
            if (!z || (set = this.A1) == null || !set.contains(iVar)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        this.x1.stopAnimationAll();
        if (z) {
            return;
        }
        h(false);
    }

    public void g() {
        this.S1 = false;
        this.T1 = null;
        this.U1 = 0;
    }

    public View getMediaControlView() {
        return this.Y;
    }

    public MediaSessionCompat.Token getMediaSession() {
        MediaControllerCompat mediaControllerCompat = this.L1;
        if (mediaControllerCompat == null) {
            return null;
        }
        return mediaControllerCompat.getSessionToken();
    }

    public androidx.mediarouter.media.g.i getRoute() {
        return this.L;
    }

    public void h(boolean z) {
        this.A1 = null;
        this.B1 = null;
        this.Y1 = false;
        if (this.Z1) {
            this.Z1 = false;
            v(z);
        }
        this.x1.setEnabled(true);
    }

    public int i(int i2, int i3) {
        return i2 >= i3 ? (int) (((this.X * i3) / i2) + 0.5f) : (int) (((this.X * 9.0f) / 16.0f) + 0.5f);
    }

    public boolean isVolumeControlEnabled() {
        return this.s1;
    }

    public boolean k() {
        return (this.N1.getActions() & 514) != 0;
    }

    public boolean l() {
        return (this.N1.getActions() & 516) != 0;
    }

    public boolean m() {
        return (this.N1.getActions() & 1) != 0;
    }

    public boolean n(androidx.mediarouter.media.g.i iVar) {
        return this.s1 && iVar.getVolumeHandling() == 1;
    }

    public void o() {
        this.d2 = this.X1 ? this.e2 : this.f2;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q = true;
        this.F.addCallback(androidx.mediarouter.media.f.d, this.H, 2);
        setMediaSession(this.F.getMediaSessionToken());
    }

    @Override // androidx.appcompat.app.d, defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(16908315).setVisibility(8);
        m mVar = new m();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.k1 = frameLayout;
        frameLayout.setOnClickListener(new e());
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.l1 = linearLayout;
        linearLayout.setOnClickListener(new f());
        int iD = androidx.mediarouter.app.c.d(this.M);
        Button button = (Button) findViewById(16908314);
        this.Z = button;
        button.setText(R.string.mr_controller_disconnect);
        this.Z.setTextColor(iD);
        this.Z.setOnClickListener(mVar);
        Button button2 = (Button) findViewById(16908313);
        this.g1 = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.g1.setTextColor(iD);
        this.g1.setOnClickListener(mVar);
        this.r1 = (TextView) findViewById(R.id.mr_name);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_close);
        this.i1 = imageButton;
        imageButton.setOnClickListener(mVar);
        this.n1 = (FrameLayout) findViewById(R.id.mr_custom_control);
        this.m1 = (FrameLayout) findViewById(R.id.mr_default_control);
        g gVar = new g();
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.o1 = imageView;
        imageView.setOnClickListener(gVar);
        findViewById(R.id.mr_control_title_container).setOnClickListener(gVar);
        this.t1 = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.w1 = findViewById(R.id.mr_control_divider);
        this.u1 = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.p1 = (TextView) findViewById(R.id.mr_control_title);
        this.q1 = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.h1 = imageButton2;
        imageButton2.setOnClickListener(mVar);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.v1 = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.D1 = seekBar;
        seekBar.setTag(this.L);
        q qVar = new q();
        this.E1 = qVar;
        this.D1.setOnSeekBarChangeListener(qVar);
        this.x1 = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.z1 = new ArrayList();
        r rVar = new r(this.x1.getContext(), this.z1);
        this.y1 = rVar;
        this.x1.setAdapter((ListAdapter) rVar);
        this.C1 = new HashSet();
        androidx.mediarouter.app.c.q(this.M, this.t1, this.x1, this.L.isGroup());
        androidx.mediarouter.app.c.s(this.M, (MediaRouteVolumeSlider) this.D1, this.t1);
        HashMap map = new HashMap();
        this.K1 = map;
        map.put(this.L, this.D1);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.j1 = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.setOnClickListener(new h());
        o();
        this.a2 = this.M.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.b2 = this.M.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.c2 = this.M.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        View viewOnCreateMediaControlView = onCreateMediaControlView(bundle);
        this.Y = viewOnCreateMediaControlView;
        if (viewOnCreateMediaControlView != null) {
            this.n1.addView(viewOnCreateMediaControlView);
            this.n1.setVisibility(0);
        }
        this.N = true;
        u();
    }

    public View onCreateMediaControlView(Bundle bundle) {
        return null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.F.removeCallback(this.H);
        setMediaSession(null);
        this.Q = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.app.d, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 25 && i2 != 24) {
            return super.onKeyDown(i2, keyEvent);
        }
        this.L.requestUpdateVolume(i2 == 25 ? -1 : 1);
        return true;
    }

    @Override // androidx.appcompat.app.d, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 == 25 || i2 == 24) {
            return true;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    public void q() {
        f(true);
        this.x1.requestLayout();
        this.x1.getViewTreeObserver().addOnGlobalLayoutListener(new b());
    }

    public void r() {
        Set<androidx.mediarouter.media.g.i> set = this.A1;
        if (set == null || set.size() == 0) {
            h(true);
        } else {
            fadeInAddedRoutes();
        }
    }

    public void s(boolean z) {
        if (this.F1 != null) {
            this.V1 = true;
            this.W1 = z | this.W1;
            return;
        }
        this.V1 = false;
        this.W1 = false;
        if (!this.L.isSelected() || this.L.isDefaultOrBluetooth()) {
            dismiss();
            return;
        }
        if (this.N) {
            this.r1.setText(this.L.getName());
            this.Z.setVisibility(this.L.canDisconnect() ? 0 : 8);
            if (this.Y == null && this.S1) {
                if (j(this.T1)) {
                    Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.T1);
                } else {
                    this.o1.setImageBitmap(this.T1);
                    this.o1.setBackgroundColor(this.U1);
                }
                g();
            }
            updateVolumeControlLayout();
            updatePlaybackControlLayout();
            v(z);
        }
    }

    public void setVolumeControlEnabled(boolean z) {
        if (this.s1 != z) {
            this.s1 = z;
            if (this.N) {
                s(false);
            }
        }
    }

    public void t() {
        if (this.Y == null && isIconChanged()) {
            n nVar = this.P1;
            if (nVar != null) {
                nVar.cancel(true);
            }
            n nVar2 = new n();
            this.P1 = nVar2;
            nVar2.execute(new Void[0]);
        }
    }

    public void u() {
        int dialogWidth = c7a.getDialogWidth(this.M);
        getWindow().setLayout(dialogWidth, -2);
        View decorView = getWindow().getDecorView();
        this.X = (dialogWidth - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = this.M.getResources();
        this.G1 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.H1 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.I1 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.Q1 = null;
        this.R1 = null;
        t();
        s(false);
    }

    public void v(boolean z) {
        this.m1.requestLayout();
        this.m1.getViewTreeObserver().addOnGlobalLayoutListener(new i(z));
    }

    public void w(boolean z) {
        int i2;
        Bitmap bitmap;
        int layoutHeight = getLayoutHeight(this.t1);
        p(this.t1, -1);
        updateMediaControlVisibility(canShowPlaybackControlLayout());
        View decorView = getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(getWindow().getAttributes().width, 1073741824), 0);
        p(this.t1, layoutHeight);
        if (this.Y == null && (this.o1.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) this.o1.getDrawable()).getBitmap()) != null) {
            i2 = i(bitmap.getWidth(), bitmap.getHeight());
            this.o1.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        } else {
            i2 = 0;
        }
        int mainControllerHeight = getMainControllerHeight(canShowPlaybackControlLayout());
        int size = this.z1.size();
        int size2 = this.L.isGroup() ? this.H1 * this.L.getMemberRoutes().size() : 0;
        if (size > 0) {
            size2 += this.J1;
        }
        int iMin = Math.min(size2, this.I1);
        if (!this.X1) {
            iMin = 0;
        }
        int iMax = Math.max(i2, iMin) + mainControllerHeight;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (this.l1.getMeasuredHeight() - this.m1.getMeasuredHeight());
        if (this.Y != null || i2 <= 0 || iMax > iHeight) {
            if (getLayoutHeight(this.x1) + this.t1.getMeasuredHeight() >= this.m1.getMeasuredHeight()) {
                this.o1.setVisibility(8);
            }
            iMax = iMin + mainControllerHeight;
            i2 = 0;
        } else {
            this.o1.setVisibility(0);
            p(this.o1, i2);
        }
        if (!canShowPlaybackControlLayout() || iMax > iHeight) {
            this.u1.setVisibility(8);
        } else {
            this.u1.setVisibility(0);
        }
        updateMediaControlVisibility(this.u1.getVisibility() == 0);
        int mainControllerHeight2 = getMainControllerHeight(this.u1.getVisibility() == 0);
        int iMax2 = Math.max(i2, iMin) + mainControllerHeight2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        this.t1.clearAnimation();
        this.x1.clearAnimation();
        this.m1.clearAnimation();
        if (z) {
            animateLayoutHeight(this.t1, mainControllerHeight2);
            animateLayoutHeight(this.x1, iMin);
            animateLayoutHeight(this.m1, iHeight);
        } else {
            p(this.t1, mainControllerHeight2);
            p(this.x1, iMin);
            p(this.m1, iHeight);
        }
        p(this.k1, rect.height());
        rebuildVolumeGroupList(z);
    }

    public void x(View view) {
        p((LinearLayout) view.findViewById(R.id.volume_item_container), this.H1);
        View viewFindViewById = view.findViewById(R.id.mr_volume_item_icon);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int i2 = this.G1;
        layoutParams.width = i2;
        layoutParams.height = i2;
        viewFindViewById.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, int i2) {
        Context contextB = androidx.mediarouter.app.c.b(context, i2, true);
        super(contextB, androidx.mediarouter.app.c.c(contextB));
        this.s1 = true;
        this.i2 = new d();
        this.M = getContext();
        this.M1 = new o();
        androidx.mediarouter.media.g gVar = androidx.mediarouter.media.g.getInstance(this.M);
        this.F = gVar;
        this.H = new p();
        this.L = gVar.getSelectedRoute();
        setMediaSession(gVar.getMediaSessionToken());
        this.J1 = this.M.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.h2 = (AccessibilityManager) this.M.getSystemService("accessibility");
        this.e2 = AnimationUtils.loadInterpolator(contextB, R.interpolator.mr_linear_out_slow_in);
        this.f2 = AnimationUtils.loadInterpolator(contextB, R.interpolator.mr_fast_out_slow_in);
        this.g2 = new AccelerateDecelerateInterpolator();
    }
}
