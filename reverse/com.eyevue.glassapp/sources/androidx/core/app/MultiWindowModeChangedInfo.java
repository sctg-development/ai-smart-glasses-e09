package androidx.core.app;

import android.content.res.Configuration;
import defpackage.dza;
import defpackage.k1b;
import defpackage.smd;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
public final class MultiWindowModeChangedInfo {
    private final boolean isInMultiWindowMode;

    @smd(26)
    @k1b
    private Configuration newConfiguration;

    public MultiWindowModeChangedInfo(boolean z) {
        this.isInMultiWindowMode = z;
    }

    @smd(26)
    @dza
    public final Configuration getNewConfig() {
        Configuration configuration = this.newConfiguration;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("MultiWindowModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?");
    }

    public final boolean isInMultiWindowMode() {
        return this.isInMultiWindowMode;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @smd(26)
    public MultiWindowModeChangedInfo(boolean z, @dza Configuration configuration) {
        this(z);
        t08.checkNotNullParameter(configuration, "newConfig");
        this.newConfiguration = configuration;
    }
}
