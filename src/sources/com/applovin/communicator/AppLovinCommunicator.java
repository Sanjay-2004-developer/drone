package com.applovin.communicator;

import android.content.Context;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.communicator.C1536a;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public final class AppLovinCommunicator {

    /* renamed from: x */
    private static AppLovinCommunicator f1548x;

    /* renamed from: y */
    private static final Object f1549y = new Object();
    private C1820x logger;
    private C1760n sdk;

    /* renamed from: z */
    private final C1536a f1551z = new C1536a();

    /* renamed from: A */
    private final MessagingServiceImpl f1550A = new MessagingServiceImpl();

    public static AppLovinCommunicator getInstance(Context context) {
        synchronized (f1549y) {
            if (f1548x == null) {
                f1548x = new AppLovinCommunicator();
            }
        }
        return f1548x;
    }

    public boolean hasSubscriber(String str) {
        return this.f1551z.hasSubscriber(str);
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        subscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            if (!this.f1551z.m7256a(appLovinCommunicatorSubscriber, str)) {
                m2208c("Unable to subscribe " + appLovinCommunicatorSubscriber + " to topic: " + str);
            }
        }
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        unsubscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            m2208c("Unsubscribing " + appLovinCommunicatorSubscriber + " from topic: " + str);
            this.f1551z.unsubscribe(appLovinCommunicatorSubscriber, str);
        }
    }

    public boolean respondsToTopic(String str) {
        return this.sdk.m9145Ch().respondsToTopic(str);
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.f1550A;
    }

    /* renamed from: a */
    public void m2209a(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        m2208c("Attached SDK instance: " + c1760n + APSSharedUtil.TRUNCATE_SEPARATOR);
    }

    /* renamed from: c */
    private void m2208c(String str) {
        if (this.logger == null || !C1820x.m10022Fn()) {
            return;
        }
        this.logger.m10033f("AppLovinCommunicator", str);
    }

    public String toString() {
        return "AppLovinCommunicator{sdk=" + this.sdk + AbstractJsonLexerKt.END_OBJ;
    }
}
