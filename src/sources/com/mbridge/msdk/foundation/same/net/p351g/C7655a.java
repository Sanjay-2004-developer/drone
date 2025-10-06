package com.mbridge.msdk.foundation.same.net.p351g;

import com.mbridge.msdk.foundation.same.net.p346b.C7637a;

/* compiled from: CommonHttpConfig.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.g.a */
/* loaded from: classes3.dex */
public final class C7655a {
    /* renamed from: a */
    public static String m25816a(C7637a c7637a) {
        if (c7637a == null) {
            return "Network error,Load failed";
        }
        try {
            int i2 = c7637a.f20662a;
            int i3 = c7637a.f20663b != null ? c7637a.f20663b.f20715a : 0;
            if (i2 == -2) {
                return "Network is canceled";
            }
            switch (i2) {
                case 6:
                    if (i3 == 0) {
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (i3 == 0) {
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (c7637a.f20663b == null) {
                        break;
                    } else {
                        byte[] bArr = c7637a.f20663b.f20716b;
                        if (bArr == null) {
                            break;
                        } else {
                            break;
                        }
                    }
            }
            return "Network error,Load failed";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "Network error,Load failed";
        }
    }
}
