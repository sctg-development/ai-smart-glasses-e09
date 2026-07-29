package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestOptions;
import defpackage.b21;
import defpackage.bmd;
import defpackage.c15;
import defpackage.cfd;
import defpackage.ch3;
import defpackage.ci1;
import defpackage.cod;
import defpackage.cy;
import defpackage.d11;
import defpackage.du6;
import defpackage.eaa;
import defpackage.gaa;
import defpackage.h11;
import defpackage.h47;
import defpackage.h6h;
import defpackage.heh;
import defpackage.hh1;
import defpackage.hif;
import defpackage.i11;
import defpackage.iif;
import defpackage.k07;
import defpackage.knd;
import defpackage.kxf;
import defpackage.kya;
import defpackage.l11;
import defpackage.l1b;
import defpackage.lb7;
import defpackage.li4;
import defpackage.lq3;
import defpackage.mkh;
import defpackage.mr7;
import defpackage.n11;
import defpackage.nif;
import defpackage.o9a;
import defpackage.oj3;
import defpackage.p6h;
import defpackage.p9a;
import defpackage.pj7;
import defpackage.pkf;
import defpackage.qe9;
import defpackage.r6h;
import defpackage.rh1;
import defpackage.rh5;
import defpackage.rnd;
import defpackage.s9a;
import defpackage.su6;
import defpackage.th1;
import defpackage.tog;
import defpackage.uh1;
import defpackage.v1h;
import defpackage.v60;
import defpackage.v80;
import defpackage.vnd;
import defpackage.voc;
import defpackage.w1h;
import defpackage.wf4;
import defpackage.wh1;
import defpackage.wnd;
import defpackage.x1d;
import defpackage.x1h;
import defpackage.xh1;
import defpackage.xh5;
import defpackage.xld;
import defpackage.xs2;
import defpackage.xzb;
import defpackage.y11;
import defpackage.yt6;
import defpackage.yu6;
import defpackage.z8h;
import defpackage.zld;
import defpackage.zpc;
import defpackage.zt4;
import defpackage.zt6;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ComponentCallbacks2 {
    public static final String N = "image_manager_disk_cache";
    public static final String Q = "Glide";

    @k07("Glide.class")
    public static volatile a X;
    public static volatile boolean Y;
    public final xs2 C;
    public final InterfaceC0229a H;

    @k07("this")
    @l1b
    public b21 M;
    public final zt4 a;
    public final y11 b;
    public final eaa c;
    public final c d;
    public final cfd e;
    public final v60 f;
    public final bmd m;

    @k07("managers")
    public final List<zld> F = new ArrayList();
    public gaa L = gaa.NORMAL;

    /* JADX INFO: renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0229a {
        @kya
        RequestOptions build();
    }

    public a(@kya Context context, @kya zt4 zt4Var, @kya eaa eaaVar, @kya y11 y11Var, @kya v60 v60Var, @kya bmd bmdVar, @kya xs2 xs2Var, int i, @kya InterfaceC0229a interfaceC0229a, @kya Map<Class<?>, tog<?, ?>> map, @kya List<xld<Object>> list, d dVar) {
        rnd hifVar;
        rnd th1Var;
        cfd cfdVar;
        this.a = zt4Var;
        this.b = y11Var;
        this.f = v60Var;
        this.c = eaaVar;
        this.m = bmdVar;
        this.C = xs2Var;
        this.H = interfaceC0229a;
        Resources resources = context.getResources();
        cfd cfdVar2 = new cfd();
        this.e = cfdVar2;
        cfdVar2.register(new lq3());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            cfdVar2.register(new c15());
        }
        List<ImageHeaderParser> imageHeaderParsers = cfdVar2.getImageHeaderParsers();
        xh1 xh1Var = new xh1(context, imageHeaderParsers, y11Var, v60Var);
        rnd<ParcelFileDescriptor, Bitmap> rndVarParcel = heh.parcel(y11Var);
        wf4 wf4Var = new wf4(cfdVar2.getImageHeaderParsers(), resources.getDisplayMetrics(), y11Var, v60Var);
        if (i2 < 28 || !dVar.isEnabled(b.d.class)) {
            rh1 rh1Var = new rh1(wf4Var);
            hifVar = new hif(wf4Var, v60Var);
            th1Var = rh1Var;
        } else {
            hifVar = new mr7();
            th1Var = new th1();
        }
        if (i2 >= 28 && dVar.isEnabled(b.c.class)) {
            cfdVar2.append("Animation", InputStream.class, Drawable.class, cy.streamDecoder(imageHeaderParsers, v60Var));
            cfdVar2.append("Animation", ByteBuffer.class, Drawable.class, cy.byteBufferDecoder(imageHeaderParsers, v60Var));
        }
        vnd vndVar = new vnd(context);
        cod.c cVar = new cod.c(resources);
        cod.d dVar2 = new cod.d(resources);
        cod.b bVar = new cod.b(resources);
        cod.a aVar = new cod.a(resources);
        n11 n11Var = new n11(v60Var);
        d11 d11Var = new d11();
        yt6 yt6Var = new yt6();
        ContentResolver contentResolver = context.getContentResolver();
        cfdVar2.append(ByteBuffer.class, new uh1()).append(InputStream.class, new iif(v60Var)).append(cfd.m, ByteBuffer.class, Bitmap.class, th1Var).append(cfd.m, InputStream.class, Bitmap.class, hifVar);
        if (ParcelFileDescriptorRewinder.isSupported()) {
            cfdVar2.append(cfd.m, ParcelFileDescriptor.class, Bitmap.class, new xzb(wf4Var));
        }
        cfdVar2.append(cfd.m, ParcelFileDescriptor.class, Bitmap.class, rndVarParcel).append(cfd.m, AssetFileDescriptor.class, Bitmap.class, heh.asset(y11Var)).append(Bitmap.class, Bitmap.class, x1h.a.getInstance()).append(cfd.m, Bitmap.class, Bitmap.class, new v1h()).append(Bitmap.class, (wnd) n11Var).append(cfd.n, ByteBuffer.class, BitmapDrawable.class, new h11(resources, th1Var)).append(cfd.n, InputStream.class, BitmapDrawable.class, new h11(resources, hifVar)).append(cfd.n, ParcelFileDescriptor.class, BitmapDrawable.class, new h11(resources, rndVarParcel)).append(BitmapDrawable.class, (wnd) new i11(y11Var, n11Var)).append("Animation", InputStream.class, GifDrawable.class, new nif(imageHeaderParsers, xh1Var, v60Var)).append("Animation", ByteBuffer.class, GifDrawable.class, xh1Var).append(GifDrawable.class, (wnd) new zt6()).append(GifDecoder.class, GifDecoder.class, x1h.a.getInstance()).append(cfd.m, GifDecoder.class, Bitmap.class, new du6(y11Var)).append(Uri.class, Drawable.class, vndVar).append(Uri.class, Bitmap.class, new knd(vndVar, y11Var)).register(new ci1.a()).append(File.class, ByteBuffer.class, new wh1.b()).append(File.class, InputStream.class, new xh5.e()).append(File.class, File.class, new rh5()).append(File.class, ParcelFileDescriptor.class, new xh5.b()).append(File.class, File.class, x1h.a.getInstance()).register(new com.bumptech.glide.load.data.c.a(v60Var));
        if (ParcelFileDescriptorRewinder.isSupported()) {
            cfdVar = cfdVar2;
            cfdVar.register(new ParcelFileDescriptorRewinder.a());
        } else {
            cfdVar = cfdVar2;
        }
        Class cls = Integer.TYPE;
        cfdVar.append(cls, InputStream.class, cVar).append(cls, ParcelFileDescriptor.class, bVar).append(Integer.class, InputStream.class, cVar).append(Integer.class, ParcelFileDescriptor.class, bVar).append(Integer.class, Uri.class, dVar2).append(cls, AssetFileDescriptor.class, aVar).append(Integer.class, AssetFileDescriptor.class, aVar).append(cls, Uri.class, dVar2).append(String.class, InputStream.class, new ch3.c()).append(Uri.class, InputStream.class, new ch3.c()).append(String.class, InputStream.class, new pkf.c()).append(String.class, ParcelFileDescriptor.class, new pkf.b()).append(String.class, AssetFileDescriptor.class, new pkf.a()).append(Uri.class, InputStream.class, new v80.c(context.getAssets())).append(Uri.class, AssetFileDescriptor.class, new v80.b(context.getAssets())).append(Uri.class, InputStream.class, new p9a.a(context)).append(Uri.class, InputStream.class, new s9a.a(context));
        if (i2 >= 29) {
            cfdVar.append(Uri.class, InputStream.class, new x1d.c(context));
            cfdVar.append(Uri.class, ParcelFileDescriptor.class, new x1d.b(context));
        }
        cfdVar.append(Uri.class, InputStream.class, new h6h.d(contentResolver)).append(Uri.class, ParcelFileDescriptor.class, new h6h.b(contentResolver)).append(Uri.class, AssetFileDescriptor.class, new h6h.a(contentResolver)).append(Uri.class, InputStream.class, new r6h.a()).append(URL.class, InputStream.class, new p6h.a()).append(Uri.class, File.class, new o9a.a(context)).append(yu6.class, InputStream.class, new lb7.a()).append(byte[].class, ByteBuffer.class, new hh1.a()).append(byte[].class, InputStream.class, new hh1.d()).append(Uri.class, Uri.class, x1h.a.getInstance()).append(Drawable.class, Drawable.class, x1h.a.getInstance()).append(Drawable.class, Drawable.class, new w1h()).register(Bitmap.class, BitmapDrawable.class, new l11(resources)).register(Bitmap.class, byte[].class, d11Var).register(Drawable.class, byte[].class, new li4(y11Var, d11Var, yt6Var)).register(GifDrawable.class, byte[].class, yt6Var);
        rnd<ByteBuffer, Bitmap> rndVarByteBuffer = heh.byteBuffer(y11Var);
        cfdVar.append(ByteBuffer.class, Bitmap.class, rndVarByteBuffer);
        cfdVar.append(ByteBuffer.class, BitmapDrawable.class, new h11(resources, rndVarByteBuffer));
        this.d = new c(context, v60Var, cfdVar, new pj7(), interfaceC0229a, map, list, zt4Var, dVar, i);
    }

    @k07("Glide.class")
    private static void checkAndInitializeGlide(@kya Context context, @l1b GeneratedAppGlideModule generatedAppGlideModule) {
        if (Y) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        Y = true;
        initializeGlide(context, generatedAppGlideModule);
        Y = false;
    }

    @mkh
    public static void enableHardwareBitmaps() {
        h47.getInstance().unblockHardwareBitmaps();
    }

    @kya
    public static a get(@kya Context context) {
        if (X == null) {
            GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context.getApplicationContext());
            synchronized (a.class) {
                try {
                    if (X == null) {
                        checkAndInitializeGlide(context, annotationGeneratedGlideModules);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return X;
    }

    @l1b
    private static GeneratedAppGlideModule getAnnotationGeneratedGlideModules(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            throwIncorrectGlideModule(e);
            return null;
        } catch (InstantiationException e2) {
            throwIncorrectGlideModule(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            throwIncorrectGlideModule(e3);
            return null;
        } catch (InvocationTargetException e4) {
            throwIncorrectGlideModule(e4);
            return null;
        }
    }

    @l1b
    public static File getPhotoCacheDir(@kya Context context) {
        return getPhotoCacheDir(context, "image_manager_disk_cache");
    }

    @kya
    private static bmd getRetriever(@l1b Context context) {
        zpc.checkNotNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return get(context).getRequestManagerRetriever();
    }

    @Deprecated
    @mkh
    public static synchronized void init(a aVar) {
        try {
            if (X != null) {
                tearDown();
            }
            X = aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @k07("Glide.class")
    private static void initializeGlide(@kya Context context, @l1b GeneratedAppGlideModule generatedAppGlideModule) {
        initializeGlide(context, new b(), generatedAppGlideModule);
    }

    @mkh
    public static void tearDown() {
        synchronized (a.class) {
            try {
                if (X != null) {
                    X.getContext().getApplicationContext().unregisterComponentCallbacks(X);
                    X.a.shutdown();
                }
                X = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void throwIncorrectGlideModule(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @kya
    public static zld with(@kya Context context) {
        return getRetriever(context).get(context);
    }

    public xs2 a() {
        return this.C;
    }

    @kya
    public c b() {
        return this.d;
    }

    public void c(zld zldVar) {
        synchronized (this.F) {
            try {
                if (this.F.contains(zldVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.F.add(zldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearDiskCache() {
        z8h.assertBackgroundThread();
        this.a.clearDiskCache();
    }

    public void clearMemory() {
        z8h.assertMainThread();
        this.c.clearMemory();
        this.b.clearMemory();
        this.f.clearMemory();
    }

    public boolean d(@kya kxf<?> kxfVar) {
        synchronized (this.F) {
            try {
                Iterator<zld> it = this.F.iterator();
                while (it.hasNext()) {
                    if (it.next().f(kxfVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(zld zldVar) {
        synchronized (this.F) {
            try {
                if (!this.F.contains(zldVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.F.remove(zldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @kya
    public v60 getArrayPool() {
        return this.f;
    }

    @kya
    public y11 getBitmapPool() {
        return this.b;
    }

    @kya
    public Context getContext() {
        return this.d.getBaseContext();
    }

    @kya
    public cfd getRegistry() {
        return this.e;
    }

    @kya
    public bmd getRequestManagerRetriever() {
        return this.m;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        clearMemory();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        trimMemory(i);
    }

    public synchronized void preFillBitmapPool(@kya voc.a... aVarArr) {
        try {
            if (this.M == null) {
                this.M = new b21(this.c, this.b, (oj3) this.H.build().getOptions().get(wf4.g));
            }
            this.M.preFill(aVarArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    @kya
    public gaa setMemoryCategory(@kya gaa gaaVar) {
        z8h.assertMainThread();
        this.c.setSizeMultiplier(gaaVar.getMultiplier());
        this.b.setSizeMultiplier(gaaVar.getMultiplier());
        gaa gaaVar2 = this.L;
        this.L = gaaVar;
        return gaaVar2;
    }

    public void trimMemory(int i) {
        z8h.assertMainThread();
        synchronized (this.F) {
            try {
                Iterator<zld> it = this.F.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.trimMemory(i);
        this.b.trimMemory(i);
        this.f.trimMemory(i);
    }

    @l1b
    public static File getPhotoCacheDir(@kya Context context, @kya String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @k07("Glide.class")
    private static void initializeGlide(@kya Context context, @kya b bVar, @l1b GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<su6> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listEmptyList = new qe9(applicationContext).parse();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            Set<Class<?>> setA = generatedAppGlideModule.a();
            Iterator<su6> it = listEmptyList.iterator();
            while (it.hasNext()) {
                su6 next = it.next();
                if (setA.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("AppGlideModule excludes manifest GlideModule: ");
                        sb.append(next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            for (su6 su6Var : listEmptyList) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Discovered GlideModule from manifest: ");
                sb2.append(su6Var.getClass());
            }
        }
        bVar.c(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator<su6> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            it2.next().applyOptions(applicationContext, bVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, bVar);
        }
        a aVarA = bVar.a(applicationContext);
        for (su6 su6Var2 : listEmptyList) {
            try {
                su6Var2.registerComponents(applicationContext, aVarA, aVarA.e);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + su6Var2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.registerComponents(applicationContext, aVarA, aVarA.e);
        }
        applicationContext.registerComponentCallbacks(aVarA);
        X = aVarA;
    }

    @kya
    public static zld with(@kya Activity activity) {
        return getRetriever(activity).get(activity);
    }

    @kya
    public static zld with(@kya FragmentActivity fragmentActivity) {
        return getRetriever(fragmentActivity).get(fragmentActivity);
    }

    @kya
    public static zld with(@kya Fragment fragment) {
        return getRetriever(fragment.getContext()).get(fragment);
    }

    @mkh
    public static void init(@kya Context context, @kya b bVar) {
        GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context);
        synchronized (a.class) {
            try {
                if (X != null) {
                    tearDown();
                }
                initializeGlide(context, bVar, annotationGeneratedGlideModules);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @kya
    @Deprecated
    public static zld with(@kya android.app.Fragment fragment) {
        return getRetriever(fragment.getActivity()).get(fragment);
    }

    @kya
    public static zld with(@kya View view) {
        return getRetriever(view.getContext()).get(view);
    }
}
