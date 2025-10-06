package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class k {
    public static void a(boolean z, String str) throws ai {
        if (!z) {
            throw ai.c(str, null);
        }
    }

    public static int a(i iVar, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int b2 = iVar.b(bArr, i2 + i4, i3 - i4);
            if (b2 == -1) {
                break;
            }
            i4 += b2;
        }
        return i4;
    }

    public static boolean b(i iVar, byte[] bArr, int i2, int i3) throws IOException {
        try {
            iVar.a(bArr, i2, i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean a(i iVar, int i2) throws IOException {
        try {
            iVar.bH(i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean a(i iVar, byte[] bArr, int i2, int i3, boolean z) throws IOException {
        try {
            return iVar.b(bArr, i2, i3, z);
        } catch (EOFException e2) {
            if (z) {
                return false;
            }
            throw e2;
        }
    }
}
