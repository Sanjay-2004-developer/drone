package com.bytedance.sdk.openadsdk.core.video.p254c;

import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.p107a.p119d.C1916d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: SupportReplayMediaPlayer.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.c.d */
/* loaded from: classes2.dex */
public class C3017d extends C1916d {

    /* renamed from: a */
    private final List<b> f12053a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    private int f12054b = 1;

    /* renamed from: c */
    private int f12055c = 1;

    /* renamed from: d */
    private final a f12056d;

    /* compiled from: SupportReplayMediaPlayer.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.c.d$b */
    public interface b extends InterfaceC1919a.a {
        /* renamed from: a */
        void mo17171a(int i2, int i3);
    }

    /* renamed from: a */
    static /* synthetic */ int m17172a(C3017d c3017d) {
        int i2 = c3017d.f12055c;
        c3017d.f12055c = i2 + 1;
        return i2;
    }

    public C3017d() {
        a aVar = new a();
        this.f12056d = aVar;
        super.mo10472a(aVar);
        m10467a(500);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.C1916d
    /* renamed from: p */
    public long mo10493p() {
        return super.mo10493p() * this.f12054b;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.C1916d
    /* renamed from: q */
    public long mo10494q() {
        return super.mo10494q() + ((this.f12055c - 1) * super.mo10493p());
    }

    /* renamed from: c */
    public void m17176c(int i2) {
        this.f12054b = Math.max(1, i2);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.C1916d
    /* renamed from: a */
    public void mo10472a(InterfaceC1919a.a aVar) {
        if (aVar instanceof b) {
            if (this.f12053a.contains(aVar)) {
                return;
            }
            this.f12053a.add((b) aVar);
            return;
        }
        super.mo10472a(aVar);
    }

    /* renamed from: t */
    public int m17177t() {
        return this.f12055c;
    }

    /* compiled from: SupportReplayMediaPlayer.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.c.d$a */
    private class a implements InterfaceC1919a.a {
        private a() {
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10508a(InterfaceC1919a interfaceC1919a) {
            C3017d.m17172a(C3017d.this);
            if (C3017d.this.f12055c <= C3017d.this.f12054b) {
                Iterator it = C3017d.this.f12053a.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).mo17171a(C3017d.this.f12055c, C3017d.this.f12054b);
                }
                C3017d.this.m10486i();
                return;
            }
            Iterator it2 = C3017d.this.f12053a.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).mo10508a(interfaceC1919a);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10512a(InterfaceC1919a interfaceC1919a, long j2) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10512a(interfaceC1919a, j2);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: b */
        public void mo10516b(InterfaceC1919a interfaceC1919a) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10516b(interfaceC1919a);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10514a(InterfaceC1919a interfaceC1919a, C1925a c1925a) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10514a(interfaceC1919a, c1925a);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10515a(InterfaceC1919a interfaceC1919a, boolean z) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10515a(interfaceC1919a, z);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: c */
        public void mo10518c(InterfaceC1919a interfaceC1919a) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10518c(interfaceC1919a);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10510a(InterfaceC1919a interfaceC1919a, int i2, int i3) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10510a(interfaceC1919a, i2, i3);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10511a(InterfaceC1919a interfaceC1919a, int i2, int i3, int i4) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10511a(interfaceC1919a, i2, i3, i4);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10509a(InterfaceC1919a interfaceC1919a, int i2) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10509a(interfaceC1919a, i2);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: b */
        public void mo10517b(InterfaceC1919a interfaceC1919a, int i2) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10517b(interfaceC1919a, i2);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: a */
        public void mo10513a(InterfaceC1919a interfaceC1919a, long j2, long j3) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10513a(interfaceC1919a, j2, j3);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: d */
        public void mo10519d(InterfaceC1919a interfaceC1919a) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10519d(interfaceC1919a);
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
        /* renamed from: e */
        public void mo10520e(InterfaceC1919a interfaceC1919a) {
            Iterator it = C3017d.this.f12053a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo10520e(interfaceC1919a);
            }
        }
    }
}
