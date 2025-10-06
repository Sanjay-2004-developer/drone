package com.ironsource.sdk.fileSystem;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.precache.i;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class b extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, com.ironsource.sdk.precache.g> f11808a;

    public b(Looper looper) {
        super(looper);
        this.f11808a = new ConcurrentHashMap<>();
    }

    private boolean a(int i2) {
        return i2 == 1016 || i2 == 1015;
    }

    void a(String str, com.ironsource.sdk.precache.g gVar) {
        if (str == null || gVar == null) {
            return;
        }
        this.f11808a.put(str, gVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            d dVar = (d) message.obj;
            String path = dVar.getPath();
            com.ironsource.sdk.precache.g gVar = this.f11808a.get(path);
            if (gVar == null) {
                return;
            }
            if (a(message.what)) {
                gVar.a(dVar);
            } else {
                int i2 = message.what;
                gVar.a(dVar, new com.ironsource.sdk.data.e(i2, i.a(i2)));
            }
            this.f11808a.remove(path);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
