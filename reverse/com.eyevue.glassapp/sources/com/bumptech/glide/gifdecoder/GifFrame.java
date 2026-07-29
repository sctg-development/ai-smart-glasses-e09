package com.bumptech.glide.gifdecoder;

import defpackage.m92;

/* JADX INFO: loaded from: classes3.dex */
class GifFrame {
    static final int DISPOSAL_BACKGROUND = 2;
    static final int DISPOSAL_NONE = 1;
    static final int DISPOSAL_PREVIOUS = 3;
    static final int DISPOSAL_UNSPECIFIED = 0;
    int bufferFrameStart;
    int delay;
    int dispose;
    int ih;
    boolean interlace;
    int iw;
    int ix;
    int iy;

    @m92
    int[] lct;
    int transIndex;
    boolean transparency;
}
