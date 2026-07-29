package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import defpackage.cu6;
import defpackage.dng;
import defpackage.eu6;
import defpackage.gu6;
import defpackage.i7d;
import defpackage.it5;
import defpackage.iy;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n2e;
import defpackage.n5e;
import defpackage.nu7;
import defpackage.o18;
import defpackage.q03;
import defpackage.ui4;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public class b extends Drawable implements Animatable, MediaController.MediaPlayerControl {
    public final ConcurrentLinkedQueue<iy> C;
    public ColorStateList F;
    public PorterDuffColorFilter H;
    public PorterDuff.Mode L;
    public final boolean M;
    public final o18 N;
    public final h Q;
    public final Rect X;
    public ScheduledFuture<?> Y;
    public int Z;
    public final ScheduledThreadPoolExecutor a;
    public volatile boolean b;
    public long c;
    public final Rect d;
    public final Paint e;
    public final Bitmap f;
    public int g1;
    public dng h1;
    public final GifInfoHandle m;

    public class a extends n2e {
        public a(b bVar) {
            super(bVar);
        }

        @Override // defpackage.n2e
        public void doWork() {
            if (b.this.m.A()) {
                b.this.start();
            }
        }
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.b$b, reason: collision with other inner class name */
    public class C0597b extends n2e {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0597b(b bVar, int i) {
            super(bVar);
            this.b = i;
        }

        @Override // defpackage.n2e
        public void doWork() {
            b bVar = b.this;
            bVar.m.G(this.b, bVar.f);
            this.a.N.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public class c extends n2e {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, int i) {
            super(bVar);
            this.b = i;
        }

        @Override // defpackage.n2e
        public void doWork() {
            b bVar = b.this;
            bVar.m.E(this.b, bVar.f);
            b.this.N.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public b(@kya Resources resources, @i7d @ui4 int i) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i));
        float fB = e.b(resources, i);
        this.g1 = (int) (this.m.i() * fB);
        this.Z = (int) (this.m.p() * fB);
    }

    private void cancelPendingRenderTask() {
        ScheduledFuture<?> scheduledFuture = this.Y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.N.removeMessages(-1);
    }

    @l1b
    public static b createFromResource(@kya Resources resources, @i7d @ui4 int i) {
        try {
            return new b(resources, i);
        } catch (IOException unused) {
            return null;
        }
    }

    private void scheduleNextRender() {
        if (this.M && this.b) {
            long j = this.c;
            if (j != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j - SystemClock.uptimeMillis());
                this.c = Long.MIN_VALUE;
                this.a.remove(this.Q);
                this.Y = this.a.schedule(this.Q, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    private void shutdown() {
        this.b = false;
        this.N.removeMessages(-1);
        this.m.y();
    }

    private PorterDuffColorFilter updateTintFilter(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public void a(long j) {
        if (this.M) {
            this.c = 0L;
            this.N.sendEmptyMessageAtTime(-1, 0L);
        } else {
            cancelPendingRenderTask();
            this.Y = this.a.schedule(this.Q, Math.max(j, 0L), TimeUnit.MILLISECONDS);
        }
    }

    public void addAnimationListener(@kya iy iyVar) {
        this.C.add(iyVar);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        boolean z;
        if (this.H == null || this.e.getColorFilter() != null) {
            z = false;
        } else {
            this.e.setColorFilter(this.H);
            z = true;
        }
        dng dngVar = this.h1;
        if (dngVar == null) {
            canvas.drawBitmap(this.f, this.X, this.d, this.e);
        } else {
            dngVar.onDraw(canvas, this.e, this.f);
        }
        if (z) {
            this.e.setColorFilter(null);
        }
    }

    public long getAllocationByteCount() {
        return this.m.b() + ((long) this.f.getAllocationByteCount());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.e.getColorFilter();
    }

    @l1b
    public String getComment() {
        return this.m.c();
    }

    @it5(from = 0.0d)
    public float getCornerRadius() {
        dng dngVar = this.h1;
        if (dngVar instanceof q03) {
            return ((q03) dngVar).getCornerRadius();
        }
        return 0.0f;
    }

    public Bitmap getCurrentFrame() {
        Bitmap bitmap = this.f;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), this.f.isMutable());
        bitmapCopy.setHasAlpha(this.f.hasAlpha());
        return bitmapCopy;
    }

    public int getCurrentFrameIndex() {
        return this.m.d();
    }

    public int getCurrentLoop() {
        int iE = this.m.e();
        return (iE == 0 || iE < this.m.j()) ? iE : iE - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.m.f();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.m.g();
    }

    @kya
    public cu6 getError() {
        return cu6.a(this.m.l());
    }

    public int getFrameByteCount() {
        return this.f.getRowBytes() * this.f.getHeight();
    }

    public int getFrameDuration(@nu7(from = 0) int i) {
        return this.m.h(i);
    }

    public long getInputSourceByteCount() {
        return this.m.o();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.g1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.Z;
    }

    public int getLoopCount() {
        return this.m.j();
    }

    public long getMetadataAllocationByteCount() {
        return this.m.k();
    }

    public int getNumberOfFrames() {
        return this.m.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.m.u() || this.e.getAlpha() < 255) ? -2 : -1;
    }

    @kya
    public final Paint getPaint() {
        return this.e;
    }

    public int getPixel(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        if (i >= this.m.p()) {
            throw new IllegalArgumentException("x must be < width");
        }
        if (i2 < this.m.i()) {
            return this.f.getPixel(i, i2);
        }
        throw new IllegalArgumentException("y must be < height");
    }

    public void getPixels(@kya int[] iArr) {
        this.f.getPixels(iArr, 0, this.m.p(), 0, 0, this.m.p(), this.m.i());
    }

    @l1b
    public dng getTransform() {
        return this.h1;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        scheduleNextRender();
    }

    public boolean isAnimationCompleted() {
        return this.m.t();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.b;
    }

    public boolean isRecycled() {
        return this.m.v();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.F) != null && colorStateList.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@kya Rect rect) {
        this.d.set(rect);
        dng dngVar = this.h1;
        if (dngVar != null) {
            dngVar.onBoundsChange(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@kya int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.F;
        if (colorStateList == null || (mode = this.L) == null) {
            return false;
        }
        this.H = updateTintFilter(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    public void recycle() {
        shutdown();
        this.f.recycle();
    }

    public boolean removeAnimationListener(iy iyVar) {
        return this.C.remove(iyVar);
    }

    public void reset() {
        this.a.execute(new a(this));
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@nu7(from = 0, to = 2147483647L) int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.a.execute(new C0597b(this, i));
    }

    public void seekToBlocking(@nu7(from = 0, to = 2147483647L) int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.m) {
            this.m.G(i, this.f);
        }
        this.N.sendEmptyMessageAtTime(-1, 0L);
    }

    public void seekToFrame(@nu7(from = 0, to = 2147483647L) int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        this.a.execute(new c(this, i));
    }

    public Bitmap seekToFrameAndGet(@nu7(from = 0, to = 2147483647L) int i) {
        Bitmap currentFrame;
        if (i < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.m) {
            this.m.E(i, this.f);
            currentFrame = getCurrentFrame();
        }
        this.N.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    public Bitmap seekToPositionAndGet(@nu7(from = 0, to = 2147483647L) int i) {
        Bitmap currentFrame;
        if (i < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.m) {
            this.m.G(i, this.f);
            currentFrame = getCurrentFrame();
        }
        this.N.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@nu7(from = 0, to = n5e.d) int i) {
        this.e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
    }

    public void setCornerRadius(@it5(from = 0.0d) float f) {
        q03 q03Var = new q03(f);
        this.h1 = q03Var;
        q03Var.onBoundsChange(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.e.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.e.setFilterBitmap(z);
        invalidateSelf();
    }

    public void setLoopCount(@nu7(from = 0, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i) {
        this.m.H(i);
    }

    public void setSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        this.m.J(f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.F = colorStateList;
        this.H = updateTintFilter(colorStateList, this.L);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@l1b PorterDuff.Mode mode) {
        this.L = mode;
        this.H = updateTintFilter(this.F, mode);
        invalidateSelf();
    }

    public void setTransform(@l1b dng dngVar) {
        this.h1 = dngVar;
        if (dngVar != null) {
            dngVar.onBoundsChange(this.d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!this.M) {
            if (z) {
                if (z2) {
                    reset();
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                a(this.m.B());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.b) {
                    this.b = false;
                    cancelPendingRenderTask();
                    this.m.D();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @kya
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.m.p()), Integer.valueOf(this.m.i()), Integer.valueOf(this.m.m()), Integer.valueOf(this.m.l()));
    }

    public b(@kya AssetManager assetManager, @kya String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public b(@kya String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    public b(@kya File file) throws IOException {
        this(file.getPath());
    }

    public b(@kya InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public b(@kya AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public b(@kya FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public b(@kya byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public b(@kya ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public b(@l1b ContentResolver contentResolver, @kya Uri uri) throws IOException {
        this(GifInfoHandle.w(contentResolver, uri), null, null, true);
    }

    public b(@kya f fVar, @l1b b bVar, @l1b ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z, @kya eu6 eu6Var) throws IOException {
        this(fVar.b(eu6Var), bVar, scheduledThreadPoolExecutor, z);
    }

    public b(GifInfoHandle gifInfoHandle, b bVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z) {
        this.b = true;
        this.c = Long.MIN_VALUE;
        this.d = new Rect();
        this.e = new Paint(6);
        this.C = new ConcurrentLinkedQueue<>();
        h hVar = new h(this);
        this.Q = hVar;
        this.M = z;
        this.a = scheduledThreadPoolExecutor == null ? gu6.a() : scheduledThreadPoolExecutor;
        this.m = gifInfoHandle;
        Bitmap bitmap = null;
        if (bVar != null) {
            synchronized (bVar.m) {
                try {
                    if (!bVar.m.v() && bVar.m.i() >= gifInfoHandle.i() && bVar.m.p() >= gifInfoHandle.p()) {
                        bVar.shutdown();
                        bitmap = bVar.f;
                        bitmap.eraseColor(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (bitmap == null) {
            this.f = Bitmap.createBitmap(gifInfoHandle.p(), gifInfoHandle.i(), Bitmap.Config.ARGB_8888);
        } else {
            this.f = bitmap;
        }
        this.f.setHasAlpha(!gifInfoHandle.u());
        this.X = new Rect(0, 0, gifInfoHandle.p(), gifInfoHandle.i());
        this.N = new o18(this);
        hVar.doWork();
        this.Z = gifInfoHandle.p();
        this.g1 = gifInfoHandle.i();
    }
}
