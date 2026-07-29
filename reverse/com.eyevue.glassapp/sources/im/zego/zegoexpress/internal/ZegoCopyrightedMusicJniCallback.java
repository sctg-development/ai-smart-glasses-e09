package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoCopyrightedMusic;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicDownloadCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicEventHandler;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetKrcLyricByTokenCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetLrcLyricCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetMusicByTokenCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetSharedResourceCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetStandardPitchCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicInitCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestAccompanimentCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestAccompanimentClipCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestResourceCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestSongCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicSendExtendedRequestCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCopyrightedMusicJniCallback {
    public static void onCurrentPitchValueUpdate(final String resourceID, final int currentDuration, final int pitchValue) {
        for (final Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kCopyrightedMusicIdx == 1) {
                final IZegoCopyrightedMusicEventHandler iZegoCopyrightedMusicEventHandler = entry.getValue().eventHandler;
                if (iZegoCopyrightedMusicEventHandler == null) {
                    return;
                } else {
                    ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.2
                        @Override // java.lang.Runnable
                        public void run() {
                            iZegoCopyrightedMusicEventHandler.onCurrentPitchValueUpdate((ZegoCopyrightedMusic) entry.getKey(), resourceID, currentDuration, pitchValue);
                        }
                    });
                }
            }
        }
    }

    public static void onDownloadCallback(final int seq, final int errorCode) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicDownloadCallback iZegoCopyrightedMusicDownloadCallback = entry.getValue().downloadCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().downloadCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicDownloadCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.13
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicDownloadCallback.onDownloadCallback(errorCode);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onDownloadProgressUpdate(final String resourceID, final float progressRate) {
        for (final Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kCopyrightedMusicIdx == 1) {
                final IZegoCopyrightedMusicEventHandler iZegoCopyrightedMusicEventHandler = entry.getValue().eventHandler;
                if (iZegoCopyrightedMusicEventHandler == null) {
                    return;
                } else {
                    ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.1
                        @Override // java.lang.Runnable
                        public void run() {
                            iZegoCopyrightedMusicEventHandler.onDownloadProgressUpdate((ZegoCopyrightedMusic) entry.getKey(), resourceID, progressRate);
                        }
                    });
                }
            }
        }
    }

    public static void onGetKrcLyricByTokenCallback(final int seq, final int errorCode, final String lyrics) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicGetKrcLyricByTokenCallback iZegoCopyrightedMusicGetKrcLyricByTokenCallback = entry.getValue().getKrcLyricByTokenCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().getKrcLyricByTokenCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicGetKrcLyricByTokenCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.6
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicGetKrcLyricByTokenCallback.onGetKrcLyricByTokenCallback(errorCode, lyrics);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onGetLrcLyricCallback(final int seq, final int errorCode, final String lyrics) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicGetLrcLyricCallback iZegoCopyrightedMusicGetLrcLyricCallback = entry.getValue().getLrcLyricCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().getLrcLyricCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicGetLrcLyricCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicGetLrcLyricCallback.onGetLrcLyricCallback(errorCode, lyrics);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onGetMusicByTokenCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicGetMusicByTokenCallback iZegoCopyrightedMusicGetMusicByTokenCallback = entry.getValue().getMusicByTokenCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().getMusicByTokenCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicGetMusicByTokenCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.10
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicGetMusicByTokenCallback.onGetMusicByTokenCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onGetSharedResourceCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicGetSharedResourceCallback iZegoCopyrightedMusicGetSharedResourceCallback = entry.getValue().getSharedResourceCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().getSharedResourceCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicGetSharedResourceCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.12
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicGetSharedResourceCallback.onGetSharedResourceCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onGetStandardPitchCallback(final int seq, final int errorCode, final String pitch) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicGetStandardPitchCallback iZegoCopyrightedMusicGetStandardPitchCallback = entry.getValue().getStandardPitchCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().getStandardPitchCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicGetStandardPitchCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.14
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicGetStandardPitchCallback.onGetStandardPitchCallback(errorCode, pitch);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onInitCallback(final int seq, final int errorCode) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicInitCallback iZegoCopyrightedMusicInitCallback = entry.getValue().initCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().initCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicInitCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicInitCallback.onInitCallback(errorCode);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onRequestAccompanimentCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicRequestAccompanimentCallback iZegoCopyrightedMusicRequestAccompanimentCallback = entry.getValue().requestAccompanimentCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().requestAccompanimentCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicRequestAccompanimentCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicRequestAccompanimentCallback.onRequestAccompanimentCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onRequestAccompanimentClipCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicRequestAccompanimentClipCallback iZegoCopyrightedMusicRequestAccompanimentClipCallback = entry.getValue().requestAccompanimentClipCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().requestAccompanimentClipCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicRequestAccompanimentClipCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.9
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicRequestAccompanimentClipCallback.onRequestAccompanimentClipCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onRequestResourceCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicRequestResourceCallback iZegoCopyrightedMusicRequestResourceCallback = entry.getValue().requestResourceCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().requestResourceCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicRequestResourceCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.11
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicRequestResourceCallback.onRequestResourceCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onRequestSongCallback(final int seq, final int errorCode, final String resourceID) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicRequestSongCallback iZegoCopyrightedMusicRequestSongCallback = entry.getValue().requestSongCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().requestSongCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicRequestSongCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.7
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicRequestSongCallback.onRequestSongCallback(errorCode, resourceID);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onSendExtendedRequestCallback(final int seq, final int errorCode, final String command, final String result) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                for (Map.Entry<ZegoCopyrightedMusic, ZegoCopyrightedMusicInternalImpl.IdxAndHandler> entry : ZegoCopyrightedMusicInternalImpl.copyrightedMusicToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kCopyrightedMusicIdx == 1) {
                        final IZegoCopyrightedMusicSendExtendedRequestCallback iZegoCopyrightedMusicSendExtendedRequestCallback = entry.getValue().sendExtendedRequestCallbackHashMap.get(Integer.valueOf(seq));
                        entry.getValue().sendExtendedRequestCallbackHashMap.remove(Integer.valueOf(seq));
                        if (iZegoCopyrightedMusicSendExtendedRequestCallback == null) {
                            return;
                        } else {
                            ZegoCopyrightedMusicInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoCopyrightedMusicJniCallback.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    iZegoCopyrightedMusicSendExtendedRequestCallback.onSendExtendedRequestCallback(errorCode, command, result);
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
