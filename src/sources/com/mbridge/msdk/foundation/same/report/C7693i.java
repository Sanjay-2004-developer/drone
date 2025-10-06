package com.mbridge.msdk.foundation.same.report;

import android.util.Log;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.p327e.C7462a;
import com.mbridge.msdk.p327e.C7500e;
import com.mbridge.msdk.p327e.C7504i;
import com.mbridge.msdk.p327e.C7508m;
import com.mbridge.msdk.p327e.InterfaceC7499d;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: EventLibraryDecorate.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.i */
/* loaded from: classes3.dex */
public final class C7693i implements InterfaceC7499d {
    @Override // com.mbridge.msdk.p327e.InterfaceC7499d
    /* renamed from: a */
    public final Map<String, String> mo24905a(C7508m c7508m, List<C7504i> list, JSONObject jSONObject) {
        HashMap hashMap;
        if (list != null && list.size() != 0) {
            C7692h.m26026a(jSONObject);
            if (jSONObject == null) {
                hashMap = null;
            } else {
                hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, String.valueOf(jSONObject.opt(next)));
                }
            }
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            try {
                hashMap.put("data", URLEncoder.encode(m26032a(list).toString(), C7199b.f17716L));
                return hashMap;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static StringBuilder m26032a(List<C7504i> list) {
        C7500e m24940c;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7504i c7504i = list.get(i2);
            if (c7504i != null && (m24940c = c7504i.m24940c()) != null) {
                JSONObject m24918d = m24940c.m24918d();
                C7692h.m26026a(m24918d);
                if (m24918d == null) {
                    m24918d = new JSONObject();
                }
                try {
                    try {
                        m24918d.put("ts", m24940c.m24920f());
                        int m24941d = c7504i.m24941d() - 1;
                        if (m24941d >= 1) {
                            m24918d.put("retryed", m24941d);
                        }
                        long m24921g = m24940c.m24921g();
                        if (m24921g > 0) {
                            m24918d.put(IronSourceConstants.EVENTS_DURATION, m24921g);
                        }
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "decorateRequestParams: ", e2);
                        }
                    }
                    sb.append(m26031a(m24918d));
                    if (i2 < list.size() - 1) {
                        sb.append("\n");
                    }
                } catch (Throwable th) {
                    sb.append(m26031a(m24918d));
                    throw th;
                }
            }
        }
        return sb;
    }

    /* renamed from: a */
    private static String m26031a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> keys = jSONObject.keys();
        int i2 = 0;
        while (keys.hasNext()) {
            String next = keys.next();
            i2++;
            if (i2 <= jSONObject.length() - 1) {
                sb.append(next);
                sb.append(C7198a.i.f17663b);
                sb.append(jSONObject.opt(next));
                sb.append(C7198a.i.f17665c);
            } else {
                sb.append(next);
                sb.append(C7198a.i.f17663b);
                sb.append(jSONObject.opt(next));
            }
        }
        return sb.toString();
    }
}
