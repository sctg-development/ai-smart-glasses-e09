package defpackage;

import android.util.Pair;
import androidx.media3.exoplayer.s;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class kg9 extends dhg {

    @l1b
    public a c;

    private static int findRenderer(s[] sVarArr, lgg lggVar, int[] iArr, boolean z) throws p15 {
        int length = sVarArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < sVarArr.length; i2++) {
            s sVar = sVarArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < lggVar.a; i3++) {
                iMax = Math.max(iMax, s.getFormatSupport(sVar.supportsFormat(lggVar.getFormat(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    private static int[] getFormatSupport(s sVar, lgg lggVar) throws p15 {
        int[] iArr = new int[lggVar.a];
        for (int i = 0; i < lggVar.a; i++) {
            iArr[i] = sVar.supportsFormat(lggVar.getFormat(i));
        }
        return iArr;
    }

    private static int[] getMixedMimeTypeAdaptationSupports(s[] sVarArr) throws p15 {
        int length = sVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = sVarArr[i].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    public abstract Pair<njd[], l45[]> d(a aVar, int[][][] iArr, int[] iArr2, q8a.b bVar, gcg gcgVar) throws p15;

    @l1b
    public final a getCurrentMappedTrackInfo() {
        return this.c;
    }

    @Override // defpackage.dhg
    public final void onSelectionActivated(@l1b Object obj) {
        this.c = (a) obj;
    }

    @Override // defpackage.dhg
    public final ehg selectTracks(s[] sVarArr, pgg pggVar, q8a.b bVar, gcg gcgVar) throws p15 {
        int[] iArr = new int[sVarArr.length + 1];
        int length = sVarArr.length + 1;
        lgg[][] lggVarArr = new lgg[length][];
        int[][][] iArr2 = new int[sVarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = pggVar.a;
            lggVarArr[i] = new lgg[i2];
            iArr2[i] = new int[i2][];
        }
        int[] mixedMimeTypeAdaptationSupports = getMixedMimeTypeAdaptationSupports(sVarArr);
        for (int i3 = 0; i3 < pggVar.a; i3++) {
            lgg lggVar = pggVar.get(i3);
            int iFindRenderer = findRenderer(sVarArr, lggVar, iArr, lggVar.c == 5);
            int[] formatSupport = iFindRenderer == sVarArr.length ? new int[lggVar.a] : getFormatSupport(sVarArr[iFindRenderer], lggVar);
            int i4 = iArr[iFindRenderer];
            lggVarArr[iFindRenderer][i4] = lggVar;
            iArr2[iFindRenderer][i4] = formatSupport;
            iArr[iFindRenderer] = i4 + 1;
        }
        pgg[] pggVarArr = new pgg[sVarArr.length];
        String[] strArr = new String[sVarArr.length];
        int[] iArr3 = new int[sVarArr.length];
        for (int i5 = 0; i5 < sVarArr.length; i5++) {
            int i6 = iArr[i5];
            pggVarArr[i5] = new pgg((lgg[]) x8h.nullSafeArrayCopy(lggVarArr[i5], i6));
            iArr2[i5] = (int[][]) x8h.nullSafeArrayCopy(iArr2[i5], i6);
            strArr[i5] = sVarArr[i5].getName();
            iArr3[i5] = sVarArr[i5].getTrackType();
        }
        a aVar = new a(strArr, iArr3, pggVarArr, mixedMimeTypeAdaptationSupports, iArr2, new pgg((lgg[]) x8h.nullSafeArrayCopy(lggVarArr[sVarArr.length], iArr[sVarArr.length])));
        Pair<njd[], l45[]> pairD = d(aVar, iArr2, mixedMimeTypeAdaptationSupports, bVar, gcgVar);
        return new ehg((njd[]) pairD.first, (l45[]) pairD.second, bhg.buildTracks(aVar, (tgg[]) pairD.second), aVar);
    }

    public static final class a {
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;
        public static final int k = 3;
        public final int a;
        public final String[] b;
        public final int[] c;
        public final pgg[] d;
        public final int[] e;
        public final int[][][] f;
        public final pgg g;

        /* JADX INFO: renamed from: kg9$a$a, reason: collision with other inner class name */
        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0470a {
        }

        @mkh
        public a(String[] strArr, int[] iArr, pgg[] pggVarArr, int[] iArr2, int[][][] iArr3, pgg pggVar) {
            this.b = strArr;
            this.c = iArr;
            this.d = pggVarArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = pggVar;
            this.a = iArr.length;
        }

        public int getAdaptiveSupport(int i2, int i3, boolean z) {
            int i4 = this.d[i2].get(i3).a;
            int[] iArr = new int[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                int trackSupport = getTrackSupport(i2, i3, i6);
                if (trackSupport == 4 || (z && trackSupport == 3)) {
                    iArr[i5] = i6;
                    i5++;
                }
            }
            return getAdaptiveSupport(i2, i3, Arrays.copyOf(iArr, i5));
        }

        public int getCapabilities(int i2, int i3, int i4) {
            return this.f[i2][i3][i4];
        }

        public int getRendererCount() {
            return this.a;
        }

        public String getRendererName(int i2) {
            return this.b[i2];
        }

        public int getRendererSupport(int i2) {
            int iMax = 0;
            for (int[] iArr : this.f[i2]) {
                for (int i3 : iArr) {
                    int formatSupport = s.getFormatSupport(i3);
                    int i4 = 1;
                    if (formatSupport != 0 && formatSupport != 1 && formatSupport != 2) {
                        if (formatSupport != 3) {
                            if (formatSupport == 4) {
                                return 3;
                            }
                            throw new IllegalStateException();
                        }
                        i4 = 2;
                    }
                    iMax = Math.max(iMax, i4);
                }
            }
            return iMax;
        }

        public int getRendererType(int i2) {
            return this.c[i2];
        }

        public pgg getTrackGroups(int i2) {
            return this.d[i2];
        }

        public int getTrackSupport(int i2, int i3, int i4) {
            return s.getFormatSupport(getCapabilities(i2, i3, i4));
        }

        public int getTypeSupport(int i2) {
            int iMax = 0;
            for (int i3 = 0; i3 < this.a; i3++) {
                if (this.c[i3] == i2) {
                    iMax = Math.max(iMax, getRendererSupport(i3));
                }
            }
            return iMax;
        }

        public pgg getUnmappedTrackGroups() {
            return this.g;
        }

        public int getAdaptiveSupport(int i2, int i3, int[] iArr) {
            int i4 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i5 = 0;
            while (i4 < iArr.length) {
                String str2 = this.d[i2].get(i3).getFormat(iArr[i4]).o;
                int i6 = i5 + 1;
                if (i5 == 0) {
                    str = str2;
                } else {
                    z |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, s.getAdaptiveSupport(this.f[i2][i3][i4]));
                i4++;
                i5 = i6;
            }
            return z ? Math.min(iMin, this.e[i2]) : iMin;
        }
    }
}
