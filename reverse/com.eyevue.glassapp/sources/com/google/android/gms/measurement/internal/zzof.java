package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import defpackage.b15;
import defpackage.mkh;
import defpackage.ml7;
import defpackage.qk7;
import defpackage.u33;
import defpackage.uk7;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzof {
    static final qk7 zza = qk7.of("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    public static final /* synthetic */ int zzb = 0;

    public static String zza(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static int zzb(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Code duplicated, block: B:52:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0207  */
    /* JADX WARN: Code duplicated, block: B:72:0x023b  */
    @mkh
    public static final boolean zzc(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        char c;
        int i12;
        zzoe zzoeVar;
        int iOrdinal;
        char c2;
        int iZze = zze(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (iZze > 0) {
            i7 = i3;
            if (i7 == 1) {
                i6 = i2;
                if (i6 != 1) {
                    i7 = 1;
                } else {
                    i9 = 1;
                    i8 = 1;
                }
                if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i5, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_NOT_ALLOWED) {
                    c2 = '3';
                } else {
                    if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                        i10 = i5;
                        i11 = 1;
                        if (i10 == 1) {
                            if (ml7Var.contains(str)) {
                                if (iZze > 0 && cArr[iZze] != '2') {
                                    cArr[iZze] = '1';
                                }
                                return true;
                            }
                            c = '2';
                            i12 = 1;
                        }
                        if (uk7Var.containsKey(zzkpVar) || (zzoeVar = (zzoe) uk7Var.get(zzkpVar)) == null) {
                            c2 = '0';
                        } else {
                            iOrdinal = zzoeVar.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != i11) {
                                    if (iOrdinal != 2) {
                                        return zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) : zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                                    }
                                    if (iOrdinal == 3) {
                                        return zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) : zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                                    }
                                    c2 = '0';
                                } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                    return zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                                }
                            } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                                return zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                            }
                            c2 = '8';
                        }
                    } else {
                        i10 = i5;
                        i11 = 1;
                    }
                    c = '2';
                    i12 = i10;
                    if (uk7Var.containsKey(zzkpVar)) {
                        c2 = '0';
                    } else {
                        iOrdinal = zzoeVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != i11) {
                                if (iOrdinal != 2) {
                                    if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                                    }
                                }
                                if (iOrdinal == 3) {
                                    if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                    }
                                }
                                c2 = '0';
                            } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                return zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                            }
                        } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            return zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                        }
                        c2 = '8';
                    }
                }
                if (iZze <= 0 && cArr[iZze] != '2') {
                    cArr[iZze] = c2;
                    return false;
                }
            }
            i6 = i2;
            cArr[iZze] = '2';
        } else {
            i6 = i2;
            i7 = i3;
        }
        i8 = i7;
        i9 = i6;
        if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i5, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c2 = '3';
        } else {
            if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                i10 = i5;
                i11 = 1;
                if (i10 == 1) {
                    if (ml7Var.contains(str)) {
                        if (iZze > 0) {
                            cArr[iZze] = '1';
                        }
                        return true;
                    }
                    c = '2';
                    i12 = 1;
                }
                if (uk7Var.containsKey(zzkpVar)) {
                    c2 = '0';
                } else {
                    iOrdinal = zzoeVar.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != i11) {
                            if (iOrdinal != 2) {
                                if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                                }
                            }
                            if (iOrdinal == 3) {
                                if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                }
                            }
                            c2 = '0';
                        } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                            return zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                        }
                    } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                        return zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                    }
                    c2 = '8';
                }
            } else {
                i10 = i5;
                i11 = 1;
            }
            c = '2';
            i12 = i10;
            if (uk7Var.containsKey(zzkpVar)) {
                c2 = '0';
            } else {
                iOrdinal = zzoeVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != i11) {
                        if (iOrdinal != 2) {
                            if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            }
                        }
                        if (iOrdinal == 3) {
                            if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                            }
                        }
                        c2 = '0';
                    } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return zzh(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                    }
                } else if (zzi(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return zzg(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i9, i8, i4, i12, str, str2, str3, z, z2, true);
                }
                c2 = '8';
            }
        }
        return iZze <= 0 ? false : false;
    }

    public static final Map zzd(uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (!z3) {
            return uk7.of();
        }
        com.google.android.gms.internal.measurement.zzkp zzkpVar = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar = (com.google.android.gms.internal.measurement.zzkq) uk7Var2.get(zzkpVar);
        com.google.android.gms.internal.measurement.zzkp zzkpVar2 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar2 = (com.google.android.gms.internal.measurement.zzkq) uk7Var2.get(zzkpVar2);
        com.google.android.gms.internal.measurement.zzkp zzkpVar3 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        com.google.android.gms.internal.measurement.zzkq zzkqVar3 = (com.google.android.gms.internal.measurement.zzkq) uk7Var2.get(zzkpVar3);
        com.google.android.gms.internal.measurement.zzkp zzkpVar4 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar4 = (com.google.android.gms.internal.measurement.zzkq) uk7Var2.get(zzkpVar4);
        uk7.d dVarPut = uk7.builder().put("Version", b15.Y4);
        String str4 = u33.l;
        uk7.d dVarPutAll = dVarPut.put("VendorConsent", true != z ? u33.l : "1").put("VendorLegitimateInterest", true != z2 ? u33.l : "1").put("gdprApplies", i3 != 1 ? u33.l : "1").put("EnableAdvertiserConsentMode", i2 != 1 ? u33.l : "1").put("PolicyVersion", String.valueOf(i4)).put("CmpSdkID", String.valueOf(i)).put("PurposeOneTreatment", i5 != 1 ? u33.l : "1").put("PublisherCC", str).put("PublisherRestrictions1", String.valueOf(zzkqVar != null ? zzkqVar.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza())).put("PublisherRestrictions3", String.valueOf(zzkqVar2 != null ? zzkqVar2.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza())).put("PublisherRestrictions4", String.valueOf(zzkqVar3 != null ? zzkqVar3.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza())).put("PublisherRestrictions7", String.valueOf(zzkqVar4 != null ? zzkqVar4.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza())).putAll(uk7.of("Purpose1", zzf(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true), "Purpose3", zzf(zzkpVar2, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true), "Purpose4", zzf(zzkpVar3, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true), "Purpose7", zzf(zzkpVar4, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true)));
        Object obj = true != zzc(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? u33.l : "1";
        Object obj2 = true != zzc(zzkpVar2, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? u33.l : "1";
        Object obj3 = true != zzc(zzkpVar3, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true) ? u33.l : "1";
        if (true == zzc(zzkpVar4, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true)) {
            str4 = "1";
        }
        return dVarPutAll.putAll(uk7.of("AuthorizePurpose1", (String) obj, "AuthorizePurpose3", (String) obj2, "AuthorizePurpose4", (String) obj3, "AuthorizePurpose7", str4, "PurposeDiagnostics", new String(cArr))).buildOrThrow();
    }

    private static final int zze(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String zzf(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        String strValueOf = u33.l;
        String strValueOf2 = (zIsEmpty || str2.length() < zzkpVar.zza()) ? u33.l : String.valueOf(str2.charAt(zzkpVar.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzkpVar.zza()) {
            strValueOf = String.valueOf(str3.charAt(zzkpVar.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    private static final boolean zzg(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int iZze = zze(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (!z) {
            c = '4';
        } else {
            if (str2.length() >= zzkpVar.zza()) {
                char cCharAt = str2.charAt(zzkpVar.zza() - 1);
                boolean z4 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '6' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c;
        }
        return false;
    }

    private static final boolean zzh(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int iZze = zze(zzkpVar, uk7Var, uk7Var2, ml7Var, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, true);
        if (!z2) {
            c = '5';
        } else {
            if (str3.length() >= zzkpVar.zza()) {
                char cCharAt = str3.charAt(zzkpVar.zza() - 1);
                boolean z4 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '7' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c;
        }
        return false;
    }

    private static final com.google.android.gms.internal.measurement.zzkq zzi(com.google.android.gms.internal.measurement.zzkp zzkpVar, uk7 uk7Var, uk7 uk7Var2, ml7 ml7Var, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        return (com.google.android.gms.internal.measurement.zzkq) uk7Var2.getOrDefault(zzkpVar, com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
