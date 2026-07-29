package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class vaa {
    public static final String e = "MemorySizeCalculator";

    @mkh
    public static final int f = 4;
    public static final int g = 2;
    public final int a;
    public final int b;
    public final Context c;
    public final int d;

    public static final class a {

        @mkh
        public static final int i = 2;
        public static final int j = 1;
        public static final float k = 0.4f;
        public static final float l = 0.33f;
        public static final int m = 4194304;
        public final Context a;
        public ActivityManager b;
        public c c;
        public float e;
        public float d = 2.0f;
        public float f = 0.4f;
        public float g = 0.33f;
        public int h = 4194304;

        public a(Context context) {
            this.e = j;
            this.a = context;
            this.b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (vaa.a(this.b)) {
                this.e = 0.0f;
            }
        }

        @mkh
        public a a(ActivityManager activityManager) {
            this.b = activityManager;
            return this;
        }

        @mkh
        public a b(c cVar) {
            this.c = cVar;
            return this;
        }

        public vaa build() {
            return new vaa(this);
        }

        public a setArrayPoolSize(int i2) {
            this.h = i2;
            return this;
        }

        public a setBitmapPoolScreens(float f) {
            zpc.checkArgument(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.e = f;
            return this;
        }

        public a setLowMemoryMaxSizeMultiplier(float f) {
            zpc.checkArgument(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.g = f;
            return this;
        }

        public a setMaxSizeMultiplier(float f) {
            zpc.checkArgument(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f = f;
            return this;
        }

        public a setMemoryCacheScreens(float f) {
            zpc.checkArgument(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.d = f;
            return this;
        }
    }

    public static final class b implements c {
        public final DisplayMetrics a;

        public b(DisplayMetrics displayMetrics) {
            this.a = displayMetrics;
        }

        @Override // vaa.c
        public int getHeightPixels() {
            return this.a.heightPixels;
        }

        @Override // vaa.c
        public int getWidthPixels() {
            return this.a.widthPixels;
        }
    }

    public interface c {
        int getHeightPixels();

        int getWidthPixels();
    }

    public vaa(a aVar) {
        this.c = aVar.a;
        int i = a(aVar.b) ? aVar.h / 2 : aVar.h;
        this.d = i;
        int maxSize = getMaxSize(aVar.b, aVar.f, aVar.g);
        float widthPixels = aVar.c.getWidthPixels() * aVar.c.getHeightPixels() * 4;
        int iRound = Math.round(aVar.e * widthPixels);
        int iRound2 = Math.round(widthPixels * aVar.d);
        int i2 = maxSize - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.b = iRound2;
            this.a = iRound;
        } else {
            float f2 = i2;
            float f3 = aVar.e;
            float f4 = aVar.d;
            float f5 = f2 / (f3 + f4);
            this.b = Math.round(f4 * f5);
            this.a = Math.round(f5 * aVar.e);
        }
        if (Log.isLoggable(e, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(toMb(this.b));
            sb.append(", pool size: ");
            sb.append(toMb(this.a));
            sb.append(", byte array size: ");
            sb.append(toMb(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > maxSize);
            sb.append(", max size: ");
            sb.append(toMb(maxSize));
            sb.append(", memoryClass: ");
            sb.append(aVar.b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(a(aVar.b));
        }
    }

    @pxf(19)
    public static boolean a(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private static int getMaxSize(ActivityManager activityManager, float f2, float f3) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (a(activityManager)) {
            f2 = f3;
        }
        return Math.round(memoryClass * f2);
    }

    private String toMb(int i) {
        return Formatter.formatFileSize(this.c, i);
    }

    public int getArrayPoolSizeInBytes() {
        return this.d;
    }

    public int getBitmapPoolSize() {
        return this.a;
    }

    public int getMemoryCacheSize() {
        return this.b;
    }
}
