package com.applovin.exoplayer2.i.a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.a.b;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public final class b extends com.applovin.exoplayer2.i.a.c {
    private List<com.applovin.exoplayer2.i.a> OV;
    private List<com.applovin.exoplayer2.i.a> OW;
    private final boolean Pq;
    private final int Pr;
    private final C0046b[] Ps;
    private C0046b Pt;
    private c Pu;
    private int Pv;
    private final y OO = new y();
    private final x Po = new x();
    private int Pp = -1;

    @Override // com.applovin.exoplayer2.i.a.c
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void D(j jVar) throws h {
        super.D(jVar);
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.i.g
    public /* bridge */ /* synthetic */ void bd(long j2) {
        super.bd(j2);
    }

    @Override // com.applovin.exoplayer2.i.a.c
    /* renamed from: lV */
    public /* bridge */ /* synthetic */ j hc() throws h {
        return super.hc();
    }

    @Override // com.applovin.exoplayer2.i.a.c
    /* renamed from: lW */
    public /* bridge */ /* synthetic */ k hd() throws h {
        return super.hd();
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.c.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public b(int i2, List<byte[]> list) {
        this.Pr = i2 == -1 ? 1 : i2;
        this.Pq = list != null && e.m(list);
        this.Ps = new C0046b[8];
        for (int i3 = 0; i3 < 8; i3++) {
            this.Ps[i3] = new C0046b();
        }
        this.Pt = this.Ps[0];
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.c.d
    public void dI() {
        super.dI();
        this.OV = null;
        this.OW = null;
        this.Pv = 0;
        this.Pt = this.Ps[0];
        mj();
        this.Pu = null;
    }

    @Override // com.applovin.exoplayer2.i.a.c
    protected boolean mg() {
        return this.OV != this.OW;
    }

    @Override // com.applovin.exoplayer2.i.a.c
    protected f mh() {
        List<com.applovin.exoplayer2.i.a> list = this.OV;
        this.OW = list;
        return new d((List) com.applovin.exoplayer2.l.a.checkNotNull(list));
    }

    @Override // com.applovin.exoplayer2.i.a.c
    protected void b(j jVar) {
        ByteBuffer byteBuffer = (ByteBuffer) com.applovin.exoplayer2.l.a.checkNotNull(jVar.rH);
        this.OO.l(byteBuffer.array(), byteBuffer.limit());
        while (this.OO.pj() >= 3) {
            int po = this.OO.po() & 7;
            int i2 = po & 3;
            boolean z = (po & 4) == 4;
            byte po2 = (byte) this.OO.po();
            byte po3 = (byte) this.OO.po();
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        mp();
                        int i3 = (po2 & 192) >> 6;
                        int i4 = this.Pp;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            mj();
                            q.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.Pp + " current=" + i3);
                        }
                        this.Pp = i3;
                        int i5 = po2 & Utf8.REPLACEMENT_BYTE;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        c cVar = new c(i3, i5);
                        this.Pu = cVar;
                        byte[] bArr = cVar.Qf;
                        c cVar2 = this.Pu;
                        int i6 = cVar2.pS;
                        cVar2.pS = i6 + 1;
                        bArr[i6] = po3;
                    } else {
                        com.applovin.exoplayer2.l.a.checkArgument(i2 == 2);
                        c cVar3 = this.Pu;
                        if (cVar3 == null) {
                            q.i("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar3.Qf;
                            c cVar4 = this.Pu;
                            int i7 = cVar4.pS;
                            cVar4.pS = i7 + 1;
                            bArr2[i7] = po2;
                            byte[] bArr3 = this.Pu.Qf;
                            c cVar5 = this.Pu;
                            int i8 = cVar5.pS;
                            cVar5.pS = i8 + 1;
                            bArr3[i8] = po3;
                        }
                    }
                    if (this.Pu.pS == (this.Pu.Qe * 2) - 1) {
                        mp();
                    }
                }
            }
        }
    }

    private void mp() {
        if (this.Pu == null) {
            return;
        }
        mq();
        this.Pu = null;
    }

    private void mq() {
        if (this.Pu.pS != (this.Pu.Qe * 2) - 1) {
            q.f("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.Pu.Qe * 2) - 1) + ", but current index is " + this.Pu.pS + " (sequence number " + this.Pu.Qd + ");");
        }
        this.Po.l(this.Pu.Qf, this.Pu.pS);
        int bQ = this.Po.bQ(3);
        int bQ2 = this.Po.bQ(5);
        if (bQ == 7) {
            this.Po.bR(2);
            bQ = this.Po.bQ(6);
            if (bQ < 7) {
                q.h("Cea708Decoder", "Invalid extended service number: " + bQ);
            }
        }
        if (bQ2 == 0) {
            if (bQ != 0) {
                q.h("Cea708Decoder", "serviceNumber is non-zero (" + bQ + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (bQ != this.Pr) {
            return;
        }
        boolean z = false;
        while (this.Po.pf() > 0) {
            int bQ3 = this.Po.bQ(8);
            if (bQ3 == 16) {
                int bQ4 = this.Po.bQ(8);
                if (bQ4 <= 31) {
                    ep(bQ4);
                } else {
                    if (bQ4 <= 127) {
                        et(bQ4);
                    } else if (bQ4 <= 159) {
                        eq(bQ4);
                    } else if (bQ4 <= 255) {
                        eu(bQ4);
                    } else {
                        q.h("Cea708Decoder", "Invalid extended command: " + bQ4);
                    }
                    z = true;
                }
            } else if (bQ3 <= 31) {
                en(bQ3);
            } else {
                if (bQ3 <= 127) {
                    er(bQ3);
                } else if (bQ3 <= 159) {
                    eo(bQ3);
                } else if (bQ3 <= 255) {
                    es(bQ3);
                } else {
                    q.h("Cea708Decoder", "Invalid base command: " + bQ3);
                }
                z = true;
            }
        }
        if (z) {
            this.OV = mi();
        }
    }

    private void en(int i2) {
        if (i2 != 0) {
            if (i2 == 3) {
                this.OV = mi();
            }
            if (i2 == 8) {
                this.Pt.mm();
                return;
            }
            switch (i2) {
                case 12:
                    mj();
                    break;
                case 13:
                    this.Pt.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i2 >= 17 && i2 <= 23) {
                        q.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i2);
                        this.Po.bR(8);
                        break;
                    } else if (i2 >= 24 && i2 <= 31) {
                        q.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i2);
                        this.Po.bR(16);
                        break;
                    } else {
                        q.h("Cea708Decoder", "Invalid C0 command: " + i2);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void eo(int i2) {
        int i3 = 1;
        switch (i2) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i4 = i2 - 128;
                if (this.Pv != i4) {
                    this.Pv = i4;
                    this.Pt = this.Ps[i4];
                    break;
                }
                break;
            case 136:
                while (i3 <= 8) {
                    if (this.Po.ik()) {
                        this.Ps[8 - i3].clear();
                    }
                    i3++;
                }
                break;
            case 137:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.Po.ik()) {
                        this.Ps[8 - i5].R(true);
                    }
                }
                break;
            case 138:
                while (i3 <= 8) {
                    if (this.Po.ik()) {
                        this.Ps[8 - i3].R(false);
                    }
                    i3++;
                }
                break;
            case Opcodes.F2I /* 139 */:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.Po.ik()) {
                        this.Ps[8 - i6].R(!r0.mx());
                    }
                }
                break;
            case 140:
                while (i3 <= 8) {
                    if (this.Po.ik()) {
                        this.Ps[8 - i3].Y();
                    }
                    i3++;
                }
                break;
            case Opcodes.F2D /* 141 */:
                this.Po.bR(8);
                break;
            case Opcodes.D2I /* 142 */:
                break;
            case Opcodes.D2L /* 143 */:
                mj();
                break;
            case 144:
                if (!this.Pt.mw()) {
                    this.Po.bR(16);
                    break;
                } else {
                    mr();
                    break;
                }
            case Opcodes.I2B /* 145 */:
                if (!this.Pt.mw()) {
                    this.Po.bR(24);
                    break;
                } else {
                    ms();
                    break;
                }
            case Opcodes.I2C /* 146 */:
                if (!this.Pt.mw()) {
                    this.Po.bR(16);
                    break;
                } else {
                    mt();
                    break;
                }
            case Opcodes.I2S /* 147 */:
            case Opcodes.LCMP /* 148 */:
            case Opcodes.FCMPL /* 149 */:
            case 150:
            default:
                q.h("Cea708Decoder", "Invalid C1 command: " + i2);
                break;
            case Opcodes.DCMPL /* 151 */:
                if (!this.Pt.mw()) {
                    this.Po.bR(32);
                    break;
                } else {
                    mu();
                    break;
                }
            case Opcodes.DCMPG /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case Opcodes.IF_ICMPEQ /* 159 */:
                int i7 = i2 - 152;
                ev(i7);
                if (this.Pv != i7) {
                    this.Pv = i7;
                    this.Pt = this.Ps[i7];
                    break;
                }
                break;
        }
    }

    private void ep(int i2) {
        if (i2 <= 7) {
            return;
        }
        if (i2 <= 15) {
            this.Po.bR(8);
        } else if (i2 <= 23) {
            this.Po.bR(16);
        } else if (i2 <= 31) {
            this.Po.bR(24);
        }
    }

    private void eq(int i2) {
        if (i2 <= 135) {
            this.Po.bR(32);
            return;
        }
        if (i2 <= 143) {
            this.Po.bR(40);
        } else if (i2 <= 159) {
            this.Po.bR(2);
            this.Po.bR(this.Po.bQ(6) * 8);
        }
    }

    private void er(int i2) {
        if (i2 == 127) {
            this.Pt.a((char) 9835);
        } else {
            this.Pt.a((char) (i2 & 255));
        }
    }

    private void es(int i2) {
        this.Pt.a((char) (i2 & 255));
    }

    private void et(int i2) {
        if (i2 == 32) {
            this.Pt.a(' ');
            return;
        }
        if (i2 == 33) {
            this.Pt.a(Typography.nbsp);
            return;
        }
        if (i2 == 37) {
            this.Pt.a(Typography.ellipsis);
            return;
        }
        if (i2 == 42) {
            this.Pt.a((char) 352);
            return;
        }
        if (i2 == 44) {
            this.Pt.a((char) 338);
            return;
        }
        if (i2 == 63) {
            this.Pt.a((char) 376);
            return;
        }
        if (i2 == 57) {
            this.Pt.a(Typography.tm);
            return;
        }
        if (i2 == 58) {
            this.Pt.a((char) 353);
            return;
        }
        if (i2 == 60) {
            this.Pt.a((char) 339);
            return;
        }
        if (i2 != 61) {
            switch (i2) {
                case 48:
                    this.Pt.a((char) 9608);
                    break;
                case 49:
                    this.Pt.a(Typography.leftSingleQuote);
                    break;
                case 50:
                    this.Pt.a(Typography.rightSingleQuote);
                    break;
                case 51:
                    this.Pt.a(Typography.leftDoubleQuote);
                    break;
                case 52:
                    this.Pt.a(Typography.rightDoubleQuote);
                    break;
                case 53:
                    this.Pt.a(Typography.bullet);
                    break;
                default:
                    switch (i2) {
                        case 118:
                            this.Pt.a((char) 8539);
                            break;
                        case 119:
                            this.Pt.a((char) 8540);
                            break;
                        case 120:
                            this.Pt.a((char) 8541);
                            break;
                        case 121:
                            this.Pt.a((char) 8542);
                            break;
                        case 122:
                            this.Pt.a((char) 9474);
                            break;
                        case 123:
                            this.Pt.a((char) 9488);
                            break;
                        case 124:
                            this.Pt.a((char) 9492);
                            break;
                        case 125:
                            this.Pt.a((char) 9472);
                            break;
                        case 126:
                            this.Pt.a((char) 9496);
                            break;
                        case 127:
                            this.Pt.a((char) 9484);
                            break;
                        default:
                            q.h("Cea708Decoder", "Invalid G2 character: " + i2);
                            break;
                    }
            }
            return;
        }
        this.Pt.a((char) 8480);
    }

    private void eu(int i2) {
        if (i2 == 160) {
            this.Pt.a((char) 13252);
            return;
        }
        q.h("Cea708Decoder", "Invalid G3 character: " + i2);
        this.Pt.a('_');
    }

    private void mr() {
        this.Pt.a(this.Po.bQ(4), this.Po.bQ(2), this.Po.bQ(2), this.Po.ik(), this.Po.ik(), this.Po.bQ(3), this.Po.bQ(3));
    }

    private void ms() {
        int b2 = C0046b.b(this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2));
        int b3 = C0046b.b(this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2));
        this.Po.bR(2);
        this.Pt.e(b2, b3, C0046b.f(this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2)));
    }

    private void mt() {
        this.Po.bR(4);
        int bQ = this.Po.bQ(4);
        this.Po.bR(2);
        this.Pt.G(bQ, this.Po.bQ(6));
    }

    private void mu() {
        int b2 = C0046b.b(this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2));
        int bQ = this.Po.bQ(2);
        int f2 = C0046b.f(this.Po.bQ(2), this.Po.bQ(2), this.Po.bQ(2));
        if (this.Po.ik()) {
            bQ |= 4;
        }
        boolean ik = this.Po.ik();
        int bQ2 = this.Po.bQ(2);
        int bQ3 = this.Po.bQ(2);
        int bQ4 = this.Po.bQ(2);
        this.Po.bR(8);
        this.Pt.a(b2, f2, ik, bQ, bQ2, bQ3, bQ4);
    }

    private void ev(int i2) {
        C0046b c0046b = this.Ps[i2];
        this.Po.bR(2);
        boolean ik = this.Po.ik();
        boolean ik2 = this.Po.ik();
        boolean ik3 = this.Po.ik();
        int bQ = this.Po.bQ(3);
        boolean ik4 = this.Po.ik();
        int bQ2 = this.Po.bQ(7);
        int bQ3 = this.Po.bQ(8);
        int bQ4 = this.Po.bQ(4);
        int bQ5 = this.Po.bQ(4);
        this.Po.bR(2);
        int bQ6 = this.Po.bQ(6);
        this.Po.bR(2);
        c0046b.a(ik, ik2, ik3, bQ, ik4, bQ2, bQ3, bQ5, bQ6, bQ4, this.Po.bQ(3), this.Po.bQ(3));
    }

    private List<com.applovin.exoplayer2.i.a> mi() {
        a mz;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            if (!this.Ps[i2].isEmpty() && this.Ps[i2].mx() && (mz = this.Ps[i2].mz()) != null) {
                arrayList.add(mz);
            }
        }
        Collections.sort(arrayList, a.Pw);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(((a) arrayList.get(i3)).Px);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void mj() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.Ps[i2].Y();
        }
    }

    private static final class c {
        public final int Qd;
        public final int Qe;
        public final byte[] Qf;
        int pS = 0;

        public c(int i2, int i3) {
            this.Qd = i2;
            this.Qe = i3;
            this.Qf = new byte[(i3 * 2) - 1];
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.a.b$b, reason: collision with other inner class name */
    private static final class C0046b {
        public static final int PA;
        public static final int PB;
        private static final int[] PC;
        private static final int[] PD;
        private static final int[] PE;
        private static final boolean[] PF;
        private static final int[] PG;
        private static final int[] PH;
        private static final int[] PI;
        private static final int[] PJ;
        public static final int Pz = b(2, 2, 2, 0);
        private boolean PL;
        private boolean PM;
        private boolean PN;
        private int PO;
        private int PP;
        private int PQ;
        private int PR;
        private boolean PS;
        private int PT;
        private int PU;
        private int PV;
        private int PW;
        private int PX;
        private int PY;
        private int PZ;
        private int Pj;
        private int Py;
        private int Qa;
        private int Qb;
        private int Qc;
        private final List<SpannableString> Ph = new ArrayList();
        private final SpannableStringBuilder PK = new SpannableStringBuilder();

        static {
            int b2 = b(0, 0, 0, 0);
            PA = b2;
            int b3 = b(0, 0, 0, 3);
            PB = b3;
            PC = new int[]{0, 0, 0, 0, 0, 2, 0};
            PD = new int[]{0, 0, 0, 0, 0, 0, 2};
            PE = new int[]{3, 3, 3, 3, 3, 3, 1};
            PF = new boolean[]{false, false, false, true, true, true, false};
            PG = new int[]{b2, b3, b2, b2, b3, b2, b2};
            PH = new int[]{0, 1, 2, 3, 4, 3, 4};
            PI = new int[]{0, 0, 0, 0, 0, 3, 3};
            PJ = new int[]{b2, b2, b2, b2, b2, b3, b3};
        }

        public C0046b() {
            Y();
        }

        public boolean isEmpty() {
            return !mw() || (this.Ph.isEmpty() && this.PK.length() == 0);
        }

        public void Y() {
            clear();
            this.PL = false;
            this.PM = false;
            this.Py = 4;
            this.PN = false;
            this.PO = 0;
            this.PP = 0;
            this.PQ = 0;
            this.PR = 15;
            this.PS = true;
            this.PT = 0;
            this.PU = 0;
            this.PV = 0;
            int i2 = PA;
            this.PW = i2;
            this.Qa = Pz;
            this.Qc = i2;
        }

        public void clear() {
            this.Ph.clear();
            this.PK.clear();
            this.PX = -1;
            this.PY = -1;
            this.PZ = -1;
            this.Qb = -1;
            this.Pj = 0;
        }

        public boolean mw() {
            return this.PL;
        }

        public void R(boolean z) {
            this.PM = z;
        }

        public boolean mx() {
            return this.PM;
        }

        public void a(boolean z, boolean z2, boolean z3, int i2, boolean z4, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.PL = true;
            this.PM = z;
            this.PS = z2;
            this.Py = i2;
            this.PN = z4;
            this.PO = i3;
            this.PP = i4;
            this.PQ = i7;
            int i10 = i5 + 1;
            if (this.PR != i10) {
                this.PR = i10;
                while (true) {
                    if ((!z2 || this.Ph.size() < this.PR) && this.Ph.size() < 15) {
                        break;
                    } else {
                        this.Ph.remove(0);
                    }
                }
            }
            if (i8 != 0 && this.PU != i8) {
                this.PU = i8;
                int i11 = i8 - 1;
                a(PG[i11], PB, PF[i11], 0, PD[i11], PE[i11], PC[i11]);
            }
            if (i9 == 0 || this.PV == i9) {
                return;
            }
            this.PV = i9;
            int i12 = i9 - 1;
            a(0, 1, 1, false, false, PI[i12], PH[i12]);
            e(Pz, PJ[i12], PA);
        }

        public void a(int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
            this.PW = i2;
            this.PT = i7;
        }

        public void a(int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6) {
            if (this.PX != -1) {
                if (!z) {
                    this.PK.setSpan(new StyleSpan(2), this.PX, this.PK.length(), 33);
                    this.PX = -1;
                }
            } else if (z) {
                this.PX = this.PK.length();
            }
            if (this.PY == -1) {
                if (z2) {
                    this.PY = this.PK.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.PK.setSpan(new UnderlineSpan(), this.PY, this.PK.length(), 33);
                this.PY = -1;
            }
        }

        public void e(int i2, int i3, int i4) {
            if (this.PZ != -1 && this.Qa != i2) {
                this.PK.setSpan(new ForegroundColorSpan(this.Qa), this.PZ, this.PK.length(), 33);
            }
            if (i2 != Pz) {
                this.PZ = this.PK.length();
                this.Qa = i2;
            }
            if (this.Qb != -1 && this.Qc != i3) {
                this.PK.setSpan(new BackgroundColorSpan(this.Qc), this.Qb, this.PK.length(), 33);
            }
            if (i3 != PA) {
                this.Qb = this.PK.length();
                this.Qc = i3;
            }
        }

        public void G(int i2, int i3) {
            if (this.Pj != i2) {
                a('\n');
            }
            this.Pj = i2;
        }

        public void mm() {
            int length = this.PK.length();
            if (length > 0) {
                this.PK.delete(length - 1, length);
            }
        }

        public void a(char c2) {
            if (c2 == '\n') {
                this.Ph.add(my());
                this.PK.clear();
                if (this.PX != -1) {
                    this.PX = 0;
                }
                if (this.PY != -1) {
                    this.PY = 0;
                }
                if (this.PZ != -1) {
                    this.PZ = 0;
                }
                if (this.Qb != -1) {
                    this.Qb = 0;
                }
                while (true) {
                    if ((!this.PS || this.Ph.size() < this.PR) && this.Ph.size() < 15) {
                        return;
                    } else {
                        this.Ph.remove(0);
                    }
                }
            } else {
                this.PK.append(c2);
            }
        }

        public SpannableString my() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.PK);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.PX != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.PX, length, 33);
                }
                if (this.PY != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.PY, length, 33);
                }
                if (this.PZ != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.Qa), this.PZ, length, 33);
                }
                if (this.Qb != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.Qc), this.Qb, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.applovin.exoplayer2.i.a.b.a mz() {
            /*
                Method dump skipped, instructions count: 194
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.i.a.b.C0046b.mz():com.applovin.exoplayer2.i.a.b$a");
        }

        public static int f(int i2, int i3, int i4) {
            return b(i2, i3, i4, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int b(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                com.applovin.exoplayer2.l.a.h(r4, r0, r1)
                com.applovin.exoplayer2.l.a.h(r5, r0, r1)
                com.applovin.exoplayer2.l.a.h(r6, r0, r1)
                com.applovin.exoplayer2.l.a.h(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L21
                if (r7 == r1) goto L21
                r3 = 2
                if (r7 == r3) goto L1e
                r3 = 3
                if (r7 == r3) goto L1c
                goto L21
            L1c:
                r7 = 0
                goto L23
            L1e:
                r7 = 127(0x7f, float:1.78E-43)
                goto L23
            L21:
                r7 = 255(0xff, float:3.57E-43)
            L23:
                if (r4 <= r1) goto L28
                r4 = 255(0xff, float:3.57E-43)
                goto L29
            L28:
                r4 = 0
            L29:
                if (r5 <= r1) goto L2e
                r5 = 255(0xff, float:3.57E-43)
                goto L2f
            L2e:
                r5 = 0
            L2f:
                if (r6 <= r1) goto L33
                r0 = 255(0xff, float:3.57E-43)
            L33:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.i.a.b.C0046b.b(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private static final Comparator<a> Pw = new Comparator() { // from class: com.applovin.exoplayer2.i.a.b$a$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = b.a.a((b.a) obj, (b.a) obj2);
                return a2;
            }
        };
        public final com.applovin.exoplayer2.i.a Px;
        public final int Py;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int a(a aVar, a aVar2) {
            return Integer.compare(aVar2.Py, aVar.Py);
        }

        public a(CharSequence charSequence, Layout.Alignment alignment, float f2, int i2, int i3, float f3, int i4, float f4, boolean z, int i5, int i6) {
            a.C0043a p2 = new a.C0043a().m(charSequence).a(alignment).b(f2, i2).ef(i3).o(f3).eg(i4).p(f4);
            if (z) {
                p2.eh(i5);
            }
            this.Px = p2.lU();
            this.Py = i6;
        }
    }
}
