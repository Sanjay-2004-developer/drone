package com.applovin.exoplayer2.p051i.p052a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.p051i.AbstractC1338k;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.C1337j;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p051i.p052a.C1291b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.i.a.b */
/* loaded from: classes.dex */
public final class C1291b extends AbstractC1292c {

    /* renamed from: OV */
    private List<C1289a> f4424OV;

    /* renamed from: OW */
    private List<C1289a> f4425OW;

    /* renamed from: Pq */
    private final boolean f4428Pq;

    /* renamed from: Pr */
    private final int f4429Pr;

    /* renamed from: Ps */
    private final b[] f4430Ps;

    /* renamed from: Pt */
    private b f4431Pt;

    /* renamed from: Pu */
    private c f4432Pu;

    /* renamed from: Pv */
    private int f4433Pv;

    /* renamed from: OO */
    private final C1417y f4423OO = new C1417y();

    /* renamed from: Po */
    private final C1416x f4426Po = new C1416x();

    /* renamed from: Pp */
    private int f4427Pp = -1;

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo3269D(C1337j c1337j) throws C1324h {
        super.mo3269D(c1337j);
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p051i.InterfaceC1315g
    /* renamed from: bd */
    public /* bridge */ /* synthetic */ void mo5186bd(long j2) {
        super.mo5186bd(j2);
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: lV */
    public /* bridge */ /* synthetic */ C1337j mo3271hc() throws C1324h {
        return super.mo3271hc();
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: lW */
    public /* bridge */ /* synthetic */ AbstractC1338k mo3272hd() throws C1324h {
        return super.mo3272hd();
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p024c.InterfaceC0942d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public C1291b(int i2, List<byte[]> list) {
        this.f4429Pr = i2 == -1 ? 1 : i2;
        this.f4428Pq = list != null && C1397e.m5944m(list);
        this.f4430Ps = new b[8];
        for (int i3 = 0; i3 < 8; i3++) {
            this.f4430Ps[i3] = new b();
        }
        this.f4431Pt = this.f4430Ps[0];
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: dI */
    public void mo3270dI() {
        super.mo3270dI();
        this.f4424OV = null;
        this.f4425OW = null;
        this.f4433Pv = 0;
        this.f4431Pt = this.f4430Ps[0];
        m5236mj();
        this.f4432Pu = null;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: mg */
    protected boolean mo5189mg() {
        return this.f4424OV != this.f4425OW;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: mh */
    protected InterfaceC1312f mo5190mh() {
        List<C1289a> list = this.f4424OV;
        this.f4425OW = list;
        return new C1293d((List) C1383a.checkNotNull(list));
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: b */
    protected void mo5185b(C1337j c1337j) {
        ByteBuffer byteBuffer = (ByteBuffer) C1383a.checkNotNull(c1337j.f2302rH);
        this.f4423OO.m6081l(byteBuffer.array(), byteBuffer.limit());
        while (this.f4423OO.m6093pj() >= 3) {
            int m6098po = this.f4423OO.m6098po() & 7;
            int i2 = m6098po & 3;
            boolean z = (m6098po & 4) == 4;
            byte m6098po2 = (byte) this.f4423OO.m6098po();
            byte m6098po3 = (byte) this.f4423OO.m6098po();
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        m5237mp();
                        int i3 = (m6098po2 & 192) >> 6;
                        int i4 = this.f4427Pp;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            m5236mj();
                            C1409q.m6001h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f4427Pp + " current=" + i3);
                        }
                        this.f4427Pp = i3;
                        int i5 = m6098po2 & Utf8.REPLACEMENT_BYTE;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        c cVar = new c(i3, i5);
                        this.f4432Pu = cVar;
                        byte[] bArr = cVar.f4472Qf;
                        c cVar2 = this.f4432Pu;
                        int i6 = cVar2.f4473pS;
                        cVar2.f4473pS = i6 + 1;
                        bArr[i6] = m6098po3;
                    } else {
                        C1383a.checkArgument(i2 == 2);
                        c cVar3 = this.f4432Pu;
                        if (cVar3 == null) {
                            C1409q.m6002i("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar3.f4472Qf;
                            c cVar4 = this.f4432Pu;
                            int i7 = cVar4.f4473pS;
                            cVar4.f4473pS = i7 + 1;
                            bArr2[i7] = m6098po2;
                            byte[] bArr3 = this.f4432Pu.f4472Qf;
                            c cVar5 = this.f4432Pu;
                            int i8 = cVar5.f4473pS;
                            cVar5.f4473pS = i8 + 1;
                            bArr3[i8] = m6098po3;
                        }
                    }
                    if (this.f4432Pu.f4473pS == (this.f4432Pu.f4471Qe * 2) - 1) {
                        m5237mp();
                    }
                }
            }
        }
    }

    /* renamed from: mp */
    private void m5237mp() {
        if (this.f4432Pu == null) {
            return;
        }
        m5238mq();
        this.f4432Pu = null;
    }

    /* renamed from: mq */
    private void m5238mq() {
        if (this.f4432Pu.f4473pS != (this.f4432Pu.f4471Qe * 2) - 1) {
            C1409q.m5999f("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f4432Pu.f4471Qe * 2) - 1) + ", but current index is " + this.f4432Pu.f4473pS + " (sequence number " + this.f4432Pu.f4470Qd + ");");
        }
        this.f4426Po.m6061l(this.f4432Pu.f4472Qf, this.f4432Pu.f4473pS);
        int m6054bQ = this.f4426Po.m6054bQ(3);
        int m6054bQ2 = this.f4426Po.m6054bQ(5);
        if (m6054bQ == 7) {
            this.f4426Po.m6055bR(2);
            m6054bQ = this.f4426Po.m6054bQ(6);
            if (m6054bQ < 7) {
                C1409q.m6001h("Cea708Decoder", "Invalid extended service number: " + m6054bQ);
            }
        }
        if (m6054bQ2 == 0) {
            if (m6054bQ != 0) {
                C1409q.m6001h("Cea708Decoder", "serviceNumber is non-zero (" + m6054bQ + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (m6054bQ != this.f4429Pr) {
            return;
        }
        boolean z = false;
        while (this.f4426Po.m6062pf() > 0) {
            int m6054bQ3 = this.f4426Po.m6054bQ(8);
            if (m6054bQ3 == 16) {
                int m6054bQ4 = this.f4426Po.m6054bQ(8);
                if (m6054bQ4 <= 31) {
                    m5228ep(m6054bQ4);
                } else {
                    if (m6054bQ4 <= 127) {
                        m5232et(m6054bQ4);
                    } else if (m6054bQ4 <= 159) {
                        m5229eq(m6054bQ4);
                    } else if (m6054bQ4 <= 255) {
                        m5233eu(m6054bQ4);
                    } else {
                        C1409q.m6001h("Cea708Decoder", "Invalid extended command: " + m6054bQ4);
                    }
                    z = true;
                }
            } else if (m6054bQ3 <= 31) {
                m5226en(m6054bQ3);
            } else {
                if (m6054bQ3 <= 127) {
                    m5230er(m6054bQ3);
                } else if (m6054bQ3 <= 159) {
                    m5227eo(m6054bQ3);
                } else if (m6054bQ3 <= 255) {
                    m5231es(m6054bQ3);
                } else {
                    C1409q.m6001h("Cea708Decoder", "Invalid base command: " + m6054bQ3);
                }
                z = true;
            }
        }
        if (z) {
            this.f4424OV = m5235mi();
        }
    }

    /* renamed from: en */
    private void m5226en(int i2) {
        if (i2 != 0) {
            if (i2 == 3) {
                this.f4424OV = m5235mi();
            }
            if (i2 == 8) {
                this.f4431Pt.m5255mm();
                return;
            }
            switch (i2) {
                case 12:
                    m5236mj();
                    break;
                case 13:
                    this.f4431Pt.m5250a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i2 >= 17 && i2 <= 23) {
                        C1409q.m6001h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i2);
                        this.f4426Po.m6055bR(8);
                        break;
                    } else if (i2 >= 24 && i2 <= 31) {
                        C1409q.m6001h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i2);
                        this.f4426Po.m6055bR(16);
                        break;
                    } else {
                        C1409q.m6001h("Cea708Decoder", "Invalid C0 command: " + i2);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: eo */
    private void m5227eo(int i2) {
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
                if (this.f4433Pv != i4) {
                    this.f4433Pv = i4;
                    this.f4431Pt = this.f4430Ps[i4];
                    break;
                }
                break;
            case 136:
                while (i3 <= 8) {
                    if (this.f4426Po.m6059ik()) {
                        this.f4430Ps[8 - i3].clear();
                    }
                    i3++;
                }
                break;
            case 137:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f4426Po.m6059ik()) {
                        this.f4430Ps[8 - i5].m5248R(true);
                    }
                }
                break;
            case 138:
                while (i3 <= 8) {
                    if (this.f4426Po.m6059ik()) {
                        this.f4430Ps[8 - i3].m5248R(false);
                    }
                    i3++;
                }
                break;
            case Opcodes.F2I /* 139 */:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f4426Po.m6059ik()) {
                        this.f4430Ps[8 - i6].m5248R(!r0.m5257mx());
                    }
                }
                break;
            case 140:
                while (i3 <= 8) {
                    if (this.f4426Po.m6059ik()) {
                        this.f4430Ps[8 - i3].m5249Y();
                    }
                    i3++;
                }
                break;
            case Opcodes.F2D /* 141 */:
                this.f4426Po.m6055bR(8);
                break;
            case Opcodes.D2I /* 142 */:
                break;
            case Opcodes.D2L /* 143 */:
                m5236mj();
                break;
            case 144:
                if (!this.f4431Pt.m5256mw()) {
                    this.f4426Po.m6055bR(16);
                    break;
                } else {
                    m5239mr();
                    break;
                }
            case Opcodes.I2B /* 145 */:
                if (!this.f4431Pt.m5256mw()) {
                    this.f4426Po.m6055bR(24);
                    break;
                } else {
                    m5240ms();
                    break;
                }
            case Opcodes.I2C /* 146 */:
                if (!this.f4431Pt.m5256mw()) {
                    this.f4426Po.m6055bR(16);
                    break;
                } else {
                    m5241mt();
                    break;
                }
            case Opcodes.I2S /* 147 */:
            case Opcodes.LCMP /* 148 */:
            case Opcodes.FCMPL /* 149 */:
            case 150:
            default:
                C1409q.m6001h("Cea708Decoder", "Invalid C1 command: " + i2);
                break;
            case Opcodes.DCMPL /* 151 */:
                if (!this.f4431Pt.m5256mw()) {
                    this.f4426Po.m6055bR(32);
                    break;
                } else {
                    m5242mu();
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
                m5234ev(i7);
                if (this.f4433Pv != i7) {
                    this.f4433Pv = i7;
                    this.f4431Pt = this.f4430Ps[i7];
                    break;
                }
                break;
        }
    }

    /* renamed from: ep */
    private void m5228ep(int i2) {
        if (i2 <= 7) {
            return;
        }
        if (i2 <= 15) {
            this.f4426Po.m6055bR(8);
        } else if (i2 <= 23) {
            this.f4426Po.m6055bR(16);
        } else if (i2 <= 31) {
            this.f4426Po.m6055bR(24);
        }
    }

    /* renamed from: eq */
    private void m5229eq(int i2) {
        if (i2 <= 135) {
            this.f4426Po.m6055bR(32);
            return;
        }
        if (i2 <= 143) {
            this.f4426Po.m6055bR(40);
        } else if (i2 <= 159) {
            this.f4426Po.m6055bR(2);
            this.f4426Po.m6055bR(this.f4426Po.m6054bQ(6) * 8);
        }
    }

    /* renamed from: er */
    private void m5230er(int i2) {
        if (i2 == 127) {
            this.f4431Pt.m5250a((char) 9835);
        } else {
            this.f4431Pt.m5250a((char) (i2 & 255));
        }
    }

    /* renamed from: es */
    private void m5231es(int i2) {
        this.f4431Pt.m5250a((char) (i2 & 255));
    }

    /* renamed from: et */
    private void m5232et(int i2) {
        if (i2 == 32) {
            this.f4431Pt.m5250a(' ');
            return;
        }
        if (i2 == 33) {
            this.f4431Pt.m5250a(Typography.nbsp);
            return;
        }
        if (i2 == 37) {
            this.f4431Pt.m5250a(Typography.ellipsis);
            return;
        }
        if (i2 == 42) {
            this.f4431Pt.m5250a((char) 352);
            return;
        }
        if (i2 == 44) {
            this.f4431Pt.m5250a((char) 338);
            return;
        }
        if (i2 == 63) {
            this.f4431Pt.m5250a((char) 376);
            return;
        }
        if (i2 == 57) {
            this.f4431Pt.m5250a(Typography.tm);
            return;
        }
        if (i2 == 58) {
            this.f4431Pt.m5250a((char) 353);
            return;
        }
        if (i2 == 60) {
            this.f4431Pt.m5250a((char) 339);
            return;
        }
        if (i2 != 61) {
            switch (i2) {
                case 48:
                    this.f4431Pt.m5250a((char) 9608);
                    break;
                case 49:
                    this.f4431Pt.m5250a(Typography.leftSingleQuote);
                    break;
                case 50:
                    this.f4431Pt.m5250a(Typography.rightSingleQuote);
                    break;
                case 51:
                    this.f4431Pt.m5250a(Typography.leftDoubleQuote);
                    break;
                case 52:
                    this.f4431Pt.m5250a(Typography.rightDoubleQuote);
                    break;
                case 53:
                    this.f4431Pt.m5250a(Typography.bullet);
                    break;
                default:
                    switch (i2) {
                        case 118:
                            this.f4431Pt.m5250a((char) 8539);
                            break;
                        case 119:
                            this.f4431Pt.m5250a((char) 8540);
                            break;
                        case 120:
                            this.f4431Pt.m5250a((char) 8541);
                            break;
                        case 121:
                            this.f4431Pt.m5250a((char) 8542);
                            break;
                        case 122:
                            this.f4431Pt.m5250a((char) 9474);
                            break;
                        case 123:
                            this.f4431Pt.m5250a((char) 9488);
                            break;
                        case 124:
                            this.f4431Pt.m5250a((char) 9492);
                            break;
                        case 125:
                            this.f4431Pt.m5250a((char) 9472);
                            break;
                        case 126:
                            this.f4431Pt.m5250a((char) 9496);
                            break;
                        case 127:
                            this.f4431Pt.m5250a((char) 9484);
                            break;
                        default:
                            C1409q.m6001h("Cea708Decoder", "Invalid G2 character: " + i2);
                            break;
                    }
            }
            return;
        }
        this.f4431Pt.m5250a((char) 8480);
    }

    /* renamed from: eu */
    private void m5233eu(int i2) {
        if (i2 == 160) {
            this.f4431Pt.m5250a((char) 13252);
            return;
        }
        C1409q.m6001h("Cea708Decoder", "Invalid G3 character: " + i2);
        this.f4431Pt.m5250a('_');
    }

    /* renamed from: mr */
    private void m5239mr() {
        this.f4431Pt.m5251a(this.f4426Po.m6054bQ(4), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6059ik(), this.f4426Po.m6059ik(), this.f4426Po.m6054bQ(3), this.f4426Po.m6054bQ(3));
    }

    /* renamed from: ms */
    private void m5240ms() {
        int m5245b = b.m5245b(this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2));
        int m5245b2 = b.m5245b(this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2));
        this.f4426Po.m6055bR(2);
        this.f4431Pt.m5254e(m5245b, m5245b2, b.m5246f(this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2)));
    }

    /* renamed from: mt */
    private void m5241mt() {
        this.f4426Po.m6055bR(4);
        int m6054bQ = this.f4426Po.m6054bQ(4);
        this.f4426Po.m6055bR(2);
        this.f4431Pt.m5247G(m6054bQ, this.f4426Po.m6054bQ(6));
    }

    /* renamed from: mu */
    private void m5242mu() {
        int m5245b = b.m5245b(this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2));
        int m6054bQ = this.f4426Po.m6054bQ(2);
        int m5246f = b.m5246f(this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2), this.f4426Po.m6054bQ(2));
        if (this.f4426Po.m6059ik()) {
            m6054bQ |= 4;
        }
        boolean m6059ik = this.f4426Po.m6059ik();
        int m6054bQ2 = this.f4426Po.m6054bQ(2);
        int m6054bQ3 = this.f4426Po.m6054bQ(2);
        int m6054bQ4 = this.f4426Po.m6054bQ(2);
        this.f4426Po.m6055bR(8);
        this.f4431Pt.m5252a(m5245b, m5246f, m6059ik, m6054bQ, m6054bQ2, m6054bQ3, m6054bQ4);
    }

