package com.mbridge.msdk.foundation.same.p341c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p339a.C7605a;
import com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c;
import com.mbridge.msdk.foundation.same.p341c.C7619d;
import com.mbridge.msdk.foundation.same.p341c.C7620e;
import com.mbridge.msdk.foundation.same.p343e.C7626b;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: CommonImageLoader.java */
/* renamed from: com.mbridge.msdk.foundation.same.c.b */
/* loaded from: classes3.dex */
public final class C7617b {

    /* renamed from: a */
    private static C7617b f20546a;

    /* renamed from: b */
    private C7626b f20547b;

    /* renamed from: c */
    private InterfaceC7607c<String, Bitmap> f20548c;

    /* renamed from: d */
    private LinkedHashMap<String, List<InterfaceC7618c>> f20549d = new LinkedHashMap<>();

    /* renamed from: e */
    private Handler f20550e = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.same.c.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                if (message.what == 1) {
                    String string = message.getData().getString("message_key");
                    Bitmap m25690a = C7616a.m25690a(message.getData().getString("message_bitmap"));
                    C7617b.this.m25704a(string, m25690a);
                    LinkedList linkedList = (LinkedList) C7617b.this.f20549d.get(string);
                    if (linkedList != null) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            InterfaceC7618c interfaceC7618c = (InterfaceC7618c) it.next();
                            if (interfaceC7618c != null) {
                                interfaceC7618c.onSuccessLoad(m25690a, string);
                            }
                        }
                    }
                    C7617b.this.f20549d.remove(string);
                    return;
                }
                if (message.what == 2) {
                    String string2 = message.getData().getString("message_key");
                    String string3 = message.getData().getString("message_message");
                    LinkedList linkedList2 = (LinkedList) C7617b.this.f20549d.get(string2);
                    if (linkedList2 != null) {
                        Iterator it2 = linkedList2.iterator();
                        while (it2.hasNext()) {
                            InterfaceC7618c interfaceC7618c2 = (InterfaceC7618c) it2.next();
                            if (interfaceC7618c2 != null) {
                                interfaceC7618c2.onFailedLoad(string3, string2);
                            }
                        }
                    }
                    C7617b.this.f20549d.remove(string2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: a */
    public final void m25704a(String str, Bitmap bitmap) {
        if (m25701d(str) != null || bitmap == null) {
            return;
        }
        this.f20548c.mo24526a(str, bitmap);
    }

    /* renamed from: d */
    private Bitmap m25701d(String str) {
        return this.f20548c.mo24527b(str);
    }

    private C7617b(Context context) {
        this.f20547b = new C7626b(context);
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        int m24371z = m24403g != null ? m24403g.m24371z() : 10;
        this.f20548c = new C7605a(((int) Runtime.getRuntime().maxMemory()) / (m24371z > 0 ? m24371z : 10));
    }

    /* renamed from: a */
    public static C7617b m25692a(Context context) {
        if (f20546a == null) {
            f20546a = new C7617b(context);
        }
        return f20546a;
    }

    /* renamed from: a */
    public final Bitmap m25702a(String str) {
        Bitmap m25690a;
        C7619d c7619d;
        if (C7717af.m26263a(str)) {
            return null;
        }
        if (!C7622g.m25736b()) {
            String m26226a = C7716ae.m26226a(str);
            File file = new File(m26226a);
            if (m25701d(str) != null) {
                return m25701d(str);
            }
            if (!file.exists() || (m25690a = C7616a.m25690a(m26226a)) == null) {
                return null;
            }
            m25704a(str, m25690a);
            return m25690a;
        }
        c7619d = C7619d.a.f20580a;
        return c7619d.m25716a(str);
    }

    /* renamed from: b */
    public final boolean m25706b(String str) {
        C7619d c7619d;
        if (C7717af.m26263a(str)) {
            return false;
        }
        if (!C7622g.m25736b()) {
            return m25701d(str) != null || new File(C7716ae.m26226a(str)).exists();
        }
        c7619d = C7619d.a.f20580a;
        return c7619d.m25718b(str);
    }

    /* renamed from: a */
    private void m25698a(String str, String str2, String str3, boolean z, boolean z2, InterfaceC7618c interfaceC7618c) {
        if (!this.f20549d.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(interfaceC7618c);
            this.f20549d.put(str2, linkedList);
            this.f20547b.m25746a(m25693a(str, str2, str3, z, z2));
            return;
        }
        LinkedList linkedList2 = (LinkedList) this.f20549d.get(str2);
        if (linkedList2 == null || linkedList2.contains(interfaceC7618c)) {
            return;
        }
        linkedList2.add(interfaceC7618c);
    }

    /* renamed from: a */
    private C7620e m25693a(String str, String str2, String str3, boolean z, boolean z2) {
        C7620e.a aVar = new C7620e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.5
            @Override // com.mbridge.msdk.foundation.same.p341c.C7620e.a
            /* renamed from: a */
            public final void mo25709a(String str4, String str5) {
                Message obtainMessage = C7617b.this.f20550e.obtainMessage();
                obtainMessage.what = 1;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", str4);
                bundle.putString("message_bitmap", str5);
                obtainMessage.setData(bundle);
                C7617b.this.f20550e.sendMessage(obtainMessage);
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.C7620e.a
            /* renamed from: b */
            public final void mo25710b(String str4, String str5) {
                Message obtainMessage = C7617b.this.f20550e.obtainMessage();
                obtainMessage.what = 2;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", str4);
                bundle.putString("message_message", str5);
                obtainMessage.setData(bundle);
                C7617b.this.f20550e.sendMessage(obtainMessage);
            }
        };
        C7620e c7620e = new C7620e(str, str2, str3);
        c7620e.m25732a(z);
        c7620e.m25731a(aVar);
        return c7620e;
    }

    /* renamed from: a */
    public final void m25703a() {
        if (C7622g.m25736b()) {
            return;
        }
        this.f20548c.mo24528b();
        LinkedHashMap<String, List<InterfaceC7618c>> linkedHashMap = this.f20549d;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    /* renamed from: b */
    public static void m25700b() {
        if (C7622g.m25736b()) {
            return;
        }
        f20546a.m25707c();
    }

    /* renamed from: a */
    public final void m25705a(final String str, final InterfaceC7618c interfaceC7618c) {
        C7619d c7619d;
        C7619d c7619d2;
        C7619d c7619d3;
        if (!C7622g.m25736b()) {
            final String m26226a = C7716ae.m26226a(str);
            if (C7622g.m25735a()) {
                final boolean z = false;
                if (C7717af.m26263a(str) || C7717af.m26263a(str) || C7717af.m26263a(m26226a)) {
                    return;
                }
                if (C7622g.m25736b()) {
                    c7619d2 = C7619d.a.f20580a;
                    c7619d2.m25717a(str, null, interfaceC7618c);
                    return;
                } else {
                    final InterfaceC7623h interfaceC7623h = null;
                    C7622g.m25737c().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (new File(m26226a).exists()) {
                                Bitmap m25690a = C7616a.m25690a(m26226a);
                                if (m25690a != null && !m25690a.isRecycled()) {
                                    InterfaceC7623h interfaceC7623h2 = interfaceC7623h;
                                    if (interfaceC7623h2 != null) {
                                        try {
                                            Bitmap m25738a = interfaceC7623h2.m25738a(m25690a);
                                            if (m25738a != null) {
                                                C7617b.m25695a(C7617b.this, str, m25738a, interfaceC7618c);
                                            } else {
                                                C7617b.m25696a(C7617b.this, str, "image transform failed", interfaceC7618c);
                                            }
                                            return;
                                        } catch (Exception unused) {
                                            C7617b.m25696a(C7617b.this, str, "image transform failed", interfaceC7618c);
                                            return;
                                        }
                                    }
                                    C7617b.m25695a(C7617b.this, str, m25690a, interfaceC7618c);
                                    return;
                                }
                                C7617b.m25697a(C7617b.this, str, str, m26226a, true, z, interfaceC7618c, interfaceC7623h);
                                return;
                            }
                            C7617b.m25697a(C7617b.this, str, str, m26226a, false, z, interfaceC7618c, interfaceC7623h);
                        }
                    });
                    return;
                }
            }
            if (C7717af.m26263a(str) || C7717af.m26263a(str) || C7717af.m26263a(m26226a)) {
                return;
            }
            if (C7622g.m25736b()) {
                c7619d = C7619d.a.f20580a;
                c7619d.m25717a(str, null, interfaceC7618c);
                return;
            }
            File file = new File(m26226a);
            Bitmap m25701d = m25701d(str);
            if (m25701d != null && !m25701d.isRecycled()) {
                interfaceC7618c.onSuccessLoad(m25701d, str);
                return;
            }
            if (file.exists()) {
                Bitmap m25690a = C7616a.m25690a(m26226a);
                if (m25690a != null && !m25690a.isRecycled()) {
                    m25704a(str, m25690a);
                    interfaceC7618c.onSuccessLoad(m25690a, str);
                    return;
                } else {
                    m25698a(str, str, m26226a, true, false, interfaceC7618c);
                    return;
                }
            }
            m25698a(str, str, m26226a, false, false, interfaceC7618c);
            return;
        }
        c7619d3 = C7619d.a.f20580a;
        c7619d3.m25717a(str, null, interfaceC7618c);
    }

    /* renamed from: c */
    public final void m25707c() {
        InterfaceC7607c<String, Bitmap> interfaceC7607c;
        if (C7622g.m25736b() || (interfaceC7607c = this.f20548c) == null) {
            return;
        }
        interfaceC7607c.mo24528b();
    }

    /* renamed from: c */
    public final void m25708c(String str) {
        if (C7622g.m25736b()) {
            return;
        }
        try {
            InterfaceC7607c<String, Bitmap> interfaceC7607c = this.f20548c;
            if (interfaceC7607c == null || !interfaceC7607c.mo24524a().contains(str)) {
                return;
            }
            this.f20548c.mo24525a(str);
        } catch (Throwable th) {
            C7712aa.m26198d("ImageLoader", th.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m25695a(C7617b c7617b, final String str, final Bitmap bitmap, final InterfaceC7618c interfaceC7618c) {
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("ImageLoader", "handler image load success event");
        }
        if (interfaceC7618c == null) {
            return;
        }
        c7617b.f20550e.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7618c interfaceC7618c2 = interfaceC7618c;
                if (interfaceC7618c2 != null) {
                    interfaceC7618c2.onSuccessLoad(bitmap, str);
                }
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m25696a(C7617b c7617b, final String str, final String str2, final InterfaceC7618c interfaceC7618c) {
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("ImageLoader", "handler image load failed event");
        }
        if (interfaceC7618c == null) {
            return;
        }
        c7617b.f20550e.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7618c interfaceC7618c2 = interfaceC7618c;
                if (interfaceC7618c2 != null) {
                    interfaceC7618c2.onFailedLoad(str2, str);
                }
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m25697a(C7617b c7617b, final String str, String str2, String str3, boolean z, boolean z2, final InterfaceC7618c interfaceC7618c, final InterfaceC7623h interfaceC7623h) {
        if (!c7617b.f20549d.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(interfaceC7618c);
            c7617b.f20549d.put(str2, linkedList);
            C7620e.a aVar = new C7620e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.6
                @Override // com.mbridge.msdk.foundation.same.p341c.C7620e.a
                /* renamed from: a */
                public final void mo25709a(String str4, String str5) {
                    Bitmap m25690a = C7616a.m25690a(str5);
                    if (m25690a != null && !m25690a.isRecycled()) {
                        InterfaceC7623h interfaceC7623h2 = interfaceC7623h;
                        if (interfaceC7623h2 != null) {
                            try {
                                Bitmap m25738a = interfaceC7623h2.m25738a(m25690a);
                                if (m25738a != null) {
                                    C7617b.m25695a(C7617b.this, str, m25738a, interfaceC7618c);
                                } else {
                                    C7617b.m25696a(C7617b.this, str, "bitmap transform failed", interfaceC7618c);
                                }
                                return;
                            } catch (Exception unused) {
                                C7617b.m25696a(C7617b.this, str, "bitmap transform failed", interfaceC7618c);
                                return;
                            }
                        }
                        C7617b.m25695a(C7617b.this, str, m25690a, interfaceC7618c);
                        return;
                    }
                    C7617b.m25696a(C7617b.this, str, "bitmap file not found", interfaceC7618c);
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.C7620e.a
                /* renamed from: b */
                public final void mo25710b(String str4, String str5) {
                    C7617b.m25696a(C7617b.this, str, str5, interfaceC7618c);
                }
            };
            C7620e c7620e = new C7620e(str, str2, str3, interfaceC7623h);
            c7620e.m25732a(z);
            c7620e.m25731a(aVar);
            C7630b.m25755e().execute(c7620e);
            return;
        }
        LinkedList linkedList2 = (LinkedList) c7617b.f20549d.get(str2);
        if (linkedList2 == null || linkedList2.contains(interfaceC7618c)) {
            return;
        }
        linkedList2.add(interfaceC7618c);
    }
}
