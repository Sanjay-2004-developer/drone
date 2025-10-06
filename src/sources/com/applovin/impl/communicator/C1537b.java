package com.applovin.impl.communicator;

import android.content.Intent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1820x;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.communicator.b */
/* loaded from: classes.dex */
public class C1537b implements AppLovinBroadcastManager.Receiver {
    private final String akc;
    private final WeakReference<AppLovinCommunicatorSubscriber> akd;
    private boolean akb = true;
    private final Set<String> ake = new LinkedHashSet();
    private final Object akf = new Object();

    C1537b(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        this.akc = str;
        this.akd = new WeakReference<>(appLovinCommunicatorSubscriber);
    }

    public String getTopic() {
        return this.akc;
    }

    /* renamed from: tu */
    public AppLovinCommunicatorSubscriber m7258tu() {
        return this.akd.get();
    }

    public boolean isActive() {
        return this.akb;
    }

    /* renamed from: ax */
    public void m7257ax(boolean z) {
        this.akb = z;
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        boolean z;
        if (m7258tu() == null) {
            C1820x.m10024H("AppLovinCommunicator", "Message received for GC'd subscriber");
            return;
        }
        CommunicatorMessageImpl communicatorMessageImpl = (CommunicatorMessageImpl) intent;
        synchronized (this.akf) {
            if (this.ake.contains(communicatorMessageImpl.getUniqueId())) {
                z = false;
            } else {
                this.ake.add(communicatorMessageImpl.getUniqueId());
                z = true;
            }
        }
        if (z) {
            m7258tu().onMessageReceived((AppLovinCommunicatorMessage) communicatorMessageImpl);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1537b)) {
            return false;
        }
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = this.akd.get();
        C1537b c1537b = (C1537b) obj;
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber2 = c1537b.akd.get();
        if (getTopic().equals(c1537b.getTopic())) {
            if (appLovinCommunicatorSubscriber != null) {
                if (appLovinCommunicatorSubscriber.equals(appLovinCommunicatorSubscriber2)) {
                    return true;
                }
            } else if (appLovinCommunicatorSubscriber == appLovinCommunicatorSubscriber2) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.akc.hashCode();
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = this.akd.get();
        return (hashCode * 31) + (appLovinCommunicatorSubscriber != null ? appLovinCommunicatorSubscriber.hashCode() : 0);
    }
}
