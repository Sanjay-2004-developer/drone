package com.ironsource.sdk.fileSystem;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.precache.C7279i;
import com.ironsource.sdk.precache.InterfaceC7277g;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.sdk.fileSystem.b */
/* loaded from: classes3.dex */
public class HandlerC7253b extends Handler {

    /* renamed from: a */
    private final ConcurrentHashMap<String, InterfaceC7277g> f18384a;

    public HandlerC7253b(Looper looper) {
        super(looper);
        this.f18384a = new ConcurrentHashMap<>();
    }

    /* renamed from: a */
    private boolean m23554a(int i2) {
        return i2 == 1016 || i2 == 1015;
    }

    /* renamed from: a */
    void m23555a(String str, InterfaceC7277g interfaceC7277g) {
        if (str == null || interfaceC7277g == null) {
            return;
        }
        this.f18384a.put(str, interfaceC7277g);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            C7255d c7255d = (C7255d) message.obj;
            String path = c7255d.getPath();
            InterfaceC7277g interfaceC7277g = this.f18384a.get(path);
            if (interfaceC7277g == null) {
                return;
            }
            if (m23554a(message.what)) {
                interfaceC7277g.mo23250a(c7255d);
            } else {
                int i2 = message.what;
                interfaceC7277g.mo23251a(c7255d, new C7247e(i2, C7279i.m23736a(i2)));
            }
            this.f18384a.remove(path);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
