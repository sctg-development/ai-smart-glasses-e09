package androidx.media;

import defpackage.edh;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public interface AudioAttributesImpl extends edh {

    public interface a {
        @kya
        AudioAttributesImpl build();

        @kya
        a setContentType(int i);

        @kya
        a setFlags(int i);

        @kya
        a setLegacyStreamType(int i);

        @kya
        a setUsage(int i);
    }

    @l1b
    Object getAudioAttributes();

    int getContentType();

    int getFlags();

    int getLegacyStreamType();

    int getRawLegacyStreamType();

    int getUsage();

    int getVolumeControlStream();
}
