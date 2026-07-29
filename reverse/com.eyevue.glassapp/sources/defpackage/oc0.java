package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class oc0 {

    @mkh
    public static final int c = 10;

    @mkh
    public static final int d = 48000;
    public static final oc0 e = new oc0(qk7.of(e.d));

    @nrf({"InlinedApi"})
    public static final qk7<Integer> f = qk7.of(2, 5, 6);

    @mkh
    public static final uk7<Integer, Integer> g = new uk7.d().put(5, 6).put(17, 6).put(7, 6).put(30, 10).put(18, 6).put(6, 8).put(8, 8).put(14, 8).buildOrThrow();
    public static final String h = "external_surround_sound_enabled";
    public static final String i = "use_external_surround_sound_flag";
    public final SparseArray<e> a;
    public final int b;

    @smd(23)
    public static final class b {
        private b() {
        }

        private static ml7<Integer> getAllBluetoothDeviceTypes() {
            ml7.a aVarAdd = new ml7.a().add((Object[]) new Integer[]{8, 7});
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                aVarAdd.add((Object[]) new Integer[]{26, 27});
            }
            if (i >= 33) {
                aVarAdd.add(30);
            }
            return aVarAdd.build();
        }

        public static boolean isBluetoothConnected(AudioManager audioManager, @l1b ad0 ad0Var) {
            AudioDeviceInfo[] devices = ad0Var == null ? ((AudioManager) r80.checkNotNull(audioManager)).getDevices(2) : new AudioDeviceInfo[]{ad0Var.a};
            ml7<Integer> allBluetoothDeviceTypes = getAllBluetoothDeviceTypes();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (allBluetoothDeviceTypes.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    @smd(29)
    public static final class c {
        private c() {
        }

        public static qk7<Integer> getDirectPlaybackSupportedEncodings(dc0 dc0Var) {
            qk7.a aVarBuilder = qk7.builder();
            i3h<Integer> it = oc0.g.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (Build.VERSION.SDK_INT >= x8h.getApiLevelThatAudioFormatIntroducedAudioEncoding(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), dc0Var.getAudioAttributesV21().a)) {
                    aVarBuilder.add(next);
                }
            }
            aVarBuilder.add(2);
            return aVarBuilder.build();
        }

        public static int getMaxSupportedChannelCountForPassthrough(int i, int i2, dc0 dc0Var) {
            for (int i3 = 10; i3 > 0; i3--) {
                int audioTrackChannelConfig = x8h.getAudioTrackChannelConfig(i3);
                if (audioTrackChannelConfig != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(audioTrackChannelConfig).build(), dc0Var.getAudioAttributesV21().a)) {
                    return i3;
                }
            }
            return 0;
        }
    }

    @smd(33)
    public static final class d {
        private d() {
        }

        public static oc0 getCapabilitiesInternalForDirectPlayback(AudioManager audioManager, dc0 dc0Var) {
            return new oc0(oc0.getAudioProfiles(audioManager.getDirectProfilesForAttributes(dc0Var.getAudioAttributesV21().a)));
        }

        @l1b
        public static ad0 getDefaultRoutedDeviceForAttributes(AudioManager audioManager, dc0 dc0Var) {
            List audioDevicesForAttributes = ((AudioManager) r80.checkNotNull(audioManager)).getAudioDevicesForAttributes(dc0Var.getAudioAttributesV21().a);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new ad0((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        }
    }

    @nrf({"UnprotectedReceiver"})
    public static oc0 b(Context context, dc0 dc0Var, @l1b ad0 ad0Var) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), dc0Var, ad0Var);
    }

    @nrf({"InlinedApi"})
    public static oc0 c(Context context, @l1b Intent intent, dc0 dc0Var, @l1b ad0 ad0Var) {
        AudioManager audioManager = kd0.getAudioManager(context);
        if (ad0Var == null) {
            ad0Var = Build.VERSION.SDK_INT >= 33 ? d.getDefaultRoutedDeviceForAttributes(audioManager, dc0Var) : null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 && (x8h.isTv(context) || x8h.isAutomotive(context))) {
            return d.getCapabilitiesInternalForDirectPlayback(audioManager, dc0Var);
        }
        if (b.isBluetoothConnected(audioManager, ad0Var)) {
            return e;
        }
        ml7.a aVar = new ml7.a();
        aVar.add(2);
        if (i2 >= 29 && (x8h.isTv(context) || x8h.isAutomotive(context))) {
            aVar.addAll((Iterable) c.getDirectPlaybackSupportedEncodings(dc0Var));
            return new oc0(getAudioProfiles(y08.toArray(aVar.build()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, i, 0) == 1;
        if ((z || deviceMaySetExternalSurroundSoundGlobalSetting()) && Settings.Global.getInt(contentResolver, h, 0) == 1) {
            aVar.addAll((Iterable) f);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new oc0(getAudioProfiles(y08.toArray(aVar.build()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.addAll((Iterable) y08.asList(intArrayExtra));
        }
        return new oc0(getAudioProfiles(y08.toArray(aVar.build()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    @l1b
    public static Uri d() {
        if (deviceMaySetExternalSurroundSoundGlobalSetting()) {
            return Settings.Global.getUriFor(h);
        }
        return null;
    }

    private static boolean deviceMaySetExternalSurroundSoundGlobalSetting() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @smd(33)
    @nrf({"WrongConstant"})
    public static qk7<e> getAudioProfiles(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(y08.asList(12)));
        for (int i2 = 0; i2 < list.size(); i2++) {
            AudioProfile audioProfileA = kc0.a(list.get(i2));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (x8h.isEncodingLinearPcm(format) || g.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) r80.checkNotNull((Set) map.get(Integer.valueOf(format)))).addAll(y08.asList(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(y08.asList(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        qk7.a aVarBuilder = qk7.builder();
        for (Map.Entry entry : map.entrySet()) {
            aVarBuilder.add(new e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarBuilder.build();
    }

    @Deprecated
    public static oc0 getCapabilities(Context context) {
        return getCapabilities(context, dc0.h, null);
    }

    private static int getChannelConfigForPassthrough(int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 <= 28) {
            if (i2 == 7) {
                i2 = 8;
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                i2 = 6;
            }
        }
        if (i3 <= 26 && "fugu".equals(Build.DEVICE) && i2 == 1) {
            i2 = 2;
        }
        return x8h.getAudioTrackChannelConfig(i2);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc0)) {
            return false;
        }
        oc0 oc0Var = (oc0) obj;
        return x8h.contentEquals(this.a, oc0Var.a) && this.b == oc0Var.b;
    }

    @l1b
    @Deprecated
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(androidx.media3.common.a aVar) {
        return getEncodingAndChannelConfigForPassthrough(aVar, dc0.h);
    }

    public int getMaxChannelCount() {
        return this.b;
    }

    public int hashCode() {
        return this.b + (x8h.contentHashCode(this.a) * 31);
    }

    @Deprecated
    public boolean isPassthroughPlaybackSupported(androidx.media3.common.a aVar) {
        return isPassthroughPlaybackSupported(aVar, dc0.h);
    }

    public boolean supportsEncoding(int i2) {
        return x8h.contains(this.a, i2);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }

    @Deprecated
    public oc0(@l1b int[] iArr, int i2) {
        this(getAudioProfiles(iArr, i2));
    }

    public static oc0 getCapabilities(Context context, dc0 dc0Var, @l1b AudioDeviceInfo audioDeviceInfo) {
        return b(context, dc0Var, audioDeviceInfo != null ? new ad0(audioDeviceInfo) : null);
    }

    @l1b
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(androidx.media3.common.a aVar, dc0 dc0Var) {
        int encoding = hfa.getEncoding((String) r80.checkNotNull(aVar.o), aVar.k);
        if (!g.containsKey(Integer.valueOf(encoding))) {
            return null;
        }
        if (encoding == 18 && !supportsEncoding(18)) {
            encoding = 6;
        } else if ((encoding == 8 && !supportsEncoding(8)) || (encoding == 30 && !supportsEncoding(30))) {
            encoding = 7;
        }
        if (!supportsEncoding(encoding)) {
            return null;
        }
        e eVar = (e) r80.checkNotNull(this.a.get(encoding));
        int maxSupportedChannelCountForPassthrough = aVar.G;
        if (maxSupportedChannelCountForPassthrough == -1 || encoding == 18) {
            int i2 = aVar.H;
            if (i2 == -1) {
                i2 = 48000;
            }
            maxSupportedChannelCountForPassthrough = eVar.getMaxSupportedChannelCountForPassthrough(i2, dc0Var);
        } else if (!aVar.o.equals(hfa.a0) || Build.VERSION.SDK_INT >= 33) {
            if (!eVar.supportsChannelCount(maxSupportedChannelCountForPassthrough)) {
                return null;
            }
        } else if (maxSupportedChannelCountForPassthrough > 10) {
            return null;
        }
        int channelConfigForPassthrough = getChannelConfigForPassthrough(maxSupportedChannelCountForPassthrough);
        if (channelConfigForPassthrough == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(encoding), Integer.valueOf(channelConfigForPassthrough));
    }

    public boolean isPassthroughPlaybackSupported(androidx.media3.common.a aVar, dc0 dc0Var) {
        return getEncodingAndChannelConfigForPassthrough(aVar, dc0Var) != null;
    }

    private oc0(List<e> list) {
        this.a = new SparseArray<>();
        for (int i2 = 0; i2 < list.size(); i2++) {
            e eVar = list.get(i2);
            this.a.put(eVar.a, eVar);
        }
        int iMax = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            iMax = Math.max(iMax, this.a.valueAt(i3).b);
        }
        this.b = iMax;
    }

    public static final class e {
        public static final e d;
        public final int a;
        public final int b;

        @l1b
        public final ml7<Integer> c;

        static {
            d = Build.VERSION.SDK_INT >= 33 ? new e(2, getAllChannelMasksForMaxChannelCount(10)) : new e(2, 10);
        }

        @smd(33)
        public e(int i, Set<Integer> set) {
            this.a = i;
            ml7<Integer> ml7VarCopyOf = ml7.copyOf((Collection) set);
            this.c = ml7VarCopyOf;
            i3h<Integer> it = ml7VarCopyOf.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.b = iMax;
        }

        private static ml7<Integer> getAllChannelMasksForMaxChannelCount(int i) {
            ml7.a aVar = new ml7.a();
            for (int i2 = 1; i2 <= i; i2++) {
                aVar.add(Integer.valueOf(x8h.getAudioTrackChannelConfig(i2)));
            }
            return aVar.build();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.a == eVar.a && this.b == eVar.b && Objects.equals(this.c, eVar.c);
        }

        public int getMaxSupportedChannelCountForPassthrough(int i, dc0 dc0Var) {
            if (this.c != null) {
                return this.b;
            }
            return Build.VERSION.SDK_INT >= 29 ? c.getMaxSupportedChannelCountForPassthrough(this.a, i, dc0Var) : ((Integer) r80.checkNotNull(oc0.g.getOrDefault(Integer.valueOf(this.a), 0))).intValue();
        }

        public int hashCode() {
            int i = ((this.a * 31) + this.b) * 31;
            ml7<Integer> ml7Var = this.c;
            return i + (ml7Var == null ? 0 : ml7Var.hashCode());
        }

        public boolean supportsChannelCount(int i) {
            if (this.c == null) {
                return i <= this.b;
            }
            int audioTrackChannelConfig = x8h.getAudioTrackChannelConfig(i);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            return this.c.contains(Integer.valueOf(audioTrackChannelConfig));
        }

        public String toString() {
            return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
        }

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = null;
        }
    }

    private static qk7<e> getAudioProfiles(@l1b int[] iArr, int i2) {
        qk7.a aVarBuilder = qk7.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            aVarBuilder.add(new e(i3, i2));
        }
        return aVarBuilder.build();
    }
}
