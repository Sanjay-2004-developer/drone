package sg.bigo.ads.common.p465f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: sg.bigo.ads.common.f.a */
/* loaded from: classes4.dex */
public final class HandlerC9058a extends Handler {

    /* renamed from: a */
    private String f26248a;

    public HandlerC9058a(String str, Looper looper) {
        super(looper);
        this.f26248a = str;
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
        return "HandlerEx (" + this.f26248a + ") {}";
    }
}
