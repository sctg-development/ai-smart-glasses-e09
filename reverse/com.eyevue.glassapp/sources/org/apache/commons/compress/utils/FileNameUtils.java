package org.apache.commons.compress.utils;

import java.io.File;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public class FileNameUtils {
    private static String fileNameToBaseName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf < 0 ? str : str.substring(0, iLastIndexOf);
    }

    private static String fileNameToExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf < 0 ? "" : str.substring(iLastIndexOf + 1);
    }

    public static String getBaseName(Path path) {
        Path fileName;
        if (path == null || (fileName = path.getFileName()) == null) {
            return null;
        }
        return fileNameToBaseName(fileName.toString());
    }

    public static String getExtension(Path path) {
        Path fileName;
        if (path == null || (fileName = path.getFileName()) == null) {
            return null;
        }
        return fileNameToExtension(fileName.toString());
    }

    public static String getBaseName(String str) {
        if (str == null) {
            return null;
        }
        return fileNameToBaseName(new File(str).getName());
    }

    public static String getExtension(String str) {
        if (str == null) {
            return null;
        }
        return fileNameToExtension(new File(str).getName());
    }
}
