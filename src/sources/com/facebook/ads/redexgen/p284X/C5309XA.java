package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.redexgen.p284X.InterfaceC3990BL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.XA */
/* loaded from: assets/audience_network.dex */
public final class C5309XA<T extends InterfaceC3990BL> implements InterfaceC3989BK<T>, InterfaceC3972B1<T> {
    public static byte[] A0D;
    public static String[] A0E = {"ANYLgz", "oJggquXjFajkvVakw", "NhfBTMehdsUwmjJG25", "fCdIhqwNOTcaInr5tUyGNlroBtV", "OEWoY1V4f4faBwRg332bHxVOSHWwx21M", "QEXYlj0kmMt4ztT6jdLWJjem", "2UI8DlmhQXrJ84vyuAUmahlNAt", "mJ2nqf9sK7no"};
    public int A00;
    public Looper A01;
    public byte[] A02;
    public final int A03;
    public final C3978B7 A04;
    public final InterfaceC3996BR<T> A05;
    public final InterfaceC4000BV A06;
    public final HashMap<String, String> A07;
    public final List<C5310XB<T>> A08;
    public final List<C5310XB<T>> A09;
    public final UUID A0A;
    public final boolean A0B;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/XA<TT;>.MediaDrmHandler; */
    public volatile HandlerC3981BA A0C;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = copyOfRange[i5] ^ i4;
            String[] strArr = A0E;
            if (strArr[1].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0E[4] = "NBGjCtubpQRAXyW4McbyIV8QsblEY4y1";
            copyOfRange[i5] = (byte) (i6 ^ 105);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{105, 72, 75, 76, 88, 65, 89, 105, 95, 64, 126, 72, 94, 94, 68, 66, 67, 96, 74, 95, 53, 3, 28, 56, 31, 24, 5, 53, 16, 5, 16, 81, 30, 31, 29, 8, 81, 18, 30, 31, 5, 16, 24, 31, 2, 81, 18, 30, 28, 28, 30, 31, 81, 33, 34, 34, 57, 81, 34, 18, 25, 20, 28, 20, 53, 16, 5, 16, 95, 81, 48, 2, 2, 4, 28, 24, 31, 22, 81, 2, 4, 1, 1, 30, 3, 5, 81, 23, 30, 3, 75, 81, 31, 30, 31, 77, 119, 118, 119, 103, 48, 54, Base64.padSymbol, 48, 98, 100, 111, 114};
    }

    static {
        A03();
    }

