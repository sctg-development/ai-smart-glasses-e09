package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.edh;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.kya;
import defpackage.la4;
import defpackage.nrf;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteActionCompat implements edh {

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public PendingIntent mActionIntent;

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public CharSequence mContentDescription;

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean mEnabled;

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public IconCompat mIcon;

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean mShouldShowIcon;

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public CharSequence mTitle;

    @smd(26)
    public static class Api26Impl {
        private Api26Impl() {
        }

        @la4
        public static RemoteAction createRemoteAction(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
            return new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        }

        @la4
        public static PendingIntent getActionIntent(RemoteAction remoteAction) {
            return remoteAction.getActionIntent();
        }

        @la4
        public static CharSequence getContentDescription(RemoteAction remoteAction) {
            return remoteAction.getContentDescription();
        }

        @la4
        public static Icon getIcon(RemoteAction remoteAction) {
            return remoteAction.getIcon();
        }

        @la4
        public static CharSequence getTitle(RemoteAction remoteAction) {
            return remoteAction.getTitle();
        }

        @la4
        public static boolean isEnabled(RemoteAction remoteAction) {
            return remoteAction.isEnabled();
        }

        @la4
        public static void setEnabled(RemoteAction remoteAction, boolean z) {
            remoteAction.setEnabled(z);
        }
    }

    @smd(28)
    public static class Api28Impl {
        private Api28Impl() {
        }

        @la4
        public static void setShouldShowIcon(RemoteAction remoteAction, boolean z) {
            remoteAction.setShouldShowIcon(z);
        }

        @la4
        public static boolean shouldShowIcon(RemoteAction remoteAction) {
            return remoteAction.shouldShowIcon();
        }
    }

    public RemoteActionCompat(@kya IconCompat iconCompat, @kya CharSequence charSequence, @kya CharSequence charSequence2, @kya PendingIntent pendingIntent) {
        this.mIcon = (IconCompat) fqc.checkNotNull(iconCompat);
        this.mTitle = (CharSequence) fqc.checkNotNull(charSequence);
        this.mContentDescription = (CharSequence) fqc.checkNotNull(charSequence2);
        this.mActionIntent = (PendingIntent) fqc.checkNotNull(pendingIntent);
        this.mEnabled = true;
        this.mShouldShowIcon = true;
    }

    @kya
    @smd(26)
    public static RemoteActionCompat createFromRemoteAction(@kya RemoteAction remoteAction) {
        fqc.checkNotNull(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.createFromIcon(Api26Impl.getIcon(remoteAction)), Api26Impl.getTitle(remoteAction), Api26Impl.getContentDescription(remoteAction), Api26Impl.getActionIntent(remoteAction));
        remoteActionCompat.setEnabled(Api26Impl.isEnabled(remoteAction));
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.setShouldShowIcon(Api28Impl.shouldShowIcon(remoteAction));
        }
        return remoteActionCompat;
    }

    @kya
    public PendingIntent getActionIntent() {
        return this.mActionIntent;
    }

    @kya
    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    @kya
    public IconCompat getIcon() {
        return this.mIcon;
    }

    @kya
    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void setShouldShowIcon(boolean z) {
        this.mShouldShowIcon = z;
    }

    @nrf({"KotlinPropertyAccess"})
    public boolean shouldShowIcon() {
        return this.mShouldShowIcon;
    }

    @kya
    @smd(26)
    public RemoteAction toRemoteAction() {
        RemoteAction remoteActionCreateRemoteAction = Api26Impl.createRemoteAction(this.mIcon.toIcon(), this.mTitle, this.mContentDescription, this.mActionIntent);
        Api26Impl.setEnabled(remoteActionCreateRemoteAction, isEnabled());
        if (Build.VERSION.SDK_INT >= 28) {
            Api28Impl.setShouldShowIcon(remoteActionCreateRemoteAction, shouldShowIcon());
        }
        return remoteActionCreateRemoteAction;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@kya RemoteActionCompat remoteActionCompat) {
        fqc.checkNotNull(remoteActionCompat);
        this.mIcon = remoteActionCompat.mIcon;
        this.mTitle = remoteActionCompat.mTitle;
        this.mContentDescription = remoteActionCompat.mContentDescription;
        this.mActionIntent = remoteActionCompat.mActionIntent;
        this.mEnabled = remoteActionCompat.mEnabled;
        this.mShouldShowIcon = remoteActionCompat.mShouldShowIcon;
    }
}
