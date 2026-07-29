package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class s99 {
    public Map<String, List<yh8>> c;
    public Map<String, ab9> d;
    public Map<String, gc6> e;
    public List<wg9> f;
    public taf<jc6> g;
    public q89<yh8> h;
    public List<yh8> i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public final v6c a = new v6c();
    public final HashSet<String> b = new HashSet<>();
    public int o = 0;

    @Deprecated
    public static class b {

        public static final class a implements fb9<s99>, go1 {
            public final alb a;
            public boolean b;

            @Override // defpackage.go1
            public void cancel() {
                this.b = true;
            }

            private a(alb albVar) {
                this.b = false;
                this.a = albVar;
            }

            @Override // defpackage.fb9
            public void onResult(s99 s99Var) {
                if (this.b) {
                    return;
                }
                this.a.onCompositionLoaded(s99Var);
            }
        }

        private b() {
        }

        @Deprecated
        public static go1 fromAssetFileName(Context context, String str, alb albVar) {
            a aVar = new a(albVar);
            fa9.fromAsset(context, str).addListener(aVar);
            return aVar;
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromFileSync(Context context, String str) {
            return fa9.fromAssetSync(context, str).getValue();
        }

        @Deprecated
        public static go1 fromInputStream(InputStream inputStream, alb albVar) {
            a aVar = new a(albVar);
            fa9.fromJsonInputStream(inputStream, null).addListener(aVar);
            return aVar;
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromInputStreamSync(InputStream inputStream) {
            return fa9.fromJsonInputStreamSync(inputStream, null).getValue();
        }

        @Deprecated
        public static go1 fromJsonReader(r98 r98Var, alb albVar) {
            a aVar = new a(albVar);
            fa9.fromJsonReader(r98Var, null).addListener(aVar);
            return aVar;
        }

        @Deprecated
        public static go1 fromJsonString(String str, alb albVar) {
            a aVar = new a(albVar);
            fa9.fromJsonString(str, null).addListener(aVar);
            return aVar;
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromJsonSync(Resources resources, JSONObject jSONObject) {
            return fa9.fromJsonSync(jSONObject, null).getValue();
        }

        @Deprecated
        public static go1 fromRawFile(Context context, @i7d int i, alb albVar) {
            a aVar = new a(albVar);
            fa9.fromRawRes(context, i).addListener(aVar);
            return aVar;
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromInputStreamSync(InputStream inputStream, boolean z) {
            if (z) {
                v59.warning("Lottie now auto-closes input stream!");
            }
            return fa9.fromJsonInputStreamSync(inputStream, null).getValue();
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromJsonSync(String str) {
            return fa9.fromJsonStringSync(str, null).getValue();
        }

        @l1b
        @ayh
        @Deprecated
        public static s99 fromJsonSync(r98 r98Var) {
            return fa9.fromJsonReaderSync(r98Var, null).getValue();
        }
    }

    @fpd({fpd.a.LIBRARY})
    public void addWarning(String str) {
        v59.warning(str);
        this.b.add(str);
    }

    public Rect getBounds() {
        return this.j;
    }

    public taf<jc6> getCharacters() {
        return this.g;
    }

    public float getDuration() {
        return (long) ((getDurationFrames() / this.m) * 1000.0f);
    }

    public float getDurationFrames() {
        return this.l - this.k;
    }

    public float getEndFrame() {
        return this.l;
    }

    public Map<String, gc6> getFonts() {
        return this.e;
    }

    public float getFrameForProgress(float f) {
        return pfa.lerp(this.k, this.l, f);
    }

    public float getFrameRate() {
        return this.m;
    }

    public Map<String, ab9> getImages() {
        return this.d;
    }

    public List<yh8> getLayers() {
        return this.i;
    }

    @l1b
    public wg9 getMarker(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            wg9 wg9Var = this.f.get(i);
            if (wg9Var.matchesName(str)) {
                return wg9Var;
            }
        }
        return null;
    }

    public List<wg9> getMarkers() {
        return this.f;
    }

    @fpd({fpd.a.LIBRARY})
    public int getMaskAndMatteCount() {
        return this.o;
    }

    public v6c getPerformanceTracker() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public List<yh8> getPrecomps(String str) {
        return this.c.get(str);
    }

    public float getProgressForFrame(float f) {
        float f2 = this.k;
        return (f - f2) / (this.l - f2);
    }

    public float getStartFrame() {
        return this.k;
    }

    public ArrayList<String> getWarnings() {
        HashSet<String> hashSet = this.b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    @fpd({fpd.a.LIBRARY})
    public boolean hasDashPattern() {
        return this.n;
    }

    public boolean hasImages() {
        return !this.d.isEmpty();
    }

    @fpd({fpd.a.LIBRARY})
    public void incrementMatteOrMaskCount(int i) {
        this.o += i;
    }

    @fpd({fpd.a.LIBRARY})
    public void init(Rect rect, float f, float f2, float f3, List<yh8> list, q89<yh8> q89Var, Map<String, List<yh8>> map, Map<String, ab9> map2, taf<jc6> tafVar, Map<String, gc6> map3, List<wg9> list2) {
        this.j = rect;
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.i = list;
        this.h = q89Var;
        this.c = map;
        this.d = map2;
        this.g = tafVar;
        this.e = map3;
        this.f = list2;
    }

    @fpd({fpd.a.LIBRARY})
    public yh8 layerModelForId(long j) {
        return this.h.get(j);
    }

    @fpd({fpd.a.LIBRARY})
    public void setHasDashPattern(boolean z) {
        this.n = z;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.a.a(z);
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<yh8> it = this.i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString("\t"));
        }
        return sb.toString();
    }
}
