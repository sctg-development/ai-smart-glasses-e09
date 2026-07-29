package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wqh {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");
    public static final String b = "WEBVTT";

    private wqh() {
    }

    @l1b
    public static Matcher findNextCueHeader(o0c o0cVar) {
        String line;
        while (true) {
            String line2 = o0cVar.readLine();
            if (line2 == null) {
                return null;
            }
            if (a.matcher(line2).matches()) {
                do {
                    line = o0cVar.readLine();
                    if (line == null) {
                        break;
                    }
                } while (!line.isEmpty());
            } else {
                Matcher matcher = tqh.f.matcher(line2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean isWebvttHeaderLine(o0c o0cVar) {
        String line = o0cVar.readLine();
        return line != null && line.startsWith(b);
    }

    public static float parsePercentage(String str) throws NumberFormatException {
        if (str.endsWith(bj7.a)) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String str) {
        String[] strArrSplitAtFirst = x8h.splitAtFirst(str, "\\.");
        long j = 0;
        for (String str2 : x8h.split(strArrSplitAtFirst[0], j9h.c)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrSplitAtFirst.length == 2) {
            String strTrim = strArrSplitAtFirst[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    public static void validateWebvttHeaderLine(o0c o0cVar) throws b1c {
        int position = o0cVar.getPosition();
        if (isWebvttHeaderLine(o0cVar)) {
            return;
        }
        o0cVar.setPosition(position);
        throw b1c.createForMalformedContainer("Expected WEBVTT. Got " + o0cVar.readLine(), null);
    }
}
