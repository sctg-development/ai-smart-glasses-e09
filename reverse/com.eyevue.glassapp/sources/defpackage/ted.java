package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class ted {
    public static final rte<String, String> a = new rte<>();

    private ted() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static List<String> getMatches(String str, CharSequence charSequence) {
        if (charSequence == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str).matcher(charSequence);
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        return arrayList;
    }

    public static String getReplaceAll(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceAll(str3);
    }

    public static String getReplaceFirst(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceFirst(str3);
    }

    public static String[] getSplits(String str, String str2) {
        return str == null ? new String[0] : str.split(str2);
    }

    public static boolean isDate(CharSequence charSequence) {
        return isMatch(ped.j, charSequence);
    }

    public static boolean isEmail(CharSequence charSequence) {
        return isMatch(ped.f, charSequence);
    }

    public static boolean isIDCard15(CharSequence charSequence) {
        return isMatch(ped.d, charSequence);
    }

    public static boolean isIDCard18(CharSequence charSequence) {
        return isMatch(ped.e, charSequence);
    }

    public static boolean isIDCard18Exact(CharSequence charSequence) {
        if (isIDCard18(charSequence)) {
            int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
            char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
            rte<String, String> rteVar = a;
            if (rteVar.isEmpty()) {
                rteVar.put("11", "北京");
                rteVar.put("12", "天津");
                rteVar.put("13", "河北");
                rteVar.put("14", "山西");
                rteVar.put("15", "内蒙古");
                rteVar.put("21", "辽宁");
                rteVar.put("22", "吉林");
                rteVar.put("23", "黑龙江");
                rteVar.put("31", "上海");
                rteVar.put("32", "江苏");
                rteVar.put("33", "浙江");
                rteVar.put("34", "安徽");
                rteVar.put("35", "福建");
                rteVar.put("36", "江西");
                rteVar.put("37", "山东");
                rteVar.put("41", "河南");
                rteVar.put(msd.f, "湖北");
                rteVar.put("43", "湖南");
                rteVar.put("44", "广东");
                rteVar.put("45", "广西");
                rteVar.put("46", "海南");
                rteVar.put("50", "重庆");
                rteVar.put("51", "四川");
                rteVar.put("52", "贵州");
                rteVar.put("53", "云南");
                rteVar.put("54", "西藏");
                rteVar.put("61", "陕西");
                rteVar.put("62", "甘肃");
                rteVar.put("63", "青海");
                rteVar.put("64", "宁夏");
                rteVar.put("65", "新疆");
                rteVar.put("71", "台湾老");
                rteVar.put("81", "香港");
                rteVar.put("82", "澳门");
                rteVar.put("83", "台湾新");
                rteVar.put("91", "国外");
            }
            if (rteVar.get(charSequence.subSequence(0, 2).toString()) != null) {
                int iCharAt = 0;
                for (int i = 0; i < 17; i++) {
                    iCharAt += (charSequence.charAt(i) - '0') * iArr[i];
                }
                return charSequence.charAt(17) == cArr[iCharAt % 11];
            }
        }
        return false;
    }

    public static boolean isIP(CharSequence charSequence) {
        return isMatch(ped.k, charSequence);
    }

    public static boolean isMatch(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }

    public static boolean isMobileExact(CharSequence charSequence) {
        return isMobileExact(charSequence, null);
    }

    public static boolean isMobileSimple(CharSequence charSequence) {
        return isMatch(ped.a, charSequence);
    }

    public static boolean isTel(CharSequence charSequence) {
        return isMatch(ped.c, charSequence);
    }

    public static boolean isURL(CharSequence charSequence) {
        return isMatch(ped.g, charSequence);
    }

    public static boolean isUsername(CharSequence charSequence) {
        return isMatch(ped.i, charSequence);
    }

    public static boolean isZh(CharSequence charSequence) {
        return isMatch(ped.h, charSequence);
    }

    public static boolean isMobileExact(CharSequence charSequence, List<String> list) {
        if (isMatch(ped.b, charSequence)) {
            return true;
        }
        if (list != null && charSequence != null && charSequence.length() == 11) {
            String string = charSequence.toString();
            for (char c : string.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (string.startsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
