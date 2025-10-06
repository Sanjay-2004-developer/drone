package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import java.util.Map;
import org.json.JSONObject;
import p442q.InterfaceC8909e;
import p443r.InterfaceC8913b;
import p443r.InterfaceC8914c;
import p443r.InterfaceC8915d;

/* renamed from: com.ironsource.sdk.controller.r */
/* loaded from: classes3.dex */
public interface InterfaceC7233r {

    /* renamed from: com.ironsource.sdk.controller.r$a */
    public interface a {
        /* renamed from: a */
        void mo23386a(InterfaceC7227l.a aVar);
    }

    /* renamed from: com.ironsource.sdk.controller.r$b */
    public interface b {
        /* renamed from: a */
        void mo23387a(C7237v c7237v);
    }

    /* renamed from: a */
    void mo23236a(Activity activity);

    /* renamed from: a */
    void mo23237a(Context context);

    /* renamed from: a */
    void mo23240a(InterfaceC7227l.c cVar, a aVar);

    /* renamed from: a */
    void mo23246a(C7245c c7245c);

    /* renamed from: a */
    void mo23247a(C7245c c7245c, Map<String, String> map, InterfaceC8913b interfaceC8913b);

    /* renamed from: a */
    void mo23248a(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c);

    /* renamed from: a */
    void mo23254a(String str, String str2, C7245c c7245c, InterfaceC8913b interfaceC8913b);

    /* renamed from: a */
    void mo23255a(String str, String str2, C7245c c7245c, InterfaceC8914c interfaceC8914c);

    /* renamed from: a */
    void mo23256a(String str, String str2, C7245c c7245c, InterfaceC8915d interfaceC8915d);

    /* renamed from: a */
    void mo23258a(String str, String str2, Map<String, String> map, InterfaceC8909e interfaceC8909e);

    /* renamed from: a */
    void mo23259a(String str, String str2, InterfaceC8909e interfaceC8909e);

    /* renamed from: a */
    void mo23260a(String str, InterfaceC8914c interfaceC8914c);

    /* renamed from: a */
    void mo23261a(Map<String, String> map, InterfaceC8909e interfaceC8909e);

    /* renamed from: a */
    void mo23262a(JSONObject jSONObject);

    /* renamed from: a */
    void mo23263a(JSONObject jSONObject, InterfaceC8913b interfaceC8913b);

    /* renamed from: a */
    void mo23264a(JSONObject jSONObject, InterfaceC8914c interfaceC8914c);

    /* renamed from: a */
    void mo23265a(JSONObject jSONObject, InterfaceC8915d interfaceC8915d);

    /* renamed from: a */
    boolean mo23267a(String str);

    /* renamed from: b */
    void mo23269b();

    /* renamed from: b */
    void mo23271b(Context context);

    /* renamed from: b */
    void mo23272b(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c);

    /* renamed from: b */
    void mo23275b(JSONObject jSONObject);

    @Deprecated
    /* renamed from: c */
    void mo23276c();

    /* renamed from: d */
    void mo23279d();

    void destroy();

    /* renamed from: e */
    void mo23280e();

    C7246d.c getType();
}
