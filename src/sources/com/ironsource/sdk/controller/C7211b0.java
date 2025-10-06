package com.ironsource.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;
import com.ironsource.environment.thread.C6911b;

/* renamed from: com.ironsource.sdk.controller.b0 */
/* loaded from: classes3.dex */
class C7211b0 {

    /* renamed from: com.ironsource.sdk.controller.b0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AudioManager f17795a;

        a(AudioManager audioManager) {
            this.f17795a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7211b0.m23105a(this.f17795a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.b0$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AudioManager f17796a;

        b(AudioManager audioManager) {
            this.f17796a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7211b0.m23109d(this.f17796a);
        }
    }

    C7211b0() {
    }

    /* renamed from: a */
    public static void m23104a(Activity activity) {
        C6911b.f14902a.m20637a(new a((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m23105a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus(null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m23106b(Activity activity) {
        C6911b.f14902a.m20637a(new b((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m23109d(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus(null, 3, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
