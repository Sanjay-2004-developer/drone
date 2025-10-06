package okio.internal;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;

/* compiled from: -Utf8.kt */
@Metadata(m29323d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m29324d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "okio"}, m29325k = 2, m29326mv = {1, 5, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class _Utf8Kt {
    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        return commonToUtf8String(bArr, i2, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x011c, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0098, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String commonToUtf8String(byte[] r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._Utf8Kt.commonToUtf8String(byte[], int, int):java.lang.String");
    }

    public static final byte[] commonAsUtf8ToByteArray(String str) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        if (length > 0) {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                char charAt = str.charAt(i4);
                if (Intrinsics.compare((int) charAt, 128) >= 0) {
                    int length2 = str.length();
                    int i6 = i4;
                    while (i4 < length2) {
                        char charAt2 = str.charAt(i4);
                        if (Intrinsics.compare((int) charAt2, 128) < 0) {
                            int i7 = i6 + 1;
                            bArr[i6] = (byte) charAt2;
                            i4++;
                            while (true) {
                                i6 = i7;
                                if (i4 < length2 && Intrinsics.compare((int) str.charAt(i4), 128) < 0) {
                                    i7 = i6 + 1;
                                    bArr[i6] = (byte) str.charAt(i4);
                                    i4++;
                                }
                            }
                        } else {
                            if (Intrinsics.compare((int) charAt2, 2048) < 0) {
                                int i8 = i6 + 1;
                                bArr[i6] = (byte) ((charAt2 >> 6) | 192);
                                byte b2 = (byte) ((charAt2 & '?') | 128);
                                i2 = i8 + 1;
                                bArr[i8] = b2;
                            } else {
                                if (55296 <= charAt2 && charAt2 <= 57343) {
                                    if (Intrinsics.compare((int) charAt2, 56319) <= 0 && length2 > (i3 = i4 + 1)) {
                                        char charAt3 = str.charAt(i3);
                                        if (56320 <= charAt3 && charAt3 <= 57343) {
                                            int charAt4 = ((charAt2 << '\n') + str.charAt(i3)) - 56613888;
                                            int i9 = i6 + 1;
                                            bArr[i6] = (byte) ((charAt4 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                            int i10 = i9 + 1;
                                            bArr[i9] = (byte) (((charAt4 >> 12) & 63) | 128);
                                            int i11 = i10 + 1;
                                            bArr[i10] = (byte) (((charAt4 >> 6) & 63) | 128);
                                            byte b3 = (byte) ((charAt4 & 63) | 128);
                                            i2 = i11 + 1;
                                            bArr[i11] = b3;
                                            i4 += 2;
                                            i6 = i2;
                                        }
                                    }
                                    i2 = i6 + 1;
                                    bArr[i6] = Utf8.REPLACEMENT_BYTE;
                                } else {
                                    int i12 = i6 + 1;
                                    bArr[i6] = (byte) ((charAt2 >> '\f') | 224);
                                    int i13 = i12 + 1;
                                    bArr[i12] = (byte) (((charAt2 >> 6) & 63) | 128);
                                    byte b4 = (byte) ((charAt2 & '?') | 128);
                                    i2 = i13 + 1;
                                    bArr[i13] = b4;
                                }
                            }
                            i4++;
                            i6 = i2;
                        }
                    }
                    byte[] copyOf = Arrays.copyOf(bArr, i6);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                    return copyOf;
                }
                bArr[i4] = (byte) charAt;
                if (i5 >= length) {
                    break;
                }
                i4 = i5;
            }
        }
        byte[] copyOf2 = Arrays.copyOf(bArr, str.length());
        Intrinsics.checkNotNullExpressionValue(copyOf2, "java.util.Arrays.copyOf(this, newSize)");
        return copyOf2;
    }
}
