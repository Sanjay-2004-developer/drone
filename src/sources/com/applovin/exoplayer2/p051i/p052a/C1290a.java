package com.applovin.exoplayer2.p051i.p052a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.view.InputDeviceCompat;
import com.applovin.exoplayer2.p051i.AbstractC1338k;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.C1337j;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.exoplayer2.i.a.a */
/* loaded from: classes.dex */
public final class C1290a extends AbstractC1292c {

    /* renamed from: OG */
    private static final int[] f4370OG = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: OH */
    private static final int[] f4371OH = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: OI */
    private static final int[] f4372OI = {-1, -16711936, -16776961, -16711681, -65536, InputDeviceCompat.SOURCE_ANY, -65281};

    /* renamed from: OJ */
    private static final int[] f4373OJ = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: OK */
    private static final int[] f4374OK = {Opcodes.FRETURN, Opcodes.ARETURN, 189, Opcodes.ATHROW, 8482, Opcodes.IF_ICMPGE, Opcodes.IF_ICMPGT, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 251};

    /* renamed from: OL */
    private static final int[] f4375OL = {Opcodes.INSTANCEOF, 201, 211, 218, 220, 252, 8216, Opcodes.IF_ICMPLT, 42, 39, 8212, Opcodes.RET, 8480, 8226, 8220, 8221, 192, Opcodes.MONITORENTER, Opcodes.IFNONNULL, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, Opcodes.LOOKUPSWITCH, Opcodes.NEW};

