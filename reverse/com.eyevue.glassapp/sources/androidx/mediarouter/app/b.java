package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.R;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c7a;
import defpackage.em1;
import defpackage.fpd;
import defpackage.hwb;
import defpackage.i20;
import defpackage.kya;
import defpackage.ro3;
import defpackage.smd;
import defpackage.w3b;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class b extends i20 {
    public static final String I1 = "MediaRouteCtrlDialog";
    public static final boolean J1 = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public static final int K1 = 300;
    public static final int L1 = 30000;
    public static final int M1 = 500;
    public static final int N1 = 1;
    public static final int O1 = 2;
    public static final int P1 = -1;
    public static final int Q1 = 0;
    public static final int R1 = 1;
    public static final int S1 = 10;
    public e A1;
    public MediaDescriptionCompat B1;
    public androidx.mediarouter.media.f C;
    public d C1;
    public Bitmap D1;
    public Uri E1;
    public androidx.mediarouter.media.g.i F;
    public boolean F1;
    public Bitmap G1;
    public final List<androidx.mediarouter.media.g.i> H;
    public int H1;
    public final List<androidx.mediarouter.media.g.i> L;
    public final List<androidx.mediarouter.media.g.i> M;
    public final List<androidx.mediarouter.media.g.i> N;
    public Context Q;
    public boolean X;
    public boolean Y;
    public long Z;
    public final androidx.mediarouter.media.g f;
    public final Handler g1;
    public RecyclerView h1;
    public h i1;
    public j j1;
    public Map<String, f> k1;
    public androidx.mediarouter.media.g.i l1;
    public final g m;
    public Map<String, Integer> m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public ImageButton r1;
    public Button s1;
    public ImageView t1;
    public View u1;
    public ImageView v1;
    public TextView w1;
    public TextView x1;
    public String y1;
    public MediaControllerCompat z1;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                b.this.k();
                return;
            }
            if (i != 2) {
                return;
            }
            b bVar = b.this;
            if (bVar.l1 != null) {
                bVar.l1 = null;
                bVar.l();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0160b implements View.OnClickListener {
        public ViewOnClickListenerC0160b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.F.isSelected()) {
                b.this.f.unselect(2);
            }
            b.this.dismiss();
        }
    }

    public class d extends AsyncTask<Void, Void, Bitmap> {
        public final Bitmap a;
        public final Uri b;
        public int c;

        public d() {
            MediaDescriptionCompat mediaDescriptionCompat = b.this.B1;
            Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
            if (b.e(iconBitmap)) {
                Log.w("MediaRouteCtrlDialog", "Can't fetch the given art bitmap because it's already recycled.");
                iconBitmap = null;
            }
            this.a = iconBitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = b.this.B1;
            this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        }

        private InputStream openInputStreamByScheme(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if (ro3.t.equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = b.this.Q.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(30000);
                uRLConnectionOpenConnection.setReadTimeout(30000);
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
                                options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / b.this.Q.getResources().getDimensionPixelSize(R.dimen.mr_cast_meta_art_size)));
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
            if (b.e(bitmap)) {
                Log.w("MediaRouteCtrlDialog", "Can't use recycled bitmap: " + bitmap);
                return null;
            }
            if (bitmap != null && bitmap.getWidth() < bitmap.getHeight()) {
                hwb hwbVarGenerate = new hwb.b(bitmap).maximumColorCount(1).generate();
                this.c = hwbVarGenerate.getSwatches().isEmpty() ? 0 : hwbVarGenerate.getSwatches().get(0).getRgb();
            }
            return bitmap;
        }

        public Bitmap b() {
            return this.a;
        }

        public Uri c() {
            return this.b;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            b bVar = b.this;
            bVar.C1 = null;
            if (w3b.equals(bVar.D1, this.a) && w3b.equals(b.this.E1, this.b)) {
                return;
            }
            b bVar2 = b.this;
            bVar2.D1 = this.a;
            bVar2.G1 = bitmap;
            bVar2.E1 = this.b;
            bVar2.H1 = this.c;
            bVar2.F1 = true;
            bVar2.i();
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            b.this.c();
        }
    }

    public final class e extends MediaControllerCompat.Callback {
        public e() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            b.this.B1 = mediaMetadataCompat == null ? null : mediaMetadataCompat.getDescription();
            b.this.f();
            b.this.i();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionDestroyed() {
            b bVar = b.this;
            MediaControllerCompat mediaControllerCompat = bVar.z1;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.unregisterCallback(bVar.A1);
                b.this.z1 = null;
            }
        }
    }

    public abstract class f extends RecyclerView.ViewHolder {
        public androidx.mediarouter.media.g.i a;
        public final ImageButton b;
        public final MediaRouteVolumeSlider c;

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = b.this;
                if (bVar.l1 != null) {
                    bVar.g1.removeMessages(2);
                }
                f fVar = f.this;
                b.this.l1 = fVar.a;
                boolean zIsActivated = view.isActivated();
                boolean z = !zIsActivated;
                int iB = !zIsActivated ? 0 : f.this.b();
                f.this.c(z);
                f.this.c.setProgress(iB);
                f.this.a.requestSetVolume(iB);
                b.this.g1.sendEmptyMessageDelayed(2, 500L);
            }
        }

        public f(View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
            super(view);
            this.b = imageButton;
            this.c = mediaRouteVolumeSlider;
            imageButton.setImageDrawable(androidx.mediarouter.app.c.i(b.this.Q));
            androidx.mediarouter.app.c.r(b.this.Q, mediaRouteVolumeSlider);
        }

        @em1
        public void a(androidx.mediarouter.media.g.i iVar) {
            this.a = iVar;
            int volume = iVar.getVolume();
            this.b.setActivated(volume == 0);
            this.b.setOnClickListener(new a());
            this.c.setTag(this.a);
            this.c.setMax(iVar.getVolumeMax());
            this.c.setProgress(volume);
            this.c.setOnSeekBarChangeListener(b.this.j1);
        }

        public int b() {
            Integer num = b.this.m1.get(this.a.getId());
            if (num == null) {
                return 1;
            }
            return Math.max(1, num.intValue());
        }

        public void c(boolean z) {
            if (this.b.isActivated() == z) {
                return;
            }
            this.b.setActivated(z);
            if (z) {
                b.this.m1.put(this.a.getId(), Integer.valueOf(this.c.getProgress()));
            } else {
                b.this.m1.remove(this.a.getId());
            }
        }

        public void d() {
            int volume = this.a.getVolume();
            c(volume == 0);
            this.c.setProgress(volume);
        }
    }

    public final class g extends androidx.mediarouter.media.g.b {
        public g() {
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteAdded(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            b.this.k();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            androidx.mediarouter.media.g.i.a dynamicGroupState;
            if (iVar == b.this.F && iVar.getDynamicGroupController() != null) {
                for (androidx.mediarouter.media.g.i iVar2 : iVar.getProvider().getRoutes()) {
                    if (!b.this.F.getMemberRoutes().contains(iVar2) && (dynamicGroupState = b.this.F.getDynamicGroupState(iVar2)) != null && dynamicGroupState.isGroupable() && !b.this.L.contains(iVar2)) {
                        b.this.l();
                        b.this.j();
                        return;
                    }
                }
            }
            b.this.k();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteRemoved(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            b.this.k();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteSelected(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            b bVar = b.this;
            bVar.F = iVar;
            bVar.n1 = false;
            bVar.l();
            b.this.j();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteUnselected(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            b.this.k();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteVolumeChanged(androidx.mediarouter.media.g gVar, androidx.mediarouter.media.g.i iVar) {
            f fVar;
            int volume = iVar.getVolume();
            if (b.J1) {
                StringBuilder sb = new StringBuilder();
                sb.append("onRouteVolumeChanged(), route.getVolume:");
                sb.append(volume);
            }
            b bVar = b.this;
            if (bVar.l1 == iVar || (fVar = bVar.k1.get(iVar.getId())) == null) {
                return;
            }
            fVar.d();
        }
    }

    public final class h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int k = 1;
        public static final int l = 2;
        public static final int m = 3;
        public static final int n = 4;
        public final LayoutInflater b;
        public final Drawable c;
        public final Drawable d;
        public final Drawable e;
        public final Drawable f;
        public f g;
        public final int h;
        public final ArrayList<f> a = new ArrayList<>();
        public final Interpolator i = new AccelerateDecelerateInterpolator();

        public class a extends Animation {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ View c;

            public a(int i, int i2, View view) {
                this.a = i;
                this.b = i2;
                this.c = view;
            }

            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int i = this.a;
                int i2 = this.b;
                b.g(this.c, i2 + ((int) ((i - i2) * f)));
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.b$h$b, reason: collision with other inner class name */
        public class AnimationAnimationListenerC0161b implements Animation.AnimationListener {
            public AnimationAnimationListenerC0161b() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                b bVar = b.this;
                bVar.o1 = false;
                bVar.l();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                b.this.o1 = true;
            }
        }

        public class c extends RecyclerView.ViewHolder {
            public final View a;
            public final ImageView b;
            public final ProgressBar c;
            public final TextView d;
            public final float e;
            public androidx.mediarouter.media.g.i f;

            public class a implements View.OnClickListener {
                public a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    c cVar = c.this;
                    b.this.f.transferToRoute(cVar.f);
                    c.this.b.setVisibility(4);
                    c.this.c.setVisibility(0);
                }
            }

            public c(View view) {
                super(view);
                this.a = view;
                this.b = (ImageView) view.findViewById(R.id.mr_cast_group_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_group_progress_bar);
                this.c = progressBar;
                this.d = (TextView) view.findViewById(R.id.mr_cast_group_name);
                this.e = androidx.mediarouter.app.c.h(b.this.Q);
                androidx.mediarouter.app.c.p(b.this.Q, progressBar);
            }

            private boolean isEnabled(androidx.mediarouter.media.g.i iVar) {
                List<androidx.mediarouter.media.g.i> memberRoutes = b.this.F.getMemberRoutes();
                return (memberRoutes.size() == 1 && memberRoutes.get(0) == iVar) ? false : true;
            }

            public void a(f fVar) {
                androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) fVar.getData();
                this.f = iVar;
                this.b.setVisibility(0);
                this.c.setVisibility(4);
                this.a.setAlpha(isEnabled(iVar) ? 1.0f : this.e);
                this.a.setOnClickListener(new a());
                this.b.setImageDrawable(h.this.b(iVar));
                this.d.setText(iVar.getName());
            }
        }

        public class d extends f {
            public final TextView e;
            public final int f;

            public d(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.e = (TextView) view.findViewById(R.id.mr_group_volume_route_name);
                Resources resources = b.this.Q.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
                this.f = (int) typedValue.getDimension(displayMetrics);
            }

            public void e(f fVar) {
                b.g(this.itemView, h.this.c() ? this.f : 0);
                androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) fVar.getData();
                super.a(iVar);
                this.e.setText(iVar.getName());
            }

            public int f() {
                return this.f;
            }
        }

        public class e extends RecyclerView.ViewHolder {
            public final TextView a;

            public e(View view) {
                super(view);
                this.a = (TextView) view.findViewById(R.id.mr_cast_header_name);
            }

            public void a(f fVar) {
                this.a.setText(fVar.getData().toString());
            }
        }

        public class f {
            public final Object a;
            public final int b;

            public f(Object obj, int i) {
                this.a = obj;
                this.b = i;
            }

            public Object getData() {
                return this.a;
            }

            public int getType() {
                return this.b;
            }
        }

        public class g extends f {
            public final TextView C;
            public final RelativeLayout F;
            public final CheckBox H;
            public final float L;
            public final int M;
            public final int N;
            public final View.OnClickListener Q;
            public final View e;
            public final ImageView f;
            public final ProgressBar m;

            public class a implements View.OnClickListener {
                public a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    g gVar = g.this;
                    boolean zF = gVar.f(gVar.a);
                    boolean z = !zF;
                    boolean zIsGroup = g.this.a.isGroup();
                    if (zF) {
                        g gVar2 = g.this;
                        b.this.f.removeMemberFromDynamicGroup(gVar2.a);
                    } else {
                        g gVar3 = g.this;
                        b.this.f.addMemberToDynamicGroup(gVar3.a);
                    }
                    g.this.g(z, !zIsGroup);
                    if (zIsGroup) {
                        List<androidx.mediarouter.media.g.i> memberRoutes = b.this.F.getMemberRoutes();
                        for (androidx.mediarouter.media.g.i iVar : g.this.a.getMemberRoutes()) {
                            if (memberRoutes.contains(iVar) != z) {
                                f fVar = b.this.k1.get(iVar.getId());
                                if (fVar instanceof g) {
                                    ((g) fVar).g(z, true);
                                }
                            }
                        }
                    }
                    g gVar4 = g.this;
                    h.this.d(gVar4.a, z);
                }
            }

            public g(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.Q = new a();
                this.e = view;
                this.f = (ImageView) view.findViewById(R.id.mr_cast_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_route_progress_bar);
                this.m = progressBar;
                this.C = (TextView) view.findViewById(R.id.mr_cast_route_name);
                this.F = (RelativeLayout) view.findViewById(R.id.mr_cast_volume_layout);
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.mr_cast_checkbox);
                this.H = checkBox;
                checkBox.setButtonDrawable(androidx.mediarouter.app.c.e(b.this.Q));
                androidx.mediarouter.app.c.p(b.this.Q, progressBar);
                this.L = androidx.mediarouter.app.c.h(b.this.Q);
                Resources resources = b.this.Q.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_dialog_row_height, typedValue, true);
                this.M = (int) typedValue.getDimension(displayMetrics);
                this.N = 0;
            }

            private boolean isEnabled(androidx.mediarouter.media.g.i iVar) {
                if (b.this.N.contains(iVar)) {
                    return false;
                }
                if (f(iVar) && b.this.F.getMemberRoutes().size() < 2) {
                    return false;
                }
                if (!f(iVar)) {
                    return true;
                }
                androidx.mediarouter.media.g.i.a dynamicGroupState = b.this.F.getDynamicGroupState(iVar);
                return dynamicGroupState != null && dynamicGroupState.isUnselectable();
            }

            public void e(f fVar) {
                androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) fVar.getData();
                if (iVar == b.this.F && iVar.getMemberRoutes().size() > 0) {
                    for (androidx.mediarouter.media.g.i iVar2 : iVar.getMemberRoutes()) {
                        if (!b.this.L.contains(iVar2)) {
                            iVar = iVar2;
                            break;
                        }
                    }
                }
                a(iVar);
                this.f.setImageDrawable(h.this.b(iVar));
                this.C.setText(iVar.getName());
                this.H.setVisibility(0);
                boolean zF = f(iVar);
                boolean zIsEnabled = isEnabled(iVar);
                this.H.setChecked(zF);
                this.m.setVisibility(4);
                this.f.setVisibility(0);
                this.e.setEnabled(zIsEnabled);
                this.H.setEnabled(zIsEnabled);
                this.b.setEnabled(zIsEnabled || zF);
                this.c.setEnabled(zIsEnabled || zF);
                this.e.setOnClickListener(this.Q);
                this.H.setOnClickListener(this.Q);
                b.g(this.F, (!zF || this.a.isGroup()) ? this.N : this.M);
                float f = 1.0f;
                this.e.setAlpha((zIsEnabled || zF) ? 1.0f : this.L);
                CheckBox checkBox = this.H;
                if (!zIsEnabled && zF) {
                    f = this.L;
                }
                checkBox.setAlpha(f);
            }

            public boolean f(androidx.mediarouter.media.g.i iVar) {
                if (iVar.isSelected()) {
                    return true;
                }
                androidx.mediarouter.media.g.i.a dynamicGroupState = b.this.F.getDynamicGroupState(iVar);
                return dynamicGroupState != null && dynamicGroupState.getSelectionState() == 3;
            }

            public void g(boolean z, boolean z2) {
                this.H.setEnabled(false);
                this.e.setEnabled(false);
                this.H.setChecked(z);
                if (z) {
                    this.f.setVisibility(4);
                    this.m.setVisibility(0);
                }
                if (z2) {
                    h.this.a(this.F, z ? this.M : this.N);
                }
            }
        }

        public h() {
            this.b = LayoutInflater.from(b.this.Q);
            this.c = androidx.mediarouter.app.c.g(b.this.Q);
            this.d = androidx.mediarouter.app.c.n(b.this.Q);
            this.e = androidx.mediarouter.app.c.j(b.this.Q);
            this.f = androidx.mediarouter.app.c.k(b.this.Q);
            this.h = b.this.Q.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
            f();
        }

        private Drawable getDefaultIconDrawable(androidx.mediarouter.media.g.i iVar) {
            int deviceType = iVar.getDeviceType();
            if (deviceType == 1) {
                return this.d;
            }
            if (deviceType != 2) {
                return iVar.isGroup() ? this.f : this.c;
            }
            return this.e;
        }

        public void a(View view, int i) {
            a aVar = new a(i, view.getLayoutParams().height, view);
            aVar.setAnimationListener(new AnimationAnimationListenerC0161b());
            aVar.setDuration(this.h);
            aVar.setInterpolator(this.i);
            view.startAnimation(aVar);
        }

        public Drawable b(androidx.mediarouter.media.g.i iVar) {
            Uri iconUri = iVar.getIconUri();
            if (iconUri != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(b.this.Q.getContentResolver().openInputStream(iconUri), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException e2) {
                    Log.w("MediaRouteCtrlDialog", "Failed to load " + iconUri, e2);
                }
            }
            return getDefaultIconDrawable(iVar);
        }

        public boolean c() {
            return b.this.F.getMemberRoutes().size() > 1;
        }

        public void d(androidx.mediarouter.media.g.i iVar, boolean z) {
            List<androidx.mediarouter.media.g.i> memberRoutes = b.this.F.getMemberRoutes();
            int iMax = Math.max(1, memberRoutes.size());
            if (iVar.isGroup()) {
                Iterator<androidx.mediarouter.media.g.i> it = iVar.getMemberRoutes().iterator();
                while (it.hasNext()) {
                    if (memberRoutes.contains(it.next()) != z) {
                        iMax += z ? 1 : -1;
                    }
                }
            } else {
                iMax += z ? 1 : -1;
            }
            boolean zC = c();
            boolean z2 = iMax >= 2;
            if (zC != z2) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = b.this.h1.findViewHolderForAdapterPosition(0);
                if (viewHolderFindViewHolderForAdapterPosition instanceof d) {
                    d dVar = (d) viewHolderFindViewHolderForAdapterPosition;
                    a(dVar.itemView, z2 ? dVar.f() : 0);
                }
            }
        }

        public void e() {
            b.this.N.clear();
            b bVar = b.this;
            bVar.N.addAll(c7a.getItemsRemoved(bVar.L, bVar.d()));
            notifyDataSetChanged();
        }

        public void f() {
            this.a.clear();
            this.g = new f(b.this.F, 1);
            if (b.this.H.isEmpty()) {
                this.a.add(new f(b.this.F, 3));
            } else {
                Iterator<androidx.mediarouter.media.g.i> it = b.this.H.iterator();
                while (it.hasNext()) {
                    this.a.add(new f(it.next(), 3));
                }
            }
            boolean z = false;
            if (!b.this.L.isEmpty()) {
                boolean z2 = false;
                for (androidx.mediarouter.media.g.i iVar : b.this.L) {
                    if (!b.this.H.contains(iVar)) {
                        if (!z2) {
                            androidx.mediarouter.media.d.b dynamicGroupController = b.this.F.getDynamicGroupController();
                            String groupableSelectionTitle = dynamicGroupController != null ? dynamicGroupController.getGroupableSelectionTitle() : null;
                            if (TextUtils.isEmpty(groupableSelectionTitle)) {
                                groupableSelectionTitle = b.this.Q.getString(R.string.mr_dialog_groupable_header);
                            }
                            this.a.add(new f(groupableSelectionTitle, 2));
                            z2 = true;
                        }
                        this.a.add(new f(iVar, 3));
                    }
                }
            }
            if (!b.this.M.isEmpty()) {
                for (androidx.mediarouter.media.g.i iVar2 : b.this.M) {
                    androidx.mediarouter.media.g.i iVar3 = b.this.F;
                    if (iVar3 != iVar2) {
                        if (!z) {
                            androidx.mediarouter.media.d.b dynamicGroupController2 = iVar3.getDynamicGroupController();
                            String transferableSectionTitle = dynamicGroupController2 != null ? dynamicGroupController2.getTransferableSectionTitle() : null;
                            if (TextUtils.isEmpty(transferableSectionTitle)) {
                                transferableSectionTitle = b.this.Q.getString(R.string.mr_dialog_transferable_header);
                            }
                            this.a.add(new f(transferableSectionTitle, 2));
                            z = true;
                        }
                        this.a.add(new f(iVar2, 4));
                    }
                }
            }
            e();
        }

        public f getItem(int i) {
            return i == 0 ? this.g : this.a.get(i - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return getItem(i).getType();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i) {
            int itemViewType = getItemViewType(i);
            f item = getItem(i);
            if (itemViewType == 1) {
                b.this.k1.put(((androidx.mediarouter.media.g.i) item.getData()).getId(), (f) viewHolder);
                ((d) viewHolder).e(item);
            } else {
                if (itemViewType == 2) {
                    ((e) viewHolder).a(item);
                    return;
                }
                if (itemViewType == 3) {
                    b.this.k1.put(((androidx.mediarouter.media.g.i) item.getData()).getId(), (f) viewHolder);
                    ((g) viewHolder).e(item);
                } else if (itemViewType != 4) {
                    Log.w("MediaRouteCtrlDialog", "Cannot bind item to ViewHolder because of wrong view type");
                } else {
                    ((c) viewHolder).a(item);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
            if (i == 1) {
                return new d(this.b.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
            }
            if (i == 2) {
                return new e(this.b.inflate(R.layout.mr_cast_header_item, viewGroup, false));
            }
            if (i == 3) {
                return new g(this.b.inflate(R.layout.mr_cast_route_item, viewGroup, false));
            }
            if (i == 4) {
                return new c(this.b.inflate(R.layout.mr_cast_group_item, viewGroup, false));
            }
            Log.w("MediaRouteCtrlDialog", "Cannot create ViewHolder because of wrong view type");
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(@kya RecyclerView.ViewHolder viewHolder) {
            super.onViewRecycled(viewHolder);
            b.this.k1.values().remove(viewHolder);
        }
    }

    public static final class i implements Comparator<androidx.mediarouter.media.g.i> {
        public static final i a = new i();

        @Override // java.util.Comparator
        public int compare(androidx.mediarouter.media.g.i iVar, androidx.mediarouter.media.g.i iVar2) {
            return iVar.getName().compareToIgnoreCase(iVar2.getName());
        }
    }

    public class j implements SeekBar.OnSeekBarChangeListener {
        public j() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                androidx.mediarouter.media.g.i iVar = (androidx.mediarouter.media.g.i) seekBar.getTag();
                f fVar = b.this.k1.get(iVar.getId());
                if (fVar != null) {
                    fVar.c(i == 0);
                }
                iVar.requestSetVolume(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            b bVar = b.this;
            if (bVar.l1 != null) {
                bVar.g1.removeMessages(2);
            }
            b.this.l1 = (androidx.mediarouter.media.g.i) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            b.this.g1.sendEmptyMessageDelayed(2, 500L);
        }
    }

    public b(Context context) {
        this(context, 0);
    }

    @smd(17)
    private static Bitmap blurBitmap(Bitmap bitmap, float f2, Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setRadius(f2);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
        allocationCreateTyped.copyTo(bitmapCopy);
        allocationCreateFromBitmap.destroy();
        allocationCreateTyped.destroy();
        scriptIntrinsicBlurCreate.destroy();
        renderScriptCreate.destroy();
        return bitmapCopy;
    }

    public static boolean e(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    public static void g(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    private void setMediaSession(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.z1;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(this.A1);
            this.z1 = null;
        }
        if (token != null && this.Y) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.Q, token);
            this.z1 = mediaControllerCompat2;
            mediaControllerCompat2.registerCallback(this.A1);
            MediaMetadataCompat metadata = this.z1.getMetadata();
            this.B1 = metadata != null ? metadata.getDescription() : null;
            f();
            i();
        }
    }

    private boolean shouldDeferUpdateViews() {
        if (this.l1 != null || this.n1 || this.o1) {
            return true;
        }
        return !this.X;
    }

    public void c() {
        this.F1 = false;
        this.G1 = null;
        this.H1 = 0;
    }

    public List<androidx.mediarouter.media.g.i> d() {
        ArrayList arrayList = new ArrayList();
        for (androidx.mediarouter.media.g.i iVar : this.F.getProvider().getRoutes()) {
            androidx.mediarouter.media.g.i.a dynamicGroupState = this.F.getDynamicGroupState(iVar);
            if (dynamicGroupState != null && dynamicGroupState.isGroupable()) {
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    public void f() {
        MediaDescriptionCompat mediaDescriptionCompat = this.B1;
        Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.B1;
        Uri iconUri = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        d dVar = this.C1;
        Bitmap bitmapB = dVar == null ? this.D1 : dVar.b();
        d dVar2 = this.C1;
        Uri uriC = dVar2 == null ? this.E1 : dVar2.c();
        if (bitmapB != iconBitmap || (bitmapB == null && !w3b.equals(uriC, iconUri))) {
            d dVar3 = this.C1;
            if (dVar3 != null) {
                dVar3.cancel(true);
            }
            d dVar4 = new d();
            this.C1 = dVar4;
            dVar4.execute(new Void[0]);
        }
    }

    public MediaSessionCompat.Token getMediaSession() {
        MediaControllerCompat mediaControllerCompat = this.z1;
        if (mediaControllerCompat == null) {
            return null;
        }
        return mediaControllerCompat.getSessionToken();
    }

    @kya
    public androidx.mediarouter.media.f getRouteSelector() {
        return this.C;
    }

    public void h() {
        getWindow().setLayout(c7a.getDialogWidthForDynamicGroup(this.Q), c7a.getDialogHeight(this.Q));
        this.D1 = null;
        this.E1 = null;
        f();
        i();
        k();
    }

    public void i() {
        if (shouldDeferUpdateViews()) {
            this.q1 = true;
            return;
        }
        this.q1 = false;
        if (!this.F.isSelected() || this.F.isDefaultOrBluetooth()) {
            dismiss();
        }
        if (!this.F1 || e(this.G1) || this.G1 == null) {
            if (e(this.G1)) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.G1);
            }
            this.v1.setVisibility(8);
            this.u1.setVisibility(8);
            this.t1.setImageBitmap(null);
        } else {
            this.v1.setVisibility(0);
            this.v1.setImageBitmap(this.G1);
            this.v1.setBackgroundColor(this.H1);
            this.u1.setVisibility(0);
            this.t1.setImageBitmap(blurBitmap(this.G1, 10.0f, this.Q));
        }
        c();
        MediaDescriptionCompat mediaDescriptionCompat = this.B1;
        CharSequence title = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getTitle();
        boolean zIsEmpty = TextUtils.isEmpty(title);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.B1;
        CharSequence subtitle = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getSubtitle() : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(subtitle);
        if (zIsEmpty) {
            this.w1.setText(this.y1);
        } else {
            this.w1.setText(title);
        }
        if (zIsEmpty2) {
            this.x1.setVisibility(8);
        } else {
            this.x1.setText(subtitle);
            this.x1.setVisibility(0);
        }
    }

    public void j() {
        this.H.clear();
        this.L.clear();
        this.M.clear();
        this.H.addAll(this.F.getMemberRoutes());
        for (androidx.mediarouter.media.g.i iVar : this.F.getProvider().getRoutes()) {
            androidx.mediarouter.media.g.i.a dynamicGroupState = this.F.getDynamicGroupState(iVar);
            if (dynamicGroupState != null) {
                if (dynamicGroupState.isGroupable()) {
                    this.L.add(iVar);
                }
                if (dynamicGroupState.isTransferable()) {
                    this.M.add(iVar);
                }
            }
        }
        onFilterRoutes(this.L);
        onFilterRoutes(this.M);
        List<androidx.mediarouter.media.g.i> list = this.H;
        i iVar2 = i.a;
        Collections.sort(list, iVar2);
        Collections.sort(this.L, iVar2);
        Collections.sort(this.M, iVar2);
        this.i1.f();
    }

    public void k() {
        if (this.Y) {
            if (SystemClock.uptimeMillis() - this.Z < 300) {
                this.g1.removeMessages(1);
                this.g1.sendEmptyMessageAtTime(1, this.Z + 300);
            } else {
                if (shouldDeferUpdateViews()) {
                    this.p1 = true;
                    return;
                }
                this.p1 = false;
                if (!this.F.isSelected() || this.F.isDefaultOrBluetooth()) {
                    dismiss();
                }
                this.Z = SystemClock.uptimeMillis();
                this.i1.e();
            }
        }
    }

    public void l() {
        if (this.p1) {
            k();
        }
        if (this.q1) {
            i();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Y = true;
        this.f.addCallback(this.C, this.m, 1);
        j();
        setMediaSession(this.f.getMediaSessionToken());
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        androidx.mediarouter.app.c.o(this.Q, this);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.r1 = imageButton;
        imageButton.setColorFilter(-1);
        this.r1.setOnClickListener(new ViewOnClickListenerC0160b());
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.s1 = button;
        button.setTextColor(-1);
        this.s1.setOnClickListener(new c());
        this.i1 = new h();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.h1 = recyclerView;
        recyclerView.setAdapter(this.i1);
        this.h1.setLayoutManager(new LinearLayoutManager(this.Q));
        this.j1 = new j();
        this.k1 = new HashMap();
        this.m1 = new HashMap();
        this.t1 = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.u1 = findViewById(R.id.mr_cast_meta_black_scrim);
        this.v1 = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.w1 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.x1 = textView2;
        textView2.setTextColor(-1);
        this.y1 = this.Q.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.X = true;
        h();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Y = false;
        this.f.removeCallback(this.m);
        this.g1.removeCallbacksAndMessages(null);
        setMediaSession(null);
    }

    public boolean onFilterRoute(@kya androidx.mediarouter.media.g.i iVar) {
        return !iVar.isDefaultOrBluetooth() && iVar.isEnabled() && iVar.matchesSelector(this.C) && this.F != iVar;
    }

    public void onFilterRoutes(@kya List<androidx.mediarouter.media.g.i> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (!onFilterRoute(list.get(size))) {
                list.remove(size);
            }
        }
    }

    public void setRouteSelector(@kya androidx.mediarouter.media.f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.C.equals(fVar)) {
            return;
        }
        this.C = fVar;
        if (this.Y) {
            this.f.removeCallback(this.m);
            this.f.addCallback(fVar, this.m, 1);
            j();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, int i2) {
        Context contextB = androidx.mediarouter.app.c.b(context, i2, false);
        super(contextB, androidx.mediarouter.app.c.c(contextB));
        this.C = androidx.mediarouter.media.f.d;
        this.H = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.g1 = new a();
        Context context2 = getContext();
        this.Q = context2;
        androidx.mediarouter.media.g gVar = androidx.mediarouter.media.g.getInstance(context2);
        this.f = gVar;
        this.m = new g();
        this.F = gVar.getSelectedRoute();
        this.A1 = new e();
        setMediaSession(gVar.getMediaSessionToken());
    }
}
