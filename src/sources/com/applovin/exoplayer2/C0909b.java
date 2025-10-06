package com.applovin.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: com.applovin.exoplayer2.b */
/* loaded from: classes.dex */
final class C0909b {

    /* renamed from: E */
    private final Context f1940E;

    /* renamed from: F */
    private final a f1941F;

    /* renamed from: G */
    private boolean f1942G;

    /* renamed from: com.applovin.exoplayer2.b$b */
    public interface b {
        /* renamed from: m */
        void mo2869m();
    }

    public C0909b(Context context, Handler handler, b bVar) {
        this.f1940E = context.getApplicationContext();
        this.f1941F = new a(handler, bVar);
    }

    public void setEnabled(boolean z) {
        if (z && !this.f1942G) {
            this.f1940E.registerReceiver(this.f1941F, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f1942G = true;
        } else {
            if (z || !this.f1942G) {
                return;
            }
            this.f1940E.unregisterReceiver(this.f1941F);
            this.f1942G = false;
        }
    }

    /* renamed from: com.applovin.exoplayer2.b$a */
    private final class a extends BroadcastReceiver implements Runnable {

        /* renamed from: H */
        private final b f1945H;

        /* renamed from: I */
        private final Handler f1946I;

        public a(Handler handler, b bVar) {
            this.f1946I = handler;
            this.f1945H = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f1946I.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0909b.this.f1942G) {
                this.f1945H.mo2869m();
            }
        }
    }
}
