package com.applovin.exoplayer2.e.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i;
import java.io.IOException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
final class a implements c {
    private final byte[] vw = new byte[8];
    private final ArrayDeque<C0033a> wK = new ArrayDeque<>();
    private final f wL = new f();
    private b wM;
    private int wN;
    private int wO;
    private long wP;

    @Override // com.applovin.exoplayer2.e.e.c
    public void a(b bVar) {
        this.wM = bVar;
    }

    @Override // com.applovin.exoplayer2.e.e.c
    public void Y() {
        this.wN = 0;
        this.wK.clear();
        this.wL.Y();
    }

    @Override // com.applovin.exoplayer2.e.e.c
    public boolean y(i iVar) throws IOException {
        com.applovin.exoplayer2.l.a.N(this.wM);
        while (true) {
            C0033a peek = this.wK.peek();
            if (peek == null || iVar.ie() < peek.wQ) {
                if (this.wN == 0) {
                    long a2 = this.wL.a(iVar, true, false, 4);
                    if (a2 == -2) {
                        a2 = z(iVar);
                    }
                    if (a2 == -1) {
                        return false;
                    }
                    this.wO = (int) a2;
                    this.wN = 1;
                }
                if (this.wN == 1) {
                    this.wP = this.wL.a(iVar, false, true, 8);
                    this.wN = 2;
                }
                int bX = this.wM.bX(this.wO);
                if (bX != 0) {
                    if (bX == 1) {
                        long ie = iVar.ie();
                        this.wK.push(new C0033a(this.wO, this.wP + ie));
                        this.wM.f(this.wO, ie, this.wP);
                        this.wN = 0;
                        return true;
                    }
                    if (bX == 2) {
                        long j2 = this.wP;
                        if (j2 > 8) {
                            throw ai.c("Invalid integer size: " + this.wP, null);
                        }
                        this.wM.e(this.wO, e(iVar, (int) j2));
                        this.wN = 0;
                        return true;
                    }
                    if (bX == 3) {
                        long j3 = this.wP;
                        if (j3 > 2147483647L) {
                            throw ai.c("String element size: " + this.wP, null);
                        }
                        this.wM.b(this.wO, g(iVar, (int) j3));
                        this.wN = 0;
                        return true;
                    }
                    if (bX == 4) {
                        this.wM.a(this.wO, (int) this.wP, iVar);
                        this.wN = 0;
                        return true;
                    }
                    if (bX == 5) {
                        long j4 = this.wP;
                        if (j4 != 4 && j4 != 8) {
                            throw ai.c("Invalid float size: " + this.wP, null);
                        }
                        this.wM.b(this.wO, f(iVar, (int) j4));
                        this.wN = 0;
                        return true;
                    }
                    throw ai.c("Invalid element type " + bX, null);
                }
                iVar.bH((int) this.wP);
                this.wN = 0;
            } else {
                this.wM.bZ(this.wK.pop().wO);
                return true;
            }
        }
    }

    private long z(i iVar) throws IOException {
        iVar.ic();
        while (true) {
            iVar.c(this.vw, 0, 4);
            int cd = f.cd(this.vw[0]);
            if (cd != -1 && cd <= 4) {
                int b2 = (int) f.b(this.vw, cd, false);
                if (this.wM.bY(b2)) {
                    iVar.bH(cd);
                    return b2;
                }
            }
            iVar.bH(1);
        }
    }

    private long e(i iVar, int i2) throws IOException {
        iVar.a(this.vw, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | (this.vw[i3] & 255);
        }
        return j2;
    }

    private double f(i iVar, int i2) throws IOException {
        long e2 = e(iVar, i2);
        if (i2 == 4) {
            return Float.intBitsToFloat((int) e2);
        }
        return Double.longBitsToDouble(e2);
    }

    private static String g(i iVar, int i2) throws IOException {
        if (i2 == 0) {
            return "";
        }
        byte[] bArr = new byte[i2];
        iVar.a(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    /* renamed from: com.applovin.exoplayer2.e.e.a$a, reason: collision with other inner class name */
    private static final class C0033a {
        private final int wO;
        private final long wQ;

        private C0033a(int i2, long j2) {
            this.wO = i2;
            this.wQ = j2;
        }
    }
}
