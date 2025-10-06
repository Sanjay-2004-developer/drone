package com.mbridge.msdk.foundation.same.net.g;

/* compiled from: CommonHttpConfig.java */
/* loaded from: classes3.dex */
public final class a {
    public static String a(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        if (aVar == null) {
            return "Network error,Load failed";
        }
        try {
            int i2 = aVar.f13799a;
            int i3 = aVar.f13800b != null ? aVar.f13800b.f13852a : 0;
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
                    if (aVar.f13800b == null) {
                        break;
                    } else {
                        byte[] bArr = aVar.f13800b.f13853b;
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
