package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.same.p343e.C7626b;

/* compiled from: DownloadTask.java */
/* renamed from: com.mbridge.msdk.videocommon.download.f */
/* loaded from: classes4.dex */
public final class C8527f {

    /* renamed from: a */
    private C7626b f24493a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTask.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.f$a */
    static class a {

        /* renamed from: a */
        public static C8527f f24494a = new C8527f();
    }

    private C8527f() {
        if (C7535b.m25216d().m25238g() != null) {
            this.f24493a = new C7626b(C7535b.m25216d().m25238g());
        }
    }

    /* renamed from: a */
    public final void m28932a(AbstractRunnableC7625a abstractRunnableC7625a) {
        C7626b c7626b = this.f24493a;
        if (c7626b != null) {
            c7626b.m25746a(abstractRunnableC7625a);
        }
    }
}
