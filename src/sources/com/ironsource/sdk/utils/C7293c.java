package com.ironsource.sdk.utils;

import java.io.UnsupportedEncodingException;

/* renamed from: com.ironsource.sdk.utils.c */
/* loaded from: classes3.dex */
public final class C7293c {

    /* renamed from: d */
    private static final byte[] f18594d = {Byte.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a */
    private b f18595a;

    /* renamed from: b */
    private b f18596b;

    /* renamed from: c */
    private int[] f18597c = new int[16];

    /* renamed from: com.ironsource.sdk.utils.c$b */
    private class b {

        /* renamed from: a */
        private boolean f18598a;

        /* renamed from: b */
        private int[] f18599b;

        /* renamed from: c */
        private long f18600c;

        /* renamed from: d */
        private byte[] f18601d;

        private b() {
            this.f18598a = true;
            this.f18599b = new int[4];
            this.f18601d = new byte[64];
            m23858a();
        }

        /* renamed from: a */
        static /* synthetic */ long m23857a(b bVar, long j2) {
            long j3 = bVar.f18600c + j2;
            bVar.f18600c = j3;
            return j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m23858a() {
            int[] iArr = this.f18599b;
            iArr[0] = 1732584193;
            iArr[1] = -271733879;
            iArr[2] = -1732584194;
            iArr[3] = 271733878;
            this.f18600c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m23866f(b bVar) {
            byte[] bArr = bVar.f18601d;
            byte[] bArr2 = this.f18601d;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            int[] iArr = bVar.f18599b;
            int[] iArr2 = this.f18599b;
            System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
            this.f18598a = bVar.f18598a;
            this.f18600c = bVar.f18600c;
        }
    }

    C7293c() {
        this.f18595a = new b();
        this.f18596b = new b();
        m23856c();
    }

    /* renamed from: a */
    private static int m23837a(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i2 + ((i4 & i3) | (i5 & (~i3))) + i6 + i8;
        return ((i9 >>> (32 - i7)) | (i9 << i7)) + i3;
    }

    /* renamed from: a */
    public static String m23838a(String str) {
        C7293c c7293c = new C7293c();
        c7293c.m23853b(str);
        return c7293c.m23852b();
    }

    /* renamed from: a */
    private static String m23839a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            int i2 = b2 & 255;
            if (i2 < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i2));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private void m23840a(b bVar, byte[] bArr, int i2, int i3) {
        int i4 = 0;
        this.f18596b.f18598a = false;
        if (i3 + i2 > bArr.length) {
            i3 = bArr.length - i2;
        }
        int i5 = ((int) (bVar.f18600c >>> 3)) & 63;
        b.m23857a(bVar, i3 << 3);
        int i6 = 64 - i5;
        if (i3 >= i6) {
            System.arraycopy(bArr, i2, bVar.f18601d, i5, i6);
            m23841a(bVar, m23844a(bVar.f18601d, 64, 0));
            while (i6 + 63 < i3) {
                m23841a(bVar, m23844a(bArr, 64, i6));
                i6 += 64;
            }
            i4 = i6;
            i5 = 0;
        }
        if (i4 < i3) {
            for (int i7 = i4; i7 < i3; i7++) {
                bVar.f18601d[(i5 + i7) - i4] = bArr[i7 + i2];
            }
        }
    }

    /* renamed from: a */
    private static void m23841a(b bVar, int[] iArr) {
        int i2 = bVar.f18599b[0];
        int i3 = bVar.f18599b[1];
        int i4 = bVar.f18599b[2];
        int i5 = bVar.f18599b[3];
        int m23837a = m23837a(i2, i3, i4, i5, iArr[0], 7, -680876936);
        int m23837a2 = m23837a(i5, m23837a, i3, i4, iArr[1], 12, -389564586);
        int m23837a3 = m23837a(i4, m23837a2, m23837a, i3, iArr[2], 17, 606105819);
        int m23837a4 = m23837a(i3, m23837a3, m23837a2, m23837a, iArr[3], 22, -1044525330);
        int m23837a5 = m23837a(m23837a, m23837a4, m23837a3, m23837a2, iArr[4], 7, -176418897);
        int m23837a6 = m23837a(m23837a2, m23837a5, m23837a4, m23837a3, iArr[5], 12, 1200080426);
        int m23837a7 = m23837a(m23837a3, m23837a6, m23837a5, m23837a4, iArr[6], 17, -1473231341);
        int m23837a8 = m23837a(m23837a4, m23837a7, m23837a6, m23837a5, iArr[7], 22, -45705983);
        int m23837a9 = m23837a(m23837a5, m23837a8, m23837a7, m23837a6, iArr[8], 7, 1770035416);
        int m23837a10 = m23837a(m23837a6, m23837a9, m23837a8, m23837a7, iArr[9], 12, -1958414417);
        int m23837a11 = m23837a(m23837a7, m23837a10, m23837a9, m23837a8, iArr[10], 17, -42063);
        int m23837a12 = m23837a(m23837a8, m23837a11, m23837a10, m23837a9, iArr[11], 22, -1990404162);
        int m23837a13 = m23837a(m23837a9, m23837a12, m23837a11, m23837a10, iArr[12], 7, 1804603682);
        int m23837a14 = m23837a(m23837a10, m23837a13, m23837a12, m23837a11, iArr[13], 12, -40341101);
        int m23837a15 = m23837a(m23837a11, m23837a14, m23837a13, m23837a12, iArr[14], 17, -1502002290);
        int m23837a16 = m23837a(m23837a12, m23837a15, m23837a14, m23837a13, iArr[15], 22, 1236535329);
        int m23845b = m23845b(m23837a13, m23837a16, m23837a15, m23837a14, iArr[1], 5, -165796510);
        int m23845b2 = m23845b(m23837a14, m23845b, m23837a16, m23837a15, iArr[6], 9, -1069501632);
        int m23845b3 = m23845b(m23837a15, m23845b2, m23845b, m23837a16, iArr[11], 14, 643717713);
        int m23845b4 = m23845b(m23837a16, m23845b3, m23845b2, m23845b, iArr[0], 20, -373897302);
        int m23845b5 = m23845b(m23845b, m23845b4, m23845b3, m23845b2, iArr[5], 5, -701558691);
        int m23845b6 = m23845b(m23845b2, m23845b5, m23845b4, m23845b3, iArr[10], 9, 38016083);
        int m23845b7 = m23845b(m23845b3, m23845b6, m23845b5, m23845b4, iArr[15], 14, -660478335);
        int m23845b8 = m23845b(m23845b4, m23845b7, m23845b6, m23845b5, iArr[4], 20, -405537848);
        int m23845b9 = m23845b(m23845b5, m23845b8, m23845b7, m23845b6, iArr[9], 5, 568446438);
        int m23845b10 = m23845b(m23845b6, m23845b9, m23845b8, m23845b7, iArr[14], 9, -1019803690);
        int m23845b11 = m23845b(m23845b7, m23845b10, m23845b9, m23845b8, iArr[3], 14, -187363961);
        int m23845b12 = m23845b(m23845b8, m23845b11, m23845b10, m23845b9, iArr[8], 20, 1163531501);
        int m23845b13 = m23845b(m23845b9, m23845b12, m23845b11, m23845b10, iArr[13], 5, -1444681467);
        int m23845b14 = m23845b(m23845b10, m23845b13, m23845b12, m23845b11, iArr[2], 9, -51403784);
        int m23845b15 = m23845b(m23845b11, m23845b14, m23845b13, m23845b12, iArr[7], 14, 1735328473);
        int m23845b16 = m23845b(m23845b12, m23845b15, m23845b14, m23845b13, iArr[12], 20, -1926607734);
        int m23846c = m23846c(m23845b13, m23845b16, m23845b15, m23845b14, iArr[5], 4, -378558);
        int m23846c2 = m23846c(m23845b14, m23846c, m23845b16, m23845b15, iArr[8], 11, -2022574463);
        int m23846c3 = m23846c(m23845b15, m23846c2, m23846c, m23845b16, iArr[11], 16, 1839030562);
        int m23846c4 = m23846c(m23845b16, m23846c3, m23846c2, m23846c, iArr[14], 23, -35309556);
        int m23846c5 = m23846c(m23846c, m23846c4, m23846c3, m23846c2, iArr[1], 4, -1530992060);
        int m23846c6 = m23846c(m23846c2, m23846c5, m23846c4, m23846c3, iArr[4], 11, 1272893353);
        int m23846c7 = m23846c(m23846c3, m23846c6, m23846c5, m23846c4, iArr[7], 16, -155497632);
        int m23846c8 = m23846c(m23846c4, m23846c7, m23846c6, m23846c5, iArr[10], 23, -1094730640);
        int m23846c9 = m23846c(m23846c5, m23846c8, m23846c7, m23846c6, iArr[13], 4, 681279174);
        int m23846c10 = m23846c(m23846c6, m23846c9, m23846c8, m23846c7, iArr[0], 11, -358537222);
        int m23846c11 = m23846c(m23846c7, m23846c10, m23846c9, m23846c8, iArr[3], 16, -722521979);
        int m23846c12 = m23846c(m23846c8, m23846c11, m23846c10, m23846c9, iArr[6], 23, 76029189);
        int m23846c13 = m23846c(m23846c9, m23846c12, m23846c11, m23846c10, iArr[9], 4, -640364487);
        int m23846c14 = m23846c(m23846c10, m23846c13, m23846c12, m23846c11, iArr[12], 11, -421815835);
        int m23846c15 = m23846c(m23846c11, m23846c14, m23846c13, m23846c12, iArr[15], 16, 530742520);
        int m23846c16 = m23846c(m23846c12, m23846c15, m23846c14, m23846c13, iArr[2], 23, -995338651);
        int m23847d = m23847d(m23846c13, m23846c16, m23846c15, m23846c14, iArr[0], 6, -198630844);
        int m23847d2 = m23847d(m23846c14, m23847d, m23846c16, m23846c15, iArr[7], 10, 1126891415);
        int m23847d3 = m23847d(m23846c15, m23847d2, m23847d, m23846c16, iArr[14], 15, -1416354905);
        int m23847d4 = m23847d(m23846c16, m23847d3, m23847d2, m23847d, iArr[5], 21, -57434055);
        int m23847d5 = m23847d(m23847d, m23847d4, m23847d3, m23847d2, iArr[12], 6, 1700485571);
        int m23847d6 = m23847d(m23847d2, m23847d5, m23847d4, m23847d3, iArr[3], 10, -1894986606);
        int m23847d7 = m23847d(m23847d3, m23847d6, m23847d5, m23847d4, iArr[10], 15, -1051523);
        int m23847d8 = m23847d(m23847d4, m23847d7, m23847d6, m23847d5, iArr[1], 21, -2054922799);
        int m23847d9 = m23847d(m23847d5, m23847d8, m23847d7, m23847d6, iArr[8], 6, 1873313359);
        int m23847d10 = m23847d(m23847d6, m23847d9, m23847d8, m23847d7, iArr[15], 10, -30611744);
        int m23847d11 = m23847d(m23847d7, m23847d10, m23847d9, m23847d8, iArr[6], 15, -1560198380);
        int m23847d12 = m23847d(m23847d8, m23847d11, m23847d10, m23847d9, iArr[13], 21, 1309151649);
        int m23847d13 = m23847d(m23847d9, m23847d12, m23847d11, m23847d10, iArr[4], 6, -145523070);
        int m23847d14 = m23847d(m23847d10, m23847d13, m23847d12, m23847d11, iArr[11], 10, -1120210379);
        int m23847d15 = m23847d(m23847d11, m23847d14, m23847d13, m23847d12, iArr[2], 15, 718787259);
        int m23847d16 = m23847d(m23847d12, m23847d15, m23847d14, m23847d13, iArr[9], 21, -343485551);
        int[] iArr2 = bVar.f18599b;
        iArr2[0] = iArr2[0] + m23847d13;
        int[] iArr3 = bVar.f18599b;
        iArr3[1] = iArr3[1] + m23847d16;
        int[] iArr4 = bVar.f18599b;
        iArr4[2] = iArr4[2] + m23847d15;
        int[] iArr5 = bVar.f18599b;
        iArr5[3] = iArr5[3] + m23847d14;
    }

    /* renamed from: a */
    private static byte[] m23842a(long j2) {
        return new byte[]{(byte) (j2 & 255), (byte) ((j2 >>> 8) & 255), (byte) ((j2 >>> 16) & 255), (byte) ((j2 >>> 24) & 255), (byte) ((j2 >>> 32) & 255), (byte) ((j2 >>> 40) & 255), (byte) ((j2 >>> 48) & 255), (byte) ((j2 >>> 56) & 255)};
    }

    /* renamed from: a */
    private static byte[] m23843a(int[] iArr, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4 += 4) {
            int i5 = iArr[i3];
            bArr[i4] = (byte) (i5 & 255);
            bArr[i4 + 1] = (byte) ((i5 >>> 8) & 255);
            bArr[i4 + 2] = (byte) ((i5 >>> 16) & 255);
            bArr[i4 + 3] = (byte) ((i5 >>> 24) & 255);
            i3++;
        }
        return bArr;
    }

    /* renamed from: a */
    private int[] m23844a(byte[] bArr, int i2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5 += 4) {
            this.f18597c[i4] = (bArr[i5 + i3] & 255) | ((bArr[(i5 + 1) + i3] & 255) << 8) | ((bArr[(i5 + 2) + i3] & 255) << 16) | ((bArr[(i5 + 3) + i3] & 255) << 24);
            i4++;
        }
        return this.f18597c;
    }

