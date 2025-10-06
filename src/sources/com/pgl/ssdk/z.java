package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes4.dex */
class z implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ A f17132a;

    z(A a2) {
        this.f17132a = a2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2;
        byte[] bArr;
        int i3;
        r b2;
        Context context;
        String str;
        byte[] bArr2;
        A a2 = this.f17132a;
        int i4 = a2.f17039b;
        i2 = a2.f17038a;
        if (i4 >= i2) {
            A a3 = this.f17132a;
            a3.f17039b = 0;
            a3.quit();
            y.f17128a = 500;
            return false;
        }
        try {
            str = this.f17132a.f17042e;
            bArr2 = this.f17132a.f17043f;
            bArr = E.a(str, bArr2);
        } catch (Throwable unused) {
            bArr = null;
        }
        if (bArr != null && (b2 = u.a().b()) != null) {
            context = this.f17132a.f17041d;
            b2.post(new C(bArr, context, this.f17132a));
            return true;
        }
        A a4 = this.f17132a;
        Handler handler = a4.f17044g;
        i3 = a4.f17040c;
        handler.sendEmptyMessageDelayed(1, i3 * 1);
        this.f17132a.f17039b++;
        return false;
    }
}
