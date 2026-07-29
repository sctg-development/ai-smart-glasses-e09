package defpackage;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class w3c implements FilenameFilter {
    public final Pattern a;

    public w3c(String patternStr) {
        this(Pattern.compile(patternStr));
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File dir, String fileName) {
        return this.a.matcher(fileName).matches();
    }

    public w3c(Pattern pattern) {
        this.a = (Pattern) bqc.checkNotNull(pattern);
    }
}
