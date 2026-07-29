package defpackage;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class nwe extends bl1 {
    public static final String C = ".v3.exo";
    public static final Pattern F = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    public static final Pattern H = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern L = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);
    public static final String m = ".exo";

    private nwe(String str, long j, long j2, long j3, @l1b File file) {
        super(str, j, j2, j3, file);
    }

    @l1b
    public static nwe createCacheEntry(File file, long j, gl1 gl1Var) {
        return createCacheEntry(file, j, ij1.b, gl1Var);
    }

    public static nwe createHole(String str, long j, long j2) {
        return new nwe(str, j, j2, ij1.b, null);
    }

    public static nwe createLookup(String str, long j) {
        return new nwe(str, j, -1L, ij1.b, null);
    }

    public static File getCacheFile(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + C);
    }

    @l1b
    private static File upgradeFile(File file, gl1 gl1Var) {
        String strUnescapeFileName;
        String name = file.getName();
        Matcher matcher = H.matcher(name);
        if (matcher.matches()) {
            strUnescapeFileName = x8h.unescapeFileName((String) r80.checkNotNull(matcher.group(1)));
        } else {
            matcher = F.matcher(name);
            strUnescapeFileName = matcher.matches() ? (String) r80.checkNotNull(matcher.group(1)) : null;
        }
        if (strUnescapeFileName == null) {
            return null;
        }
        File cacheFile = getCacheFile((File) r80.checkStateNotNull(file.getParentFile()), gl1Var.assignIdForKey(strUnescapeFileName), Long.parseLong((String) r80.checkNotNull(matcher.group(2))), Long.parseLong((String) r80.checkNotNull(matcher.group(3))));
        if (file.renameTo(cacheFile)) {
            return cacheFile;
        }
        return null;
    }

    public nwe copyWithFileAndLastTouchTimestamp(File file, long j) {
        r80.checkState(this.d);
        return new nwe(this.a, this.b, this.c, j, file);
    }

    @l1b
    public static nwe createCacheEntry(File file, long j, long j2, gl1 gl1Var) {
        File file2;
        String keyForId;
        String name = file.getName();
        if (name.endsWith(C)) {
            file2 = file;
        } else {
            File fileUpgradeFile = upgradeFile(file, gl1Var);
            if (fileUpgradeFile == null) {
                return null;
            }
            file2 = fileUpgradeFile;
            name = fileUpgradeFile.getName();
        }
        Matcher matcher = L.matcher(name);
        if (!matcher.matches() || (keyForId = gl1Var.getKeyForId(Integer.parseInt((String) r80.checkNotNull(matcher.group(1))))) == null) {
            return null;
        }
        long length = j == -1 ? file2.length() : j;
        if (length == 0) {
            return null;
        }
        return new nwe(keyForId, Long.parseLong((String) r80.checkNotNull(matcher.group(2))), length, j2 == ij1.b ? Long.parseLong((String) r80.checkNotNull(matcher.group(3))) : j2, file2);
    }
}