    public static DrmInitData.SchemeData A00(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.A01);
        int i2 = 0;
        while (true) {
            boolean z2 = false;
            if (i2 >= drmInitData.A01) {
                break;
            }
            DrmInitData.SchemeData A01 = drmInitData.A01(i2);
            if (A01.A02(uuid) || (C38629E.A01.equals(uuid) && A01.A02(C38629E.A02))) {
                z2 = true;
            }
            if (z2 && (A01.A04 != null || z)) {
                arrayList.add(A01);
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (C38629E.A05.equals(uuid)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i3);
                int A00 = schemeData.A01() ? C4040CJ.A00(schemeData.A04) : -1;
                if (C4377Hx.A02 < 23 && A00 == 0) {
                    return schemeData;
                }
                if (C4377Hx.A02 >= 23 && A00 == 1) {
                    return schemeData;
                }
            }
        }
        return (DrmInitData.SchemeData) arrayList.get(0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    public final void A04(Handler handler, InterfaceC3979B8 interfaceC3979B8) {
        this.A04.A03(handler, interfaceC3979B8);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3989BK
    public final InterfaceC3988BJ<T> A2X(Looper looper, DrmInitData drmInitData) {
        Looper looper2 = this.A01;
        C4336HI.A04(looper2 == null || looper2 == looper);
        if (this.A09.isEmpty()) {
            this.A01 = looper;
            if (this.A0C == null) {
                this.A0C = new HandlerC3981BA(this, looper);
            }
        }
        DrmInitData.SchemeData schemeData = null;
        C5310XB<T> c5310xb = null;
        if (this.A02 == null && (schemeData = A00(drmInitData, this.A0A, false)) == null) {
            C3982BB c3982bb = new C3982BB(this.A0A);
            this.A04.A04(c3982bb);
            return new C5308X9(new C3986BH(c3982bb));
        }
        if (!this.A0B) {
            if (!this.A09.isEmpty()) {
                c5310xb = this.A09.get(0);
            }
        } else {
            byte[] bArr = schemeData != null ? schemeData.A04 : null;
            if (A0E[7].length() == 0) {
                throw new RuntimeException();
            }
            A0E[7] = "zebyso9QALf6mFi2tznux8P";
            Iterator<C5310XB<T>> it = this.A09.iterator();
            while (true) {
                if (it.hasNext()) {
                    C5310XB<T> next = it.next();
                    if (next.A0M(bArr)) {
                        c5310xb = next;
                        break;
                    }
                } else {
                    c5310xb = null;
                    break;
                }
            }
        }
        if (c5310xb == null) {
            c5310xb = new C5310XB<>(this.A0A, this.A05, this, schemeData, this.A00, this.A02, this.A07, this.A06, looper, this.A04, this.A03);
            this.A09.add(c5310xb);
        }
        c5310xb.A0G();
        return c5310xb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
    
        if (r4.equals(r5) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ca, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        if (r4.equals(r5) != false) goto L27;
     */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3989BK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A46(com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r7) {
        /*
            r6 = this;
            byte[] r0 = r6.A02
            r3 = 1
            if (r0 == 0) goto L6
            return r3
        L6:
            java.util.UUID r0 = r6.A0A
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData$SchemeData r0 = A00(r7, r0, r3)
            r4 = 0
            if (r0 != 0) goto L60
            int r5 = r7.A01
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C5309XA.A0E
            r0 = 7
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 0
            if (r1 == r0) goto Lcc
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5309XA.A0E
            java.lang.String r1 = "Gq1nb8ZpgvmUzJpUyLgmbdlX"
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "zEBygY"
            r0 = 0
            r2[r0] = r1
            if (r5 != r3) goto Lcb
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData$SchemeData r1 = r7.A01(r4)
            java.util.UUID r0 = com.facebook.ads.redexgen.p284X.C38629E.A02
            boolean r0 = r1.A02(r0)
            if (r0 == 0) goto Lcb
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r2 = 20
            r1 = 72
            r0 = 24
            java.lang.String r0 = A01(r2, r1, r0)
            java.lang.StringBuilder r1 = r4.append(r0)
            java.util.UUID r0 = r6.A0A
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r4 = r0.toString()
            r2 = 0
            r1 = 20
            r0 = 68
            java.lang.String r0 = A01(r2, r1, r0)
            android.util.Log.w(r0, r4)
        L60:
            java.lang.String r5 = r7.A02
            if (r5 == 0) goto L73
            r2 = 100
            r1 = 4
            r0 = 58
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L74
        L73:
            return r3
        L74:
            r2 = 92
            r1 = 4
            r0 = 21
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto Lba
            r2 = 96
            r1 = 4
            r0 = 125(0x7d, float:1.75E-43)
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto Lba
            r2 = 104(0x68, float:1.46E-43)
            r1 = 4
            r0 = 104(0x68, float:1.46E-43)
            java.lang.String r4 = A01(r2, r1, r0)
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5309XA.A0E
            r0 = 6
            r1 = r2[r0]
            r0 = 2
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto Lc3
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5309XA.A0E
            java.lang.String r1 = "bzvSTEO2NGjBPpa5noKORqr6ZpHh1m8T"
            r0 = 4
            r2[r0] = r1
            boolean r0 = r4.equals(r5)
            if (r0 == 0) goto Lca
        Lba:
            int r1 = com.facebook.ads.redexgen.p284X.C4377Hx.A02
            r0 = 25
            if (r1 < r0) goto Lc1
        Lc0:
            return r3
        Lc1:
            r3 = 0
            goto Lc0
        Lc3:
            boolean r0 = r4.equals(r5)
            if (r0 == 0) goto Lca
            goto Lba
        Lca:
            return r3
        Lcb:
            return r4
        Lcc:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5309XA.A46(com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData):boolean");
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3972B1
    public final void ACb() {
        for (C5310XB<T> c5310xb : this.A08) {
            String[] strArr = A0E;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            A0E[4] = "E3b0MKGlV7Qlh8NFsi3ziriRt4u9XqXm";
            c5310xb.A0H();
        }
        this.A08.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3972B1
    public final void ACc(Exception exc) {
        Iterator<C5310XB<T>> it = this.A08.iterator();
        while (it.hasNext()) {
            it.next().A0K(exc);
        }
        this.A08.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3972B1
    public final void AE4(C5310XB<T> c5310xb) {
        this.A08.add(c5310xb);
        if (this.A08.size() == 1) {
            c5310xb.A0I();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BJ != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XA != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T extends com.facebook.ads.redexgen.X.BL> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XB != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T extends com.facebook.ads.redexgen.X.BL> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3989BK
    public final void AEU(InterfaceC3988BJ<T> interfaceC3988BJ) {
        if (interfaceC3988BJ instanceof C5308X9) {
            return;
        }
        C5310XB<T> c5310xb = (C5310XB) interfaceC3988BJ;
        if (c5310xb.A0L()) {
            this.A09.remove(c5310xb);
            if (this.A08.size() > 1 && this.A08.get(0) == c5310xb) {
                List<C5310XB<T>> list = this.A08;
                if (A0E[7].length() == 0) {
                    throw new RuntimeException();
                }
                String[] strArr = A0E;
                strArr[1] = "8HEKS9j6P5APhESSR";
                strArr[3] = "SFo7ZRHt72jFDiQQTk8v57UjUPr";
                list.get(1).A0I();
            }
            this.A08.remove(c5310xb);
        }
    }
}
