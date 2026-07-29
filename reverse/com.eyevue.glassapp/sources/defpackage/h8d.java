package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class h8d {

    public interface a {
        void installLibrary(Context context, String[] abis, String mappedLibraryName, File destination, i8d logger);
    }

    public interface b {
        void loadLibrary(String libraryName);

        void loadPath(String libraryPath);

        String mapLibraryName(String libraryName);

        String[] supportedAbis();

        String unmapLibraryName(String mappedLibraryName);
    }

    public interface c {
        void failure(Throwable t);

        void success();
    }

    public interface d {
        void log(String message);
    }

    private h8d() {
    }

    public static i8d force() {
        return new i8d().force();
    }

    public static void loadLibrary(final Context context, final String library) {
        loadLibrary(context, library, null, null);
    }

    public static i8d log(final d logger) {
        return new i8d().log(logger);
    }

    public static i8d recursively() {
        return new i8d().recursively();
    }

    public static void loadLibrary(final Context context, final String library, final String version) {
        loadLibrary(context, library, version, null);
    }

    public static void loadLibrary(final Context context, final String library, final c listener) {
        loadLibrary(context, library, null, listener);
    }

    public static void loadLibrary(final Context context, final String library, final String version, final c listener) {
        new i8d().loadLibrary(context, library, version, listener);
    }
}
