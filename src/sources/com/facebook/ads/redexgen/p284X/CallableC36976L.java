package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.facebook.ads.redexgen.X.6L */
/* loaded from: assets/audience_network.dex */
public class CallableC36976L implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C37026Q A01;

    public CallableC36976L(C37026Q c37026q, C36986M c36986m) {
        this.A01 = c37026q;
        new Handler(Looper.getMainLooper()).post(new C5374YD(this, c37026q, c36986m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C36986M c36986m) {
        C37537S c37537s;
        C37537S c37537s2;
        long currentTimeMillis = System.currentTimeMillis();
        c37537s = this.A01.A04;
        C4892QN A05 = C4892QN.A05(c37537s.A01());
        Uri A00 = C4535Kc.A00(c36986m.A08);
        long j2 = c36986m.A00;
        if (j2 == -1) {
            c37537s2 = this.A01.A04;
            j2 = C4403IP.A0O(c37537s2);
        }
        A05.A0G(A00, new C5373YC(this, c36986m, j2, currentTimeMillis), j2);
    }
}
