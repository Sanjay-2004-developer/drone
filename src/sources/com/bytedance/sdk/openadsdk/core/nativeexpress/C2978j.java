package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2136b;
import com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c;
import com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2138d;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.p206f.p208b.C2484a;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.widget.p214a.C2547a;
import com.bytedance.sdk.component.widget.p214a.InterfaceC2548b;
import com.bytedance.sdk.component.widget.p215b.C2549a;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3038b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3135c;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3118a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import org.json.JSONObject;

/* compiled from: ExpressInitHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.j */
/* loaded from: classes2.dex */
public class C2978j {
    /* renamed from: a */
    public static void m16687a() {
        C2135a.m11206a().m11207a(new InterfaceC2136b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.1
            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2136b
            /* renamed from: a */
            public int mo11215a(String str, ContentValues contentValues, String str2, String[] strArr) {
                return C3118a.m18027a(C2985o.m16723a(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2136b
            /* renamed from: a */
            public Cursor mo11217a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new C3135c(C3118a.m18032a(C2985o.m16723a(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2136b
            /* renamed from: a */
            public int mo11216a(String str, String str2, String[] strArr) {
                return C3118a.m18028a(C2985o.m16723a(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2136b
            /* renamed from: a */
            public void mo11218a(String str, ContentValues contentValues) {
                C3118a.m18034a(C2985o.m16723a(), str, contentValues);
            }
        });
        C2135a.m11206a().m11208a(new InterfaceC2137c() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.2
            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: i */
            public int mo11227i() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: k */
            public int mo11229k() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: a */
            public int mo11219a() {
                if (C2985o.m16727d() == null) {
                    return 0;
                }
                return C2985o.m16727d().mo16882d();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: b */
            public Context mo11220b() {
                return C2985o.m16723a();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: c */
            public Handler mo11221c() {
                return C2926l.m15961c();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: d */
            public void mo11222d() {
                if (C2985o.m16727d().mo16857Y() == 0 || C2985o.m16727d().mo16858Z() == 0) {
                    return;
                }
                C2177e.m11596a().m11599a(C2985o.m16727d().mo16857Y());
                final MessageQueue[] messageQueueArr = new MessageQueue[1];
                if (Build.VERSION.SDK_INT >= 23) {
                    MessageQueue queue = C2926l.m15961c().getLooper().getQueue();
                    messageQueueArr[0] = queue;
                    m16688a(queue);
                } else {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        MessageQueue myQueue = Looper.myQueue();
                        messageQueueArr[0] = myQueue;
                        m16688a(myQueue);
                        return;
                    }
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            messageQueueArr[0] = Looper.myQueue();
                            m16688a(messageQueueArr[0]);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m16688a(MessageQueue messageQueue) {
                if (messageQueue != null) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.2.2
                        @Override // android.os.MessageQueue.IdleHandler
                        public boolean queueIdle() {
                            C3038b.m17446b().m17447c();
                            return false;
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: e */
            public C2145a mo11223e() {
                return C2985o.m16726c().mo16731a();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: f */
            public C2484a mo11224f() {
                return C3105c.m17819a().m17824b().m13208d();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: g */
            public C2485b mo11225g() {
                return C3105c.m17819a().m17824b().m13207c();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: h */
            public String mo11226h() {
                return C2922h.m15900b().m15923d();
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c
            /* renamed from: j */
            public int mo11228j() {
                return C2985o.m16727d().mo16857Y();
            }
        });
        C2135a.m11206a().m11209a(new InterfaceC2138d() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.3
            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2138d
            /* renamed from: a */
            public void mo11230a(int i2) {
                C3095b.m17787a().m17795a(C3093b.m17751b().m17756b(i2).m17764f(C2897g.m15677a(i2)));
            }

            @Override // com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2138d
            /* renamed from: a */
            public void mo11231a(int i2, String str) {
                C3095b.m17787a().m17802b(C3093b.m17751b().m17756b(i2).m17764f(str));
            }
        });
        C2547a.m13606a().m13607a(new InterfaceC2548b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.4
            @Override // com.bytedance.sdk.component.widget.p214a.InterfaceC2548b
            /* renamed from: a */
            public void mo13609a(C2549a c2549a, String str, String str2, JSONObject jSONObject, long j2) {
                AbstractC2944q m16209b = AbstractC2944q.m16209b();
                m16209b.mo16405q(c2549a.m13610a());
                m16209b.mo16412s(c2549a.m13613b());
                m16209b.mo16406q(c2549a.m13615c());
                C2703c.m14241b(m16209b, str, str2, jSONObject, j2);
            }
        });
    }
}
