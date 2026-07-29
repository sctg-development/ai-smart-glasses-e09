package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class j7d extends yo0 {

    @Deprecated
    public static final String l = "rawresource";
    public final Context f;

    @l1b
    public qg3 g;

    @l1b
    public AssetFileDescriptor h;

    @l1b
    public InputStream i;
    public long j;
    public boolean k;

    public static class a extends ng3 {
        @Deprecated
        public a(String str) {
            super(str, null, 2000);
        }

        @Deprecated
        public a(Throwable th) {
            super(th, 2000);
        }

        public a(@l1b String str, @l1b Throwable th, int i) {
            super(str, th, i);
        }
    }

    public j7d(Context context) {
        super(false);
        this.f = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    private static AssetFileDescriptor openAssetFileDescriptor(Context context, qg3 qg3Var) throws a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = qg3Var.a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = parseResourceId(pathSegments.get(0));
        } else {
            if (!TextUtils.equals(ro3.t, uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only " + ro3.t + " is supported.", null, 1004);
            }
            String strSubstring = (String) r80.checkNotNull(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith(rc4.b)) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, hhc.q1);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = parseResourceId(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + j9h.c + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, hhc.q1);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e2) {
            throw new a(null, e2, hhc.q1);
        }
    }

    private static int parseResourceId(String str) throws a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // defpackage.hg3, defpackage.ka7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() throws j7d.a {
        /*
            r5 = this;
            r0 = 0
            r5.g = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.InputStream r3 = r5.i     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.i = r0
            android.content.res.AssetFileDescriptor r3 = r5.h     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.h = r0
            boolean r0 = r5.k
            if (r0 == 0) goto L2b
            r5.k = r2
            r5.c()
        L2b:
            return
        L2c:
            j7d$a r4 = new j7d$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.h = r0
            boolean r0 = r5.k
            if (r0 == 0) goto L3d
            r5.k = r2
            r5.c()
        L3d:
            throw r1
        L3e:
            j7d$a r4 = new j7d$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.i = r0
            android.content.res.AssetFileDescriptor r4 = r5.h     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.h = r0
            boolean r0 = r5.k
            if (r0 == 0) goto L5d
            r5.k = r2
            r5.c()
        L5d:
            throw r3
        L5e:
            j7d$a r4 = new j7d$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.h = r0
            boolean r0 = r5.k
            if (r0 == 0) goto L6f
            r5.k = r2
            r5.c()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j7d.close():void");
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        qg3 qg3Var = this.g;
        if (qg3Var != null) {
            return qg3Var.a;
        }
        return null;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws a {
        this.g = qg3Var;
        d(qg3Var);
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = openAssetFileDescriptor(this.f, qg3Var);
        this.h = assetFileDescriptorOpenAssetFileDescriptor;
        long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.h.getFileDescriptor());
        this.i = fileInputStream;
        if (length != -1) {
            try {
                if (qg3Var.g > length) {
                    throw new a(null, null, 2008);
                }
            } catch (a e) {
                throw e;
            } catch (IOException e2) {
                throw new a(null, e2, 2000);
            }
        }
        long startOffset = this.h.getStartOffset();
        long jSkip = fileInputStream.skip(qg3Var.g + startOffset) - startOffset;
        if (jSkip != qg3Var.g) {
            throw new a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.j = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.j = size;
                if (size < 0) {
                    throw new a(null, null, 2008);
                }
            }
        } else {
            long j = length - jSkip;
            this.j = j;
            if (j < 0) {
                throw new ng3(2008);
            }
        }
        long jMin = qg3Var.h;
        if (jMin != -1) {
            long j2 = this.j;
            if (j2 != -1) {
                jMin = Math.min(j2, jMin);
            }
            this.j = jMin;
        }
        this.k = true;
        e(qg3Var);
        long j3 = qg3Var.h;
        return j3 != -1 ? j3 : this.j;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(null, e, 2000);
            }
        }
        int i3 = ((InputStream) x8h.castNonNull(this.i)).read(bArr, i, i2);
        if (i3 == -1) {
            if (this.j == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j2 = this.j;
        if (j2 != -1) {
            this.j = j2 - ((long) i3);
        }
        b(i3);
        return i3;
    }
}
