package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

/* renamed from: com.ironsource.sdk.precache.h */
/* loaded from: classes3.dex */
class RunnableC7278h implements Runnable {

    /* renamed from: a */
    private final Handler f18544a;

    /* renamed from: b */
    private final C7272b f18545b;

    RunnableC7278h(C7272b c7272b, Handler handler) {
        this.f18545b = c7272b;
        this.f18544a = handler;
    }

    /* renamed from: a */
    Message m23733a() {
        return new Message();
    }

    /* renamed from: a */
    CallableC7276f m23734a(C7272b c7272b, String str, long j2) {
        return new CallableC7276f(c7272b, str, j2);
    }

    /* renamed from: a */
    String m23735a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        int m23713b;
        C7255d c7255d = new C7255d(this.f18545b.m23705b().getParent(), this.f18545b.m23705b().getName());
        Message m23733a = m23733a();
        m23733a.obj = c7255d;
        String m23735a = m23735a(c7255d.getParent());
        if (m23735a == null) {
            m23713b = 1020;
        } else {
            C7273c call = m23734a(new C7272b(c7255d, this.f18545b.m23708e(), this.f18545b.m23704a(), this.f18545b.m23706c(), this.f18545b.m23707d()), m23735a, 3L).call();
            m23713b = call.m23713b() == 200 ? 1016 : call.m23713b();
        }
        m23733a.what = m23713b;
        this.f18544a.sendMessage(m23733a);
    }
}
