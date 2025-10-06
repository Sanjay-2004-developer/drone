package com.ironsource.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;

/* loaded from: classes3.dex */
class b0 {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioManager f11256a;

        a(AudioManager audioManager) {
            this.f11256a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.a(this.f11256a);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioManager f11257a;

        b(AudioManager audioManager) {
            this.f11257a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.d(this.f11257a);
        }
    }

    b0() {
    }

    public static void a(Activity activity) {
        com.ironsource.environment.thread.b.f9009a.a(new a((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus(null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(Activity activity) {
        com.ironsource.environment.thread.b.f9009a.a(new b((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus(null, 3, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
