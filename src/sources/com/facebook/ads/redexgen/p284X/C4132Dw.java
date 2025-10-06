package com.facebook.ads.redexgen.p284X;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.locks.Lock;

/* renamed from: com.facebook.ads.redexgen.X.Dw */
/* loaded from: assets/audience_network.dex */
public class C4132Dw extends AbstractC5367Y6<String> {
    public static byte[] A08;
    public static String[] A09 = {"l", "T0JdG9ZEnLfTeCeftC9G7d8cUsVG3XZb", "aLcPLzyPnyiGnlL0eBnocVG2Im", "W3EwFUE7CvVeZV", "t2q4fu0Y0bIBimY2SigNyotMmunbmEsF", "TUpEXXUjgi8xLksArOVlucAVZCM", "AqOn5F5Mae0spU5kh0gbanyLcs", "chqW8UrgIl8Ef4OOKimE4h"};
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C37627b A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Map A07;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 32);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A08 = new byte[]{-112, -115, -96, -115, -114, -115, -97, -111};
    }

    static {
        A02();
    }

    public C4132Dw(C37627b c37627b, String str, String str2, int i2, double d2, double d3, String str3, Map map) {
        this.A03 = c37627b;
        this.A06 = str;
        this.A05 = str2;
        this.A02 = i2;
        this.A01 = d2;
        this.A00 = d3;
        this.A04 = str3;
        this.A07 = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC37657e
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final String A03() {
        C5370Y9 c5370y9;
        Lock lock;
        C5370Y9 c5370y92;
        Lock lock2;
        C5370Y9 c5370y93;
        Lock lock3;
        C5370Y9 c5370y94;
        C5369Y8 c5369y8;
        C5368Y7 c5368y7;
        Lock lock4;
        C5370Y9 c5370y95;
        String A01 = A01(0, 8, 12);
        c5370y9 = this.A03.A01;
        c5370y9.A07().A8b(this.A06);
        if (TextUtils.isEmpty(this.A05)) {
            return null;
        }
        lock = C37627b.A08;
        lock.lock();
        String[] strArr = A09;
        if (strArr[6].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[1] = "mqnyRlomjFPPGlBu5iJ3A4HRnrnsorAH";
        strArr2[4] = "vLAqNnzkqKgbXCY8NZfbbPBhHyGRm9s6";
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.A03.A0E();
                sQLiteDatabase.beginTransaction();
                c5369y8 = this.A03.A02;
                c5368y7 = this.A03.A03;
                String A0E = c5369y8.A0E(c5368y7.A0C(this.A05), this.A02, this.A06, this.A01, this.A00, this.A04, this.A07);
                sQLiteDatabase.setTransactionSuccessful();
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Exception e2) {
                        c5370y95 = this.A03.A01;
                        c5370y95.A07().A9M(A01, C37847x.A0z, new C37857y(e2));
                    }
                }
                lock4 = C37627b.A08;
                lock4.unlock();
                return A0E;
            } catch (Throwable th) {
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Exception e3) {
                        c5370y94 = this.A03.A01;
                        c5370y94.A07().A9M(A01, C37847x.A0z, new C37857y(e3));
                    }
                }
                lock3 = C37627b.A08;
                lock3.unlock();
                throw th;
            }
        } catch (Exception e4) {
            A01(EnumC37647d.A06);
            c5370y92 = this.A03.A01;
            c5370y92.A07().A9M(A01, C37847x.A0y, new C37857y(e4));
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                try {
                    if (sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                } catch (Exception e5) {
                    c5370y93 = this.A03.A01;
                    c5370y93.A07().A9M(A01, C37847x.A0z, new C37857y(e5));
                }
            }
            lock2 = C37627b.A08;
            lock2.unlock();
            return null;
        }
    }
}