    /* renamed from: OM */
    private static final int[] f4376OM = {Opcodes.MONITOREXIT, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, Opcodes.IF_ACMPEQ, Opcodes.IF_ICMPLE, 9474, Opcodes.MULTIANEWARRAY, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: ON */
    private static final boolean[] f4377ON = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: OP */
    private final int f4379OP;

    /* renamed from: OQ */
    private final int f4380OQ;

    /* renamed from: OR */
    private final int f4381OR;

    /* renamed from: OS */
    private final long f4382OS;

    /* renamed from: OV */
    private List<C1289a> f4385OV;

    /* renamed from: OW */
    private List<C1289a> f4386OW;

    /* renamed from: OX */
    private int f4387OX;

    /* renamed from: OY */
    private int f4388OY;

    /* renamed from: OZ */
    private boolean f4389OZ;

    /* renamed from: Pa */
    private boolean f4390Pa;

    /* renamed from: Pb */
    private byte f4391Pb;

    /* renamed from: Pc */
    private byte f4392Pc;

    /* renamed from: Pe */
    private boolean f4394Pe;

    /* renamed from: Pf */
    private long f4395Pf;

    /* renamed from: OO */
    private final C1417y f4378OO = new C1417y();

    /* renamed from: OT */
    private final ArrayList<a> f4383OT = new ArrayList<>();

    /* renamed from: OU */
    private a f4384OU = new a(0, 4);

    /* renamed from: Pd */
    private int f4393Pd = 0;

    /* renamed from: d */
    private static boolean m5163d(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 48;
    }

    /* renamed from: e */
    private static boolean m5165e(byte b2, byte b3) {
        return (b2 & 246) == 18 && (b3 & 224) == 32;
    }

    /* renamed from: g */
    private static boolean m5171g(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    /* renamed from: h */
    private static boolean m5172h(byte b2) {
        return (b2 & 224) == 0;
    }

    /* renamed from: h */
    private static boolean m5173h(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    /* renamed from: i */
    private static int m5174i(byte b2) {
        return (b2 >> 3) & 1;
    }

    /* renamed from: i */
    private static boolean m5175i(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    /* renamed from: j */
    private static boolean m5176j(byte b2) {
        return (b2 & 240) == 16;
    }

    /* renamed from: j */
    private static boolean m5177j(byte b2, byte b3) {
        return (b2 & 246) == 20 && (b3 & 240) == 32;
    }

    /* renamed from: k */
    private static boolean m5178k(byte b2) {
        return 1 <= b2 && b2 <= 15;
    }

    /* renamed from: l */
    private static boolean m5179l(byte b2) {
        return (b2 & 247) == 20;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p024c.InterfaceC0942d
    public void release() {
    }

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

    public C1290a(String str, int i2, long j2) {
        this.f4382OS = j2 > 0 ? j2 * 1000 : -9223372036854775807L;
        this.f4379OP = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.f4381OR = 0;
            this.f4380OQ = 0;
        } else if (i2 == 2) {
            this.f4381OR = 1;
            this.f4380OQ = 0;
        } else if (i2 == 3) {
            this.f4381OR = 0;
            this.f4380OQ = 1;
        } else if (i2 == 4) {
            this.f4381OR = 1;
            this.f4380OQ = 1;
        } else {
            C1409q.m6001h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f4381OR = 0;
            this.f4380OQ = 0;
        }
        m5166ek(0);
        m5181mj();
        this.f4394Pe = true;
        this.f4395Pf = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: dI */
    public void mo3270dI() {
        super.mo3270dI();
        this.f4385OV = null;
        this.f4386OW = null;
        m5166ek(0);
        m5167el(4);
        m5181mj();
        this.f4389OZ = false;
        this.f4390Pa = false;
        this.f4391Pb = (byte) 0;
        this.f4392Pc = (byte) 0;
        this.f4393Pd = 0;
        this.f4394Pe = true;
        this.f4395Pf = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c, com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: lW */
    public AbstractC1338k mo3272hd() throws C1324h {
        AbstractC1338k mA;
        AbstractC1338k mo3272hd = super.mo3272hd();
        if (mo3272hd != null) {
            return mo3272hd;
        }
        if (!m5182mk() || (mA = m5263mA()) == null) {
            return null;
        }
        this.f4385OV = Collections.emptyList();
        this.f4395Pf = C7963C.TIME_UNSET;
        mA.m5510a(m5262au(), mo5190mh(), Long.MAX_VALUE);
        return mA;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: mg */
    protected boolean mo5189mg() {
        return this.f4385OV != this.f4386OW;
    }

    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: mh */
    protected InterfaceC1312f mo5190mh() {
        List<C1289a> list = this.f4385OV;
        this.f4386OW = list;
        return new C1293d((List) C1383a.checkNotNull(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0017 A[SYNTHETIC] */
    @Override // com.applovin.exoplayer2.p051i.p052a.AbstractC1292c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void mo5185b(com.applovin.exoplayer2.p051i.C1337j r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p052a.C1290a.mo5185b(com.applovin.exoplayer2.i.j):void");
    }

    /* renamed from: a */
    private boolean m5156a(byte b2) {
        if (m5172h(b2)) {
            this.f4393Pd = m5174i(b2);
        }
        return this.f4393Pd == this.f4381OR;
    }

    /* renamed from: a */
    private boolean m5157a(boolean z, byte b2, byte b3) {
        if (z && m5176j(b2)) {
            if (this.f4390Pa && this.f4391Pb == b2 && this.f4392Pc == b3) {
                this.f4390Pa = false;
                return true;
            }
            this.f4390Pa = true;
            this.f4391Pb = b2;
            this.f4392Pc = b3;
        } else {
            this.f4390Pa = false;
        }
        return false;
    }

    /* renamed from: b */
    private void m5158b(byte b2) {
        this.f4384OU.m5219a(' ');
        this.f4384OU.m5223m((b2 >> 1) & 7, (b2 & 1) == 1);
    }

    /* renamed from: b */
    private void m5159b(byte b2, byte b3) {
        int i2 = f4370OG[b2 & 7];
        if ((b3 & 32) != 0) {
            i2++;
        }
        if (i2 != this.f4384OU.f4418Pj) {
            if (this.f4387OX != 1 && !this.f4384OU.isEmpty()) {
                a aVar = new a(this.f4387OX, this.f4388OY);
                this.f4384OU = aVar;
                this.f4383OT.add(aVar);
            }
            this.f4384OU.f4418Pj = i2;
        }
        boolean z = (b3 & 16) == 16;
        boolean z2 = (b3 & 1) == 1;
        int i3 = (b3 >> 1) & 7;
        this.f4384OU.m5223m(z ? 8 : i3, z2);
        if (z) {
            this.f4384OU.f4419Pk = f4371OH[i3];
        }
    }

    /* renamed from: c */
    private void m5160c(byte b2) {
        if (b2 == 32) {
            m5166ek(2);
            return;
        }
        if (b2 != 41) {
            switch (b2) {
                case 37:
                    m5166ek(1);
                    m5167el(2);
                    break;
                case 38:
                    m5166ek(1);
                    m5167el(3);
                    break;
                case 39:
                    m5166ek(1);
                    m5167el(4);
                    break;
                default:
                    int i2 = this.f4387OX;
                    if (i2 != 0) {
                        if (b2 != 33) {
                            switch (b2) {
                                case 44:
                                    this.f4385OV = Collections.emptyList();
                                    int i3 = this.f4387OX;
                                    if (i3 == 1 || i3 == 3) {
                                        m5181mj();
                                        break;
                                    }
                                case 45:
                                    if (i2 == 1 && !this.f4384OU.isEmpty()) {
                                        this.f4384OU.m5225mn();
                                        break;
                                    }
                                    break;
                                case 46:
                                    m5181mj();
                                    break;
                                case 47:
                                    this.f4385OV = m5180mi();
                                    m5181mj();
                                    break;
                            }
                        } else {
                            this.f4384OU.m5224mm();
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        m5166ek(3);
    }

    /* renamed from: mi */
    private List<C1289a> m5180mi() {
        int size = this.f4383OT.size();
        ArrayList arrayList = new ArrayList(size);
        int i2 = 2;
        for (int i3 = 0; i3 < size; i3++) {
            C1289a m5222em = this.f4383OT.get(i3).m5222em(Integer.MIN_VALUE);
            arrayList.add(m5222em);
            if (m5222em != null) {
                i2 = Math.min(i2, m5222em.f4361Oe);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            C1289a c1289a = (C1289a) arrayList.get(i4);
            if (c1289a != null) {
                if (c1289a.f4361Oe != i2) {
                    c1289a = (C1289a) C1383a.checkNotNull(this.f4383OT.get(i4).m5222em(i2));
                }
                arrayList2.add(c1289a);
            }
        }
        return arrayList2;
    }

    /* renamed from: ek */
    private void m5166ek(int i2) {
        int i3 = this.f4387OX;
        if (i3 == i2) {
            return;
        }
        this.f4387OX = i2;
        if (i2 == 3) {
            for (int i4 = 0; i4 < this.f4383OT.size(); i4++) {
                this.f4383OT.get(i4).m5220ek(i2);
            }
            return;
        }
        m5181mj();
        if (i3 == 3 || i2 == 1 || i2 == 0) {
            this.f4385OV = Collections.emptyList();
        }
    }

    /* renamed from: el */
    private void m5167el(int i2) {
        this.f4388OY = i2;
        this.f4384OU.m5221el(i2);
    }

    /* renamed from: mj */
    private void m5181mj() {
        this.f4384OU.m5218U(this.f4387OX);
        this.f4383OT.clear();
        this.f4383OT.add(this.f4384OU);
    }

    /* renamed from: c */
    private void m5161c(byte b2, byte b3) {
        if (m5178k(b2)) {
            this.f4394Pe = false;
            return;
        }
        if (m5179l(b2)) {
            if (b3 != 32 && b3 != 47) {
                switch (b3) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b3) {
                            case 42:
                            case 43:
                                this.f4394Pe = false;
                                break;
                        }
                }
            }
            this.f4394Pe = true;
        }
    }

    /* renamed from: d */
    private static char m5162d(byte b2) {
        return (char) f4373OJ[(b2 & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: e */
    private static char m5164e(byte b2) {
        return (char) f4374OK[b2 & 15];
    }

    /* renamed from: f */
    private static char m5169f(byte b2, byte b3) {
        if ((b2 & 1) == 0) {
            return m5168f(b3);
        }
        return m5170g(b3);
    }

    /* renamed from: f */
    private static char m5168f(byte b2) {
        return (char) f4375OL[b2 & 31];
    }

    /* renamed from: g */
    private static char m5170g(byte b2) {
        return (char) f4376OM[b2 & 31];
    }

    /* renamed from: com.applovin.exoplayer2.i.a.a$a */
    private static final class a {

        /* renamed from: OX */
        private int f4413OX;

        /* renamed from: OY */
        private int f4414OY;

        /* renamed from: Pg */
        private final List<C9414a> f4415Pg = new ArrayList();

        /* renamed from: Ph */
        private final List<SpannableString> f4416Ph = new ArrayList();

        /* renamed from: Pi */
        private final StringBuilder f4417Pi = new StringBuilder();

        /* renamed from: Pj */
        private int f4418Pj;

        /* renamed from: Pk */
        private int f4419Pk;

        /* renamed from: Pl */
        private int f4420Pl;

        public a(int i2, int i3) {
            m5218U(i2);
            this.f4414OY = i3;
        }

        /* renamed from: U */
        public void m5218U(int i2) {
            this.f4413OX = i2;
            this.f4415Pg.clear();
            this.f4416Ph.clear();
            this.f4417Pi.setLength(0);
            this.f4418Pj = 15;
            this.f4419Pk = 0;
            this.f4420Pl = 0;
        }

        public boolean isEmpty() {
            return this.f4415Pg.isEmpty() && this.f4416Ph.isEmpty() && this.f4417Pi.length() == 0;
        }

        /* renamed from: ek */
        public void m5220ek(int i2) {
            this.f4413OX = i2;
        }

        /* renamed from: el */
        public void m5221el(int i2) {
            this.f4414OY = i2;
        }

        /* renamed from: m */
        public void m5223m(int i2, boolean z) {
            this.f4415Pg.add(new C9414a(i2, z, this.f4417Pi.length()));
        }

        /* renamed from: mm */
        public void m5224mm() {
            int length = this.f4417Pi.length();
            if (length > 0) {
                this.f4417Pi.delete(length - 1, length);
                for (int size = this.f4415Pg.size() - 1; size >= 0; size--) {
                    if (this.f4415Pg.get(size).start != length) {
                        return;
                    }
                    r2.start--;
                }
            }
        }

        /* renamed from: a */
        public void m5219a(char c2) {
            if (this.f4417Pi.length() < 32) {
                this.f4417Pi.append(c2);
            }
        }

        /* renamed from: mn */
        public void m5225mn() {
            this.f4416Ph.add(m5217mo());
            this.f4417Pi.setLength(0);
            this.f4415Pg.clear();
            int min = Math.min(this.f4414OY, this.f4418Pj);
            while (this.f4416Ph.size() >= min) {
                this.f4416Ph.remove(0);
            }
        }

        /* renamed from: em */
        public C1289a m5222em(int i2) {
            float f2;
            int i3 = this.f4419Pk + this.f4420Pl;
            int i4 = 32 - i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < this.f4416Ph.size(); i5++) {
                spannableStringBuilder.append(C1392ai.m5857a(this.f4416Ph.get(i5), i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(C1392ai.m5857a(m5217mo(), i4));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i4 - spannableStringBuilder.length();
            int i6 = i3 - length;
            if (i2 == Integer.MIN_VALUE) {
                if (this.f4413OX != 2 || (Math.abs(i6) >= 3 && length >= 0)) {
                    i2 = (this.f4413OX != 2 || i6 <= 0) ? 0 : 2;
                } else {
                    i2 = 1;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    i3 = 32 - length;
                }
                f2 = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f2 = 0.5f;
            }
            int i7 = this.f4418Pj;
            if (i7 > 7) {
                i7 = (i7 - 15) - 2;
            } else if (this.f4413OX == 1) {
                i7 -= this.f4414OY - 1;
            }
            return new C1289a.a().m5205m(spannableStringBuilder).m5192a(Layout.Alignment.ALIGN_NORMAL).m5193b(i7, 1).m5206o(f2).m5197eg(i2).m5204lU();
        }

        /* renamed from: mo */
        private SpannableString m5217mo() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f4417Pi);
            int length = spannableStringBuilder.length();
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            boolean z = false;
            while (i2 < this.f4415Pg.size()) {
                C9414a c9414a = this.f4415Pg.get(i2);
                boolean z2 = c9414a.f4422Pn;
                int i8 = c9414a.f4421Pm;
                if (i8 != 8) {
                    boolean z3 = i8 == 7;
                    if (i8 != 7) {
                        i7 = C1290a.f4372OI[i8];
                    }
                    z = z3;
                }
                int i9 = c9414a.start;
                i2++;
                if (i9 != (i2 < this.f4415Pg.size() ? this.f4415Pg.get(i2).start : length)) {
                    if (i3 != -1 && !z2) {
                        m5212a(spannableStringBuilder, i3, i9);
                        i3 = -1;
                    } else if (i3 == -1 && z2) {
                        i3 = i9;
                    }
                    if (i4 != -1 && !z) {
                        m5215b(spannableStringBuilder, i4, i9);
                        i4 = -1;
                    } else if (i4 == -1 && z) {
                        i4 = i9;
                    }
                    if (i7 != i6) {
                        m5213a(spannableStringBuilder, i5, i9, i6);
                        i6 = i7;
                        i5 = i9;
                    }
                }
            }
            if (i3 != -1 && i3 != length) {
                m5212a(spannableStringBuilder, i3, length);
            }
            if (i4 != -1 && i4 != length) {
                m5215b(spannableStringBuilder, i4, length);
            }
            if (i5 != length) {
                m5213a(spannableStringBuilder, i5, length, i6);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: a */
        private static void m5212a(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }

        /* renamed from: b */
        private static void m5215b(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i2, i3, 33);
        }

        /* renamed from: a */
        private static void m5213a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
            if (i4 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i2, i3, 33);
        }

        /* renamed from: com.applovin.exoplayer2.i.a.a$a$a, reason: collision with other inner class name */
        private static class C9414a {

            /* renamed from: Pm */
            public final int f4421Pm;

            /* renamed from: Pn */
            public final boolean f4422Pn;
            public int start;

            public C9414a(int i2, boolean z, int i3) {
                this.f4421Pm = i2;
                this.f4422Pn = z;
                this.start = i3;
            }
        }
    }

    /* renamed from: mk */
    private boolean m5182mk() {
        return (this.f4382OS == C7963C.TIME_UNSET || this.f4395Pf == C7963C.TIME_UNSET || m5262au() - this.f4395Pf < this.f4382OS) ? false : true;
    }
}
