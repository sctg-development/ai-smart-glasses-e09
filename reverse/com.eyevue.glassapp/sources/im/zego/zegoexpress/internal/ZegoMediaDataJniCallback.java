package im.zego.zegoexpress.internal;

/* JADX INFO: loaded from: classes6.dex */
class ZegoMediaDataJniCallback {
    public static void onMediaDataPublisherFileClose(int idx, final int errorCode, final String path) {
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                if (ZegoMediaDataInternalImpl.mediaDataInternalHandler.containsKey(Integer.valueOf(idx))) {
                    final ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler = ZegoMediaDataInternalImpl.mediaDataInternalHandler.get(Integer.valueOf(idx));
                    if (publisherAndHandler.eventHandler == null) {
                    } else {
                        ZegoMediaDataInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaDataJniCallback.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler2 = publisherAndHandler;
                                publisherAndHandler2.eventHandler.onMediaDataPublisherFileClose(publisherAndHandler2.publisher, errorCode, path);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onMediaDataPublisherFileDataBegin(int idx, final String path) {
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                if (ZegoMediaDataInternalImpl.mediaDataInternalHandler.containsKey(Integer.valueOf(idx))) {
                    final ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler = ZegoMediaDataInternalImpl.mediaDataInternalHandler.get(Integer.valueOf(idx));
                    if (publisherAndHandler.eventHandler == null) {
                    } else {
                        ZegoMediaDataInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaDataJniCallback.3
                            @Override // java.lang.Runnable
                            public void run() {
                                ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler2 = publisherAndHandler;
                                publisherAndHandler2.eventHandler.onMediaDataPublisherFileDataBegin(publisherAndHandler2.publisher, path);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onMediaDataPublisherFileDataEnd(int idx, final String path) {
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                if (ZegoMediaDataInternalImpl.mediaDataInternalHandler.containsKey(Integer.valueOf(idx))) {
                    final ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler = ZegoMediaDataInternalImpl.mediaDataInternalHandler.get(Integer.valueOf(idx));
                    if (publisherAndHandler.eventHandler == null) {
                    } else {
                        ZegoMediaDataInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaDataJniCallback.4
                            @Override // java.lang.Runnable
                            public void run() {
                                ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler2 = publisherAndHandler;
                                publisherAndHandler2.eventHandler.onMediaDataPublisherFileDataEnd(publisherAndHandler2.publisher, path);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onMediaDataPublisherFileOpen(int idx, final String path) {
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                if (ZegoMediaDataInternalImpl.mediaDataInternalHandler.containsKey(Integer.valueOf(idx))) {
                    final ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler = ZegoMediaDataInternalImpl.mediaDataInternalHandler.get(Integer.valueOf(idx));
                    if (publisherAndHandler.eventHandler == null) {
                    } else {
                        ZegoMediaDataInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaDataJniCallback.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ZegoMediaDataInternalImpl.PublisherAndHandler publisherAndHandler2 = publisherAndHandler;
                                publisherAndHandler2.eventHandler.onMediaDataPublisherFileOpen(publisherAndHandler2.publisher, path);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
