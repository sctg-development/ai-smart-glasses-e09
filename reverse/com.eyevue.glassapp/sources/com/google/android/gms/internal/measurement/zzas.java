package com.google.android.gms.internal.measurement;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.tk1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class zzas implements Iterable, zzao {
    private final String zza;

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzar(this);
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }

    public final /* synthetic */ String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return this.zza;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:105:0x0199  */
    /* JADX WARN: Code duplicated, block: B:106:0x01af  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x0208  */
    /* JADX WARN: Code duplicated, block: B:113:0x0222  */
    /* JADX WARN: Code duplicated, block: B:116:0x022c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0245  */
    /* JADX WARN: Code duplicated, block: B:120:0x0275  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:124:0x029a  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:140:0x030e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0316  */
    /* JADX WARN: Code duplicated, block: B:145:0x0319 A[LOOP:0: B:144:0x0317->B:145:0x0319, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x032d  */
    /* JADX WARN: Code duplicated, block: B:149:0x033f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0353  */
    /* JADX WARN: Code duplicated, block: B:153:0x035c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0367  */
    /* JADX WARN: Code duplicated, block: B:157:0x0377  */
    /* JADX WARN: Code duplicated, block: B:158:0x038a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0397  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:164:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:170:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:171:0x040b  */
    /* JADX WARN: Code duplicated, block: B:173:0x041f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0435  */
    /* JADX WARN: Code duplicated, block: B:178:0x0449  */
    /* JADX WARN: Code duplicated, block: B:180:0x044d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0473  */
    /* JADX WARN: Code duplicated, block: B:183:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:185:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:189:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:190:0x0505  */
    /* JADX WARN: Code duplicated, block: B:191:0x0509  */
    /* JADX WARN: Code duplicated, block: B:194:0x0521  */
    /* JADX WARN: Code duplicated, block: B:197:0x0536  */
    /* JADX WARN: Code duplicated, block: B:198:0x0539  */
    /* JADX WARN: Code duplicated, block: B:201:0x0552  */
    /* JADX WARN: Code duplicated, block: B:202:0x0555  */
    /* JADX WARN: Code duplicated, block: B:204:0x056a  */
    /* JADX WARN: Code duplicated, block: B:207:0x057f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0596  */
    /* JADX WARN: Code duplicated, block: B:213:0x05be  */
    /* JADX WARN: Code duplicated, block: B:215:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:216:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:223:0x0602  */
    /* JADX WARN: Code duplicated, block: B:224:0x0606  */
    /* JADX WARN: Code duplicated, block: B:226:0x0612  */
    /* JADX WARN: Code duplicated, block: B:229:0x0620 A[LOOP:1: B:227:0x061a->B:229:0x0620, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:232:0x0641  */
    /* JADX WARN: Code duplicated, block: B:234:0x0651  */
    /* JADX WARN: Code duplicated, block: B:235:0x066a  */
    /* JADX WARN: Code duplicated, block: B:247:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be A[PHI: r6
      0x00be: PHI (r6v50 java.lang.String) = 
      (r6v5 java.lang.String)
      (r6v6 java.lang.String)
      (r6v7 java.lang.String)
      (r6v8 java.lang.String)
      (r6v10 java.lang.String)
      (r6v11 java.lang.String)
      (r6v12 java.lang.String)
      (r6v13 java.lang.String)
      (r6v14 java.lang.String)
      (r6v15 java.lang.String)
      (r6v16 java.lang.String)
      (r6v17 java.lang.String)
      (r6v18 java.lang.String)
      (r6v19 java.lang.String)
      (r6v22 java.lang.String)
      (r6v23 java.lang.String)
      (r6v51 java.lang.String)
     binds: [B:93:0x015c, B:90:0x0151, B:87:0x0145, B:259:?, B:258:?, B:257:?, B:256:?, B:255:?, B:254:?, B:253:?, B:252:?, B:251:?, B:250:?, B:249:?, B:248:?, B:247:?, B:43:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0111  */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0130  */
    /* JADX WARN: Code duplicated, block: B:83:0x0133  */
    /* JADX WARN: Code duplicated, block: B:85:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x014b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x0156  */
    /* JADX WARN: Code duplicated, block: B:94:0x015e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x016e A[PHI: r6 r12
      0x016e: PHI (r6v49 java.lang.String) = (r6v4 java.lang.String), (r6v50 java.lang.String) binds: [B:96:0x016a, B:44:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r12v7 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:96:0x016a, B:44:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String str, zzg zzgVar, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b;
        String strZzc;
        int iZzi;
        zzas zzasVar;
        StringBuilder sb;
        int i;
        zzao zzasVar2;
        zzao zzaoVarZza;
        double dDoubleValue;
        zzao zzahVar;
        int i2;
        double dDoubleValue2;
        double dZzi;
        String strZzc2;
        Matcher matcher;
        zzao zzaoVarZza2;
        String str6;
        String str7;
        int iIndexOf;
        int i3;
        Matcher matcher2;
        String str8;
        double dDoubleValue3;
        double dZzi2;
        double dMin;
        double length;
        double dZzi3;
        double dMin2;
        String str9;
        ArrayList arrayList;
        String strZzc3;
        long jZzh;
        String[] strArrSplit;
        int length2;
        int i4;
        int i5;
        int i6;
        boolean zIsEmpty;
        String str10;
        zzg zzgVar2;
        int iZzi2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !FirebaseAnalytics.c.o.equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str) && !"toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str)) {
                str3 = "trim";
                if (!str3.equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = r6;
                    if (str.equals(str5)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    if (str.equals("toString")) {
                        b = 14;
                        str5 = r6;
                    }
                    str5 = "hasOwnProperty";
                    b = -1;
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b = 12;
                        str5 = r6;
                    }
                    str5 = "hasOwnProperty";
                    b = -1;
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = r6;
                        b = 0;
                    } else {
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str4 = "charAt";
                        str5 = r6;
                        b = 1;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b = 13;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals(FirebaseAnalytics.c.o)) {
                        b = 7;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b = 11;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b = 4;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals("toUpperCase")) {
                        b = 15;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals(str3)) {
                        b = 16;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b = 5;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b = 8;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b = 9;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b = 10;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b = 6;
                        str4 = "charAt";
                        str5 = r6;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        str4 = "charAt";
                        str5 = r6;
                        b = 3;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b = -1;
                    }
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                    break;
            }
            strZzc = "undefined";
            switch (b) {
                case 0:
                    zzh.zzc(str4, 1, list);
                    if (list.isEmpty()) {
                        iZzi = 0;
                    } else {
                        iZzi = (int) zzh.zzi(zzgVar.zza((zzao) list.get(0)).zzd().doubleValue());
                    }
                    String str11 = this.zza;
                    return (iZzi >= 0 || iZzi >= str11.length()) ? zzao.zzm : new zzas(String.valueOf(str11.charAt(iZzi)));
                case 1:
                    zzasVar = this;
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(zzasVar.zza);
                        for (i = 0; i < list.size(); i++) {
                            sb.append(zzgVar.zza((zzao) list.get(i)).zzc());
                        }
                        zzasVar2 = new zzas(sb.toString());
                        return zzasVar2;
                    }
                    return zzasVar;
                case 2:
                    zzasVar = this;
                    zzh.zza(str5, 1, list);
                    String str12 = zzasVar.zza;
                    zzaoVarZza = zzgVar.zza((zzao) list.get(0));
                    if (tk1.f.equals(zzaoVarZza.zzc())) {
                        zzahVar = zzao.zzk;
                    } else {
                        dDoubleValue = zzaoVarZza.zzd().doubleValue();
                        if (dDoubleValue == Math.floor(dDoubleValue) || (i2 = (int) dDoubleValue) < 0 || i2 >= str12.length()) {
                            zzahVar = zzao.zzl;
                        } else {
                            zzahVar = zzao.zzk;
                        }
                    }
                    return zzahVar;
                case 3:
                    zzasVar = this;
                    zzh.zzc("indexOf", 2, list);
                    zzasVar2 = new zzah(Double.valueOf(zzasVar.zza.indexOf(list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined", (int) zzh.zzi(list.size() >= 2 ? zzgVar.zza((zzao) list.get(1)).zzd().doubleValue() : 0.0d))));
                    return zzasVar2;
                case 4:
                    zzasVar = this;
                    zzh.zzc("lastIndexOf", 2, list);
                    String str13 = zzasVar.zza;
                    String strZzc4 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dZzi = Double.POSITIVE_INFINITY;
                    } else {
                        dZzi = zzh.zzi(dDoubleValue2);
                    }
                    zzasVar2 = new zzah(Double.valueOf(str13.lastIndexOf(strZzc4, (int) dZzi)));
                    return zzasVar2;
                case 5:
                    zzasVar = this;
                    zzh.zzc("match", 1, list);
                    String str14 = zzasVar.zza;
                    if (list.size() <= 0) {
                        strZzc2 = "";
                    } else {
                        strZzc2 = zzgVar.zza((zzao) list.get(0)).zzc();
                    }
                    matcher = Pattern.compile(strZzc2).matcher(str14);
                    if (matcher.find()) {
                        zzasVar2 = new zzae(Arrays.asList(new zzas(matcher.group())));
                        return zzasVar2;
                    }
                    zzahVar = zzao.zzg;
                    return zzahVar;
                case 6:
                    zzasVar = this;
                    zzh.zzc("replace", 2, list);
                    zzaoVarZza2 = zzao.zzf;
                    if (!list.isEmpty()) {
                        strZzc = zzgVar.zza((zzao) list.get(0)).zzc();
                        if (list.size() > 1) {
                            zzaoVarZza2 = zzgVar.zza((zzao) list.get(1));
                        }
                    }
                    str6 = strZzc;
                    str7 = zzasVar.zza;
                    iIndexOf = str7.indexOf(str6);
                    if (iIndexOf >= 0) {
                        if (zzaoVarZza2 instanceof zzai) {
                            i3 = 0;
                            zzaoVarZza2 = ((zzai) zzaoVarZza2).zza(zzgVar, Arrays.asList(new zzas(str6), new zzah(Double.valueOf(iIndexOf)), zzasVar));
                        } else {
                            i3 = 0;
                        }
                        String strSubstring = str7.substring(i3, iIndexOf);
                        String strZzc5 = zzaoVarZza2.zzc();
                        String strSubstring2 = str7.substring(iIndexOf + str6.length());
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzc5).length() + String.valueOf(strSubstring2).length());
                        sb2.append(strSubstring);
                        sb2.append(strZzc5);
                        sb2.append(strSubstring2);
                        zzasVar2 = new zzas(sb2.toString());
                        return zzasVar2;
                    }
                    return zzasVar;
                case 7:
                    zzasVar = this;
                    zzh.zzc(FirebaseAnalytics.c.o, 1, list);
                    matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : zzgVar.zza((zzao) list.get(0)).zzc()).matcher(zzasVar.zza);
                    if (matcher2.find()) {
                        zzasVar2 = new zzah(Double.valueOf(matcher2.start()));
                        return zzasVar2;
                    }
                    zzahVar = new zzah(Double.valueOf(-1.0d));
                    return zzahVar;
                case 8:
                    zzasVar = this;
                    zzh.zzc("slice", 2, list);
                    str8 = zzasVar.zza;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = zzgVar.zza((zzao) list.get(0)).zzd().doubleValue();
                    }
                    dZzi2 = zzh.zzi(dDoubleValue3);
                    if (dZzi2 < 0.0d) {
                        dMin = Math.max(((double) str8.length()) + dZzi2, 0.0d);
                    } else {
                        dMin = Math.min(dZzi2, str8.length());
                    }
                    if (list.size() > 1) {
                        length = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                    } else {
                        length = str8.length();
                    }
                    dZzi3 = zzh.zzi(length);
                    if (dZzi3 < 0.0d) {
                        dMin2 = Math.max(((double) str8.length()) + dZzi3, 0.0d);
                    } else {
                        dMin2 = Math.min(dZzi3, str8.length());
                    }
                    int i7 = (int) dMin;
                    zzasVar2 = new zzas(str8.substring(i7, Math.max(0, ((int) dMin2) - i7) + i7));
                    return zzasVar2;
                case 9:
                    zzasVar = this;
                    zzh.zzc("split", 2, list);
                    str9 = zzasVar.zza;
                    if (str9.length() == 0) {
                        zzahVar = new zzae(Arrays.asList(zzasVar));
                    } else {
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(zzasVar);
                        } else {
                            strZzc3 = zzgVar.zza((zzao) list.get(0)).zzc();
                            if (list.size() > 1) {
                                jZzh = zzh.zzh(zzgVar.zza((zzao) list.get(1)).zzd().doubleValue());
                            } else {
                                jZzh = 2147483647L;
                            }
                            if (jZzh == 0) {
                                zzahVar = new zzae();
                            } else {
                                strArrSplit = str9.split(Pattern.quote(strZzc3), ((int) jZzh) + 1);
                                length2 = strArrSplit.length;
                                if (strZzc3.isEmpty() || length2 <= 0) {
                                    i4 = -1;
                                    i5 = length2;
                                    i6 = 0;
                                } else {
                                    zIsEmpty = strArrSplit[0].isEmpty();
                                    i4 = -1;
                                    i5 = length2 - 1;
                                    if (!strArrSplit[i5].isEmpty()) {
                                        i6 = zIsEmpty;
                                        i5 = length2;
                                        i6 = zIsEmpty;
                                    }
                                }
                                i6 = zIsEmpty;
                                if (length2 > jZzh) {
                                    i5 += i4;
                                }
                                while (i6 < i5) {
                                    arrayList.add(new zzas(strArrSplit[i6]));
                                    i6++;
                                }
                            }
                        }
                        zzahVar = new zzae(arrayList);
                    }
                    return zzahVar;
                case 10:
                    zzasVar = this;
                    zzh.zzc("substring", 2, list);
                    str10 = zzasVar.zza;
                    if (list.isEmpty()) {
                        zzgVar2 = zzgVar;
                        iZzi2 = 0;
                    } else {
                        zzgVar2 = zzgVar;
                        iZzi2 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(0)).zzd().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(1)).zzd().doubleValue());
                    } else {
                        length3 = str10.length();
                    }
                    int iMin = Math.min(Math.max(iZzi2, 0), str10.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str10.length());
                    zzasVar2 = new zzas(str10.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return zzasVar2;
                case 11:
                    zzasVar = this;
                    zzh.zza(str2, 0, list);
                    zzasVar2 = new zzas(zzasVar.zza.toUpperCase());
                    return zzasVar2;
                case 12:
                    zzasVar = this;
                    zzh.zza("toLocaleLowerCase", 0, list);
                    zzasVar2 = new zzas(zzasVar.zza.toLowerCase());
                    return zzasVar2;
                case 13:
                    zzasVar = this;
                    zzh.zza("toLowerCase", 0, list);
                    zzasVar2 = new zzas(zzasVar.zza.toLowerCase(Locale.ENGLISH));
                    return zzasVar2;
                case 14:
                    zzasVar = this;
                    zzh.zza("toString", 0, list);
                    return zzasVar;
                case 15:
                    zzasVar = this;
                    zzh.zza("toUpperCase", 0, list);
                    zzasVar2 = new zzas(zzasVar.zza.toUpperCase(Locale.ENGLISH));
                    return zzasVar2;
                case 16:
                    zzh.zza("toUpperCase", 0, list);
                    zzasVar = this;
                    zzasVar2 = new zzas(zzasVar.zza.trim());
                    return zzasVar2;
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "trim";
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = r6;
                if (str.equals(str5)) {
                    b = 2;
                } else {
                    b = -1;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    b = 14;
                    str5 = r6;
                }
                str5 = "hasOwnProperty";
                b = -1;
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b = 12;
                    str5 = r6;
                }
                str5 = "hasOwnProperty";
                b = -1;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = r6;
                    b = 0;
                } else {
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = "charAt";
                    str5 = r6;
                    b = 1;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = 13;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -906336856:
                if (str.equals(FirebaseAnalytics.c.o)) {
                    b = 7;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b = 11;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 4;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b = 15;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 3568674:
                if (str.equals(str3)) {
                    b = 16;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = 5;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 8;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = 9;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 10;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b = 6;
                    str4 = "charAt";
                    str5 = r6;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = "charAt";
                    str5 = r6;
                    b = 3;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b = -1;
                }
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                b = -1;
                break;
        }
        strZzc = "undefined";
        switch (b) {
            case 0:
                zzh.zzc(str4, 1, list);
                if (list.isEmpty()) {
                    iZzi = (int) zzh.zzi(zzgVar.zza((zzao) list.get(0)).zzd().doubleValue());
                } else {
                    iZzi = 0;
                }
                String str15 = this.zza;
                if (iZzi >= 0) {
                }
                break;
            case 1:
                zzasVar = this;
                if (!list.isEmpty()) {
                    sb = new StringBuilder(zzasVar.zza);
                    while (i < list.size()) {
                        sb.append(zzgVar.zza((zzao) list.get(i)).zzc());
                    }
                    zzasVar2 = new zzas(sb.toString());
                    return zzasVar2;
                }
                return zzasVar;
            case 2:
                zzasVar = this;
                zzh.zza(str5, 1, list);
                String str16 = zzasVar.zza;
                zzaoVarZza = zzgVar.zza((zzao) list.get(0));
                if (tk1.f.equals(zzaoVarZza.zzc())) {
                    zzahVar = zzao.zzk;
                } else {
                    dDoubleValue = zzaoVarZza.zzd().doubleValue();
                    if (dDoubleValue == Math.floor(dDoubleValue)) {
                        zzahVar = zzao.zzl;
                    } else {
                        zzahVar = zzao.zzl;
                    }
                }
                return zzahVar;
            case 3:
                zzasVar = this;
                zzh.zzc("indexOf", 2, list);
                zzasVar2 = new zzah(Double.valueOf(zzasVar.zza.indexOf(list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined", (int) zzh.zzi(list.size() >= 2 ? zzgVar.zza((zzao) list.get(1)).zzd().doubleValue() : 0.0d))));
                return zzasVar2;
            case 4:
                zzasVar = this;
                zzh.zzc("lastIndexOf", 2, list);
                String str17 = zzasVar.zza;
                String strZzc6 = list.size() > 0 ? zzgVar.zza((zzao) list.get(0)).zzc() : "undefined";
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dZzi = Double.POSITIVE_INFINITY;
                } else {
                    dZzi = zzh.zzi(dDoubleValue2);
                }
                zzasVar2 = new zzah(Double.valueOf(str17.lastIndexOf(strZzc6, (int) dZzi)));
                return zzasVar2;
            case 5:
                zzasVar = this;
                zzh.zzc("match", 1, list);
                String str18 = zzasVar.zza;
                if (list.size() <= 0) {
                    strZzc2 = "";
                } else {
                    strZzc2 = zzgVar.zza((zzao) list.get(0)).zzc();
                }
                matcher = Pattern.compile(strZzc2).matcher(str18);
                if (matcher.find()) {
                    zzasVar2 = new zzae(Arrays.asList(new zzas(matcher.group())));
                    return zzasVar2;
                }
                zzahVar = zzao.zzg;
                return zzahVar;
            case 6:
                zzasVar = this;
                zzh.zzc("replace", 2, list);
                zzaoVarZza2 = zzao.zzf;
                if (!list.isEmpty()) {
                    strZzc = zzgVar.zza((zzao) list.get(0)).zzc();
                    if (list.size() > 1) {
                        zzaoVarZza2 = zzgVar.zza((zzao) list.get(1));
                    }
                }
                str6 = strZzc;
                str7 = zzasVar.zza;
                iIndexOf = str7.indexOf(str6);
                if (iIndexOf >= 0) {
                    if (zzaoVarZza2 instanceof zzai) {
                        i3 = 0;
                        zzaoVarZza2 = ((zzai) zzaoVarZza2).zza(zzgVar, Arrays.asList(new zzas(str6), new zzah(Double.valueOf(iIndexOf)), zzasVar));
                    } else {
                        i3 = 0;
                    }
                    String strSubstring3 = str7.substring(i3, iIndexOf);
                    String strZzc7 = zzaoVarZza2.zzc();
                    String strSubstring4 = str7.substring(iIndexOf + str6.length());
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strSubstring3).length() + String.valueOf(strZzc7).length() + String.valueOf(strSubstring4).length());
                    sb3.append(strSubstring3);
                    sb3.append(strZzc7);
                    sb3.append(strSubstring4);
                    zzasVar2 = new zzas(sb3.toString());
                    return zzasVar2;
                }
                return zzasVar;
            case 7:
                zzasVar = this;
                zzh.zzc(FirebaseAnalytics.c.o, 1, list);
                matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : zzgVar.zza((zzao) list.get(0)).zzc()).matcher(zzasVar.zza);
                if (matcher2.find()) {
                    zzasVar2 = new zzah(Double.valueOf(matcher2.start()));
                    return zzasVar2;
                }
                zzahVar = new zzah(Double.valueOf(-1.0d));
                return zzahVar;
            case 8:
                zzasVar = this;
                zzh.zzc("slice", 2, list);
                str8 = zzasVar.zza;
                if (list.isEmpty()) {
                    dDoubleValue3 = zzgVar.zza((zzao) list.get(0)).zzd().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dZzi2 = zzh.zzi(dDoubleValue3);
                if (dZzi2 < 0.0d) {
                    dMin = Math.max(((double) str8.length()) + dZzi2, 0.0d);
                } else {
                    dMin = Math.min(dZzi2, str8.length());
                }
                if (list.size() > 1) {
                    length = zzgVar.zza((zzao) list.get(1)).zzd().doubleValue();
                } else {
                    length = str8.length();
                }
                dZzi3 = zzh.zzi(length);
                if (dZzi3 < 0.0d) {
                    dMin2 = Math.max(((double) str8.length()) + dZzi3, 0.0d);
                } else {
                    dMin2 = Math.min(dZzi3, str8.length());
                }
                int i8 = (int) dMin;
                zzasVar2 = new zzas(str8.substring(i8, Math.max(0, ((int) dMin2) - i8) + i8));
                return zzasVar2;
            case 9:
                zzasVar = this;
                zzh.zzc("split", 2, list);
                str9 = zzasVar.zza;
                if (str9.length() == 0) {
                    zzahVar = new zzae(Arrays.asList(zzasVar));
                } else {
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(zzasVar);
                    } else {
                        strZzc3 = zzgVar.zza((zzao) list.get(0)).zzc();
                        if (list.size() > 1) {
                            jZzh = zzh.zzh(zzgVar.zza((zzao) list.get(1)).zzd().doubleValue());
                        } else {
                            jZzh = 2147483647L;
                        }
                        if (jZzh == 0) {
                            zzahVar = new zzae();
                        } else {
                            strArrSplit = str9.split(Pattern.quote(strZzc3), ((int) jZzh) + 1);
                            length2 = strArrSplit.length;
                            if (strZzc3.isEmpty()) {
                                i4 = -1;
                                i5 = length2;
                                i6 = 0;
                            } else {
                                i4 = -1;
                                i5 = length2;
                                i6 = 0;
                            }
                            i6 = zIsEmpty;
                            if (length2 > jZzh) {
                                i5 += i4;
                            }
                            while (i6 < i5) {
                                arrayList.add(new zzas(strArrSplit[i6]));
                                i6++;
                            }
                        }
                    }
                    zzahVar = new zzae(arrayList);
                }
                return zzahVar;
            case 10:
                zzasVar = this;
                zzh.zzc("substring", 2, list);
                str10 = zzasVar.zza;
                if (list.isEmpty()) {
                    zzgVar2 = zzgVar;
                    iZzi2 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(0)).zzd().doubleValue());
                } else {
                    zzgVar2 = zzgVar;
                    iZzi2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) zzh.zzi(zzgVar2.zza((zzao) list.get(1)).zzd().doubleValue());
                } else {
                    length3 = str10.length();
                }
                int iMin3 = Math.min(Math.max(iZzi2, 0), str10.length());
                int iMin4 = Math.min(Math.max(length3, 0), str10.length());
                zzasVar2 = new zzas(str10.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return zzasVar2;
            case 11:
                zzasVar = this;
                zzh.zza(str2, 0, list);
                zzasVar2 = new zzas(zzasVar.zza.toUpperCase());
                return zzasVar2;
            case 12:
                zzasVar = this;
                zzh.zza("toLocaleLowerCase", 0, list);
                zzasVar2 = new zzas(zzasVar.zza.toLowerCase());
                return zzasVar2;
            case 13:
                zzasVar = this;
                zzh.zza("toLowerCase", 0, list);
                zzasVar2 = new zzas(zzasVar.zza.toLowerCase(Locale.ENGLISH));
                return zzasVar2;
            case 14:
                zzasVar = this;
                zzh.zza("toString", 0, list);
                return zzasVar;
            case 15:
                zzasVar = this;
                zzh.zza("toUpperCase", 0, list);
                zzasVar2 = new zzas(zzasVar.zza.toUpperCase(Locale.ENGLISH));
                return zzasVar2;
            case 16:
                zzh.zza("toUpperCase", 0, list);
                zzasVar = this;
                zzasVar2 = new zzas(zzasVar.zza.trim());
                return zzasVar2;
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        String str = this.zza;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return new zzaq(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzas(this.zza);
    }
}
