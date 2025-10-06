package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.p433io.encoding.Base64;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.6Q */
/* loaded from: assets/audience_network.dex */
public final class C37026Q {
    public static InterfaceC330900 A0A;
    public static List<String> A0B;
    public static byte[] A0C;
    public static String[] A0D = {"8gkZjHnxCvZyg7TzwjjGeSdvls9L7Gam", "fcbSC3ja3K2jNylkxCBC51G6bXitMdQ0", "2foOCT", "ocB0m3", "KfMQJM794wt5IuG", "feDb68pnVWWOEqV45c", "KnEa0S3Tnigt4irEXno07XBXpnYxFsFq", "aK1UKkDbG3zR1xh0x3umKxUvmkPLseuR"};
    public static final String A0E;
    public static final Map<String, C331506> A0F;
    public static final Map<String, C37046S> A0G;
    public long A00;
    public C4427In A01;
    public final C37036R A03;
    public final C37537S A04;
    public final boolean A08;
    public final boolean A09;
    public final Map<String, Bitmap> A07 = Collections.synchronizedMap(new HashMap());
    public final Handler A02 = new Handler(Looper.getMainLooper());
    public final List<Callable<Boolean>> A05 = new ArrayList();
    public final List<Callable<Boolean>> A06 = new ArrayList();

