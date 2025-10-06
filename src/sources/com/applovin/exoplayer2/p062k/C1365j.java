package com.applovin.exoplayer2.p062k;

import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.k.j */
/* loaded from: classes.dex */
public class C1365j extends IOException {

    /* renamed from: tA */
    public final int f4984tA;

    /* renamed from: a */
    public static boolean m5696a(IOException iOException) {
        for (IOException iOException2 = iOException; iOException2 != null; iOException2 = iOException2.getCause()) {
            if ((iOException2 instanceof C1365j) && ((C1365j) iOException2).f4984tA == 2008) {
                return true;
            }
        }
        return false;
    }

    public C1365j(int i2) {
        this.f4984tA = i2;
    }

    public C1365j(Throwable th, int i2) {
        super(th);
        this.f4984tA = i2;
    }

    public C1365j(String str, int i2) {
        super(str);
        this.f4984tA = i2;
    }

    public C1365j(String str, Throwable th, int i2) {
        super(str, th);
        this.f4984tA = i2;
    }
}
