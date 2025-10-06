package com.applovin.exoplayer2.p051i.p053b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.i.b.b */
/* loaded from: classes.dex */
final class C1296b {

    /* renamed from: Qm */
    private static final byte[] f4484Qm = {0, 7, 8, 15};

    /* renamed from: Qn */
    private static final byte[] f4485Qn = {0, 119, -120, -1};

    /* renamed from: Qo */
    private static final byte[] f4486Qo = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: NZ */
    private Bitmap f4487NZ;

    /* renamed from: Qp */
    private final Paint f4488Qp;

    /* renamed from: Qq */
    private final Paint f4489Qq;

    /* renamed from: Qr */
    private final Canvas f4490Qr;

    /* renamed from: Qs */
    private final b f4491Qs;

    /* renamed from: Qt */
    private final a f4492Qt;

    /* renamed from: Qu */
    private final h f4493Qu;

    /* renamed from: c */
    private static int m5278c(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public C1296b(int i2, int i3) {
        Paint paint = new Paint();
        this.f4488Qp = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f4489Qq = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f4490Qr = new Canvas();
        this.f4491Qs = new b(719, 575, 0, 719, 0, 575);
        this.f4492Qt = new a(0, m5285mB(), m5286mC(), m5287mD());
        this.f4493Qu = new h(i2, i3);
    }

    /* renamed from: Y */
    public void m5288Y() {
        this.f4493Qu.m5291Y();
    }

    /* renamed from: h */
    public List<C1289a> m5289h(byte[] bArr, int i2) {
        b bVar;
        int i3;
        int i4;
        SparseArray<g> sparseArray;
        C1416x c1416x = new C1416x(bArr, i2);
        while (c1416x.m6062pf() >= 48 && c1416x.m6054bQ(8) == 15) {
            m5274a(c1416x, this.f4493Qu);
        }
        d dVar = this.f4493Qu.f4537Rc;
        if (dVar == null) {
            return Collections.emptyList();
        }
        if (this.f4493Qu.f4536Rb != null) {
            bVar = this.f4493Qu.f4536Rb;
        } else {
            bVar = this.f4491Qs;
        }
        if (this.f4487NZ == null || bVar.f4502dE + 1 != this.f4487NZ.getWidth() || bVar.height + 1 != this.f4487NZ.getHeight()) {
            Bitmap createBitmap = Bitmap.createBitmap(bVar.f4502dE + 1, bVar.height + 1, Bitmap.Config.ARGB_8888);
            this.f4487NZ = createBitmap;
            this.f4490Qr.setBitmap(createBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f4508QG;
        for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
            this.f4490Qr.save();
            e valueAt = sparseArray2.valueAt(i5);
            f fVar = this.f4493Qu.f4529QG.get(sparseArray2.keyAt(i5));
            int i6 = valueAt.f4511QH + bVar.f4500Qy;
            int i7 = valueAt.f4512QI + bVar.f4498QA;
            this.f4490Qr.clipRect(i6, i7, Math.min(fVar.f4521dE + i6, bVar.f4501Qz), Math.min(fVar.height + i7, bVar.f4499QB));
            a aVar = this.f4493Qu.f4532QX.get(fVar.f4516QL);
            if (aVar == null && (aVar = this.f4493Qu.f4534QZ.get(fVar.f4516QL)) == null) {
                aVar = this.f4492Qt;
            }
            SparseArray<g> sparseArray3 = fVar.f4520QP;
            int i8 = 0;
            while (i8 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i8);
                g valueAt2 = sparseArray3.valueAt(i8);
                c cVar = this.f4493Qu.f4533QY.get(keyAt);
                c cVar2 = cVar == null ? this.f4493Qu.f4535Ra.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i4 = i8;
                    sparseArray = sparseArray3;
                    m5273a(cVar2, aVar, fVar.f4513Ju, valueAt2.f4524QR + i6, i7 + valueAt2.f4525QS, cVar2.f4503QC ? null : this.f4488Qp, this.f4490Qr);
                } else {
                    i4 = i8;
                    sparseArray = sparseArray3;
                }
                i8 = i4 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f4514QJ) {
                if (fVar.f4513Ju == 3) {
                    i3 = aVar.f4496Qx[fVar.f4517QM];
                } else if (fVar.f4513Ju == 2) {
                    i3 = aVar.f4495Qw[fVar.f4518QN];
                } else {
                    i3 = aVar.f4494Qv[fVar.f4519QO];
                }
                this.f4489Qq.setColor(i3);
                this.f4490Qr.drawRect(i6, i7, fVar.f4521dE + i6, fVar.height + i7, this.f4489Qq);
            }
            arrayList.add(new C1289a.a().m5191a(Bitmap.createBitmap(this.f4487NZ, i6, i7, fVar.f4521dE, fVar.height)).m5206o(i6 / bVar.f4502dE).m5197eg(0).m5193b(i7 / bVar.height, 0).m5196ef(0).m5207p(fVar.f4521dE / bVar.f4502dE).m5208q(fVar.height / bVar.height).m5204lU());
            this.f4490Qr.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f4490Qr.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m5274a(C1416x c1416x, h hVar) {
        f fVar;
        int m6054bQ = c1416x.m6054bQ(8);
        int m6054bQ2 = c1416x.m6054bQ(16);
        int m6054bQ3 = c1416x.m6054bQ(16);
        int m6063pg = c1416x.m6063pg() + m6054bQ3;
        if (m6054bQ3 * 8 > c1416x.m6062pf()) {
            C1409q.m6001h("DvbParser", "Data field length exceeds limit");
            c1416x.m6055bR(c1416x.m6062pf());
            return;
        }
        switch (m6054bQ) {
            case 16:
                if (m6054bQ2 == hVar.f4530QV) {
                    d dVar = hVar.f4537Rc;
                    d m5280c = m5280c(c1416x, m6054bQ3);
                    if (m5280c.f4509Z != 0) {
                        hVar.f4537Rc = m5280c;
                        hVar.f4529QG.clear();
                        hVar.f4532QX.clear();
                        hVar.f4533QY.clear();
                        break;
                    } else if (dVar != null && dVar.f4510mH != m5280c.f4510mH) {
                        hVar.f4537Rc = m5280c;
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f4537Rc;
                if (m6054bQ2 == hVar.f4530QV && dVar2 != null) {
                    f m5281d = m5281d(c1416x, m6054bQ3);
                    if (dVar2.f4509Z == 0 && (fVar = hVar.f4529QG.get(m5281d.f4522zD)) != null) {
                        m5281d.m5290a(fVar);
                    }
                    hVar.f4529QG.put(m5281d.f4522zD, m5281d);
                    break;
                }
                break;
            case 18:
                if (m6054bQ2 == hVar.f4530QV) {
                    a m5282e = m5282e(c1416x, m6054bQ3);
                    hVar.f4532QX.put(m5282e.f4497zD, m5282e);
                    break;
                } else if (m6054bQ2 == hVar.f4531QW) {
                    a m5282e2 = m5282e(c1416x, m6054bQ3);
                    hVar.f4534QZ.put(m5282e2.f4497zD, m5282e2);
                    break;
                }
                break;
            case 19:
                if (m6054bQ2 == hVar.f4530QV) {
                    c m5284m = m5284m(c1416x);
                    hVar.f4533QY.put(m5284m.f4506zD, m5284m);
                    break;
                } else if (m6054bQ2 == hVar.f4531QW) {
                    c m5284m2 = m5284m(c1416x);
                    hVar.f4535Ra.put(m5284m2.f4506zD, m5284m2);
                    break;
                }
                break;
            case 20:
                if (m6054bQ2 == hVar.f4530QV) {
                    hVar.f4536Rb = m5283l(c1416x);
                    break;
                }
                break;
        }
        c1416x.m6058fz(m6063pg - c1416x.m6063pg());
    }

    /* renamed from: l */
    private static b m5283l(C1416x c1416x) {
        int i2;
        int i3;
        int i4;
        int i5;
        c1416x.m6055bR(4);
        boolean m6059ik = c1416x.m6059ik();
        c1416x.m6055bR(3);
        int m6054bQ = c1416x.m6054bQ(16);
        int m6054bQ2 = c1416x.m6054bQ(16);
        if (m6059ik) {
            int m6054bQ3 = c1416x.m6054bQ(16);
            int m6054bQ4 = c1416x.m6054bQ(16);
            int m6054bQ5 = c1416x.m6054bQ(16);
            i3 = c1416x.m6054bQ(16);
            i2 = m6054bQ4;
            i5 = m6054bQ5;
            i4 = m6054bQ3;
        } else {
            i2 = m6054bQ;
            i3 = m6054bQ2;
            i4 = 0;
            i5 = 0;
        }
        return new b(m6054bQ, m6054bQ2, i4, i2, i5, i3);
    }

    /* renamed from: c */
    private static d m5280c(C1416x c1416x, int i2) {
        int m6054bQ = c1416x.m6054bQ(8);
        int m6054bQ2 = c1416x.m6054bQ(4);
        int m6054bQ3 = c1416x.m6054bQ(2);
        c1416x.m6055bR(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int m6054bQ4 = c1416x.m6054bQ(8);
            c1416x.m6055bR(8);
            i3 -= 6;
            sparseArray.put(m6054bQ4, new e(c1416x.m6054bQ(16), c1416x.m6054bQ(16)));
        }
        return new d(m6054bQ, m6054bQ2, m6054bQ3, sparseArray);
    }

    /* renamed from: d */
    private static f m5281d(C1416x c1416x, int i2) {
        int m6054bQ;
        int m6054bQ2;
        int m6054bQ3 = c1416x.m6054bQ(8);
        c1416x.m6055bR(4);
        boolean m6059ik = c1416x.m6059ik();
        c1416x.m6055bR(3);
        int i3 = 16;
        int m6054bQ4 = c1416x.m6054bQ(16);
        int m6054bQ5 = c1416x.m6054bQ(16);
        int m6054bQ6 = c1416x.m6054bQ(3);
        int m6054bQ7 = c1416x.m6054bQ(3);
        int i4 = 2;
        c1416x.m6055bR(2);
        int m6054bQ8 = c1416x.m6054bQ(8);
        int m6054bQ9 = c1416x.m6054bQ(8);
        int m6054bQ10 = c1416x.m6054bQ(4);
        int m6054bQ11 = c1416x.m6054bQ(2);
        c1416x.m6055bR(2);
        int i5 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i5 > 0) {
            int m6054bQ12 = c1416x.m6054bQ(i3);
            int m6054bQ13 = c1416x.m6054bQ(i4);
            int m6054bQ14 = c1416x.m6054bQ(i4);
            int m6054bQ15 = c1416x.m6054bQ(12);
            int i6 = m6054bQ11;
            c1416x.m6055bR(4);
            int m6054bQ16 = c1416x.m6054bQ(12);
            i5 -= 6;
            if (m6054bQ13 == 1 || m6054bQ13 == 2) {
                i5 -= 2;
                m6054bQ = c1416x.m6054bQ(8);
                m6054bQ2 = c1416x.m6054bQ(8);
            } else {
                m6054bQ = 0;
                m6054bQ2 = 0;
            }
            sparseArray.put(m6054bQ12, new g(m6054bQ13, m6054bQ14, m6054bQ15, m6054bQ16, m6054bQ, m6054bQ2));
            m6054bQ11 = i6;
            i4 = 2;
            i3 = 16;
        }
        return new f(m6054bQ3, m6059ik, m6054bQ4, m6054bQ5, m6054bQ6, m6054bQ7, m6054bQ8, m6054bQ9, m6054bQ10, m6054bQ11, sparseArray);
    }

    /* renamed from: e */
    private static a m5282e(C1416x c1416x, int i2) {
        int m6054bQ;
        int i3;
        int m6054bQ2;
        int i4;
        int i5;
        int i6 = 8;
        int m6054bQ3 = c1416x.m6054bQ(8);
        c1416x.m6055bR(8);
        int i7 = 2;
        int i8 = i2 - 2;
        int[] m5285mB = m5285mB();
        int[] m5286mC = m5286mC();
        int[] m5287mD = m5287mD();
        while (i8 > 0) {
            int m6054bQ4 = c1416x.m6054bQ(i6);
            int m6054bQ5 = c1416x.m6054bQ(i6);
            int i9 = i8 - 2;
            int[] iArr = (m6054bQ5 & 128) != 0 ? m5285mB : (m6054bQ5 & 64) != 0 ? m5286mC : m5287mD;
            if ((m6054bQ5 & 1) != 0) {
                i4 = c1416x.m6054bQ(i6);
                i5 = c1416x.m6054bQ(i6);
                m6054bQ = c1416x.m6054bQ(i6);
                m6054bQ2 = c1416x.m6054bQ(i6);
                i3 = i9 - 4;
            } else {
                int m6054bQ6 = c1416x.m6054bQ(6) << i7;
                int m6054bQ7 = c1416x.m6054bQ(4) << 4;
                m6054bQ = c1416x.m6054bQ(4) << 4;
                i3 = i9 - 2;
                m6054bQ2 = c1416x.m6054bQ(i7) << 6;
                i4 = m6054bQ6;
                i5 = m6054bQ7;
            }
            if (i4 == 0) {
                i5 = 0;
                m6054bQ = 0;
                m6054bQ2 = 255;
            }
            double d2 = i4;
            double d3 = i5 - 128;
            double d4 = m6054bQ - 128;
            iArr[m6054bQ4] = m5278c((byte) (255 - (m6054bQ2 & 255)), C1392ai.m5912k((int) (d2 + (1.402d * d3)), 0, 255), C1392ai.m5912k((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), C1392ai.m5912k((int) (d2 + (d4 * 1.772d)), 0, 255));
            i8 = i3;
            m6054bQ3 = m6054bQ3;
            i6 = 8;
            i7 = 2;
        }
        return new a(m6054bQ3, m5285mB, m5286mC, m5287mD);
    }

    /* renamed from: m */
    private static c m5284m(C1416x c1416x) {
        int m6054bQ = c1416x.m6054bQ(16);
        c1416x.m6055bR(4);
        int m6054bQ2 = c1416x.m6054bQ(2);
        boolean m6059ik = c1416x.m6059ik();
        c1416x.m6055bR(1);
        byte[] bArr = C1392ai.ada;
        byte[] bArr2 = C1392ai.ada;
        if (m6054bQ2 == 1) {
            c1416x.m6055bR(c1416x.m6054bQ(8) * 16);
        } else if (m6054bQ2 == 0) {
            int m6054bQ3 = c1416x.m6054bQ(16);
            int m6054bQ4 = c1416x.m6054bQ(16);
            if (m6054bQ3 > 0) {
                bArr = new byte[m6054bQ3];
                c1416x.m6067r(bArr, 0, m6054bQ3);
            }
            if (m6054bQ4 > 0) {
                bArr2 = new byte[m6054bQ4];
                c1416x.m6067r(bArr2, 0, m6054bQ4);
            } else {
                bArr2 = bArr;
            }
        }
        return new c(m6054bQ, m6059ik, bArr, bArr2);
    }

    /* renamed from: mB */
    private static int[] m5285mB() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    /* renamed from: mC */
    private static int[] m5286mC() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = m5278c(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = m5278c(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* renamed from: mD */
    private static int[] m5287mD() {
        int i2;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = m5278c(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                int i5 = Opcodes.TABLESWITCH;
                if (i4 == 0) {
                    int i6 = ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? Opcodes.TABLESWITCH : 0);
                    int i7 = ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? Opcodes.TABLESWITCH : 0);
                    i2 = (i3 & 4) == 0 ? 0 : 85;
                    if ((i3 & 64) == 0) {
                        i5 = 0;
                    }
                    iArr[i3] = m5278c(255, i6, i7, i2 + i5);
                } else if (i4 == 8) {
                    int i8 = ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? Opcodes.TABLESWITCH : 0);
                    int i9 = ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? Opcodes.TABLESWITCH : 0);
                    i2 = (i3 & 4) == 0 ? 0 : 85;
                    if ((i3 & 64) == 0) {
                        i5 = 0;
                    }
                    iArr[i3] = m5278c(127, i8, i9, i2 + i5);
                } else if (i4 == 128) {
                    iArr[i3] = m5278c(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = m5278c(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static void m5273a(c cVar, a aVar, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.f4496Qx;
        } else if (i2 == 2) {
            iArr = aVar.f4495Qw;
        } else {
            iArr = aVar.f4494Qv;
        }
        int[] iArr2 = iArr;
        m5275a(cVar.f4504QD, iArr2, i2, i3, i4, paint, canvas);
        m5275a(cVar.f4505QE, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    /* renamed from: a */
    private static void m5275a(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        C1416x c1416x = new C1416x(bArr);
        int i5 = i3;
        int i6 = i4;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (c1416x.m6062pf() != 0) {
            int m6054bQ = c1416x.m6054bQ(8);
            if (m6054bQ != 240) {
                switch (m6054bQ) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArr7 == null ? f4484Qm : bArr7;
                            } else {
                                bArr2 = null;
                                i5 = m5272a(c1416x, iArr, bArr2, i5, i6, paint, canvas);
                                c1416x.m6065pi();
                                break;
                            }
                        } else {
                            bArr3 = bArr5 == null ? f4485Qn : bArr5;
                        }
                        bArr2 = bArr3;
                        i5 = m5272a(c1416x, iArr, bArr2, i5, i6, paint, canvas);
                        c1416x.m6065pi();
                    case 17:
                        if (i2 == 3) {
                            bArr4 = bArr6 == null ? f4486Qo : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        i5 = m5277b(c1416x, iArr, bArr4, i5, i6, paint, canvas);
                        c1416x.m6065pi();
                        break;
                    case 18:
                        i5 = m5279c(c1416x, iArr, null, i5, i6, paint, canvas);
                        break;
                    default:
                        switch (m6054bQ) {
                            case 32:
                                bArr7 = m5276a(4, 4, c1416x);
                                break;
                            case 33:
                                bArr5 = m5276a(4, 8, c1416x);
                                break;
                            case 34:
                                bArr6 = m5276a(16, 8, c1416x);
                                break;
                        }
                }
            } else {
                i6 += 2;
                i5 = i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083 A[LOOP:0: B:2:0x0009->B:13:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0067  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int m5272a(com.applovin.exoplayer2.p063l.C1416x r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.m6054bQ(r3)
            r5 = 1
            if (r4 == 0) goto L14
            r11 = r2
        L12:
            r12 = 1
            goto L61
        L14:
            boolean r4 = r13.m6059ik()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.m6054bQ(r6)
            int r4 = r4 + r6
            int r3 = r13.m6054bQ(r3)
        L24:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L61
        L28:
            boolean r4 = r13.m6059ik()
            if (r4 == 0) goto L31
            r11 = r2
            r4 = 0
            goto L12
        L31:
            int r4 = r13.m6054bQ(r3)
            if (r4 == 0) goto L5e
            if (r4 == r5) goto L5a
            if (r4 == r3) goto L4e
            if (r4 == r6) goto L41
            r11 = r2
            r4 = 0
        L3f:
            r12 = 0
            goto L61
        L41:
            r4 = 8
            int r4 = r13.m6054bQ(r4)
            int r4 = r4 + 29
            int r3 = r13.m6054bQ(r3)
            goto L24
        L4e:
            r4 = 4
            int r4 = r13.m6054bQ(r4)
            int r4 = r4 + 12
            int r3 = r13.m6054bQ(r3)
            goto L24
        L5a:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L61
        L5e:
            r4 = 0
            r11 = 1
            goto L3f
        L61:
            if (r12 == 0) goto L7f
            if (r8 == 0) goto L7f
            if (r15 == 0) goto L69
            r4 = r15[r4]
        L69:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L7f:
            int r10 = r10 + r12
            if (r11 == 0) goto L83
            return r10
        L83:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p053b.C1296b.m5272a(com.applovin.exoplayer2.l.x, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090 A[LOOP:0: B:2:0x0009->B:13:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int m5277b(com.applovin.exoplayer2.p063l.C1416x r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.m6054bQ(r3)
            r5 = 1
            if (r4 == 0) goto L15
            r11 = r2
        L12:
            r12 = 1
            goto L6e
        L15:
            boolean r4 = r13.m6059ik()
            r6 = 3
            if (r4 != 0) goto L2b
            int r3 = r13.m6054bQ(r6)
            if (r3 == 0) goto L28
            int r3 = r3 + 2
            r11 = r2
            r12 = r3
            r4 = 0
            goto L6e
        L28:
            r4 = 0
            r11 = 1
            goto L4d
        L2b:
            boolean r4 = r13.m6059ik()
            r7 = 2
            if (r4 != 0) goto L3f
            int r4 = r13.m6054bQ(r7)
            int r4 = r4 + r3
            int r3 = r13.m6054bQ(r3)
        L3b:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L6e
        L3f:
            int r4 = r13.m6054bQ(r7)
            if (r4 == 0) goto L6b
            if (r4 == r5) goto L67
            if (r4 == r7) goto L5c
            if (r4 == r6) goto L4f
            r11 = r2
            r4 = 0
        L4d:
            r12 = 0
            goto L6e
        L4f:
            r4 = 8
            int r4 = r13.m6054bQ(r4)
            int r4 = r4 + 25
            int r3 = r13.m6054bQ(r3)
            goto L3b
        L5c:
            int r4 = r13.m6054bQ(r3)
            int r4 = r4 + 9
            int r3 = r13.m6054bQ(r3)
            goto L3b
        L67:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L6e
        L6b:
            r11 = r2
            r4 = 0
            goto L12
        L6e:
            if (r12 == 0) goto L8c
            if (r8 == 0) goto L8c
            if (r15 == 0) goto L76
            r4 = r15[r4]
        L76:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L8c:
            int r10 = r10 + r12
            if (r11 == 0) goto L90
            return r10
        L90:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p051i.p053b.C1296b.m5277b(com.applovin.exoplayer2.l.x, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: c */
    private static int m5279c(C1416x c1416x, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int m6054bQ;
        int i4 = i2;
        boolean z2 = false;
        while (true) {
            int m6054bQ2 = c1416x.m6054bQ(8);
            if (m6054bQ2 != 0) {
                z = z2;
                m6054bQ = 1;
            } else if (!c1416x.m6059ik()) {
                int m6054bQ3 = c1416x.m6054bQ(7);
                if (m6054bQ3 != 0) {
                    z = z2;
                    m6054bQ = m6054bQ3;
                    m6054bQ2 = 0;
                } else {
                    m6054bQ2 = 0;
                    z = true;
                    m6054bQ = 0;
                }
            } else {
                z = z2;
                m6054bQ = c1416x.m6054bQ(7);
                m6054bQ2 = c1416x.m6054bQ(8);
            }
            if (m6054bQ != 0 && paint != null) {
                if (bArr != null) {
                    m6054bQ2 = bArr[m6054bQ2];
                }
                paint.setColor(iArr[m6054bQ2]);
                canvas.drawRect(i4, i3, i4 + m6054bQ, i3 + 1, paint);
            }
            i4 += m6054bQ;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    /* renamed from: a */
    private static byte[] m5276a(int i2, int i3, C1416x c1416x) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) c1416x.m6054bQ(i3);
        }
        return bArr;
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$h */
    private static final class h {

        /* renamed from: QV */
        public final int f4530QV;

        /* renamed from: QW */
        public final int f4531QW;

        /* renamed from: Rb */
        public b f4536Rb;

        /* renamed from: Rc */
        public d f4537Rc;

        /* renamed from: QG */
        public final SparseArray<f> f4529QG = new SparseArray<>();

        /* renamed from: QX */
        public final SparseArray<a> f4532QX = new SparseArray<>();

        /* renamed from: QY */
        public final SparseArray<c> f4533QY = new SparseArray<>();

        /* renamed from: QZ */
        public final SparseArray<a> f4534QZ = new SparseArray<>();

        /* renamed from: Ra */
        public final SparseArray<c> f4535Ra = new SparseArray<>();

        public h(int i2, int i3) {
            this.f4530QV = i2;
            this.f4531QW = i3;
        }

        /* renamed from: Y */
        public void m5291Y() {
            this.f4529QG.clear();
            this.f4532QX.clear();
            this.f4533QY.clear();
            this.f4534QZ.clear();
            this.f4535Ra.clear();
            this.f4536Rb = null;
            this.f4537Rc = null;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$b */
    private static final class b {

        /* renamed from: QA */
        public final int f4498QA;

        /* renamed from: QB */
        public final int f4499QB;

        /* renamed from: Qy */
        public final int f4500Qy;

        /* renamed from: Qz */
        public final int f4501Qz;

        /* renamed from: dE */
        public final int f4502dE;
        public final int height;

        public b(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f4502dE = i2;
            this.height = i3;
            this.f4500Qy = i4;
            this.f4501Qz = i5;
            this.f4498QA = i6;
            this.f4499QB = i7;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$d */
    private static final class d {

        /* renamed from: QF */
        public final int f4507QF;

        /* renamed from: QG */
        public final SparseArray<e> f4508QG;

        /* renamed from: Z */
        public final int f4509Z;

        /* renamed from: mH */
        public final int f4510mH;

        public d(int i2, int i3, int i4, SparseArray<e> sparseArray) {
            this.f4507QF = i2;
            this.f4510mH = i3;
            this.f4509Z = i4;
            this.f4508QG = sparseArray;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$e */
    private static final class e {

        /* renamed from: QH */
        public final int f4511QH;

        /* renamed from: QI */
        public final int f4512QI;

        public e(int i2, int i3) {
            this.f4511QH = i2;
            this.f4512QI = i3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$f */
    private static final class f {

        /* renamed from: Ju */
        public final int f4513Ju;

        /* renamed from: QJ */
        public final boolean f4514QJ;

        /* renamed from: QK */
        public final int f4515QK;

        /* renamed from: QL */
        public final int f4516QL;

        /* renamed from: QM */
        public final int f4517QM;

        /* renamed from: QN */
        public final int f4518QN;

        /* renamed from: QO */
        public final int f4519QO;

        /* renamed from: QP */
        public final SparseArray<g> f4520QP;

        /* renamed from: dE */
        public final int f4521dE;
        public final int height;

        /* renamed from: zD */
        public final int f4522zD;

        public f(int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, SparseArray<g> sparseArray) {
            this.f4522zD = i2;
            this.f4514QJ = z;
            this.f4521dE = i3;
            this.height = i4;
            this.f4515QK = i5;
            this.f4513Ju = i6;
            this.f4516QL = i7;
            this.f4517QM = i8;
            this.f4518QN = i9;
            this.f4519QO = i10;
            this.f4520QP = sparseArray;
        }

        /* renamed from: a */
        public void m5290a(f fVar) {
            SparseArray<g> sparseArray = fVar.f4520QP;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                this.f4520QP.put(sparseArray.keyAt(i2), sparseArray.valueAt(i2));
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$g */
    private static final class g {

        /* renamed from: QQ */
        public final int f4523QQ;

        /* renamed from: QR */
        public final int f4524QR;

        /* renamed from: QS */
        public final int f4525QS;

        /* renamed from: QT */
        public final int f4526QT;

        /* renamed from: QU */
        public final int f4527QU;

        /* renamed from: bs */
        public final int f4528bs;

        public g(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f4528bs = i2;
            this.f4523QQ = i3;
            this.f4524QR = i4;
            this.f4525QS = i5;
            this.f4526QT = i6;
            this.f4527QU = i7;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$a */
    private static final class a {

        /* renamed from: Qv */
        public final int[] f4494Qv;

        /* renamed from: Qw */
        public final int[] f4495Qw;

        /* renamed from: Qx */
        public final int[] f4496Qx;

        /* renamed from: zD */
        public final int f4497zD;

        public a(int i2, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f4497zD = i2;
            this.f4494Qv = iArr;
            this.f4495Qw = iArr2;
            this.f4496Qx = iArr3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.i.b.b$c */
    private static final class c {

        /* renamed from: QC */
        public final boolean f4503QC;

        /* renamed from: QD */
        public final byte[] f4504QD;

        /* renamed from: QE */
        public final byte[] f4505QE;

        /* renamed from: zD */
        public final int f4506zD;

        public c(int i2, boolean z, byte[] bArr, byte[] bArr2) {
            this.f4506zD = i2;
            this.f4503QC = z;
            this.f4504QD = bArr;
            this.f4505QE = bArr2;
        }
    }
}
