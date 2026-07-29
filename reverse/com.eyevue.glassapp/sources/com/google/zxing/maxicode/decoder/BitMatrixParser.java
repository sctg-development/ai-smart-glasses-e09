package com.google.zxing.maxicode.decoder;

import androidx.mediarouter.media.g;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.zxing.common.BitMatrix;
import com.haibin.calendarview.BuildConfig;
import com.mylhyl.circledialog.params.PopupParams;
import defpackage.cea;
import defpackage.ftg;
import defpackage.h7h;
import defpackage.k17;
import defpackage.l17;
import defpackage.ld4;
import defpackage.lq3;
import defpackage.mh;
import defpackage.qm2;
import defpackage.rb2;
import defpackage.svg;
import defpackage.u0d;
import defpackage.u8c;
import defpackage.uq9;
import defpackage.yy4;
import defpackage.zka;
import defpackage.zv6;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.tensorflow.lite.schema.BuiltinOperator;
import org.videolan.libvlc.MediaPlayer;
import org.videolan.libvlc.interfaces.IMediaList;

/* JADX INFO: loaded from: classes5.dex */
final class BitMatrixParser {
    private static final int[][] BITNR;
    private final BitMatrix bitMatrix;

    static {
        int[] iArr = new int[30];
        // fill-array-data instruction
        iArr[0] = 419;
        iArr[1] = 418;
        iArr[2] = 425;
        iArr[3] = 424;
        iArr[4] = 431;
        iArr[5] = 430;
        iArr[6] = 107;
        iArr[7] = 106;
        iArr[8] = 59;
        iArr[9] = 58;
        iArr[10] = -3;
        iArr[11] = -3;
        iArr[12] = -3;
        iArr[13] = -3;
        iArr[14] = -3;
        iArr[15] = -3;
        iArr[16] = -3;
        iArr[17] = -3;
        iArr[18] = -3;
        iArr[19] = 23;
        iArr[20] = 89;
        iArr[21] = 88;
        iArr[22] = 437;
        iArr[23] = 436;
        iArr[24] = 443;
        iArr[25] = 442;
        iArr[26] = 449;
        iArr[27] = 448;
        iArr[28] = 836;
        iArr[29] = 835;
        BITNR = new int[][]{new int[]{121, 120, 127, 126, 133, 132, 139, 138, 145, 144, 151, 150, 157, 156, uq9.t1, 162, cea.F, 168, HideBottomViewOnScrollBehavior.p, uq9.D1, 181, 180, uq9.q2, uq9.V1, zv6.u, u0d.x, u8c.b, 198, -2, -2}, new int[]{123, 122, 129, 128, 135, 134, 141, 140, BuiltinOperator.BUCKETIZE, 146, 153, 152, 159, 158, uq9.A1, 164, 171, ld4.f, 177, 176, 183, l17.r, u0d.w, ftg.D, rb2.s, rb2.r, 201, 200, 816, -3}, new int[]{125, 124, 131, 130, 137, 136, 143, 142, 149, 148, 155, 154, 161, 160, 167, uq9.y1, 173, ftg.N, 179, 178, 185, k17.u, 191, 190, 197, rb2.t, 203, 202, 818, 817}, new int[]{283, 282, MediaPlayer.Event.ESDeleted, MediaPlayer.Event.ESAdded, 271, 270, MediaPlayer.Event.EndReached, g.e.c.n, 259, 258, 253, 252, 247, 246, uq9.t2, 240, 235, 234, rb2.k, rb2.j, 223, 222, 217, 216, 211, 210, 205, qm2.m, 819, -3}, new int[]{285, 284, 279, MediaPlayer.Event.ESSelected, 273, 272, MediaPlayer.Event.TimeChanged, MediaPlayer.Event.EncounteredError, 261, 260, 255, 254, 249, 248, 243, 242, 237, 236, 231, rb2.l, 225, 224, 219, lq3.j, 213, rb2.p, qm2.q, qm2.o, 821, 820}, new int[]{287, MediaPlayer.Event.RecordChanged, 281, 280, 275, 274, MediaPlayer.Event.SeekableChanged, MediaPlayer.Event.PositionChanged, 263, 262, 257, 256, uq9.B1, 250, 245, 244, 239, uq9.z1, 233, rb2.n, rb2.i, rb2.h, 221, 220, uq9.E1, 214, 209, 208, 822, -3}, new int[]{289, 288, 295, 294, 301, 300, 307, 306, 313, 312, 319, svg.a.s, 325, 324, 331, 330, 337, 336, 343, 342, 349, 348, 355, 354, 361, 360, 367, 366, 824, 823}, new int[]{291, 290, 297, 296, 303, 302, 309, 308, 315, 314, 321, 320, 327, 326, 333, 332, 339, 338, TarConstants.XSTAR_PREFIX_OFFSET, 344, 351, 350, 357, 356, 363, 362, 369, BuildConfig.VERSION_CODE, 825, -3}, new int[]{293, 292, 299, 298, 305, 304, 311, 310, svg.a.r, svg.a.q, 323, 322, 329, 328, 335, 334, 341, 340, 347, 346, 353, 352, 359, 358, 365, 364, 371, 370, 827, 826}, new int[]{409, yy4.d, 403, svg.c.c, 397, 396, 391, 390, 79, 78, -2, -2, 13, 12, 37, 36, 2, -1, 44, 43, 109, 108, 385, 384, 379, 378, 373, 372, 828, -3}, new int[]{411, 410, 405, 404, 399, 398, 393, 392, 81, 80, 40, -2, 15, 14, 39, 38, 3, -1, -1, 45, 111, BuiltinOperator.RANK, 387, 386, 381, 380, 375, 374, 830, 829}, new int[]{413, 412, 407, yy4.i, 401, 400, 395, 394, 83, 82, 41, -3, -3, -3, -3, -3, 5, 4, 47, 46, 113, 112, 389, 388, 383, 382, 377, 376, 831, -3}, new int[]{415, 414, 421, 420, 427, 426, 103, 102, 55, 54, 16, -3, -3, -3, -3, -3, -3, -3, 20, 19, 85, 84, 433, 432, 439, 438, 445, 444, 833, 832}, new int[]{417, 416, svg.c.u, svg.c.t, 429, 428, 105, 104, 57, 56, -3, -3, -3, -3, -3, -3, -3, -3, 22, 21, 87, 86, 435, h7h.e, u0d.s, 440, 447, 446, 834, -3}, iArr, new int[]{481, 480, 475, 474, 469, 468, 48, -2, 30, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 0, 53, 52, 463, 462, 457, 456, 451, 450, 837, -3}, new int[]{483, 482, 477, TarConstants.XSTAR_ATIME_OFFSET, 471, FloatingActionButton.q1, 49, -1, -2, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -2, -1, 465, TarConstants.XSTAR_MULTIVOLUME_OFFSET, 459, 458, 453, 452, 839, 838}, new int[]{485, 484, 479, 478, 473, 472, 51, 50, 31, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 1, -2, 42, 467, 466, 461, 460, 455, 454, 840, -3}, new int[]{487, 486, UnixStat.DEFAULT_DIR_PERM, 492, 499, 498, 97, 96, 61, 60, -3, -3, -3, -3, -3, -3, -3, -3, -3, 26, 91, 90, svg.g.m, 504, 511, svg.g.r, 517, IMediaList.Event.EndReached, 842, 841}, new int[]{489, TarConstants.XSTAR_CTIME_OFFSET, 495, 494, svg.g.i, 500, 99, 98, 63, 62, -3, -3, -3, -3, -3, -3, -3, -3, 28, 27, 93, 92, svg.g.o, svg.g.n, 513, 512, 519, 518, 843, -3}, new int[]{491, 490, 497, 496, 503, 502, 101, 100, 65, 64, 17, -3, -3, -3, -3, -3, -3, -3, 18, 29, 95, 94, 509, 508, 515, 514, PopupParams.s1, 520, 845, 844}, new int[]{559, 558, PopupParams.q1, 552, 547, 546, 541, 540, 73, 72, 32, -3, -3, -3, -3, -3, -3, 10, 67, 66, BuiltinOperator.MATRIX_SET_DIAG, 114, 535, 534, 529, 528, 523, 522, 846, -3}, new int[]{561, 560, 555, 554, 549, 548, 543, 542, 75, 74, -2, -1, 7, 6, 35, 34, 11, -2, 69, 68, 117, 116, 537, 536, 531, 530, 525, 524, 848, 847}, new int[]{563, 562, 557, 556, 551, 550, 545, 544, 77, 76, -2, 33, 9, 8, 25, 24, -1, -2, 71, 70, 119, 118, 539, 538, 533, 532, 527, 526, 849, -3}, new int[]{565, 564, 571, 570, 577, zka.m, 583, 582, 589, 588, 595, 594, 601, 600, svg.e.w, svg.e.v, 613, svg.e.B, 619, 618, 625, 624, 631, 630, 637, 636, 643, 642, 851, 850}, new int[]{567, 566, 573, 572, 579, 578, PopupParams.r1, 584, 591, 590, 597, 596, svg.e.s, svg.e.r, svg.e.y, svg.e.x, 615, 614, 621, 620, 627, 626, 633, 632, 639, 638, 645, 644, 852, -3}, new int[]{569, 568, 575, 574, 581, 580, 587, 586, 593, 592, 599, 598, svg.e.u, svg.e.t, svg.e.A, svg.e.z, 617, 616, 623, 622, 629, 628, 635, 634, 641, 640, 647, 646, 854, 853}, new int[]{727, 726, 721, 720, 715, 714, 709, 708, 703, 702, 697, 696, 691, 690, 685, 684, 679, 678, 673, 672, 667, 666, 661, 660, 655, 654, 649, 648, 855, -3}, new int[]{729, 728, 723, 722, 717, 716, 711, 710, svg.h.o, svg.h.n, 699, 698, 693, 692, 687, 686, 681, 680, 675, 674, 669, 668, 663, 662, 657, 656, 651, 650, 857, 856}, new int[]{731, 730, 725, 724, mh.F, 718, 713, 712, svg.h.q, svg.h.p, 701, 700, 695, 694, 689, 688, 683, 682, 677, 676, 671, 670, 665, 664, 659, 658, 653, 652, 858, -3}, new int[]{733, 732, 739, 738, 745, 744, 751, 750, 757, 756, 763, 762, 769, 768, 775, 774, 781, 780, 787, 786, 793, 792, 799, 798, 805, 804, 811, 810, 860, 859}, new int[]{735, 734, 741, 740, 747, 746, 753, 752, 759, 758, 765, 764, 771, 770, 777, 776, 783, 782, 789, 788, 795, 794, org.videolan.libvlc.media.MediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 800, 807, 806, 813, 812, 861, -3}, new int[]{737, 736, 743, 742, 749, 748, 755, 754, 761, 760, 767, 766, 773, 772, 779, 778, 785, 784, 791, 790, 797, 796, org.videolan.libvlc.media.MediaPlayer.MEDIA_INFO_EXTERNAL_METADATA_UPDATE, org.videolan.libvlc.media.MediaPlayer.MEDIA_INFO_METADATA_UPDATE, 809, 808, 815, 814, 863, 862}};
    }

    public BitMatrixParser(BitMatrix bitMatrix) {
        this.bitMatrix = bitMatrix;
    }

    public byte[] readCodewords() {
        byte[] bArr = new byte[144];
        int height = this.bitMatrix.getHeight();
        int width = this.bitMatrix.getWidth();
        for (int i = 0; i < height; i++) {
            int[] iArr = BITNR[i];
            for (int i2 = 0; i2 < width; i2++) {
                int i3 = iArr[i2];
                if (i3 >= 0 && this.bitMatrix.get(i2, i)) {
                    int i4 = i3 / 6;
                    bArr[i4] = (byte) (((byte) (1 << (5 - (i3 % 6)))) | bArr[i4]);
                }
            }
        }
        return bArr;
    }
}
