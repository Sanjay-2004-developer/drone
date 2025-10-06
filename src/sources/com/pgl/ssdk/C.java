package com.pgl.ssdk;

import android.content.Context;
import androidx.work.WorkRequest;

/* loaded from: classes4.dex */
public class C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f17049a;

    /* renamed from: b, reason: collision with root package name */
    private final A f17050b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f17051c;

    public C(byte[] bArr, Context context, A a2) {
        this.f17049a = bArr;
        this.f17050b = a2;
        this.f17051c = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object meta = com.pgl.ssdk.ces.a.meta(302, this.f17051c, this.f17049a);
        if ((meta instanceof Integer) && ((Integer) meta).intValue() == 0) {
            A a2 = this.f17050b;
            a2.f17039b = 0;
            a2.quit();
        } else if (!(meta instanceof String)) {
            A a3 = this.f17050b;
            a3.f17039b++;
            a3.f17044g.sendEmptyMessageDelayed(1, WorkRequest.MIN_BACKOFF_MILLIS);
            return;
        } else {
            A a4 = this.f17050b;
            a4.f17039b = 0;
            a4.quit();
            y.f17130c = (String) meta;
        }
        y.f17128a = 200;
    }
}
