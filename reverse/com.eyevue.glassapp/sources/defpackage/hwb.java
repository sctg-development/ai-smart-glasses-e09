package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.Log;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class hwb {
    public static final int f = 12544;
    public static final int g = 16;
    public static final float h = 3.0f;
    public static final float i = 4.5f;
    public static final String j = "Palette";
    public static final boolean k = false;
    public static final c l = new a();
    public final List<e> a;
    public final List<jxf> b;
    public final SparseBooleanArray d = new SparseBooleanArray();
    public final Map<jxf, e> c = new t60();

    @l1b
    public final e e = findDominantSwatch();

    public static class a implements c {
        public static final float a = 0.05f;
        public static final float b = 0.95f;

        private boolean isBlack(float[] fArr) {
            return fArr[2] <= 0.05f;
        }

        private boolean isNearRedILine(float[] fArr) {
            float f = fArr[0];
            return f >= 10.0f && f <= 37.0f && fArr[1] <= 0.82f;
        }

        private boolean isWhite(float[] fArr) {
            return fArr[2] >= 0.95f;
        }

        @Override // hwb.c
        public boolean isAllowed(int i, float[] fArr) {
            return (isWhite(fArr) || isBlack(fArr) || isNearRedILine(fArr)) ? false : true;
        }
    }

    public interface c {
        boolean isAllowed(@m92 int i, @kya float[] fArr);
    }

    public interface d {
        void onGenerated(@l1b hwb hwbVar);
    }

    public hwb(List<e> list, List<jxf> list2) {
        this.a = list;
        this.b = list2;
    }

    @l1b
    private e findDominantSwatch() {
        int size = this.a.size();
        int population = Integer.MIN_VALUE;
        e eVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar2 = this.a.get(i2);
            if (eVar2.getPopulation() > population) {
                population = eVar2.getPopulation();
                eVar = eVar2;
            }
        }
        return eVar;
    }

    @kya
    public static b from(@kya Bitmap bitmap) {
        return new b(bitmap);
    }

    @Deprecated
    public static hwb generate(Bitmap bitmap) {
        return from(bitmap).generate();
    }

    @Deprecated
    public static AsyncTask<Bitmap, Void, hwb> generateAsync(Bitmap bitmap, d dVar) {
        return from(bitmap).generate(dVar);
    }

    private float generateScore(e eVar, jxf jxfVar) {
        float[] hsl = eVar.getHsl();
        e eVar2 = this.e;
        return (jxfVar.getSaturationWeight() > 0.0f ? jxfVar.getSaturationWeight() * (1.0f - Math.abs(hsl[1] - jxfVar.getTargetSaturation())) : 0.0f) + (jxfVar.getLightnessWeight() > 0.0f ? jxfVar.getLightnessWeight() * (1.0f - Math.abs(hsl[2] - jxfVar.getTargetLightness())) : 0.0f) + (jxfVar.getPopulationWeight() > 0.0f ? jxfVar.getPopulationWeight() * (eVar.getPopulation() / (eVar2 != null ? eVar2.getPopulation() : 1)) : 0.0f);
    }

    @l1b
    private e generateScoredTarget(jxf jxfVar) {
        e maxScoredSwatchForTarget = getMaxScoredSwatchForTarget(jxfVar);
        if (maxScoredSwatchForTarget != null && jxfVar.isExclusive()) {
            this.d.append(maxScoredSwatchForTarget.getRgb(), true);
        }
        return maxScoredSwatchForTarget;
    }

    @l1b
    private e getMaxScoredSwatchForTarget(jxf jxfVar) {
        int size = this.a.size();
        float f2 = 0.0f;
        e eVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar2 = this.a.get(i2);
            if (shouldBeScoredForTarget(eVar2, jxfVar)) {
                float fGenerateScore = generateScore(eVar2, jxfVar);
                if (eVar == null || fGenerateScore > f2) {
                    eVar = eVar2;
                    f2 = fGenerateScore;
                }
            }
        }
        return eVar;
    }

    private boolean shouldBeScoredForTarget(e eVar, jxf jxfVar) {
        float[] hsl = eVar.getHsl();
        return hsl[1] >= jxfVar.getMinimumSaturation() && hsl[1] <= jxfVar.getMaximumSaturation() && hsl[2] >= jxfVar.getMinimumLightness() && hsl[2] <= jxfVar.getMaximumLightness() && !this.d.get(eVar.getRgb());
    }

    public void a() {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            jxf jxfVar = this.b.get(i2);
            jxfVar.a();
            this.c.put(jxfVar, generateScoredTarget(jxfVar));
        }
        this.d.clear();
    }

    @m92
    public int getColorForTarget(@kya jxf jxfVar, @m92 int i2) {
        e swatchForTarget = getSwatchForTarget(jxfVar);
        return swatchForTarget != null ? swatchForTarget.getRgb() : i2;
    }

    @m92
    public int getDarkMutedColor(@m92 int i2) {
        return getColorForTarget(jxf.D, i2);
    }

    @l1b
    public e getDarkMutedSwatch() {
        return getSwatchForTarget(jxf.D);
    }

    @m92
    public int getDarkVibrantColor(@m92 int i2) {
        return getColorForTarget(jxf.A, i2);
    }

    @l1b
    public e getDarkVibrantSwatch() {
        return getSwatchForTarget(jxf.A);
    }

    @m92
    public int getDominantColor(@m92 int i2) {
        e eVar = this.e;
        return eVar != null ? eVar.getRgb() : i2;
    }

    @l1b
    public e getDominantSwatch() {
        return this.e;
    }

    @m92
    public int getLightMutedColor(@m92 int i2) {
        return getColorForTarget(jxf.B, i2);
    }

    @l1b
    public e getLightMutedSwatch() {
        return getSwatchForTarget(jxf.B);
    }

    @m92
    public int getLightVibrantColor(@m92 int i2) {
        return getColorForTarget(jxf.y, i2);
    }

    @l1b
    public e getLightVibrantSwatch() {
        return getSwatchForTarget(jxf.y);
    }

    @m92
    public int getMutedColor(@m92 int i2) {
        return getColorForTarget(jxf.C, i2);
    }

    @l1b
    public e getMutedSwatch() {
        return getSwatchForTarget(jxf.C);
    }

    @l1b
    public e getSwatchForTarget(@kya jxf jxfVar) {
        return this.c.get(jxfVar);
    }

    @kya
    public List<e> getSwatches() {
        return Collections.unmodifiableList(this.a);
    }

    @kya
    public List<jxf> getTargets() {
        return Collections.unmodifiableList(this.b);
    }

    @m92
    public int getVibrantColor(@m92 int i2) {
        return getColorForTarget(jxf.z, i2);
    }

    @l1b
    public e getVibrantSwatch() {
        return getSwatchForTarget(jxf.z);
    }

    @kya
    public static hwb from(@kya List<e> list) {
        return new b(list).generate();
    }

    @Deprecated
    public static hwb generate(Bitmap bitmap, int i2) {
        return from(bitmap).maximumColorCount(i2).generate();
    }

    @Deprecated
    public static AsyncTask<Bitmap, Void, hwb> generateAsync(Bitmap bitmap, int i2, d dVar) {
        return from(bitmap).maximumColorCount(i2).generate(dVar);
    }

    public static final class e {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public boolean f;
        public int g;
        public int h;

        @l1b
        public float[] i;

        public e(@m92 int i, int i2) {
            this.a = Color.red(i);
            this.b = Color.green(i);
            this.c = Color.blue(i);
            this.d = i;
            this.e = i2;
        }

        private void ensureTextColorsGenerated() {
            if (this.f) {
                return;
            }
            int iCalculateMinimumAlpha = za2.calculateMinimumAlpha(-1, this.d, 4.5f);
            int iCalculateMinimumAlpha2 = za2.calculateMinimumAlpha(-1, this.d, 3.0f);
            if (iCalculateMinimumAlpha != -1 && iCalculateMinimumAlpha2 != -1) {
                this.h = za2.setAlphaComponent(-1, iCalculateMinimumAlpha);
                this.g = za2.setAlphaComponent(-1, iCalculateMinimumAlpha2);
                this.f = true;
                return;
            }
            int iCalculateMinimumAlpha3 = za2.calculateMinimumAlpha(-16777216, this.d, 4.5f);
            int iCalculateMinimumAlpha4 = za2.calculateMinimumAlpha(-16777216, this.d, 3.0f);
            if (iCalculateMinimumAlpha3 == -1 || iCalculateMinimumAlpha4 == -1) {
                this.h = iCalculateMinimumAlpha != -1 ? za2.setAlphaComponent(-1, iCalculateMinimumAlpha) : za2.setAlphaComponent(-16777216, iCalculateMinimumAlpha3);
                this.g = iCalculateMinimumAlpha2 != -1 ? za2.setAlphaComponent(-1, iCalculateMinimumAlpha2) : za2.setAlphaComponent(-16777216, iCalculateMinimumAlpha4);
                this.f = true;
            } else {
                this.h = za2.setAlphaComponent(-16777216, iCalculateMinimumAlpha3);
                this.g = za2.setAlphaComponent(-16777216, iCalculateMinimumAlpha4);
                this.f = true;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.e == eVar.e && this.d == eVar.d;
        }

        @m92
        public int getBodyTextColor() {
            ensureTextColorsGenerated();
            return this.h;
        }

        @kya
        public float[] getHsl() {
            if (this.i == null) {
                this.i = new float[3];
            }
            za2.RGBToHSL(this.a, this.b, this.c, this.i);
            return this.i;
        }

        public int getPopulation() {
            return this.e;
        }

        @m92
        public int getRgb() {
            return this.d;
        }

        @m92
        public int getTitleTextColor() {
            ensureTextColorsGenerated();
            return this.g;
        }

        public int hashCode() {
            return (this.d * 31) + this.e;
        }

        public String toString() {
            return e.class.getSimpleName() + " [RGB: #" + Integer.toHexString(getRgb()) + g2.l + " [HSL: " + Arrays.toString(getHsl()) + g2.l + " [Population: " + this.e + g2.l + " [Title Text: #" + Integer.toHexString(getTitleTextColor()) + g2.l + " [Body Text: #" + Integer.toHexString(getBodyTextColor()) + g2.l;
        }

        public e(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = Color.rgb(i, i2, i3);
            this.e = i4;
        }

        public e(float[] fArr, int i) {
            this(za2.HSLToColor(fArr), i);
            this.i = fArr;
        }
    }

    public static final class b {

        @l1b
        public final List<e> a;

        @l1b
        public final Bitmap b;
        public final List<jxf> c;
        public int d;
        public int e;
        public int f;
        public final List<c> g;

        @l1b
        public Rect h;

        public class a extends AsyncTask<Bitmap, Void, hwb> {
            public final /* synthetic */ d a;

            public a(d dVar) {
                this.a = dVar;
            }

            @Override // android.os.AsyncTask
            @l1b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public hwb doInBackground(Bitmap... bitmapArr) {
                try {
                    return b.this.generate();
                } catch (Exception e) {
                    Log.e(hwb.j, "Exception thrown during async generate", e);
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(@l1b hwb hwbVar) {
                this.a.onGenerated(hwbVar);
            }
        }

        public b(@kya Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            this.d = 16;
            this.e = hwb.f;
            this.f = -1;
            ArrayList arrayList2 = new ArrayList();
            this.g = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(hwb.l);
            this.b = bitmap;
            this.a = null;
            arrayList.add(jxf.y);
            arrayList.add(jxf.z);
            arrayList.add(jxf.A);
            arrayList.add(jxf.B);
            arrayList.add(jxf.C);
            arrayList.add(jxf.D);
        }

        private int[] getPixelsFromBitmap(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.h;
            if (rect == null) {
                return iArr;
            }
            int iWidth = rect.width();
            int iHeight = this.h.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i = 0; i < iHeight; i++) {
                Rect rect2 = this.h;
                System.arraycopy(iArr, ((rect2.top + i) * width) + rect2.left, iArr2, i * iWidth, iWidth);
            }
            return iArr2;
        }

        private Bitmap scaleBitmapDown(Bitmap bitmap) {
            int iMax;
            int i;
            double dSqrt = -1.0d;
            if (this.e > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i2 = this.e;
                if (width > i2) {
                    dSqrt = Math.sqrt(((double) i2) / ((double) width));
                }
            } else if (this.f > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i = this.f)) {
                dSqrt = ((double) i) / ((double) iMax);
            }
            return dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        }

        @kya
        public b addFilter(c cVar) {
            if (cVar != null) {
                this.g.add(cVar);
            }
            return this;
        }

        @kya
        public b addTarget(@kya jxf jxfVar) {
            if (!this.c.contains(jxfVar)) {
                this.c.add(jxfVar);
            }
            return this;
        }

        @kya
        public b clearFilters() {
            this.g.clear();
            return this;
        }

        @kya
        public b clearRegion() {
            this.h = null;
            return this;
        }

        @kya
        public b clearTargets() {
            List<jxf> list = this.c;
            if (list != null) {
                list.clear();
            }
            return this;
        }

        @kya
        public hwb generate() {
            List<e> listB;
            c[] cVarArr;
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                Bitmap bitmapScaleBitmapDown = scaleBitmapDown(bitmap);
                Rect rect = this.h;
                if (bitmapScaleBitmapDown != this.b && rect != null) {
                    double width = ((double) bitmapScaleBitmapDown.getWidth()) / ((double) this.b.getWidth());
                    rect.left = (int) Math.floor(((double) rect.left) * width);
                    rect.top = (int) Math.floor(((double) rect.top) * width);
                    rect.right = Math.min((int) Math.ceil(((double) rect.right) * width), bitmapScaleBitmapDown.getWidth());
                    rect.bottom = Math.min((int) Math.ceil(((double) rect.bottom) * width), bitmapScaleBitmapDown.getHeight());
                }
                int[] pixelsFromBitmap = getPixelsFromBitmap(bitmapScaleBitmapDown);
                int i = this.d;
                if (this.g.isEmpty()) {
                    cVarArr = null;
                } else {
                    List<c> list = this.g;
                    cVarArr = (c[]) list.toArray(new c[list.size()]);
                }
                g92 g92Var = new g92(pixelsFromBitmap, i, cVarArr);
                if (bitmapScaleBitmapDown != this.b) {
                    bitmapScaleBitmapDown.recycle();
                }
                listB = g92Var.b();
            } else {
                listB = this.a;
                if (listB == null) {
                    throw new AssertionError();
                }
            }
            hwb hwbVar = new hwb(listB, this.c);
            hwbVar.a();
            return hwbVar;
        }

        @kya
        public b maximumColorCount(int i) {
            this.d = i;
            return this;
        }

        @kya
        public b resizeBitmapArea(int i) {
            this.e = i;
            this.f = -1;
            return this;
        }

        @kya
        @Deprecated
        public b resizeBitmapSize(int i) {
            this.f = i;
            this.e = -1;
            return this;
        }

        @kya
        public b setRegion(@v1d int i, @v1d int i2, @v1d int i3, @v1d int i4) {
            if (this.b != null) {
                if (this.h == null) {
                    this.h = new Rect();
                }
                this.h.set(0, 0, this.b.getWidth(), this.b.getHeight());
                if (!this.h.intersect(i, i2, i3, i4)) {
                    throw new IllegalArgumentException("The given region must intersect with the Bitmap's dimensions.");
                }
            }
            return this;
        }

        public b(@kya List<e> list) {
            this.c = new ArrayList();
            this.d = 16;
            this.e = hwb.f;
            this.f = -1;
            ArrayList arrayList = new ArrayList();
            this.g = arrayList;
            if (list != null && !list.isEmpty()) {
                arrayList.add(hwb.l);
                this.a = list;
                this.b = null;
                return;
            }
            throw new IllegalArgumentException("List of Swatches is not valid");
        }

        @kya
        public AsyncTask<Bitmap, Void, hwb> generate(@kya d dVar) {
            if (dVar != null) {
                return new a(dVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.b);
            }
            throw new IllegalArgumentException("listener can not be null");
        }
    }
}
