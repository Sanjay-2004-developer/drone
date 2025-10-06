package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Utf8;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: SameMVEncoder.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ab */
/* loaded from: classes3.dex */
public final class C7713ab {

    /* renamed from: a */
    private static Map<Character, Character> f21068a;

    /* renamed from: b */
    private static final char[] f21069b;

    /* renamed from: c */
    private static char[] f21070c;

    /* renamed from: d */
    private static final byte[] f21071d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', SignatureVisitor.EXTENDS, '/'};
        f21069b = cArr;
        HashMap hashMap = new HashMap();
        f21068a = hashMap;
        hashMap.put('A', 'v');
        f21068a.put('B', 'S');
        f21068a.put('C', 'o');
        f21068a.put('D', 'a');
        f21068a.put('E', 'j');
        f21068a.put('F', 'c');
        f21068a.put('G', '7');
        f21068a.put('H', 'd');
        f21068a.put('I', 'R');
        f21068a.put('J', 'z');
        f21068a.put('K', 'p');
        f21068a.put('L', 'W');
        f21068a.put('M', 'i');
        f21068a.put('N', 'f');
        f21068a.put('O', 'G');
        f21068a.put('P', 'y');
        f21068a.put('Q', 'N');
        f21068a.put('R', 'x');
        f21068a.put('S', 'Z');
        f21068a.put('T', 'n');
        f21068a.put('U', 'V');
        f21068a.put('V', '5');
        f21068a.put('W', 'k');
        f21068a.put('X', Character.valueOf(SignatureVisitor.EXTENDS));
        f21068a.put('Y', 'D');
        f21068a.put('Z', 'H');
        f21068a.put('a', 'L');
        f21068a.put('b', 'Y');
        f21068a.put('c', 'h');
        f21068a.put('d', 'J');
        f21068a.put('e', '4');
        f21068a.put('f', '6');
        f21068a.put('g', 'l');
        f21068a.put('h', 't');
        f21068a.put('i', '0');
        f21068a.put('j', 'U');
        f21068a.put('k', '3');
        f21068a.put('l', 'Q');
        f21068a.put('m', 'r');
        f21068a.put('n', 'g');
        f21068a.put('o', 'E');
        f21068a.put('p', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f21068a.put('q', 'q');
        f21068a.put('r', '8');
        f21068a.put('s', 's');
        f21068a.put('t', 'w');
        f21068a.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), '/');
        f21068a.put('v', 'X');
        f21068a.put('w', 'M');
        f21068a.put('x', 'e');
        f21068a.put('y', 'B');
        f21068a.put('z', 'A');
        f21068a.put('0', 'T');
        f21068a.put('1', '2');
        f21068a.put('2', 'F');
        f21068a.put('3', 'b');
        f21068a.put('4', '9');
        f21068a.put('5', 'P');
        f21068a.put('6', '1');
        f21068a.put('7', 'O');
        f21068a.put('8', 'I');
        f21068a.put('9', 'K');
        f21068a.put(Character.valueOf(SignatureVisitor.EXTENDS), 'm');
        f21068a.put('/', 'C');
        f21070c = new char[cArr.length];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char[] cArr2 = f21069b;
            if (i3 >= cArr2.length) {
                break;
            }
            f21070c[i3] = f21068a.get(Character.valueOf(cArr2[i3])).charValue();
            i3++;
        }
        f21071d = new byte[128];
        int i4 = 0;
        while (true) {
            byte[] bArr = f21071d;
            if (i4 >= bArr.length) {
                break;
            }
            bArr[i4] = Byte.MAX_VALUE;
            i4++;
        }
        while (true) {
            char[] cArr3 = f21070c;
            if (i2 >= cArr3.length) {
                return;
            }
            f21071d[cArr3[i2]] = (byte) i2;
            i2++;
        }
    }

    /* renamed from: a */
    private static int m26199a(char[] cArr, byte[] bArr, int i2) {
        try {
            char c2 = cArr[3];
            char c3 = c2 == '=' ? (char) 2 : (char) 3;
            char c4 = cArr[2];
            if (c4 == '=') {
                c3 = 1;
            }
            byte[] bArr2 = f21071d;
            byte b2 = bArr2[cArr[0]];
            byte b3 = bArr2[cArr[1]];
            byte b4 = bArr2[c4];
            byte b5 = bArr2[c2];
            if (c3 == 1) {
                bArr[i2] = (byte) (((b3 >> 4) & 3) | ((b2 << 2) & 252));
                return 1;
            }
            if (c3 == 2) {
                bArr[i2] = (byte) ((3 & (b3 >> 4)) | ((b2 << 2) & 252));
                bArr[i2 + 1] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                return 2;
            }
            if (c3 == 3) {
                int i3 = i2 + 1;
                bArr[i2] = (byte) (((b2 << 2) & 252) | ((b3 >> 4) & 3));
                bArr[i3] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                bArr[i3 + 1] = (byte) (((b4 << 6) & 192) | (b5 & Utf8.REPLACEMENT_BYTE));
                return 3;
            }
            throw new RuntimeException("Internal Error");
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static String m26200a(String str) {
        byte[] m26203c = m26203c(str);
        if (m26203c == null || m26203c.length <= 0) {
            return null;
        }
        return new String(m26203c);
    }

    /* renamed from: c */
    private static byte[] m26203c(String str) {
        int i2;
        try {
            int length = str.length();
            char[] cArr = new char[length < 259 ? length : 259];
            int i3 = ((length >> 2) * 3) + 3;
            byte[] bArr = new byte[i3];
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length) {
                int i7 = i4 + 256;
                if (i7 <= length) {
                    str.getChars(i4, i7, cArr, i6);
                    i2 = i6 + 256;
                } else {
                    str.getChars(i4, length, cArr, i6);
                    i2 = (length - i4) + i6;
                }
                int i8 = i6;
                while (i6 < i2) {
                    char c2 = cArr[i6];
                    if (c2 != '=') {
                        byte[] bArr2 = f21071d;
                        if (c2 < bArr2.length) {
                            if (bArr2[c2] == Byte.MAX_VALUE) {
                            }
                        }
                        i6++;
                    }
                    int i9 = i8 + 1;
                    cArr[i8] = c2;
                    if (i9 == 4) {
                        i5 += m26199a(cArr, bArr, i5);
                        i8 = 0;
                    } else {
                        i8 = i9;
                    }
                    i6++;
                }
                i4 = i7;
                i6 = i8;
            }
            if (i5 == i3) {
                return bArr;
            }
            byte[] bArr3 = new byte[i5];
            System.arraycopy(bArr, 0, bArr3, 0, i5);
            return bArr3;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m26202b(String str) {
        byte[] bytes = str.getBytes();
        return m26201a(bytes, 0, bytes.length);
    }

    /* renamed from: a */
    private static String m26201a(byte[] bArr, int i2, int i3) {
        if (i3 <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i3 / 3) << 2) + 4];
            int i4 = 0;
            while (i3 >= 3) {
                int i5 = ((bArr[i2] & 255) << 16) + ((bArr[i2 + 1] & 255) << 8) + (bArr[i2 + 2] & 255);
                int i6 = i4 + 1;
                char[] cArr2 = f21070c;
                cArr[i4] = cArr2[i5 >> 18];
                int i7 = i6 + 1;
                cArr[i6] = cArr2[(i5 >> 12) & 63];
                int i8 = i7 + 1;
                cArr[i7] = cArr2[(i5 >> 6) & 63];
                i4 = i8 + 1;
                cArr[i8] = cArr2[i5 & 63];
                i2 += 3;
                i3 -= 3;
            }
            if (i3 == 1) {
                int i9 = bArr[i2] & 255;
                int i10 = i4 + 1;
                char[] cArr3 = f21070c;
                cArr[i4] = cArr3[i9 >> 2];
                int i11 = i10 + 1;
                cArr[i10] = cArr3[(i9 << 4) & 63];
                int i12 = i11 + 1;
                cArr[i11] = '=';
                i4 = i12 + 1;
                cArr[i12] = '=';
            } else if (i3 == 2) {
                int i13 = ((bArr[i2] & 255) << 8) + (bArr[i2 + 1] & 255);
                int i14 = i4 + 1;
                char[] cArr4 = f21070c;
                cArr[i4] = cArr4[i13 >> 10];
                int i15 = i14 + 1;
                cArr[i14] = cArr4[(i13 >> 4) & 63];
                int i16 = i15 + 1;
                cArr[i15] = cArr4[(i13 << 2) & 63];
                i4 = i16 + 1;
                cArr[i16] = '=';
            }
            return new String(cArr, 0, i4);
        } catch (Exception unused) {
            return null;
        }
    }
}
