package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class uq7 {
    public final c a;

    public static final class b implements c {

        @kya
        public final Uri a;

        @kya
        public final ClipDescription b;

        @l1b
        public final Uri c;

        public b(@kya Uri uri, @kya ClipDescription clipDescription, @l1b Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // uq7.c
        @kya
        public Uri getContentUri() {
            return this.a;
        }

        @Override // uq7.c
        @kya
        public ClipDescription getDescription() {
            return this.b;
        }

        @Override // uq7.c
        @l1b
        public Object getInputContentInfo() {
            return null;
        }

        @Override // uq7.c
        @l1b
        public Uri getLinkUri() {
            return this.c;
        }

        @Override // uq7.c
        public void releasePermission() {
        }

        @Override // uq7.c
        public void requestPermission() {
        }
    }

    public interface c {
        @kya
        Uri getContentUri();

        @kya
        ClipDescription getDescription();

        @l1b
        Object getInputContentInfo();

        @l1b
        Uri getLinkUri();

        void releasePermission();

        void requestPermission();
    }

    public uq7(@kya Uri uri, @kya ClipDescription clipDescription, @l1b Uri uri2) {
        this.a = new a(uri, clipDescription, uri2);
    }

    @l1b
    public static uq7 wrap(@l1b Object obj) {
        if (obj == null) {
            return null;
        }
        return new uq7(new a(obj));
    }

    @kya
    public Uri getContentUri() {
        return this.a.getContentUri();
    }

    @kya
    public ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @l1b
    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    public void releasePermission() {
        this.a.releasePermission();
    }

    public void requestPermission() {
        this.a.requestPermission();
    }

    @l1b
    public Object unwrap() {
        return this.a.getInputContentInfo();
    }

    @smd(25)
    public static final class a implements c {

        @kya
        public final InputContentInfo a;

        public a(@kya Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // uq7.c
        @kya
        public Uri getContentUri() {
            return this.a.getContentUri();
        }

        @Override // uq7.c
        @kya
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }

        @Override // uq7.c
        @kya
        public Object getInputContentInfo() {
            return this.a;
        }

        @Override // uq7.c
        @l1b
        public Uri getLinkUri() {
            return this.a.getLinkUri();
        }

        @Override // uq7.c
        public void releasePermission() {
            this.a.releasePermission();
        }

        @Override // uq7.c
        public void requestPermission() {
            this.a.requestPermission();
        }

        public a(@kya Uri uri, @kya ClipDescription clipDescription, @l1b Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private uq7(@kya c cVar) {
        this.a = cVar;
    }
}