    /* renamed from: ev */
    private void m5234ev(int i2) {
        b bVar = this.f4430Ps[i2];
        this.f4426Po.m6055bR(2);
        boolean m6059ik = this.f4426Po.m6059ik();
        boolean m6059ik2 = this.f4426Po.m6059ik();
        boolean m6059ik3 = this.f4426Po.m6059ik();
        int m6054bQ = this.f4426Po.m6054bQ(3);
        boolean m6059ik4 = this.f4426Po.m6059ik();
        int m6054bQ2 = this.f4426Po.m6054bQ(7);
        int m6054bQ3 = this.f4426Po.m6054bQ(8);
        int m6054bQ4 = this.f4426Po.m6054bQ(4);
        int m6054bQ5 = this.f4426Po.m6054bQ(4);
        this.f4426Po.m6055bR(2);
        int m6054bQ6 = this.f4426Po.m6054bQ(6);
        this.f4426Po.m6055bR(2);
        bVar.m5253a(m6059ik, m6059ik2, m6059ik3, m6054bQ, m6059ik4, m6054bQ2, m6054bQ3, m6054bQ5, m6054bQ6, m6054bQ4, this.f4426Po.m6054bQ(3), this.f4426Po.m6054bQ(3));
    }

    /* renamed from: mi */
    private List<C1289a> m5235mi() {
        a m5259mz;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            if (!this.f4430Ps[i2].isEmpty() && this.f4430Ps[i2].m5257mx() && (m5259mz = this.f4430Ps[i2].m5259mz()) != null) {
                arrayList.add(m5259mz);
            }
        }
        Collections.sort(arrayList, a.f4434Pw);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(((a) arrayList.get(i3)).f4435Px);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* renamed from: mj */
    private void m5236mj() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.f4430Ps[i2].m5249Y();
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.a.b$c */
    private static final class c {

