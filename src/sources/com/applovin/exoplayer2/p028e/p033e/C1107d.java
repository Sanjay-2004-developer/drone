package com.applovin.exoplayer2.p028e.p033e;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p023b.C0911b;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p028e.C1091c;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1410r;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p064m.C1430b;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.e.d */
/* loaded from: classes.dex */
public class C1107d implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f2881vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.e.d$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m3989ih;
            m3989ih = C1107d.m3989ih();
            return m3989ih;
        }
    };

    /* renamed from: wR */
    private static final byte[] f2882wR = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: wS */
    private static final byte[] f2883wS = C1392ai.m5887bk("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: wT */
    private static final byte[] f2884wT = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: wU */
    private static final UUID f2885wU = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: wV */
    private static final Map<String, Integer> f2886wV;

    /* renamed from: fH */
    private long f2887fH;

    /* renamed from: uO */
    private final C1417y f2888uO;

    /* renamed from: vG */
    private InterfaceC1176j f2889vG;

    /* renamed from: wL */
    private final C1109f f2890wL;

    /* renamed from: wW */
    private final InterfaceC1106c f2891wW;

    /* renamed from: wX */
    private final SparseArray<b> f2892wX;

    /* renamed from: wY */
    private final boolean f2893wY;

    /* renamed from: wZ */
    private final C1417y f2894wZ;

    /* renamed from: wm */
    private final C1417y f2895wm;

    /* renamed from: wn */
    private final C1417y f2896wn;

    /* renamed from: xA */
    private int f2897xA;

    /* renamed from: xB */
    private int f2898xB;

    /* renamed from: xC */
    private int[] f2899xC;

    /* renamed from: xD */
    private int f2900xD;

    /* renamed from: xE */
    private int f2901xE;

    /* renamed from: xF */
    private int f2902xF;

    /* renamed from: xG */
    private int f2903xG;

    /* renamed from: xH */
    private boolean f2904xH;

    /* renamed from: xI */
    private int f2905xI;

    /* renamed from: xJ */
    private int f2906xJ;

    /* renamed from: xK */
    private int f2907xK;

    /* renamed from: xL */
    private boolean f2908xL;

    /* renamed from: xM */
    private boolean f2909xM;

    /* renamed from: xN */
    private boolean f2910xN;

    /* renamed from: xO */
    private int f2911xO;

    /* renamed from: xP */
    private byte f2912xP;

    /* renamed from: xQ */
    private boolean f2913xQ;

    /* renamed from: xa */
    private final C1417y f2914xa;

    /* renamed from: xb */
    private final C1417y f2915xb;

    /* renamed from: xc */
    private final C1417y f2916xc;

    /* renamed from: xd */
    private final C1417y f2917xd;

    /* renamed from: xe */
    private final C1417y f2918xe;

    /* renamed from: xf */
    private final C1417y f2919xf;

    /* renamed from: xg */
    private ByteBuffer f2920xg;

    /* renamed from: xh */
    private long f2921xh;

    /* renamed from: xi */
    private long f2922xi;

    /* renamed from: xj */
    private long f2923xj;

    /* renamed from: xk */
    private long f2924xk;

    /* renamed from: xl */
    private b f2925xl;

    /* renamed from: xm */
    private boolean f2926xm;

    /* renamed from: xn */
    private int f2927xn;

    /* renamed from: xo */
    private long f2928xo;

    /* renamed from: xp */
    private boolean f2929xp;

    /* renamed from: xq */
    private long f2930xq;

    /* renamed from: xr */
    private long f2931xr;

    /* renamed from: xs */
    private long f2932xs;

    /* renamed from: xt */
    private C1410r f2933xt;

    /* renamed from: xu */
    private C1410r f2934xu;

    /* renamed from: xv */
    private boolean f2935xv;

    /* renamed from: xw */
    private boolean f2936xw;

    /* renamed from: xx */
    private int f2937xx;

    /* renamed from: xy */
    private long f2938xy;

    /* renamed from: xz */
    private long f2939xz;

    /* renamed from: bX */
    protected int m4000bX(int i2) {
        switch (i2) {
            case 131:
            case 136:
            case 155:
            case Opcodes.IF_ICMPEQ /* 159 */:
            case Opcodes.ARETURN /* 176 */:
            case Opcodes.PUTSTATIC /* 179 */:
            case Opcodes.INVOKEDYNAMIC /* 186 */:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case Opcodes.IF_ICMPNE /* 160 */:
            case Opcodes.IF_ACMPNE /* 166 */:
            case Opcodes.FRETURN /* 174 */:
            case Opcodes.INVOKESPECIAL /* 183 */:
            case Opcodes.NEW /* 187 */:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case Opcodes.IF_ICMPLT /* 161 */:
            case Opcodes.IF_ICMPGT /* 163 */:
            case Opcodes.IF_ACMPEQ /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case Opcodes.PUTFIELD /* 181 */:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    /* renamed from: bY */
    protected boolean m4001bY(int i2) {
        return i2 == 357149030 || i2 == 524531317 || i2 == 475249515 || i2 == 374648427;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public final void release() {
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", Integer.valueOf(Opcodes.GETFIELD));
        hashMap.put("htc_video_rotA-270", Integer.valueOf(VerticalSeekBar.ROTATION_ANGLE_CW_270));
        f2886wV = Collections.unmodifiableMap(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m3989ih() {
        return new InterfaceC1133h[]{new C1107d()};
    }

    public C1107d() {
        this(0);
    }

    public C1107d(int i2) {
        this(new C1104a(), i2);
    }

    C1107d(InterfaceC1106c interfaceC1106c, int i2) {
        this.f2922xi = -1L;
        this.f2923xj = C7963C.TIME_UNSET;
        this.f2924xk = C7963C.TIME_UNSET;
        this.f2887fH = C7963C.TIME_UNSET;
        this.f2930xq = -1L;
        this.f2931xr = -1L;
        this.f2932xs = C7963C.TIME_UNSET;
        this.f2891wW = interfaceC1106c;
        interfaceC1106c.mo3960a(new a());
        this.f2893wY = (i2 & 1) == 0;
        this.f2890wL = new C1109f();
        this.f2892wX = new SparseArray<>();
        this.f2888uO = new C1417y(4);
        this.f2894wZ = new C1417y(ByteBuffer.allocate(4).putInt(-1).array());
        this.f2914xa = new C1417y(4);
        this.f2895wm = new C1417y(C1414v.abK);
        this.f2896wn = new C1417y(4);
        this.f2915xb = new C1417y();
        this.f2916xc = new C1417y();
        this.f2917xd = new C1417y(8);
        this.f2918xe = new C1417y();
        this.f2919xf = new C1417y();
        this.f2899xC = new int[1];
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public final boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return new C1108e().m4023a(interfaceC1143i);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public final void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f2889vG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f2932xs = C7963C.TIME_UNSET;
        this.f2937xx = 0;
        this.f2891wW.mo3959Y();
        this.f2890wL.m4026Y();
        m3992ix();
        for (int i2 = 0; i2 < this.f2892wX.size(); i2++) {
            this.f2892wX.valueAt(i2).m4015Y();
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public final int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        this.f2936xw = false;
        boolean z = true;
        while (z && !this.f2936xw) {
            z = this.f2891wW.mo3961y(interfaceC1143i);
            if (z && m3979a(c1191u, interfaceC1143i.mo3926ie())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i2 = 0; i2 < this.f2892wX.size(); i2++) {
            b valueAt = this.f2892wX.valueAt(i2);
            valueAt.m4011iD();
            valueAt.m4017iB();
        }
        return -1;
    }

    /* renamed from: f */
    protected void m4004f(int i2, long j2, long j3) throws C0891ai {
        m3990io();
        if (i2 == 160) {
            this.f2904xH = false;
            return;
        }
        if (i2 == 174) {
            this.f2925xl = new b();
            return;
        }
        if (i2 == 187) {
            this.f2935xv = false;
            return;
        }
        if (i2 == 19899) {
            this.f2927xn = -1;
            this.f2928xo = -1L;
            return;
        }
        if (i2 == 20533) {
            m3986cc(i2).f2956xX = true;
            return;
        }
        if (i2 == 21968) {
            m3986cc(i2).f2972yi = true;
            return;
        }
        if (i2 == 408125543) {
            long j4 = this.f2922xi;
            if (j4 != -1 && j4 != j2) {
                throw C0891ai.m2645c("Multiple Segment elements not supported", null);
            }
            this.f2922xi = j2;
            this.f2921xh = j3;
            return;
        }
        if (i2 == 475249515) {
            this.f2933xt = new C1410r();
            this.f2934xu = new C1410r();
        } else if (i2 == 524531317 && !this.f2926xm) {
            if (this.f2893wY && this.f2930xq != -1) {
                this.f2929xp = true;
            } else {
                this.f2889vG.mo3929a(new InterfaceC1192v.b(this.f2887fH));
                this.f2926xm = true;
            }
        }
    }

    /* renamed from: bZ */
    protected void m4002bZ(int i2) throws C0891ai {
        m3990io();
        if (i2 == 160) {
            if (this.f2937xx != 2) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.f2898xB; i4++) {
                i3 += this.f2899xC[i4];
            }
            b bVar = this.f2892wX.get(this.f2900xD);
            bVar.m4011iD();
            for (int i5 = 0; i5 < this.f2898xB; i5++) {
                long j2 = ((bVar.f2953xU * i5) / 1000) + this.f2938xy;
                int i6 = this.f2902xF;
                if (i5 == 0 && !this.f2904xH) {
                    i6 |= 1;
                }
                int i7 = this.f2899xC[i5];
                i3 -= i7;
                m3976a(bVar, j2, i6, i7, i3);
            }
            this.f2937xx = 0;
            return;
        }
        if (i2 == 174) {
            b bVar2 = (b) C1383a.m5792N(this.f2925xl);
            if (bVar2.f2951xS == null) {
                throw C0891ai.m2645c("CodecId is missing in TrackEntry element", null);
            }
            if (m3972G(bVar2.f2951xS)) {
                bVar2.m4016a(this.f2889vG, bVar2.f2952xT);
                this.f2892wX.put(bVar2.f2952xT, bVar2);
            }
            this.f2925xl = null;
            return;
        }
        if (i2 == 19899) {
            int i8 = this.f2927xn;
            if (i8 != -1) {
                long j3 = this.f2928xo;
                if (j3 != -1) {
                    if (i8 == 475249515) {
                        this.f2930xq = j3;
                        return;
                    }
                    return;
                }
            }
            throw C0891ai.m2645c("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i2 == 25152) {
            m3984ca(i2);
            if (this.f2925xl.f2956xX) {
                if (this.f2925xl.f2958xZ == null) {
                    throw C0891ai.m2645c("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                this.f2925xl.f2942dC = new C1068e(new C1068e.a(C1253h.f4075aj, MimeTypes.VIDEO_WEBM, this.f2925xl.f2958xZ.f3743uV));
                return;
            }
            return;
        }
        if (i2 == 28032) {
            m3984ca(i2);
            if (this.f2925xl.f2956xX && this.f2925xl.f2957xY != null) {
                throw C0891ai.m2645c("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i2 == 357149030) {
            if (this.f2923xj == C7963C.TIME_UNSET) {
                this.f2923xj = 1000000L;
            }
            long j4 = this.f2924xk;
            if (j4 != C7963C.TIME_UNSET) {
                this.f2887fH = m3982ap(j4);
                return;
            }
            return;
        }
        if (i2 != 374648427) {
            if (i2 != 475249515) {
                return;
            }
            if (!this.f2926xm) {
                this.f2889vG.mo3929a(m3975a(this.f2933xt, this.f2934xu));
                this.f2926xm = true;
            }
            this.f2933xt = null;
            this.f2934xu = null;
        } else {
            if (this.f2892wX.size() == 0) {
                throw C0891ai.m2645c("No valid tracks were found", null);
            }
            this.f2889vG.mo3930ig();
        }
    }

    /* renamed from: e */
    protected void m4003e(int i2, long j2) throws C0891ai {
        if (i2 == 20529) {
            if (j2 == 0) {
                return;
            }
            throw C0891ai.m2645c("ContentEncodingOrder " + j2 + " not supported", null);
        }
        if (i2 == 20530) {
            if (j2 == 1) {
                return;
            }
            throw C0891ai.m2645c("ContentEncodingScope " + j2 + " not supported", null);
        }
        switch (i2) {
            case 131:
                m3986cc(i2).f2941bs = (int) j2;
                return;
            case 136:
                m3986cc(i2).f2963yE = j2 == 1;
                return;
            case 155:
                this.f2939xz = m3982ap(j2);
                return;
            case Opcodes.IF_ICMPEQ /* 159 */:
                m3986cc(i2).f2946dL = (int) j2;
                return;
            case Opcodes.ARETURN /* 176 */:
                m3986cc(i2).f2943dE = (int) j2;
                return;
            case Opcodes.PUTSTATIC /* 179 */:
                m3985cb(i2);
                this.f2933xt.m6005bo(m3982ap(j2));
                return;
            case Opcodes.INVOKEDYNAMIC /* 186 */:
                m3986cc(i2).height = (int) j2;
                return;
            case 215:
                m3986cc(i2).f2952xT = (int) j2;
                return;
            case 231:
                this.f2932xs = m3982ap(j2);
                return;
            case 238:
                this.f2903xG = (int) j2;
                return;
            case 241:
                if (this.f2935xv) {
                    return;
                }
                m3985cb(i2);
                this.f2934xu.m6005bo(j2);
                this.f2935xv = true;
                return;
            case 251:
                this.f2904xH = true;
                return;
            case 16871:
                m3986cc(i2).f2955xW = (int) j2;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                throw C0891ai.m2645c("ContentCompAlgo " + j2 + " not supported", null);
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    throw C0891ai.m2645c("DocTypeReadVersion " + j2 + " not supported", null);
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                throw C0891ai.m2645c("EBMLReadVersion " + j2 + " not supported", null);
            case 18401:
                if (j2 == 5) {
                    return;
                }
                throw C0891ai.m2645c("ContentEncAlgo " + j2 + " not supported", null);
            case 18408:
                if (j2 == 1) {
                    return;
                }
                throw C0891ai.m2645c("AESSettingsCipherMode " + j2 + " not supported", null);
            case 21420:
                this.f2928xo = j2 + this.f2922xi;
                return;
            case 21432:
                int i3 = (int) j2;
                m3984ca(i2);
                if (i3 == 0) {
                    this.f2925xl.f2945dJ = 0;
                    return;
                }
                if (i3 == 1) {
                    this.f2925xl.f2945dJ = 2;
                    return;
                } else if (i3 == 3) {
                    this.f2925xl.f2945dJ = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.f2925xl.f2945dJ = 3;
                    return;
                }
            case 21680:
                m3986cc(i2).f2965yb = (int) j2;
                return;
            case 21682:
                m3986cc(i2).f2967yd = (int) j2;
                return;
            case 21690:
                m3986cc(i2).f2966yc = (int) j2;
                return;
            case 21930:
                m3986cc(i2).f2962yD = j2 == 1;
                return;
            case 21998:
                m3986cc(i2).f2954xV = (int) j2;
                return;
            case 22186:
                m3986cc(i2).f2959yA = j2;
                return;
            case 22203:
                m3986cc(i2).f2960yB = j2;
                return;
            case 25188:
                m3986cc(i2).f2989yz = (int) j2;
                return;
            case 30321:
                m3984ca(i2);
                int i4 = (int) j2;
                if (i4 == 0) {
                    this.f2925xl.f2968ye = 0;
                    return;
                }
                if (i4 == 1) {
                    this.f2925xl.f2968ye = 1;
                    return;
                } else if (i4 == 2) {
                    this.f2925xl.f2968ye = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.f2925xl.f2968ye = 3;
                    return;
                }
            case 2352003:
                m3986cc(i2).f2953xU = (int) j2;
                return;
            case 2807729:
                this.f2923xj = j2;
                return;
            default:
                switch (i2) {
                    case 21945:
                        m3984ca(i2);
                        int i5 = (int) j2;
                        if (i5 == 1) {
                            this.f2925xl.f2975yl = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.f2925xl.f2975yl = 1;
                            return;
                        }
                    case 21946:
                        m3984ca(i2);
                        int m6164fO = C1430b.m6164fO((int) j2);
                        if (m6164fO != -1) {
                            this.f2925xl.f2974yk = m6164fO;
                            return;
                        }
                        return;
                    case 21947:
                        m3984ca(i2);
                        this.f2925xl.f2972yi = true;
                        int m6163fN = C1430b.m6163fN((int) j2);
                        if (m6163fN != -1) {
                            this.f2925xl.f2973yj = m6163fN;
                            return;
                        }
                        return;
                    case 21948:
                        m3986cc(i2).f2976ym = (int) j2;
                        return;
                    case 21949:
                        m3986cc(i2).f2977yn = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    /* renamed from: b */
    protected void m3998b(int i2, double d2) throws C0891ai {
        if (i2 == 181) {
            m3986cc(i2).f2947dM = (int) d2;
        }
        if (i2 == 17545) {
            this.f2924xk = (long) d2;
            return;
        }
        switch (i2) {
            case 21969:
                m3986cc(i2).f2978yo = (float) d2;
                break;
            case 21970:
                m3986cc(i2).f2979yp = (float) d2;
                break;
            case 21971:
                m3986cc(i2).f2980yq = (float) d2;
                break;
            case 21972:
                m3986cc(i2).f2981yr = (float) d2;
                break;
            case 21973:
                m3986cc(i2).f2982ys = (float) d2;
                break;
            case 21974:
                m3986cc(i2).f2983yt = (float) d2;
                break;
            case 21975:
                m3986cc(i2).f2984yu = (float) d2;
                break;
            case 21976:
                m3986cc(i2).f2985yv = (float) d2;
                break;
            case 21977:
                m3986cc(i2).f2986yw = (float) d2;
                break;
            case 21978:
                m3986cc(i2).f2987yx = (float) d2;
                break;
            default:
                switch (i2) {
                    case 30323:
                        m3986cc(i2).f2969yf = (float) d2;
                        break;
                    case 30324:
                        m3986cc(i2).f2970yg = (float) d2;
                        break;
                    case 30325:
                        m3986cc(i2).f2971yh = (float) d2;
                        break;
                }
        }
    }

    /* renamed from: b */
    protected void m3999b(int i2, String str) throws C0891ai {
        if (i2 == 134) {
            m3986cc(i2).f2951xS = str;
            return;
        }
        if (i2 != 17026) {
            if (i2 == 21358) {
                m3986cc(i2).name = str;
                return;
            } else {
                if (i2 != 2274716) {
                    return;
                }
                m3986cc(i2).f2948dq = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw C0891ai.m2645c("DocType " + str + " not supported", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0240, code lost:
    
        throw com.applovin.exoplayer2.C0891ai.m2645c("EBML lacing sample size out of range.", null);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void m3995a(int r23, int r24, com.applovin.exoplayer2.p028e.InterfaceC1143i r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p033e.C1107d.m3995a(int, int, com.applovin.exoplayer2.e.i):void");
    }

    /* renamed from: a */
    protected void m3997a(b bVar, InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        if (bVar.f2955xW == 1685485123 || bVar.f2955xW == 1685480259) {
            bVar.f2988yy = new byte[i2];
            interfaceC1143i.mo3944a(bVar.f2988yy, 0, i2);
        } else {
            interfaceC1143i.mo3949bH(i2);
        }
    }

    /* renamed from: a */
    protected void m3996a(b bVar, int i2, InterfaceC1143i interfaceC1143i, int i3) throws IOException {
        if (i2 == 4 && "V_VP9".equals(bVar.f2951xS)) {
            this.f2919xf.m6069U(i3);
            interfaceC1143i.mo3944a(this.f2919xf.m6079hO(), 0, i3);
        } else {
            interfaceC1143i.mo3949bH(i3);
        }
    }

    /* renamed from: ca */
    private void m3984ca(int i2) throws C0891ai {
        if (this.f2925xl != null) {
            return;
        }
        throw C0891ai.m2645c("Element " + i2 + " must be in a TrackEntry", null);
    }

    /* renamed from: cb */
    private void m3985cb(int i2) throws C0891ai {
        if (this.f2933xt == null || this.f2934xu == null) {
            throw C0891ai.m2645c("Element " + i2 + " must be in a Cues", null);
        }
    }

    /* renamed from: cc */
    private b m3986cc(int i2) throws C0891ai {
        m3984ca(i2);
        return this.f2925xl;
    }

    /* renamed from: a */
    private void m3976a(b bVar, long j2, int i2, int i3, int i4) {
        if (bVar.f2961yC != null) {
            bVar.f2961yC.m4020b(bVar, j2, i2, i3, i4);
        } else {
            if ("S_TEXT/UTF8".equals(bVar.f2951xS) || "S_TEXT/ASS".equals(bVar.f2951xS)) {
                if (this.f2898xB > 1) {
                    C1409q.m6001h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else if (this.f2939xz == C7963C.TIME_UNSET) {
                    C1409q.m6001h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    m3978a(bVar.f2951xS, this.f2939xz, this.f2916xc.m6079hO());
                    int m6080il = this.f2916xc.m6080il();
                    while (true) {
                        if (m6080il >= this.f2916xc.m6094pk()) {
                            break;
                        }
                        if (this.f2916xc.m6079hO()[m6080il] == 0) {
                            this.f2916xc.m6074fA(m6080il);
                            break;
                        }
                        m6080il++;
                    }
                    InterfaceC1194x interfaceC1194x = bVar.f2949wl;
                    C1417y c1417y = this.f2916xc;
                    interfaceC1194x.mo4060c(c1417y, c1417y.m6094pk());
                    i3 += this.f2916xc.m6094pk();
                }
            }
            if ((268435456 & i2) != 0) {
                if (this.f2898xB > 1) {
                    i2 &= -268435457;
                } else {
                    int m6094pk = this.f2919xf.m6094pk();
                    bVar.f2949wl.mo4059a(this.f2919xf, m6094pk, 2);
                    i3 += m6094pk;
                }
            }
            bVar.f2949wl.mo4058a(j2, i2, i3, i4, bVar.f2958xZ);
        }
        this.f2936xw = true;
    }

    /* renamed from: h */
    private void m3987h(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        if (this.f2888uO.m6094pk() >= i2) {
            return;
        }
        if (this.f2888uO.m6095pl() < i2) {
            C1417y c1417y = this.f2888uO;
            c1417y.m6072bj(Math.max(c1417y.m6095pl() * 2, i2));
        }
        interfaceC1143i.mo3944a(this.f2888uO.m6079hO(), this.f2888uO.m6094pk(), i2 - this.f2888uO.m6094pk());
        this.f2888uO.m6074fA(i2);
    }

    /* renamed from: a */
    private int m3973a(InterfaceC1143i interfaceC1143i, b bVar, int i2) throws IOException {
        int i3;
        if ("S_TEXT/UTF8".equals(bVar.f2951xS)) {
            m3977a(interfaceC1143i, f2882wR, i2);
            return m3991iw();
        }
        if ("S_TEXT/ASS".equals(bVar.f2951xS)) {
            m3977a(interfaceC1143i, f2884wT, i2);
            return m3991iw();
        }
        InterfaceC1194x interfaceC1194x = bVar.f2949wl;
        if (!this.f2908xL) {
            if (bVar.f2956xX) {
                this.f2902xF &= -1073741825;
                if (!this.f2909xM) {
                    interfaceC1143i.mo3944a(this.f2888uO.m6079hO(), 0, 1);
                    this.f2905xI++;
                    if ((this.f2888uO.m6079hO()[0] & 128) == 128) {
                        throw C0891ai.m2645c("Extension bit is set in signal byte", null);
                    }
                    this.f2912xP = this.f2888uO.m6079hO()[0];
                    this.f2909xM = true;
                }
                byte b2 = this.f2912xP;
                if ((b2 & 1) == 1) {
                    boolean z = (b2 & 2) == 2;
                    this.f2902xF |= 1073741824;
                    if (!this.f2913xQ) {
                        interfaceC1143i.mo3944a(this.f2917xd.m6079hO(), 0, 8);
                        this.f2905xI += 8;
                        this.f2913xQ = true;
                        this.f2888uO.m6079hO()[0] = (byte) ((z ? 128 : 0) | 8);
                        this.f2888uO.m6077fx(0);
                        interfaceC1194x.mo4059a(this.f2888uO, 1, 1);
                        this.f2906xJ++;
                        this.f2917xd.m6077fx(0);
                        interfaceC1194x.mo4059a(this.f2917xd, 8, 1);
                        this.f2906xJ += 8;
                    }
                    if (z) {
                        if (!this.f2910xN) {
                            interfaceC1143i.mo3944a(this.f2888uO.m6079hO(), 0, 1);
                            this.f2905xI++;
                            this.f2888uO.m6077fx(0);
                            this.f2911xO = this.f2888uO.m6098po();
                            this.f2910xN = true;
                        }
                        int i4 = this.f2911xO * 4;
                        this.f2888uO.m6069U(i4);
                        interfaceC1143i.mo3944a(this.f2888uO.m6079hO(), 0, i4);
                        this.f2905xI += i4;
                        short s2 = (short) ((this.f2911xO / 2) + 1);
                        int i5 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f2920xg;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.f2920xg = ByteBuffer.allocate(i5);
                        }
                        this.f2920xg.position(0);
                        this.f2920xg.putShort(s2);
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            i3 = this.f2911xO;
                            if (i6 >= i3) {
                                break;
                            }
                            int m6085pD = this.f2888uO.m6085pD();
                            if (i6 % 2 == 0) {
                                this.f2920xg.putShort((short) (m6085pD - i7));
                            } else {
                                this.f2920xg.putInt(m6085pD - i7);
                            }
                            i6++;
                            i7 = m6085pD;
                        }
                        int i8 = (i2 - this.f2905xI) - i7;
                        if (i3 % 2 == 1) {
                            this.f2920xg.putInt(i8);
                        } else {
                            this.f2920xg.putShort((short) i8);
                            this.f2920xg.putInt(0);
                        }
                        this.f2918xe.m6081l(this.f2920xg.array(), i5);
                        interfaceC1194x.mo4059a(this.f2918xe, i5, 1);
                        this.f2906xJ += i5;
                    }
                }
            } else if (bVar.f2957xY != null) {
                this.f2915xb.m6081l(bVar.f2957xY, bVar.f2957xY.length);
            }
            if (bVar.f2954xV > 0) {
                this.f2902xF |= 268435456;
                this.f2919xf.m6069U(0);
                this.f2888uO.m6069U(4);
                this.f2888uO.m6079hO()[0] = (byte) ((i2 >> 24) & 255);
                this.f2888uO.m6079hO()[1] = (byte) ((i2 >> 16) & 255);
                this.f2888uO.m6079hO()[2] = (byte) ((i2 >> 8) & 255);
                this.f2888uO.m6079hO()[3] = (byte) (i2 & 255);
                interfaceC1194x.mo4059a(this.f2888uO, 4, 2);
                this.f2906xJ += 4;
            }
            this.f2908xL = true;
        }
        int m6094pk = i2 + this.f2915xb.m6094pk();
        if ("V_MPEG4/ISO/AVC".equals(bVar.f2951xS) || "V_MPEGH/ISO/HEVC".equals(bVar.f2951xS)) {
            byte[] m6079hO = this.f2896wn.m6079hO();
            m6079hO[0] = 0;
            m6079hO[1] = 0;
            m6079hO[2] = 0;
            int i9 = bVar.f2950wo;
            int i10 = 4 - bVar.f2950wo;
            while (this.f2905xI < m6094pk) {
                int i11 = this.f2907xK;
                if (i11 == 0) {
                    m3983c(interfaceC1143i, m6079hO, i10, i9);
                    this.f2905xI += i9;
                    this.f2896wn.m6077fx(0);
                    this.f2907xK = this.f2896wn.m6085pD();
                    this.f2895wm.m6077fx(0);
                    interfaceC1194x.mo4060c(this.f2895wm, 4);
                    this.f2906xJ += 4;
                } else {
                    int m3974a = m3974a(interfaceC1143i, interfaceC1194x, i11);
                    this.f2905xI += m3974a;
                    this.f2906xJ += m3974a;
                    this.f2907xK -= m3974a;
                }
            }
        } else {
            if (bVar.f2961yC != null) {
                C1383a.checkState(this.f2915xb.m6094pk() == 0);
                bVar.f2961yC.m4018A(interfaceC1143i);
            }
            while (true) {
                int i12 = this.f2905xI;
                if (i12 >= m6094pk) {
                    break;
                }
                int m3974a2 = m3974a(interfaceC1143i, interfaceC1194x, m6094pk - i12);
                this.f2905xI += m3974a2;
                this.f2906xJ += m3974a2;
            }
        }
        if ("A_VORBIS".equals(bVar.f2951xS)) {
            this.f2894wZ.m6077fx(0);
            interfaceC1194x.mo4060c(this.f2894wZ, 4);
            this.f2906xJ += 4;
        }
        return m3991iw();
    }

    /* renamed from: iw */
    private int m3991iw() {
        int i2 = this.f2906xJ;
        m3992ix();
        return i2;
    }

    /* renamed from: ix */
    private void m3992ix() {
        this.f2905xI = 0;
        this.f2906xJ = 0;
        this.f2907xK = 0;
        this.f2908xL = false;
        this.f2909xM = false;
        this.f2910xN = false;
        this.f2911xO = 0;
        this.f2912xP = (byte) 0;
        this.f2913xQ = false;
        this.f2915xb.m6069U(0);
    }

    /* renamed from: a */
    private void m3977a(InterfaceC1143i interfaceC1143i, byte[] bArr, int i2) throws IOException {
        int length = bArr.length + i2;
        if (this.f2916xc.m6095pl() < length) {
            this.f2916xc.m6068I(Arrays.copyOf(bArr, length + i2));
        } else {
            System.arraycopy(bArr, 0, this.f2916xc.m6079hO(), 0, bArr.length);
        }
        interfaceC1143i.mo3944a(this.f2916xc.m6079hO(), bArr.length, i2);
        this.f2916xc.m6077fx(0);
        this.f2916xc.m6074fA(length);
    }

    /* renamed from: a */
    private static void m3978a(String str, long j2, byte[] bArr) {
        byte[] m3980a;
        int i2;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            m3980a = m3980a(j2, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
            i2 = 21;
        } else if (str.equals("S_TEXT/UTF8")) {
            m3980a = m3980a(j2, "%02d:%02d:%02d,%03d", 1000L);
            i2 = 19;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(m3980a, 0, bArr, i2, m3980a.length);
    }

    /* renamed from: a */
    private static byte[] m3980a(long j2, String str, long j3) {
        C1383a.checkArgument(j2 != C7963C.TIME_UNSET);
        int i2 = (int) (j2 / 3600000000L);
        long j4 = j2 - ((i2 * 3600) * 1000000);
        int i3 = (int) (j4 / 60000000);
        long j5 = j4 - ((i3 * 60) * 1000000);
        int i4 = (int) (j5 / 1000000);
        return C1392ai.m5887bk(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j5 - (i4 * 1000000)) / j3))));
    }

    /* renamed from: c */
    private void m3983c(InterfaceC1143i interfaceC1143i, byte[] bArr, int i2, int i3) throws IOException {
        int min = Math.min(i3, this.f2915xb.m6093pj());
        interfaceC1143i.mo3944a(bArr, i2 + min, i3 - min);
        if (min > 0) {
            this.f2915xb.m6110r(bArr, i2, min);
        }
    }

    /* renamed from: a */
    private int m3974a(InterfaceC1143i interfaceC1143i, InterfaceC1194x interfaceC1194x, int i2) throws IOException {
        int m6093pj = this.f2915xb.m6093pj();
        if (m6093pj > 0) {
            int min = Math.min(i2, m6093pj);
            interfaceC1194x.mo4060c(this.f2915xb, min);
            return min;
        }
        return interfaceC1194x.mo4056a((InterfaceC1362g) interfaceC1143i, i2, false);
    }

    /* renamed from: a */
    private InterfaceC1192v m3975a(C1410r c1410r, C1410r c1410r2) {
        int i2;
        if (this.f2922xi == -1 || this.f2887fH == C7963C.TIME_UNSET || c1410r == null || c1410r.size() == 0 || c1410r2 == null || c1410r2.size() != c1410r.size()) {
            return new InterfaceC1192v.b(this.f2887fH);
        }
        int size = c1410r.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            jArr3[i4] = c1410r.m6006fu(i4);
            jArr[i4] = this.f2922xi + c1410r2.m6006fu(i4);
        }
        while (true) {
            i2 = size - 1;
            if (i3 >= i2) {
                break;
            }
            int i5 = i3 + 1;
            iArr[i3] = (int) (jArr[i5] - jArr[i3]);
            jArr2[i3] = jArr3[i5] - jArr3[i3];
            i3 = i5;
        }
        iArr[i2] = (int) ((this.f2922xi + this.f2921xh) - jArr[i2]);
        long j2 = this.f2887fH - jArr3[i2];
        jArr2[i2] = j2;
        if (j2 <= 0) {
            C1409q.m6001h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j2);
            iArr = Arrays.copyOf(iArr, i2);
            jArr = Arrays.copyOf(jArr, i2);
            jArr2 = Arrays.copyOf(jArr2, i2);
            jArr3 = Arrays.copyOf(jArr3, i2);
        }
        return new C1091c(iArr, jArr, jArr2, jArr3);
    }

    /* renamed from: a */
    private boolean m3979a(C1191u c1191u, long j2) {
        if (this.f2929xp) {
            this.f2931xr = j2;
            c1191u.f3732uc = this.f2930xq;
            this.f2929xp = false;
            return true;
        }
        if (this.f2926xm) {
            long j3 = this.f2931xr;
            if (j3 != -1) {
                c1191u.f3732uc = j3;
                this.f2931xr = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: ap */
    private long m3982ap(long j2) throws C0891ai {
        long j3 = this.f2923xj;
        if (j3 == C7963C.TIME_UNSET) {
            throw C0891ai.m2645c("Can't scale timecode prior to timecodeScale being set.", null);
        }
        return C1392ai.m5898e(j2, j3, 1000L);
    }

    /* renamed from: G */
    private static boolean m3972G(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    private static int[] m3981a(int[] iArr, int i2) {
        if (iArr == null) {
            return new int[i2];
        }
        return iArr.length >= i2 ? iArr : new int[Math.max(iArr.length * 2, i2)];
    }

    /* renamed from: io */
    private void m3990io() {
        C1383a.m5792N(this.f2889vG);
    }

    /* renamed from: com.applovin.exoplayer2.e.e.d$a */
    private final class a implements InterfaceC1105b {
        private a() {
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: bX */
        public int mo3967bX(int i2) {
            return C1107d.this.m4000bX(i2);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: bY */
        public boolean mo3968bY(int i2) {
            return C1107d.this.m4001bY(i2);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: f */
        public void mo3971f(int i2, long j2, long j3) throws C0891ai {
            C1107d.this.m4004f(i2, j2, j3);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: bZ */
        public void mo3969bZ(int i2) throws C0891ai {
            C1107d.this.m4002bZ(i2);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: e */
        public void mo3970e(int i2, long j2) throws C0891ai {
            C1107d.this.m4003e(i2, j2);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: b */
        public void mo3965b(int i2, double d2) throws C0891ai {
            C1107d.this.m3998b(i2, d2);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: b */
        public void mo3966b(int i2, String str) throws C0891ai {
            C1107d.this.m3999b(i2, str);
        }

        @Override // com.applovin.exoplayer2.p028e.p033e.InterfaceC1105b
        /* renamed from: a */
        public void mo3964a(int i2, int i3, InterfaceC1143i interfaceC1143i) throws IOException {
            C1107d.this.m3995a(i2, i3, interfaceC1143i);
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.e.d$c */
    private static final class c {

        /* renamed from: yF */
        private final byte[] f2990yF = new byte[10];

        /* renamed from: yG */
        private boolean f2991yG;

        /* renamed from: yH */
        private int f2992yH;

        /* renamed from: yI */
        private long f2993yI;

        /* renamed from: yJ */
        private int f2994yJ;

        /* renamed from: yK */
        private int f2995yK;

        /* renamed from: yL */
        private int f2996yL;

        /* renamed from: Y */
        public void m4019Y() {
            this.f2991yG = false;
            this.f2992yH = 0;
        }

        /* renamed from: A */
        public void m4018A(InterfaceC1143i interfaceC1143i) throws IOException {
            if (this.f2991yG) {
                return;
            }
            interfaceC1143i.mo3951c(this.f2990yF, 0, 10);
            interfaceC1143i.mo3953ic();
            if (C0911b.m2900d(this.f2990yF) == 0) {
                return;
            }
            this.f2991yG = true;
        }

        /* renamed from: b */
        public void m4020b(b bVar, long j2, int i2, int i3, int i4) {
            if (this.f2991yG) {
                int i5 = this.f2992yH;
                int i6 = i5 + 1;
                this.f2992yH = i6;
                if (i5 == 0) {
                    this.f2993yI = j2;
                    this.f2994yJ = i2;
                    this.f2995yK = 0;
                }
                this.f2995yK += i3;
                this.f2996yL = i4;
                if (i6 >= 16) {
                    m4021c(bVar);
                }
            }
        }

        /* renamed from: c */
        public void m4021c(b bVar) {
            if (this.f2992yH > 0) {
                bVar.f2949wl.mo4058a(this.f2993yI, this.f2994yJ, this.f2995yK, this.f2996yL, bVar.f2958xZ);
                this.f2992yH = 0;
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.e.d$b */
    private static final class b {

        /* renamed from: bs */
        public int f2941bs;

        /* renamed from: dC */
        public C1068e f2942dC;

        /* renamed from: dE */
        public int f2943dE;

        /* renamed from: dI */
        public byte[] f2944dI;

        /* renamed from: dJ */
        public int f2945dJ;

        /* renamed from: dL */
        public int f2946dL;

        /* renamed from: dM */
        public int f2947dM;

        /* renamed from: dq */
        private String f2948dq;
        public int height;
        public String name;

        /* renamed from: wl */
        public InterfaceC1194x f2949wl;

        /* renamed from: wo */
        public int f2950wo;

        /* renamed from: xS */
        public String f2951xS;

        /* renamed from: xT */
        public int f2952xT;

        /* renamed from: xU */
        public int f2953xU;

        /* renamed from: xV */
        public int f2954xV;

        /* renamed from: xW */
        private int f2955xW;

        /* renamed from: xX */
        public boolean f2956xX;

        /* renamed from: xY */
        public byte[] f2957xY;

        /* renamed from: xZ */
        public InterfaceC1194x.a f2958xZ;

        /* renamed from: yA */
        public long f2959yA;

        /* renamed from: yB */
        public long f2960yB;

        /* renamed from: yC */
        public c f2961yC;

        /* renamed from: yD */
        public boolean f2962yD;

        /* renamed from: yE */
        public boolean f2963yE;

        /* renamed from: ya */
        public byte[] f2964ya;

        /* renamed from: yb */
        public int f2965yb;

        /* renamed from: yc */
        public int f2966yc;

        /* renamed from: yd */
        public int f2967yd;

        /* renamed from: ye */
        public int f2968ye;

        /* renamed from: yf */
        public float f2969yf;

        /* renamed from: yg */
        public float f2970yg;

        /* renamed from: yh */
        public float f2971yh;

        /* renamed from: yi */
        public boolean f2972yi;

        /* renamed from: yj */
        public int f2973yj;

        /* renamed from: yk */
        public int f2974yk;

        /* renamed from: yl */
        public int f2975yl;

        /* renamed from: ym */
        public int f2976ym;

        /* renamed from: yn */
        public int f2977yn;

        /* renamed from: yo */
        public float f2978yo;

        /* renamed from: yp */
        public float f2979yp;

        /* renamed from: yq */
        public float f2980yq;

        /* renamed from: yr */
        public float f2981yr;

        /* renamed from: ys */
        public float f2982ys;

        /* renamed from: yt */
        public float f2983yt;

        /* renamed from: yu */
        public float f2984yu;

        /* renamed from: yv */
        public float f2985yv;

        /* renamed from: yw */
        public float f2986yw;

        /* renamed from: yx */
        public float f2987yx;

        /* renamed from: yy */
        public byte[] f2988yy;

        /* renamed from: yz */
        public int f2989yz;

        private b() {
            this.f2943dE = -1;
            this.height = -1;
            this.f2965yb = -1;
            this.f2966yc = -1;
            this.f2967yd = 0;
            this.f2968ye = -1;
            this.f2969yf = 0.0f;
            this.f2970yg = 0.0f;
            this.f2971yh = 0.0f;
            this.f2944dI = null;
            this.f2945dJ = -1;
            this.f2972yi = false;
            this.f2973yj = -1;
            this.f2974yk = -1;
            this.f2975yl = -1;
            this.f2976ym = 1000;
            this.f2977yn = 200;
            this.f2978yo = -1.0f;
            this.f2979yp = -1.0f;
            this.f2980yq = -1.0f;
            this.f2981yr = -1.0f;
            this.f2982ys = -1.0f;
            this.f2983yt = -1.0f;
            this.f2984yu = -1.0f;
            this.f2985yv = -1.0f;
            this.f2986yw = -1.0f;
            this.f2987yx = -1.0f;
            this.f2946dL = 1;
            this.f2989yz = -1;
            this.f2947dM = 8000;
            this.f2959yA = 0L;
            this.f2960yB = 0L;
            this.f2963yE = true;
            this.f2948dq = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:13:0x03df  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x03f7  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0406  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x051c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0418  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x03f9  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m4016a(com.applovin.exoplayer2.p028e.InterfaceC1176j r20, int r21) throws com.applovin.exoplayer2.C0891ai {
            /*
                Method dump skipped, instructions count: 1580
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p033e.C1107d.b.m4016a(com.applovin.exoplayer2.e.j, int):void");
        }

        /* renamed from: iB */
        public void m4017iB() {
            c cVar = this.f2961yC;
            if (cVar != null) {
                cVar.m4021c(this);
            }
        }

        /* renamed from: Y */
        public void m4015Y() {
            c cVar = this.f2961yC;
            if (cVar != null) {
                cVar.m4019Y();
            }
        }

        /* renamed from: iC */
        private byte[] m4010iC() {
            if (this.f2978yo == -1.0f || this.f2979yp == -1.0f || this.f2980yq == -1.0f || this.f2981yr == -1.0f || this.f2982ys == -1.0f || this.f2983yt == -1.0f || this.f2984yu == -1.0f || this.f2985yv == -1.0f || this.f2986yw == -1.0f || this.f2987yx == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.put((byte) 0);
            order.putShort((short) ((this.f2978yo * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2979yp * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2980yq * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2981yr * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2982ys * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2983yt * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2984yu * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f2985yv * 50000.0f) + 0.5f));
            order.putShort((short) (this.f2986yw + 0.5f));
            order.putShort((short) (this.f2987yx + 0.5f));
            order.putShort((short) this.f2976ym);
            order.putShort((short) this.f2977yn);
            return bArr;
        }

        /* renamed from: n */
        private static Pair<String, List<byte[]>> m4012n(C1417y c1417y) throws C0891ai {
            try {
                c1417y.m6078fz(16);
                long m6106pw = c1417y.m6106pw();
                if (m6106pw == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (m6106pw == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (m6106pw == 826496599) {
                    byte[] m6079hO = c1417y.m6079hO();
                    for (int m6080il = c1417y.m6080il() + 20; m6080il < m6079hO.length - 4; m6080il++) {
                        if (m6079hO[m6080il] == 0 && m6079hO[m6080il + 1] == 0 && m6079hO[m6080il + 2] == 1 && m6079hO[m6080il + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(m6079hO, m6080il, m6079hO.length)));
                        }
                    }
                    throw C0891ai.m2645c("Failed to find FourCC VC1 initialization data", null);
                }
                C1409q.m6001h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C0891ai.m2645c("Error parsing FourCC private data", null);
            }
        }

        /* renamed from: v */
        private static List<byte[]> m4014v(byte[] bArr) throws C0891ai {
            int i2;
            int i3;
            try {
                if (bArr[0] != 2) {
                    throw C0891ai.m2645c("Error parsing vorbis codec private", null);
                }
                int i4 = 1;
                int i5 = 0;
                while (true) {
                    i2 = bArr[i4];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i5 += 255;
                    i4++;
                }
                int i6 = i4 + 1;
                int i7 = i5 + (i2 & 255);
                int i8 = 0;
                while (true) {
                    i3 = bArr[i6];
                    if ((i3 & 255) != 255) {
                        break;
                    }
                    i8 += 255;
                    i6++;
                }
                int i9 = i6 + 1;
                int i10 = i8 + (i3 & 255);
                if (bArr[i9] != 1) {
                    throw C0891ai.m2645c("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArr, i9, bArr2, 0, i7);
                int i11 = i9 + i7;
                if (bArr[i11] != 3) {
                    throw C0891ai.m2645c("Error parsing vorbis codec private", null);
                }
                int i12 = i11 + i10;
                if (bArr[i12] != 5) {
                    throw C0891ai.m2645c("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i12];
                System.arraycopy(bArr, i12, bArr3, 0, bArr.length - i12);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C0891ai.m2645c("Error parsing vorbis codec private", null);
            }
        }

        /* renamed from: o */
        private static boolean m4013o(C1417y c1417y) throws C0891ai {
            try {
                int m6100pq = c1417y.m6100pq();
                if (m6100pq == 1) {
                    return true;
                }
                if (m6100pq != 65534) {
                    return false;
                }
                c1417y.m6077fx(24);
                if (c1417y.m6109pz() == C1107d.f2885wU.getMostSignificantBits()) {
                    if (c1417y.m6109pz() == C1107d.f2885wU.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C0891ai.m2645c("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: iD */
        public void m4011iD() {
            C1383a.checkNotNull(this.f2949wl);
        }

        /* renamed from: H */
        private byte[] m4005H(String str) throws C0891ai {
            byte[] bArr = this.f2964ya;
            if (bArr != null) {
                return bArr;
            }
            throw C0891ai.m2645c("Missing CodecPrivate for codec " + str, null);
        }
    }
}
