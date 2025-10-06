package com.applovin.exoplayer2.i.a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.view.InputDeviceCompat;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class a extends c {
    private static final int[] OG = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] OH = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] OI = {-1, -16711936, -16776961, -16711681, -65536, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] OJ = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] OK = {Opcodes.FRETURN, Opcodes.ARETURN, 189, Opcodes.ATHROW, 8482, Opcodes.IF_ICMPGE, Opcodes.IF_ICMPGT, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 251};
    private static final int[] OL = {Opcodes.INSTANCEOF, 201, 211, 218, 220, 252, 8216, Opcodes.IF_ICMPLT, 42, 39, 8212, Opcodes.RET, 8480, 8226, 8220, 8221, 192, Opcodes.MONITORENTER, Opcodes.IFNONNULL, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, Opcodes.LOOKUPSWITCH, Opcodes.NEW};
    private static final int[] OM = {Opcodes.MONITOREXIT, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, Opcodes.IF_ACMPEQ, Opcodes.IF_ICMPLE, 9474, Opcodes.MULTIANEWARRAY, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] ON = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final int OP;
    private final int OQ;
    private final int OR;
    private final long OS;
    private List<com.applovin.exoplayer2.i.a> OV;
    private List<com.applovin.exoplayer2.i.a> OW;
    private int OX;
    private int OY;
    private boolean OZ;
    private boolean Pa;
    private byte Pb;
    private byte Pc;
    private boolean Pe;
    private long Pf;
    private final y OO = new y();
    private final ArrayList<C0044a> OT = new ArrayList<>();
    private C0044a OU = new C0044a(0, 4);
    private int Pd = 0;

    private static boolean d(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 48;
    }

    private static boolean e(byte b2, byte b3) {
        return (b2 & 246) == 18 && (b3 & 224) == 32;
    }

    private static boolean g(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    private static boolean h(byte b2) {
        return (b2 & 224) == 0;
    }

    private static boolean h(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    private static int i(byte b2) {
        return (b2 >> 3) & 1;
    }

    private static boolean i(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    private static boolean j(byte b2) {
        return (b2 & 240) == 16;
    }

    private static boolean j(byte b2, byte b3) {
        return (b2 & 246) == 20 && (b3 & 240) == 32;
    }

    private static boolean k(byte b2) {
        return 1 <= b2 && b2 <= 15;
    }

    private static boolean l(byte b2) {
        return (b2 & 247) == 20;
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.c.d
    public void release() {
    }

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

    public a(String str, int i2, long j2) {
        this.OS = j2 > 0 ? j2 * 1000 : -9223372036854775807L;
        this.OP = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.OR = 0;
            this.OQ = 0;
        } else if (i2 == 2) {
            this.OR = 1;
            this.OQ = 0;
        } else if (i2 == 3) {
            this.OR = 0;
            this.OQ = 1;
        } else if (i2 == 4) {
            this.OR = 1;
            this.OQ = 1;
        } else {
            q.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.OR = 0;
            this.OQ = 0;
        }
        ek(0);
        mj();
        this.Pe = true;
        this.Pf = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.c.d
    public void dI() {
        super.dI();
        this.OV = null;
        this.OW = null;
        ek(0);
        el(4);
        mj();
        this.OZ = false;
        this.Pa = false;
        this.Pb = (byte) 0;
        this.Pc = (byte) 0;
        this.Pd = 0;
        this.Pe = true;
        this.Pf = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.i.a.c, com.applovin.exoplayer2.c.d
    /* renamed from: lW */
    public k hd() throws h {
        k mA;
        k hd = super.hd();
        if (hd != null) {
            return hd;
        }
        if (!mk() || (mA = mA()) == null) {
            return null;
        }
        this.OV = Collections.emptyList();
        this.Pf = C.TIME_UNSET;
        mA.a(au(), mh(), Long.MAX_VALUE);
        return mA;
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0017 A[SYNTHETIC] */
    @Override // com.applovin.exoplayer2.i.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void b(com.applovin.exoplayer2.i.j r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.i.a.a.b(com.applovin.exoplayer2.i.j):void");
    }

    private boolean a(byte b2) {
        if (h(b2)) {
            this.Pd = i(b2);
        }
        return this.Pd == this.OR;
    }

    private boolean a(boolean z, byte b2, byte b3) {
        if (z && j(b2)) {
            if (this.Pa && this.Pb == b2 && this.Pc == b3) {
                this.Pa = false;
                return true;
            }
            this.Pa = true;
            this.Pb = b2;
            this.Pc = b3;
        } else {
            this.Pa = false;
        }
        return false;
    }

    private void b(byte b2) {
        this.OU.a(' ');
        this.OU.m((b2 >> 1) & 7, (b2 & 1) == 1);
    }

    private void b(byte b2, byte b3) {
        int i2 = OG[b2 & 7];
        if ((b3 & 32) != 0) {
            i2++;
        }
        if (i2 != this.OU.Pj) {
            if (this.OX != 1 && !this.OU.isEmpty()) {
                C0044a c0044a = new C0044a(this.OX, this.OY);
                this.OU = c0044a;
                this.OT.add(c0044a);
            }
            this.OU.Pj = i2;
        }
        boolean z = (b3 & 16) == 16;
        boolean z2 = (b3 & 1) == 1;
        int i3 = (b3 >> 1) & 7;
        this.OU.m(z ? 8 : i3, z2);
        if (z) {
            this.OU.Pk = OH[i3];
        }
    }

    private void c(byte b2) {
        if (b2 == 32) {
            ek(2);
            return;
        }
        if (b2 != 41) {
            switch (b2) {
                case 37:
                    ek(1);
                    el(2);
                    break;
                case 38:
                    ek(1);
                    el(3);
                    break;
                case 39:
                    ek(1);
                    el(4);
                    break;
                default:
                    int i2 = this.OX;
                    if (i2 != 0) {
                        if (b2 != 33) {
                            switch (b2) {
                                case 44:
                                    this.OV = Collections.emptyList();
                                    int i3 = this.OX;
                                    if (i3 == 1 || i3 == 3) {
                                        mj();
                                        break;
                                    }
                                case 45:
                                    if (i2 == 1 && !this.OU.isEmpty()) {
                                        this.OU.mn();
                                        break;
                                    }
                                    break;
                                case 46:
                                    mj();
                                    break;
                                case 47:
                                    this.OV = mi();
                                    mj();
                                    break;
                            }
                        } else {
                            this.OU.mm();
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        ek(3);
    }

    private List<com.applovin.exoplayer2.i.a> mi() {
        int size = this.OT.size();
        ArrayList arrayList = new ArrayList(size);
        int i2 = 2;
        for (int i3 = 0; i3 < size; i3++) {
            com.applovin.exoplayer2.i.a em = this.OT.get(i3).em(Integer.MIN_VALUE);
            arrayList.add(em);
            if (em != null) {
                i2 = Math.min(i2, em.Oe);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            com.applovin.exoplayer2.i.a aVar = (com.applovin.exoplayer2.i.a) arrayList.get(i4);
            if (aVar != null) {
                if (aVar.Oe != i2) {
                    aVar = (com.applovin.exoplayer2.i.a) com.applovin.exoplayer2.l.a.checkNotNull(this.OT.get(i4).em(i2));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private void ek(int i2) {
        int i3 = this.OX;
        if (i3 == i2) {
            return;
        }
        this.OX = i2;
        if (i2 == 3) {
            for (int i4 = 0; i4 < this.OT.size(); i4++) {
                this.OT.get(i4).ek(i2);
            }
            return;
        }
        mj();
        if (i3 == 3 || i2 == 1 || i2 == 0) {
            this.OV = Collections.emptyList();
        }
    }

    private void el(int i2) {
        this.OY = i2;
        this.OU.el(i2);
    }

    private void mj() {
        this.OU.U(this.OX);
        this.OT.clear();
        this.OT.add(this.OU);
    }

    private void c(byte b2, byte b3) {
        if (k(b2)) {
            this.Pe = false;
            return;
        }
        if (l(b2)) {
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
                                this.Pe = false;
                                break;
                        }
                }
            }
            this.Pe = true;
        }
    }

    private static char d(byte b2) {
        return (char) OJ[(b2 & Byte.MAX_VALUE) - 32];
    }

    private static char e(byte b2) {
        return (char) OK[b2 & 15];
    }

    private static char f(byte b2, byte b3) {
        if ((b2 & 1) == 0) {
            return f(b3);
        }
        return g(b3);
    }

    private static char f(byte b2) {
        return (char) OL[b2 & 31];
    }

    private static char g(byte b2) {
        return (char) OM[b2 & 31];
    }

    /* renamed from: com.applovin.exoplayer2.i.a.a$a, reason: collision with other inner class name */
    private static final class C0044a {
        private int OX;
        private int OY;
        private final List<C0045a> Pg = new ArrayList();
        private final List<SpannableString> Ph = new ArrayList();
        private final StringBuilder Pi = new StringBuilder();
        private int Pj;
        private int Pk;
        private int Pl;

        public C0044a(int i2, int i3) {
            U(i2);
            this.OY = i3;
        }

        public void U(int i2) {
            this.OX = i2;
            this.Pg.clear();
            this.Ph.clear();
            this.Pi.setLength(0);
            this.Pj = 15;
            this.Pk = 0;
            this.Pl = 0;
        }

        public boolean isEmpty() {
            return this.Pg.isEmpty() && this.Ph.isEmpty() && this.Pi.length() == 0;
        }

        public void ek(int i2) {
            this.OX = i2;
        }

        public void el(int i2) {
            this.OY = i2;
        }

        public void m(int i2, boolean z) {
            this.Pg.add(new C0045a(i2, z, this.Pi.length()));
        }

        public void mm() {
            int length = this.Pi.length();
            if (length > 0) {
                this.Pi.delete(length - 1, length);
                for (int size = this.Pg.size() - 1; size >= 0; size--) {
                    if (this.Pg.get(size).start != length) {
                        return;
                    }
                    r2.start--;
                }
            }
        }

        public void a(char c2) {
            if (this.Pi.length() < 32) {
                this.Pi.append(c2);
            }
        }

        public void mn() {
            this.Ph.add(mo());
            this.Pi.setLength(0);
            this.Pg.clear();
            int min = Math.min(this.OY, this.Pj);
            while (this.Ph.size() >= min) {
                this.Ph.remove(0);
            }
        }

        public com.applovin.exoplayer2.i.a em(int i2) {
            float f2;
            int i3 = this.Pk + this.Pl;
            int i4 = 32 - i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < this.Ph.size(); i5++) {
                spannableStringBuilder.append(ai.a(this.Ph.get(i5), i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(ai.a(mo(), i4));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i4 - spannableStringBuilder.length();
            int i6 = i3 - length;
            if (i2 == Integer.MIN_VALUE) {
                if (this.OX != 2 || (Math.abs(i6) >= 3 && length >= 0)) {
                    i2 = (this.OX != 2 || i6 <= 0) ? 0 : 2;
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
            int i7 = this.Pj;
            if (i7 > 7) {
                i7 = (i7 - 15) - 2;
            } else if (this.OX == 1) {
                i7 -= this.OY - 1;
            }
            return new a.C0043a().m(spannableStringBuilder).a(Layout.Alignment.ALIGN_NORMAL).b(i7, 1).o(f2).eg(i2).lU();
        }

        private SpannableString mo() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.Pi);
            int length = spannableStringBuilder.length();
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            boolean z = false;
            while (i2 < this.Pg.size()) {
                C0045a c0045a = this.Pg.get(i2);
                boolean z2 = c0045a.Pn;
                int i8 = c0045a.Pm;
                if (i8 != 8) {
                    boolean z3 = i8 == 7;
                    if (i8 != 7) {
                        i7 = a.OI[i8];
                    }
                    z = z3;
                }
                int i9 = c0045a.start;
                i2++;
                if (i9 != (i2 < this.Pg.size() ? this.Pg.get(i2).start : length)) {
                    if (i3 != -1 && !z2) {
                        a(spannableStringBuilder, i3, i9);
                        i3 = -1;
                    } else if (i3 == -1 && z2) {
                        i3 = i9;
                    }
                    if (i4 != -1 && !z) {
                        b(spannableStringBuilder, i4, i9);
                        i4 = -1;
                    } else if (i4 == -1 && z) {
                        i4 = i9;
                    }
                    if (i7 != i6) {
                        a(spannableStringBuilder, i5, i9, i6);
                        i6 = i7;
                        i5 = i9;
                    }
                }
            }
            if (i3 != -1 && i3 != length) {
                a(spannableStringBuilder, i3, length);
            }
            if (i4 != -1 && i4 != length) {
                b(spannableStringBuilder, i4, length);
            }
            if (i5 != length) {
                a(spannableStringBuilder, i5, length, i6);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }

        private static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i2, i3, 33);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
            if (i4 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i2, i3, 33);
        }

        /* renamed from: com.applovin.exoplayer2.i.a.a$a$a, reason: collision with other inner class name */
        private static class C0045a {
            public final int Pm;
            public final boolean Pn;
            public int start;

            public C0045a(int i2, boolean z, int i3) {
                this.Pm = i2;
                this.Pn = z;
                this.start = i3;
            }
        }
    }

    private boolean mk() {
        return (this.OS == C.TIME_UNSET || this.Pf == C.TIME_UNSET || au() - this.Pf < this.OS) ? false : true;
    }
}
