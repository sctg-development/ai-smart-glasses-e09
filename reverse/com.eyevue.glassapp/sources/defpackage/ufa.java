package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ufa extends RuntimeException {
    public ufa(final String library, final String[] wantedABIs, final String[] supportedABIs) {
        super("Could not find '" + library + "'. Looked for: " + Arrays.toString(wantedABIs) + ", but only found: " + Arrays.toString(supportedABIs) + ".");
    }
}
