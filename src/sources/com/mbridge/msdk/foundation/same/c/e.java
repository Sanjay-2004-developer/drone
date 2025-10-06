package com.mbridge.msdk.foundation.same.c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.l;
import java.io.File;

/* compiled from: CommonImageTask.java */
/* loaded from: classes3.dex */
public final class e extends com.mbridge.msdk.foundation.same.e.a {

    /* renamed from: a, reason: collision with root package name */
    private String f13730a;

    /* renamed from: e, reason: collision with root package name */
    private String f13731e;

    /* renamed from: f, reason: collision with root package name */
    private String f13732f;

    /* renamed from: h, reason: collision with root package name */
    private a f13734h;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13733g = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13735i = false;

    /* compiled from: CommonImageTask.java */
    public interface a {
        void a(String str, String str2);

        void b(String str, String str2);
    }

    @Override // com.mbridge.msdk.foundation.same.e.a
    public final void b() {
    }

    public final void a(boolean z) {
        this.f13733g = z;
    }

    public final void a(a aVar) {
        this.f13734h = aVar;
    }

    public e(String str, String str2, String str3) {
        this.f13730a = str;
        this.f13731e = str2;
        this.f13732f = str3;
    }

    public e(String str, String str2, String str3, h hVar) {
        this.f13730a = str;
        this.f13731e = str2;
        this.f13732f = str3;
    }

    private void e() {
        try {
            File file = new File(this.f13732f);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            com.mbridge.msdk.foundation.same.net.h.b.downloadFile(file, this.f13731e, new com.mbridge.msdk.foundation.same.net.f<Void>() { // from class: com.mbridge.msdk.foundation.same.c.e.1
                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onFinish() {
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onProgressChange(long j2, long j3) {
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onSuccess(l lVar) {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.e.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            e eVar = e.this;
                            String unused = e.this.f13732f;
                            e.this.c();
                        }
                    };
                    if (e.this.f13735i) {
                        com.mbridge.msdk.foundation.same.f.b.f().execute(runnable);
                    } else {
                        runnable.run();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onError(final com.mbridge.msdk.foundation.same.net.b.a aVar) {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.e.1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            e.this.a(e.this.f13731e, "load image from http faild because http return code: " + aVar.f13799a + ".image url is " + e.this.f13731e);
                        }
                    };
                    if (e.this.f13735i) {
                        com.mbridge.msdk.foundation.same.f.b.f().execute(runnable);
                    } else {
                        runnable.run();
                    }
                }
            });
        } catch (Exception e2) {
            a(this.f13731e, e2.getMessage());
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (OutOfMemoryError e3) {
            a(this.f13731e, e3.getMessage());
        }
    }

    protected final void c() {
        if (new File(this.f13732f).exists()) {
            String str = this.f13731e;
            String str2 = this.f13732f;
            a aVar = this.f13734h;
            if (aVar != null) {
                aVar.a(str, str2);
                return;
            }
            return;
        }
        a(this.f13731e, "load image faild.because file[" + this.f13732f + "] is not exist!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        a aVar = this.f13734h;
        if (aVar != null) {
            aVar.b(str, str2);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.e.a
    public final void a() {
        if (!this.f13733g) {
            if (TextUtils.isEmpty(this.f13732f)) {
                a(this.f13731e, "save path is null.");
                return;
            }
            File file = new File(this.f13732f);
            if (!file.exists() || file.length() <= 0) {
                e();
                return;
            } else {
                c();
                return;
            }
        }
        e();
    }
}
