package com.mbridge.msdk.foundation.same.p341c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p352h.C7661b;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import java.io.File;

/* compiled from: CommonImageTask.java */
/* renamed from: com.mbridge.msdk.foundation.same.c.e */
/* loaded from: classes3.dex */
public final class C7620e extends AbstractRunnableC7625a {

    /* renamed from: a */
    private String f20593a;

    /* renamed from: e */
    private String f20594e;

    /* renamed from: f */
    private String f20595f;

    /* renamed from: h */
    private a f20597h;

    /* renamed from: g */
    private boolean f20596g = false;

    /* renamed from: i */
    private boolean f20598i = false;

    /* compiled from: CommonImageTask.java */
    /* renamed from: com.mbridge.msdk.foundation.same.c.e$a */
    public interface a {
        /* renamed from: a */
        void mo25709a(String str, String str2);

        /* renamed from: b */
        void mo25710b(String str, String str2);
    }

    @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
    /* renamed from: b */
    public final void mo24573b() {
    }

    /* renamed from: a */
    public final void m25732a(boolean z) {
        this.f20596g = z;
    }

    /* renamed from: a */
    public final void m25731a(a aVar) {
        this.f20597h = aVar;
    }

    public C7620e(String str, String str2, String str3) {
        this.f20593a = str;
        this.f20594e = str2;
        this.f20595f = str3;
    }

    public C7620e(String str, String str2, String str3, InterfaceC7623h interfaceC7623h) {
        this.f20593a = str;
        this.f20594e = str2;
        this.f20595f = str3;
    }

    /* renamed from: e */
    private void m25730e() {
        try {
            File file = new File(this.f20595f);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            C7661b.downloadFile(file, this.f20594e, new C7650f<Void>() { // from class: com.mbridge.msdk.foundation.same.c.e.1
                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onFinish() {
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onProgressChange(long j2, long j3) {
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onSuccess(C7669l c7669l) {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.e.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7620e c7620e = C7620e.this;
                            String unused = C7620e.this.f20595f;
                            C7620e.this.m25733c();
                        }
                    };
                    if (C7620e.this.f20598i) {
                        C7630b.m25756f().execute(runnable);
                    } else {
                        runnable.run();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
                public final void onError(final C7637a c7637a) {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.e.1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7620e.this.m25727a(C7620e.this.f20594e, "load image from http faild because http return code: " + c7637a.f20662a + ".image url is " + C7620e.this.f20594e);
                        }
                    };
                    if (C7620e.this.f20598i) {
                        C7630b.m25756f().execute(runnable);
                    } else {
                        runnable.run();
                    }
                }
            });
        } catch (Exception e2) {
            m25727a(this.f20594e, e2.getMessage());
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        } catch (OutOfMemoryError e3) {
            m25727a(this.f20594e, e3.getMessage());
        }
    }

    /* renamed from: c */
    protected final void m25733c() {
        if (new File(this.f20595f).exists()) {
            String str = this.f20594e;
            String str2 = this.f20595f;
            a aVar = this.f20597h;
            if (aVar != null) {
                aVar.mo25709a(str, str2);
                return;
            }
            return;
        }
        m25727a(this.f20594e, "load image faild.because file[" + this.f20595f + "] is not exist!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25727a(String str, String str2) {
        a aVar = this.f20597h;
        if (aVar != null) {
            aVar.mo25710b(str, str2);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
    /* renamed from: a */
    public final void mo24570a() {
        if (!this.f20596g) {
            if (TextUtils.isEmpty(this.f20595f)) {
                m25727a(this.f20594e, "save path is null.");
                return;
            }
            File file = new File(this.f20595f);
            if (!file.exists() || file.length() <= 0) {
                m25730e();
                return;
            } else {
                m25733c();
                return;
            }
        }
        m25730e();
    }
}