    /* renamed from: b */
    private static int m23845b(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i2 + ((i4 & (~i5)) | (i3 & i5)) + i6 + i8;
        return ((i9 >>> (32 - i7)) | (i9 << i7)) + i3;
    }

    /* renamed from: c */
    private static int m23846c(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i2 + ((i4 ^ i3) ^ i5) + i6 + i8;
        return ((i9 >>> (32 - i7)) | (i9 << i7)) + i3;
    }

    /* renamed from: d */
    private static int m23847d(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i2 + (i4 ^ ((~i5) | i3)) + i6 + i8;
        return ((i9 >>> (32 - i7)) | (i9 << i7)) + i3;
    }

    /* renamed from: a */
    public void m23848a(byte b2) {
        m23850a(new byte[]{b2}, 1);
    }

    /* renamed from: a */
    public void m23849a(String str, String str2) throws UnsupportedEncodingException {
        m23854b(str.getBytes(str2));
    }

    /* renamed from: a */
    public void m23850a(byte[] bArr, int i2) {
        m23855b(bArr, 0, i2);
    }

    /* renamed from: a */
    public byte[] m23851a() {
        if (!this.f18596b.f18598a) {
            this.f18596b.m23866f(this.f18595a);
            long j2 = this.f18596b.f18600c;
            int i2 = (int) ((j2 >>> 3) & 63);
            m23840a(this.f18596b, f18594d, 0, i2 < 56 ? 56 - i2 : 120 - i2);
            m23840a(this.f18596b, m23842a(j2), 0, 8);
            this.f18596b.f18598a = true;
        }
        return m23843a(this.f18596b.f18599b, 16);
    }

    /* renamed from: b */
    public String m23852b() {
        return m23839a(m23851a());
    }

    /* renamed from: b */
    public void m23853b(String str) {
        m23854b(str.getBytes());
    }

    /* renamed from: b */
    public void m23854b(byte[] bArr) {
        m23855b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public void m23855b(byte[] bArr, int i2, int i3) {
        m23840a(this.f18595a, bArr, i2, i3);
    }

    /* renamed from: c */
    public void m23856c() {
        this.f18595a.m23858a();
        this.f18596b.f18598a = false;
    }

    public String toString() {
        return m23852b();
    }
}
