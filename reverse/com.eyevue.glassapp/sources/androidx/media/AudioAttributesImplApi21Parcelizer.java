package androidx.media;

import android.media.AudioAttributes;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(bdh bdhVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) bdhVar.readParcelable(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = bdhVar.readInt(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, bdh bdhVar) {
        bdhVar.setSerializationFlags(false, false);
        bdhVar.writeParcelable(audioAttributesImplApi21.a, 1);
        bdhVar.writeInt(audioAttributesImplApi21.b, 2);
    }
}