    public static String A08(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0C, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 10);
        }
        return new String(copyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AtomicBoolean A0D(ArrayList<Callable<Boolean>> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<Callable<Boolean>> it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String[] strArr = A0D;
            if (strArr[3].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0D[5] = "";
            if (!hasNext) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                try {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Boolean bool = (Boolean) ((Future) it2.next()).get();
                        atomicBoolean.set(atomicBoolean.get() && bool != null && bool.booleanValue());
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    Log.e(A0E, A08(78, 42, 23), e2);
                    atomicBoolean.set(false);
                }
                return atomicBoolean;
            }
            arrayList2.add(ExecutorC4595La.A02().submit(it.next()));
        }
    }

    public static void A0F() {
        A0C = new byte[]{123, -82, -85, -82, 124, -80, 123, -81, 107, -103, -103, 107, -105, -104, 107, 107, 96, 126, Byte.MIN_VALUE, -123, -126, Base64.padSymbol, -112, -111, 126, -113, -111, -126, -127, 75, -119, -89, -87, -82, -81, -76, -83, 102, -87, -75, -77, -74, -78, -85, -70, -85, -113, -83, -81, -76, -75, -70, -77, 108, -78, -83, -75, -72, -79, -80, Byte.MAX_VALUE, -99, -97, -92, -91, -86, -93, 92, -81, -80, -99, -82, -80, -95, -96, 106, 106, 106, 102, -103, -124, -122, -111, -107, -118, -112, -113, 65, -104, -119, -118, -115, -122, 65, -122, -103, -122, -124, -106, -107, -118, -113, -120, 65, -124, -126, -124, -119, -122, 65, -123, -112, -104, -113, -115, -112, -126, -123, -108, 79, -86, 122, Byte.MAX_VALUE, -87, Byte.MAX_VALUE, Byte.MAX_VALUE, -79, -81, -79, -74, -77, -111, -67, -69, -66, -70, -77, -62, -73, -67, -68, -106, -67, -67, -71, 120, 118, 120, 125, 122, 91, 118, 126, -127, -118, -121, 122, 93, -124, -124, Byte.MIN_VALUE, -120, -101, -120, -122, -104, -105, -120, -24, -21, -35, -32, -27, -24, -38, -35, -40, -19, -30, -26, -34, -40, -26, -20, -96, -107, -100, -92};
    }

    static {
        A0F();
        A0E = C37026Q.class.getSimpleName();
        A0F = Collections.synchronizedMap(new HashMap());
        A0G = Collections.synchronizedMap(new HashMap());
    }

    public C37026Q(C37537S c37537s) {
        this.A04 = c37537s;
        this.A03 = C37036R.A06(c37537s.A01());
        this.A08 = C4403IP.A2E(c37537s);
        this.A09 = C4403IP.A2M(c37537s, C4888QJ.A03());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.07] */
    public static synchronized InterfaceC330900 A03(C5370Y9 c5370y9) {
        InterfaceC330900 interfaceC330900;
        synchronized (C37026Q.class) {
            if (A0A == null) {
                A0A = C331001.A00(c5370y9, new Object() { // from class: com.facebook.ads.redexgen.X.07
                    public int A00;
                    public int A01;
                    public boolean A02;
                    public boolean A03;
                    public boolean A04;

                    public final C331607 A00(int i2) {
                        this.A00 = i2;
                        return this;
                    }

                    public final C331607 A01(int i2) {
                        this.A01 = i2;
                        return this;
                    }

                    public final C331607 A02(boolean z) {
                        this.A02 = z;
                        return this;
                    }

                    public final C331607 A03(boolean z) {
                        this.A03 = z;
                        return this;
                    }

                    public final C331607 A04(boolean z) {
                        this.A04 = z;
                        return this;
                    }

                    public final C331708 A05() {
                        return new C331708(this.A00, this.A02, this.A01, this.A03, this.A04);
                    }
                }.A00(C4403IP.A05(c5370y9)).A02(c5370y9.A04().A8o()).A01(-1).A03(C4403IP.A0m(c5370y9)).A04(C4403IP.A2L(c5370y9)).A05(), A05(c5370y9));
            }
            interfaceC330900 = A0A;
        }
        return interfaceC330900;
    }

    public static C331506 A04(C37537S c37537s, String str) {
        C331506 c331506 = A0F.get(str);
        if (C37056T.A06(c37537s) && c331506 != null) {
            C331506 storedCacheData = new C331506(c331506);
            return storedCacheData;
        }
        C331506 storedCacheData2 = new C331506(str);
        return storedCacheData2;
    }

    public static C5375YE A05(C5370Y9 c5370y9) {
        return new C5375YE(c5370y9);
    }

    public static synchronized List<String> A09(C37537S c37537s) {
        List<String> list;
        synchronized (C37026Q.class) {
            if (A0B == null) {
                ArrayList arrayList = new ArrayList();
                A0B = arrayList;
                A0J(arrayList, c37537s);
            }
            list = A0B;
        }
        return list;
    }

    public static void A0H(C37537S c37537s, String str) {
        C37046S c37046s;
        if (C37056T.A06(c37537s) && !TextUtils.isEmpty(str) && (c37046s = A0G.get(str)) != null) {
            c37046s.A00 = A08(Opcodes.INVOKESTATIC, 4, 35);
            C5370Y9 A01 = c37537s.A01();
            C4892QN A05 = C4892QN.A05(A01);
            String A08 = C4892QN.A08(A01, C4535Kc.A00(str));
            if (A08 == null) {
                A08 = str;
            }
            C37056T.A04(c37537s, c37046s, A05.A0H(A08));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(EnumC4426Im enumC4426Im) {
        if (this.A01 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(A08(Opcodes.IRETURN, 12, 111), C4581LM.A04(this.A00));
        this.A01.A04(enumC4426Im, hashMap);
    }

    public static void A0J(List<String> cacheDirs, C37537S c37537s) {
        A0K(cacheDirs, C5554bA.A01(c37537s));
        A0K(cacheDirs, C37036R.A07(c37537s));
    }

    public static void A0K(List<String> list, File file) {
        String path;
        if (file == null || (path = file.getPath()) == null) {
            return;
        }
        String[] strArr = A0D;
        String str = strArr[3];
        String path2 = strArr[2];
        if (str.length() != path2.length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[3] = "Vghlgc";
        strArr2[2] = "qwUey9";
        String path3 = A08(0, 0, 127);
        if (path != path3) {
            String path4 = path.toLowerCase(Locale.getDefault());
            list.add(path4);
        }
    }

    public final Bitmap A0M(String str) {
        return this.A07.get(str);
    }

    public final Bitmap A0N(String str, int i2, int i3) {
        if (this.A08) {
            C331506 A04 = A04(this.A04, str);
            A04.A03 = A08(Opcodes.INVOKESTATIC, 4, 35);
            A04.A01 = i3;
            A04.A00 = i2;
            return A03(this.A04.A01()).AEh(A04, true).A00();
        }
        return this.A03.A0E(this.A04, str, i2, i3, A08(Opcodes.JSR, 4, 114));
    }

    public final File A0O(String str) {
        C331506 A04 = A04(this.A04, str);
        A04.A03 = A08(Opcodes.INVOKESTATIC, 4, 35);
        return A03(this.A04.A01()).AEi(A04);
    }

    public final File A0P(String str) {
        if (this.A08) {
            return A0O(str);
        }
        return this.A03.A0F(str);
    }

    public final String A0Q(String str) {
        if (this.A08) {
            return A0R(str);
        }
        return this.A03.A0G(str);
    }

    public final String A0R(String str) {
        C331506 A04 = A04(this.A04, str);
        A04.A03 = A08(Opcodes.INVOKESTATIC, 4, 35);
        String AEk = A03(this.A04.A01()).AEk(A04);
        return AEk != null ? AEk : str;
    }

    public final String A0S(String str) {
        if (this.A09) {
            A0H(this.A04, str);
            return str;
        }
        return A0R(str);
    }

    public final void A0T() {
        C4468JU.A05(A08(126, 19, 68), A08(30, 16, 60), A08(0, 8, 64));
    }

    public final void A0U() {
        C4468JU.A05(A08(Opcodes.I2B, 16, 11), A08(46, 14, 66), A08(120, 6, 61));
    }

    public final void A0V() {
        this.A07.clear();
    }

    public final void A0W(InterfaceC36946I interfaceC36946I, C36956J c36956j) {
        C4468JU.A05(A08(Opcodes.IF_ICMPLT, 7, 25), A08(60, 18, 50), A08(8, 8, 44));
        this.A00 = System.currentTimeMillis();
        C37056T.A02(this.A04, c36956j, C37056T.A07, A08(16, 14, 19), -1L);
        ExecutorC4595La.A03().execute(new C5376YF(this, new ArrayList(this.A05), c36956j, interfaceC36946I, new ArrayList(this.A06)));
        this.A05.clear();
        this.A06.clear();
    }

    public final void A0X(C36986M c36986m) {
        this.A05.add(new CallableC36996N(this, c36986m));
    }

    public final void A0Y(C36986M c36986m) {
        c36986m.A05 = true;
        this.A06.add(new CallableC36996N(this, c36986m));
    }

    public final void A0Z(C36986M c36986m) {
        c36986m.A05 = true;
        if (this.A09) {
            this.A06.add(new CallableC36976L(this, c36986m));
        } else {
            this.A06.add(new CallableC36996N(this, c36986m));
        }
    }

    public final void A0a(C36986M c36986m) {
        if (this.A09) {
            this.A05.add(new CallableC36976L(this, c36986m));
        } else {
            this.A05.add(new CallableC36996N(this, c36986m));
        }
    }

    public final void A0b(final C37006O c37006o) {
        Callable<Boolean> callable = new Callable<Boolean>(c37006o) { // from class: com.facebook.ads.redexgen.X.6P
            public static byte[] A02;
            public static String[] A03 = {"jwTNBF52XqMGgcVEiQTwvXvSBsl43Bcu", "zl9XISU", "9LwyCiCzMXmNgkxTRjX8XUqiNT4UlidW", "Jar4Zz8ck96tLH67JFbLbWmYESMeU49V", "Yd8bjyjazIom6Oxe2tnjIAJyfdSlHwWG", "VgUZ5KaBAYbzt3oMIew8EQ4BA2c", "hXTgBapwd4emagenALPcDOSBW5zmdf3H", "17k"};
            public final C37006O A00;

            public static String A01(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
                int i5 = 0;
                while (true) {
                    int length = copyOfRange.length;
                    if (A03[1].length() == 32) {
                        throw new RuntimeException();
                    }
                    A03[3] = "";
                    if (i5 >= length) {
                        return new String(copyOfRange);
                    }
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 48);
                    i5++;
                }
            }

            public static void A02() {
                A02 = new byte[]{-20, -16, -28, -22, -24};
            }

            static {
                A02();
            }

            {
                this.A00 = c37006o;
            }

            private final Boolean A00() {
                C37537S c37537s;
                boolean z;
                C37537S c37537s2;
                InterfaceC330900 A032;
                boolean z2;
                boolean z3;
                C37036R c37036r;
                Map map;
                if (C4499K0.A02(this)) {
                    return null;
                }
                try {
                    TrafficStats.setThreadStatsTag(61453);
                    C331506 c331506 = new C331506(this.A00.A07, this.A00.A06, this.A00.A05, A01(0, 5, 83), this.A00.A01, this.A00.A02);
                    c331506.A01 = this.A00.A04;
                    c331506.A00 = this.A00.A03;
                    c37537s = C37026Q.this.A04;
                    if (C37056T.A06(c37537s)) {
                        map = C37026Q.A0F;
                        map.put(this.A00.A07, c331506);
                    }
                    z = C37026Q.this.A08;
                    boolean precacheResult = false;
                    if (A03[3].length() != 5) {
                        A03[4] = "CZcPy1KhLDdCOlGcBT5xxsnRB32IUDMD";
                        if (!z) {
                            c37036r = C37026Q.this.A03;
                            if (c37036r.A0D(this.A00) != null) {
                                precacheResult = true;
                            }
                        } else {
                            c37537s2 = C37026Q.this.A04;
                            A032 = C37026Q.A03(c37537s2.A01());
                            precacheResult = A032.AEh(c331506, false).A01();
                        }
                        C37086W c37086w = this.A00.A00;
                        if (c37086w != null && c37086w.A02()) {
                            int A00 = c37086w.A00();
                            int A01 = c37086w.A01();
                            if (A00 <= 0 || A01 <= 0) {
                                z2 = C37026Q.this.A08;
                                if (z2) {
                                    A04(this.A00.A07, c331506);
                                } else {
                                    A03(this.A00.A03, this.A00.A04);
                                }
                            } else {
                                z3 = C37026Q.this.A08;
                                if (z3) {
                                    c331506.A00 = A00;
                                    c331506.A01 = A01;
                                    A04(this.A00.A07, c331506);
                                } else {
                                    A03(A00, A01);
                                }
                            }
                        }
                        return Boolean.valueOf(precacheResult);
                    }
                    throw new RuntimeException();
                } catch (Throwable th) {
                    C4499K0.A00(th, this);
                    return null;
                }
            }

            private void A03(int i2, int i3) {
                C37036R c37036r;
                C37537S c37537s;
                Map map;
                c37036r = C37026Q.this.A03;
                c37537s = C37026Q.this.A04;
                Bitmap A0E2 = c37036r.A0E(c37537s, this.A00.A07, i2, i3, this.A00.A01);
                if (A0E2 == null) {
                    return;
                }
                map = C37026Q.this.A07;
                map.put(this.A00.A07, A0E2);
            }

            private void A04(String str, C331506 c331506) {
                C37537S c37537s;
                InterfaceC330900 A032;
                Map map;
                c37537s = C37026Q.this.A04;
                A032 = C37026Q.A03(c37537s.A01());
                Bitmap A00 = A032.AEh(c331506, true).A00();
                if (A00 == null) {
                    return;
                }
                map = C37026Q.this.A07;
                map.put(str, A00);
            }

            @Override // java.util.concurrent.Callable
            public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
                if (C4499K0.A02(this)) {
                    return null;
                }
                try {
                    return A00();
                } catch (Throwable th) {
                    C4499K0.A00(th, this);
                    return null;
                }
            }
        };
        if (!c37006o.A02) {
            this.A05.add(callable);
        } else {
            this.A06.add(callable);
        }
    }

    public final void A0c(C37006O c37006o) {
        c37006o.A02 = true;
        A0b(c37006o);
    }

    public final void A0d(C4427In c4427In) {
        this.A01 = c4427In;
    }
}
