package sg.bigo.ads.core.p504f.p505a;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p504f.C9268a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: sg.bigo.ads.core.f.a.h */
/* loaded from: classes4.dex */
public final class C9291h {

    /* renamed from: a */
    final Node f27516a;

    public C9291h(Node node) {
        this.f27516a = node;
    }

    /* renamed from: a */
    private static void m31299a(List<C9295l> list, List<String> list2, float f2) {
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            list.add(new C9295l(it.next(), f2));
        }
    }

    /* renamed from: b */
    private List<String> m31300b(String str) {
        List<Node> m31267b;
        ArrayList arrayList = new ArrayList();
        Node m31262a = C9268a.m31262a(this.f27516a, "TrackingEvents");
        if (m31262a == null || (m31267b = C9268a.m31267b(m31262a, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(str))) == null) {
            return arrayList;
        }
        Iterator<Node> it = m31267b.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (m31261a != null) {
                arrayList.add(m31261a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    final String m31301a() {
        Node m31263a = C9268a.m31263a(this.f27516a, "VideoClicks", null, null);
        if (m31263a == null) {
            return null;
        }
        return C9268a.m31261a(C9268a.m31263a(m31263a, "ClickThrough", null, null));
    }

    /* renamed from: a */
    final List<C9297n> m31302a(String str) {
        List<String> m31300b = m31300b(str);
        ArrayList arrayList = new ArrayList(m31300b.size());
        Iterator<String> it = m31300b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C9297n(it.next()));
        }
        return arrayList;
    }

    /* renamed from: b */
    final List<C9297n> m31303b() {
        List<Node> m31268c;
        ArrayList arrayList = new ArrayList();
        Node m31262a = C9268a.m31262a(this.f27516a, "VideoClicks");
        if (m31262a == null || (m31268c = C9268a.m31268c(m31262a, "ClickTracking")) == null) {
            return arrayList;
        }
        Iterator<Node> it = m31268c.iterator();
        while (it.hasNext()) {
            String m31261a = C9268a.m31261a(it.next());
            if (m31261a != null) {
                arrayList.add(new C9297n(m31261a));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    final List<C9293j> m31304c() {
        List<String> m31300b = m31300b(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = m31300b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C9293j(it.next(), true));
        }
        Iterator<String> it2 = m31300b(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE).iterator();
        while (it2.hasNext()) {
            arrayList.add(new C9293j(it2.next(), false));
        }
        return arrayList;
    }

    /* renamed from: d */
    final List<C9297n> m31305d() {
        List<C9297n> m31302a = m31302a("close");
        m31302a.addAll(m31302a("closeLinear"));
        return m31302a;
    }

    /* renamed from: e */
    final List<C9297n> m31306e() {
        List<String> m31300b = m31300b(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = m31300b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C9297n(it.next(), (byte) 0));
        }
        return arrayList;
    }

    /* renamed from: f */
    final List<C9297n> m31307f() {
        List<String> m31300b = m31300b(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = m31300b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C9297n(it.next(), (byte) 0));
        }
        return arrayList;
    }

    /* renamed from: g */
    final List<C9295l> m31308g() {
        ArrayList arrayList = new ArrayList();
        m31299a(arrayList, m31300b("firstQuartile"), 25.0f);
        m31299a(arrayList, m31300b(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT), 50.0f);
        m31299a(arrayList, m31300b("thirdQuartile"), 75.0f);
        List<Node> m31267b = C9268a.m31267b(C9268a.m31262a(this.f27516a, "TrackingEvents"), "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(NotificationCompat.CATEGORY_PROGRESS));
        if (m31267b != null) {
            for (Node node : m31267b) {
                String m31270e = C9268a.m31270e(node, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                if (m31270e != null) {
                    String trim = m31270e.trim();
                    if (C9298o.m31327a(trim)) {
                        String m31261a = C9268a.m31261a(node);
                        try {
                            int m31330d = C9298o.m31330d(trim);
                            if (m31330d >= 0 && C9132q.m30792b(m31261a)) {
                                arrayList.add(new C9295l(m31261a, m31330d));
                            }
                        } catch (NumberFormatException unused) {
                            C9080a.m30531a(0, 3, "VastLinearNode", String.format("Failed to parse VAST progress tracker %s", trim));
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: h */
    final List<C9286c> m31309h() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = m31300b("start").iterator();
        while (it.hasNext()) {
            arrayList.add(new C9286c(it.next(), 0));
        }
        Node m31262a = C9268a.m31262a(this.f27516a, "TrackingEvents");
        List<Node> m31267b = C9268a.m31267b(m31262a, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(NotificationCompat.CATEGORY_PROGRESS));
        if (m31267b != null) {
            for (Node node : m31267b) {
                String m31270e = C9268a.m31270e(node, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                if (m31270e != null) {
                    String trim = m31270e.trim();
                    if (C9298o.m31328b(trim)) {
                        String m31265b = C9268a.m31265b(node);
                        if (!C9132q.m30789a((CharSequence) m31265b)) {
                            try {
                                int m31329c = C9298o.m31329c(trim);
                                if (m31329c >= 0) {
                                    arrayList.add(new C9286c(m31265b, m31329c));
                                }
                            } catch (NumberFormatException unused) {
                                C9080a.m30531a(0, 3, "VastLinearNode", String.format("Failed to parse VAST progress tracker %s", trim));
                            }
                        }
                    }
                }
            }
        }
        List<Node> m31267b2 = C9268a.m31267b(m31262a, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList("creativeView"));
        if (m31267b2 != null) {
            Iterator<Node> it2 = m31267b2.iterator();
            while (it2.hasNext()) {
                String m31261a = C9268a.m31261a(it2.next());
                if (m31261a != null) {
                    arrayList.add(new C9286c(m31261a, 0));
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    public final int m31310i() {
        String m31266b = C9268a.m31266b(this.f27516a, "Duration");
        if (C9132q.m30789a((CharSequence) m31266b)) {
            return -1;
        }
        return C9298o.m31329c(m31266b);
    }
}
