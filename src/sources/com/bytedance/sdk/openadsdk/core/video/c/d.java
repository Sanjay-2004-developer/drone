package com.bytedance.sdk.openadsdk.core.video.c;

import com.bykv.vk.openvk.component.video.api.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: SupportReplayMediaPlayer.java */
/* loaded from: classes2.dex */
public class d extends com.bykv.vk.openvk.component.video.a.d.d {

    /* renamed from: a, reason: collision with root package name */
    private final List<b> f6897a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b, reason: collision with root package name */
    private int f6898b = 1;

    /* renamed from: c, reason: collision with root package name */
    private int f6899c = 1;

    /* renamed from: d, reason: collision with root package name */
    private final a f6900d;

    /* compiled from: SupportReplayMediaPlayer.java */
    public interface b extends a.InterfaceC0097a {
        void a(int i2, int i3);
    }

    static /* synthetic */ int a(d dVar) {
        int i2 = dVar.f6899c;
        dVar.f6899c = i2 + 1;
        return i2;
    }

    public d() {
        a aVar = new a();
        this.f6900d = aVar;
        super.a(aVar);
        a(500);
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.d
    public long p() {
        return super.p() * this.f6898b;
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.d
    public long q() {
        return super.q() + ((this.f6899c - 1) * super.p());
    }

    public void c(int i2) {
        this.f6898b = Math.max(1, i2);
    }

    @Override // com.bykv.vk.openvk.component.video.a.d.d
    public void a(a.InterfaceC0097a interfaceC0097a) {
        if (interfaceC0097a instanceof b) {
            if (this.f6897a.contains(interfaceC0097a)) {
                return;
            }
            this.f6897a.add((b) interfaceC0097a);
            return;
        }
        super.a(interfaceC0097a);
    }

    public int t() {
        return this.f6899c;
    }

    /* compiled from: SupportReplayMediaPlayer.java */
    private class a implements a.InterfaceC0097a {
        private a() {
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar) {
            d.a(d.this);
            if (d.this.f6899c <= d.this.f6898b) {
                Iterator it = d.this.f6897a.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).a(d.this.f6899c, d.this.f6898b);
                }
                d.this.i();
                return;
            }
            Iterator it2 = d.this.f6897a.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).a(aVar);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, long j2) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, j2);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void b(com.bykv.vk.openvk.component.video.api.a aVar) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b(aVar);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, com.bykv.vk.openvk.component.video.api.c.a aVar2) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, aVar2);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, boolean z) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, z);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void c(com.bykv.vk.openvk.component.video.api.a aVar) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).c(aVar);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, i2, i3);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3, int i4) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, i2, i3, i4);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, i2);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void b(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b(aVar, i2);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void a(com.bykv.vk.openvk.component.video.api.a aVar, long j2, long j3) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(aVar, j2, j3);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void d(com.bykv.vk.openvk.component.video.api.a aVar) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).d(aVar);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
        public void e(com.bykv.vk.openvk.component.video.api.a aVar) {
            Iterator it = d.this.f6897a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).e(aVar);
            }
        }
    }
}
