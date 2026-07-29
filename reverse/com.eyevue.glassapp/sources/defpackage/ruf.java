package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class ruf implements h8d.b {
    @Override // h8d.b
    public void loadLibrary(final String libraryName) {
        System.loadLibrary(libraryName);
    }

    @Override // h8d.b
    @nrf({"UnsafeDynamicallyLoadedCode"})
    public void loadPath(final String libraryPath) {
        System.load(libraryPath);
    }

    @Override // h8d.b
    public String mapLibraryName(final String libraryName) {
        return (libraryName.startsWith(i8d.g) && libraryName.endsWith(".so")) ? libraryName : System.mapLibraryName(libraryName);
    }

    @Override // h8d.b
    public String[] supportedAbis() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !g7g.isEmpty(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // h8d.b
    public String unmapLibraryName(String mappedLibraryName) {
        return mappedLibraryName.substring(3, mappedLibraryName.length() - 3);
    }
}
