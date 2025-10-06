package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.utils.Logger;

/* renamed from: com.ironsource.sdk.precache.d */
/* loaded from: classes3.dex */
public class HandlerC7274d extends Handler {

    /* renamed from: b */
    private static final String f18532b = "DownloadHandler";

    /* renamed from: a */
    InterfaceC7277g f18533a;

    public HandlerC7274d(Looper looper) {
        super(looper);
    }

    /* renamed from: a */
    public void m23715a() {
        this.f18533a = null;
    }

    /* renamed from: a */
    public void m23716a(InterfaceC7277g interfaceC7277g) {
        if (interfaceC7277g == null) {
            throw new IllegalArgumentException();
        }
        this.f18533a = interfaceC7277g;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC7277g interfaceC7277g = this.f18533a;
        if (interfaceC7277g == null) {
            Logger.m23808i(f18532b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i2 = message.what;
            if (i2 == 1016) {
                interfaceC7277g.mo23250a((C7255d) message.obj);
            } else {
                this.f18533a.mo23251a((C7255d) message.obj, new C7247e(i2, C7279i.m23736a(i2)));
            }
        } catch (Throwable th) {
            Logger.m23808i(f18532b, "handleMessage | Got exception: " + th.getMessage());
            th.printStackTrace();
        }
    }
}
