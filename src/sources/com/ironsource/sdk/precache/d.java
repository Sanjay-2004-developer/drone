package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.utils.Logger;

/* loaded from: classes3.dex */
public class d extends Handler {

    /* renamed from: b, reason: collision with root package name */
    private static final String f11919b = "DownloadHandler";

    /* renamed from: a, reason: collision with root package name */
    g f11920a;

    public d(Looper looper) {
        super(looper);
    }

    public void a() {
        this.f11920a = null;
    }

    public void a(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException();
        }
        this.f11920a = gVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        g gVar = this.f11920a;
        if (gVar == null) {
            Logger.i(f11919b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i2 = message.what;
            if (i2 == 1016) {
                gVar.a((com.ironsource.sdk.fileSystem.d) message.obj);
            } else {
                this.f11920a.a((com.ironsource.sdk.fileSystem.d) message.obj, new com.ironsource.sdk.data.e(i2, i.a(i2)));
            }
        } catch (Throwable th) {
            Logger.i(f11919b, "handleMessage | Got exception: " + th.getMessage());
            th.printStackTrace();
        }
    }
}
