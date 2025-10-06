package com.facebook.ads.redexgen.p284X;

import android.os.ConditionVariable;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

/* renamed from: com.facebook.ads.redexgen.X.Uw */
/* loaded from: assets/audience_network.dex */
public final class C5174Uw implements InterfaceC4320H2 {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"PZs3vIZtp1syVhF", "iN5G7Jyo65HiG11v5U3JAI3rcjEJu9Fh", "jWadhCo9gqYR1xuZ5eOebDdRLwIuwzoe", "5aVgPmkb9WO9SFxkSTOlcah0CKuDVehn", "Qok3N", "7mg38N8lomez8u4EtBpwlNJo", "Crj8XVI7aaG6XCZYe", "vguL8XPuWTEOQDWRTomV5"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final InterfaceC5176Uy A02;
    public final C4328HA A03;
    public final File A04;
    public final HashMap<String, ArrayList<InterfaceC4319H1>> A05;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 90);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        String[] strArr = A08;
        if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
            throw new RuntimeException();
        }
        A08[3] = "N0vjWbyGqBS98Run3kOI6tTmnpu8bGoB";
        A07 = new byte[]{67, 108, 109, 118, 106, 103, 112, 34, 81, 107, 111, 114, 110, 103, 65, 99, 97, 106, 103, 34, 107, 108, 113, 118, 99, 108, 97, 103, 34, 119, 113, 103, 113, 34, 118, 106, 103, 34, 100, 109, 110, 102, 103, 112, 56, 34, 48, 10, 14, 19, 15, 6, 32, 2, 0, 11, 6, 121, 67, 71, 90, 70, 79, 105, 75, 73, 66, 79, 4, 67, 68, 67, 94, 67, 75, 70, 67, 80, 79, 2, 3, 96, 71, 92, 65, 90, 93, 84, 19, 90, 93, 87, 86, 75, 19, 85, 90, 95, 86, 19, 85, 82, 90, 95, 86, 87, 20, 22, 20, 31, 18, 19, 40, 20, 24, 25, 3, 18, 25, 3, 40, 30, 25, 19, 18, 15, 89, 18, 15, 30};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized void A4K(File file) throws C4318H0 {
        C4336HI.A04(!this.A01);
        C5173Uv A00 = C5173Uv.A00(file, this.A03);
        C4336HI.A04(A00 != null);
        C4327H9 A092 = this.A03.A09(A00.A04);
        C4336HI.A01(A092);
        C4336HI.A04(A092.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long A002 = C4331HD.A00(A092.A05());
            if (A002 != -1) {
                C4336HI.A04(A00.A02 + A00.A01 <= A002);
            }
            A0A(A00);
            this.A03.A0G();
            notifyAll();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized NavigableSet<C4324H6> A6C(String str) {
        C4327H9 A092;
        C4336HI.A04(!this.A01);
        A092 = this.A03.A09(str);
        return (A092 == null || A092.A0C()) ? new TreeSet() : new TreeSet((Collection) A092.A08());
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public C5174Uw(File file, InterfaceC5176Uy interfaceC5176Uy) {
        this(file, interfaceC5176Uy, null, false);
    }

    public C5174Uw(File file, InterfaceC5176Uy interfaceC5176Uy, C4328HA c4328ha) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = interfaceC5176Uy;
            this.A03 = c4328ha;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new C4333HF(this, A03(57, 24, 112), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 88) + file);
    }

    public C5174Uw(File file, InterfaceC5176Uy interfaceC5176Uy, byte[] bArr, boolean z) {
        this(file, interfaceC5176Uy, new C4328HA(file, bArr, z));
    }

    private C5173Uv A00(String str, long j2) throws C4318H0 {
        C5173Uv span;
        C4327H9 A092 = this.A03.A09(str);
        if (A092 == null) {
            C5173Uv A02 = C5173Uv.A02(str, j2);
            if (A08[7].length() == 15) {
                throw new RuntimeException();
            }
            A08[3] = "R7TEvDOiyk4OKBf9PsOT39P5pIR22NMD";
            return A02;
        }
        while (true) {
            span = A092.A06(j2);
            if (!span.A05 || span.A03.exists()) {
                break;
            }
            A05();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized C5173Uv AFk(String str, long j2) throws InterruptedException, C4318H0 {
        C5173Uv span;
        while (true) {
            span = AFl(str, j2);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized C5173Uv AFl(String str, long j2) throws C4318H0 {
        C4336HI.A04(!this.A01);
        C5173Uv A00 = A00(str, j2);
        if (A00.A05) {
            C5173Uv cacheSpan = this.A03.A09(str).A07(A00);
            A0C(A00, cacheSpan);
            return cacheSpan;
        }
        C4327H9 A0A = this.A03.A0A(str);
        if (A0A.A0D()) {
            return null;
        }
        A0A.A0B(true);
        return A00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] listFiles = this.A04.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (!file.getName().equals(A03(106, 24, 45))) {
                C5173Uv A00 = file.length() > 0 ? C5173Uv.A00(file, this.A03) : null;
                if (A00 != null) {
                    A0A(A00);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (C4318H0 e2) {
            Log.e(A03(46, 11, 57), A03(81, 25, 105), e2);
        }
    }

    private void A05() throws C4318H0 {
        ArrayList arrayList = new ArrayList();
        Iterator<C4327H9> it = this.A03.A0D().iterator();
        while (it.hasNext()) {
            Iterator<C5173Uv> it2 = it.next().A08().iterator();
            while (it2.hasNext()) {
                C5173Uv next = it2.next();
                if (!next.A03.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            A08((C4324H6) arrayList.get(i2), false);
        }
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(C4324H6 c4324h6) {
        ArrayList<InterfaceC4319H1> arrayList = this.A05.get(c4324h6.A04);
        if (arrayList != null) {
            for (int i2 = arrayList.size() - 1; i2 >= 0; i2--) {
                arrayList.get(i2).AD1(this, c4324h6);
            }
        }
        this.A02.AD1(this, c4324h6);
    }

    private void A08(C4324H6 c4324h6, boolean z) throws C4318H0 {
        C4327H9 A092 = this.A03.A09(c4324h6.A04);
        if (A092 == null || !A092.A0E(c4324h6)) {
            return;
        }
        this.A00 -= c4324h6.A01;
        if (z) {
            try {
                this.A03.A0H(A092.A03);
                this.A03.A0G();
            } finally {
                A07(c4324h6);
            }
        }
    }

    private void A0A(C5173Uv c5173Uv) {
        this.A03.A0A(c5173Uv.A04).A09(c5173Uv);
        this.A00 += c5173Uv.A01;
        A0B(c5173Uv);
    }

    private void A0B(C5173Uv c5173Uv) {
        ArrayList<InterfaceC4319H1> arrayList = this.A05.get(c5173Uv.A04);
        if (arrayList != null) {
            for (int i2 = arrayList.size() - 1; i2 >= 0; i2--) {
                arrayList.get(i2).AD0(this, c5173Uv);
            }
        }
        this.A02.AD0(this, c5173Uv);
    }

    private void A0C(C5173Uv c5173Uv, C4324H6 c4324h6) {
        ArrayList<InterfaceC4319H1> arrayList = this.A05.get(c5173Uv.A04);
        if (arrayList != null) {
            int size = arrayList.size();
            String[] strArr = A08;
            if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "YjLi8Ea68WiaTq3";
            strArr2[4] = "ACi8R";
            for (int i2 = size - 1; i2 >= 0; i2--) {
                arrayList.get(i2).AD2(this, c5173Uv, c4324h6);
            }
        }
        this.A02.AD2(this, c5173Uv, c4324h6);
    }

    public static synchronized boolean A0D(File file) {
        synchronized (C5174Uw.class) {
            if (A06) {
                return true;
            }
            return A09.add(file.getAbsoluteFile());
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized void A3W(String str, C4332HE c4332he) throws C4318H0 {
        C4336HI.A04(!this.A01);
        this.A03.A0I(str, c4332he);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized long A6A() {
        C4336HI.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized long A6B(String str, long j2, long j3) {
        C4327H9 cachedContent;
        C4336HI.A04(!this.A01);
        cachedContent = this.A03.A09(str);
        return cachedContent != null ? cachedContent.A04(j2, j3) : -j3;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized long A6Q(String str) {
        return C4331HD.A00(A6R(str));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized InterfaceC4330HC A6R(String str) {
        C4336HI.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized void AES(C4324H6 c4324h6) {
        C4336HI.A04(!this.A01);
        C4327H9 A092 = this.A03.A09(c4324h6.A04);
        C4336HI.A01(A092);
        C4336HI.A04(A092.A0D());
        A092.A0B(false);
        this.A03.A0H(A092.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized void AEZ(C4324H6 c4324h6) throws C4318H0 {
        C4336HI.A04(!this.A01);
        A08(c4324h6, true);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized void AFD(String str, long j2) throws C4318H0 {
        C4332HE mutations = new C4332HE();
        C4331HD.A05(mutations, j2);
        A3W(str, mutations);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4320H2
    public final synchronized File AFi(String str, long j2, long j3) throws C4318H0 {
        C4327H9 A092;
        C4336HI.A04(!this.A01);
        A092 = this.A03.A09(str);
        C4336HI.A01(A092);
        C4336HI.A04(A092.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.AD3(this, str, j2, j3);
        return C5173Uv.A04(this.A04, A092.A02, j2, System.currentTimeMillis());
    }
}
