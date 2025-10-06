package com.applovin.exoplayer2.p023b;

import com.amazon.device.ads.DtbConstants;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.b.b */
/* loaded from: classes.dex */
public final class C0911b {

    /* renamed from: jt */
    private static final int[] f1951jt = {1, 2, 3, 6};

    /* renamed from: ju */
    private static final int[] f1952ju = {48000, 44100, 32000};

    /* renamed from: jv */
    private static final int[] f1953jv = {24000, 22050, 16000};

    /* renamed from: jw */
    private static final int[] f1954jw = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: jx */
    private static final int[] f1955jx = {32, 40, 48, 56, 64, 80, 96, 112, 128, Opcodes.IF_ICMPNE, 192, 224, 256, DtbConstants.DEFAULT_PLAYER_WIDTH, 384, 448, 512, 576, 640};

    /* renamed from: jy */
    private static final int[] f1956jy = {69, 87, 104, 121, Opcodes.F2I, Opcodes.FRETURN, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: com.applovin.exoplayer2.b.b$a */
    public static final class a {

        /* renamed from: dL */
        public final int f1957dL;

        /* renamed from: dM */
        public final int f1958dM;

        /* renamed from: eg */
        public final String f1959eg;

        /* renamed from: ir */
        public final int f1960ir;

        /* renamed from: jA */
        public final int f1961jA;

        /* renamed from: jz */
        public final int f1962jz;

        private a(String str, int i2, int i3, int i4, int i5, int i6) {
            this.f1959eg = str;
            this.f1960ir = i2;
            this.f1957dL = i3;
            this.f1958dM = i4;
            this.f1962jz = i5;
            this.f1961jA = i6;
        }
    }

    /* renamed from: a */
    public static C1468v m2895a(C1417y c1417y, String str, String str2, C1068e c1068e) {
        int i2 = f1952ju[(c1417y.m6098po() & 192) >> 6];
        int m6098po = c1417y.m6098po();
        int i3 = f1954jw[(m6098po & 56) >> 3];
        if ((m6098po & 4) != 0) {
            i3++;
        }
        return new C1468v.a().m6706g(str).m6711m(MimeTypes.AUDIO_AC3).m6691N(i3).m6692O(i2).m6698a(c1068e).m6708j(str2).m6702bT();
    }

    /* renamed from: b */
    public static C1468v m2897b(C1417y c1417y, String str, String str2, C1068e c1068e) {
        c1417y.m6078fz(2);
        int i2 = f1952ju[(c1417y.m6098po() & 192) >> 6];
        int m6098po = c1417y.m6098po();
        int i3 = f1954jw[(m6098po & 14) >> 1];
        if ((m6098po & 1) != 0) {
            i3++;
        }
        if (((c1417y.m6098po() & 30) >> 1) > 0 && (2 & c1417y.m6098po()) != 0) {
            i3 += 2;
        }
        return new C1468v.a().m6706g(str).m6711m((c1417y.m6093pj() <= 0 || (c1417y.m6098po() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC).m6691N(i3).m6692O(i2).m6698a(c1068e).m6708j(str2).m6702bT();
    }

    /* renamed from: c */
    public static a m2899c(C1416x c1416x) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int m6054bQ;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int m6060il = c1416x.m6060il();
        c1416x.m6055bR(40);
        boolean z = c1416x.m6054bQ(5) > 10;
        c1416x.m6056fx(m6060il);
        int i12 = -1;
        if (z) {
            c1416x.m6055bR(16);
            int m6054bQ2 = c1416x.m6054bQ(2);
            if (m6054bQ2 == 0) {
                i12 = 0;
            } else if (m6054bQ2 == 1) {
                i12 = 1;
            } else if (m6054bQ2 == 2) {
                i12 = 2;
            }
            c1416x.m6055bR(3);
            int m6054bQ3 = (c1416x.m6054bQ(11) + 1) * 2;
            int m6054bQ4 = c1416x.m6054bQ(2);
            if (m6054bQ4 == 3) {
                i8 = f1953jv[c1416x.m6054bQ(2)];
                m6054bQ = 3;
                i7 = 6;
            } else {
                m6054bQ = c1416x.m6054bQ(2);
                i7 = f1951jt[m6054bQ];
                i8 = f1952ju[m6054bQ4];
            }
            int i13 = i7 * 256;
            int m6054bQ5 = c1416x.m6054bQ(3);
            boolean m6059ik = c1416x.m6059ik();
            int i14 = f1954jw[m6054bQ5] + (m6059ik ? 1 : 0);
            c1416x.m6055bR(10);
            if (c1416x.m6059ik()) {
                c1416x.m6055bR(8);
            }
            if (m6054bQ5 == 0) {
                c1416x.m6055bR(5);
                if (c1416x.m6059ik()) {
                    c1416x.m6055bR(8);
                }
            }
            if (i12 == 1 && c1416x.m6059ik()) {
                c1416x.m6055bR(16);
            }
            if (c1416x.m6059ik()) {
                if (m6054bQ5 > 2) {
                    c1416x.m6055bR(2);
                }
                if ((m6054bQ5 & 1) == 0 || m6054bQ5 <= 2) {
                    i10 = 6;
                } else {
                    i10 = 6;
                    c1416x.m6055bR(6);
                }
                if ((m6054bQ5 & 4) != 0) {
                    c1416x.m6055bR(i10);
                }
                if (m6059ik && c1416x.m6059ik()) {
                    c1416x.m6055bR(5);
                }
                if (i12 == 0) {
                    if (c1416x.m6059ik()) {
                        i11 = 6;
                        c1416x.m6055bR(6);
                    } else {
                        i11 = 6;
                    }
                    if (m6054bQ5 == 0 && c1416x.m6059ik()) {
                        c1416x.m6055bR(i11);
                    }
                    if (c1416x.m6059ik()) {
                        c1416x.m6055bR(i11);
                    }
                    int m6054bQ6 = c1416x.m6054bQ(2);
                    if (m6054bQ6 == 1) {
                        c1416x.m6055bR(5);
                    } else if (m6054bQ6 == 2) {
                        c1416x.m6055bR(12);
                    } else if (m6054bQ6 == 3) {
                        int m6054bQ7 = c1416x.m6054bQ(5);
                        if (c1416x.m6059ik()) {
                            c1416x.m6055bR(5);
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(4);
                            }
                            if (c1416x.m6059ik()) {
                                if (c1416x.m6059ik()) {
                                    c1416x.m6055bR(4);
                                }
                                if (c1416x.m6059ik()) {
                                    c1416x.m6055bR(4);
                                }
                            }
                        }
                        if (c1416x.m6059ik()) {
                            c1416x.m6055bR(5);
                            if (c1416x.m6059ik()) {
                                c1416x.m6055bR(7);
                                if (c1416x.m6059ik()) {
                                    c1416x.m6055bR(8);
                                }
                            }
                        }
                        c1416x.m6055bR((m6054bQ7 + 2) * 8);
                        c1416x.m6065pi();
                    }
                    if (m6054bQ5 < 2) {
                        if (c1416x.m6059ik()) {
                            c1416x.m6055bR(14);
                        }
                        if (m6054bQ5 == 0 && c1416x.m6059ik()) {
                            c1416x.m6055bR(14);
                        }
                    }
                    if (c1416x.m6059ik()) {
                        if (m6054bQ == 0) {
                            c1416x.m6055bR(5);
                        } else {
                            for (int i15 = 0; i15 < i7; i15++) {
                                if (c1416x.m6059ik()) {
                                    c1416x.m6055bR(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c1416x.m6059ik()) {
                c1416x.m6055bR(5);
                if (m6054bQ5 == 2) {
                    c1416x.m6055bR(4);
                }
                if (m6054bQ5 >= 6) {
                    c1416x.m6055bR(2);
                }
                if (c1416x.m6059ik()) {
                    c1416x.m6055bR(8);
                }
                if (m6054bQ5 == 0 && c1416x.m6059ik()) {
                    c1416x.m6055bR(8);
                }
                if (m6054bQ4 < 3) {
                    c1416x.m6064ph();
                }
            }
            if (i12 == 0 && m6054bQ != 3) {
                c1416x.m6064ph();
            }
            if (i12 == 2 && (m6054bQ == 3 || c1416x.m6059ik())) {
                i9 = 6;
                c1416x.m6055bR(6);
            } else {
                i9 = 6;
            }
            str = (c1416x.m6059ik() && c1416x.m6054bQ(i9) == 1 && c1416x.m6054bQ(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i5 = i12;
            i6 = i13;
            i2 = m6054bQ3;
            i3 = i8;
            i4 = i14;
        } else {
            c1416x.m6055bR(32);
            int m6054bQ8 = c1416x.m6054bQ(2);
            String str2 = m6054bQ8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int m2901j = m2901j(m6054bQ8, c1416x.m6054bQ(6));
            c1416x.m6055bR(8);
            int m6054bQ9 = c1416x.m6054bQ(3);
            if ((m6054bQ9 & 1) != 0 && m6054bQ9 != 1) {
                c1416x.m6055bR(2);
            }
            if ((m6054bQ9 & 4) != 0) {
                c1416x.m6055bR(2);
            }
            if (m6054bQ9 == 2) {
                c1416x.m6055bR(2);
            }
            int[] iArr = f1952ju;
            str = str2;
            i2 = m2901j;
            i3 = m6054bQ8 < iArr.length ? iArr[m6054bQ8] : -1;
            i4 = f1954jw[m6054bQ9] + (c1416x.m6059ik() ? 1 : 0);
            i5 = -1;
            i6 = 1536;
        }
        return new a(str, i5, i4, i3, i2, i6);
    }

    /* renamed from: c */
    public static int m2898c(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return m2901j((b2 & 192) >> 6, b2 & Utf8.REPLACEMENT_BYTE);
    }

    /* renamed from: a */
    public static int m2893a(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f1951jt[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* renamed from: b */
    public static int m2896b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i2 = position; i2 <= limit; i2++) {
            if ((C1392ai.m5874b(byteBuffer, i2 + 4) & (-2)) == -126718022) {
                return i2 - position;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static int m2900d(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m2894a(ByteBuffer byteBuffer, int i2) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: j */
    private static int m2901j(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = f1952ju;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = f1956jy;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = f1955jx[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }
}
