package defpackage;

import androidx.media3.common.a;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class gfa {
    private gfa() {
    }

    public static String getContainerMimeType(a aVar) {
        String str = aVar.o;
        if (hfa.isVideo(str)) {
            return hfa.f;
        }
        if (hfa.isAudio(str)) {
            return hfa.G;
        }
        if (!hfa.isImage(str)) {
            return hfa.s0;
        }
        if (Objects.equals(str, hfa.Z0)) {
            return hfa.Y0;
        }
        return Objects.equals(str, hfa.a1) ? hfa.a1 : hfa.s0;
    }

    public static String getContainerMimeType(List<sgg> list) {
        Iterator<sgg> it = list.iterator();
        boolean z = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().a.g.o;
            if (hfa.isVideo(str2)) {
                return hfa.f;
            }
            if (hfa.isAudio(str2)) {
                z = true;
            } else if (hfa.isImage(str2)) {
                if (Objects.equals(str2, hfa.Z0)) {
                    str = hfa.Y0;
                } else if (Objects.equals(str2, hfa.a1)) {
                    str = hfa.a1;
                }
            }
        }
        if (z) {
            return hfa.G;
        }
        return str != null ? str : hfa.s0;
    }
}
