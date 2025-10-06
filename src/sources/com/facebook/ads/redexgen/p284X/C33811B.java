package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.1B */
/* loaded from: assets/audience_network.dex */
public final class C33811B extends AbstractC35073E implements InterfaceC4352HY {
    public static byte[] A0E;
    public static String[] A0F = {"2QlMa6qwn7PgdSN4l85jvs7nWajl1MES", "7IDLWOxlh1sFSIB31zRzFYQ7PMnWp72Y", "sIqK", "BoflpFUQeBwwM6pd17Qd", "rQg4TubfQMsXj8fsx3Kc9qFAo71Wl6cI", "0mBM", "Xb0wUTlMwSXhcbJOEuklFsawZUYnk", "6gVYRFlBQUgMJoz7eJC1LBuasB8Ybt5d"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final C3935AQ A0C;
    public final InterfaceC3941AW A0D;

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 67);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{37, 39, 50, 68, 57, 47, 41, 68, 11, 11, 9, 68, 14, 15, 9, 6, 4, 17, 103, 46, 38, 38, 46, 37, 44, 103, 59, 40, 62, 103, 45, 44, 42, 38, 45, 44, 59, 111, 96, 106, 124, 97, 103, 106, 32, 125, 97, 104, 122, 121, 111, 124, 107, 32, 98, 107, 111, 96, 108, 111, 109, 101, 108, 120, 105, 100, 98, 34, Byte.MAX_VALUE, 108, 122, Base64.padSymbol, 54, Utf8.REPLACEMENT_BYTE, 48, 48, 59, 50, 115, Base64.padSymbol, 49, 43, 48, 42, 59, 54, 33, 60, Utf8.REPLACEMENT_BYTE, 39, 54, 13, 0, 23, 10, 20, 9, 17, 0, 82, 94, 71, 18, 86, 81, 79, 74, 75, 18, 76, 86, 69, 90, 3, 7, 3, 11, 47, 45, 54, 48, 45, 54, 43, 38, 125, 111, 99, 126, 98, 107, 35, 124, 111, 122, 107, 29, 15, 3, 29, 27, 0, 9, 72, 87, 64, 93, 84, 94, 70, 87};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C33811B(Context context, InterfaceC4082D4 interfaceC4082D4, InterfaceC3989BK<C5305X6> interfaceC3989BK, boolean z, Handler handler, InterfaceC3936AR interfaceC3936AR, C3921AC c3921ac, InterfaceC3928AJ... interfaceC3928AJArr) {
        this(context, interfaceC4082D4, interfaceC3989BK, z, handler, interfaceC3936AR, new C5320XL(c3921ac, interfaceC3928AJArr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C33811B(Context context, InterfaceC4082D4 interfaceC4082D4, InterfaceC3989BK<C5305X6> interfaceC3989BK, boolean z, Handler handler, InterfaceC3936AR interfaceC3936AR, InterfaceC3941AW interfaceC3941AW) {
        super(1, interfaceC4082D4, interfaceC3989BK, z);
        this.A0B = context.getApplicationContext();
        this.A0D = interfaceC3941AW;
        this.A0C = new C3935AQ(handler, interfaceC3936AR);
        interfaceC3941AW.AFJ(new C5318XJ(this));
    }

    private int A00(C4077Cy c4077Cy, Format format) {
        PackageManager packageManager;
        if (C4377Hx.A02 < 24 && A04(15, 22, 10).equals(c4077Cy.A02)) {
            boolean z = true;
            if (C4377Hx.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null) {
                boolean needsRawDecoderWorkaround = packageManager.hasSystemFeature(A04(37, 25, 77));
                if (needsRawDecoderWorkaround) {
                    z = false;
                }
            }
            if (z) {
                return -1;
            }
        }
        return format.A09;
    }

    private final int A01(C4077Cy c4077Cy, Format format, Format[] formatArr) {
        int maxInputSize = A00(c4077Cy, format);
        return maxInputSize;
    }

    private final MediaFormat A02(Format format, String str, int i2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(113, 4, 45), str);
        mediaFormat.setInteger(A04(71, 13, 29), format.A05);
        mediaFormat.setInteger(A04(125, 11, 77), format.A0C);
        C4088DA.A06(mediaFormat, format.A0P);
        C4088DA.A04(mediaFormat, A04(99, 14, 124), i2);
        if (C4377Hx.A02 >= 23) {
            mediaFormat.setInteger(A04(117, 8, 28), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long A6Y = this.A0D.A6Y(A8q());
        if (A6Y != Long.MIN_VALUE) {
            if (!this.A08) {
                long newCurrentPositionUs = this.A05;
                A6Y = Math.max(newCurrentPositionUs, A6Y);
            }
            this.A05 = A6Y;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (C4377Hx.A02 < 24 && A04(0, 15, 41).equals(str)) {
            if (A04(136, 7, 45).equals(C4377Hx.A05)) {
                if (!C4377Hx.A03.startsWith(A04(Opcodes.D2L, 8, 113)) && !C4377Hx.A03.startsWith(A04(84, 7, 16))) {
                    boolean startsWith = C4377Hx.A03.startsWith(A04(91, 8, 38));
                    if (A0F[0].charAt(11) == 'E') {
                        throw new RuntimeException();
                    }
                    A0F[7] = "opGrTNmI0QvRBzLgsKXfoISibxDPDheH";
                    if (startsWith) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int A00 = C4354Ha.A00(str);
        return A00 != 0 && this.A0D.A8p(A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A12() {
        try {
            this.A0D.AEO();
            try {
                super.A12();
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                String[] strArr = A0F;
                if (strArr[5].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                A0F[0] = "oD9vMZ2y7vvHJ8P8Vn8jWHJMMQFHYWzQ";
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.A12();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A13() {
        super.A13();
        this.A0D.ADs();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A15(long j2, boolean z) throws C38689K {
        super.A15(j2, z);
        this.A0D.reset();
        this.A05 = j2;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.AbstractC4121Dl
    public final void A16(boolean z) throws C38689K {
        super.A16(z);
        this.A0C.A05(this.A0U);
        int i2 = A11().A00;
        if (i2 != 0) {
            this.A0D.A5R(i2);
        } else {
            this.A0D.A54();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final int A1A(MediaCodec mediaCodec, C4077Cy c4077Cy, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bb, code lost:
    
        if (r6 != (-1)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        if (r4.A0G(r17.A0C) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c7, code lost:
    
        if (r17.A05 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cf, code lost:
    
        if (r4.A0F(r17.A05) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00db, code lost:
    
        if (r6 != (-1)) goto L49;
     */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A1B(com.facebook.ads.redexgen.p284X.InterfaceC4082D4 r15, com.facebook.ads.redexgen.p284X.InterfaceC3989BK<com.facebook.ads.redexgen.p284X.C5305X6> r16, com.facebook.ads.internal.exoplayer2.thirdparty.Format r17) throws com.facebook.ads.redexgen.p284X.C4085D7 {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C33811B.A1B(com.facebook.ads.redexgen.X.D4, com.facebook.ads.redexgen.X.BK, com.facebook.ads.internal.exoplayer2.thirdparty.Format):int");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final C4077Cy A1E(InterfaceC4082D4 interfaceC4082D4, Format format, boolean z) throws C4085D7 {
        C4077Cy passthroughDecoderInfo;
        if (A09(format.A0O) && (passthroughDecoderInfo = interfaceC4082D4.A7U()) != null) {
            return passthroughDecoderInfo;
        }
        return super.A1E(interfaceC4082D4, format, z);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final void A1H() throws C38689K {
        try {
            this.A0D.ADt();
        } catch (C3940AV e2) {
            throw C38689K.A01(e2, A0y());
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:17:0x006a */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1K(android.media.MediaCodec r11, android.media.MediaFormat r12) throws com.facebook.ads.redexgen.p284X.C38689K {
        /*
            r10 = this;
            android.media.MediaFormat r3 = r10.A06
            if (r3 == 0) goto L3c
            r2 = 113(0x71, float:1.58E-43)
            r1 = 4
            r0 = 45
            java.lang.String r0 = A04(r2, r1, r0)
            java.lang.String r3 = r3.getString(r0)
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C33811B.A0F
            r0 = 5
            r1 = r2[r0]
            r0 = 2
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L29
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L29:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C33811B.A0F
            java.lang.String r1 = "rkxX"
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "9ODr"
            r0 = 2
            r2[r0] = r1
            int r3 = com.facebook.ads.redexgen.p284X.C4354Ha.A00(r3)
            android.media.MediaFormat r12 = r10.A06
            goto L3e
        L3c:
            int r3 = r10.A04
        L3e:
            r2 = 71
            r1 = 13
            r0 = 29
            java.lang.String r0 = A04(r2, r1, r0)
            int r4 = r12.getInteger(r0)
            r2 = 125(0x7d, float:1.75E-43)
            r1 = 11
            r0 = 77
            java.lang.String r0 = A04(r2, r1, r0)
            int r5 = r12.getInteger(r0)
            boolean r0 = r10.A09
            if (r0 == 0) goto L71
            r1 = 6
            if (r4 != r1) goto L71
            int r0 = r10.A00
            if (r0 >= r1) goto L71
            int[] r7 = new int[r0]
            r1 = 0
        L68:
            int r0 = r10.A00
            if (r1 >= r0) goto L72
            r7[r1] = r1
            int r1 = r1 + 1
            goto L68
        L71:
            r7 = 0
        L72:
            com.facebook.ads.redexgen.X.AW r2 = r10.A0D     // Catch: com.facebook.ads.redexgen.p284X.C3937AS -> L7d
            r6 = 0
            int r8 = r10.A02     // Catch: com.facebook.ads.redexgen.p284X.C3937AS -> L7d
            int r9 = r10.A03     // Catch: com.facebook.ads.redexgen.p284X.C3937AS -> L7d
            r2.A4M(r3, r4, r5, r6, r7, r8, r9)     // Catch: com.facebook.ads.redexgen.p284X.C3937AS -> L7d
            return
        L7d:
            r1 = move-exception
            int r0 = r10.A0y()
            com.facebook.ads.redexgen.X.9K r0 = com.facebook.ads.redexgen.p284X.C38689K.A01(r1, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C33811B.A1K(android.media.MediaCodec, android.media.MediaFormat):void");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final void A1L(Format format) throws C38689K {
        int i2;
        super.A1L(format);
        this.A0C.A03(format);
        if (A04(62, 9, 78).equals(format.A0O)) {
            i2 = format.A0A;
        } else {
            i2 = 2;
        }
        this.A04 = i2;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final void A1M(C5313XE c5313xe) {
        if (this.A07 && !c5313xe.A03()) {
            if (Math.abs(c5313xe.A00 - this.A05) > 500000) {
                this.A05 = c5313xe.A00;
            }
            this.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final void A1N(C4077Cy c4077Cy, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c4077Cy, format, A19());
        this.A09 = A08(c4077Cy.A02);
        this.A0A = c4077Cy.A04;
        MediaFormat A02 = A02(format, c4077Cy.A01 == null ? A04(62, 9, 78) : c4077Cy.A01, this.A01);
        mediaCodec.configure(A02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = A02;
            String A04 = A04(113, 4, 45);
            String codecMimeType = format.A0O;
            A02.setString(A04, codecMimeType);
            return;
        }
        this.A06 = null;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final void A1O(String str, long j2, long j3) {
        this.A0C.A06(str, j2, j3);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E
    public final boolean A1P(long j2, long j3, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i2, int i3, long j4, boolean z) throws C38689K {
        if (this.A0A && (i3 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i2, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i2, false);
            this.A0U.A08++;
            this.A0D.A8K();
            return true;
        }
        try {
            if (!this.A0D.A8H(byteBuffer, j4)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i2, false);
            this.A0U.A06++;
            return true;
        } catch (C3938AT | C3940AV e2) {
            throw C38689K.A01(e2, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4121Dl, com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final InterfaceC4352HY A7F() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f A7Z() {
        return this.A0D.A7Z();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final long A7c() {
        if (A7t() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4121Dl, com.facebook.ads.redexgen.p284X.InterfaceC38989p
    public final void A8L(int i2, Object obj) throws C38689K {
        switch (i2) {
            case 2:
                this.A0D.setVolume(((Float) obj).floatValue());
                break;
            case 3:
                this.A0D.AF8((C3920AB) obj);
                break;
            default:
                super.A8L(i2, obj);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A8q() {
        return super.A8q() && this.A0D.A8q();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35073E, com.facebook.ads.redexgen.p284X.InterfaceC5327XS
    public final boolean A90() {
        return this.A0D.A8P() || super.A90();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f AFP(C38889f c38889f) {
        return this.A0D.AFP(c38889f);
    }
}
