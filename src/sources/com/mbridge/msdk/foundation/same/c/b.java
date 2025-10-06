package com.mbridge.msdk.foundation.same.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.c.d;
import com.mbridge.msdk.foundation.same.c.e;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: CommonImageLoader.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static b f13683a;

    /* renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.e.b f13684b;

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.a.c<String, Bitmap> f13685c;

    /* renamed from: d, reason: collision with root package name */
    private LinkedHashMap<String, List<c>> f13686d = new LinkedHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private Handler f13687e = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.same.c.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                if (message.what == 1) {
                    String string = message.getData().getString("message_key");
                    Bitmap a2 = a.a(message.getData().getString("message_bitmap"));
                    b.this.a(string, a2);
                    LinkedList linkedList = (LinkedList) b.this.f13686d.get(string);
                    if (linkedList != null) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            c cVar = (c) it.next();
                            if (cVar != null) {
                                cVar.onSuccessLoad(a2, string);
                            }
                        }
                    }
                    b.this.f13686d.remove(string);
                    return;
                }
                if (message.what == 2) {
                    String string2 = message.getData().getString("message_key");
                    String string3 = message.getData().getString("message_message");
                    LinkedList linkedList2 = (LinkedList) b.this.f13686d.get(string2);
                    if (linkedList2 != null) {
                        Iterator it2 = linkedList2.iterator();
                        while (it2.hasNext()) {
                            c cVar2 = (c) it2.next();
                            if (cVar2 != null) {
                                cVar2.onFailedLoad(string3, string2);
                            }
                        }
                    }
                    b.this.f13686d.remove(string2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    public final void a(String str, Bitmap bitmap) {
        if (d(str) != null || bitmap == null) {
            return;
        }
        this.f13685c.a(str, bitmap);
    }

    private Bitmap d(String str) {
        return this.f13685c.b(str);
    }

    private b(Context context) {
        this.f13684b = new com.mbridge.msdk.foundation.same.e.b(context);
        com.mbridge.msdk.c.e g2 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        int z = g2 != null ? g2.z() : 10;
        this.f13685c = new com.mbridge.msdk.foundation.same.a.a(((int) Runtime.getRuntime().maxMemory()) / (z > 0 ? z : 10));
    }

    public static b a(Context context) {
        if (f13683a == null) {
            f13683a = new b(context);
        }
        return f13683a;
    }

    public final Bitmap a(String str) {
        Bitmap a2;
        d dVar;
        if (af.a(str)) {
            return null;
        }
        if (!g.b()) {
            String a3 = ae.a(str);
            File file = new File(a3);
            if (d(str) != null) {
                return d(str);
            }
            if (!file.exists() || (a2 = a.a(a3)) == null) {
                return null;
            }
            a(str, a2);
            return a2;
        }
        dVar = d.a.f13717a;
        return dVar.a(str);
    }

    public final boolean b(String str) {
        d dVar;
        if (af.a(str)) {
            return false;
        }
        if (!g.b()) {
            return d(str) != null || new File(ae.a(str)).exists();
        }
        dVar = d.a.f13717a;
        return dVar.b(str);
    }

    private void a(String str, String str2, String str3, boolean z, boolean z2, c cVar) {
        if (!this.f13686d.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(cVar);
            this.f13686d.put(str2, linkedList);
            this.f13684b.a(a(str, str2, str3, z, z2));
            return;
        }
        LinkedList linkedList2 = (LinkedList) this.f13686d.get(str2);
        if (linkedList2 == null || linkedList2.contains(cVar)) {
            return;
        }
        linkedList2.add(cVar);
    }

    private e a(String str, String str2, String str3, boolean z, boolean z2) {
        e.a aVar = new e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.5
            @Override // com.mbridge.msdk.foundation.same.c.e.a
            public final void a(String str4, String str5) {
                Message obtainMessage = b.this.f13687e.obtainMessage();
                obtainMessage.what = 1;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", str4);
                bundle.putString("message_bitmap", str5);
                obtainMessage.setData(bundle);
                b.this.f13687e.sendMessage(obtainMessage);
            }

            @Override // com.mbridge.msdk.foundation.same.c.e.a
            public final void b(String str4, String str5) {
                Message obtainMessage = b.this.f13687e.obtainMessage();
                obtainMessage.what = 2;
                Bundle bundle = new Bundle();
                bundle.putString("message_key", str4);
                bundle.putString("message_message", str5);
                obtainMessage.setData(bundle);
                b.this.f13687e.sendMessage(obtainMessage);
            }
        };
        e eVar = new e(str, str2, str3);
        eVar.a(z);
        eVar.a(aVar);
        return eVar;
    }

    public final void a() {
        if (g.b()) {
            return;
        }
        this.f13685c.b();
        LinkedHashMap<String, List<c>> linkedHashMap = this.f13686d;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public static void b() {
        if (g.b()) {
            return;
        }
        f13683a.c();
    }

    public final void a(final String str, final c cVar) {
        d dVar;
        d dVar2;
        d dVar3;
        if (!g.b()) {
            final String a2 = ae.a(str);
            if (g.a()) {
                final boolean z = false;
                if (af.a(str) || af.a(str) || af.a(a2)) {
                    return;
                }
                if (g.b()) {
                    dVar2 = d.a.f13717a;
                    dVar2.a(str, null, cVar);
                    return;
                } else {
                    final h hVar = null;
                    g.c().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (new File(a2).exists()) {
                                Bitmap a3 = a.a(a2);
                                if (a3 != null && !a3.isRecycled()) {
                                    h hVar2 = hVar;
                                    if (hVar2 != null) {
                                        try {
                                            Bitmap a4 = hVar2.a(a3);
                                            if (a4 != null) {
                                                b.a(b.this, str, a4, cVar);
                                            } else {
                                                b.a(b.this, str, "image transform failed", cVar);
                                            }
                                            return;
                                        } catch (Exception unused) {
                                            b.a(b.this, str, "image transform failed", cVar);
                                            return;
                                        }
                                    }
                                    b.a(b.this, str, a3, cVar);
                                    return;
                                }
                                b.a(b.this, str, str, a2, true, z, cVar, hVar);
                                return;
                            }
                            b.a(b.this, str, str, a2, false, z, cVar, hVar);
                        }
                    });
                    return;
                }
            }
            if (af.a(str) || af.a(str) || af.a(a2)) {
                return;
            }
            if (g.b()) {
                dVar = d.a.f13717a;
                dVar.a(str, null, cVar);
                return;
            }
            File file = new File(a2);
            Bitmap d2 = d(str);
            if (d2 != null && !d2.isRecycled()) {
                cVar.onSuccessLoad(d2, str);
                return;
            }
            if (file.exists()) {
                Bitmap a3 = a.a(a2);
                if (a3 != null && !a3.isRecycled()) {
                    a(str, a3);
                    cVar.onSuccessLoad(a3, str);
                    return;
                } else {
                    a(str, str, a2, true, false, cVar);
                    return;
                }
            }
            a(str, str, a2, false, false, cVar);
            return;
        }
        dVar3 = d.a.f13717a;
        dVar3.a(str, null, cVar);
    }

    public final void c() {
        com.mbridge.msdk.foundation.same.a.c<String, Bitmap> cVar;
        if (g.b() || (cVar = this.f13685c) == null) {
            return;
        }
        cVar.b();
    }

    public final void c(String str) {
        if (g.b()) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.a.c<String, Bitmap> cVar = this.f13685c;
            if (cVar == null || !cVar.a().contains(str)) {
                return;
            }
            this.f13685c.a(str);
        } catch (Throwable th) {
            aa.d("ImageLoader", th.getMessage());
        }
    }

    static /* synthetic */ void a(b bVar, final String str, final Bitmap bitmap, final c cVar) {
        if (MBridgeConstans.DEBUG) {
            aa.a("ImageLoader", "handler image load success event");
        }
        if (cVar == null) {
            return;
        }
        bVar.f13687e.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccessLoad(bitmap, str);
                }
            }
        });
    }

    static /* synthetic */ void a(b bVar, final String str, final String str2, final c cVar) {
        if (MBridgeConstans.DEBUG) {
            aa.a("ImageLoader", "handler image load failed event");
        }
        if (cVar == null) {
            return;
        }
        bVar.f13687e.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onFailedLoad(str2, str);
                }
            }
        });
    }

    static /* synthetic */ void a(b bVar, final String str, String str2, String str3, boolean z, boolean z2, final c cVar, final h hVar) {
        if (!bVar.f13686d.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(cVar);
            bVar.f13686d.put(str2, linkedList);
            e.a aVar = new e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.6
                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void a(String str4, String str5) {
                    Bitmap a2 = a.a(str5);
                    if (a2 != null && !a2.isRecycled()) {
                        h hVar2 = hVar;
                        if (hVar2 != null) {
                            try {
                                Bitmap a3 = hVar2.a(a2);
                                if (a3 != null) {
                                    b.a(b.this, str, a3, cVar);
                                } else {
                                    b.a(b.this, str, "bitmap transform failed", cVar);
                                }
                                return;
                            } catch (Exception unused) {
                                b.a(b.this, str, "bitmap transform failed", cVar);
                                return;
                            }
                        }
                        b.a(b.this, str, a2, cVar);
                        return;
                    }
                    b.a(b.this, str, "bitmap file not found", cVar);
                }

                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void b(String str4, String str5) {
                    b.a(b.this, str, str5, cVar);
                }
            };
            e eVar = new e(str, str2, str3, hVar);
            eVar.a(z);
            eVar.a(aVar);
            com.mbridge.msdk.foundation.same.f.b.e().execute(eVar);
            return;
        }
        LinkedList linkedList2 = (LinkedList) bVar.f13686d.get(str2);
        if (linkedList2 == null || linkedList2.contains(cVar)) {
            return;
        }
        linkedList2.add(cVar);
    }
}
