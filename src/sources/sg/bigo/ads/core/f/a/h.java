package sg.bigo.ads.core.f.a;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    final Node f19650a;

    public h(Node node) {
        this.f19650a = node;
    }

    private static void a(List<l> list, List<String> list2, float f2) {
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            list.add(new l(it.next(), f2));
        }
    }

    private List<String> b(String str) {
        List<Node> b2;
        ArrayList arrayList = new ArrayList();
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19650a, "TrackingEvents");
        if (a2 == null || (b2 = sg.bigo.ads.core.f.a.b(a2, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(str))) == null) {
            return arrayList;
        }
        Iterator<Node> it = b2.iterator();
        while (it.hasNext()) {
            String a3 = sg.bigo.ads.core.f.a.a(it.next());
            if (a3 != null) {
                arrayList.add(a3);
            }
        }
        return arrayList;
    }

    final String a() {
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19650a, "VideoClicks", null, null);
        if (a2 == null) {
            return null;
        }
        return sg.bigo.ads.core.f.a.a(sg.bigo.ads.core.f.a.a(a2, "ClickThrough", null, null));
    }

    final List<n> a(String str) {
        List<String> b2 = b(str);
        ArrayList arrayList = new ArrayList(b2.size());
        Iterator<String> it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(new n(it.next()));
        }
        return arrayList;
    }

    final List<n> b() {
        List<Node> c2;
        ArrayList arrayList = new ArrayList();
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19650a, "VideoClicks");
        if (a2 == null || (c2 = sg.bigo.ads.core.f.a.c(a2, "ClickTracking")) == null) {
            return arrayList;
        }
        Iterator<Node> it = c2.iterator();
        while (it.hasNext()) {
            String a3 = sg.bigo.ads.core.f.a.a(it.next());
            if (a3 != null) {
                arrayList.add(new n(a3));
            }
        }
        return arrayList;
    }

    final List<j> c() {
        List<String> b2 = b(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(new j(it.next(), true));
        }
        Iterator<String> it2 = b(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE).iterator();
        while (it2.hasNext()) {
            arrayList.add(new j(it2.next(), false));
        }
        return arrayList;
    }

    final List<n> d() {
        List<n> a2 = a("close");
        a2.addAll(a("closeLinear"));
        return a2;
    }

    final List<n> e() {
        List<String> b2 = b(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(new n(it.next(), (byte) 0));
        }
        return arrayList;
    }

    final List<n> f() {
        List<String> b2 = b(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(new n(it.next(), (byte) 0));
        }
        return arrayList;
    }

    final List<l> g() {
        ArrayList arrayList = new ArrayList();
        a(arrayList, b("firstQuartile"), 25.0f);
        a(arrayList, b(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT), 50.0f);
        a(arrayList, b("thirdQuartile"), 75.0f);
        List<Node> b2 = sg.bigo.ads.core.f.a.b(sg.bigo.ads.core.f.a.a(this.f19650a, "TrackingEvents"), "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(NotificationCompat.CATEGORY_PROGRESS));
        if (b2 != null) {
            for (Node node : b2) {
                String e2 = sg.bigo.ads.core.f.a.e(node, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                if (e2 != null) {
                    String trim = e2.trim();
                    if (o.a(trim)) {
                        String a2 = sg.bigo.ads.core.f.a.a(node);
                        try {
                            int d2 = o.d(trim);
                            if (d2 >= 0 && sg.bigo.ads.common.utils.q.b(a2)) {
                                arrayList.add(new l(a2, d2));
                            }
                        } catch (NumberFormatException unused) {
                            sg.bigo.ads.common.k.a.a(0, 3, "VastLinearNode", String.format("Failed to parse VAST progress tracker %s", trim));
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    final List<c> h() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = b("start").iterator();
        while (it.hasNext()) {
            arrayList.add(new c(it.next(), 0));
        }
        Node a2 = sg.bigo.ads.core.f.a.a(this.f19650a, "TrackingEvents");
        List<Node> b2 = sg.bigo.ads.core.f.a.b(a2, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList(NotificationCompat.CATEGORY_PROGRESS));
        if (b2 != null) {
            for (Node node : b2) {
                String e2 = sg.bigo.ads.core.f.a.e(node, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);
                if (e2 != null) {
                    String trim = e2.trim();
                    if (o.b(trim)) {
                        String b3 = sg.bigo.ads.core.f.a.b(node);
                        if (!sg.bigo.ads.common.utils.q.a((CharSequence) b3)) {
                            try {
                                int c2 = o.c(trim);
                                if (c2 >= 0) {
                                    arrayList.add(new c(b3, c2));
                                }
                            } catch (NumberFormatException unused) {
                                sg.bigo.ads.common.k.a.a(0, 3, "VastLinearNode", String.format("Failed to parse VAST progress tracker %s", trim));
                            }
                        }
                    }
                }
            }
        }
        List<Node> b4 = sg.bigo.ads.core.f.a.b(a2, "Tracking", NotificationCompat.CATEGORY_EVENT, Collections.singletonList("creativeView"));
        if (b4 != null) {
            Iterator<Node> it2 = b4.iterator();
            while (it2.hasNext()) {
                String a3 = sg.bigo.ads.core.f.a.a(it2.next());
                if (a3 != null) {
                    arrayList.add(new c(a3, 0));
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final int i() {
        String b2 = sg.bigo.ads.core.f.a.b(this.f19650a, "Duration");
        if (sg.bigo.ads.common.utils.q.a((CharSequence) b2)) {
            return -1;
        }
        return o.c(b2);
    }
}
