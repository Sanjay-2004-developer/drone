package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C0891ai;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.k */
/* loaded from: classes.dex */
public final class C1181k {
    /* renamed from: a */
    public static void m4468a(boolean z, String str) throws C0891ai {
        if (!z) {
            throw C0891ai.m2645c(str, null);
        }
    }

    /* renamed from: a */
    public static int m4467a(InterfaceC1143i interfaceC1143i, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int mo3946b = interfaceC1143i.mo3946b(bArr, i2 + i4, i3 - i4);
            if (mo3946b == -1) {
                break;
            }
            i4 += mo3946b;
        }
        return i4;
    }

    /* renamed from: b */
    public static boolean m4471b(InterfaceC1143i interfaceC1143i, byte[] bArr, int i2, int i3) throws IOException {
        try {
            interfaceC1143i.mo3944a(bArr, i2, i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4469a(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        try {
            interfaceC1143i.mo3949bH(i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4470a(InterfaceC1143i interfaceC1143i, byte[] bArr, int i2, int i3, boolean z) throws IOException {
        try {
            return interfaceC1143i.mo3947b(bArr, i2, i3, z);
        } catch (EOFException e2) {
            if (z) {
                return false;
            }
            throw e2;
        }
    }
}
