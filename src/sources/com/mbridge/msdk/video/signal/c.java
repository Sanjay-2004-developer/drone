package com.mbridge.msdk.video.signal;

import android.app.Activity;
import com.mbridge.msdk.out.NativeListener;

/* compiled from: IJSCommon.java */
/* loaded from: classes4.dex */
public interface c extends d {

    /* compiled from: IJSCommon.java */
    public interface a extends NativeListener.NativeTrackingListener {
        void a();

        void a(int i2, String str);

        void a(boolean z);

        void b();
    }

    int a();

    void a(int i2);

    void a(int i2, String str);

    void a(Activity activity);

    void a(a aVar);

    void a(com.mbridge.msdk.videocommon.d.c cVar);

    void a(String str);

    void a(boolean z);

    void b(int i2);

    void b(String str);

    void b(boolean z);

    boolean b();

    String c();

    void c(int i2);

    void d();

    void d(int i2);

    void e();

    void e(int i2);

    void f();

    void f(int i2);

    int g();

    String g(int i2);

    int h();

    void h(int i2);

    String i();
}
