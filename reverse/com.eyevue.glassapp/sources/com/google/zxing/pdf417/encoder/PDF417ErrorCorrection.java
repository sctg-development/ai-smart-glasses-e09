package com.google.zxing.pdf417.encoder;

import androidx.mediarouter.media.g;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.mylhyl.circledialog.params.PopupParams;
import defpackage.ftg;
import defpackage.h7h;
import defpackage.k17;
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
import org.tensorflow.lite.schema.BuiltinOperator;
import org.videolan.libvlc.interfaces.IMediaList;
import org.videolan.libvlc.media.MediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, rb2.n, 755, 599, 524, MediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 132, 295, 116, u0d.p, 428, 295, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, 321, 536, 742, 677, 742, 687, 284, zv6.u, 517, 273, 494, 263, BuiltinOperator.BUCKETIZE, 593, 800, 571, 320, MediaPlayer.MEDIA_INFO_EXTERNAL_METADATA_UPDATE, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, svg.c.t, 6, 93, 862, 771, 453, 106, svg.e.z, 287, BuiltinOperator.GATHER_ND, svg.g.m, 733, 877, 381, svg.e.B, 723, TarConstants.XSTAR_ATIME_OFFSET, 462, ftg.N, 430, svg.e.y, 858, 822, 543, 376, 511, 400, 672, 762, 283, k17.u, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, svg.e.u, 158, 651, 201, TarConstants.XSTAR_CTIME_OFFSET, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, g.e.c.n, 543}, new int[]{PopupParams.s1, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, 244, 583, 620, 246, 148, 447, 631, 292, 908, 490, svg.h.n, IMediaList.Event.EndReached, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, svg.e.v, 860, 569, zv6.u, 219, 129, uq9.V1, 236, 287, u0d.x, 775, org.videolan.libvlc.MediaPlayer.Event.ESSelected, 173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, svg.g.o, 48, rb2.j, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, svg.e.r, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, org.videolan.libvlc.MediaPlayer.Event.SeekableChanged, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, 211, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, MediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, qm2.m, 82, 586, 708, 250, svg.b.o, 786, 138, 720, 858, rb2.r, 311, 913, 275, 190, 375, 850, 438, 733, rb2.r, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, qm2.m, 796, svg.e.u, 540, 913, MediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, 257, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, PopupParams.s1, 307, 291, MediaPlayer.MEDIA_INFO_EXTERNAL_METADATA_UPDATE, 712, 19, 358, 399, 908, 103, 511, 51, 8, 517, 225, 289, FloatingActionButton.q1, 637, 731, 66, 255, 917, org.videolan.libvlc.MediaPlayer.Event.SeekableChanged, 463, 830, 730, 433, 848, PopupParams.r1, 136, 538, svg.b.p, 90, 2, 290, 743, u8c.b, 655, svg.b.m, 329, 49, MediaPlayer.MEDIA_INFO_METADATA_UPDATE, 580, 355, 588, ftg.D, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, svg.a.s, 374, 601, u0d.x, svg.e.u, 142, 673, 687, 234, 722, 384, 177, 752, svg.e.w, 640, 455, zv6.u, 689, svg.h.q, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, h7h.e, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, uq9.z1, 836, 394, 280, 566, 319, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, svg.e.y, u0d.s, 180, 791, 893, 754, svg.e.u, 383, rb2.j, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, svg.e.y, 829, u0d.w, 20, 167, 29, 872, 449, 83, svg.c.c, 41, 656, svg.g.m, 579, 481, 173, 404, uq9.B1, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, qm2.q, 409, 574, 118, 498, 285, 380, 350, 492, 197, org.videolan.libvlc.MediaPlayer.Event.EndReached, 920, 155, 914, 299, rb2.k, 643, 294, 871, 306, 88, 87, zv6.u, 352, 781, 846, 75, 327, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, org.videolan.libvlc.MediaPlayer.Event.PositionChanged, 794, 534, 539, 781, yy4.d, 390, 644, 102, TarConstants.XSTAR_ATIME_OFFSET, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, 383, 800, 485, 98, 752, 472, 761, BuiltinOperator.GATHER_ND, 784, 860, 658, 741, 290, qm2.m, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, u0d.x, IMediaList.Event.EndReached, 258, 240, 518, 794, 395, 768, 848, 51, svg.e.z, 384, 168, 190, 826, 328, 596, 786, 303, 570, 381, 415, 641, 156, 237, 151, 429, 531, qm2.q, 676, 710, 89, 168, 304, svg.c.c, 40, 708, 575, 162, 864, rb2.k, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, svg.h.q, 94, 8, 494, 114, PopupParams.s1, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, 902, 452, 167, 342, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, 711, 472, 420, 245, 288, 594, 394, 511, 327, 589, 777, 699, 688, 43, yy4.d, 842, 383, 721, PopupParams.s1, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, zv6.u, 417, 158, 209, 563, 564, 343, 693, 109, svg.e.x, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, svg.c.v, 833, 77, 597, 346, org.videolan.libvlc.MediaPlayer.Event.SeekableChanged, 757, 632, 695, 751, 331, 247, k17.u, 45, 787, 680, 18, 66, 407, 369, 54, 492, rb2.j, 613, 830, 922, 437, 519, 644, svg.b.o, 789, 420, 305, u0d.s, qm2.q, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, 341, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, svg.c.w, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, svg.b.o, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, svg.c.t, 907, 817, uq9.q2, 62, 16, svg.c.w, 535, 336, org.videolan.libvlc.MediaPlayer.Event.RecordChanged, 437, 375, 273, svg.e.z, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, svg.c.v, 242, 749, 321, 54, 669, svg.a.q, 342, 299, 534, 105, 667, TarConstants.XSTAR_CTIME_OFFSET, 640, 672, zka.m, 540, svg.a.q, 486, 721, svg.e.z, 46, 656, 447, 171, 616, TarConstants.XSTAR_MULTIVOLUME_OFFSET, 190, 531, 297, 321, 762, 752, 533, HideBottomViewOnScrollBehavior.p, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, 332, 899, uq9.A1, 726, 600, 325, 498, 655, 357, 752, 768, 223, 849, 647, 63, 310, 863, uq9.B1, 366, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, 263}};

    private PDF417ErrorCorrection() {
    }

    public static String generateErrorCorrection(CharSequence charSequence, int i) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = errorCorrectionCodewordCount - 1;
            int iCharAt = (charSequence.charAt(i2) + cArr[i3]) % PDF417Common.NUMBER_OF_CODEWORDS;
            while (i3 > 0) {
                cArr[i3] = (char) ((cArr[i3 - 1] + (929 - ((EC_COEFFICIENTS[i][i3] * iCharAt) % PDF417Common.NUMBER_OF_CODEWORDS))) % PDF417Common.NUMBER_OF_CODEWORDS);
                i3--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * EC_COEFFICIENTS[i][0]) % PDF417Common.NUMBER_OF_CODEWORDS)) % PDF417Common.NUMBER_OF_CODEWORDS);
        }
        StringBuilder sb = new StringBuilder(errorCorrectionCodewordCount);
        for (int i4 = errorCorrectionCodewordCount - 1; i4 >= 0; i4--) {
            char c = cArr[i4];
            if (c != 0) {
                cArr[i4] = (char) (929 - c);
            }
            sb.append(cArr[i4]);
        }
        return sb.toString();
    }

    public static int getErrorCorrectionCodewordCount(int i) {
        if (i < 0 || i > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i + 1);
    }

    public static int getRecommendedMinimumErrorCorrectionLevel(int i) throws WriterException {
        if (i <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i <= 40) {
            return 2;
        }
        if (i <= 160) {
            return 3;
        }
        if (i <= 320) {
            return 4;
        }
        if (i <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }
}