        /* renamed from: Qd */
        public final int f4470Qd;

        /* renamed from: Qe */
        public final int f4471Qe;

        /* renamed from: Qf */
        public final byte[] f4472Qf;

        /* renamed from: pS */
        int f4473pS = 0;

        public c(int i2, int i3) {
            this.f4470Qd = i2;
            this.f4471Qe = i3;
            this.f4472Qf = new byte[(i3 * 2) - 1];
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.a.b$b */
    private static final class b {

        /* renamed from: PA */
        public static final int f4437PA;

        /* renamed from: PB */
        public static final int f4438PB;

        /* renamed from: PC */
        private static final int[] f4439PC;

        /* renamed from: PD */
        private static final int[] f4440PD;

        /* renamed from: PE */
        private static final int[] f4441PE;

        /* renamed from: PF */
        private static final boolean[] f4442PF;

        /* renamed from: PG */
        private static final int[] f4443PG;

        /* renamed from: PH */
        private static final int[] f4444PH;

        /* renamed from: PI */
        private static final int[] f4445PI;

        /* renamed from: PJ */
        private static final int[] f4446PJ;

        /* renamed from: Pz */
        public static final int f4447Pz = m5245b(2, 2, 2, 0);

        /* renamed from: PL */
        private boolean f4449PL;

        /* renamed from: PM */
        private boolean f4450PM;

        /* renamed from: PN */
        private boolean f4451PN;

        /* renamed from: PO */
        private int f4452PO;

        /* renamed from: PP */
        private int f4453PP;

        /* renamed from: PQ */
        private int f4454PQ;

        /* renamed from: PR */
        private int f4455PR;

        /* renamed from: PS */
        private boolean f4456PS;

        /* renamed from: PT */
        private int f4457PT;

        /* renamed from: PU */
        private int f4458PU;

        /* renamed from: PV */
        private int f4459PV;

        /* renamed from: PW */
        private int f4460PW;

        /* renamed from: PX */
        private int f4461PX;

        /* renamed from: PY */
        private int f4462PY;

        /* renamed from: PZ */
        private int f4463PZ;

        /* renamed from: Pj */
        private int f4465Pj;

        /* renamed from: Py */
        private int f4466Py;

        /* renamed from: Qa */
        private int f4467Qa;

        /* renamed from: Qb */
        private int f4468Qb;

        /* renamed from: Qc */
        private int f4469Qc;

        /* renamed from: Ph */
        private final List<SpannableString> f4464Ph = new ArrayList();

        /* renamed from: PK */
        private final SpannableStringBuilder f4448PK = new SpannableStringBuilder();

        static {
            int m5245b = m5245b(0, 0, 0, 0);
            f4437PA = m5245b;
            int m5245b2 = m5245b(0, 0, 0, 3);
            f4438PB = m5245b2;
            f4439PC = new int[]{0, 0, 0, 0, 0, 2, 0};
            f4440PD = new int[]{0, 0, 0, 0, 0, 0, 2};
            f4441PE = new int[]{3, 3, 3, 3, 3, 3, 1};
            f4442PF = new boolean[]{false, false, false, true, true, true, false};
            f4443PG = new int[]{m5245b, m5245b2, m5245b, m5245b, m5245b2, m5245b, m5245b};
            f4444PH = new int[]{0, 1, 2, 3, 4, 3, 4};
            f4445PI = new int[]{0, 0, 0, 0, 0, 3, 3};
            f4446PJ = new int[]{m5245b, m5245b, m5245b, m5245b, m5245b, m5245b2, m5245b2};
        }

        public b() {
            m5249Y();
        }

        public boolean isEmpty() {
            return !m5256mw() || (this.f4464Ph.isEmpty() && this.f4448PK.length() == 0);
        }

        /* renamed from: Y */
        public void m5249Y() {
            clear();
            this.f4449PL = false;
            this.f4450PM = false;
            this.f4466Py = 4;
            this.f4451PN = false;
            this.f4452PO = 0;
            this.f4453PP = 0;
            this.f4454PQ = 0;
            this.f4455PR = 15;
            this.f4456PS = true;
            this.f4457PT = 0;
            this.f4458PU = 0;
            this.f4459PV = 0;
            int i2 = f4437PA;
            this.f4460PW = i2;
            this.f4467Qa = f4447Pz;
            this.f4469Qc = i2;
        }

        public void clear() {
            this.f4464Ph.clear();
            this.f4448PK.clear();
            this.f4461PX = -1;
            this.f4462PY = -1;
            this.f4463PZ = -1;
            this.f4468Qb = -1;
            this.f4465Pj = 0;
        }

        /* renamed from: mw */
        public boolean m5256mw() {
            return this.f4449PL;
        }

        /* renamed from: R */
        public void m5248R(boolean z) {
            this.f4450PM = z;
        }

        /* renamed from: mx */
        public boolean m5257mx() {
            return this.f4450PM;
        }

        /* renamed from: a */
        public void m5253a(boolean z, boolean z2, boolean z3, int i2, boolean z4, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f4449PL = true;
            this.f4450PM = z;
            this.f4456PS = z2;
            this.f4466Py = i2;
            this.f4451PN = z4;
            this.f4452PO = i3;
            this.f4453PP = i4;
            this.f4454PQ = i7;
            int i10 = i5 + 1;
            if (this.f4455PR != i10) {
                this.f4455PR = i10;
                while (true) {
                    if ((!z2 || this.f4464Ph.size() < this.f4455PR) && this.f4464Ph.size() < 15) {
                        break;
                    } else {
                        this.f4464Ph.remove(0);
                    }
                }
            }
            if (i8 != 0 && this.f4458PU != i8) {
                this.f4458PU = i8;
                int i11 = i8 - 1;
                m5252a(f4443PG[i11], f4438PB, f4442PF[i11], 0, f4440PD[i11], f4441PE[i11], f4439PC[i11]);
            }
            if (i9 == 0 || this.f4459PV == i9) {
                return;
            }
            this.f4459PV = i9;
            int i12 = i9 - 1;
            m5251a(0, 1, 1, false, false, f4445PI[i12], f4444PH[i12]);
            m5254e(f4447Pz, f4446PJ[i12], f4437PA);
        }

        /* renamed from: a */
        public void m5252a(int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
            this.f4460PW = i2;
            this.f4457PT = i7;
        }

        /* renamed from: a */
        public void m5251a(int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6) {
            if (this.f4461PX != -1) {
                if (!z) {
                    this.f4448PK.setSpan(new StyleSpan(2), this.f4461PX, this.f4448PK.length(), 33);
                    this.f4461PX = -1;
                }
            } else if (z) {
                this.f4461PX = this.f4448PK.length();
            }
            if (this.f4462PY == -1) {
                if (z2) {
                    this.f4462PY = this.f4448PK.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.f4448PK.setSpan(new UnderlineSpan(), this.f4462PY, this.f4448PK.length(), 33);
                this.f4462PY = -1;
            }
        }

        /* renamed from: e */
        public void m5254e(int i2, int i3, int i4) {
            if (this.f4463PZ != -1 && this.f4467Qa != i2) {
                this.f4448PK.setSpan(new ForegroundColorSpan(this.f4467Qa), this.f4463PZ, this.f4448PK.length(), 33);
            }
            if (i2 != f4447Pz) {
                this.f4463PZ = this.f4448PK.length();
                this.f4467Qa = i2;
            }
            if (this.f4468Qb != -1 && this.f4469Qc != i3) {
                this.f4448PK.setSpan(new BackgroundColorSpan(this.f4469Qc), this.f4468Qb, this.f4448PK.length(), 33);
            }
            if (i3 != f4437PA) {
                this.f4468Qb = this.f4448PK.length();
                this.f4469Qc = i3;
            }
        }

        /* renamed from: G */
        public void m5247G(int i2, int i3) {
            if (this.f4465Pj != i2) {
                m5250a('\n');
            }
            this.f4465Pj = i2;
        }

        /* renamed from: mm */
        public void m5255mm() {
            int length = this.f4448PK.length();
            if (length > 0) {
                this.f4448PK.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m5250a(char c2) {
            if (c2 == '\n') {
                this.f4464Ph.add(m5258my());
                this.f4448PK.clear();
                if (this.f4461PX != -1) {
                    this.f4461PX = 0;
                }
                if (this.f4462PY != -1) {
                    this.f4462PY = 0;
                }
                if (this.f4463PZ != -1) {
                    this.f4463PZ = 0;
                }
                if (this.f4468Qb != -1) {
                    this.f4468Qb = 0;
                }
                while (true) {
                    if ((!this.f4456PS || this.f4464Ph.size() < this.f4455PR) && this.f4464Ph.size() < 15) {
                        return;
                    } else {
                        this.f4464Ph.remove(0);
                    }
                }
            } else {
                this.f4448PK.append(c2);
            }
        }

        /* renamed from: my */
        public SpannableString m5258my() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4448PK);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f4461PX != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f4461PX, length, 33);
                }
                if (this.f4462PY != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f4462PY, length, 33);
                }
                if (this.f4463PZ != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f4467Qa), this.f4463PZ, length, 33);
                }
                if (this.f4468Qb != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f4469Qc), this.f4468Qb, length, 33);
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
        /* renamed from: mz */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.applovin.exoplayer2.p051i.p052a.C1291b.a m5259mz() {
            /*
                Method dump skipped, instructions count: 194
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p052a.C1291b.b.m5259mz():com.applovin.exoplayer2.i.a.b$a");
        }

        /* renamed from: f */
        public static int m5246f(int i2, int i3, int i4) {
            return m5245b(i2, i3, i4, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int m5245b(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                com.applovin.exoplayer2.p063l.C1383a.m5794h(r4, r0, r1)
                com.applovin.exoplayer2.p063l.C1383a.m5794h(r5, r0, r1)
                com.applovin.exoplayer2.p063l.C1383a.m5794h(r6, r0, r1)
                com.applovin.exoplayer2.p063l.C1383a.m5794h(r7, r0, r1)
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
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p052a.C1291b.b.m5245b(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.i.a.b$a */
    static final class a {

        /* renamed from: Pw */
        private static final Comparator<a> f4434Pw = new Comparator() { // from class: com.applovin.exoplayer2.i.a.b$a$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m5243a;
                m5243a = C1291b.a.m5243a((C1291b.a) obj, (C1291b.a) obj2);
                return m5243a;
            }
        };

        /* renamed from: Px */
        public final C1289a f4435Px;

        /* renamed from: Py */
        public final int f4436Py;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ int m5243a(a aVar, a aVar2) {
            return Integer.compare(aVar2.f4436Py, aVar.f4436Py);
        }

        public a(CharSequence charSequence, Layout.Alignment alignment, float f2, int i2, int i3, float f3, int i4, float f4, boolean z, int i5, int i6) {
            C1289a.a m5207p = new C1289a.a().m5205m(charSequence).m5192a(alignment).m5193b(f2, i2).m5196ef(i3).m5206o(f3).m5197eg(i4).m5207p(f4);
            if (z) {
                m5207p.m5198eh(i5);
            }
            this.f4435Px = m5207p.m5204lU();
            this.f4436Py = i6;
        }
    }
}
