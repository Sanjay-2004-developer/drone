package com.applovin.exoplayer2.p064m.p065a;

import android.opengl.Matrix;
import com.applovin.exoplayer2.p063l.C1389af;

/* renamed from: com.applovin.exoplayer2.m.a.c */
/* loaded from: classes.dex */
final class C1423c {
    private final C1389af<float[]> afp;
    private boolean afq;

    /* renamed from: b */
    public void m6137b(long j2, float[] fArr) {
        this.afp.m5828a(j2, fArr);
    }

    /* renamed from: Y */
    public void m6136Y() {
        this.afp.clear();
        this.afq = false;
    }

    /* renamed from: a */
    public static void m6135a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f2 = fArr2[10];
        float f3 = fArr2[8];
        float sqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3));
        float f4 = fArr2[10];
        fArr[0] = f4 / sqrt;
        float f5 = fArr2[8];
        fArr[2] = f5 / sqrt;
        fArr[8] = (-f5) / sqrt;
        fArr[10] = f4 / sqrt;
    }
}
