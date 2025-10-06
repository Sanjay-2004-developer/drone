package com.pgl.ssdk.ces;

import android.text.TextUtils;
import android.util.Log;
import com.pgl.ssdk.C8592i;
import com.pgl.ssdk.C8593j;
import java.util.Calendar;

/* renamed from: com.pgl.ssdk.ces.d */
/* loaded from: classes4.dex */
class RunnableC8584d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f24625a;

    /* renamed from: b */
    final /* synthetic */ C8585e f24626b;

    RunnableC8584d(C8585e c8585e, String str) {
        this.f24626b = c8585e;
        this.f24625a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            long timeInMillis = this.f24626b.f24631a ? Calendar.getInstance().getTimeInMillis() : 0L;
            byte[] bArr = (byte[]) C8581a.meta(222, this.f24626b.f24632b, this.f24625a);
            long timeInMillis2 = this.f24626b.f24631a ? Calendar.getInstance().getTimeInMillis() : 0L;
            if (this.f24626b.f24631a) {
                Log.d("CZL_Efficient", "[Efficient] report : " + (timeInMillis2 - timeInMillis));
            }
            if (bArr != null && bArr.length > 0) {
                int i2 = C8593j.f24668a;
                if (TextUtils.isEmpty(i2 != 0 ? i2 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r" : "https://ssdk-sg.pangle.io/ssdk/v2/r")) {
                    return;
                }
                new C8592i(this.f24626b.f24632b, null).m29082a(1, 2, bArr);
                return;
            }
            C8585e.f24629l = false;
        } catch (Throwable unused) {
        }
    }
}
