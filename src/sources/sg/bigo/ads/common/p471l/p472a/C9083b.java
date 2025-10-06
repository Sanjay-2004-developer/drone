package sg.bigo.ads.common.p471l.p472a;

import android.text.TextUtils;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.l.a.b */
/* loaded from: classes4.dex */
public final class C9083b {

    /* renamed from: a */
    final Map<String, String> f26367a = new ConcurrentHashMap();

    /* renamed from: a */
    public final boolean m30549a(URL url, URL url2) {
        String str;
        if (url == null) {
            str = "originURL is null.";
        } else if (url2 == null) {
            str = "newURL is null.";
        } else {
            String protocol = url.getProtocol();
            if (TextUtils.isEmpty(protocol)) {
                str = "originURL protocol is empty.";
            } else {
                if (protocol.equalsIgnoreCase(url2.getProtocol())) {
                    String host = url.getHost();
                    String host2 = url2.getHost();
                    if (!host.equalsIgnoreCase("www.".concat(String.valueOf(host2))) && !host2.equalsIgnoreCase("www.".concat(String.valueOf(host)))) {
                        return false;
                    }
                    C9080a.m30532a(0, "HostCache", "cache host, originHost=" + host + ", newHost=" + host2);
                    this.f26367a.put(host, host2);
                    return true;
                }
                str = "protocol is not equal.";
            }
        }
        C9080a.m30532a(0, "HostCache", str);
        return false;
    }
}
