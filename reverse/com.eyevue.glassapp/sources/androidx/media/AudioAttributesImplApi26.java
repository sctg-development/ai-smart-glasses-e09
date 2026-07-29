package androidx.media;

import android.media.AudioAttributes;
import defpackage.fpd;
import defpackage.kya;
import defpackage.smd;

/* JADX INFO: loaded from: classes3.dex */
@smd(26)
@fpd({fpd.a.LIBRARY})
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {

    public static class a extends AudioAttributesImplApi21.a {
        public a() {
        }

        @Override // androidx.media.AudioAttributesImplApi21.a, androidx.media.AudioAttributesImpl.a
        @kya
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi26(this.a.build());
        }

        public a(Object obj) {
            super(obj);
        }

        @Override // androidx.media.AudioAttributesImplApi21.a, androidx.media.AudioAttributesImpl.a
        @kya
        public a setUsage(int i) {
            this.a.setUsage(i);
            return this;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public AudioAttributesImplApi26() {
    }

    @Override // androidx.media.AudioAttributesImplApi21, androidx.media.AudioAttributesImpl
    public int getVolumeControlStream() {
        return this.a.getVolumeControlStream();
    }

    public AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }
}
