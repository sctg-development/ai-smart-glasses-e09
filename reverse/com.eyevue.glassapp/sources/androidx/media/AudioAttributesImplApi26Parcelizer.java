package androidx.media;

import android.media.AudioAttributes;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(bdh bdhVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) bdhVar.readParcelable(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = bdhVar.readInt(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, bdh bdhVar) {
        bdhVar.setSerializationFlags(false, false);
        bdhVar.writeParcelable(audioAttributesImplApi26.a, 1);
        bdhVar.writeInt(audioAttributesImplApi26.b, 2);
    }
}
