package com.pgl.ssdk.ces;

import android.text.TextUtils;
import android.util.Log;
import com.pgl.ssdk.i;
import com.pgl.ssdk.j;
import java.util.Calendar;

/* loaded from: classes4.dex */
class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17055a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f17056b;

    d(e eVar, String str) {
        this.f17056b = eVar;
        this.f17055a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            long timeInMillis = this.f17056b.f17061a ? Calendar.getInstance().getTimeInMillis() : 0L;
            byte[] bArr = (byte[]) a.meta(222, this.f17056b.f17062b, this.f17055a);
            long timeInMillis2 = this.f17056b.f17061a ? Calendar.getInstance().getTimeInMillis() : 0L;
            if (this.f17056b.f17061a) {
                Log.d("CZL_Efficient", "[Efficient] report : " + (timeInMillis2 - timeInMillis));
            }
            if (bArr != null && bArr.length > 0) {
                int i2 = j.f17098a;
                if (TextUtils.isEmpty(i2 != 0 ? i2 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r" : "https://ssdk-sg.pangle.io/ssdk/v2/r")) {
                    return;
                }
                new i(this.f17056b.f17062b, null).a(1, 2, bArr);
                return;
            }
            e.f17059l = false;
        } catch (Throwable unused) {
        }
    }
}
