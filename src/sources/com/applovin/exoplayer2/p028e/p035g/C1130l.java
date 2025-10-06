package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.g.l */
/* loaded from: classes.dex */
public final class C1130l {

    /* renamed from: AV */
    public final boolean f3201AV;

    /* renamed from: AW */
    public final int f3202AW;

    /* renamed from: AX */
    public final byte[] f3203AX;

    /* renamed from: tc */
    public final String f3204tc;

    /* renamed from: xZ */
    public final InterfaceC1194x.a f3205xZ;

    public C1130l(boolean z, String str, int i2, byte[] bArr, int i3, int i4, byte[] bArr2) {
        C1383a.checkArgument((bArr2 == null) ^ (i2 == 0));
        this.f3201AV = z;
        this.f3204tc = str;
        this.f3202AW = i2;
        this.f3203AX = bArr2;
        this.f3205xZ = new InterfaceC1194x.a(m4211J(str), bArr, i3, i4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: J */
    private static int m4211J(String str) {
        if (str == null) {
            return 1;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(C7963C.CENC_TYPE_cbc1)) {
                    c2 = 0;
                    break;
                }
                break;
            case 3046671:
                if (str.equals(C7963C.CENC_TYPE_cbcs)) {
                    c2 = 1;
                    break;
                }
                break;
            case 3049879:
                if (str.equals(C7963C.CENC_TYPE_cenc)) {
                    c2 = 2;
                    break;
                }
                break;
            case 3049895:
                if (str.equals(C7963C.CENC_TYPE_cens)) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return 2;
            default:
                C1409q.m6001h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
