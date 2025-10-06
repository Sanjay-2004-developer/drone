package com.mbridge.msdk.videocommon.download;

/* compiled from: DownloadTask.java */
/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.e.b f16929a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTask.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public static f f16930a = new f();
    }

    private f() {
        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
            this.f16929a = new com.mbridge.msdk.foundation.same.e.b(com.mbridge.msdk.foundation.controller.b.d().g());
        }
    }

    public final void a(com.mbridge.msdk.foundation.same.e.a aVar) {
        com.mbridge.msdk.foundation.same.e.b bVar = this.f16929a;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }
}
