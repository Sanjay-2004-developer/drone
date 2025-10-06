package com.applovin.exoplayer2.e.e;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.r;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.C;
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

/* loaded from: classes.dex */
public class d implements h {
    public static final l vq = new l() { // from class: com.applovin.exoplayer2.e.e.d$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.e.l
        public /* synthetic */ h[] a(Uri uri, Map map) {
            h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.e.l
        public final h[] createExtractors() {
            h[] ih;
            ih = d.ih();
            return ih;
        }
    };
    private static final byte[] wR = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] wS = ai.bk("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] wT = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final UUID wU = new UUID(72057594037932032L, -9223371306706625679L);
    private static final Map<String, Integer> wV;
    private long fH;
    private final y uO;
    private j vG;
    private final f wL;
    private final com.applovin.exoplayer2.e.e.c wW;
    private final SparseArray<b> wX;
    private final boolean wY;
    private final y wZ;
    private final y wm;
    private final y wn;
    private int xA;
    private int xB;
    private int[] xC;
    private int xD;
    private int xE;
    private int xF;
    private int xG;
    private boolean xH;
    private int xI;
    private int xJ;
    private int xK;
    private boolean xL;
    private boolean xM;
    private boolean xN;
    private int xO;
    private byte xP;
    private boolean xQ;
    private final y xa;
    private final y xb;
    private final y xc;
    private final y xd;
    private final y xe;
    private final y xf;
    private ByteBuffer xg;
    private long xh;
    private long xi;
    private long xj;
    private long xk;
    private b xl;
    private boolean xm;
    private int xn;
    private long xo;
    private boolean xp;
    private long xq;
    private long xr;
    private long xs;
    private r xt;
    private r xu;
    private boolean xv;
    private boolean xw;
    private int xx;
    private long xy;
    private long xz;

    protected int bX(int i2) {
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

    protected boolean bY(int i2) {
        return i2 == 357149030 || i2 == 524531317 || i2 == 475249515 || i2 == 374648427;
    }

    @Override // com.applovin.exoplayer2.e.h
    public final void release() {
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", Integer.valueOf(Opcodes.GETFIELD));
        hashMap.put("htc_video_rotA-270", Integer.valueOf(VerticalSeekBar.ROTATION_ANGLE_CW_270));
        wV = Collections.unmodifiableMap(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] ih() {
        return new h[]{new d()};
    }

    public d() {
        this(0);
    }

    public d(int i2) {
        this(new com.applovin.exoplayer2.e.e.a(), i2);
    }

    d(com.applovin.exoplayer2.e.e.c cVar, int i2) {
        this.xi = -1L;
        this.xj = C.TIME_UNSET;
        this.xk = C.TIME_UNSET;
        this.fH = C.TIME_UNSET;
        this.xq = -1L;
        this.xr = -1L;
        this.xs = C.TIME_UNSET;
        this.wW = cVar;
        cVar.a(new a());
        this.wY = (i2 & 1) == 0;
        this.wL = new f();
        this.wX = new SparseArray<>();
        this.uO = new y(4);
        this.wZ = new y(ByteBuffer.allocate(4).putInt(-1).array());
        this.xa = new y(4);
        this.wm = new y(v.abK);
        this.wn = new y(4);
        this.xb = new y();
        this.xc = new y();
        this.xd = new y(8);
        this.xe = new y();
        this.xf = new y();
        this.xC = new int[1];
    }

    @Override // com.applovin.exoplayer2.e.h
    public final boolean a(i iVar) throws IOException {
        return new e().a(iVar);
    }

    @Override // com.applovin.exoplayer2.e.h
    public final void a(j jVar) {
        this.vG = jVar;
    }

    @Override // com.applovin.exoplayer2.e.h
    public void o(long j2, long j3) {
        this.xs = C.TIME_UNSET;
        this.xx = 0;
        this.wW.Y();
        this.wL.Y();
        ix();
        for (int i2 = 0; i2 < this.wX.size(); i2++) {
            this.wX.valueAt(i2).Y();
        }
    }

    @Override // com.applovin.exoplayer2.e.h
    public final int b(i iVar, u uVar) throws IOException {
        this.xw = false;
        boolean z = true;
        while (z && !this.xw) {
            z = this.wW.y(iVar);
            if (z && a(uVar, iVar.ie())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i2 = 0; i2 < this.wX.size(); i2++) {
            b valueAt = this.wX.valueAt(i2);
            valueAt.iD();
            valueAt.iB();
        }
        return -1;
    }

    protected void f(int i2, long j2, long j3) throws com.applovin.exoplayer2.ai {
        io();
        if (i2 == 160) {
            this.xH = false;
            return;
        }
        if (i2 == 174) {
            this.xl = new b();
            return;
        }
        if (i2 == 187) {
            this.xv = false;
            return;
        }
        if (i2 == 19899) {
            this.xn = -1;
            this.xo = -1L;
            return;
        }
        if (i2 == 20533) {
            cc(i2).xX = true;
            return;
        }
        if (i2 == 21968) {
            cc(i2).yi = true;
            return;
        }
        if (i2 == 408125543) {
            long j4 = this.xi;
            if (j4 != -1 && j4 != j2) {
                throw com.applovin.exoplayer2.ai.c("Multiple Segment elements not supported", null);
            }
            this.xi = j2;
            this.xh = j3;
            return;
        }
        if (i2 == 475249515) {
            this.xt = new r();
            this.xu = new r();
        } else if (i2 == 524531317 && !this.xm) {
            if (this.wY && this.xq != -1) {
                this.xp = true;
            } else {
                this.vG.a(new v.b(this.fH));
                this.xm = true;
            }
        }
    }

    protected void bZ(int i2) throws com.applovin.exoplayer2.ai {
        io();
        if (i2 == 160) {
            if (this.xx != 2) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.xB; i4++) {
                i3 += this.xC[i4];
            }
            b bVar = this.wX.get(this.xD);
            bVar.iD();
            for (int i5 = 0; i5 < this.xB; i5++) {
                long j2 = ((bVar.xU * i5) / 1000) + this.xy;
                int i6 = this.xF;
                if (i5 == 0 && !this.xH) {
                    i6 |= 1;
                }
                int i7 = this.xC[i5];
                i3 -= i7;
                a(bVar, j2, i6, i7, i3);
            }
            this.xx = 0;
            return;
        }
        if (i2 == 174) {
            b bVar2 = (b) com.applovin.exoplayer2.l.a.N(this.xl);
            if (bVar2.xS == null) {
                throw com.applovin.exoplayer2.ai.c("CodecId is missing in TrackEntry element", null);
            }
            if (G(bVar2.xS)) {
                bVar2.a(this.vG, bVar2.xT);
                this.wX.put(bVar2.xT, bVar2);
            }
            this.xl = null;
            return;
        }
        if (i2 == 19899) {
            int i8 = this.xn;
            if (i8 != -1) {
                long j3 = this.xo;
                if (j3 != -1) {
                    if (i8 == 475249515) {
                        this.xq = j3;
                        return;
                    }
                    return;
                }
            }
            throw com.applovin.exoplayer2.ai.c("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i2 == 25152) {
            ca(i2);
            if (this.xl.xX) {
                if (this.xl.xZ == null) {
                    throw com.applovin.exoplayer2.ai.c("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                this.xl.dC = new com.applovin.exoplayer2.d.e(new e.a(com.applovin.exoplayer2.h.aj, MimeTypes.VIDEO_WEBM, this.xl.xZ.uV));
                return;
            }
            return;
        }
        if (i2 == 28032) {
            ca(i2);
            if (this.xl.xX && this.xl.xY != null) {
                throw com.applovin.exoplayer2.ai.c("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i2 == 357149030) {
            if (this.xj == C.TIME_UNSET) {
                this.xj = 1000000L;
            }
            long j4 = this.xk;
            if (j4 != C.TIME_UNSET) {
                this.fH = ap(j4);
                return;
            }
            return;
        }
        if (i2 != 374648427) {
            if (i2 != 475249515) {
                return;
            }
            if (!this.xm) {
                this.vG.a(a(this.xt, this.xu));
                this.xm = true;
            }
            this.xt = null;
            this.xu = null;
        } else {
            if (this.wX.size() == 0) {
                throw com.applovin.exoplayer2.ai.c("No valid tracks were found", null);
            }
            this.vG.ig();
        }
    }

    protected void e(int i2, long j2) throws com.applovin.exoplayer2.ai {
        if (i2 == 20529) {
            if (j2 == 0) {
                return;
            }
            throw com.applovin.exoplayer2.ai.c("ContentEncodingOrder " + j2 + " not supported", null);
        }
        if (i2 == 20530) {
            if (j2 == 1) {
                return;
            }
            throw com.applovin.exoplayer2.ai.c("ContentEncodingScope " + j2 + " not supported", null);
        }
        switch (i2) {
            case 131:
                cc(i2).bs = (int) j2;
                return;
            case 136:
                cc(i2).yE = j2 == 1;
                return;
            case 155:
                this.xz = ap(j2);
                return;
            case Opcodes.IF_ICMPEQ /* 159 */:
                cc(i2).dL = (int) j2;
                return;
            case Opcodes.ARETURN /* 176 */:
                cc(i2).dE = (int) j2;
                return;
            case Opcodes.PUTSTATIC /* 179 */:
                cb(i2);
                this.xt.bo(ap(j2));
                return;
            case Opcodes.INVOKEDYNAMIC /* 186 */:
                cc(i2).height = (int) j2;
                return;
            case 215:
                cc(i2).xT = (int) j2;
                return;
            case 231:
                this.xs = ap(j2);
                return;
            case 238:
                this.xG = (int) j2;
                return;
            case 241:
                if (this.xv) {
                    return;
                }
                cb(i2);
                this.xu.bo(j2);
                this.xv = true;
                return;
            case 251:
                this.xH = true;
                return;
            case 16871:
                cc(i2).xW = (int) j2;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                throw com.applovin.exoplayer2.ai.c("ContentCompAlgo " + j2 + " not supported", null);
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    throw com.applovin.exoplayer2.ai.c("DocTypeReadVersion " + j2 + " not supported", null);
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                throw com.applovin.exoplayer2.ai.c("EBMLReadVersion " + j2 + " not supported", null);
            case 18401:
                if (j2 == 5) {
                    return;
                }
                throw com.applovin.exoplayer2.ai.c("ContentEncAlgo " + j2 + " not supported", null);
            case 18408:
                if (j2 == 1) {
                    return;
                }
                throw com.applovin.exoplayer2.ai.c("AESSettingsCipherMode " + j2 + " not supported", null);
            case 21420:
                this.xo = j2 + this.xi;
                return;
            case 21432:
                int i3 = (int) j2;
                ca(i2);
                if (i3 == 0) {
                    this.xl.dJ = 0;
                    return;
                }
                if (i3 == 1) {
                    this.xl.dJ = 2;
                    return;
                } else if (i3 == 3) {
                    this.xl.dJ = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.xl.dJ = 3;
                    return;
                }
            case 21680:
                cc(i2).yb = (int) j2;
                return;
            case 21682:
                cc(i2).yd = (int) j2;
                return;
            case 21690:
                cc(i2).yc = (int) j2;
                return;
            case 21930:
                cc(i2).yD = j2 == 1;
                return;
            case 21998:
                cc(i2).xV = (int) j2;
                return;
            case 22186:
                cc(i2).yA = j2;
                return;
            case 22203:
                cc(i2).yB = j2;
                return;
            case 25188:
                cc(i2).yz = (int) j2;
                return;
            case 30321:
                ca(i2);
                int i4 = (int) j2;
                if (i4 == 0) {
                    this.xl.ye = 0;
                    return;
                }
                if (i4 == 1) {
                    this.xl.ye = 1;
                    return;
                } else if (i4 == 2) {
                    this.xl.ye = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.xl.ye = 3;
                    return;
                }
            case 2352003:
                cc(i2).xU = (int) j2;
                return;
            case 2807729:
                this.xj = j2;
                return;
            default:
                switch (i2) {
                    case 21945:
                        ca(i2);
                        int i5 = (int) j2;
                        if (i5 == 1) {
                            this.xl.yl = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.xl.yl = 1;
                            return;
                        }
                    case 21946:
                        ca(i2);
                        int fO = com.applovin.exoplayer2.m.b.fO((int) j2);
                        if (fO != -1) {
                            this.xl.yk = fO;
                            return;
                        }
                        return;
                    case 21947:
                        ca(i2);
                        this.xl.yi = true;
                        int fN = com.applovin.exoplayer2.m.b.fN((int) j2);
                        if (fN != -1) {
                            this.xl.yj = fN;
                            return;
                        }
                        return;
                    case 21948:
                        cc(i2).ym = (int) j2;
                        return;
                    case 21949:
                        cc(i2).yn = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    protected void b(int i2, double d2) throws com.applovin.exoplayer2.ai {
        if (i2 == 181) {
            cc(i2).dM = (int) d2;
        }
        if (i2 == 17545) {
            this.xk = (long) d2;
            return;
        }
        switch (i2) {
            case 21969:
                cc(i2).yo = (float) d2;
                break;
            case 21970:
                cc(i2).yp = (float) d2;
                break;
            case 21971:
                cc(i2).yq = (float) d2;
                break;
            case 21972:
                cc(i2).yr = (float) d2;
                break;
            case 21973:
                cc(i2).ys = (float) d2;
                break;
            case 21974:
                cc(i2).yt = (float) d2;
                break;
            case 21975:
                cc(i2).yu = (float) d2;
                break;
            case 21976:
                cc(i2).yv = (float) d2;
                break;
            case 21977:
                cc(i2).yw = (float) d2;
                break;
            case 21978:
                cc(i2).yx = (float) d2;
                break;
            default:
                switch (i2) {
                    case 30323:
                        cc(i2).yf = (float) d2;
                        break;
                    case 30324:
                        cc(i2).yg = (float) d2;
                        break;
                    case 30325:
                        cc(i2).yh = (float) d2;
                        break;
                }
        }
    }

    protected void b(int i2, String str) throws com.applovin.exoplayer2.ai {
        if (i2 == 134) {
            cc(i2).xS = str;
            return;
        }
        if (i2 != 17026) {
            if (i2 == 21358) {
                cc(i2).name = str;
                return;
            } else {
                if (i2 != 2274716) {
                    return;
                }
                cc(i2).dq = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw com.applovin.exoplayer2.ai.c("DocType " + str + " not supported", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0240, code lost:
    
        throw com.applovin.exoplayer2.ai.c("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void a(int r23, int r24, com.applovin.exoplayer2.e.i r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.e.d.a(int, int, com.applovin.exoplayer2.e.i):void");
    }

    protected void a(b bVar, i iVar, int i2) throws IOException {
        if (bVar.xW == 1685485123 || bVar.xW == 1685480259) {
            bVar.yy = new byte[i2];
            iVar.a(bVar.yy, 0, i2);
        } else {
            iVar.bH(i2);
        }
    }

    protected void a(b bVar, int i2, i iVar, int i3) throws IOException {
        if (i2 == 4 && "V_VP9".equals(bVar.xS)) {
            this.xf.U(i3);
            iVar.a(this.xf.hO(), 0, i3);
        } else {
            iVar.bH(i3);
        }
    }

    private void ca(int i2) throws com.applovin.exoplayer2.ai {
        if (this.xl != null) {
            return;
        }
        throw com.applovin.exoplayer2.ai.c("Element " + i2 + " must be in a TrackEntry", null);
    }

    private void cb(int i2) throws com.applovin.exoplayer2.ai {
        if (this.xt == null || this.xu == null) {
            throw com.applovin.exoplayer2.ai.c("Element " + i2 + " must be in a Cues", null);
        }
    }

    private b cc(int i2) throws com.applovin.exoplayer2.ai {
        ca(i2);
        return this.xl;
    }

    private void a(b bVar, long j2, int i2, int i3, int i4) {
        if (bVar.yC != null) {
            bVar.yC.b(bVar, j2, i2, i3, i4);
        } else {
            if ("S_TEXT/UTF8".equals(bVar.xS) || "S_TEXT/ASS".equals(bVar.xS)) {
                if (this.xB > 1) {
                    q.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else if (this.xz == C.TIME_UNSET) {
                    q.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    a(bVar.xS, this.xz, this.xc.hO());
                    int il = this.xc.il();
                    while (true) {
                        if (il >= this.xc.pk()) {
                            break;
                        }
                        if (this.xc.hO()[il] == 0) {
                            this.xc.fA(il);
                            break;
                        }
                        il++;
                    }
                    x xVar = bVar.wl;
                    y yVar = this.xc;
                    xVar.c(yVar, yVar.pk());
                    i3 += this.xc.pk();
                }
            }
            if ((268435456 & i2) != 0) {
                if (this.xB > 1) {
                    i2 &= -268435457;
                } else {
                    int pk = this.xf.pk();
                    bVar.wl.a(this.xf, pk, 2);
                    i3 += pk;
                }
            }
            bVar.wl.a(j2, i2, i3, i4, bVar.xZ);
        }
        this.xw = true;
    }

    private void h(i iVar, int i2) throws IOException {
        if (this.uO.pk() >= i2) {
            return;
        }
        if (this.uO.pl() < i2) {
            y yVar = this.uO;
            yVar.bj(Math.max(yVar.pl() * 2, i2));
        }
        iVar.a(this.uO.hO(), this.uO.pk(), i2 - this.uO.pk());
        this.uO.fA(i2);
    }

    private int a(i iVar, b bVar, int i2) throws IOException {
        int i3;
        if ("S_TEXT/UTF8".equals(bVar.xS)) {
            a(iVar, wR, i2);
            return iw();
        }
        if ("S_TEXT/ASS".equals(bVar.xS)) {
            a(iVar, wT, i2);
            return iw();
        }
        x xVar = bVar.wl;
        if (!this.xL) {
            if (bVar.xX) {
                this.xF &= -1073741825;
                if (!this.xM) {
                    iVar.a(this.uO.hO(), 0, 1);
                    this.xI++;
                    if ((this.uO.hO()[0] & 128) == 128) {
                        throw com.applovin.exoplayer2.ai.c("Extension bit is set in signal byte", null);
                    }
                    this.xP = this.uO.hO()[0];
                    this.xM = true;
                }
                byte b2 = this.xP;
                if ((b2 & 1) == 1) {
                    boolean z = (b2 & 2) == 2;
                    this.xF |= 1073741824;
                    if (!this.xQ) {
                        iVar.a(this.xd.hO(), 0, 8);
                        this.xI += 8;
                        this.xQ = true;
                        this.uO.hO()[0] = (byte) ((z ? 128 : 0) | 8);
                        this.uO.fx(0);
                        xVar.a(this.uO, 1, 1);
                        this.xJ++;
                        this.xd.fx(0);
                        xVar.a(this.xd, 8, 1);
                        this.xJ += 8;
                    }
                    if (z) {
                        if (!this.xN) {
                            iVar.a(this.uO.hO(), 0, 1);
                            this.xI++;
                            this.uO.fx(0);
                            this.xO = this.uO.po();
                            this.xN = true;
                        }
                        int i4 = this.xO * 4;
                        this.uO.U(i4);
                        iVar.a(this.uO.hO(), 0, i4);
                        this.xI += i4;
                        short s2 = (short) ((this.xO / 2) + 1);
                        int i5 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.xg;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.xg = ByteBuffer.allocate(i5);
                        }
                        this.xg.position(0);
                        this.xg.putShort(s2);
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            i3 = this.xO;
                            if (i6 >= i3) {
                                break;
                            }
                            int pD = this.uO.pD();
                            if (i6 % 2 == 0) {
                                this.xg.putShort((short) (pD - i7));
                            } else {
                                this.xg.putInt(pD - i7);
                            }
                            i6++;
                            i7 = pD;
                        }
                        int i8 = (i2 - this.xI) - i7;
                        if (i3 % 2 == 1) {
                            this.xg.putInt(i8);
                        } else {
                            this.xg.putShort((short) i8);
                            this.xg.putInt(0);
                        }
                        this.xe.l(this.xg.array(), i5);
                        xVar.a(this.xe, i5, 1);
                        this.xJ += i5;
                    }
                }
            } else if (bVar.xY != null) {
                this.xb.l(bVar.xY, bVar.xY.length);
            }
            if (bVar.xV > 0) {
                this.xF |= 268435456;
                this.xf.U(0);
                this.uO.U(4);
                this.uO.hO()[0] = (byte) ((i2 >> 24) & 255);
                this.uO.hO()[1] = (byte) ((i2 >> 16) & 255);
                this.uO.hO()[2] = (byte) ((i2 >> 8) & 255);
                this.uO.hO()[3] = (byte) (i2 & 255);
                xVar.a(this.uO, 4, 2);
                this.xJ += 4;
            }
            this.xL = true;
        }
        int pk = i2 + this.xb.pk();
        if ("V_MPEG4/ISO/AVC".equals(bVar.xS) || "V_MPEGH/ISO/HEVC".equals(bVar.xS)) {
            byte[] hO = this.wn.hO();
            hO[0] = 0;
            hO[1] = 0;
            hO[2] = 0;
            int i9 = bVar.wo;
            int i10 = 4 - bVar.wo;
            while (this.xI < pk) {
                int i11 = this.xK;
                if (i11 == 0) {
                    c(iVar, hO, i10, i9);
                    this.xI += i9;
                    this.wn.fx(0);
                    this.xK = this.wn.pD();
                    this.wm.fx(0);
                    xVar.c(this.wm, 4);
                    this.xJ += 4;
                } else {
                    int a2 = a(iVar, xVar, i11);
                    this.xI += a2;
                    this.xJ += a2;
                    this.xK -= a2;
                }
            }
        } else {
            if (bVar.yC != null) {
                com.applovin.exoplayer2.l.a.checkState(this.xb.pk() == 0);
                bVar.yC.A(iVar);
            }
            while (true) {
                int i12 = this.xI;
                if (i12 >= pk) {
                    break;
                }
                int a3 = a(iVar, xVar, pk - i12);
                this.xI += a3;
                this.xJ += a3;
            }
        }
        if ("A_VORBIS".equals(bVar.xS)) {
            this.wZ.fx(0);
            xVar.c(this.wZ, 4);
            this.xJ += 4;
        }
        return iw();
    }

    private int iw() {
        int i2 = this.xJ;
        ix();
        return i2;
    }

    private void ix() {
        this.xI = 0;
        this.xJ = 0;
        this.xK = 0;
        this.xL = false;
        this.xM = false;
        this.xN = false;
        this.xO = 0;
        this.xP = (byte) 0;
        this.xQ = false;
        this.xb.U(0);
    }

    private void a(i iVar, byte[] bArr, int i2) throws IOException {
        int length = bArr.length + i2;
        if (this.xc.pl() < length) {
            this.xc.I(Arrays.copyOf(bArr, length + i2));
        } else {
            System.arraycopy(bArr, 0, this.xc.hO(), 0, bArr.length);
        }
        iVar.a(this.xc.hO(), bArr.length, i2);
        this.xc.fx(0);
        this.xc.fA(length);
    }

    private static void a(String str, long j2, byte[] bArr) {
        byte[] a2;
        int i2;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            a2 = a(j2, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
            i2 = 21;
        } else if (str.equals("S_TEXT/UTF8")) {
            a2 = a(j2, "%02d:%02d:%02d,%03d", 1000L);
            i2 = 19;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(a2, 0, bArr, i2, a2.length);
    }

    private static byte[] a(long j2, String str, long j3) {
        com.applovin.exoplayer2.l.a.checkArgument(j2 != C.TIME_UNSET);
        int i2 = (int) (j2 / 3600000000L);
        long j4 = j2 - ((i2 * 3600) * 1000000);
        int i3 = (int) (j4 / 60000000);
        long j5 = j4 - ((i3 * 60) * 1000000);
        int i4 = (int) (j5 / 1000000);
        return ai.bk(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j5 - (i4 * 1000000)) / j3))));
    }

    private void c(i iVar, byte[] bArr, int i2, int i3) throws IOException {
        int min = Math.min(i3, this.xb.pj());
        iVar.a(bArr, i2 + min, i3 - min);
        if (min > 0) {
            this.xb.r(bArr, i2, min);
        }
    }

    private int a(i iVar, x xVar, int i2) throws IOException {
        int pj = this.xb.pj();
        if (pj > 0) {
            int min = Math.min(i2, pj);
            xVar.c(this.xb, min);
            return min;
        }
        return xVar.a((g) iVar, i2, false);
    }

    private com.applovin.exoplayer2.e.v a(r rVar, r rVar2) {
        int i2;
        if (this.xi == -1 || this.fH == C.TIME_UNSET || rVar == null || rVar.size() == 0 || rVar2 == null || rVar2.size() != rVar.size()) {
            return new v.b(this.fH);
        }
        int size = rVar.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            jArr3[i4] = rVar.fu(i4);
            jArr[i4] = this.xi + rVar2.fu(i4);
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
        iArr[i2] = (int) ((this.xi + this.xh) - jArr[i2]);
        long j2 = this.fH - jArr3[i2];
        jArr2[i2] = j2;
        if (j2 <= 0) {
            q.h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j2);
            iArr = Arrays.copyOf(iArr, i2);
            jArr = Arrays.copyOf(jArr, i2);
            jArr2 = Arrays.copyOf(jArr2, i2);
            jArr3 = Arrays.copyOf(jArr3, i2);
        }
        return new com.applovin.exoplayer2.e.c(iArr, jArr, jArr2, jArr3);
    }

    private boolean a(u uVar, long j2) {
        if (this.xp) {
            this.xr = j2;
            uVar.uc = this.xq;
            this.xp = false;
            return true;
        }
        if (this.xm) {
            long j3 = this.xr;
            if (j3 != -1) {
                uVar.uc = j3;
                this.xr = -1L;
                return true;
            }
        }
        return false;
    }

    private long ap(long j2) throws com.applovin.exoplayer2.ai {
        long j3 = this.xj;
        if (j3 == C.TIME_UNSET) {
            throw com.applovin.exoplayer2.ai.c("Can't scale timecode prior to timecodeScale being set.", null);
        }
        return ai.e(j2, j3, 1000L);
    }

    private static boolean G(String str) {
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

    private static int[] a(int[] iArr, int i2) {
        if (iArr == null) {
            return new int[i2];
        }
        return iArr.length >= i2 ? iArr : new int[Math.max(iArr.length * 2, i2)];
    }

    private void io() {
        com.applovin.exoplayer2.l.a.N(this.vG);
    }

    private final class a implements com.applovin.exoplayer2.e.e.b {
        private a() {
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public int bX(int i2) {
            return d.this.bX(i2);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public boolean bY(int i2) {
            return d.this.bY(i2);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void f(int i2, long j2, long j3) throws com.applovin.exoplayer2.ai {
            d.this.f(i2, j2, j3);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void bZ(int i2) throws com.applovin.exoplayer2.ai {
            d.this.bZ(i2);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void e(int i2, long j2) throws com.applovin.exoplayer2.ai {
            d.this.e(i2, j2);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void b(int i2, double d2) throws com.applovin.exoplayer2.ai {
            d.this.b(i2, d2);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void b(int i2, String str) throws com.applovin.exoplayer2.ai {
            d.this.b(i2, str);
        }

        @Override // com.applovin.exoplayer2.e.e.b
        public void a(int i2, int i3, i iVar) throws IOException {
            d.this.a(i2, i3, iVar);
        }
    }

    private static final class c {
        private final byte[] yF = new byte[10];
        private boolean yG;
        private int yH;
        private long yI;
        private int yJ;
        private int yK;
        private int yL;

        public void Y() {
            this.yG = false;
            this.yH = 0;
        }

        public void A(i iVar) throws IOException {
            if (this.yG) {
                return;
            }
            iVar.c(this.yF, 0, 10);
            iVar.ic();
            if (com.applovin.exoplayer2.b.b.d(this.yF) == 0) {
                return;
            }
            this.yG = true;
        }

        public void b(b bVar, long j2, int i2, int i3, int i4) {
            if (this.yG) {
                int i5 = this.yH;
                int i6 = i5 + 1;
                this.yH = i6;
                if (i5 == 0) {
                    this.yI = j2;
                    this.yJ = i2;
                    this.yK = 0;
                }
                this.yK += i3;
                this.yL = i4;
                if (i6 >= 16) {
                    c(bVar);
                }
            }
        }

        public void c(b bVar) {
            if (this.yH > 0) {
                bVar.wl.a(this.yI, this.yJ, this.yK, this.yL, bVar.xZ);
                this.yH = 0;
            }
        }
    }

    private static final class b {
        public int bs;
        public com.applovin.exoplayer2.d.e dC;
        public int dE;
        public byte[] dI;
        public int dJ;
        public int dL;
        public int dM;
        private String dq;
        public int height;
        public String name;
        public x wl;
        public int wo;
        public String xS;
        public int xT;
        public int xU;
        public int xV;
        private int xW;
        public boolean xX;
        public byte[] xY;
        public x.a xZ;
        public long yA;
        public long yB;
        public c yC;
        public boolean yD;
        public boolean yE;
        public byte[] ya;
        public int yb;
        public int yc;
        public int yd;
        public int ye;
        public float yf;
        public float yg;
        public float yh;
        public boolean yi;
        public int yj;
        public int yk;
        public int yl;
        public int ym;
        public int yn;
        public float yo;
        public float yp;
        public float yq;
        public float yr;
        public float ys;
        public float yt;
        public float yu;
        public float yv;
        public float yw;
        public float yx;
        public byte[] yy;
        public int yz;

        private b() {
            this.dE = -1;
            this.height = -1;
            this.yb = -1;
            this.yc = -1;
            this.yd = 0;
            this.ye = -1;
            this.yf = 0.0f;
            this.yg = 0.0f;
            this.yh = 0.0f;
            this.dI = null;
            this.dJ = -1;
            this.yi = false;
            this.yj = -1;
            this.yk = -1;
            this.yl = -1;
            this.ym = 1000;
            this.yn = 200;
            this.yo = -1.0f;
            this.yp = -1.0f;
            this.yq = -1.0f;
            this.yr = -1.0f;
            this.ys = -1.0f;
            this.yt = -1.0f;
            this.yu = -1.0f;
            this.yv = -1.0f;
            this.yw = -1.0f;
            this.yx = -1.0f;
            this.dL = 1;
            this.yz = -1;
            this.dM = 8000;
            this.yA = 0L;
            this.yB = 0L;
            this.yE = true;
            this.dq = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:13:0x03df  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x03f7  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0406  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x051c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0418  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x03f9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(com.applovin.exoplayer2.e.j r20, int r21) throws com.applovin.exoplayer2.ai {
            /*
                Method dump skipped, instructions count: 1580
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.e.d.b.a(com.applovin.exoplayer2.e.j, int):void");
        }

        public void iB() {
            c cVar = this.yC;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public void Y() {
            c cVar = this.yC;
            if (cVar != null) {
                cVar.Y();
            }
        }

        private byte[] iC() {
            if (this.yo == -1.0f || this.yp == -1.0f || this.yq == -1.0f || this.yr == -1.0f || this.ys == -1.0f || this.yt == -1.0f || this.yu == -1.0f || this.yv == -1.0f || this.yw == -1.0f || this.yx == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.put((byte) 0);
            order.putShort((short) ((this.yo * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yp * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yq * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yr * 50000.0f) + 0.5f));
            order.putShort((short) ((this.ys * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yt * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yu * 50000.0f) + 0.5f));
            order.putShort((short) ((this.yv * 50000.0f) + 0.5f));
            order.putShort((short) (this.yw + 0.5f));
            order.putShort((short) (this.yx + 0.5f));
            order.putShort((short) this.ym);
            order.putShort((short) this.yn);
            return bArr;
        }

        private static Pair<String, List<byte[]>> n(y yVar) throws com.applovin.exoplayer2.ai {
            try {
                yVar.fz(16);
                long pw = yVar.pw();
                if (pw == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (pw == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (pw == 826496599) {
                    byte[] hO = yVar.hO();
                    for (int il = yVar.il() + 20; il < hO.length - 4; il++) {
                        if (hO[il] == 0 && hO[il + 1] == 0 && hO[il + 2] == 1 && hO[il + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(hO, il, hO.length)));
                        }
                    }
                    throw com.applovin.exoplayer2.ai.c("Failed to find FourCC VC1 initialization data", null);
                }
                q.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw com.applovin.exoplayer2.ai.c("Error parsing FourCC private data", null);
            }
        }

        private static List<byte[]> v(byte[] bArr) throws com.applovin.exoplayer2.ai {
            int i2;
            int i3;
            try {
                if (bArr[0] != 2) {
                    throw com.applovin.exoplayer2.ai.c("Error parsing vorbis codec private", null);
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
                    throw com.applovin.exoplayer2.ai.c("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArr, i9, bArr2, 0, i7);
                int i11 = i9 + i7;
                if (bArr[i11] != 3) {
                    throw com.applovin.exoplayer2.ai.c("Error parsing vorbis codec private", null);
                }
                int i12 = i11 + i10;
                if (bArr[i12] != 5) {
                    throw com.applovin.exoplayer2.ai.c("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i12];
                System.arraycopy(bArr, i12, bArr3, 0, bArr.length - i12);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw com.applovin.exoplayer2.ai.c("Error parsing vorbis codec private", null);
            }
        }

        private static boolean o(y yVar) throws com.applovin.exoplayer2.ai {
            try {
                int pq = yVar.pq();
                if (pq == 1) {
                    return true;
                }
                if (pq != 65534) {
                    return false;
                }
                yVar.fx(24);
                if (yVar.pz() == d.wU.getMostSignificantBits()) {
                    if (yVar.pz() == d.wU.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw com.applovin.exoplayer2.ai.c("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void iD() {
            com.applovin.exoplayer2.l.a.checkNotNull(this.wl);
        }

        private byte[] H(String str) throws com.applovin.exoplayer2.ai {
            byte[] bArr = this.ya;
            if (bArr != null) {
                return bArr;
            }
            throw com.applovin.exoplayer2.ai.c("Missing CodecPrivate for codec " + str, null);
        }
    }
}
