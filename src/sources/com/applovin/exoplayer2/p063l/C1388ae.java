package com.applovin.exoplayer2.p063l;

import android.os.Handler;
import android.os.Message;
import com.applovin.exoplayer2.p063l.InterfaceC1407o;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.l.ae */
/* loaded from: classes.dex */
final class C1388ae implements InterfaceC1407o {
    private static final List<a> acO = new ArrayList(50);

    /* renamed from: jS */
    private final Handler f5082jS;

    public C1388ae(Handler handler) {
        this.f5082jS = handler;
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: fq */
    public boolean mo5814fq(int i2) {
        return this.f5082jS.hasMessages(i2);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: fr */
    public InterfaceC1407o.a mo5815fr(int i2) {
        return m5808pP().m5820a(this.f5082jS.obtainMessage(i2), this);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: c */
    public InterfaceC1407o.a mo5812c(int i2, Object obj) {
        return m5808pP().m5820a(this.f5082jS.obtainMessage(i2, obj), this);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: j */
    public InterfaceC1407o.a mo5818j(int i2, int i3, int i4) {
        return m5808pP().m5820a(this.f5082jS.obtainMessage(i2, i3, i4), this);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: a */
    public InterfaceC1407o.a mo5810a(int i2, int i3, int i4, Object obj) {
        return m5808pP().m5820a(this.f5082jS.obtainMessage(i2, i3, i4, obj), this);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: a */
    public boolean mo5811a(InterfaceC1407o.a aVar) {
        return ((a) aVar).m5821a(this.f5082jS);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: fs */
    public boolean mo5816fs(int i2) {
        return this.f5082jS.sendEmptyMessage(i2);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: k */
    public boolean mo5819k(int i2, long j2) {
        return this.f5082jS.sendEmptyMessageAtTime(i2, j2);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: ft */
    public void mo5817ft(int i2) {
        this.f5082jS.removeMessages(i2);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: Q */
    public void mo5809Q(Object obj) {
        this.f5082jS.removeCallbacksAndMessages(obj);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o
    /* renamed from: e */
    public boolean mo5813e(Runnable runnable) {
        return this.f5082jS.post(runnable);
    }

    /* renamed from: pP */
    private static a m5808pP() {
        a remove;
        List<a> list = acO;
        synchronized (list) {
            if (list.isEmpty()) {
                remove = new a();
            } else {
                remove = list.remove(list.size() - 1);
            }
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m5806a(a aVar) {
        List<a> list = acO;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(aVar);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.l.ae$a */
    private static final class a implements InterfaceC1407o.a {
        private Message acP;
        private C1388ae acQ;

        private a() {
        }

        /* renamed from: a */
        public a m5820a(Message message, C1388ae c1388ae) {
            this.acP = message;
            this.acQ = c1388ae;
            return this;
        }

        /* renamed from: a */
        public boolean m5821a(Handler handler) {
            boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C1383a.checkNotNull(this.acP));
            recycle();
            return sendMessageAtFrontOfQueue;
        }

        @Override // com.applovin.exoplayer2.p063l.InterfaceC1407o.a
        /* renamed from: oY */
        public void mo5822oY() {
            ((Message) C1383a.checkNotNull(this.acP)).sendToTarget();
            recycle();
        }

        private void recycle() {
            this.acP = null;
            this.acQ = null;
            C1388ae.m5806a(this);
        }
    }
}
