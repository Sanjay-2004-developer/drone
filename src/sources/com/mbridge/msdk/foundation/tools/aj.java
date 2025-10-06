package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: StringSetEncoder.java */
/* loaded from: classes3.dex */
final class aj implements FastKV.a<Set<String>> {

    /* renamed from: a, reason: collision with root package name */
    static final aj f14207a = new aj();

    @Override // com.mbridge.msdk.foundation.tools.FastKV.a
    public final String a() {
        return "StringSet";
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.a
    public final /* synthetic */ byte[] a(Set<String> set) {
        Set<String> set2 = set;
        if (set2.isEmpty()) {
            return new byte[0];
        }
        int size = set2.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i2 = 0;
        int i3 = 0;
        for (String str : set2) {
            if (str == null) {
                i2 += 5;
                iArr[i3] = -1;
            } else {
                int b2 = m.b(str);
                strArr[i3] = str;
                iArr[i3] = b2;
                i2 += ((b2 >> 7) == 0 ? 1 : (b2 >> 14) == 0 ? 2 : (b2 >> 21) == 0 ? 3 : (b2 >> 28) == 0 ? 4 : 5) + b2;
            }
            i3++;
        }
        m mVar = new m(i2);
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = iArr[i4];
            int i6 = mVar.f14270b;
            int i7 = i5;
            while ((i7 & (-128)) != 0) {
                mVar.f14269a[i6] = (byte) ((i7 & 127) | 128);
                i7 >>>= 7;
                i6++;
            }
            mVar.f14269a[i6] = (byte) i7;
            mVar.f14270b = i6 + 1;
            if (i5 >= 0) {
                mVar.a(strArr[i4]);
            }
        }
        return mVar.f14269a;
    }

    private aj() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.a
    public final /* synthetic */ Set<String> a(byte[] bArr, int i2, int i3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i3 > 0) {
            m mVar = new m(bArr, i2);
            int i4 = i2 + i3;
            while (mVar.f14270b < i4) {
                byte[] bArr2 = mVar.f14269a;
                int i5 = mVar.f14270b;
                mVar.f14270b = i5 + 1;
                int i6 = bArr2[i5];
                if ((i6 >> 7) != 0) {
                    byte[] bArr3 = mVar.f14269a;
                    int i7 = mVar.f14270b;
                    mVar.f14270b = i7 + 1;
                    i6 = (i6 & 127) | (bArr3[i7] << 7);
                    if ((i6 >> 14) != 0) {
                        byte[] bArr4 = mVar.f14269a;
                        int i8 = mVar.f14270b;
                        mVar.f14270b = i8 + 1;
                        i6 = (i6 & 16383) | (bArr4[i8] << 14);
                        if ((i6 >> 21) != 0) {
                            byte[] bArr5 = mVar.f14269a;
                            int i9 = mVar.f14270b;
                            mVar.f14270b = i9 + 1;
                            i6 = (i6 & 2097151) | (bArr5[i9] << 21);
                            if ((i6 >> 28) != 0) {
                                byte[] bArr6 = mVar.f14269a;
                                int i10 = mVar.f14270b;
                                mVar.f14270b = i10 + 1;
                                i6 = (i6 & 268435455) | (bArr6[i10] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(mVar.b(i6));
            }
            if (mVar.f14270b != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
