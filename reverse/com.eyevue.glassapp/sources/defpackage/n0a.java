package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@nrf({"InlinedApi"})
public final class n0a {
    public static final String a = "MediaCodecUtil";

    @k07("MediaCodecUtil.class")
    public static final HashMap<b, List<sz9>> b = new HashMap<>();
    public static int c = -1;

    public static final class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public int hashCode() {
            return ((((this.a.hashCode() + 31) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public interface d {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int i);

        boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    public static final class e implements d {
        private e() {
        }

        @Override // n0a.d
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // n0a.d
        public MediaCodecInfo getCodecInfoAt(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // n0a.d
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // n0a.d
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && hfa.j.equals(str2);
        }

        @Override // n0a.d
        public boolean secureDecodersExplicit() {
            return false;
        }
    }

    public static final class f implements d {
        public final int a;

        @l1b
        public MediaCodecInfo[] b;

        public f(boolean z, boolean z2, boolean z3) {
            this.a = (z || z2 || z3) ? 1 : 0;
        }

        @su4({"mediaCodecInfos"})
        private void ensureMediaCodecInfosInitialized() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        @Override // n0a.d
        public int getCodecCount() {
            ensureMediaCodecInfosInitialized();
            return this.b.length;
        }

        @Override // n0a.d
        public MediaCodecInfo getCodecInfoAt(int i) {
            ensureMediaCodecInfosInitialized();
            return this.b[i];
        }

        @Override // n0a.d
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // n0a.d
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // n0a.d
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    public interface g<T> {
        int getScore(T t);
    }

    private n0a() {
    }

    private static void applyWorkarounds(String str, List<sz9> list) {
        if (hfa.P.equals(str)) {
            sortByScore(list, new g() { // from class: l0a
                @Override // n0a.g
                public final int getScore(Object obj) {
                    return n0a.lambda$applyWorkarounds$3((sz9) obj);
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int avcLevelToMaxFrameSize(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    @mkh
    public static synchronized void clearDecoderInfoCache() {
        b.clear();
    }

    @f4h
    public static MediaCodecInfo.CodecProfileLevel createCodecProfileLevel(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    @l1b
    public static String getAlternativeCodecMimeType(androidx.media3.common.a aVar) {
        Pair<Integer, Integer> codecProfileAndLevel;
        if (hfa.U.equals(aVar.o)) {
            return hfa.T;
        }
        if (hfa.x.equals(aVar.o) && (codecProfileAndLevel = getCodecProfileAndLevel(aVar)) != null) {
            int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return hfa.l;
            }
            if (iIntValue == 512) {
                return hfa.j;
            }
            if (iIntValue == 1024) {
                return hfa.o;
            }
        }
        if (hfa.D.equals(aVar.o)) {
            return hfa.l;
        }
        return null;
    }

    public static List<sz9> getAlternativeDecoderInfos(d0a d0aVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws c {
        String alternativeCodecMimeType = getAlternativeCodecMimeType(aVar);
        return alternativeCodecMimeType == null ? qk7.of() : d0aVar.getDecoderInfos(alternativeCodecMimeType, z, z2);
    }

    @l1b
    private static String getCodecMimeType(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(hfa.x)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(hfa.D)) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals(hfa.h0) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(hfa.g0) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(hfa.S) && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    @l1b
    @Deprecated
    @xp7(imports = {"androidx.media3.common.util.CodecSpecificDataUtil"}, replacement = "CodecSpecificDataUtil.getCodecProfileAndLevel(format)")
    public static Pair<Integer, Integer> getCodecProfileAndLevel(androidx.media3.common.a aVar) {
        return m42.getCodecProfileAndLevel(aVar);
    }

    @l1b
    public static sz9 getDecoderInfo(String str, boolean z, boolean z2) throws c {
        List<sz9> decoderInfos = getDecoderInfos(str, z, z2);
        if (decoderInfos.isEmpty()) {
            return null;
        }
        return decoderInfos.get(0);
    }

    public static synchronized List<sz9> getDecoderInfos(String str, boolean z, boolean z2) throws c {
        try {
            b bVar = new b(str, z, z2);
            HashMap<b, List<sz9>> map = b;
            List<sz9> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            ArrayList<sz9> decoderInfosInternal = getDecoderInfosInternal(bVar, new f(z, z2, str.equals(hfa.D)));
            if (z) {
                decoderInfosInternal.isEmpty();
            }
            applyWorkarounds(str, decoderInfosInternal);
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) decoderInfosInternal);
            map.put(bVar, qk7VarCopyOf);
            return qk7VarCopyOf;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    private static ArrayList<sz9> getDecoderInfosInternal(b bVar, d dVar) throws c {
        String codecMimeType;
        String str;
        int i;
        boolean z;
        String str2;
        try {
            ArrayList<sz9> arrayList = new ArrayList<>();
            String str3 = bVar.a;
            int codecCount = dVar.getCodecCount();
            boolean zSecureDecodersExplicit = dVar.secureDecodersExplicit();
            int i2 = 0;
            while (i2 < codecCount) {
                MediaCodecInfo codecInfoAt = dVar.getCodecInfoAt(i2);
                if (isAlias(codecInfoAt)) {
                    i = i2;
                    z = zSecureDecodersExplicit;
                } else {
                    String name = codecInfoAt.getName();
                    if (isCodecUsableDecoder(codecInfoAt, name, zSecureDecodersExplicit, str3) && (codecMimeType = getCodecMimeType(codecInfoAt, name, str3)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(codecMimeType);
                            boolean zIsFeatureSupported = dVar.isFeatureSupported("tunneled-playback", codecMimeType, capabilitiesForType);
                            boolean zIsFeatureRequired = dVar.isFeatureRequired("tunneled-playback", codecMimeType, capabilitiesForType);
                            boolean z2 = bVar.c;
                            if ((z2 || !zIsFeatureRequired) && (!z2 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = dVar.isFeatureSupported("secure-playback", codecMimeType, capabilitiesForType);
                                boolean zIsFeatureRequired2 = dVar.isFeatureRequired("secure-playback", codecMimeType, capabilitiesForType);
                                boolean z3 = bVar.b;
                                if ((z3 || !zIsFeatureRequired2) && (!z3 || zIsFeatureSupported2)) {
                                    boolean zIsHardwareAccelerated = isHardwareAccelerated(codecInfoAt, str3);
                                    boolean zIsSoftwareOnly = isSoftwareOnly(codecInfoAt, str3);
                                    boolean zIsVendor = isVendor(codecInfoAt);
                                    if (zSecureDecodersExplicit && bVar.b == zIsFeatureSupported2) {
                                        i = i2;
                                        z = zSecureDecodersExplicit;
                                        arrayList.add(sz9.newInstance(name, str3, codecMimeType, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor, false, false));
                                    } else {
                                        if (!zSecureDecodersExplicit) {
                                            try {
                                                if (!bVar.b) {
                                                    i = i2;
                                                    z = zSecureDecodersExplicit;
                                                    try {
                                                        arrayList.add(sz9.newInstance(name, str3, codecMimeType, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor, false, false));
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        str = name;
                                                        q49.e(a, "Failed to query codec " + str + " (" + codecMimeType + wja.d);
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                str = name;
                                                q49.e(a, "Failed to query codec " + str + " (" + codecMimeType + wja.d);
                                                throw e;
                                            }
                                        }
                                        codecMimeType = codecMimeType;
                                        i = i2;
                                        z = zSecureDecodersExplicit;
                                        if (!z && zIsFeatureSupported2) {
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                str2 = name;
                                                try {
                                                    sb.append(str2);
                                                    sb.append(".secure");
                                                    arrayList.add(sz9.newInstance(sb.toString(), str3, codecMimeType, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor, false, true));
                                                    return arrayList;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str = str2;
                                                    q49.e(a, "Failed to query codec " + str + " (" + codecMimeType + wja.d);
                                                    throw e;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                str2 = name;
                                            }
                                        }
                                    }
                                    q49.e(a, "Failed to query codec " + str + " (" + codecMimeType + wja.d);
                                    throw e;
                                }
                                i = i2;
                                z = zSecureDecodersExplicit;
                            } else {
                                i = i2;
                                z = zSecureDecodersExplicit;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            codecMimeType = codecMimeType;
                            str = name;
                        }
                    } else {
                        i = i2;
                        z = zSecureDecodersExplicit;
                    }
                }
                i2 = i + 1;
                zSecureDecodersExplicit = z;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new c(e7);
        }
    }

    @wmd({"#2.sampleMimeType"})
    public static List<sz9> getDecoderInfosSoftMatch(d0a d0aVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws c {
        List<sz9> decoderInfos = d0aVar.getDecoderInfos(aVar.o, z, z2);
        return qk7.builder().addAll((Iterable) decoderInfos).addAll((Iterable) getAlternativeDecoderInfos(d0aVar, aVar, z, z2)).build();
    }

    @vv1
    public static List<sz9> getDecoderInfosSortedByFormatSupport(List<sz9> list, final androidx.media3.common.a aVar) {
        ArrayList arrayList = new ArrayList(list);
        sortByScore(arrayList, new g() { // from class: m0a
            @Override // n0a.g
            public final int getScore(Object obj) {
                return n0a.lambda$getDecoderInfosSortedByFormatSupport$0(aVar, (sz9) obj);
            }
        });
        return arrayList;
    }

    @vv1
    public static List<sz9> getDecoderInfosSortedByFullFormatSupport(List<sz9> list, final androidx.media3.common.a aVar) {
        ArrayList arrayList = new ArrayList(list);
        sortByScore(arrayList, new g() { // from class: j0a
            @Override // n0a.g
            public final int getScore(Object obj) {
                return n0a.lambda$getDecoderInfosSortedByFullFormatSupport$1(aVar, (sz9) obj);
            }
        });
        return arrayList;
    }

    @vv1
    public static List<sz9> getDecoderInfosSortedBySoftwareOnly(List<sz9> list) {
        ArrayList arrayList = new ArrayList(list);
        sortByScore(arrayList, new g() { // from class: i0a
            @Override // n0a.g
            public final int getScore(Object obj) {
                return n0a.lambda$getDecoderInfosSortedBySoftwareOnly$2((sz9) obj);
            }
        });
        return qk7.copyOf((Collection) arrayList);
    }

    @l1b
    public static sz9 getDecryptOnlyDecoderInfo() throws c {
        return getDecoderInfo(hfa.P, false, false);
    }

    @l1b
    public static Pair<Integer, Integer> getHevcBaseLayerCodecProfileAndLevel(androidx.media3.common.a aVar) {
        String h265BaseLayerCodecsString = wra.getH265BaseLayerCodecsString(aVar.r);
        if (h265BaseLayerCodecsString == null) {
            return null;
        }
        return m42.getHevcProfileAndLevel(h265BaseLayerCodecsString, x8h.split(h265BaseLayerCodecsString.trim(), "\\."), aVar.E);
    }

    private static boolean isAlias(MediaCodecInfo mediaCodecInfo) {
        return Build.VERSION.SDK_INT >= 29 && isAliasV29(mediaCodecInfo);
    }

    @smd(29)
    private static boolean isAliasV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean isCodecUsableDecoder(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        return z || !str.endsWith(".secure");
    }

    private static boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? isHardwareAcceleratedV29(mediaCodecInfo) : !isSoftwareOnly(mediaCodecInfo, str);
    }

    @smd(29)
    private static boolean isHardwareAcceleratedV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return isSoftwareOnlyV29(mediaCodecInfo);
        }
        if (hfa.isAudio(str)) {
            return true;
        }
        String lowerCase = e80.toLowerCase(mediaCodecInfo.getName());
        if (lowerCase.startsWith("arc.")) {
            return false;
        }
        if (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) {
            return true;
        }
        return (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")) ? false : true;
    }

    @smd(29)
    private static boolean isSoftwareOnlyV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean isVendor(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return isVendorV29(mediaCodecInfo);
        }
        String lowerCase = e80.toLowerCase(mediaCodecInfo.getName());
        return (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) ? false : true;
    }

    @smd(29)
    private static boolean isVendorV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$applyWorkarounds$3(sz9 sz9Var) {
        String str = sz9Var.a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getDecoderInfosSortedByFormatSupport$0(androidx.media3.common.a aVar, sz9 sz9Var) {
        return sz9Var.isFormatFunctionallySupported(aVar) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getDecoderInfosSortedByFullFormatSupport$1(androidx.media3.common.a aVar, sz9 sz9Var) {
        try {
            return sz9Var.isFormatSupported(aVar) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getDecoderInfosSortedBySoftwareOnly$2(sz9 sz9Var) {
        return (sz9Var.i ? 2 : 0) + (!sz9Var.j ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortByScore$4(g gVar, Object obj, Object obj2) {
        return gVar.getScore(obj2) - gVar.getScore(obj);
    }

    public static int maxH264DecodableFrameSize() throws c {
        if (c == -1) {
            int iMax = 0;
            sz9 decoderInfo = getDecoderInfo(hfa.j, false, false);
            if (decoderInfo != null) {
                MediaCodecInfo.CodecProfileLevel[] profileLevels = decoderInfo.getProfileLevels();
                int length = profileLevels.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(avcLevelToMaxFrameSize(profileLevels[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, 345600);
            }
            c = iMax;
        }
        return c;
    }

    private static <T> void sortByScore(List<T> list, final g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: k0a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n0a.lambda$sortByScore$4(gVar, obj, obj2);
            }
        });
    }

    public static void warmDecoderInfoCache(String str, boolean z, boolean z2) {
        try {
            getDecoderInfos(str, z, z2);
        } catch (c e2) {
            q49.e(a, "Codec warming failed", e2);
        }
    }
}
