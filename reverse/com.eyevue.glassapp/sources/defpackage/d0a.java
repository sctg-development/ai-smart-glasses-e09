package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface d0a {
    public static final d0a a = new d0a() { // from class: b0a
        @Override // defpackage.d0a
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return n0a.getDecoderInfos(str, z, z2);
        }
    };
    public static final d0a b = new d0a() { // from class: c0a
        @Override // defpackage.d0a
        public final List getDecoderInfos(String str, boolean z, boolean z2) {
            return d0a.lambda$static$0(str, z, z2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ List lambda$static$0(String str, boolean z, boolean z2) throws n0a.c {
        return n0a.getDecoderInfosSortedBySoftwareOnly(a.getDecoderInfos(str, z, z2));
    }

    List<sz9> getDecoderInfos(String str, boolean z, boolean z2) throws n0a.c;
}
