package com.applovin.impl.communicator;

import android.content.IntentFilter;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.applovin.impl.communicator.a */
/* loaded from: classes.dex */
public class C1536a {
    private final Set<C1537b> ajZ = new HashSet(32);
    private final Object aka = new Object();

    public boolean hasSubscriber(String str) {
        synchronized (this.aka) {
            Iterator<C1537b> it = this.ajZ.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getTopic())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    public boolean m7256a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        if (appLovinCommunicatorSubscriber == null || !StringUtils.isValidString(str)) {
            C1820x.m10024H("AppLovinCommunicator", "Unable to subscribe - invalid subscriber (" + appLovinCommunicatorSubscriber + ") or topic (" + str + ")");
            return false;
        }
        synchronized (this.aka) {
            C1537b m7255a = m7255a(str, appLovinCommunicatorSubscriber);
            if (m7255a != null) {
                C1820x.m10024H("AppLovinCommunicator", "Attempting to re-subscribe subscriber (" + appLovinCommunicatorSubscriber + ") to topic (" + str + ")");
                if (!m7255a.isActive()) {
                    m7255a.m7257ax(true);
                    AppLovinBroadcastManager.registerReceiver(m7255a, new IntentFilter(str));
                }
                return true;
            }
            C1537b c1537b = new C1537b(str, appLovinCommunicatorSubscriber);
            this.ajZ.add(c1537b);
            AppLovinBroadcastManager.registerReceiver(c1537b, new IntentFilter(str));
            return true;
        }
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        C1537b m7255a;
        if (StringUtils.isValidString(str)) {
            synchronized (this.aka) {
                m7255a = m7255a(str, appLovinCommunicatorSubscriber);
            }
            if (m7255a != null) {
                m7255a.m7257ax(false);
                AppLovinBroadcastManager.unregisterReceiver(m7255a);
            }
        }
    }

    /* renamed from: a */
    private C1537b m7255a(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        for (C1537b c1537b : this.ajZ) {
            if (str.equals(c1537b.getTopic()) && appLovinCommunicatorSubscriber.equals(c1537b.m7258tu())) {
                return c1537b;
            }
        }
        return null;
    }
}
