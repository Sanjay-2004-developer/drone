package com.applovin.exoplayer2.b;

import com.amazon.device.ads.DtbConstants;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public final class b {
    private static final int[] jt = {1, 2, 3, 6};
    private static final int[] ju = {48000, 44100, 32000};
    private static final int[] jv = {24000, 22050, 16000};
    private static final int[] jw = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] jx = {32, 40, 48, 56, 64, 80, 96, 112, 128, Opcodes.IF_ICMPNE, 192, 224, 256, DtbConstants.DEFAULT_PLAYER_WIDTH, 384, 448, 512, 576, 640};
    private static final int[] jy = {69, 87, 104, 121, Opcodes.F2I, Opcodes.FRETURN, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class a {
        public final int dL;
        public final int dM;
        public final String eg;
        public final int ir;
        public final int jA;
        public final int jz;

        private a(String str, int i2, int i3, int i4, int i5, int i6) {
            this.eg = str;
            this.ir = i2;
            this.dL = i3;
            this.dM = i4;
            this.jz = i5;
            this.jA = i6;
        }
    }

    public static com.applovin.exoplayer2.v a(com.applovin.exoplayer2.l.y yVar, String str, String str2, com.applovin.exoplayer2.d.e eVar) {
        int i2 = ju[(yVar.po() & 192) >> 6];
        int po = yVar.po();
        int i3 = jw[(po & 56) >> 3];
        if ((po & 4) != 0) {
            i3++;
        }
        return new v.a().g(str).m(MimeTypes.AUDIO_AC3).N(i3).O(i2).a(eVar).j(str2).bT();
    }

    public static com.applovin.exoplayer2.v b(com.applovin.exoplayer2.l.y yVar, String str, String str2, com.applovin.exoplayer2.d.e eVar) {
        yVar.fz(2);
        int i2 = ju[(yVar.po() & 192) >> 6];
        int po = yVar.po();
        int i3 = jw[(po & 14) >> 1];
        if ((po & 1) != 0) {
            i3++;
        }
        if (((yVar.po() & 30) >> 1) > 0 && (2 & yVar.po()) != 0) {
            i3 += 2;
        }
        return new v.a().g(str).m((yVar.pj() <= 0 || (yVar.po() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC).N(i3).O(i2).a(eVar).j(str2).bT();
    }

    public static a c(com.applovin.exoplayer2.l.x xVar) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int bQ;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int il = xVar.il();
        xVar.bR(40);
        boolean z = xVar.bQ(5) > 10;
        xVar.fx(il);
        int i12 = -1;
        if (z) {
            xVar.bR(16);
            int bQ2 = xVar.bQ(2);
            if (bQ2 == 0) {
                i12 = 0;
            } else if (bQ2 == 1) {
                i12 = 1;
            } else if (bQ2 == 2) {
                i12 = 2;
            }
            xVar.bR(3);
            int bQ3 = (xVar.bQ(11) + 1) * 2;
            int bQ4 = xVar.bQ(2);
            if (bQ4 == 3) {
                i8 = jv[xVar.bQ(2)];
                bQ = 3;
                i7 = 6;
            } else {
                bQ = xVar.bQ(2);
                i7 = jt[bQ];
                i8 = ju[bQ4];
            }
            int i13 = i7 * 256;
            int bQ5 = xVar.bQ(3);
            boolean ik = xVar.ik();
            int i14 = jw[bQ5] + (ik ? 1 : 0);
            xVar.bR(10);
            if (xVar.ik()) {
                xVar.bR(8);
            }
            if (bQ5 == 0) {
                xVar.bR(5);
                if (xVar.ik()) {
                    xVar.bR(8);
                }
            }
            if (i12 == 1 && xVar.ik()) {
                xVar.bR(16);
            }
            if (xVar.ik()) {
                if (bQ5 > 2) {
                    xVar.bR(2);
                }
                if ((bQ5 & 1) == 0 || bQ5 <= 2) {
                    i10 = 6;
                } else {
                    i10 = 6;
                    xVar.bR(6);
                }
                if ((bQ5 & 4) != 0) {
                    xVar.bR(i10);
                }
                if (ik && xVar.ik()) {
                    xVar.bR(5);
                }
                if (i12 == 0) {
                    if (xVar.ik()) {
                        i11 = 6;
                        xVar.bR(6);
                    } else {
                        i11 = 6;
                    }
                    if (bQ5 == 0 && xVar.ik()) {
                        xVar.bR(i11);
                    }
                    if (xVar.ik()) {
                        xVar.bR(i11);
                    }
                    int bQ6 = xVar.bQ(2);
                    if (bQ6 == 1) {
                        xVar.bR(5);
                    } else if (bQ6 == 2) {
                        xVar.bR(12);
                    } else if (bQ6 == 3) {
                        int bQ7 = xVar.bQ(5);
                        if (xVar.ik()) {
                            xVar.bR(5);
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                xVar.bR(4);
                            }
                            if (xVar.ik()) {
                                if (xVar.ik()) {
                                    xVar.bR(4);
                                }
                                if (xVar.ik()) {
                                    xVar.bR(4);
                                }
                            }
                        }
                        if (xVar.ik()) {
                            xVar.bR(5);
                            if (xVar.ik()) {
                                xVar.bR(7);
                                if (xVar.ik()) {
                                    xVar.bR(8);
                                }
                            }
                        }
                        xVar.bR((bQ7 + 2) * 8);
                        xVar.pi();
                    }
                    if (bQ5 < 2) {
                        if (xVar.ik()) {
                            xVar.bR(14);
                        }
                        if (bQ5 == 0 && xVar.ik()) {
                            xVar.bR(14);
                        }
                    }
                    if (xVar.ik()) {
                        if (bQ == 0) {
                            xVar.bR(5);
                        } else {
                            for (int i15 = 0; i15 < i7; i15++) {
                                if (xVar.ik()) {
                                    xVar.bR(5);
                                }
                            }
                        }
                    }
                }
            }
            if (xVar.ik()) {
                xVar.bR(5);
                if (bQ5 == 2) {
                    xVar.bR(4);
                }
                if (bQ5 >= 6) {
                    xVar.bR(2);
                }
                if (xVar.ik()) {
                    xVar.bR(8);
                }
                if (bQ5 == 0 && xVar.ik()) {
                    xVar.bR(8);
                }
                if (bQ4 < 3) {
                    xVar.ph();
                }
            }
            if (i12 == 0 && bQ != 3) {
                xVar.ph();
            }
            if (i12 == 2 && (bQ == 3 || xVar.ik())) {
                i9 = 6;
                xVar.bR(6);
            } else {
                i9 = 6;
            }
            str = (xVar.ik() && xVar.bQ(i9) == 1 && xVar.bQ(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i5 = i12;
            i6 = i13;
            i2 = bQ3;
            i3 = i8;
            i4 = i14;
        } else {
            xVar.bR(32);
            int bQ8 = xVar.bQ(2);
            String str2 = bQ8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int j2 = j(bQ8, xVar.bQ(6));
            xVar.bR(8);
            int bQ9 = xVar.bQ(3);
            if ((bQ9 & 1) != 0 && bQ9 != 1) {
                xVar.bR(2);
            }
            if ((bQ9 & 4) != 0) {
                xVar.bR(2);
            }
            if (bQ9 == 2) {
                xVar.bR(2);
            }
            int[] iArr = ju;
            str = str2;
            i2 = j2;
            i3 = bQ8 < iArr.length ? iArr[bQ8] : -1;
            i4 = jw[bQ9] + (xVar.ik() ? 1 : 0);
            i5 = -1;
            i6 = 1536;
        }
        return new a(str, i5, i4, i3, i2, i6);
    }

    public static int c(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return j((b2 & 192) >> 6, b2 & Utf8.REPLACEMENT_BYTE);
    }

    public static int a(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return jt[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i2 = position; i2 <= limit; i2++) {
            if ((ai.b(byteBuffer, i2 + 4) & (-2)) == -126718022) {
                return i2 - position;
            }
        }
        return -1;
    }

    public static int d(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int a(ByteBuffer byteBuffer, int i2) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int j(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = ju;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = jy;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = jx[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }
}
