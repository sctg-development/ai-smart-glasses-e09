package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class qxd implements crf, fx3 {
    public boolean C;

    @dza
    public final Context a;

    @k1b
    public final String b;

    @k1b
    public final File c;

    @k1b
    public final Callable<InputStream> d;
    public final int e;

    @dza
    public final crf f;
    public fh3 m;

    public static final class a extends crf.a {
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(i2);
            this.d = i;
        }

        @Override // crf.a
        public void onCreate(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }

        @Override // crf.a
        public void onOpen(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            int i = this.d;
            if (i < 1) {
                brfVar.setVersion(i);
            }
        }

        @Override // crf.a
        public void onUpgrade(@dza brf brfVar, int i, int i2) {
            t08.checkNotNullParameter(brfVar, "db");
        }
    }

    public qxd(@dza Context context, @k1b String str, @k1b File file, @k1b Callable<InputStream> callable, int i, @dza crf crfVar) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(crfVar, "delegate");
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = callable;
        this.e = i;
        this.f = crfVar;
    }

    private final void copyDatabaseFile(File file, boolean z) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.a.getAssets().open(this.b));
            t08.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.c).getChannel();
            t08.checkNotNullExpressionValue(readableByteChannelNewChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable<InputStream> callable = this.d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
                t08.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(inputStream)");
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        t08.checkNotNullExpressionValue(channel, "output");
        xi5.copy(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        t08.checkNotNullExpressionValue(fileCreateTempFile, "intermediateFile");
        dispatchOnOpenPrepackagedDatabase(fileCreateTempFile, z);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final crf createFrameworkOpenHelper(File file) {
        try {
            int version = zd3.readVersion(file);
            return new kk6().create(crf.b.f.builder(this.a).name(file.getAbsolutePath()).callback(new a(version, y6d.coerceAtLeast(version, 1))).build());
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }

    private final void dispatchOnOpenPrepackagedDatabase(File file, boolean z) {
        fh3 fh3Var = this.m;
        if (fh3Var == null) {
            t08.throwUninitializedPropertyAccessException("databaseConfiguration");
            fh3Var = null;
        }
        if (fh3Var.q == null) {
            return;
        }
        crf crfVarCreateFrameworkOpenHelper = createFrameworkOpenHelper(file);
        try {
            brf writableDatabase = z ? crfVarCreateFrameworkOpenHelper.getWritableDatabase() : crfVarCreateFrameworkOpenHelper.getReadableDatabase();
            fh3 fh3Var2 = this.m;
            if (fh3Var2 == null) {
                t08.throwUninitializedPropertyAccessException("databaseConfiguration");
                fh3Var2 = null;
            }
            lsd.f fVar = fh3Var2.q;
            t08.checkNotNull(fVar);
            fVar.onOpenPrepackagedDatabase(writableDatabase);
            u1h u1hVar = u1h.a;
            g32.closeFinally(crfVarCreateFrameworkOpenHelper, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(crfVarCreateFrameworkOpenHelper, th);
                throw th2;
            }
        }
    }

    private final void verifyDatabaseFile(boolean z) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.a.getDatabasePath(databaseName);
        fh3 fh3Var = this.m;
        fh3 fh3Var2 = null;
        if (fh3Var == null) {
            t08.throwUninitializedPropertyAccessException("databaseConfiguration");
            fh3Var = null;
        }
        ivc ivcVar = new ivc(databaseName, this.a.getFilesDir(), fh3Var.t);
        try {
            ivc.lock$default(ivcVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    t08.checkNotNullExpressionValue(databasePath, "databaseFile");
                    copyDatabaseFile(databasePath, z);
                    ivcVar.unlock();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            try {
                t08.checkNotNullExpressionValue(databasePath, "databaseFile");
                int version = zd3.readVersion(databasePath);
                if (version == this.e) {
                    ivcVar.unlock();
                    return;
                }
                fh3 fh3Var3 = this.m;
                if (fh3Var3 == null) {
                    t08.throwUninitializedPropertyAccessException("databaseConfiguration");
                } else {
                    fh3Var2 = fh3Var3;
                }
                if (fh3Var2.isMigrationRequired(version, this.e)) {
                    ivcVar.unlock();
                    return;
                }
                if (this.a.deleteDatabase(databaseName)) {
                    try {
                        copyDatabaseFile(databasePath, z);
                    } catch (IOException e2) {
                        Log.w(ksd.b, "Unable to copy database file.", e2);
                    }
                } else {
                    Log.w(ksd.b, "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                ivcVar.unlock();
                return;
            } catch (IOException e3) {
                Log.w(ksd.b, "Unable to read database version.", e3);
                ivcVar.unlock();
                return;
            }
        } catch (Throwable th) {
            ivcVar.unlock();
            throw th;
        }
        ivcVar.unlock();
        throw th;
    }

    @Override // defpackage.crf, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.C = false;
    }

    @Override // defpackage.crf
    @k1b
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // defpackage.fx3
    @dza
    public crf getDelegate() {
        return this.f;
    }

    @Override // defpackage.crf
    @dza
    public brf getReadableDatabase() {
        if (!this.C) {
            verifyDatabaseFile(false);
            this.C = true;
        }
        return getDelegate().getReadableDatabase();
    }

    @Override // defpackage.crf
    @dza
    public brf getWritableDatabase() {
        if (!this.C) {
            verifyDatabaseFile(true);
            this.C = true;
        }
        return getDelegate().getWritableDatabase();
    }

    public final void setDatabaseConfiguration(@dza fh3 fh3Var) {
        t08.checkNotNullParameter(fh3Var, "databaseConfiguration");
        this.m = fh3Var;
    }

    @Override // defpackage.crf
    @smd(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z) {
        getDelegate().setWriteAheadLoggingEnabled(z);
    }
}
