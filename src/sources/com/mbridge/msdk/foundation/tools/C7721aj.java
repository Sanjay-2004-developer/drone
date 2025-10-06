package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: StringSetEncoder.java */
/* renamed from: com.mbridge.msdk.foundation.tools.aj */
/* loaded from: classes3.dex */
final class C7721aj implements FastKV.InterfaceC7708a<Set<String>> {

    /* renamed from: a */
    static final C7721aj f21116a = new C7721aj();

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7708a
    /* renamed from: a */
    public final String mo26184a() {
        return "StringSet";
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7708a
    /* renamed from: a */
    public final /* synthetic */ byte[] mo26185a(Set<String> set) {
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
                int m26369b = C7738m.m26369b(str);
                strArr[i3] = str;
                iArr[i3] = m26369b;
                i2 += ((m26369b >> 7) == 0 ? 1 : (m26369b >> 14) == 0 ? 2 : (m26369b >> 21) == 0 ? 3 : (m26369b >> 28) == 0 ? 4 : 5) + m26369b;
            }
            i3++;
        }
        C7738m c7738m = new C7738m(i2);
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = iArr[i4];
            int i6 = c7738m.f21184b;
            int i7 = i5;
            while ((i7 & (-128)) != 0) {
                c7738m.f21183a[i6] = (byte) ((i7 & 127) | 128);
                i7 >>>= 7;
                i6++;
            }
            c7738m.f21183a[i6] = (byte) i7;
            c7738m.f21184b = i6 + 1;
            if (i5 >= 0) {
                c7738m.m26377a(strArr[i4]);
            }
        }
        return c7738m.f21183a;
    }

    private C7721aj() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7708a
    /* renamed from: a */
    public final /* synthetic */ Set<String> mo26183a(byte[] bArr, int i2, int i3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i3 > 0) {
            C7738m c7738m = new C7738m(bArr, i2);
            int i4 = i2 + i3;
            while (c7738m.f21184b < i4) {
                byte[] bArr2 = c7738m.f21183a;
                int i5 = c7738m.f21184b;
                c7738m.f21184b = i5 + 1;
                int i6 = bArr2[i5];
                if ((i6 >> 7) != 0) {
                    byte[] bArr3 = c7738m.f21183a;
                    int i7 = c7738m.f21184b;
                    c7738m.f21184b = i7 + 1;
                    i6 = (i6 & 127) | (bArr3[i7] << 7);
                    if ((i6 >> 14) != 0) {
                        byte[] bArr4 = c7738m.f21183a;
                        int i8 = c7738m.f21184b;
                        c7738m.f21184b = i8 + 1;
                        i6 = (i6 & 16383) | (bArr4[i8] << 14);
                        if ((i6 >> 21) != 0) {
                            byte[] bArr5 = c7738m.f21183a;
                            int i9 = c7738m.f21184b;
                            c7738m.f21184b = i9 + 1;
                            i6 = (i6 & 2097151) | (bArr5[i9] << 21);
                            if ((i6 >> 28) != 0) {
                                byte[] bArr6 = c7738m.f21183a;
                                int i10 = c7738m.f21184b;
                                c7738m.f21184b = i10 + 1;
                                i6 = (i6 & 268435455) | (bArr6[i10] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(c7738m.m26381b(i6));
            }
            if (c7738m.f21184b != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
