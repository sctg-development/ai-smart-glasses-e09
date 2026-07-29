package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class bhg {

    public interface a {
        l45 createAdaptiveTrackSelection(l45.a aVar);
    }

    private bhg() {
    }

    public static ihg buildTracks(kg9.a aVar, tgg[] tggVarArr) {
        List[] listArr = new List[tggVarArr.length];
        for (int i = 0; i < tggVarArr.length; i++) {
            tgg tggVar = tggVarArr[i];
            listArr[i] = tggVar != null ? qk7.of(tggVar) : qk7.of();
        }
        return buildTracks(aVar, (List<? extends tgg>[]) listArr);
    }

    public static ez8.a createFallbackOptions(l45 l45Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = l45Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (l45Var.isTrackExcluded(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new ez8.a(1, 0, length, i);
    }

    public static l45[] createTrackSelectionsForDefinitions(l45.a[] aVarArr, a aVar) {
        l45[] l45VarArr = new l45[aVarArr.length];
        boolean z = false;
        for (int i = 0; i < aVarArr.length; i++) {
            l45.a aVar2 = aVarArr[i];
            if (aVar2 != null) {
                int[] iArr = aVar2.b;
                if (iArr.length <= 1 || z) {
                    l45VarArr[i] = new fr5(aVar2.a, iArr[0], aVar2.c);
                } else {
                    l45VarArr[i] = aVar.createAdaptiveTrackSelection(aVar2);
                    z = true;
                }
            }
        }
        return l45VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point getMaxVideoSizeInViewport(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i6 = i4 * i2;
        return i5 >= i6 ? new Point(i2, x8h.ceilDivide(i6, i3)) : new Point(x8h.ceilDivide(i5, i4), i);
    }

    @Deprecated
    public static xu3.e updateParametersWithOverride(xu3.e eVar, int i, pgg pggVar, boolean z, @l1b xu3.g gVar) {
        xu3.e.a rendererDisabled = eVar.buildUpon().clearSelectionOverrides(i).setRendererDisabled(i, z);
        if (gVar != null) {
            rendererDisabled.setSelectionOverride(i, pggVar, gVar);
        }
        return rendererDisabled.build();
    }

    public static ihg buildTracks(kg9.a aVar, List<? extends tgg>[] listArr) {
        boolean z;
        qk7.a aVar2 = new qk7.a();
        for (int i = 0; i < aVar.getRendererCount(); i++) {
            pgg trackGroups = aVar.getTrackGroups(i);
            List<? extends tgg> list = listArr[i];
            for (int i2 = 0; i2 < trackGroups.a; i2++) {
                lgg lggVar = trackGroups.get(i2);
                boolean z2 = aVar.getAdaptiveSupport(i, i2, false) != 0;
                int i3 = lggVar.a;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < lggVar.a; i4++) {
                    iArr[i4] = aVar.getTrackSupport(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        tgg tggVar = list.get(i5);
                        if (tggVar.getTrackGroup().equals(lggVar) && tggVar.indexOf(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                aVar2.add(new ihg.a(lggVar, z2, iArr, zArr));
            }
        }
        pgg unmappedTrackGroups = aVar.getUnmappedTrackGroups();
        for (int i6 = 0; i6 < unmappedTrackGroups.a; i6++) {
            lgg lggVar2 = unmappedTrackGroups.get(i6);
            int[] iArr2 = new int[lggVar2.a];
            Arrays.fill(iArr2, 0);
            aVar2.add(new ihg.a(lggVar2, false, iArr2, new boolean[lggVar2.a]));
        }
        return new ihg(aVar2.build());
    }
}
