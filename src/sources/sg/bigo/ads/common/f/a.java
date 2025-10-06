package sg.bigo.ads.common.f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes4.dex */
public final class a extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private String f18476a;

    public a(String str, Looper looper) {
        super(looper);
        this.f18476a = str;
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j2) {
        return super.sendMessageAtTime(message, j2);
    }

    @Override // android.os.Handler
    public final String toString() {
        return "HandlerEx (" + this.f18476a + ") {}";
    }
}
