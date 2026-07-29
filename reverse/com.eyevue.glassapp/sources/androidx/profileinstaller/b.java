package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import defpackage.fpd;
import defpackage.hwc;
import defpackage.iwc;
import defpackage.jt4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.smd;
import defpackage.t24;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY})
public class b {

    @kya
    public final AssetManager a;

    @kya
    public final Executor b;

    @kya
    public final c.d c;

    @kya
    public final File e;

    @kya
    public final String f;

    @kya
    public final String g;

    @kya
    public final String h;

    @l1b
    public t24[] j;

    @l1b
    public byte[] k;
    public boolean i = false;

    @l1b
    public final byte[] d = desiredVersion();

    @fpd({fpd.a.LIBRARY})
    public b(@kya AssetManager assetManager, @kya Executor executor, @kya c.d dVar, @kya String str, @kya String str2, @kya String str3, @kya File file) {
        this.a = assetManager;
        this.b = executor;
        this.c = dVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.e = file;
    }

    @l1b
    private b addMetadata(t24[] t24VarArr, byte[] bArr) {
        try {
            InputStream inputStreamOpenStreamFromAssets = openStreamFromAssets(this.a, this.h);
            if (inputStreamOpenStreamFromAssets == null) {
                if (inputStreamOpenStreamFromAssets != null) {
                    inputStreamOpenStreamFromAssets.close();
                }
                return null;
            }
            try {
                this.j = hwc.b(inputStreamOpenStreamFromAssets, hwc.a(inputStreamOpenStreamFromAssets, hwc.g), bArr, t24VarArr);
                inputStreamOpenStreamFromAssets.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamOpenStreamFromAssets.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.c.onResultReceived(9, e);
        } catch (IOException e2) {
            this.c.onResultReceived(7, e2);
        } catch (IllegalStateException e3) {
            this.j = null;
            this.c.onResultReceived(8, e3);
        }
    }

    private void assertDeviceAllowsProfileInstallerAotWritesCalled() {
        if (!this.i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    @l1b
    private static byte[] desiredVersion() {
        int i = Build.VERSION.SDK_INT;
        if (i > 34) {
            return null;
        }
        switch (i) {
            case 26:
                return iwc.d;
            case 27:
                return iwc.c;
            case 28:
            case 29:
            case 30:
                return iwc.b;
            case 31:
            case 32:
            case 33:
            case 34:
                return iwc.a;
            default:
                return null;
        }
    }

    @l1b
    private InputStream getProfileInputStream(AssetManager assetManager) {
        try {
            return openStreamFromAssets(assetManager, this.g);
        } catch (FileNotFoundException e) {
            this.c.onResultReceived(6, e);
            return null;
        } catch (IOException e2) {
            this.c.onResultReceived(7, e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$result$0(int i, Object obj) {
        this.c.onResultReceived(i, obj);
    }

    @l1b
    private InputStream openStreamFromAssets(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.c.onDiagnosticReceived(5, null);
            }
            return null;
        }
    }

    @l1b
    private t24[] readProfileInternal(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        t24[] t24VarArrE = hwc.e(inputStream, hwc.a(inputStream, hwc.f), this.f);
                        try {
                            return t24VarArrE;
                        } catch (IOException e) {
                            return t24VarArrE;
                        }
                    } catch (IOException e2) {
                        this.c.onResultReceived(7, e2);
                        return null;
                    }
                } catch (IllegalStateException e3) {
                    this.c.onResultReceived(8, e3);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e4) {
                this.c.onResultReceived(7, e4);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e5) {
                this.c.onResultReceived(7, e5);
            }
        }
    }

    private static boolean requiresMetadata() {
        int i = Build.VERSION.SDK_INT;
        if (i > 34) {
            return false;
        }
        switch (i) {
            case 31:
            case 32:
            case 33:
            case 34:
                return true;
            default:
                return false;
        }
    }

    private void result(final int i, @l1b final Object obj) {
        this.b.execute(new Runnable() { // from class: h24
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$result$0(i, obj);
            }
        });
    }

    @fpd({fpd.a.LIBRARY})
    public boolean deviceAllowsProfileInstallerAotWrites() {
        if (this.d == null) {
            result(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.e.exists()) {
            try {
                this.e.createNewFile();
            } catch (IOException unused) {
                result(4, null);
                return false;
            }
        } else if (!this.e.canWrite()) {
            result(4, null);
            return false;
        }
        this.i = true;
        return true;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public b read() {
        b bVarAddMetadata;
        assertDeviceAllowsProfileInstallerAotWritesCalled();
        if (this.d == null) {
            return this;
        }
        InputStream profileInputStream = getProfileInputStream(this.a);
        if (profileInputStream != null) {
            this.j = readProfileInternal(profileInputStream);
        }
        t24[] t24VarArr = this.j;
        return (t24VarArr == null || !requiresMetadata() || (bVarAddMetadata = addMetadata(t24VarArr, this.d)) == null) ? this : bVarAddMetadata;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public b transcodeIfNeeded() {
        t24[] t24VarArr = this.j;
        byte[] bArr = this.d;
        if (t24VarArr != null && bArr != null) {
            assertDeviceAllowsProfileInstallerAotWritesCalled();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    hwc.g(byteArrayOutputStream, bArr);
                    if (!hwc.f(byteArrayOutputStream, bArr, t24VarArr)) {
                        this.c.onResultReceived(5, null);
                        this.j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                this.c.onResultReceived(7, e);
            } catch (IllegalStateException e2) {
                this.c.onResultReceived(8, e2);
            }
        }
        return this;
    }

    @fpd({fpd.a.LIBRARY})
    public boolean write() {
        byte[] bArr = this.k;
        if (bArr == null) {
            return false;
        }
        assertDeviceAllowsProfileInstallerAotWritesCalled();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.e);
                    try {
                        jt4.l(byteArrayInputStream, fileOutputStream);
                        result(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.k = null;
                        this.j = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.k = null;
                this.j = null;
                throw th5;
            }
        } catch (FileNotFoundException e) {
            result(6, e);
            this.k = null;
            this.j = null;
            return false;
        } catch (IOException e2) {
            result(7, e2);
            this.k = null;
            this.j = null;
            return false;
        }
    }
}
