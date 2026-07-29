package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjm;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class yci implements k9i {
    public final Set a;
    public final qn.b b;
    public final AppMeasurementSdk c;
    public final uci d;

    public yci(AppMeasurementSdk appMeasurementSdk, qn.b bVar) {
        this.b = bVar;
        this.c = appMeasurementSdk;
        uci uciVar = new uci(this);
        this.d = uciVar;
        appMeasurementSdk.registerOnMeasurementEventListener(uciVar);
        this.a = new HashSet();
    }

    public final /* synthetic */ qn.b a() {
        return this.b;
    }

    @Override // defpackage.k9i
    public final qn.b zza() {
        return this.b;
    }

    @Override // defpackage.k9i
    public final void zzb(Set set) {
        Set set2 = this.a;
        set2.clear();
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashSet.size() >= 50) {
                break;
            }
            int i = jci.g;
            if (str != null && str.length() != 0) {
                int iCodePointAt = str.codePointAt(0);
                if (!Character.isLetter(iCodePointAt)) {
                    if (iCodePointAt == 95) {
                        iCodePointAt = 95;
                    }
                }
                int length = str.length();
                int iCharCount = Character.charCount(iCodePointAt);
                while (true) {
                    if (iCharCount >= length) {
                        if (str.length() == 0) {
                            break;
                        }
                        int iCodePointAt2 = str.codePointAt(0);
                        if (!Character.isLetter(iCodePointAt2)) {
                            break;
                        }
                        int length2 = str.length();
                        int iCharCount2 = Character.charCount(iCodePointAt2);
                        while (true) {
                            if (iCharCount2 < length2) {
                                int iCodePointAt3 = str.codePointAt(iCharCount2);
                                if (iCodePointAt3 != 95 && !Character.isLetterOrDigit(iCodePointAt3)) {
                                    break;
                                } else {
                                    iCharCount2 += Character.charCount(iCodePointAt3);
                                }
                            } else {
                                String strZzb = zzjm.zzb(str);
                                if (strZzb != null) {
                                    str = strZzb;
                                }
                                Preconditions.checkNotNull(str);
                                hashSet.add(str);
                                break;
                            }
                        }
                    } else {
                        int iCodePointAt4 = str.codePointAt(iCharCount);
                        if (iCodePointAt4 != 95 && !Character.isLetterOrDigit(iCodePointAt4)) {
                            break;
                        } else {
                            iCharCount += Character.charCount(iCodePointAt4);
                        }
                    }
                }
            }
        }
        set2.addAll(hashSet);
    }

    @Override // defpackage.k9i
    public final void zzc() {
        this.a.clear();
    }
}
