package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.facebook.ads.redexgen.X.bA */
/* loaded from: assets/audience_network.dex */
public final class C5554bA implements InterfaceC330900 {
    public static byte[] A09;
    public static String[] A0A = {"2hmAfzTadn", "1uDqsMr9wv4o5ZghfCOZg4FuDp7sllqp", "nT1KYDstdBBAZ5nN", "UVqk4rMzzgqbiyaJgpoGMOUy0jQCoEBq", "ewXxsmpHr", "rT44HeCpkJQ", "C3kiv90mrVS0BL1BSM5Dfu9lHf0n3Csl", "grgxNBq6hb"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final C331708 A02;
    public final InterfaceC33300L A04;
    public final C37537S A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final C33190A A03 = new C33190A();

    /* JADX WARN: Failed to calculate best type for var: r5v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:636)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0106: INVOKE 
      (r9v1 ?? I:com.facebook.ads.redexgen.X.0L)
      (r10 I:java.lang.String)
      (r11 I:int)
      (r12 I:java.lang.String)
      (r13 I:java.lang.Long)
      (r14 I:java.lang.Long)
      (r15 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.AEH(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:50:0x00fb */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0120: INVOKE 
      (r9v0 ?? I:com.facebook.ads.redexgen.X.0L)
      (r10 I:java.lang.String)
      (r11 I:int)
      (r12 I:java.lang.String)
      (r13 I:java.lang.Long)
      (r14 I:java.lang.Long)
      (r15 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.AEH(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:56:0x0115 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0105: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:50:0x00fb */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011f: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:56:0x0115 */
    private File A02(C331506 c331506, String str, String str2, int i2, C331809 c331809) {
        C331506 c3315062;
        String AEH;
        C331506 c3315063;
        String AEH2;
        C5550b6 c5550b6;
        String A03 = A03(222, 22, 68);
        try {
            String str3 = str;
            long currentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            C5550b6 c5550b62 = new C5550b6(file, new C4226FU(C4403IP.A0N(this.A05)));
            if (c5550b62.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 106) + c5550b62.A00.getName();
                }
                this.A06.put(str3, file);
                c5550b62.A06();
                this.A04.AEI(str3, true, c331506);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, 117) + c5550b62.A00.getName();
            }
            if (!c331809.A04()) {
                return null;
            }
            this.A04.AEI(str3, false, c331506);
            int i3 = 0;
            while (true) {
                if (i3 >= this.A00) {
                    c5550b6 = c5550b62;
                    break;
                }
                try {
                    str3 = str3;
                    c5550b6 = c5550b62;
                    try {
                        A05(this.A05, c5550b62, str3, i2, i3, currentTimeMillis);
                        break;
                    } catch (C33260H e2) {
                        e = e2;
                        if (i3 == this.A00 - 1) {
                            A06(c5550b6);
                            if (e instanceof C5551b7) {
                                throw ((C5551b7) e);
                            }
                            if (e instanceof C5548b4) {
                                throw ((C5548b4) e);
                            }
                        }
                        i3++;
                        c5550b62 = c5550b6;
                    }
                } catch (C33260H e3) {
                    e = e3;
                    c5550b6 = c5550b62;
                }
                i3++;
                c5550b62 = c5550b6;
            }
            int A032 = c5550b6.A03();
            c5550b6.A06();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            c331809.A00().A4R(file, this.A04);
            this.A06.put(str3, file);
            this.A04.AEH(str3, 2112, null, Long.valueOf(A032), Long.valueOf(currentTimeMillis2), c331506);
            return file;
        } catch (C5548b4 e4) {
            this.A04.AEH(AEH2, 2113, e4.toString(), null, null, c3315063);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, A03, e4);
            return null;
        } catch (C5551b7 e5) {
            this.A04.AEH(AEH, 2119, e5.toString(), null, null, c3315062);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, A03, e5);
            return null;
        }
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = copyOfRange[i5] - i4;
            String[] strArr = A0A;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "m9U6X0moZlc";
            strArr2[7] = "IfCNkNm6kG";
            copyOfRange[i5] = (byte) (i6 - 76);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-105, -33, -40, -22, -105, -39, -36, -36, -27, -105, -32, -27, -21, -36, -23, -23, -20, -25, -21, -36, -37, -91, -63, -75, -5, -2, 1, -6, -75, -8, 1, -6, -10, 3, -6, -7, -49, -75, -125, 117, -106, -55, -55, -70, -62, -59, -55, -113, 117, -7, 23, 25, 30, 31, 36, 29, -42, 28, 31, 34, 27, -42, 25, 37, 35, 38, 34, 27, 42, 27, -42, 4, 34, 36, 41, 42, 47, 40, -31, 39, 42, 45, 38, -31, 47, 48, 53, -31, 36, 48, 46, 49, 45, 38, 53, 38, -31, -91, -61, -59, -54, -53, -48, -55, -126, -47, -56, -126, -32, -2, 11, -60, 17, -67, 0, 9, 12, 16, 2, -67, 0, -2, 0, 5, 2, -67, 3, 6, 9, 2, -53, -80, -50, -37, -108, -31, -115, -33, -46, -50, -47, -115, -50, -32, -32, -46, -31, -32, -101, -69, -39, -26, -97, -20, -104, -22, -35, -39, -36, -104, -28, -35, -26, -33, -20, -32, -104, -25, -34, -104, -72, -39, -32, -39, -24, -35, -30, -37, -108, -41, -43, -41, -36, -39, -108, -38, -35, -32, -39, -108, -43, -38, -24, -39, -26, -108, -39, -20, -41, -39, -39, -40, -35, -30, -37, -108, -26, -39, -24, -26, -19, -108, -43, -24, -24, -39, -31, -28, -24, -25, -82, -108, -43, 2, 2, -1, 2, -80, -13, -15, -13, -8, -7, -2, -9, -80, 4, -8, -11, -80, -10, -7, -4, -11, -54, -9, -9, -12, -9, -91, -24, -15, -22, -26, -13, -18, -13, -20, -91, -21, -18, -15, -22, -72, -27, -27, -30, -27, -109, -42, -33, -30, -26, -36, -31, -38, -109, -26, -30, -24, -27, -42, -40, -72, -35, -46, -34, -36, -33, -37, -44, -29, -44, -113, -31, -44, -30, -33, -34, -35, -30, -44, -99, -65, -35, -28, -44, -39, -46, -117, -33, -38, -117, -35, -48, -52, -49, -117, -73, -70, -60, -51, -125, -68, -65, -62, -69, -125, -71, -73, -71, -66, -69, -18, 0, 0, -14, 1, -57, -68, -68, -68, 5, 8, 11, 4, -39, -50, -50, -50, 0, 13, 3, 17, 14, 8, 3, -2, 0, 18, 18, 4, 19, -50};
        String[] strArr = A0A;
        if (strArr[1].charAt(5) == strArr[3].charAt(5)) {
            throw new RuntimeException();
        }
        A0A[6] = "1YrvosXM8zHw8wsMUb3ulJ8Xgx5scBHO";
    }

    static {
        A04();
        A0B = C5554bA.class.getSimpleName();
    }

    public C5554bA(C37537S c37537s, C331708 c331708, InterfaceC33300L interfaceC33300L) {
        this.A05 = c37537s;
        this.A08 = c331708.A02();
        this.A00 = c331708.A00();
        this.A04 = interfaceC33300L;
        this.A01 = c331708.A01();
        this.A02 = c331708;
    }

    public static C5552b8 A00(Context context, String str) throws C33260H {
        try {
            InputStream open = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr, 0, bArr.length);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return new C5552b8(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (IOException e2) {
            throw new C33260H(A03(131, 18, 33), e2);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x01b2, code lost:
    
        if (r4 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01ba, code lost:
    
        if (r4 != false) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0106 A[Catch: all -> 0x0121, 0H -> 0x0123, TRY_LEAVE, TryCatch #15 {0H -> 0x0123, all -> 0x0121, blocks: (B:86:0x007c, B:21:0x0106, B:24:0x0119, B:78:0x0100, B:79:0x00ba, B:81:0x00c2), top: B:85:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0119 A[Catch: all -> 0x0121, 0H -> 0x0123, TRY_ENTER, TRY_LEAVE, TryCatch #15 {0H -> 0x0123, all -> 0x0121, blocks: (B:86:0x007c, B:21:0x0106, B:24:0x0119, B:78:0x0100, B:79:0x00ba, B:81:0x00c2), top: B:85:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a A[Catch: all -> 0x0163, 0H -> 0x0165, TRY_ENTER, TryCatch #14 {0H -> 0x0165, all -> 0x0163, blocks: (B:5:0x0051, B:7:0x0089, B:22:0x0113, B:55:0x0125, B:68:0x010a, B:70:0x0110, B:75:0x00f2, B:76:0x00f9), top: B:4:0x0051 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A05(android.content.Context r24, com.facebook.ads.redexgen.p284X.C5550b6 r25, java.lang.String r26, int r27, int r28, long r29) throws com.facebook.ads.redexgen.p284X.C33260H {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5554bA.A05(android.content.Context, com.facebook.ads.redexgen.X.b6, java.lang.String, int, int, long):void");
    }

    private void A06(C5550b6 c5550b6) {
        try {
            File A04 = c5550b6.A04();
            if (A04.exists()) {
                c5550b6.A06();
                boolean delete = A04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(Opcodes.TABLESWITCH, 52, 40) + delete);
                }
            }
        } catch (Exception e2) {
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 81), e2);
            }
        }
    }

    private boolean A07(C5550b6 c5550b6) {
        try {
            c5550b6.A05();
            return true;
        } catch (C5548b4 e2) {
            boolean z = this.A08;
            if (A0A[6].charAt(7) == 'U') {
                throw new RuntimeException();
            }
            A0A[6] = "AEs2mSbxTVyMZvMH4XlDgcN9VznTkYzp";
            if (z) {
                Log.e(A0B, A03(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 19, 57), e2);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> C331102<T> A08(C331506 c331506, C331809<T> c331809) {
        Semaphore semaphore;
        if (c331809.A03()) {
            File file = this.A06.get(c331506.A09);
            if (file != null) {
                this.A04.AEI(c331506.A09, true, c331506);
                return c331809.A00().A3I(file, this.A04);
            }
            this.A04.AEI(c331506.A09, false, c331506);
            return new C331102<>(false, null);
        }
        String str = c331506.A09;
        String str2 = c331506.A04;
        StringBuilder sb = new StringBuilder();
        String baseUrl = this.A03.A03(str);
        String extension = sb.append(baseUrl).append(str2).toString();
        synchronized (this.A07) {
            semaphore = this.A07.get(extension);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(extension, semaphore);
            }
            try {
            } catch (Throwable th) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                    throw th;
                }
            }
        }
        try {
            semaphore.acquire();
            File A02 = A02(c331506, str, extension, this.A01, c331809);
            if (A02 != null) {
                C331102<T> A3I = c331809.A00().A3I(A02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                }
                return A3I;
            }
            C331102<T> c331102 = new C331102<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
            }
            return c331102;
        } catch (InterruptedException unused) {
            if (this.A08) {
                StringBuilder sb2 = new StringBuilder();
                String baseUrl2 = A03(97, 11, 22);
                StringBuilder append = sb2.append(baseUrl2).append(str);
                String baseUrl3 = A03(0, 22, 43);
                append.append(baseUrl3).toString();
            }
            C331102<T> c3311022 = new C331102<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
                return c3311022;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC330900
    public final C331102<Bitmap> AEh(C331506 c331506, boolean z) {
        return A08(c331506, new C331809(new C5557bD(c331506.A01, c331506.A00, this.A02.A04(), this.A02.A03(), z)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC330900
    public final File AEi(C331506 c331506) {
        C331809 c331809 = new C331809(new C5556bC());
        c331809.A01(true);
        c331809.A02(false);
        return (File) A08(c331506, c331809).A00();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC330900
    public final String AEj(C331506 c331506) {
        return (String) A08(c331506, new C331809(new C5555bB())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC330900
    public final String AEk(C331506 c331506) {
        C331809 c331809 = new C331809(new C5555bB());
        c331809.A01(true);
        c331809.A02(false);
        return (String) A08(c331506, c331809).A00();
    }
}
